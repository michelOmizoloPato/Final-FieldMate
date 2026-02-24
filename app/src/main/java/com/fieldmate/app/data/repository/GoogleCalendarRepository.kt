// data/repository/GoogleCalendarRepository.kt
package com.fieldmate.app.data.repository

import android.content.Context
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInAccount
import com.google.api.client.extensions.android.http.AndroidHttp
import com.google.api.client.googleapis.extensions.android.gms.auth.GoogleAccountCredential
import com.google.api.client.json.gson.GsonFactory
import com.google.api.client.util.DateTime
import com.google.api.services.calendar.Calendar
import com.google.api.services.calendar.CalendarScopes
import com.google.api.services.calendar.model.CalendarList
import com.google.api.services.calendar.model.Event
import com.google.api.services.calendar.model.Events
import com.fieldmate.app.data.model.GoogleCalendarEvent
import com.fieldmate.app.data.model.GoogleCalendarInfo
import com.fieldmate.app.data.model.toGoogleCalendarEvent
import com.fieldmate.app.data.model.toGoogleEvent
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class GoogleCalendarRepository @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private var calendarService: Calendar? = null

    fun initializeCalendarService(account: GoogleSignInAccount) {
        val credential = GoogleAccountCredential.usingOAuth2(
            context,
            listOf(CalendarScopes.CALENDAR)
        ).apply {
            selectedAccount = account.account
        }

        calendarService = Calendar.Builder(
            AndroidHttp.newCompatibleTransport(),
            GsonFactory.getDefaultInstance(),
            credential
        )
            .setApplicationName("FieldMate")
            .build()
    }

    private fun ensureServiceInitialized(): Calendar {
        if (calendarService == null) {
            GoogleSignIn.getLastSignedInAccount(context)?.let { account ->
                initializeCalendarService(account)
            } ?: throw Exception("Usuário não autenticado")
        }
        return calendarService!!
    }

    suspend fun getCalendars(): Result<List<GoogleCalendarInfo>> = withContext(Dispatchers.IO) {
        try {
            val service = ensureServiceInitialized()
            val calendarList: CalendarList = service.calendarList().list().execute()

            val calendars = calendarList.items?.map { calendar ->
                GoogleCalendarInfo(
                    id = calendar.id ?: "",
                    summary = calendar.summary ?: "",
                    description = calendar.description,
                    timeZone = calendar.timeZone ?: "America/Sao_Paulo",
                    backgroundColor = calendar.backgroundColor,
                    foregroundColor = calendar.foregroundColor
                )
            } ?: emptyList()

            Result.success(calendars)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getPrimaryCalendarId(): Result<String> = withContext(Dispatchers.IO) {
        try {
            Result.success("primary")
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun createEvent(
        calendarId: String = "primary",
        event: GoogleCalendarEvent
    ): Result<String> = withContext(Dispatchers.IO) {
        try {
            val service = ensureServiceInitialized()
            val googleEvent = event.toGoogleEvent()

            val createdEvent: Event = service.events()
                .insert(calendarId, googleEvent)
                .execute()

            Result.success(createdEvent.id ?: "")
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun createRecurringEvent(
        calendarId: String = "primary",
        event: GoogleCalendarEvent,
        recurrenceRule: String
    ): Result<String> = withContext(Dispatchers.IO) {
        try {
            val service = ensureServiceInitialized()
            val googleEvent = event.toGoogleEvent().apply {
                recurrence = listOf(recurrenceRule)
            }

            val createdEvent: Event = service.events()
                .insert(calendarId, googleEvent)
                .execute()

            Result.success(createdEvent.id ?: "")
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun updateEvent(
        calendarId: String = "primary",
        eventId: String,
        event: GoogleCalendarEvent
    ): Result<Boolean> = withContext(Dispatchers.IO) {
        try {
            val service = ensureServiceInitialized()
            val googleEvent = event.toGoogleEvent()

            service.events()
                .update(calendarId, eventId, googleEvent)
                .execute()

            Result.success(true)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun deleteEvent(
        calendarId: String = "primary",
        eventId: String
    ): Result<Boolean> = withContext(Dispatchers.IO) {
        try {
            val service = ensureServiceInitialized()
            service.events().delete(calendarId, eventId).execute()
            Result.success(true)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getUpcomingEvents(
        calendarId: String = "primary",
        maxResults: Int = 10
    ): Result<List<GoogleCalendarEvent>> = withContext(Dispatchers.IO) {
        try {
            val service = ensureServiceInitialized()
            val now = DateTime(System.currentTimeMillis())

            val events: Events = service.events().list(calendarId)
                .setMaxResults(maxResults)
                .setTimeMin(now)
                .setOrderBy("startTime")
                .setSingleEvents(true)
                .execute()

            val calendarEvents = events.items?.map { it.toGoogleCalendarEvent() } ?: emptyList()
            Result.success(calendarEvents)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getEventsByDateRange(
        calendarId: String = "primary",
        startTime: Long,
        endTime: Long
    ): Result<List<GoogleCalendarEvent>> = withContext(Dispatchers.IO) {
        try {
            val service = ensureServiceInitialized()
            val timeMin = DateTime(startTime)
            val timeMax = DateTime(endTime)

            val events: Events = service.events().list(calendarId)
                .setTimeMin(timeMin)
                .setTimeMax(timeMax)
                .setOrderBy("startTime")
                .setSingleEvents(true)
                .execute()

            val calendarEvents = events.items?.map { it.toGoogleCalendarEvent() } ?: emptyList()
            Result.success(calendarEvents)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun searchEvents(
        calendarId: String = "primary",
        query: String
    ): Result<List<GoogleCalendarEvent>> = withContext(Dispatchers.IO) {
        try {
            val service = ensureServiceInitialized()

            val events: Events = service.events().list(calendarId)
                .setQ(query)
                .setOrderBy("startTime")
                .setSingleEvents(true)
                .execute()

            val calendarEvents = events.items?.map { it.toGoogleCalendarEvent() } ?: emptyList()
            Result.success(calendarEvents)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    fun clearService() {
        calendarService = null
    }
}