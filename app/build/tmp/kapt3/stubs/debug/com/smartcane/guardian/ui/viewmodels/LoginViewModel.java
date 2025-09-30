package com.smartcane.guardian.ui.viewmodels;

@kotlin.Metadata(k = 1, mv = {2, 0, 0}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\u0008\u0008\u0012\u0001\u0000\u0018\u0000:\u0001\u0015B\u0007\u00A2\u0006\u0004\u0008\u0002\u0010\u0003J\u0010\u0010\u000B2\u0004\u0010\r(\u00052\u0004\u0010\u000F(\u00058\u0004J\n\u0010\u00102\u0004\u0010\u0011(\u00058\u0004J\n\u0010\u00122\u0004\u0010\r(\u00058\u0004J\u0004\u0010\u00138\u0004J\u0004\u0010\u00148\u0004R\u000C\u0010\u0004H\u0002X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000F\u0010\u0007H\u0003\u00A2\u0006\u0008\n\u0000\u001A\u0004\u0008\t\u0010\n\u00F2\u0001 \n\u00020\u0001\n\u00020\u0006\n\u0006\u0012\u0002\u0018\u00010\u0005\n\u0006\u0012\u0002\u0018\u00010\u0008\n\u00020\u000C\n\u00020\u000E\u00A8\u0006\u0016"}, d2 = {"Lcom/smartcane/guardian/ui/viewmodels/LoginViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "_loginState", "Landroidx/lifecycle/MutableLiveData;", "Lcom/smartcane/guardian/ui/viewmodels/LoginViewModel$LoginState;", "loginState", "Landroidx/lifecycle/LiveData;", "getLoginState", "()Landroidx/lifecycle/LiveData;", "signInWithPassword", "", "phone", "", "password", "verifyCode", "code", "requestPasswordReset", "loginWithWeChat", "loginWithQQ", "LoginState", "app_debug"}, xs= "", pn = "", xi = 48)
public final class LoginViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.smartcane.guardian.ui.viewmodels.LoginViewModel.LoginState> _loginState = null;

    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.smartcane.guardian.ui.viewmodels.LoginViewModel.LoginState> loginState = null;

    public LoginViewModel() {
        super();
    }

    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.smartcane.guardian.ui.viewmodels.LoginViewModel.LoginState> getLoginState() {
        return null;
    }

    public final void signInWithPassword(@org.jetbrains.annotations.NotNull() java.lang.String phone, @org.jetbrains.annotations.NotNull() java.lang.String password) {
    }

    public final void verifyCode(@org.jetbrains.annotations.NotNull() java.lang.String code) {
    }

    public final void requestPasswordReset(@org.jetbrains.annotations.NotNull() java.lang.String phone) {
    }

    public final void loginWithWeChat() {
    }

    public final void loginWithQQ() {
    }

    @kotlin.Metadata(k = 1, mv = {2, 0, 0}, d1 = {"\u0000\u001E\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u00086\u0012\u0001\u0000\u0018\u0000:\u0004\u0004\u0005\u0006\u0007B\t\u0008\u0004\u00A2\u0006\u0004\u0008\u0002\u0010\u0003\u0082\u0001\u0004\u0008\t\n\u000B\u00F2\u0001\u0004\n\u00020\u0001\u00A8\u0006\u000C"}, d2 = {"Lcom/smartcane/guardian/ui/viewmodels/LoginViewModel$LoginState;", "", "<init>", "()V", "Loading", "Success", "Error", "VerificationSent", "Lcom/smartcane/guardian/ui/viewmodels/LoginViewModel$LoginState$Error;", "Lcom/smartcane/guardian/ui/viewmodels/LoginViewModel$LoginState$Loading;", "Lcom/smartcane/guardian/ui/viewmodels/LoginViewModel$LoginState$Success;", "Lcom/smartcane/guardian/ui/viewmodels/LoginViewModel$LoginState$VerificationSent;", "app_debug"}, xs= "", pn = "", xi = 48)
    public static abstract class LoginState {

        private LoginState() {
            super();
        }

        @kotlin.Metadata(k = 1, mv = {2, 0, 0}, d1 = {"\u0000\u000C\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u00C6\u0002\u0012\u0001\u0000\u0018\u0000B\t\u0008\u0002\u00A2\u0006\u0004\u0008\u0002\u0010\u0003\u00F2\u0001\u0004\n\u00020\u0001\u00A8\u0006\u0004"}, d2 = {"Lcom/smartcane/guardian/ui/viewmodels/LoginViewModel$LoginState$Loading;", "Lcom/smartcane/guardian/ui/viewmodels/LoginViewModel$LoginState;", "<init>", "()V", "app_debug"}, xs= "", pn = "", xi = 48)
        public static final class Loading extends com.smartcane.guardian.ui.viewmodels.LoginViewModel.LoginState {
            @org.jetbrains.annotations.NotNull()
            public static final com.smartcane.guardian.ui.viewmodels.LoginViewModel.LoginState.Loading INSTANCE = null;

            private Loading() {
            }
        }
        @kotlin.Metadata(k = 1, mv = {2, 0, 0}, d1 = {"\u0000\u000C\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u00C6\u0002\u0012\u0001\u0000\u0018\u0000B\t\u0008\u0002\u00A2\u0006\u0004\u0008\u0002\u0010\u0003\u00F2\u0001\u0004\n\u00020\u0001\u00A8\u0006\u0004"}, d2 = {"Lcom/smartcane/guardian/ui/viewmodels/LoginViewModel$LoginState$Success;", "Lcom/smartcane/guardian/ui/viewmodels/LoginViewModel$LoginState;", "<init>", "()V", "app_debug"}, xs= "", pn = "", xi = 48)
        public static final class Success extends com.smartcane.guardian.ui.viewmodels.LoginViewModel.LoginState {
            @org.jetbrains.annotations.NotNull()
            public static final com.smartcane.guardian.ui.viewmodels.LoginViewModel.LoginState.Success INSTANCE = null;

            private Success() {
            }
        }
        @kotlin.Metadata(k = 1, mv = {2, 0, 0}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\u0008\u0005\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\u0008\u0086\u0008\u0012\u0001\u0000\u0018\u0000B\r\u0012\u0004\u0010\u0002(\u0001\u00A2\u0006\u0004\u0008\u0004\u0010\u0005J\u0007\u0010\u00068\u0001H\u00C6\u0003J\u000F\u0010\u00072\u0006\u0008\u0002\u0010\u0002(\u00018\u0002H\u00C6\u0001J\r\u0010\u00082\u0004\u0010\n(\u00048\u0003H\u00D6\u0003J\u0007\u0010\u000C8\u0005H\u00D6\u0001J\u0007\u0010\u000E8\u0001H\u00D6\u0001R\t\u0010\u0002H\u0001\u00A2\u0006\u0002\n\u0000\u00F2\u0001\u001A\n\u00020\u0001\n\u00020\u0003\n\u00020\u0000\n\u00020\t\n\u0004\u0018\u00010\u000B\n\u00020\r\u00A8\u0006\u000F"}, d2 = {"Lcom/smartcane/guardian/ui/viewmodels/LoginViewModel$LoginState$Error;", "Lcom/smartcane/guardian/ui/viewmodels/LoginViewModel$LoginState;", "message", "", "<init>", "(Ljava/lang/String;)V", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_debug"}, xs= "", pn = "", xi = 48)
        public static final class Error extends com.smartcane.guardian.ui.viewmodels.LoginViewModel.LoginState {
            @org.jetbrains.annotations.NotNull()
            private final java.lang.String message = null;

            @org.jetbrains.annotations.NotNull()
            public final com.smartcane.guardian.ui.viewmodels.LoginViewModel.LoginState.Error copy(@org.jetbrains.annotations.NotNull() java.lang.String message) {
                return null;
            }

            public boolean equals(@org.jetbrains.annotations.Nullable() java.lang.Object other) {
                return false;
            }

            public int hashCode() {
                return 0;
            }

            @org.jetbrains.annotations.NotNull()
            public java.lang.String toString() {
                return null;
            }

            public Error(@org.jetbrains.annotations.NotNull() java.lang.String message) {
            }

            @org.jetbrains.annotations.NotNull()
            public final java.lang.String component1() {
                return null;
            }

            @org.jetbrains.annotations.NotNull()
            public final java.lang.String getMessage() {
                return null;
            }
        }
        @kotlin.Metadata(k = 1, mv = {2, 0, 0}, d1 = {"\u0000\u000C\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u00C6\u0002\u0012\u0001\u0000\u0018\u0000B\t\u0008\u0002\u00A2\u0006\u0004\u0008\u0002\u0010\u0003\u00F2\u0001\u0004\n\u00020\u0001\u00A8\u0006\u0004"}, d2 = {"Lcom/smartcane/guardian/ui/viewmodels/LoginViewModel$LoginState$VerificationSent;", "Lcom/smartcane/guardian/ui/viewmodels/LoginViewModel$LoginState;", "<init>", "()V", "app_debug"}, xs= "", pn = "", xi = 48)
        public static final class VerificationSent extends com.smartcane.guardian.ui.viewmodels.LoginViewModel.LoginState {
            @org.jetbrains.annotations.NotNull()
            public static final com.smartcane.guardian.ui.viewmodels.LoginViewModel.LoginState.VerificationSent INSTANCE = null;

            private VerificationSent() {
            }
        }
    }
}
