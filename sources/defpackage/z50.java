package defpackage;

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
import android.os.Build;
import android.security.identity.IdentityCredential;
import java.lang.ref.WeakReference;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;
public final class z50 extends BiometricPrompt$AuthenticationCallback {
    public final c60 a;

    public z50(c60 c60Var) {
        this.a = c60Var;
    }

    public void onAuthenticationError(int i, CharSequence charSequence) {
        this.a.a(i, charSequence);
    }

    public void onAuthenticationFailed() {
        WeakReference weakReference = ((uk0) this.a).a;
        if (weakReference.get() != null && ((wk0) weakReference.get()).l) {
            wk0 wk0Var = (wk0) weakReference.get();
            dp7 dp7Var = wk0Var.s;
            if (dp7Var == null) {
                dp7Var = new dp7();
                wk0Var.s = dp7Var;
            }
            wk0.f(dp7Var, Boolean.TRUE);
        }
    }

    public void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        BiometricPrompt.CryptoObject cryptoObject;
        IdentityCredential b;
        rk0 rk0Var = null;
        if (authenticationResult != null && (cryptoObject = authenticationResult.getCryptoObject()) != null) {
            Cipher d = p63.d(cryptoObject);
            if (d != null) {
                rk0Var = new rk0(d);
            } else {
                Signature f = p63.f(cryptoObject);
                if (f != null) {
                    rk0Var = new rk0(f);
                } else {
                    Mac e = p63.e(cryptoObject);
                    if (e != null) {
                        rk0Var = new rk0(e);
                    } else if (Build.VERSION.SDK_INT >= 30 && (b = q63.b(cryptoObject)) != null) {
                        rk0Var = new rk0(b);
                    }
                }
            }
        }
        int i = Build.VERSION.SDK_INT;
        int i2 = -1;
        if (i >= 30) {
            if (authenticationResult != null) {
                i2 = b60.a(authenticationResult);
            }
        } else if (i != 29) {
            i2 = 2;
        }
        this.a.b(new qk0(rk0Var, i2));
    }

    public void onAuthenticationHelp(int i, CharSequence charSequence) {
    }
}
