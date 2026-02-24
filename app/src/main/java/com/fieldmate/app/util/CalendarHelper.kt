package com.fieldmate.app.util

import android.Manifest
import android.content.ContentValues
import android.content.Context
import android.content.pm.PackageManager
import android.provider.CalendarContract
import androidx.core.content.ContextCompat
import java.util.*

object CalendarHelper {

    fun hasCalendarPermission(context: Context): Boolean {
        val readPermission = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.READ_CALENDAR
        ) == PackageManager.PERMISSION_GRANTED

        val writePermission = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.WRITE_CALENDAR
        ) == PackageManager.PERMISSION_GRANTED

        return readPermission && writePermission
    }

    fun getCalendarId(context: Context): Long? {
        if (!hasCalendarPermission(context)) return null

        try {
            val projection = arrayOf(
                CalendarContract.Calendars._ID,
                CalendarContract.Calendars.CALENDAR_DISPLAY_NAME
            )

            val cursor = context.contentResolver.query(
                CalendarContract.Calendars.CONTENT_URI,
                projection,
                "${CalendarContract.Calendars.VISIBLE} = 1",
                null,
                "${CalendarContract.Calendars._ID} ASC"
            )

            cursor?.use {
                if (it.moveToFirst()) {
                    return it.getLong(0)
                }
            }
        } catch (e: SecurityException) {
            android.util.Log.e("CalendarHelper", "Sem permissão para ler calendário", e)
        }

        return null
    }

    fun addEventToCalendar(
        context: Context,
        title: String,
        location: String,
        startMillis: Long,
        description: String = "",
        durationMinutes: Int = 120
    ): Long? {
        if (!hasCalendarPermission(context)) {
            android.util.Log.e("CalendarHelper", "Sem permissão de calendário")
            return null
        }

        val calendarId = getCalendarId(context)
        if (calendarId == null) {
            android.util.Log.e("CalendarHelper", "Nenhum calendário encontrado")
            return null
        }

        val endMillis = startMillis + (durationMinutes * 60 * 1000)

        val values = ContentValues().apply {
            put(CalendarContract.Events.DTSTART, startMillis)
            put(CalendarContract.Events.DTEND, endMillis)
            put(CalendarContract.Events.TITLE, title)
            put(CalendarContract.Events.DESCRIPTION, description)
            put(CalendarContract.Events.EVENT_LOCATION, location)
            put(CalendarContract.Events.CALENDAR_ID, calendarId)
            put(CalendarContract.Events.EVENT_TIMEZONE, TimeZone.getDefault().id)
            put(CalendarContract.Events.HAS_ALARM, 1)
        }

        return try {
            val uri = context.contentResolver.insert(
                CalendarContract.Events.CONTENT_URI,
                values
            )

            uri?.let { eventUri ->
                val eventId = eventUri.lastPathSegment?.toLongOrNull()
                eventId?.let { addReminder(context, it, 60) }
                eventId
            }
        } catch (e: Exception) {
            android.util.Log.e("CalendarHelper", "Erro ao criar evento", e)
            null
        }
    }

    private fun addReminder(context: Context, eventId: Long, minutesBefore: Int) {
        val reminderValues = ContentValues().apply {
            put(CalendarContract.Reminders.EVENT_ID, eventId)
            put(CalendarContract.Reminders.MINUTES, minutesBefore)
            put(CalendarContract.Reminders.METHOD, CalendarContract.Reminders.METHOD_ALERT)
        }

        try {
            context.contentResolver.insert(
                CalendarContract.Reminders.CONTENT_URI,
                reminderValues
            )
        } catch (e: Exception) {
            android.util.Log.e("CalendarHelper", "Erro ao adicionar lembrete", e)
        }
    }
}