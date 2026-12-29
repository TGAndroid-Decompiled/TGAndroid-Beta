package defpackage;

import android.hardware.fingerprint.FingerprintManager;
import java.lang.ref.WeakReference;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;
public final class xm4 extends FingerprintManager.AuthenticationCallback {
    public final sw9 a;

    public xm4(sw9 sw9Var) {
        this.a = sw9Var;
    }

    @Override
    public final void onAuthenticationError(int i, CharSequence charSequence) {
        ((x60) this.a.b).c.a(i, charSequence);
    }

    @Override
    public final void onAuthenticationFailed() {
        WeakReference weakReference = ((x60) this.a.b).c.a;
        if (weakReference.get() != null && ((kl0) weakReference.get()).l) {
            kl0 kl0Var = (kl0) weakReference.get();
            mr7 mr7Var = kl0Var.s;
            if (mr7Var == null) {
                mr7Var = new mr7();
                kl0Var.s = mr7Var;
            }
            kl0.f(mr7Var, Boolean.TRUE);
        }
    }

    @Override
    public final void onAuthenticationHelp(int i, CharSequence charSequence) {
        WeakReference weakReference = ((x60) this.a.b).c.a;
        if (weakReference.get() != null) {
            kl0 kl0Var = (kl0) weakReference.get();
            mr7 mr7Var = kl0Var.r;
            if (mr7Var == null) {
                mr7Var = new mr7();
                kl0Var.r = mr7Var;
            }
            kl0.f(mr7Var, charSequence);
        }
    }

    @Override
    public final void onAuthenticationSucceeded(FingerprintManager.AuthenticationResult authenticationResult) {
        sw9 sw9Var = this.a;
        cl2 f = ym4.f(ym4.b(authenticationResult));
        sw9Var.getClass();
        fl0 fl0Var = null;
        if (f != null) {
            Cipher cipher = (Cipher) f.c;
            if (cipher != null) {
                fl0Var = new fl0(cipher);
            } else {
                Signature signature = (Signature) f.b;
                if (signature != null) {
                    fl0Var = new fl0(signature);
                } else {
                    Mac mac = (Mac) f.d;
                    if (mac != null) {
                        fl0Var = new fl0(mac);
                    }
                }
            }
        }
        ((x60) sw9Var.b).c.b(new el0(fl0Var, 2));
    }
}
