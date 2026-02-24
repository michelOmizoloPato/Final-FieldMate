package com.fieldmate.app.presentation.navigation;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\n\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010B\u000f\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\n\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u00a8\u0006\u001b"}, d2 = {"Lcom/fieldmate/app/presentation/navigation/Screen;", "", "route", "", "(Ljava/lang/String;)V", "getRoute", "()Ljava/lang/String;", "Attendance", "Game", "Home", "Login", "Profile", "Rating", "Register", "Stats", "TeamAdmin", "TeamDetail", "Lcom/fieldmate/app/presentation/navigation/Screen$Attendance;", "Lcom/fieldmate/app/presentation/navigation/Screen$Game;", "Lcom/fieldmate/app/presentation/navigation/Screen$Home;", "Lcom/fieldmate/app/presentation/navigation/Screen$Login;", "Lcom/fieldmate/app/presentation/navigation/Screen$Profile;", "Lcom/fieldmate/app/presentation/navigation/Screen$Rating;", "Lcom/fieldmate/app/presentation/navigation/Screen$Register;", "Lcom/fieldmate/app/presentation/navigation/Screen$Stats;", "Lcom/fieldmate/app/presentation/navigation/Screen$TeamAdmin;", "Lcom/fieldmate/app/presentation/navigation/Screen$TeamDetail;", "app_release"})
public abstract class Screen {
    @org.jetbrains.annotations.NotNull
    private final java.lang.String route = null;
    
    private Screen(java.lang.String route) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull
    public final java.lang.String getRoute() {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004\u00a8\u0006\u0006"}, d2 = {"Lcom/fieldmate/app/presentation/navigation/Screen$Attendance;", "Lcom/fieldmate/app/presentation/navigation/Screen;", "()V", "createRoute", "", "gameId", "app_release"})
    public static final class Attendance extends com.fieldmate.app.presentation.navigation.Screen {
        @org.jetbrains.annotations.NotNull
        public static final com.fieldmate.app.presentation.navigation.Screen.Attendance INSTANCE = null;
        
        private Attendance() {
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.lang.String createRoute(@org.jetbrains.annotations.NotNull
        java.lang.String gameId) {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004\u00a8\u0006\u0006"}, d2 = {"Lcom/fieldmate/app/presentation/navigation/Screen$Game;", "Lcom/fieldmate/app/presentation/navigation/Screen;", "()V", "createRoute", "", "gameId", "app_release"})
    public static final class Game extends com.fieldmate.app.presentation.navigation.Screen {
        @org.jetbrains.annotations.NotNull
        public static final com.fieldmate.app.presentation.navigation.Screen.Game INSTANCE = null;
        
        private Game() {
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.lang.String createRoute(@org.jetbrains.annotations.NotNull
        java.lang.String gameId) {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/fieldmate/app/presentation/navigation/Screen$Home;", "Lcom/fieldmate/app/presentation/navigation/Screen;", "()V", "app_release"})
    public static final class Home extends com.fieldmate.app.presentation.navigation.Screen {
        @org.jetbrains.annotations.NotNull
        public static final com.fieldmate.app.presentation.navigation.Screen.Home INSTANCE = null;
        
        private Home() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/fieldmate/app/presentation/navigation/Screen$Login;", "Lcom/fieldmate/app/presentation/navigation/Screen;", "()V", "app_release"})
    public static final class Login extends com.fieldmate.app.presentation.navigation.Screen {
        @org.jetbrains.annotations.NotNull
        public static final com.fieldmate.app.presentation.navigation.Screen.Login INSTANCE = null;
        
        private Login() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/fieldmate/app/presentation/navigation/Screen$Profile;", "Lcom/fieldmate/app/presentation/navigation/Screen;", "()V", "app_release"})
    public static final class Profile extends com.fieldmate.app.presentation.navigation.Screen {
        @org.jetbrains.annotations.NotNull
        public static final com.fieldmate.app.presentation.navigation.Screen.Profile INSTANCE = null;
        
        private Profile() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004\u00a8\u0006\u0006"}, d2 = {"Lcom/fieldmate/app/presentation/navigation/Screen$Rating;", "Lcom/fieldmate/app/presentation/navigation/Screen;", "()V", "createRoute", "", "gameId", "app_release"})
    public static final class Rating extends com.fieldmate.app.presentation.navigation.Screen {
        @org.jetbrains.annotations.NotNull
        public static final com.fieldmate.app.presentation.navigation.Screen.Rating INSTANCE = null;
        
        private Rating() {
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.lang.String createRoute(@org.jetbrains.annotations.NotNull
        java.lang.String gameId) {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/fieldmate/app/presentation/navigation/Screen$Register;", "Lcom/fieldmate/app/presentation/navigation/Screen;", "()V", "app_release"})
    public static final class Register extends com.fieldmate.app.presentation.navigation.Screen {
        @org.jetbrains.annotations.NotNull
        public static final com.fieldmate.app.presentation.navigation.Screen.Register INSTANCE = null;
        
        private Register() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004\u00a8\u0006\u0006"}, d2 = {"Lcom/fieldmate/app/presentation/navigation/Screen$Stats;", "Lcom/fieldmate/app/presentation/navigation/Screen;", "()V", "createRoute", "", "teamId", "app_release"})
    public static final class Stats extends com.fieldmate.app.presentation.navigation.Screen {
        @org.jetbrains.annotations.NotNull
        public static final com.fieldmate.app.presentation.navigation.Screen.Stats INSTANCE = null;
        
        private Stats() {
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.lang.String createRoute(@org.jetbrains.annotations.NotNull
        java.lang.String teamId) {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004\u00a8\u0006\u0006"}, d2 = {"Lcom/fieldmate/app/presentation/navigation/Screen$TeamAdmin;", "Lcom/fieldmate/app/presentation/navigation/Screen;", "()V", "createRoute", "", "teamId", "app_release"})
    public static final class TeamAdmin extends com.fieldmate.app.presentation.navigation.Screen {
        @org.jetbrains.annotations.NotNull
        public static final com.fieldmate.app.presentation.navigation.Screen.TeamAdmin INSTANCE = null;
        
        private TeamAdmin() {
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.lang.String createRoute(@org.jetbrains.annotations.NotNull
        java.lang.String teamId) {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004\u00a8\u0006\u0006"}, d2 = {"Lcom/fieldmate/app/presentation/navigation/Screen$TeamDetail;", "Lcom/fieldmate/app/presentation/navigation/Screen;", "()V", "createRoute", "", "teamId", "app_release"})
    public static final class TeamDetail extends com.fieldmate.app.presentation.navigation.Screen {
        @org.jetbrains.annotations.NotNull
        public static final com.fieldmate.app.presentation.navigation.Screen.TeamDetail INSTANCE = null;
        
        private TeamDetail() {
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.lang.String createRoute(@org.jetbrains.annotations.NotNull
        java.lang.String teamId) {
            return null;
        }
    }
}