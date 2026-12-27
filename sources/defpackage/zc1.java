package defpackage;

import android.os.Handler;
import android.text.TextUtils;
import j$.util.Objects;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class zc1 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final Object e;

    public zc1(j13 j13Var, String str, File file, boolean z, boolean z2) {
        this.a = (byte) 1;
        this.d = j13Var;
        this.e = str;
        this.b = z;
        this.c = z2;
    }

    @Override
    public final void run() {
        am4 am4Var;
        am4 am4Var2;
        String str;
        NativeInstance nativeInstance;
        switch (this.a) {
            case 0:
                ((CameraController) this.d).lambda$stopVideoRecording$17(this.e, this.b, this.c);
                return;
            case 1:
                String str2 = (String) this.e;
                boolean z = this.b;
                boolean z2 = this.c;
                l13 l13Var = ((j13) this.d).b;
                l13Var.i0 = false;
                l13Var.j0 = str2;
                if (str2 == null) {
                    l13Var.j0 = "";
                }
                l13Var.k0 = z;
                l13Var.f(z2, true);
                return;
            case 2:
                ek4 ek4Var = (ek4) this.d;
                boolean z3 = this.b;
                String str3 = (String) this.e;
                boolean z4 = this.c;
                hk4 hk4Var = ek4Var.d;
                if (z3) {
                    hk4Var.n.remove(str3);
                } else {
                    hk4Var.h.remove(str3);
                }
                xy5 xy5Var = ek4Var.d.I;
                if (xy5Var != null) {
                    Utilities.d.b(new fv1(xy5Var, xy5Var.a, str3, z3, (byte) 6));
                }
                hk4 hk4Var2 = ek4Var.d;
                if (z4) {
                    int i = hk4Var2.s - 1;
                    hk4Var2.s = i;
                    if (i < 1 && (am4Var2 = (am4) hk4Var2.f.poll()) != null) {
                        ek4Var.d.s++;
                        am4Var2.c();
                        return;
                    }
                    return;
                }
                int i2 = hk4Var2.r - 1;
                hk4Var2.r = i2;
                if (i2 < 1 && (am4Var = (am4) hk4Var2.e.poll()) != null) {
                    ek4Var.d.r++;
                    am4Var.c();
                    return;
                }
                return;
            case 3:
                c cVar = (c) this.d;
                qhe qheVar = (qhe) this.e;
                boolean z5 = this.b;
                boolean z6 = this.c;
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) cVar.e;
                hf5 hf5Var = cVar.c;
                if (hf5Var != null && TextUtils.equals(hf5Var.c, tL_walletState.address) && cVar.c.f(tL_walletState.public_key)) {
                    qheVar.a(null);
                    return;
                } else {
                    cVar.H(z5, z6, false, new o(cVar, qheVar, tL_walletState, (byte) 14));
                    return;
                }
            case 4:
                boolean z7 = this.b;
                String str4 = (String) this.e;
                boolean z8 = this.c;
                y08 y08Var = ((m18) this.d).a;
                if (z7) {
                    str = str4.substring(7);
                } else {
                    str = str4;
                }
                an.g(str);
                if (str4.startsWith("@")) {
                    x51.b0(y08Var).i(qo6.M0(2131743114, null)).j();
                    return;
                } else if (z8) {
                    x51.b0(y08Var).i(qo6.M0(2131749004, null)).j();
                    return;
                } else {
                    x51.b0(y08Var).k(false).j();
                    return;
                }
            case 5:
                x7a x7aVar = (x7a) this.d;
                NativeInstance nativeInstance2 = (NativeInstance) this.e;
                boolean z9 = this.b;
                boolean z10 = this.c;
                boolean z11 = x7aVar.w;
                if (!z11 && (nativeInstance = x7aVar.S) == nativeInstance2 && !z9 && !x7aVar.h) {
                    if (z10) {
                        if (!z11 && nativeInstance != null && x7aVar.b0 == null) {
                            z21 z21Var = new z21(x7aVar.e, x7aVar.f, x7aVar.k(), x7aVar.S, new r7a(x7aVar, nativeInstance));
                            x7aVar.b0 = z21Var;
                            z21Var.b.post(new lfe((byte) 6, z21Var, a.o()));
                            x7aVar.N();
                            z21 z21Var2 = x7aVar.b0;
                            Handler handler = z21Var2.b;
                            q21 q21Var = z21Var2.d;
                            Objects.requireNonNull(q21Var);
                            handler.post(new z11(q21Var, (byte) 6));
                            return;
                        }
                        return;
                    }
                    z21 z21Var3 = x7aVar.b0;
                    if (z21Var3 != null) {
                        z21Var3.k();
                        x7aVar.b0 = null;
                    }
                    x7aVar.c0 = false;
                    return;
                }
                return;
            default:
                boolean z12 = this.b;
                boolean z13 = this.c;
                ((AtomicBoolean) this.e).set(false);
                ((x5b) ((jve) this.d).c).f(z12, z13);
                return;
        }
    }

    public zc1(Object obj, Object obj2, boolean z, boolean z2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = z2;
    }

    public zc1(Object obj, boolean z, String str, boolean z2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.e = str;
        this.c = z2;
    }
}
