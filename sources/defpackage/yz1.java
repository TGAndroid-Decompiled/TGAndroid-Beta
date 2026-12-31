package defpackage;

import android.os.Build;
import android.text.Editable;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class yz1 implements te, kf9, hb9, gn0, f35, g35, o7, v42, qk, h72, z12 {
    public final byte a;
    public final s12 b;

    public yz1(s12 s12Var, byte b) {
        this.a = b;
        this.b = s12Var;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        long j;
        boolean R0;
        switch (this.a) {
            case 13:
                s12 s12Var = this.b;
                g12 g12Var = s12Var.K1;
                if (g12Var != s12Var.s1 && g12Var != s12Var.z1) {
                    if (!g12Var.W(z, i, i2, 0L, s12Var.v0())) {
                        s12Var.I4 = true;
                        s12Var.dismiss();
                        return;
                    }
                    return;
                }
                s12Var.R0(z, i, 0, s12Var.Z1, s12Var.v0());
                return;
            default:
                s12 s12Var2 = this.b;
                rx1 rx1Var = s12Var2.p1;
                if (rx1Var != null) {
                    j = rx1Var.i();
                } else {
                    j = 0;
                }
                long j2 = j;
                w02 w02Var = s12Var2.U1;
                s12Var2.Z1 = j2;
                w02Var.setEffect(j2);
                g12 g12Var2 = s12Var2.K1;
                if (g12Var2 != s12Var2.s1 && g12Var2 != s12Var2.z1) {
                    if (!g12Var2.W(z, i, i2, j2, s12Var2.v0())) {
                        s12Var2.dismiss();
                    }
                    R0 = false;
                } else {
                    R0 = s12Var2.R0(z, i, i2, j2, s12Var2.v0());
                }
                rx1 rx1Var2 = s12Var2.p1;
                if (rx1Var2 != null) {
                    rx1Var2.f(!R0);
                    s12Var2.p1 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(defpackage.mfc r87, android.text.Editable r88, defpackage.sm8 r89, java.util.ArrayList r90, final boolean r91, final int r92, final long r93) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yz1.b(mfc, android.text.Editable, sm8, java.util.ArrayList, boolean, int, long):void");
    }

    @Override
    public final void c(mfc mfcVar, int i, boolean z, int i2, long j) {
        byte b = this.a;
        s12 s12Var = this.b;
        switch (b) {
            case 12:
                ((wu1) s12Var.n1).c(mfcVar, i, z, i2, 0L);
                return;
            case 15:
                ((wu1) s12Var.n1).c(mfcVar, i, z, i2, j);
                return;
            default:
                ((wu1) s12Var.n1).c(mfcVar, i, z, i2, j);
                return;
        }
    }

    @Override
    public final void d(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        Editable editable2;
        s12 s12Var = this.b;
        z12 z12Var = s12Var.c1;
        if (z12Var != null) {
            z12Var.d(arrayList, editable, z, i, i2, j, z2, j2);
            return;
        }
        e eVar = s12Var.n1;
        if (eVar != null && (eVar instanceof wu1)) {
            wu1 wu1Var = (wu1) eVar;
            if (wu1Var.y5()) {
                wu1Var.N6(editable, null);
                l5 accountInstance = wu1Var.getAccountInstance();
                if (editable != null) {
                    editable2 = editable;
                } else {
                    editable2 = null;
                }
                long j3 = wu1Var.q6;
                z77 z77Var = wu1Var.K5;
                z77 z77Var2 = wu1Var.q4;
                z77 z77Var3 = wu1Var.M5;
                v8a h7 = wu1Var.h7();
                tq3 tq3Var = hba.M;
                new Thread(new o9a(null, arrayList, j3, accountInstance, editable2, false, null, z77Var3, z77Var, z77Var2, z, i, i2, null, h7, j, z2, j2, null)).start();
                wu1Var.K4();
                return;
            }
            return;
        }
        m12 m12Var = s12Var.g3;
        if (m12Var != null) {
            m12Var.K0(arrayList, editable, z, i, i2, j, z2, j2);
        }
    }

    @Override
    public final int e(wue wueVar, boolean z) {
        float f;
        int i;
        byte b = this.a;
        s12 s12Var = this.b;
        switch (b) {
            case 4:
                if (a3i.e(262144)) {
                    f = 0.85f;
                } else {
                    f = 0.76f;
                }
                if (z) {
                    i = ave.U6;
                } else {
                    i = ave.c5;
                }
                int u0 = ave.u0(i, wueVar);
                int u02 = ave.u0(ave.X5, wueVar);
                if (s12Var.o3) {
                    return en2.f(0.75f, u02, s12Var.p3);
                }
                return u3h.n(f, u0, u02);
            case 5:
                if (s12Var.o3) {
                    return 0;
                }
                if (!z) {
                    return -1;
                }
                return 687865855;
            case 6:
                if (s12Var.o3) {
                    return 0;
                }
                if (!z) {
                    return -1;
                }
                return 352321535;
            default:
                if (s12Var.o3) {
                    if (pm.B(s12Var.p3) <= 0.72f) {
                        return 1090519039;
                    }
                } else if (z) {
                    return 0;
                }
                return 536870912;
        }
    }

    @Override
    public final boolean f(int i, View view) {
        s8d s8dVar;
        if (view instanceof h12) {
            h12 h12Var = (h12) view;
            s12 s12Var = this.b;
            if (!s12Var.Z0 && (s8dVar = h12Var.b) != null) {
                s12Var.D0(h12Var.c, s8dVar);
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void g(lf9 lf9Var) {
        this.b.A0();
    }

    @Override
    public final int h() {
        return ave.u0(ave.X5, this.b.a);
    }

    @Override
    public final void l(int i) {
        this.b.j2.getActionBarMenuOnItemClick().b(i);
    }

    @Override
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        s12 s12Var = this.b;
        switch (b) {
            case 0:
                s12Var.I4 = true;
                s12Var.dismiss();
                return;
            default:
                s12Var.C0();
                return;
        }
    }

    @Override
    public final void r(int i) {
        boolean z;
        s12 s12Var = this.b;
        j35 j35Var = s12Var.e;
        y25 y25Var = s12Var.K4;
        if (Build.VERSION.SDK_INT >= 31 && y25Var != null && j35.f().a) {
            if (o3h.a(i, 4) || o3h.a(i, 2)) {
                t35 e = j35Var.e();
                e.b(0.0f, s12Var.d.getWidth(), s12Var.d.getHeight());
                y25Var.g(e);
            }
            y25Var.c = s12Var.O4;
            y25Var.d = s12Var.d;
            if (j35Var.j > 0) {
                z = true;
            } else {
                z = false;
            }
            y25Var.f(!z);
            int i2 = j35Var.k;
            int i3 = j35Var.l;
            y25Var.t = i2;
            y25Var.u = i3;
            y25Var.h();
            s12Var.P4++;
            y25Var.e();
        }
    }

    @Override
    public final void a() {
    }
}
