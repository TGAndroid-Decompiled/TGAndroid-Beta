package defpackage;

import android.os.Build;
import android.text.Editable;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class y02 implements md, gg9, cc9, km0, a25, b25, m7, a62, oj, n82, d32 {
    public final byte a;
    public final w22 b;

    public y02(w22 w22Var, byte b) {
        this.a = b;
        this.b = w22Var;
    }

    @Override
    public final void a(org.telegram.tgnet.TLRPC.MessageMedia r87, android.text.Editable r88, defpackage.om8 r89, java.util.ArrayList r90, final boolean r91, final int r92, final long r93) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y02.a(org.telegram.tgnet.TLRPC$MessageMedia, android.text.Editable, om8, java.util.ArrayList, boolean, int, long):void");
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        byte b = this.a;
        w22 w22Var = this.b;
        switch (b) {
            case 12:
                ((bw1) w22Var.k1).b(messageMedia, i, z, i2, 0L);
                return;
            case 15:
                ((bw1) w22Var.k1).b(messageMedia, i, z, i2, j);
                return;
            default:
                ((bw1) w22Var.k1).b(messageMedia, i, z, i2, j);
                return;
        }
    }

    @Override
    public final boolean c(int i, View view) {
        TLRPC.User user;
        if (view instanceof l22) {
            l22 l22Var = (l22) view;
            w22 w22Var = this.b;
            if (!w22Var.W0 && (user = l22Var.b) != null) {
                w22Var.E0(l22Var.c, user);
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void e(hg9 hg9Var) {
        this.b.B0();
    }

    @Override
    public final void f(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        Editable editable2;
        w22 w22Var = this.b;
        d32 d32Var = w22Var.Z0;
        if (d32Var != null) {
            d32Var.f(arrayList, editable, z, i, i2, j, z2, j2);
            return;
        }
        e eVar = w22Var.k1;
        if (eVar != null && (eVar instanceof bw1)) {
            bw1 bw1Var = (bw1) eVar;
            if (bw1Var.r5()) {
                bw1Var.F6(editable, null);
                k5 accountInstance = bw1Var.getAccountInstance();
                if (editable != null) {
                    editable2 = editable;
                } else {
                    editable2 = null;
                }
                long j3 = bw1Var.l6;
                t87 t87Var = bw1Var.F5;
                t87 t87Var2 = bw1Var.m4;
                t87 t87Var3 = bw1Var.H5;
                naa X6 = bw1Var.X6();
                uq3 uq3Var = dda.J;
                new Thread(new zaa(null, arrayList, j3, accountInstance, editable2, false, null, t87Var3, t87Var, t87Var2, z, i, i2, null, X6, j, z2, j2, null)).start();
                bw1Var.E4();
                return;
            }
            return;
        }
        q22 q22Var = w22Var.d3;
        if (q22Var != null) {
            q22Var.f0(arrayList, editable, z, i, i2, j, z2, j2);
        }
    }

    @Override
    public final int g() {
        return xtb.v0(xtb.d6, this.b.a);
    }

    @Override
    public final void k(int i) {
        this.b.g2.getActionBarMenuOnItemClick().b(i);
    }

    @Override
    public final int l(stb stbVar, boolean z) {
        float f;
        int i;
        byte b = this.a;
        w22 w22Var = this.b;
        switch (b) {
            case 4:
                if (gc6.e(262144)) {
                    f = 0.85f;
                } else {
                    f = 0.76f;
                }
                if (z) {
                    i = xtb.a7;
                } else {
                    i = xtb.i5;
                }
                int v0 = xtb.v0(i, stbVar);
                int v02 = xtb.v0(xtb.d6, stbVar);
                if (w22Var.l3) {
                    return lo2.f(0.75f, v02, w22Var.m3);
                }
                return i0e.m(f, v0, v02);
            case 5:
                if (w22Var.l3) {
                    return 0;
                }
                if (!z) {
                    return -1;
                }
                return 687865855;
            case 6:
                if (w22Var.l3) {
                    return 0;
                }
                if (!z) {
                    return -1;
                }
                return 352321535;
            default:
                if (w22Var.l3) {
                    if (ol.B(w22Var.m3) <= 0.72f) {
                        return 1090519039;
                    }
                } else if (z) {
                    return 0;
                }
                return 536870912;
        }
    }

    @Override
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        w22 w22Var = this.b;
        switch (b) {
            case 0:
                w22Var.F4 = true;
                w22Var.dismiss();
                return;
            default:
                w22Var.D0();
                return;
        }
    }

    @Override
    public final void o(int i) {
        boolean z;
        w22 w22Var = this.b;
        e25 e25Var = w22Var.e;
        s15 s15Var = w22Var.H4;
        if (Build.VERSION.SDK_INT >= 31 && s15Var != null && e25.f().a) {
            if (b0e.a(i, 4) || b0e.a(i, 2)) {
                o25 e = e25Var.e();
                e.b(0.0f, w22Var.d.getWidth(), w22Var.d.getHeight());
                s15Var.g(e);
            }
            s15Var.c = w22Var.L4;
            s15Var.d = w22Var.d;
            if (e25Var.j > 0) {
                z = true;
            } else {
                z = false;
            }
            s15Var.f(!z);
            int i2 = e25Var.k;
            int i3 = e25Var.l;
            s15Var.t = i2;
            s15Var.u = i3;
            s15Var.h();
            w22Var.M4++;
            s15Var.e();
        }
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        long j;
        boolean R0;
        switch (this.a) {
            case 13:
                w22 w22Var = this.b;
                k22 k22Var = w22Var.H1;
                if (k22Var != w22Var.p1 && k22Var != w22Var.w1) {
                    if (!k22Var.W(z, i, i2, 0L, w22Var.w0())) {
                        w22Var.F4 = true;
                        w22Var.dismiss();
                        return;
                    }
                    return;
                }
                w22Var.R0(z, i, 0, w22Var.W1, w22Var.w0());
                return;
            default:
                w22 w22Var2 = this.b;
                qy1 qy1Var = w22Var2.m1;
                if (qy1Var != null) {
                    j = qy1Var.i();
                } else {
                    j = 0;
                }
                long j2 = j;
                y12 y12Var = w22Var2.R1;
                w22Var2.W1 = j2;
                y12Var.setEffect(j2);
                k22 k22Var2 = w22Var2.H1;
                if (k22Var2 != w22Var2.p1 && k22Var2 != w22Var2.w1) {
                    if (!k22Var2.W(z, i, i2, j2, w22Var2.w0())) {
                        w22Var2.dismiss();
                    }
                    R0 = false;
                } else {
                    R0 = w22Var2.R0(z, i, i2, j2, w22Var2.w0());
                }
                qy1 qy1Var2 = w22Var2.m1;
                if (qy1Var2 != null) {
                    qy1Var2.f(!R0);
                    w22Var2.m1 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void d() {
    }
}
