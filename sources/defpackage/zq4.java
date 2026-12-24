package defpackage;

import android.hardware.fingerprint.FingerprintManager;
import java.lang.ref.WeakReference;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;
public final class zq4 extends FingerprintManager.AuthenticationCallback {
    public final fxd a;

    public zq4(fxd fxdVar) {
        this.a = fxdVar;
    }

    @Override
    public final void onAuthenticationError(int i, CharSequence charSequence) {
        ((p70) this.a.b).c.a(i, charSequence);
    }

    @Override
    public final void onAuthenticationFailed() {
        WeakReference weakReference = ((p70) this.a.b).c.a;
        if (weakReference.get() != null && ((hm0) weakReference.get()).l) {
            hm0 hm0Var = (hm0) weakReference.get();
            px7 px7Var = hm0Var.s;
            if (px7Var == null) {
                px7Var = new px7();
                hm0Var.s = px7Var;
            }
            hm0.f(px7Var, Boolean.TRUE);
        }
    }

    @Override
    public final void onAuthenticationHelp(int i, CharSequence charSequence) {
        WeakReference weakReference = ((p70) this.a.b).c.a;
        if (weakReference.get() != null) {
            hm0 hm0Var = (hm0) weakReference.get();
            px7 px7Var = hm0Var.r;
            if (px7Var == null) {
                px7Var = new px7();
                hm0Var.r = px7Var;
            }
            hm0.f(px7Var, charSequence);
        }
    }

    @Override
    public final void onAuthenticationSucceeded(FingerprintManager.AuthenticationResult authenticationResult) {
        fxd fxdVar = this.a;
        b73 f = ar4.f(ar4.b(authenticationResult));
        fxdVar.getClass();
        cm0 cm0Var = null;
        if (f != null) {
            Cipher cipher = (Cipher) f.c;
            if (cipher != null) {
                cm0Var = new cm0(cipher);
            } else {
                Signature signature = (Signature) f.b;
                if (signature != null) {
                    cm0Var = new cm0(signature);
                } else {
                    Mac mac = (Mac) f.d;
                    if (mac != null) {
                        cm0Var = new cm0(mac);
                    }
                }
            }
        }
        ((p70) fxdVar.b).c.b(new bm0(cm0Var, 2));
    }
}
