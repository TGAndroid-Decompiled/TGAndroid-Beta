package defpackage;

import android.app.Activity;
import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class za extends yuc {
    public final byte q3;
    public final Object r3;

    public za(Context context, int i, mz8 mz8Var, hb9 hb9Var, hb9 hb9Var2, h8c h8cVar, dza dzaVar) {
        super(context, i, 0, false, mz8Var, hb9Var, hb9Var2, h8cVar, 3, 1);
        this.q3 = (byte) 3;
        this.r3 = dzaVar;
    }

    @Override
    public final boolean L0(float f) {
        int i;
        switch (this.q3) {
            case 1:
                a52 a52Var = ((k52) this.r3).d;
                int M = cn.M(30.0f) + a52Var.i3.b[0];
                if (!a52Var.o1) {
                    i = a52Var.W.c;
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
    public final void N1() {
        switch (this.q3) {
            case 1:
                k52 k52Var = (k52) this.r3;
                k52Var.d.q1(k52Var, 0);
                return;
            default:
                return;
        }
    }

    @Override
    public final void S1() {
        switch (this.q3) {
            case 2:
                cn.e0(((oub) this.r3).b, new sj7(this, (byte) 3));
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
                k52 k52Var = (k52) obj;
                k52Var.d.q1(k52Var, 0);
                return;
            case 2:
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
            case 3:
                super.onLayout(z, i, i2, i3, i4);
                ((dza) obj).s();
                return;
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                ((zu9) obj).J0();
                return;
            case 5:
                super.onLayout(z, i, i2, i3, i4);
                ((uuc) obj).c = -1;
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

    public za(oub oubVar, Activity activity, int i, gx7 gx7Var, xs6 xs6Var, cb3 cb3Var) {
        super(activity, i, 0, false, gx7Var, xs6Var, null, cb3Var, -1, 0);
        this.q3 = (byte) 2;
        this.r3 = oubVar;
    }

    public za(ib ibVar, Activity activity, int i, c cVar, xa xaVar, fx5 fx5Var) {
        super(activity, i, 0, false, cVar, xaVar, null, fx5Var);
        this.q3 = (byte) 0;
        this.r3 = ibVar;
    }

    public za(k52 k52Var, Context context, int i, c cVar, e52 e52Var, e52 e52Var2, h8c h8cVar) {
        super(context, i, 0, false, cVar, e52Var, e52Var2, h8cVar);
        this.q3 = (byte) 1;
        this.r3 = k52Var;
    }

    public za(e eVar, e eVar2, dyc dycVar, iyc iycVar, jyc jycVar, byte b) {
        super(eVar2, dycVar, iycVar, jycVar);
        this.q3 = b;
        this.r3 = eVar;
    }
}
