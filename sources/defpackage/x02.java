package defpackage;

import android.os.Build;
import android.text.Editable;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class x02 implements vd, tl9, rh9, um0, t45, u45, o7, a62, bk, p82, b32 {
    public final byte a;
    public final u22 b;

    public x02(u22 u22Var, byte b) {
        this.a = b;
        this.b = u22Var;
    }

    @Override
    public final void F(int i, int i2, boolean z) {
        long j;
        boolean R0;
        switch (this.a) {
            case 13:
                u22 u22Var = this.b;
                i22 i22Var = u22Var.H1;
                if (i22Var != u22Var.p1 && i22Var != u22Var.w1) {
                    if (!i22Var.W(z, i, i2, 0L, u22Var.w0())) {
                        u22Var.F4 = true;
                        u22Var.dismiss();
                        return;
                    }
                    return;
                }
                u22Var.R0(z, i, 0, u22Var.W1, u22Var.w0());
                return;
            default:
                u22 u22Var2 = this.b;
                py1 py1Var = u22Var2.m1;
                if (py1Var != null) {
                    j = py1Var.i();
                } else {
                    j = 0;
                }
                long j2 = j;
                w12 w12Var = u22Var2.R1;
                u22Var2.W1 = j2;
                w12Var.setEffect(j2);
                i22 i22Var2 = u22Var2.H1;
                if (i22Var2 != u22Var2.p1 && i22Var2 != u22Var2.w1) {
                    if (!i22Var2.W(z, i, i2, j2, u22Var2.w0())) {
                        u22Var2.dismiss();
                    }
                    R0 = false;
                } else {
                    R0 = u22Var2.R0(z, i, i2, j2, u22Var2.w0());
                }
                py1 py1Var2 = u22Var2.m1;
                if (py1Var2 != null) {
                    py1Var2.f(!R0);
                    u22Var2.m1 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        byte b = this.a;
        u22 u22Var = this.b;
        switch (b) {
            case 12:
                ((zv1) u22Var.k1).b(messageMedia, i, z, i2, 0L);
                return;
            case 15:
                ((zv1) u22Var.k1).b(messageMedia, i, z, i2, j);
                return;
            default:
                ((zv1) u22Var.k1).b(messageMedia, i, z, i2, j);
                return;
        }
    }

    @Override
    public final void c(org.telegram.tgnet.TLRPC.MessageMedia r87, android.text.Editable r88, defpackage.vr8 r89, java.util.ArrayList r90, final boolean r91, final int r92, final long r93) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x02.c(org.telegram.tgnet.TLRPC$MessageMedia, android.text.Editable, vr8, java.util.ArrayList, boolean, int, long):void");
    }

    @Override
    public final void d(ul9 ul9Var) {
        this.b.B0();
    }

    @Override
    public final boolean e(int i, View view) {
        TLRPC.User user;
        if (view instanceof j22) {
            j22 j22Var = (j22) view;
            u22 u22Var = this.b;
            if (!u22Var.W0 && (user = j22Var.b) != null) {
                u22Var.E0(j22Var.c, user);
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void f(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        Editable editable2;
        u22 u22Var = this.b;
        b32 b32Var = u22Var.Z0;
        if (b32Var != null) {
            b32Var.f(arrayList, editable, z, i, i2, j, z2, j2);
            return;
        }
        e eVar = u22Var.k1;
        if (eVar != null && (eVar instanceof zv1)) {
            zv1 zv1Var = (zv1) eVar;
            if (zv1Var.q5()) {
                zv1Var.E6(editable, null);
                k5 accountInstance = zv1Var.getAccountInstance();
                if (editable != null) {
                    editable2 = editable;
                } else {
                    editable2 = null;
                }
                long j3 = zv1Var.m6;
                fc7 fc7Var = zv1Var.G5;
                fc7 fc7Var2 = zv1Var.n4;
                fc7 fc7Var3 = zv1Var.I5;
                zfa W6 = zv1Var.W6();
                wr3 wr3Var = pia.J;
                new Thread(new lga(null, arrayList, j3, accountInstance, editable2, false, null, fc7Var3, fc7Var, fc7Var2, z, i, i2, null, W6, j, z2, j2, null)).start();
                zv1Var.D4();
                return;
            }
            return;
        }
        o22 o22Var = u22Var.d3;
        if (o22Var != null) {
            o22Var.m0(arrayList, editable, z, i, i2, j, z2, j2);
        }
    }

    @Override
    public final int i() {
        return p0c.u0(p0c.X5, this.b.a);
    }

    @Override
    public final void k(int i) {
        this.b.g2.getActionBarMenuOnItemClick().b(i);
    }

    @Override
    public final int m(k0c k0cVar, boolean z) {
        float f;
        int i;
        byte b = this.a;
        u22 u22Var = this.b;
        switch (b) {
            case 4:
                if (nf6.e(262144)) {
                    f = 0.85f;
                } else {
                    f = 0.76f;
                }
                if (z) {
                    i = p0c.U6;
                } else {
                    i = p0c.c5;
                }
                int u0 = p0c.u0(i, k0cVar);
                int u02 = p0c.u0(p0c.X5, k0cVar);
                if (u22Var.l3) {
                    return fp2.f(0.75f, u02, u22Var.m3);
                }
                return v7e.n(f, u0, u02);
            case 5:
                if (u22Var.l3) {
                    return 0;
                }
                if (!z) {
                    return -1;
                }
                return 687865855;
            case 6:
                if (u22Var.l3) {
                    return 0;
                }
                if (!z) {
                    return -1;
                }
                return 352321535;
            default:
                if (u22Var.l3) {
                    if (bm.B(u22Var.m3) <= 0.72f) {
                        return 1090519039;
                    }
                } else if (z) {
                    return 0;
                }
                return 536870912;
        }
    }

    @Override
    public final void o(int i) {
        boolean z;
        u22 u22Var = this.b;
        x45 x45Var = u22Var.e;
        m45 m45Var = u22Var.H4;
        if (Build.VERSION.SDK_INT >= 31 && m45Var != null && x45.f().a) {
            if (q7e.a(i, 4) || q7e.a(i, 2)) {
                h55 e = x45Var.e();
                e.b(0.0f, u22Var.d.getWidth(), u22Var.d.getHeight());
                m45Var.g(e);
            }
            m45Var.c = u22Var.L4;
            m45Var.d = u22Var.d;
            if (x45Var.j > 0) {
                z = true;
            } else {
                z = false;
            }
            m45Var.f(!z);
            int i2 = x45Var.k;
            int i3 = x45Var.l;
            m45Var.t = i2;
            m45Var.u = i3;
            m45Var.h();
            u22Var.M4++;
            m45Var.e();
        }
    }

    @Override
    public final void u(de deVar, int i) {
        byte b = this.a;
        u22 u22Var = this.b;
        switch (b) {
            case 0:
                u22Var.F4 = true;
                u22Var.dismiss();
                return;
            default:
                u22Var.D0();
                return;
        }
    }

    @Override
    public final void a() {
    }
}
