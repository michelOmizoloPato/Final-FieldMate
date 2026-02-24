// domain/usecase/GoogleCalendarUseCase.kt
package com.fieldmate.app.domain.usecase

import com.fieldmate.app.data.model.CalendarEventReminder
import com.fieldmate.app.data.model.GoogleCalendarEvent
import com.fieldmate.app.data.model.GoogleCalendarInfo
import com.fieldmate.app.data.model.ReminderMethod
import com.fieldmate.app.data.repository.GoogleCalendarRepository
import java.util.*
import javax.inject.Inject

class GoogleCalendarUseCase @Inject constructor(
    private val repository: GoogleCalendarRepository
) {
    suspend fun getCalendars(): Result<List<GoogleCalendarInfo>> {
        return repository.getCalendars()
    }

    suspend fun createGameEvent(
        title: String,
        description: String,
        location: String,
        gameDay: String,
        gameTime: String,
        durationMinutes: Int = 90,
        attendees: List<String> = emptyList()
    ): Result<String> {
        val calendar = Calendar.getInstance().apply {
            val (hours, minutes) = gameTime.split(":").map { it.toInt() }
            val targetDayOfWeek = parseDayOfWeek(gameDay)

            // Encontrar próxima ocorrência
            while (get(Calendar.DAY_OF_WEEK) != targetDayOfWeek) {
                add(Calendar.DAY_OF_MONTH, 1)
            }

            set(Calendar.HOUR_OF_DAY, hours)
            set(Calendar.MINUTE, minutes)
            set(Calendar.SECOND, 0)
        }

        val startTime = calendar.time
        calendar.add(Calendar.MINUTE, durationMinutes)
        val endTime = calendar.time

        val event = GoogleCalendarEvent(
            summary = title,
            description = description,
            location = location,
            startTime = startTime,
            endTime = endTime,
            attendees = attendees,
            reminders = listOf(
                CalendarEventReminder(ReminderMethod.POPUP, 60),
                CalendarEventReminder(ReminderMethod.POPUP, 30)
            )
        )

        return repository.createEvent(event = event)
    }

    suspend fun createRecurringGameEvents(
        title: String,
        description: String,
        location: String,
        gameDay: String,
        gameTime: String,
        numberOfWeeks: Int = 4,
        durationMinutes: Int = 90,
        attendees: List<String> = emptyList()
    ): Result<String> {
        val calendar = Calendar.getInstance().apply {
            val (hours, minutes) = gameTime.split(":").map { it.toInt() }
            val targetDayOfWeek = parseDayOfWeek(gameDay)

            while (get(Calendar.DAY_OF_WEEK) != targetDayOfWeek) {
                add(Calendar.DAY_OF_MONTH, 1)
            }

            set(Calendar.HOUR_OF_DAY, hours)
            set(Calendar.MINUTE, minutes)
            set(Calendar.SECOND, 0)
        }

        val startTime = calendar.time
        calendar.add(Calendar.MINUTE, durationMinutes)
        val endTime = calendar.time

        val recurrenceRule = "RRULE:FREQ=WEEKLY;COUNT=$numberOfWeeks"

        val event = GoogleCalendarEvent(
            summary = title,
            description = description,
            location = location,
            startTime = startTime,
            endTime = endTime,
            attendees = attendees,
            reminders = listOf(
                CalendarEventReminder(ReminderMethod.POPUP, 60),
                CalendarEventReminder(ReminderMethod.POPUP, 30)
            )
        )

        return repository.createRecurringEvent(
            event = event,
            recurrenceRule = recurrenceRule
        )
    }

    private fun parseDayOfWeek(day: String): Int {
        return when (day.lowercase()) {
            "domingo" -> Calendar.SUNDAY
            "segunda", "segunda-feira" -> Calendar.MONDAY
            "terça", "terça-feira" -> Calendar.TUESDAY
            "quarta", "quarta-feira" -> Calendar.WEDNESDAY
            "quinta", "quinta-feira" -> Calendar.THURSDAY
            "sexta", "sexta-feira" -> Calendar.FRIDAY
            "sábado" -> Calendar.SATURDAY
            else -> Calendar.SATURDAY
        }
    }

    suspend fun getUpcomingEvents(maxResults: Int = 10): Result<List<GoogleCalendarEvent>> {
        return repository.getUpcomingEvents(maxResults = maxResults)
    }

    suspend fun deleteEvent(eventId: String): Result<Boolean> {
        return repository.deleteEvent(eventId = eventId)
    }

    suspend fun searchTeamEvents(teamName: String): Result<List<GoogleCalendarEvent>> {
        return repository.searchEvents(query = teamName)
    }
}