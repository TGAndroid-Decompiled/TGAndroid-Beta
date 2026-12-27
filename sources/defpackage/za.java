package defpackage;

import android.app.Activity;
import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class za extends cee {
    public final byte q3;
    public final Object r3;

    public za(Context context, int i, hz8 hz8Var, db9 db9Var, db9 db9Var2, krd krdVar, uya uyaVar) {
        super(context, i, 0, false, hz8Var, db9Var, db9Var2, krdVar, 3, 1);
        this.q3 = (byte) 3;
        this.r3 = uyaVar;
    }

    @Override
    public final boolean L0(float f) {
        int i;
        switch (this.q3) {
            case 1:
                t42 t42Var = ((d52) this.r3).d;
                int M = an.M(30.0f) + t42Var.i3.b[0];
                if (!t42Var.o1) {
                    i = t42Var.W.c;
                } else {
                    i = 0;
                }
                if (f < M + i) {
                    return false;
                }
                return true;
            default:
                return super.L0(f);
        }
    }

    @Override
    public final void O1() {
        switch (this.q3) {
            case 1:
                d52 d52Var = (d52) this.r3;
                d52Var.d.q1(d52Var, 0);
                return;
            default:
                return;
        }
    }

    @Override
    public final void T1() {
        switch (this.q3) {
            case 2:
                an.e0(((hub) this.r3).b, new gi7(this, (byte) 4));
                return;
            default:
                return;
        }
    }

    @Override
    public final Integer d1(int i) {
        switch (this.q3) {
            case 2:
                return 0;
            case 3:
            default:
                return super.d1(i);
            case 4:
                return 0;
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.q3;
        Object obj = this.r3;
        switch (b) {
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                d52 d52Var = (d52) obj;
                d52Var.d.q1(d52Var, 0);
                return;
            case 2:
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
            case 3:
                super.onLayout(z, i, i2, i3, i4);
                ((uya) obj).s();
                return;
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                ((uu9) obj).F0();
                return;
            case 5:
                super.onLayout(z, i, i2, i3, i4);
                ((yde) obj).c = -1;
                return;
        }
    }

    @Override
    public final void q0(int i) {
        gb gbVar;
        switch (this.q3) {
            case 0:
                if (!canScrollVertically(1) && (gbVar = ((ib) this.r3).H) != null && gbVar.h) {
                    gbVar.d();
                    return;
                }
                return;
            default:
                return;
        }
    }

    public za(hub hubVar, Activity activity, int i, cx7 cx7Var, cs6 cs6Var, ua3 ua3Var) {
        super(activity, i, 0, false, cx7Var, cs6Var, null, ua3Var, -1, 0);
        this.q3 = (byte) 2;
        this.r3 = hubVar;
    }

    public za(ib ibVar, Activity activity, int i, d dVar, xa xaVar, ww5 ww5Var) {
        super(activity, i, 0, false, dVar, xaVar, null, ww5Var);
        this.q3 = (byte) 0;
        this.r3 = ibVar;
    }

    public za(d52 d52Var, Context context, int i, d dVar, x42 x42Var, x42 x42Var2, krd krdVar) {
        super(context, i, 0, false, dVar, x42Var, x42Var2, krdVar);
        this.q3 = (byte) 1;
        this.r3 = d52Var;
    }

    public za(e eVar, e eVar2, jhe jheVar, ohe oheVar, phe pheVar, byte b) {
        super(eVar2, jheVar, oheVar, pheVar);
        this.q3 = b;
        this.r3 = eVar;
    }
}
