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
public class wl0 extends ey4 {
    public final Handler o0 = new Handler(Looper.getMainLooper());
    public hm0 p0;

    @Override
    public final void H() {
        this.Y = true;
        if (Build.VERSION.SDK_INT == 29 && sge.b(this.p0.c())) {
            hm0 hm0Var = this.p0;
            hm0Var.o = true;
            this.o0.postDelayed(new vl0(hm0Var, (byte) 2), 250L);
        }
    }

    @Override
    public final void I() {
        this.Y = true;
        if (Build.VERSION.SDK_INT < 29 && !this.p0.m) {
            hy4 k = k();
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
                    V(10, e9f.a(n(), 10));
                }
            }
            hm0 hm0Var = this.p0;
            bm2 bm2Var = hm0Var.g;
            if (bm2Var == null) {
                bm2Var = new bm2((byte) 13, false);
                hm0Var.g = bm2Var;
            }
            CancellationSignal cancellationSignal = (CancellationSignal) bm2Var.b;
            if (cancellationSignal != null) {
                try {
                    ae1.a(cancellationSignal);
                } catch (NullPointerException e) {
                    Log.e("CancelSignalProvider", "Got NPE while canceling biometric authentication.", e);
                }
                bm2Var.b = null;
            }
            n61 n61Var = (n61) bm2Var.c;
            if (n61Var != null) {
                try {
                    n61Var.g();
                } catch (NullPointerException e2) {
                    Log.e("CancelSignalProvider", "Got NPE while canceling fingerprint authentication.", e2);
                }
                bm2Var.c = null;
            }
        }
    }

    public final void P() {
        this.p0.k = false;
        Q();
        if (!this.p0.m && t()) {
            eg0 eg0Var = new eg0(p());
            eg0Var.h(this);
            eg0Var.e(true, true);
        }
        Context n = n();
        if (n != null) {
            String str = Build.MODEL;
            if (Build.VERSION.SDK_INT == 29 && str != null) {
                for (String str2 : n.getResources().getStringArray(2130903046)) {
                    if (str.equals(str2)) {
                        hm0 hm0Var = this.p0;
                        hm0Var.n = true;
                        this.o0.postDelayed(new vl0(hm0Var, (byte) 1), 600L);
                        return;
                    }
                }
            }
        }
    }

    public final void Q() {
        this.p0.k = false;
        if (t()) {
            hz4 p = p();
            yq4 yq4Var = (yq4) p.D("androidx.biometric.FingerprintDialogFragment");
            if (yq4Var != null) {
                if (yq4Var.t()) {
                    yq4Var.O(false);
                    return;
                }
                eg0 eg0Var = new eg0(p);
                eg0Var.h(yq4Var);
                eg0Var.e(true, true);
            }
        }
    }

    public final boolean R() {
        if (Build.VERSION.SDK_INT <= 28 && sge.b(this.p0.c())) {
            return true;
        }
        return false;
    }

    public final boolean S() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            hy4 k = k();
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
            if (n == null || n.getPackageManager() == null || !ib8.a(n.getPackageManager())) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void T() {
        String str;
        hy4 k = k();
        if (k == null) {
            Log.e("BiometricFragment", "Failed to check device credential. Client FragmentActivity not found.");
            return;
        }
        KeyguardManager a = ua6.a(k);
        if (a == null) {
            U(12, q(2131689618));
            return;
        }
        hm0 hm0Var = this.p0;
        dm0 dm0Var = hm0Var.d;
        String str2 = null;
        if (dm0Var != null) {
            str = dm0Var.a;
        } else {
            str = null;
        }
        hm0Var.getClass();
        dm0 dm0Var2 = this.p0.d;
        if (dm0Var2 != null) {
            str2 = dm0Var2.b;
        }
        Intent a2 = ql0.a(a, str, str2);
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
        hm0 hm0Var = this.p0;
        if (hm0Var.m) {
            Log.v("BiometricFragment", "Error not sent to client. User is confirming their device credential.");
        } else if (!hm0Var.l) {
            Log.w("BiometricFragment", "Error not sent to client. Client is not awaiting a result.");
        } else {
            hm0Var.l = false;
            Executor executor = hm0Var.b;
            if (executor == null) {
                executor = new ul0((byte) 1);
            }
            executor.execute(new ml0(this, i, charSequence, (byte) 0));
        }
    }

    public final void W(bm0 bm0Var) {
        hm0 hm0Var = this.p0;
        if (!hm0Var.l) {
            Log.w("BiometricFragment", "Success not sent to client. Client is not awaiting a result.");
        } else {
            hm0Var.l = false;
            Executor executor = hm0Var.b;
            if (executor == null) {
                executor = new ul0((byte) 1);
            }
            executor.execute(new f25((Object) this, (Object) bm0Var, false, (byte) 3));
        }
        P();
    }

    public final void X(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = q(2131689578);
        }
        this.p0.d(2);
        hm0 hm0Var = this.p0;
        px7 px7Var = hm0Var.y;
        if (px7Var == null) {
            px7Var = new px7();
            hm0Var.y = px7Var;
        }
        hm0.f(px7Var, charSequence);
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
            hm0 hm0Var = this.p0;
            hm0Var.k = true;
            hm0Var.l = true;
            String str4 = null;
            r5 = null;
            r5 = null;
            r5 = null;
            b73 b73Var = null;
            if (S()) {
                Context applicationContext = K().getApplicationContext();
                FingerprintManager c = ar4.c(applicationContext);
                if (c != null && ar4.e(c)) {
                    FingerprintManager c2 = ar4.c(applicationContext);
                    if (c2 != null && ar4.d(c2)) {
                        i = 0;
                    } else {
                        i = 11;
                    }
                } else {
                    i = 12;
                }
                if (i != 0) {
                    U(i, e9f.a(applicationContext, i));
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
                    this.o0.postDelayed(new nl0(this, (byte) 1), 500L);
                    yq4 yq4Var = new yq4();
                    hz4 p = p();
                    yq4Var.B0 = false;
                    yq4Var.C0 = true;
                    eg0 eg0Var = new eg0(p);
                    eg0Var.o = true;
                    eg0Var.f(0, yq4Var, "androidx.biometric.FingerprintDialogFragment");
                    eg0Var.e(false, true);
                    hm0 hm0Var2 = this.p0;
                    hm0Var2.j = (byte) 0;
                    cm0 cm0Var = hm0Var2.e;
                    if (cm0Var != null) {
                        Cipher cipher = cm0Var.b;
                        if (cipher != null) {
                            b73Var = new b73(cipher);
                        } else {
                            Signature signature = cm0Var.a;
                            if (signature != null) {
                                b73Var = new b73(signature);
                            } else {
                                Mac mac = cm0Var.c;
                                if (mac != null) {
                                    b73Var = new b73(mac);
                                } else if (Build.VERSION.SDK_INT >= 30 && cm0Var.d != null) {
                                    Log.e("CryptoObjectUtils", "Identity credential is not supported by FingerprintManager.");
                                }
                            }
                        }
                    }
                    hm0 hm0Var3 = this.p0;
                    bm2 bm2Var = hm0Var3.g;
                    if (bm2Var == null) {
                        bm2Var = new bm2((byte) 13, false);
                        hm0Var3.g = bm2Var;
                    }
                    n61 n61Var = (n61) bm2Var.c;
                    if (n61Var == null) {
                        n61Var = new n61((byte) 1);
                        bm2Var.c = n61Var;
                    }
                    hm0 hm0Var4 = this.p0;
                    p70 p70Var = hm0Var4.f;
                    if (p70Var == null) {
                        p70Var = new p70(new fm0(hm0Var4));
                        hm0Var4.f = p70Var;
                    }
                    fxd fxdVar = p70Var.b;
                    if (fxdVar == null) {
                        fxdVar = new fxd(p70Var, (byte) 8);
                        p70Var.b = fxdVar;
                    }
                    try {
                        synchronized (n61Var) {
                            if (((CancellationSignal) n61Var.c) == null) {
                                CancellationSignal cancellationSignal2 = new CancellationSignal();
                                n61Var.c = cancellationSignal2;
                                if (n61Var.b) {
                                    cancellationSignal2.cancel();
                                }
                            }
                            cancellationSignal = (CancellationSignal) n61Var.c;
                        }
                        FingerprintManager c3 = ar4.c(applicationContext);
                        if (c3 != null) {
                            ar4.a(c3, ar4.g(b73Var), cancellationSignal, new zq4(fxdVar));
                            return;
                        }
                        return;
                    } catch (NullPointerException e) {
                        Log.e("BiometricFragment", "Got NPE while authenticating with fingerprint.", e);
                        U(1, e9f.a(applicationContext, 1));
                        return;
                    }
                } else {
                    return;
                }
            }
            BiometricPrompt.Builder d = rl0.d(K().getApplicationContext());
            hm0 hm0Var5 = this.p0;
            dm0 dm0Var = hm0Var5.d;
            if (dm0Var != null) {
                str = dm0Var.a;
            } else {
                str = null;
            }
            hm0Var5.getClass();
            dm0 dm0Var2 = this.p0.d;
            if (dm0Var2 != null) {
                str2 = dm0Var2.b;
            } else {
                str2 = null;
            }
            if (str != null) {
                rl0.g(d, str);
            }
            if (str2 != null) {
                rl0.e(d, str2);
            }
            hm0 hm0Var6 = this.p0;
            String str7 = hm0Var6.i;
            if (str7 != null) {
                str4 = str7;
            } else {
                dm0 dm0Var3 = hm0Var6.d;
                if (dm0Var3 != null && (str4 = dm0Var3.c) == null) {
                    str4 = "";
                }
            }
            if (!TextUtils.isEmpty(str4)) {
                Executor executor = this.p0.b;
                if (executor == null) {
                    executor = new ul0((byte) 1);
                }
                hm0 hm0Var7 = this.p0;
                gm0 gm0Var = hm0Var7.h;
                if (gm0Var == null) {
                    gm0Var = new gm0(hm0Var7);
                    hm0Var7.h = gm0Var;
                }
                rl0.f(d, str4, executor, gm0Var);
            }
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 29) {
                dm0 dm0Var4 = this.p0.d;
                sl0.a(d, true);
            }
            int c4 = this.p0.c();
            if (i2 >= 30) {
                tl0.a(d, c4);
            } else if (i2 >= 29) {
                sl0.b(d, sge.b(c4));
            }
            BiometricPrompt c5 = rl0.c(d);
            Context n = n();
            BiometricPrompt.CryptoObject b = o5f.b(this.p0.e);
            hm0 hm0Var8 = this.p0;
            bm2 bm2Var2 = hm0Var8.g;
            if (bm2Var2 == null) {
                bm2Var2 = new bm2((byte) 13, false);
                hm0Var8.g = bm2Var2;
            }
            CancellationSignal cancellationSignal3 = (CancellationSignal) bm2Var2.b;
            if (cancellationSignal3 == null) {
                cancellationSignal3 = ae1.b();
                bm2Var2.b = cancellationSignal3;
            }
            ul0 ul0Var = new ul0((byte) 0);
            hm0 hm0Var9 = this.p0;
            p70 p70Var2 = hm0Var9.f;
            if (p70Var2 == null) {
                p70Var2 = new p70(new fm0(hm0Var9));
                hm0Var9.f = p70Var2;
            }
            BiometricPrompt$AuthenticationCallback biometricPrompt$AuthenticationCallback = p70Var2.a;
            if (biometricPrompt$AuthenticationCallback == null) {
                biometricPrompt$AuthenticationCallback = m70.a(p70Var2.c);
                p70Var2.a = biometricPrompt$AuthenticationCallback;
            }
            try {
                if (b == null) {
                    rl0.b(c5, cancellationSignal3, ul0Var, biometricPrompt$AuthenticationCallback);
                } else {
                    rl0.a(c5, b, cancellationSignal3, ul0Var, biometricPrompt$AuthenticationCallback);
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
                W(new bm0(null, 1));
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
        hm0 hm0Var = (hm0) new r39(k()).x(hm0.class);
        this.p0 = hm0Var;
        px7 px7Var = hm0Var.p;
        if (px7Var == null) {
            px7Var = new px7();
            hm0Var.p = px7Var;
        }
        px7Var.d(this, new ol0(this, (byte) 0));
        hm0 hm0Var2 = this.p0;
        px7 px7Var2 = hm0Var2.q;
        if (px7Var2 == null) {
            px7Var2 = new px7();
            hm0Var2.q = px7Var2;
        }
        px7Var2.d(this, new pl0(this, (byte) 0));
        hm0 hm0Var3 = this.p0;
        px7 px7Var3 = hm0Var3.r;
        if (px7Var3 == null) {
            px7Var3 = new px7();
            hm0Var3.r = px7Var3;
        }
        px7Var3.d(this, new fxd(this, (byte) 10));
        hm0 hm0Var4 = this.p0;
        px7 px7Var4 = hm0Var4.s;
        if (px7Var4 == null) {
            px7Var4 = new px7();
            hm0Var4.s = px7Var4;
        }
        px7Var4.d(this, new n4a(this, (byte) 10));
        hm0 hm0Var5 = this.p0;
        px7 px7Var5 = hm0Var5.t;
        if (px7Var5 == null) {
            px7Var5 = new px7();
            hm0Var5.t = px7Var5;
        }
        px7Var5.d(this, new ol0(this, (byte) 1));
        hm0 hm0Var6 = this.p0;
        px7 px7Var6 = hm0Var6.v;
        if (px7Var6 == null) {
            px7Var6 = new px7();
            hm0Var6.v = px7Var6;
        }
        px7Var6.d(this, new pl0(this, (byte) 1));
    }
}
