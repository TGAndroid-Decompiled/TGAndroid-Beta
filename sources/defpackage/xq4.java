package defpackage;

import android.hardware.fingerprint.FingerprintManager;
import java.lang.ref.WeakReference;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;
public final class xq4 extends FingerprintManager.AuthenticationCallback {
    public final wvd a;

    public xq4(wvd wvdVar) {
        this.a = wvdVar;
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
            bx7 bx7Var = hm0Var.s;
            if (bx7Var == null) {
                bx7Var = new bx7();
                hm0Var.s = bx7Var;
            }
            hm0.f(bx7Var, Boolean.TRUE);
        }
    }

    @Override
    public final void onAuthenticationHelp(int i, CharSequence charSequence) {
        WeakReference weakReference = ((p70) this.a.b).c.a;
        if (weakReference.get() != null) {
            hm0 hm0Var = (hm0) weakReference.get();
            bx7 bx7Var = hm0Var.r;
            if (bx7Var == null) {
                bx7Var = new bx7();
                hm0Var.r = bx7Var;
            }
            hm0.f(bx7Var, charSequence);
        }
    }

    @Override
    public final void onAuthenticationSucceeded(FingerprintManager.AuthenticationResult authenticationResult) {
        wvd wvdVar = this.a;
        z63 f = yq4.f(yq4.b(authenticationResult));
        wvdVar.getClass();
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
        ((p70) wvdVar.b).c.b(new bm0(cm0Var, 2));
    }
}
