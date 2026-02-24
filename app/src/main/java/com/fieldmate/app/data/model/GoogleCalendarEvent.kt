// data/model/GoogleCalendarEvent.kt
package com.fieldmate.app.data.model

import com.google.api.client.util.DateTime
import com.google.api.services.calendar.model.Event
import com.google.api.services.calendar.model.EventAttendee
import com.google.api.services.calendar.model.EventDateTime
import com.google.api.services.calendar.model.EventReminder
import java.util.Date

data class GoogleCalendarEvent(
    val id: String = "",
    val summary: String,
    val description: String = "",
    val location: String = "",
    val startTime: Date,
    val endTime: Date,
    val colorId: String? = null,
    val recurrence: List<String>? = null,
    val attendees: List<String> = emptyList(),
    val reminders: List<CalendarEventReminder> = emptyList()
)

data class CalendarEventReminder(
    val method: ReminderMethod,
    val minutes: Int
)

enum class ReminderMethod {
    EMAIL,
    POPUP
}

data class GoogleCalendarInfo(
    val id: String,
    val summary: String,
    val description: String?,
    val timeZone: String,
    val backgroundColor: String?,
    val foregroundColor: String?
)

// Extensões de conversão
fun GoogleCalendarEvent.toGoogleEvent(): Event {
    return Event().apply {
        summary = this@toGoogleEvent.summary
        description = this@toGoogleEvent.description
        location = this@toGoogleEvent.location

        start = EventDateTime().apply {
            dateTime = DateTime(this@toGoogleEvent.startTime)
            timeZone = "America/Sao_Paulo"
        }

        end = EventDateTime().apply {
            dateTime = DateTime(this@toGoogleEvent.endTime)
            timeZone = "America/Sao_Paulo"
        }

        this@toGoogleEvent.colorId?.let { colorId = it }
        this@toGoogleEvent.recurrence?.let { recurrence = it }

        if (this@toGoogleEvent.attendees.isNotEmpty()) {
            attendees = this@toGoogleEvent.attendees.map { email ->
                EventAttendee().apply {
                    this.email = email
                }
            }
        }

        reminders = if (this@toGoogleEvent.reminders.isNotEmpty()) {
            Event.Reminders().apply {
                useDefault = false
                overrides = this@toGoogleEvent.reminders.map { reminder ->
                    EventReminder().apply {
                        method = when (reminder.method) {
                            ReminderMethod.EMAIL -> "email"
                            ReminderMethod.POPUP -> "popup"
                        }
                        minutes = reminder.minutes
                    }
                }
            }
        } else {
            Event.Reminders().apply {
                useDefault = true
            }
        }
    }
}

fun Event.toGoogleCalendarEvent(): GoogleCalendarEvent {
    return GoogleCalendarEvent(
        id = id ?: "",
        summary = summary ?: "",
        description = description ?: "",
        location = location ?: "",
        startTime = start?.dateTime?.value?.let { Date(it) } ?: Date(),
        endTime = end?.dateTime?.value?.let { Date(it) } ?: Date(),
        colorId = colorId,
        recurrence = recurrence,
        attendees = attendees?.mapNotNull { it?.email } ?: emptyList(),
        reminders = reminders?.overrides?.mapNotNull { override ->
            override?.let {
                CalendarEventReminder(
                    method = when (it.method?.lowercase()) {
                        "email" -> ReminderMethod.EMAIL
                        else -> ReminderMethod.POPUP
                    },
                    minutes = it.minutes ?: 30
                )
            }
        } ?: emptyList()
    )
}