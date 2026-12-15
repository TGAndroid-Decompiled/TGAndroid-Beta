package defpackage;

import android.app.Activity;
import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class za extends pjc {
    public final byte o3;
    public final Object p3;

    public za(Context context, int i, cr8 cr8Var, v29 v29Var, v29 v29Var2, rxb rxbVar, ipa ipaVar) {
        super(context, i, 0, false, cr8Var, v29Var, v29Var2, rxbVar, 3, 1);
        this.o3 = (byte) 3;
        this.p3 = ipaVar;
    }

    @Override
    public final boolean K0(float f) {
        int i;
        switch (this.o3) {
            case 1:
                b32 b32Var = ((l32) this.p3).d;
                int M = bm.M(30.0f) + b32Var.f3.b[0];
                if (!b32Var.l1) {
                    i = b32Var.T.c;
                } else {
                    i = 0;
                }
                if (f < M + i) {
                    return false;
                }
                return true;
            default:
                return super.K0(f);
        }
    }

    @Override
    public final void M1() {
        switch (this.o3) {
            case 1:
                l32 l32Var = (l32) this.p3;
                l32Var.d.q1(l32Var, 0);
                return;
            default:
                return;
        }
    }

    @Override
    public final void R1() {
        switch (this.o3) {
            case 2:
                bm.e0(((jkb) this.p3).b, new lc7(this, (byte) 3));
                return;
            default:
                return;
        }
    }

    @Override
    public final Integer c1(int i) {
        switch (this.o3) {
            case 2:
                return 0;
            case 3:
            default:
                return super.c1(i);
            case 4:
                return 0;
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.o3;
        Object obj = this.p3;
        switch (b) {
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                l32 l32Var = (l32) obj;
                l32Var.d.q1(l32Var, 0);
                return;
            case 2:
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
            case 3:
                super.onLayout(z, i, i2, i3, i4);
                ((ipa) obj).s();
                return;
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                ((em9) obj).z0();
                return;
            case 5:
                super.onLayout(z, i, i2, i3, i4);
                ((mjc) obj).c = -1;
                return;
        }
    }

    @Override
    public final void p0(int i) {
        gb gbVar;
        switch (this.o3) {
            case 0:
                if (!canScrollVertically(1) && (gbVar = ((ib) this.p3).E) != null && gbVar.h) {
                    gbVar.d();
                    return;
                }
                return;
            default:
                return;
        }
    }

    public za(jkb jkbVar, Activity activity, int i, qp7 qp7Var, rs6 rs6Var, s83 s83Var) {
        super(activity, i, 0, false, qp7Var, rs6Var, null, s83Var, -1, 0);
        this.o3 = (byte) 2;
        this.p3 = jkbVar;
    }

    public za(ib ibVar, Activity activity, int i, c cVar, xa xaVar, br5 br5Var) {
        super(activity, i, 0, false, cVar, xaVar, null, br5Var);
        this.o3 = (byte) 0;
        this.p3 = ibVar;
    }

    public za(l32 l32Var, Context context, int i, c cVar, f32 f32Var, f32 f32Var2, rxb rxbVar) {
        super(context, i, 0, false, cVar, f32Var, f32Var2, rxbVar);
        this.o3 = (byte) 1;
        this.p3 = l32Var;
    }

    public za(e eVar, e eVar2, jmc jmcVar, omc omcVar, pmc pmcVar, byte b) {
        super(eVar2, jmcVar, omcVar, pmcVar);
        this.o3 = b;
        this.p3 = eVar;
    }
}
