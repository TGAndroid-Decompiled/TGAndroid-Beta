package defpackage;

import android.app.AlertDialog;
import android.hardware.fingerprint.FingerprintManager;
public final class w75 extends FingerprintManager.AuthenticationCallback {
    public final x75 a;

    public w75(x75 x75Var) {
        this.a = x75Var;
    }

    @Override
    public final void onAuthenticationError(int i, CharSequence charSequence) {
        if (this.a.f()) {
            x75 x75Var = this.a;
            if (!x75Var.f) {
                if (i == 5) {
                    x75Var.c("AUTH_CANCELED");
                } else {
                    x75Var.a();
                }
            }
        }
    }

    @Override
    public final void onAuthenticationFailed() {
        AlertDialog alertDialog;
        if (this.a.f() && (alertDialog = this.a.i) != null) {
            alertDialog.setMessage(fg6.M0(2131742709, null));
        }
    }

    @Override
    public final void onAuthenticationHelp(int i, CharSequence charSequence) {
        AlertDialog alertDialog;
        if (this.a.f() && (alertDialog = this.a.i) != null) {
            alertDialog.setMessage(charSequence);
        }
    }

    @Override
    public final void onAuthenticationSucceeded(FingerprintManager.AuthenticationResult authenticationResult) {
        x75 x75Var = this.a;
        if (!x75Var.f) {
            x75Var.c(null);
        }
    }
}
