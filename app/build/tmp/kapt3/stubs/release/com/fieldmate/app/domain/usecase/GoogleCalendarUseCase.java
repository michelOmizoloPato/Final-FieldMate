package com.fieldmate.app.domain.usecase;

import com.fieldmate.app.data.model.CalendarEventReminder;
import com.fieldmate.app.data.model.GoogleCalendarEvent;
import com.fieldmate.app.data.model.GoogleCalendarInfo;
import com.fieldmate.app.data.model.ReminderMethod;
import com.fieldmate.app.data.repository.GoogleCalendarRepository;
import java.util.*;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J^\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u000e2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0010H\u0086@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0011\u0010\u0012Jh\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\u0014\u001a\u00020\u000e2\b\b\u0002\u0010\r\u001a\u00020\u000e2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0010H\u0086@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0015\u0010\u0016J$\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u00062\u0006\u0010\u0019\u001a\u00020\u0007H\u0086@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u001a\u0010\u001bJ\"\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u00100\u0006H\u0086@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u001e\u0010\u001fJ,\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0\u00100\u00062\b\b\u0002\u0010\"\u001a\u00020\u000eH\u0086@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020\u0007H\u0002J*\u0010\'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0\u00100\u00062\u0006\u0010(\u001a\u00020\u0007H\u0086@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b)\u0010\u001bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006*"}, d2 = {"Lcom/fieldmate/app/domain/usecase/GoogleCalendarUseCase;", "", "repository", "Lcom/fieldmate/app/data/repository/GoogleCalendarRepository;", "(Lcom/fieldmate/app/data/repository/GoogleCalendarRepository;)V", "createGameEvent", "Lkotlin/Result;", "", "title", "description", "location", "gameDay", "gameTime", "durationMinutes", "", "attendees", "", "createGameEvent-eH_QyT8", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createRecurringGameEvents", "numberOfWeeks", "createRecurringGameEvents-tZkwj4A", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteEvent", "", "eventId", "deleteEvent-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCalendars", "Lcom/fieldmate/app/data/model/GoogleCalendarInfo;", "getCalendars-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUpcomingEvents", "Lcom/fieldmate/app/data/model/GoogleCalendarEvent;", "maxResults", "getUpcomingEvents-gIAlu-s", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parseDayOfWeek", "day", "searchTeamEvents", "teamName", "searchTeamEvents-gIAlu-s", "app_release"})
public final class GoogleCalendarUseCase {
    @org.jetbrains.annotations.NotNull
    private final com.fieldmate.app.data.repository.GoogleCalendarRepository repository = null;
    
    @javax.inject.Inject
    public GoogleCalendarUseCase(@org.jetbrains.annotations.NotNull
    com.fieldmate.app.data.repository.GoogleCalendarRepository repository) {
        super();
    }
    
    private final int parseDayOfWeek(java.lang.String day) {
        return 0;
    }
}