package defpackage;

import android.app.Activity;
import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class za extends ptc {
    public final byte q3;
    public final Object r3;

    public za(Context context, int i, my8 my8Var, ia9 ia9Var, ia9 ia9Var2, z6c z6cVar, dya dyaVar) {
        super(context, i, 0, false, my8Var, ia9Var, ia9Var2, z6cVar, 3, 1);
        this.q3 = (byte) 3;
        this.r3 = dyaVar;
    }

    @Override
    public final boolean L0(float f) {
        int i;
        switch (this.q3) {
            case 1:
                y42 y42Var = ((i52) this.r3).d;
                int M = cn.M(30.0f) + y42Var.i3.b[0];
                if (!y42Var.o1) {
                    i = y42Var.W.c;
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
                i52 i52Var = (i52) this.r3;
                i52Var.d.q1(i52Var, 0);
                return;
            default:
                return;
        }
    }

    @Override
    public final void T1() {
        switch (this.q3) {
            case 2:
                cn.e0(((qtb) this.r3).b, new bi7(this, (byte) 4));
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
                i52 i52Var = (i52) obj;
                i52Var.d.q1(i52Var, 0);
                return;
            case 2:
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
            case 3:
                super.onLayout(z, i, i2, i3, i4);
                ((dya) obj).s();
                return;
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                ((zt9) obj).H0();
                return;
            case 5:
                super.onLayout(z, i, i2, i3, i4);
                ((ltc) obj).c = -1;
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

    public za(qtb qtbVar, Activity activity, int i, sw7 sw7Var, gs6 gs6Var, ab3 ab3Var) {
        super(activity, i, 0, false, sw7Var, gs6Var, null, ab3Var, -1, 0);
        this.q3 = (byte) 2;
        this.r3 = qtbVar;
    }

    public za(ib ibVar, Activity activity, int i, c cVar, xa xaVar, bx5 bx5Var) {
        super(activity, i, 0, false, cVar, xaVar, null, bx5Var);
        this.q3 = (byte) 0;
        this.r3 = ibVar;
    }

    public za(i52 i52Var, Context context, int i, c cVar, c52 c52Var, c52 c52Var2, z6c z6cVar) {
        super(context, i, 0, false, cVar, c52Var, c52Var2, z6cVar);
        this.q3 = (byte) 1;
        this.r3 = i52Var;
    }

    public za(e eVar, e eVar2, vwc vwcVar, axc axcVar, bxc bxcVar, byte b) {
        super(eVar2, vwcVar, axcVar, bxcVar);
        this.q3 = b;
        this.r3 = eVar;
    }
}
