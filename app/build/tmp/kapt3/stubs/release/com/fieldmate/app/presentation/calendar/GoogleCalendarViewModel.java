package com.fieldmate.app.presentation.calendar;

import android.content.Intent;
import androidx.lifecycle.ViewModel;
import com.fieldmate.app.data.model.GoogleCalendarEvent;
import com.fieldmate.app.data.model.GoogleCalendarInfo;
import com.fieldmate.app.data.repository.GoogleCalendarRepository;
import com.fieldmate.app.domain.usecase.GoogleCalendarUseCase;
import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.common.api.ApiException;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.flow.StateFlow;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0006\u0010\u001c\u001a\u00020\u001dJR\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020 2\u0006\u0010#\u001a\u00020 2\u0006\u0010$\u001a\u00020 2\b\b\u0002\u0010%\u001a\u00020&2\b\b\u0002\u0010\'\u001a\u00020(2\u000e\b\u0002\u0010)\u001a\b\u0012\u0004\u0012\u00020 0*J\u000e\u0010+\u001a\u00020\u001d2\u0006\u0010,\u001a\u00020 J\u0006\u0010-\u001a\u00020.J\u0010\u0010/\u001a\u00020\u001d2\b\u00100\u001a\u0004\u0018\u00010.J\u0006\u00101\u001a\u00020\u001dJ\u0010\u00102\u001a\u00020\u001d2\b\b\u0002\u00103\u001a\u00020(J\u0006\u00104\u001a\u00020\u001dJ\u000e\u00105\u001a\u00020\u001d2\u0006\u00106\u001a\u00020 J\u0006\u00107\u001a\u00020\u001dR\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015\u00a8\u00068"}, d2 = {"Lcom/fieldmate/app/presentation/calendar/GoogleCalendarViewModel;", "Landroidx/lifecycle/ViewModel;", "googleCalendarUseCase", "Lcom/fieldmate/app/domain/usecase/GoogleCalendarUseCase;", "googleCalendarRepository", "Lcom/fieldmate/app/data/repository/GoogleCalendarRepository;", "googleSignInHandler", "Lcom/fieldmate/app/presentation/calendar/GoogleSignInHandler;", "(Lcom/fieldmate/app/domain/usecase/GoogleCalendarUseCase;Lcom/fieldmate/app/data/repository/GoogleCalendarRepository;Lcom/fieldmate/app/presentation/calendar/GoogleSignInHandler;)V", "_calendarsState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/fieldmate/app/presentation/calendar/CalendarsState;", "_createEventState", "Lcom/fieldmate/app/presentation/calendar/CreateEventState;", "_eventsState", "Lcom/fieldmate/app/presentation/calendar/EventsState;", "_signInState", "Lcom/fieldmate/app/presentation/calendar/SignInState;", "calendarsState", "Lkotlinx/coroutines/flow/StateFlow;", "getCalendarsState", "()Lkotlinx/coroutines/flow/StateFlow;", "createEventState", "getCreateEventState", "eventsState", "getEventsState", "signInState", "getSignInState", "checkSignInStatus", "", "createGameEvent", "title", "", "description", "location", "gameDay", "gameTime", "createRecurring", "", "numberOfWeeks", "", "attendees", "", "deleteEvent", "eventId", "getSignInIntent", "Landroid/content/Intent;", "handleSignInResult", "data", "loadCalendars", "loadUpcomingEvents", "maxResults", "resetCreateEventState", "searchTeamEvents", "teamName", "signOut", "app_release"})
@dagger.hilt.android.lifecycle.HiltViewModel
public final class GoogleCalendarViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull
    private final com.fieldmate.app.domain.usecase.GoogleCalendarUseCase googleCalendarUseCase = null;
    @org.jetbrains.annotations.NotNull
    private final com.fieldmate.app.data.repository.GoogleCalendarRepository googleCalendarRepository = null;
    @org.jetbrains.annotations.NotNull
    private final com.fieldmate.app.presentation.calendar.GoogleSignInHandler googleSignInHandler = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<com.fieldmate.app.presentation.calendar.SignInState> _signInState = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<com.fieldmate.app.presentation.calendar.SignInState> signInState = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<com.fieldmate.app.presentation.calendar.CalendarsState> _calendarsState = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<com.fieldmate.app.presentation.calendar.CalendarsState> calendarsState = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<com.fieldmate.app.presentation.calendar.EventsState> _eventsState = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<com.fieldmate.app.presentation.calendar.EventsState> eventsState = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<com.fieldmate.app.presentation.calendar.CreateEventState> _createEventState = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<com.fieldmate.app.presentation.calendar.CreateEventState> createEventState = null;
    
    @javax.inject.Inject
    public GoogleCalendarViewModel(@org.jetbrains.annotations.NotNull
    com.fieldmate.app.domain.usecase.GoogleCalendarUseCase googleCalendarUseCase, @org.jetbrains.annotations.NotNull
    com.fieldmate.app.data.repository.GoogleCalendarRepository googleCalendarRepository, @org.jetbrains.annotations.NotNull
    com.fieldmate.app.presentation.calendar.GoogleSignInHandler googleSignInHandler) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<com.fieldmate.app.presentation.calendar.SignInState> getSignInState() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<com.fieldmate.app.presentation.calendar.CalendarsState> getCalendarsState() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<com.fieldmate.app.presentation.calendar.EventsState> getEventsState() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<com.fieldmate.app.presentation.calendar.CreateEventState> getCreateEventState() {
        return null;
    }
    
    public final void checkSignInStatus() {
    }
    
    @org.jetbrains.annotations.NotNull
    public final android.content.Intent getSignInIntent() {
        return null;
    }
    
    public final void handleSignInResult(@org.jetbrains.annotations.Nullable
    android.content.Intent data) {
    }
    
    public final void signOut() {
    }
    
    public final void loadCalendars() {
    }
    
    public final void loadUpcomingEvents(int maxResults) {
    }
    
    public final void createGameEvent(@org.jetbrains.annotations.NotNull
    java.lang.String title, @org.jetbrains.annotations.NotNull
    java.lang.String description, @org.jetbrains.annotations.NotNull
    java.lang.String location, @org.jetbrains.annotations.NotNull
    java.lang.String gameDay, @org.jetbrains.annotations.NotNull
    java.lang.String gameTime, boolean createRecurring, int numberOfWeeks, @org.jetbrains.annotations.NotNull
    java.util.List<java.lang.String> attendees) {
    }
    
    public final void deleteEvent(@org.jetbrains.annotations.NotNull
    java.lang.String eventId) {
    }
    
    public final void searchTeamEvents(@org.jetbrains.annotations.NotNull
    java.lang.String teamName) {
    }
    
    public final void resetCreateEventState() {
    }
}