package defpackage;

import android.os.Build;
import android.text.Editable;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class w22 implements ve, hs9, eo9, io0, aa5, ba5, o7, y72, bl, na2, a52 {
    public final byte a;
    public final t42 b;

    public w22(t42 t42Var, byte b) {
        this.a = b;
        this.b = t42Var;
    }

    @Override
    public final void D(int i, int i2, boolean z) {
        long j;
        boolean R0;
        switch (this.a) {
            case 13:
                t42 t42Var = this.b;
                h42 h42Var = t42Var.K1;
                if (h42Var != t42Var.s1 && h42Var != t42Var.z1) {
                    if (!h42Var.W(z, i, i2, 0L, t42Var.w0())) {
                        t42Var.I4 = true;
                        t42Var.dismiss();
                        return;
                    }
                    return;
                }
                t42Var.R0(z, i, 0, t42Var.Z1, t42Var.w0());
                return;
            default:
                t42 t42Var2 = this.b;
                m02 m02Var = t42Var2.p1;
                if (m02Var != null) {
                    j = m02Var.i();
                } else {
                    j = 0;
                }
                long j2 = j;
                v32 v32Var = t42Var2.U1;
                t42Var2.Z1 = j2;
                v32Var.setEffect(j2);
                h42 h42Var2 = t42Var2.K1;
                if (h42Var2 != t42Var2.s1 && h42Var2 != t42Var2.z1) {
                    if (!h42Var2.W(z, i, i2, j2, t42Var2.w0())) {
                        t42Var2.dismiss();
                    }
                    R0 = false;
                } else {
                    R0 = t42Var2.R0(z, i, i2, j2, t42Var2.w0());
                }
                m02 m02Var2 = t42Var2.p1;
                if (m02Var2 != null) {
                    m02Var2.f(!R0);
                    t42Var2.p1 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        byte b = this.a;
        t42 t42Var = this.b;
        switch (b) {
            case 12:
                ((rx1) t42Var.n1).b(messageMedia, i, z, i2, 0L);
                return;
            case 15:
                ((rx1) t42Var.n1).b(messageMedia, i, z, i2, j);
                return;
            default:
                ((rx1) t42Var.n1).b(messageMedia, i, z, i2, j);
                return;
        }
    }

    @Override
    public final int c() {
        return ord.u0(ord.X5, this.b.a);
    }

    @Override
    public final void d(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        Editable editable2;
        t42 t42Var = this.b;
        a52 a52Var = t42Var.c1;
        if (a52Var != null) {
            a52Var.d(arrayList, editable, z, i, i2, j, z2, j2);
            return;
        }
        e eVar = t42Var.n1;
        if (eVar != null && (eVar instanceof rx1)) {
            rx1 rx1Var = (rx1) eVar;
            if (rx1Var.y5()) {
                rx1Var.N6(editable, null);
                k5 accountInstance = rx1Var.getAccountInstance();
                if (editable != null) {
                    editable2 = editable;
                } else {
                    editable2 = null;
                }
                long j3 = rx1Var.q6;
                vh7 vh7Var = rx1Var.K5;
                vh7 vh7Var2 = rx1Var.q4;
                vh7 vh7Var3 = rx1Var.M5;
                hna h7 = rx1Var.h7();
                jv3 jv3Var = wpa.M;
                new Thread(new tna(null, arrayList, j3, accountInstance, editable2, false, null, vh7Var3, vh7Var, vh7Var2, z, i, i2, null, h7, j, z2, j2, null)).start();
                rx1Var.K4();
                return;
            }
            return;
        }
        n42 n42Var = t42Var.g3;
        if (n42Var != null) {
            n42Var.A0(arrayList, editable, z, i, i2, j, z2, j2);
        }
    }

    @Override
    public final boolean e(int i, View view) {
        TLRPC.User user;
        if (view instanceof i42) {
            i42 i42Var = (i42) view;
            t42 t42Var = this.b;
            if (!t42Var.Z0 && (user = i42Var.b) != null) {
                t42Var.E0(i42Var.c, user);
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final int f(krd krdVar, boolean z) {
        float f;
        int i;
        byte b = this.a;
        t42 t42Var = this.b;
        switch (b) {
            case 4:
                if (il6.e(262144)) {
                    f = 0.85f;
                } else {
                    f = 0.76f;
                }
                if (z) {
                    i = ord.U6;
                } else {
                    i = ord.c5;
                }
                int u0 = ord.u0(i, krdVar);
                int u02 = ord.u0(ord.X5, krdVar);
                if (t42Var.o3) {
                    return gr2.f(0.75f, u02, t42Var.p3);
                }
                return r1g.n(f, u0, u02);
            case 5:
                if (t42Var.o3) {
                    return 0;
                }
                if (!z) {
                    return -1;
                }
                return 687865855;
            case 6:
                if (t42Var.o3) {
                    return 0;
                }
                if (!z) {
                    return -1;
                }
                return 352321535;
            default:
                if (t42Var.o3) {
                    if (an.B(t42Var.p3) <= 0.72f) {
                        return 1090519039;
                    }
                } else if (z) {
                    return 0;
                }
                return 536870912;
        }
    }

    @Override
    public final void g(is9 is9Var) {
        this.b.B0();
    }

    @Override
    public final void h(org.telegram.tgnet.TLRPC.MessageMedia r87, android.text.Editable r88, defpackage.ey8 r89, java.util.ArrayList r90, final boolean r91, final int r92, final long r93) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w22.h(org.telegram.tgnet.TLRPC$MessageMedia, android.text.Editable, ey8, java.util.ArrayList, boolean, int, long):void");
    }

    @Override
    public final void l(int i) {
        this.b.j2.getActionBarMenuOnItemClick().b(i);
    }

    @Override
    public final void o(df dfVar, int i) {
        byte b = this.a;
        t42 t42Var = this.b;
        switch (b) {
            case 0:
                t42Var.I4 = true;
                t42Var.dismiss();
                return;
            default:
                t42Var.D0();
                return;
        }
    }

    @Override
    public final void r(int i) {
        boolean z;
        t42 t42Var = this.b;
        ea5 ea5Var = t42Var.e;
        t95 t95Var = t42Var.K4;
        if (Build.VERSION.SDK_INT >= 31 && t95Var != null && ea5.f().a) {
            if (e1g.a(i, 4) || e1g.a(i, 2)) {
                oa5 e = ea5Var.e();
                e.b(0.0f, t42Var.d.getWidth(), t42Var.d.getHeight());
                t95Var.g(e);
            }
            t95Var.c = t42Var.O4;
            t95Var.d = t42Var.d;
            if (ea5Var.j > 0) {
                z = true;
            } else {
                z = false;
            }
            t95Var.f(!z);
            int i2 = ea5Var.k;
            int i3 = ea5Var.l;
            t95Var.t = i2;
            t95Var.u = i3;
            t95Var.h();
            t42Var.P4++;
            t95Var.e();
        }
    }

    @Override
    public final void a() {
    }
}
