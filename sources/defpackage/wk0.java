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
public class wk0 extends ax4 {
    public final Handler o0 = new Handler(Looper.getMainLooper());
    public hl0 p0;

    @Override
    public final void H() {
        this.Y = true;
        if (Build.VERSION.SDK_INT == 29 && bee.b(this.p0.c())) {
            hl0 hl0Var = this.p0;
            hl0Var.o = true;
            this.o0.postDelayed(new vk0(hl0Var, (byte) 2), 250L);
        }
    }

    @Override
    public final void I() {
        this.Y = true;
        if (Build.VERSION.SDK_INT < 29 && !this.p0.m) {
            dx4 k = k();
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
                    V(10, r6f.a(n(), 10));
                }
            }
            hl0 hl0Var = this.p0;
            o97 o97Var = hl0Var.g;
            if (o97Var == null) {
                o97Var = new o97((byte) 12);
                hl0Var.g = o97Var;
            }
            CancellationSignal cancellationSignal = (CancellationSignal) o97Var.a;
            if (cancellationSignal != null) {
                try {
                    bd1.a(cancellationSignal);
                } catch (NullPointerException e) {
                    Log.e("CancelSignalProvider", "Got NPE while canceling biometric authentication.", e);
                }
                o97Var.a = null;
            }
            n51 n51Var = (n51) o97Var.b;
            if (n51Var != null) {
                try {
                    n51Var.g();
                } catch (NullPointerException e2) {
                    Log.e("CancelSignalProvider", "Got NPE while canceling fingerprint authentication.", e2);
                }
                o97Var.b = null;
            }
        }
    }

    public final void P() {
        this.p0.k = false;
        Q();
        if (!this.p0.m && t()) {
            ef0 ef0Var = new ef0(p());
            ef0Var.h(this);
            ef0Var.e(true, true);
        }
        Context n = n();
        if (n != null) {
            String str = Build.MODEL;
            if (Build.VERSION.SDK_INT == 29 && str != null) {
                for (String str2 : n.getResources().getStringArray(2130903046)) {
                    if (str.equals(str2)) {
                        hl0 hl0Var = this.p0;
                        hl0Var.n = true;
                        this.o0.postDelayed(new vk0(hl0Var, (byte) 1), 600L);
                        return;
                    }
                }
            }
        }
    }

    public final void Q() {
        this.p0.k = false;
        if (t()) {
            dy4 p = p();
            sp4 sp4Var = (sp4) p.D("androidx.biometric.FingerprintDialogFragment");
            if (sp4Var != null) {
                if (sp4Var.t()) {
                    sp4Var.O(false);
                    return;
                }
                ef0 ef0Var = new ef0(p);
                ef0Var.h(sp4Var);
                ef0Var.e(true, true);
            }
        }
    }

    public final boolean R() {
        if (Build.VERSION.SDK_INT <= 28 && bee.b(this.p0.c())) {
            return true;
        }
        return false;
    }

    public final boolean S() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            dx4 k = k();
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
            if (n == null || n.getPackageManager() == null || !t98.a(n.getPackageManager())) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void T() {
        String str;
        dx4 k = k();
        if (k == null) {
            Log.e("BiometricFragment", "Failed to check device credential. Client FragmentActivity not found.");
            return;
        }
        KeyguardManager a = m96.a(k);
        if (a == null) {
            U(12, q(2131689618));
            return;
        }
        hl0 hl0Var = this.p0;
        dl0 dl0Var = hl0Var.d;
        String str2 = null;
        if (dl0Var != null) {
            str = dl0Var.a;
        } else {
            str = null;
        }
        hl0Var.getClass();
        dl0 dl0Var2 = this.p0.d;
        if (dl0Var2 != null) {
            str2 = dl0Var2.b;
        }
        Intent a2 = qk0.a(a, str, str2);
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
        hl0 hl0Var = this.p0;
        if (hl0Var.m) {
            Log.v("BiometricFragment", "Error not sent to client. User is confirming their device credential.");
        } else if (!hl0Var.l) {
            Log.w("BiometricFragment", "Error not sent to client. Client is not awaiting a result.");
        } else {
            hl0Var.l = false;
            Executor executor = hl0Var.b;
            if (executor == null) {
                executor = new uk0((byte) 1);
            }
            executor.execute(new mk0(this, i, charSequence, (byte) 0));
        }
    }

    public final void W(bl0 bl0Var) {
        hl0 hl0Var = this.p0;
        if (!hl0Var.l) {
            Log.w("BiometricFragment", "Success not sent to client. Client is not awaiting a result.");
        } else {
            hl0Var.l = false;
            Executor executor = hl0Var.b;
            if (executor == null) {
                executor = new uk0((byte) 1);
            }
            executor.execute(new a15((Object) this, (Object) bl0Var, false, (byte) 3));
        }
        P();
    }

    public final void X(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = q(2131689578);
        }
        this.p0.d(2);
        hl0 hl0Var = this.p0;
        ew7 ew7Var = hl0Var.y;
        if (ew7Var == null) {
            ew7Var = new ew7();
            hl0Var.y = ew7Var;
        }
        hl0.f(ew7Var, charSequence);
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
            hl0 hl0Var = this.p0;
            hl0Var.k = true;
            hl0Var.l = true;
            String str4 = null;
            r5 = null;
            r5 = null;
            r5 = null;
            re3 re3Var = null;
            if (S()) {
                Context applicationContext = K().getApplicationContext();
                FingerprintManager c = up4.c(applicationContext);
                if (c != null && up4.e(c)) {
                    FingerprintManager c2 = up4.c(applicationContext);
                    if (c2 != null && up4.d(c2)) {
                        i = 0;
                    } else {
                        i = 11;
                    }
                } else {
                    i = 12;
                }
                if (i != 0) {
                    U(i, r6f.a(applicationContext, i));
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
                    this.o0.postDelayed(new nk0(this, (byte) 1), 500L);
                    sp4 sp4Var = new sp4();
                    dy4 p = p();
                    sp4Var.B0 = false;
                    sp4Var.C0 = true;
                    ef0 ef0Var = new ef0(p);
                    ef0Var.o = true;
                    ef0Var.f(0, sp4Var, "androidx.biometric.FingerprintDialogFragment");
                    ef0Var.e(false, true);
                    hl0 hl0Var2 = this.p0;
                    hl0Var2.j = (byte) 0;
                    cl0 cl0Var = hl0Var2.e;
                    if (cl0Var != null) {
                        Cipher cipher = cl0Var.b;
                        if (cipher != null) {
                            re3Var = new re3(cipher);
                        } else {
                            Signature signature = cl0Var.a;
                            if (signature != null) {
                                re3Var = new re3(signature);
                            } else {
                                Mac mac = cl0Var.c;
                                if (mac != null) {
                                    re3Var = new re3(mac);
                                } else if (Build.VERSION.SDK_INT >= 30 && cl0Var.d != null) {
                                    Log.e("CryptoObjectUtils", "Identity credential is not supported by FingerprintManager.");
                                }
                            }
                        }
                    }
                    hl0 hl0Var3 = this.p0;
                    o97 o97Var = hl0Var3.g;
                    if (o97Var == null) {
                        o97Var = new o97((byte) 12);
                        hl0Var3.g = o97Var;
                    }
                    n51 n51Var = (n51) o97Var.b;
                    if (n51Var == null) {
                        n51Var = new n51((byte) 1);
                        o97Var.b = n51Var;
                    }
                    hl0 hl0Var4 = this.p0;
                    p60 p60Var = hl0Var4.f;
                    if (p60Var == null) {
                        p60Var = new p60(new fl0(hl0Var4));
                        hl0Var4.f = p60Var;
                    }
                    sud sudVar = p60Var.b;
                    if (sudVar == null) {
                        sudVar = new sud(p60Var, (byte) 8);
                        p60Var.b = sudVar;
                    }
                    try {
                        synchronized (n51Var) {
                            if (((CancellationSignal) n51Var.c) == null) {
                                CancellationSignal cancellationSignal2 = new CancellationSignal();
                                n51Var.c = cancellationSignal2;
                                if (n51Var.b) {
                                    cancellationSignal2.cancel();
                                }
                            }
                            cancellationSignal = (CancellationSignal) n51Var.c;
                        }
                        FingerprintManager c3 = up4.c(applicationContext);
                        if (c3 != null) {
                            up4.a(c3, up4.g(re3Var), cancellationSignal, new tp4(sudVar));
                            return;
                        }
                        return;
                    } catch (NullPointerException e) {
                        Log.e("BiometricFragment", "Got NPE while authenticating with fingerprint.", e);
                        U(1, r6f.a(applicationContext, 1));
                        return;
                    }
                } else {
                    return;
                }
            }
            BiometricPrompt.Builder d = rk0.d(K().getApplicationContext());
            hl0 hl0Var5 = this.p0;
            dl0 dl0Var = hl0Var5.d;
            if (dl0Var != null) {
                str = dl0Var.a;
            } else {
                str = null;
            }
            hl0Var5.getClass();
            dl0 dl0Var2 = this.p0.d;
            if (dl0Var2 != null) {
                str2 = dl0Var2.b;
            } else {
                str2 = null;
            }
            if (str != null) {
                rk0.g(d, str);
            }
            if (str2 != null) {
                rk0.e(d, str2);
            }
            hl0 hl0Var6 = this.p0;
            String str7 = hl0Var6.i;
            if (str7 != null) {
                str4 = str7;
            } else {
                dl0 dl0Var3 = hl0Var6.d;
                if (dl0Var3 != null && (str4 = dl0Var3.c) == null) {
                    str4 = "";
                }
            }
            if (!TextUtils.isEmpty(str4)) {
                Executor executor = this.p0.b;
                if (executor == null) {
                    executor = new uk0((byte) 1);
                }
                hl0 hl0Var7 = this.p0;
                gl0 gl0Var = hl0Var7.h;
                if (gl0Var == null) {
                    gl0Var = new gl0(hl0Var7);
                    hl0Var7.h = gl0Var;
                }
                rk0.f(d, str4, executor, gl0Var);
            }
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 29) {
                dl0 dl0Var4 = this.p0.d;
                sk0.a(d, true);
            }
            int c4 = this.p0.c();
            if (i2 >= 30) {
                tk0.a(d, c4);
            } else if (i2 >= 29) {
                sk0.b(d, bee.b(c4));
            }
            BiometricPrompt c5 = rk0.c(d);
            Context n = n();
            BiometricPrompt.CryptoObject b = b3f.b(this.p0.e);
            hl0 hl0Var8 = this.p0;
            o97 o97Var2 = hl0Var8.g;
            if (o97Var2 == null) {
                o97Var2 = new o97((byte) 12);
                hl0Var8.g = o97Var2;
            }
            CancellationSignal cancellationSignal3 = (CancellationSignal) o97Var2.a;
            if (cancellationSignal3 == null) {
                cancellationSignal3 = bd1.b();
                o97Var2.a = cancellationSignal3;
            }
            uk0 uk0Var = new uk0((byte) 0);
            hl0 hl0Var9 = this.p0;
            p60 p60Var2 = hl0Var9.f;
            if (p60Var2 == null) {
                p60Var2 = new p60(new fl0(hl0Var9));
                hl0Var9.f = p60Var2;
            }
            BiometricPrompt$AuthenticationCallback biometricPrompt$AuthenticationCallback = p60Var2.a;
            if (biometricPrompt$AuthenticationCallback == null) {
                biometricPrompt$AuthenticationCallback = m60.a(p60Var2.c);
                p60Var2.a = biometricPrompt$AuthenticationCallback;
            }
            try {
                if (b == null) {
                    rk0.b(c5, cancellationSignal3, uk0Var, biometricPrompt$AuthenticationCallback);
                } else {
                    rk0.a(c5, b, cancellationSignal3, uk0Var, biometricPrompt$AuthenticationCallback);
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
                W(new bl0(null, 1));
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
        hl0 hl0Var = (hl0) new d99(k()).t(hl0.class);
        this.p0 = hl0Var;
        ew7 ew7Var = hl0Var.p;
        if (ew7Var == null) {
            ew7Var = new ew7();
            hl0Var.p = ew7Var;
        }
        ew7Var.d(this, new ok0(this, (byte) 0));
        hl0 hl0Var2 = this.p0;
        ew7 ew7Var2 = hl0Var2.q;
        if (ew7Var2 == null) {
            ew7Var2 = new ew7();
            hl0Var2.q = ew7Var2;
        }
        ew7Var2.d(this, new pk0(this, (byte) 0));
        hl0 hl0Var3 = this.p0;
        ew7 ew7Var3 = hl0Var3.r;
        if (ew7Var3 == null) {
            ew7Var3 = new ew7();
            hl0Var3.r = ew7Var3;
        }
        ew7Var3.d(this, new sud(this, (byte) 10));
        hl0 hl0Var4 = this.p0;
        ew7 ew7Var4 = hl0Var4.s;
        if (ew7Var4 == null) {
            ew7Var4 = new ew7();
            hl0Var4.s = ew7Var4;
        }
        ew7Var4.d(this, new y2a(this, (byte) 10));
        hl0 hl0Var5 = this.p0;
        ew7 ew7Var5 = hl0Var5.t;
        if (ew7Var5 == null) {
            ew7Var5 = new ew7();
            hl0Var5.t = ew7Var5;
        }
        ew7Var5.d(this, new ok0(this, (byte) 1));
        hl0 hl0Var6 = this.p0;
        ew7 ew7Var6 = hl0Var6.v;
        if (ew7Var6 == null) {
            ew7Var6 = new ew7();
            hl0Var6.v = ew7Var6;
        }
        ew7Var6.d(this, new pk0(this, (byte) 1));
    }
}
