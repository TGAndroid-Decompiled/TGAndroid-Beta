package defpackage;

import android.app.Activity;
import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class za extends gic {
    public final byte o3;
    public final Object p3;

    public za(Context context, int i, mq8 mq8Var, d29 d29Var, d29 d29Var2, iwb iwbVar, goa goaVar) {
        super(context, i, 0, false, mq8Var, d29Var, d29Var2, iwbVar, 3, 1);
        this.o3 = (byte) 3;
        this.p3 = goaVar;
    }

    @Override
    public final boolean J0(float f) {
        int i;
        switch (this.o3) {
            case 1:
                f32 f32Var = ((p32) this.p3).d;
                int M = bm.M(30.0f) + f32Var.f3.b[0];
                if (!f32Var.l1) {
                    i = f32Var.T.c;
                } else {
                    i = 0;
                }
                if (f < M + i) {
                    return false;
                }
                return true;
            default:
                return super.J0(f);
        }
    }

    @Override
    public final void M1() {
        switch (this.o3) {
            case 1:
                p32 p32Var = (p32) this.p3;
                p32Var.d.q1(p32Var, 0);
                return;
            default:
                return;
        }
    }

    @Override
    public final void R1() {
        switch (this.o3) {
            case 2:
                bm.e0(((cjb) this.p3).b, new io7(this, (byte) 2));
                return;
            default:
                return;
        }
    }

    @Override
    public final Integer b1(int i) {
        switch (this.o3) {
            case 2:
                return 0;
            case 3:
            default:
                return super.b1(i);
            case 4:
                return 0;
        }
    }

    @Override
    public final void o0(int i) {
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

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.o3;
        Object obj = this.p3;
        switch (b) {
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                p32 p32Var = (p32) obj;
                p32Var.d.q1(p32Var, 0);
                return;
            case 2:
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
            case 3:
                super.onLayout(z, i, i2, i3, i4);
                ((goa) obj).s();
                return;
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                ((jl9) obj).u0();
                return;
            case 5:
                super.onLayout(z, i, i2, i3, i4);
                ((dic) obj).c = -1;
                return;
        }
    }

    public za(cjb cjbVar, Activity activity, int i, hp7 hp7Var, dp6 dp6Var, g83 g83Var) {
        super(activity, i, 0, false, hp7Var, dp6Var, null, g83Var, -1, 0);
        this.o3 = (byte) 2;
        this.p3 = cjbVar;
    }

    public za(ib ibVar, Activity activity, int i, c cVar, xa xaVar, hq5 hq5Var) {
        super(activity, i, 0, false, cVar, xaVar, null, hq5Var);
        this.o3 = (byte) 0;
        this.p3 = ibVar;
    }

    public za(p32 p32Var, Context context, int i, c cVar, j32 j32Var, j32 j32Var2, iwb iwbVar) {
        super(context, i, 0, false, cVar, j32Var, j32Var2, iwbVar);
        this.o3 = (byte) 1;
        this.p3 = p32Var;
    }

    public za(e eVar, e eVar2, zkc zkcVar, elc elcVar, flc flcVar, byte b) {
        super(eVar2, zkcVar, elcVar, flcVar);
        this.o3 = b;
        this.p3 = eVar;
    }
}
