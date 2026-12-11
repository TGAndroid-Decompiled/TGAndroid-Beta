package defpackage;

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
public final class z85 extends BiometricPrompt$AuthenticationCallback {
    public final b95 a;

    public z85(b95 b95Var) {
        this.a = b95Var;
    }

    public final void onAuthenticationError(int i, CharSequence charSequence) {
        b95 b95Var = this.a;
        if (b95Var.f() && !b95Var.f) {
            if (i != 10 && i != 5) {
                b95Var.a();
            } else {
                b95Var.c("AUTH_CANCELED");
            }
        }
    }

    public final void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        this.a.c(null);
    }
}
