package defpackage;

import android.os.Build;
import android.text.Editable;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class w02 implements fe, od9, k99, l05, nm0, k05, m7, s52, c82, hk, v22 {
    public final byte a;
    public final o22 b;

    public w02(o22 o22Var, byte b) {
        this.a = b;
        this.b = o22Var;
    }

    @Override
    public final void a(org.telegram.tgnet.TLRPC.MessageMedia r87, android.text.Editable r88, defpackage.uj8 r89, java.util.ArrayList r90, final boolean r91, final int r92, final long r93) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w02.a(org.telegram.tgnet.TLRPC$MessageMedia, android.text.Editable, uj8, java.util.ArrayList, boolean, int, long):void");
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        byte b = this.a;
        o22 o22Var = this.b;
        switch (b) {
            case 11:
                ((zv1) o22Var.Z1).b(messageMedia, i, z, i2, 0L);
                return;
            case 12:
                ((zv1) o22Var.Z1).b(messageMedia, i, z, i2, j);
                return;
            default:
                ((zv1) o22Var.Z1).b(messageMedia, i, z, i2, j);
                return;
        }
    }

    @Override
    public final boolean d(int i, View view) {
        TLRPC.User user;
        if (view instanceof h22) {
            h22 h22Var = (h22) view;
            o22 o22Var = this.b;
            if (!o22Var.P1 && (user = h22Var.b) != null) {
                o22Var.g1(h22Var.c, user);
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final int e(wqb wqbVar, boolean z) {
        float f;
        int i;
        byte b = this.a;
        o22 o22Var = this.b;
        switch (b) {
            case 4:
                if (ga6.e(262144)) {
                    f = 0.85f;
                } else {
                    f = 0.76f;
                }
                if (z) {
                    i = brb.a7;
                } else {
                    i = brb.i5;
                }
                int v0 = brb.v0(i, wqbVar);
                int v02 = brb.v0(brb.d6, wqbVar);
                if (o22Var.j4) {
                    return co2.f(0.75f, v02, o22Var.k4);
                }
                return swd.m(f, v0, v02);
            case 5:
                if (o22Var.j4) {
                    return 0;
                }
                if (!z) {
                    return -1;
                }
                return 687865855;
            case 6:
                if (o22Var.j4) {
                    return 0;
                }
                if (!z) {
                    return -1;
                }
                return 352321535;
            default:
                if (o22Var.j4) {
                    if (hm.B(o22Var.k4) <= 0.72f) {
                        return 1090519039;
                    }
                } else if (z) {
                    return 0;
                }
                return 536870912;
        }
    }

    @Override
    public final void f(pd9 pd9Var) {
        this.b.e1();
    }

    @Override
    public final void g(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        Editable editable2;
        o22 o22Var = this.b;
        v22 v22Var = o22Var.S1;
        if (v22Var != null) {
            v22Var.g(arrayList, editable, z, i, i2, j, z2, j2);
            return;
        }
        e eVar = o22Var.Z1;
        if (eVar != null && (eVar instanceof zv1)) {
            zv1 zv1Var = (zv1) eVar;
            if (zv1Var.r5()) {
                zv1Var.F6(editable, null);
                k5 accountInstance = zv1Var.getAccountInstance();
                if (editable != null) {
                    editable2 = editable;
                } else {
                    editable2 = null;
                }
                long j3 = zv1Var.l6;
                s67 s67Var = zv1Var.F5;
                s67 s67Var2 = zv1Var.m4;
                s67 s67Var3 = zv1Var.H5;
                u7a X6 = zv1Var.X6();
                aq3 aq3Var = jaa.J;
                new Thread(new g8a(null, arrayList, j3, accountInstance, editable2, false, null, s67Var3, s67Var, s67Var2, z, i, i2, null, X6, j, z2, j2, null)).start();
                zv1Var.E4();
                return;
            }
            return;
        }
        m22 m22Var = o22Var.W3;
        if (m22Var != null) {
            m22Var.z0(arrayList, editable, z, i, i2, j, z2, j2);
        }
    }

    @Override
    public final int i() {
        return brb.v0(brb.d6, this.b.J0);
    }

    @Override
    public final void j(int i) {
        this.b.U2.getActionBarMenuOnItemClick().b(i);
    }

    @Override
    public final void p(int i) {
        o22 o22Var = this.b;
        as3 as3Var = o22Var.C4;
        if (Build.VERSION.SDK_INT >= 31 && as3Var != null) {
            if (nwd.a(i, 4)) {
                y05 e = o22Var.X0.e();
                e.b(o22Var.b.getY(), o22Var.b.getWidth(), o22Var.b.getY() + o22Var.b.getHeight());
                as3Var.h(e);
            }
            as3Var.e(o22Var.F4, o22Var.b.getWidth(), o22Var.b.getHeight());
        }
    }

    @Override
    public final void v(ie ieVar, int i) {
        o22 o22Var = this.b;
        o22Var.A4 = true;
        o22Var.dismiss();
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        long j;
        boolean q1;
        switch (this.a) {
            case 14:
                o22 o22Var = this.b;
                g22 g22Var = o22Var.v2;
                if (g22Var != o22Var.d2 && g22Var != o22Var.k2) {
                    if (!g22Var.K(z, i, i2, 0L, o22Var.b1())) {
                        o22Var.A4 = true;
                        o22Var.dismiss();
                        return;
                    }
                    return;
                }
                o22Var.q1(z, i, 0, o22Var.K2, o22Var.b1());
                return;
            default:
                o22 o22Var2 = this.b;
                py1 py1Var = o22Var2.b2;
                if (py1Var != null) {
                    j = py1Var.i();
                } else {
                    j = 0;
                }
                long j2 = j;
                v12 v12Var = o22Var2.F2;
                o22Var2.K2 = j2;
                v12Var.setEffect(j2);
                g22 g22Var2 = o22Var2.v2;
                if (g22Var2 != o22Var2.d2 && g22Var2 != o22Var2.k2) {
                    if (!g22Var2.K(z, i, i2, j2, o22Var2.b1())) {
                        o22Var2.dismiss();
                    }
                    q1 = false;
                } else {
                    q1 = o22Var2.q1(z, i, i2, j2, o22Var2.b1());
                }
                py1 py1Var2 = o22Var2.b2;
                if (py1Var2 != null) {
                    py1Var2.f(!q1);
                    o22Var2.b2 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void c() {
    }
}
