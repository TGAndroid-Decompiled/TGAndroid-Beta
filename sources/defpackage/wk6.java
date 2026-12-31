package defpackage;

import android.content.Context;
public final class wk6 extends ui6 {
    public final byte e;
    public final iqa f;

    public wk6(yk6 yk6Var, Context context, byte b) {
        super(yk6Var.y0, context);
        this.e = b;
        switch (b) {
            case 1:
                this.f = yk6Var;
                super(yk6Var.y0, context);
                return;
            default:
                this.f = yk6Var;
                return;
        }
    }

    @Override
    public final boolean a() {
        byte b = this.e;
        iqa iqaVar = this.f;
        switch (b) {
            case 0:
                return ((yk6) iqaVar).o0;
            case 1:
                return ((yk6) iqaVar).o0;
            default:
                return ((vj6) iqaVar).Q;
        }
    }

    @Override
    public final boolean b() {
        byte b = this.e;
        iqa iqaVar = this.f;
        switch (b) {
            case 0:
                if (getVisibility() != 0) {
                    return false;
                }
                yk6 yk6Var = (yk6) iqaVar;
                if (yk6Var.e0 > 0 && yk6Var.a0 != null) {
                    return false;
                }
                return true;
            case 1:
                yk6 yk6Var2 = (yk6) iqaVar;
                if (!isClickable() || getVisibility() != 0 || yk6Var2.j0) {
                    return false;
                }
                wk6 wk6Var = yk6Var2.w;
                if ((wk6Var != null && wk6Var.getVisibility() != 8) || yk6Var2.o0) {
                    return false;
                }
                return true;
            default:
                if (getVisibility() != 0) {
                    return false;
                }
                vj6 vj6Var = (vj6) iqaVar;
                if (vj6Var.T > 0 && vj6Var.R != null) {
                    return false;
                }
                return true;
        }
    }

    public wk6(vj6 vj6Var, Context context) {
        super(vj6Var.e0, context);
        this.e = (byte) 2;
        this.f = vj6Var;
    }
}
