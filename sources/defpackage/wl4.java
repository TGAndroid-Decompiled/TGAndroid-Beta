package defpackage;

import android.hardware.fingerprint.FingerprintManager;
import java.lang.ref.WeakReference;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;
public final class wl4 extends FingerprintManager.AuthenticationCallback {
    public final mnd a;

    public wl4(mnd mndVar) {
        this.a = mndVar;
    }

    @Override
    public final void onAuthenticationError(int i, CharSequence charSequence) {
        ((e60) this.a.b).c.a(i, charSequence);
    }

    @Override
    public final void onAuthenticationFailed() {
        WeakReference weakReference = ((e60) this.a.b).c.a;
        if (weakReference.get() != null && ((vk0) weakReference.get()).l) {
            vk0 vk0Var = (vk0) weakReference.get();
            hr7 hr7Var = vk0Var.s;
            if (hr7Var == null) {
                hr7Var = new hr7();
                vk0Var.s = hr7Var;
            }
            vk0.f(hr7Var, Boolean.TRUE);
        }
    }

    @Override
    public final void onAuthenticationHelp(int i, CharSequence charSequence) {
        WeakReference weakReference = ((e60) this.a.b).c.a;
        if (weakReference.get() != null) {
            vk0 vk0Var = (vk0) weakReference.get();
            hr7 hr7Var = vk0Var.r;
            if (hr7Var == null) {
                hr7Var = new hr7();
                vk0Var.r = hr7Var;
            }
            vk0.f(hr7Var, charSequence);
        }
    }

    @Override
    public final void onAuthenticationSucceeded(FingerprintManager.AuthenticationResult authenticationResult) {
        mnd mndVar = this.a;
        ue3 f = xl4.f(xl4.b(authenticationResult));
        mndVar.getClass();
        qk0 qk0Var = null;
        if (f != null) {
            Cipher cipher = (Cipher) f.c;
            if (cipher != null) {
                qk0Var = new qk0(cipher);
            } else {
                Signature signature = (Signature) f.b;
                if (signature != null) {
                    qk0Var = new qk0(signature);
                } else {
                    Mac mac = (Mac) f.d;
                    if (mac != null) {
                        qk0Var = new qk0(mac);
                    }
                }
            }
        }
        ((e60) mndVar.b).c.b(new pk0(qk0Var, 2));
    }
}
