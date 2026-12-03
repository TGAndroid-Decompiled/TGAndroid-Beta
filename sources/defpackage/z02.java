package defpackage;

import android.os.Build;
import android.text.Editable;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class z02 implements nd, gg9, cc9, lm0, b25, c25, m7, b62, pj, o82, e32 {
    public final byte a;
    public final x22 b;

    public z02(x22 x22Var, byte b) {
        this.a = b;
        this.b = x22Var;
    }

    @Override
    public final void a(org.telegram.tgnet.TLRPC.MessageMedia r87, android.text.Editable r88, defpackage.om8 r89, java.util.ArrayList r90, final boolean r91, final int r92, final long r93) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z02.a(org.telegram.tgnet.TLRPC$MessageMedia, android.text.Editable, om8, java.util.ArrayList, boolean, int, long):void");
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        byte b = this.a;
        x22 x22Var = this.b;
        switch (b) {
            case 12:
                ((cw1) x22Var.k1).b(messageMedia, i, z, i2, 0L);
                return;
            case 15:
                ((cw1) x22Var.k1).b(messageMedia, i, z, i2, j);
                return;
            default:
                ((cw1) x22Var.k1).b(messageMedia, i, z, i2, j);
                return;
        }
    }

    @Override
    public final boolean c(int i, View view) {
        TLRPC.User user;
        if (view instanceof m22) {
            m22 m22Var = (m22) view;
            x22 x22Var = this.b;
            if (!x22Var.W0 && (user = m22Var.b) != null) {
                x22Var.E0(m22Var.c, user);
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
        x22 x22Var = this.b;
        e32 e32Var = x22Var.Z0;
        if (e32Var != null) {
            e32Var.f(arrayList, editable, z, i, i2, j, z2, j2);
            return;
        }
        e eVar = x22Var.k1;
        if (eVar != null && (eVar instanceof cw1)) {
            cw1 cw1Var = (cw1) eVar;
            if (cw1Var.r5()) {
                cw1Var.F6(editable, null);
                k5 accountInstance = cw1Var.getAccountInstance();
                if (editable != null) {
                    editable2 = editable;
                } else {
                    editable2 = null;
                }
                long j3 = cw1Var.l6;
                u87 u87Var = cw1Var.F5;
                u87 u87Var2 = cw1Var.m4;
                u87 u87Var3 = cw1Var.H5;
                naa X6 = cw1Var.X6();
                vq3 vq3Var = dda.J;
                new Thread(new zaa(null, arrayList, j3, accountInstance, editable2, false, null, u87Var3, u87Var, u87Var2, z, i, i2, null, X6, j, z2, j2, null)).start();
                cw1Var.E4();
                return;
            }
            return;
        }
        r22 r22Var = x22Var.d3;
        if (r22Var != null) {
            r22Var.f0(arrayList, editable, z, i, i2, j, z2, j2);
        }
    }

    @Override
    public final int g() {
        return wtb.v0(wtb.d6, this.b.a);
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
        x22 x22Var = this.b;
        switch (b) {
            case 4:
                if (hc6.e(262144)) {
                    f = 0.85f;
                } else {
                    f = 0.76f;
                }
                if (z) {
                    i = wtb.a7;
                } else {
                    i = wtb.i5;
                }
                int v0 = wtb.v0(i, stbVar);
                int v02 = wtb.v0(wtb.d6, stbVar);
                if (x22Var.l3) {
                    return mo2.f(0.75f, v02, x22Var.m3);
                }
                return h0e.m(f, v0, v02);
            case 5:
                if (x22Var.l3) {
                    return 0;
                }
                if (!z) {
                    return -1;
                }
                return 687865855;
            case 6:
                if (x22Var.l3) {
                    return 0;
                }
                if (!z) {
                    return -1;
                }
                return 352321535;
            default:
                if (x22Var.l3) {
                    if (pl.B(x22Var.m3) <= 0.72f) {
                        return 1090519039;
                    }
                } else if (z) {
                    return 0;
                }
                return 536870912;
        }
    }

    @Override
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        x22 x22Var = this.b;
        switch (b) {
            case 0:
                x22Var.F4 = true;
                x22Var.dismiss();
                return;
            default:
                x22Var.D0();
                return;
        }
    }

    @Override
    public final void o(int i) {
        boolean z;
        x22 x22Var = this.b;
        f25 f25Var = x22Var.e;
        t15 t15Var = x22Var.H4;
        if (Build.VERSION.SDK_INT >= 31 && t15Var != null && f25.f().a) {
            if (a0e.a(i, 4) || a0e.a(i, 2)) {
                p25 e = f25Var.e();
                e.b(0.0f, x22Var.d.getWidth(), x22Var.d.getHeight());
                t15Var.g(e);
            }
            t15Var.c = x22Var.L4;
            t15Var.d = x22Var.d;
            if (f25Var.j > 0) {
                z = true;
            } else {
                z = false;
            }
            t15Var.f(!z);
            int i2 = f25Var.k;
            int i3 = f25Var.l;
            t15Var.t = i2;
            t15Var.u = i3;
            t15Var.h();
            x22Var.M4++;
            t15Var.e();
        }
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        long j;
        boolean R0;
        switch (this.a) {
            case 13:
                x22 x22Var = this.b;
                l22 l22Var = x22Var.H1;
                if (l22Var != x22Var.p1 && l22Var != x22Var.w1) {
                    if (!l22Var.W(z, i, i2, 0L, x22Var.w0())) {
                        x22Var.F4 = true;
                        x22Var.dismiss();
                        return;
                    }
                    return;
                }
                x22Var.R0(z, i, 0, x22Var.W1, x22Var.w0());
                return;
            default:
                x22 x22Var2 = this.b;
                ry1 ry1Var = x22Var2.m1;
                if (ry1Var != null) {
                    j = ry1Var.i();
                } else {
                    j = 0;
                }
                long j2 = j;
                z12 z12Var = x22Var2.R1;
                x22Var2.W1 = j2;
                z12Var.setEffect(j2);
                l22 l22Var2 = x22Var2.H1;
                if (l22Var2 != x22Var2.p1 && l22Var2 != x22Var2.w1) {
                    if (!l22Var2.W(z, i, i2, j2, x22Var2.w0())) {
                        x22Var2.dismiss();
                    }
                    R0 = false;
                } else {
                    R0 = x22Var2.R0(z, i, i2, j2, x22Var2.w0());
                }
                ry1 ry1Var2 = x22Var2.m1;
                if (ry1Var2 != null) {
                    ry1Var2.f(!R0);
                    x22Var2.m1 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void d() {
    }
}
