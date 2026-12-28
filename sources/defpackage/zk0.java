package defpackage;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
import android.hardware.fingerprint.FingerprintManager;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import java.security.Signature;
import java.util.concurrent.Executor;
import javax.crypto.Cipher;
import javax.crypto.Mac;
public class zk0 extends zt4 {
    public final Handler o0 = new Handler(Looper.getMainLooper());
    public kl0 p0;

    @Override
    public final void H() {
        this.Y = true;
        if (Build.VERSION.SDK_INT == 29 && rqg.b(this.p0.c())) {
            kl0 kl0Var = this.p0;
            kl0Var.o = true;
            this.o0.postDelayed(new yk0(kl0Var, (byte) 2), 250L);
        }
    }

    @Override
    public final void I() {
        this.Y = true;
        if (Build.VERSION.SDK_INT < 29 && !this.p0.m) {
            cu4 k = k();
            if (k == null || !k.isChangingConfigurations()) {
                O(0);
            }
        }
    }

    public final void O(int i) {
        if (i == 3 || !this.p0.o) {
            if (S()) {
                this.p0.j = i;
                if (i == 1) {
                    V(10, akh.a(n(), 10));
                }
            }
            kl0 kl0Var = this.p0;
            fj2 fj2Var = kl0Var.g;
            if (fj2Var == null) {
                fj2Var = new fj2((byte) 14, false);
                kl0Var.g = fj2Var;
            }
            CancellationSignal cancellationSignal = (CancellationSignal) fj2Var.b;
            if (cancellationSignal != null) {
                try {
                    mc1.a(cancellationSignal);
                } catch (NullPointerException e) {
                    Log.e("CancelSignalProvider", "Got NPE while canceling biometric authentication.", e);
                }
                fj2Var.b = null;
            }
            e51 e51Var = (e51) fj2Var.c;
            if (e51Var != null) {
                try {
                    e51Var.i();
                } catch (NullPointerException e2) {
                    Log.e("CancelSignalProvider", "Got NPE while canceling fingerprint authentication.", e2);
                }
                fj2Var.c = null;
            }
        }
    }

    public final void P() {
        this.p0.k = false;
        Q();
        if (!this.p0.m && t()) {
            jf0 jf0Var = new jf0(p());
            jf0Var.h(this);
            jf0Var.e(true, true);
        }
        Context n = n();
        if (n != null) {
            String str = Build.MODEL;
            if (Build.VERSION.SDK_INT == 29 && str != null) {
                for (String str2 : n.getResources().getStringArray(2130903046)) {
                    if (str.equals(str2)) {
                        kl0 kl0Var = this.p0;
                        kl0Var.n = true;
                        this.o0.postDelayed(new yk0(kl0Var, (byte) 1), 600L);
                        return;
                    }
                }
            }
        }
    }

    public final void Q() {
        this.p0.k = false;
        if (t()) {
            bv4 p = p();
            vm4 vm4Var = (vm4) p.D("androidx.biometric.FingerprintDialogFragment");
            if (vm4Var != null) {
                if (vm4Var.t()) {
                    vm4Var.O(false);
                    return;
                }
                jf0 jf0Var = new jf0(p);
                jf0Var.h(vm4Var);
                jf0Var.e(true, true);
            }
        }
    }

    public final boolean R() {
        if (Build.VERSION.SDK_INT <= 28 && rqg.b(this.p0.c())) {
            return true;
        }
        return false;
    }

    public final boolean S() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            cu4 k = k();
            if (k != null && this.p0.e != null) {
                String str = Build.MANUFACTURER;
                String str2 = Build.MODEL;
                if (i == 28) {
                    if (str != null) {
                        for (String str3 : k.getResources().getStringArray(2130903045)) {
                            if (str.equalsIgnoreCase(str3)) {
                                break;
                            }
                        }
                    }
                    String str4 = Build.MODEL;
                    if (str4 != null) {
                        for (String str5 : k.getResources().getStringArray(2130903044)) {
                            if (!str4.startsWith(str5)) {
                            }
                        }
                    }
                }
            }
            if (Build.VERSION.SDK_INT != 28) {
                return false;
            }
            Context n = n();
            if (n == null || n.getPackageManager() == null || !l38.a(n.getPackageManager())) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void T() {
        String str;
        cu4 k = k();
        if (k == null) {
            Log.e("BiometricFragment", "Failed to check device credential. Client FragmentActivity not found.");
            return;
        }
        KeyguardManager a = p46.a(k);
        if (a == null) {
            U(12, q(2131689618));
            return;
        }
        kl0 kl0Var = this.p0;
        gl0 gl0Var = kl0Var.d;
        String str2 = null;
        if (gl0Var != null) {
            str = gl0Var.a;
        } else {
            str = null;
        }
        kl0Var.getClass();
        gl0 gl0Var2 = this.p0.d;
        if (gl0Var2 != null) {
            str2 = gl0Var2.b;
        }
        Intent a2 = tk0.a(a, str, str2);
        if (a2 == null) {
            U(14, q(2131689617));
            return;
        }
        this.p0.m = true;
        if (S()) {
            Q();
        }
        a2.setFlags(134742016);
        startActivityForResult(a2, 1);
    }

    public final void U(int i, CharSequence charSequence) {
        V(i, charSequence);
        P();
    }

    public final void V(int i, CharSequence charSequence) {
        kl0 kl0Var = this.p0;
        if (kl0Var.m) {
            Log.v("BiometricFragment", "Error not sent to client. User is confirming their device credential.");
        } else if (!kl0Var.l) {
            Log.w("BiometricFragment", "Error not sent to client. Client is not awaiting a result.");
        } else {
            kl0Var.l = false;
            Executor executor = kl0Var.b;
            if (executor == null) {
                executor = new xk0((byte) 1);
            }
            executor.execute(new pk0(this, i, charSequence, (byte) 0));
        }
    }

    public final void W(el0 el0Var) {
        kl0 kl0Var = this.p0;
        if (!kl0Var.l) {
            Log.w("BiometricFragment", "Success not sent to client. Client is not awaiting a result.");
        } else {
            kl0Var.l = false;
            Executor executor = kl0Var.b;
            if (executor == null) {
                executor = new xk0((byte) 1);
            }
            executor.execute(new zx4((Object) this, (Object) el0Var, false, (byte) 3));
        }
        P();
    }

    public final void X(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = q(2131689578);
        }
        this.p0.d(2);
        kl0 kl0Var = this.p0;
        hq7 hq7Var = kl0Var.y;
        if (hq7Var == null) {
            hq7Var = new hq7();
            kl0Var.y = hq7Var;
        }
        kl0.f(hq7Var, charSequence);
    }

    public final void Y() {
        String str;
        String str2;
        String str3;
        int i;
        CancellationSignal cancellationSignal;
        if (!this.p0.k) {
            if (n() == null) {
                Log.w("BiometricFragment", "Not showing biometric prompt. Context is null.");
                return;
            }
            kl0 kl0Var = this.p0;
            kl0Var.k = true;
            kl0Var.l = true;
            String str4 = null;
            r5 = null;
            r5 = null;
            r5 = null;
            bl2 bl2Var = null;
            if (S()) {
                Context applicationContext = K().getApplicationContext();
                FingerprintManager c = xm4.c(applicationContext);
                if (c != null && xm4.e(c)) {
                    FingerprintManager c2 = xm4.c(applicationContext);
                    if (c2 != null && xm4.d(c2)) {
                        i = 0;
                    } else {
                        i = 11;
                    }
                } else {
                    i = 12;
                }
                if (i != 0) {
                    U(i, akh.a(applicationContext, i));
                    return;
                } else if (t()) {
                    this.p0.u = true;
                    String str5 = Build.MODEL;
                    if (Build.VERSION.SDK_INT == 28 && str5 != null) {
                        for (String str6 : applicationContext.getResources().getStringArray(2130903047)) {
                            if (str5.startsWith(str6)) {
                                break;
                            }
                        }
                    }
                    this.o0.postDelayed(new qk0(this, (byte) 1), 500L);
                    vm4 vm4Var = new vm4();
                    bv4 p = p();
                    vm4Var.B0 = false;
                    vm4Var.C0 = true;
                    jf0 jf0Var = new jf0(p);
                    jf0Var.o = true;
                    jf0Var.f(0, vm4Var, "androidx.biometric.FingerprintDialogFragment");
                    jf0Var.e(false, true);
                    kl0 kl0Var2 = this.p0;
                    kl0Var2.j = (byte) 0;
                    fl0 fl0Var = kl0Var2.e;
                    if (fl0Var != null) {
                        Cipher cipher = fl0Var.b;
                        if (cipher != null) {
                            bl2Var = new bl2(cipher);
                        } else {
                            Signature signature = fl0Var.a;
                            if (signature != null) {
                                bl2Var = new bl2(signature);
                            } else {
                                Mac mac = fl0Var.c;
                                if (mac != null) {
                                    bl2Var = new bl2(mac);
                                } else if (Build.VERSION.SDK_INT >= 30 && fl0Var.d != null) {
                                    Log.e("CryptoObjectUtils", "Identity credential is not supported by FingerprintManager.");
                                }
                            }
                        }
                    }
                    kl0 kl0Var3 = this.p0;
                    fj2 fj2Var = kl0Var3.g;
                    if (fj2Var == null) {
                        fj2Var = new fj2((byte) 14, false);
                        kl0Var3.g = fj2Var;
                    }
                    e51 e51Var = (e51) fj2Var.c;
                    if (e51Var == null) {
                        e51Var = new e51((byte) 1);
                        fj2Var.c = e51Var;
                    }
                    kl0 kl0Var4 = this.p0;
                    x60 x60Var = kl0Var4.f;
                    if (x60Var == null) {
                        x60Var = new x60(new il0(kl0Var4));
                        kl0Var4.f = x60Var;
                    }
                    yu9 yu9Var = x60Var.b;
                    if (yu9Var == null) {
                        yu9Var = new yu9(x60Var, (byte) 8);
                        x60Var.b = yu9Var;
                    }
                    try {
                        synchronized (e51Var) {
                            if (((CancellationSignal) e51Var.c) == null) {
                                CancellationSignal cancellationSignal2 = new CancellationSignal();
                                e51Var.c = cancellationSignal2;
                                if (e51Var.b) {
                                    cancellationSignal2.cancel();
                                }
                            }
                            cancellationSignal = (CancellationSignal) e51Var.c;
                        }
                        FingerprintManager c3 = xm4.c(applicationContext);
                        if (c3 != null) {
                            xm4.a(c3, xm4.g(bl2Var), cancellationSignal, new wm4(yu9Var));
                            return;
                        }
                        return;
                    } catch (NullPointerException e) {
                        Log.e("BiometricFragment", "Got NPE while authenticating with fingerprint.", e);
                        U(1, akh.a(applicationContext, 1));
                        return;
                    }
                } else {
                    return;
                }
            }
            BiometricPrompt.Builder d = uk0.d(K().getApplicationContext());
            kl0 kl0Var5 = this.p0;
            gl0 gl0Var = kl0Var5.d;
            if (gl0Var != null) {
                str = gl0Var.a;
            } else {
                str = null;
            }
            kl0Var5.getClass();
            gl0 gl0Var2 = this.p0.d;
            if (gl0Var2 != null) {
                str2 = gl0Var2.b;
            } else {
                str2 = null;
            }
            if (str != null) {
                uk0.g(d, str);
            }
            if (str2 != null) {
                uk0.e(d, str2);
            }
            kl0 kl0Var6 = this.p0;
            String str7 = kl0Var6.i;
            if (str7 != null) {
                str4 = str7;
            } else {
                gl0 gl0Var3 = kl0Var6.d;
                if (gl0Var3 != null && (str4 = gl0Var3.c) == null) {
                    str4 = "";
                }
            }
            if (!TextUtils.isEmpty(str4)) {
                Executor executor = this.p0.b;
                if (executor == null) {
                    executor = new xk0((byte) 1);
                }
                kl0 kl0Var7 = this.p0;
                jl0 jl0Var = kl0Var7.h;
                if (jl0Var == null) {
                    jl0Var = new jl0(kl0Var7);
                    kl0Var7.h = jl0Var;
                }
                uk0.f(d, str4, executor, jl0Var);
            }
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 29) {
                gl0 gl0Var4 = this.p0.d;
                vk0.a(d, true);
            }
            int c4 = this.p0.c();
            if (i2 >= 30) {
                wk0.a(d, c4);
            } else if (i2 >= 29) {
                vk0.b(d, rqg.b(c4));
            }
            BiometricPrompt c5 = uk0.c(d);
            Context n = n();
            BiometricPrompt.CryptoObject b = tfh.b(this.p0.e);
            kl0 kl0Var8 = this.p0;
            fj2 fj2Var2 = kl0Var8.g;
            if (fj2Var2 == null) {
                fj2Var2 = new fj2((byte) 14, false);
                kl0Var8.g = fj2Var2;
            }
            CancellationSignal cancellationSignal3 = (CancellationSignal) fj2Var2.b;
            if (cancellationSignal3 == null) {
                cancellationSignal3 = mc1.b();
                fj2Var2.b = cancellationSignal3;
            }
            xk0 xk0Var = new xk0((byte) 0);
            kl0 kl0Var9 = this.p0;
            x60 x60Var2 = kl0Var9.f;
            if (x60Var2 == null) {
                x60Var2 = new x60(new il0(kl0Var9));
                kl0Var9.f = x60Var2;
            }
            BiometricPrompt$AuthenticationCallback biometricPrompt$AuthenticationCallback = x60Var2.a;
            if (biometricPrompt$AuthenticationCallback == null) {
                biometricPrompt$AuthenticationCallback = u60.a(x60Var2.c);
                x60Var2.a = biometricPrompt$AuthenticationCallback;
            }
            try {
                if (b == null) {
                    uk0.b(c5, cancellationSignal3, xk0Var, biometricPrompt$AuthenticationCallback);
                } else {
                    uk0.a(c5, b, cancellationSignal3, xk0Var, biometricPrompt$AuthenticationCallback);
                }
            } catch (NullPointerException e2) {
                Log.e("BiometricFragment", "Got NPE while authenticating with biometric prompt.", e2);
                if (n != null) {
                    str3 = n.getString(2131689578);
                } else {
                    str3 = "";
                }
                U(1, str3);
            }
        }
    }

    @Override
    public final void x(int i, int i2, Intent intent) {
        super.x(i, i2, intent);
        if (i == 1) {
            this.p0.m = false;
            if (i2 == -1) {
                W(new el0(null, 1));
            } else {
                U(10, q(2131689619));
            }
        }
    }

    @Override
    public final void z(Bundle bundle) {
        super.z(bundle);
        if (k() == null) {
            return;
        }
        kl0 kl0Var = (kl0) new ph8(k()).K1(kl0.class);
        this.p0 = kl0Var;
        hq7 hq7Var = kl0Var.p;
        if (hq7Var == null) {
            hq7Var = new hq7();
            kl0Var.p = hq7Var;
        }
        hq7Var.d(this, new rk0(this, (byte) 0));
        kl0 kl0Var2 = this.p0;
        hq7 hq7Var2 = kl0Var2.q;
        if (hq7Var2 == null) {
            hq7Var2 = new hq7();
            kl0Var2.q = hq7Var2;
        }
        hq7Var2.d(this, new sk0(this, (byte) 0));
        kl0 kl0Var3 = this.p0;
        hq7 hq7Var3 = kl0Var3.r;
        if (hq7Var3 == null) {
            hq7Var3 = new hq7();
            kl0Var3.r = hq7Var3;
        }
        hq7Var3.d(this, new yu9(this, (byte) 10));
        kl0 kl0Var4 = this.p0;
        hq7 hq7Var4 = kl0Var4.s;
        if (hq7Var4 == null) {
            hq7Var4 = new hq7();
            kl0Var4.s = hq7Var4;
        }
        hq7Var4.d(this, new i75(this, (byte) 11));
        kl0 kl0Var5 = this.p0;
        hq7 hq7Var5 = kl0Var5.t;
        if (hq7Var5 == null) {
            hq7Var5 = new hq7();
            kl0Var5.t = hq7Var5;
        }
        hq7Var5.d(this, new rk0(this, (byte) 1));
        kl0 kl0Var6 = this.p0;
        hq7 hq7Var6 = kl0Var6.v;
        if (hq7Var6 == null) {
            hq7Var6 = new hq7();
            kl0Var6.v = hq7Var6;
        }
        hq7Var6.d(this, new sk0(this, (byte) 1));
    }
}
