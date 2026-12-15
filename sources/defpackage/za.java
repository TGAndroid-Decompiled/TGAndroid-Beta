package defpackage;

import android.app.Activity;
import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class za extends akc {
    public final byte o3;
    public final Object p3;

    public za(Context context, int i, ir8 ir8Var, b39 b39Var, b39 b39Var2, cyb cybVar, opa opaVar) {
        super(context, i, 0, false, ir8Var, b39Var, b39Var2, cybVar, 3, 1);
        this.o3 = (byte) 3;
        this.p3 = opaVar;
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
                bm.e0(((vkb) this.p3).b, new ob7(this, (byte) 4));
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
                ((opa) obj).s();
                return;
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                ((km9) obj).z0();
                return;
            case 5:
                super.onLayout(z, i, i2, i3, i4);
                ((xjc) obj).c = -1;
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

    public za(vkb vkbVar, Activity activity, int i, wp7 wp7Var, ws6 ws6Var, s83 s83Var) {
        super(activity, i, 0, false, wp7Var, ws6Var, null, s83Var, -1, 0);
        this.o3 = (byte) 2;
        this.p3 = vkbVar;
    }

    public za(ib ibVar, Activity activity, int i, c cVar, xa xaVar, gr5 gr5Var) {
        super(activity, i, 0, false, cVar, xaVar, null, gr5Var);
        this.o3 = (byte) 0;
        this.p3 = ibVar;
    }

    public za(l32 l32Var, Context context, int i, c cVar, f32 f32Var, f32 f32Var2, cyb cybVar) {
        super(context, i, 0, false, cVar, f32Var, f32Var2, cybVar);
        this.o3 = (byte) 1;
        this.p3 = l32Var;
    }

    public za(e eVar, e eVar2, vmc vmcVar, anc ancVar, bnc bncVar, byte b) {
        super(eVar2, vmcVar, ancVar, bncVar);
        this.o3 = b;
        this.p3 = eVar;
    }
}
