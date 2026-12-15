package defpackage;

import android.hardware.fingerprint.FingerprintManager;
import java.lang.ref.WeakReference;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;
public final class zl4 extends FingerprintManager.AuthenticationCallback {
    public final rjd a;

    public zl4(rjd rjdVar) {
        this.a = rjdVar;
    }

    @Override
    public final void onAuthenticationError(int i, CharSequence charSequence) {
        ((e60) this.a.a).c.a(i, charSequence);
    }

    @Override
    public final void onAuthenticationFailed() {
        WeakReference weakReference = ((e60) this.a.a).c.a;
        if (weakReference.get() != null && ((wk0) weakReference.get()).l) {
            wk0 wk0Var = (wk0) weakReference.get();
            zp7 zp7Var = wk0Var.s;
            if (zp7Var == null) {
                zp7Var = new zp7();
                wk0Var.s = zp7Var;
            }
            wk0.f(zp7Var, Boolean.TRUE);
        }
    }

    @Override
    public final void onAuthenticationHelp(int i, CharSequence charSequence) {
        WeakReference weakReference = ((e60) this.a.a).c.a;
        if (weakReference.get() != null) {
            wk0 wk0Var = (wk0) weakReference.get();
            zp7 zp7Var = wk0Var.r;
            if (zp7Var == null) {
                zp7Var = new zp7();
                wk0Var.r = zp7Var;
            }
            wk0.f(zp7Var, charSequence);
        }
    }

    @Override
    public final void onAuthenticationSucceeded(FingerprintManager.AuthenticationResult authenticationResult) {
        rjd rjdVar = this.a;
        jp3 f = am4.f(am4.b(authenticationResult));
        rjdVar.getClass();
        rk0 rk0Var = null;
        if (f != null) {
            Cipher cipher = (Cipher) f.c;
            if (cipher != null) {
                rk0Var = new rk0(cipher);
            } else {
                Signature signature = (Signature) f.b;
                if (signature != null) {
                    rk0Var = new rk0(signature);
                } else {
                    Mac mac = (Mac) f.d;
                    if (mac != null) {
                        rk0Var = new rk0(mac);
                    }
                }
            }
        }
        ((e60) rjdVar.a).c.b(new qk0(rk0Var, 2));
    }
}
