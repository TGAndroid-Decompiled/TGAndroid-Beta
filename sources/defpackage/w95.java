package defpackage;

import android.app.AlertDialog;
import android.hardware.fingerprint.FingerprintManager;
public final class w95 extends FingerprintManager.AuthenticationCallback {
    public final x95 a;

    public w95(x95 x95Var) {
        this.a = x95Var;
    }

    @Override
    public final void onAuthenticationError(int i, CharSequence charSequence) {
        if (this.a.f()) {
            x95 x95Var = this.a;
            if (!x95Var.f) {
                if (i == 5) {
                    x95Var.c("AUTH_CANCELED");
                } else {
                    x95Var.a();
                }
            }
        }
    }

    @Override
    public final void onAuthenticationFailed() {
        AlertDialog alertDialog;
        if (this.a.f() && (alertDialog = this.a.i) != null) {
            alertDialog.setMessage(ki6.M0(2131742669, null));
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
        x95 x95Var = this.a;
        if (!x95Var.f) {
            x95Var.c(null);
        }
    }
}
