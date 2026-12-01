package defpackage;

import android.content.Context;
public final class yj6 extends ai6 {
    public final byte e;
    public final yra f;

    public yj6(ak6 ak6Var, Context context, byte b) {
        super(ak6Var.v0, context);
        this.e = b;
        switch (b) {
            case 1:
                this.f = ak6Var;
                super(ak6Var.v0, context);
                return;
            default:
                this.f = ak6Var;
                return;
        }
    }

    @Override
    public final boolean a() {
        byte b = this.e;
        yra yraVar = this.f;
        switch (b) {
            case 0:
                return ((ak6) yraVar).l0;
            case 1:
                return ((ak6) yraVar).l0;
            default:
                return ((zi6) yraVar).N;
        }
    }

    @Override
    public final boolean b() {
        byte b = this.e;
        yra yraVar = this.f;
        switch (b) {
            case 0:
                if (getVisibility() != 0) {
                    return false;
                }
                ak6 ak6Var = (ak6) yraVar;
                if (ak6Var.b0 > 0 && ak6Var.U != null) {
                    return false;
                }
                return true;
            case 1:
                ak6 ak6Var2 = (ak6) yraVar;
                if (!isClickable() || getVisibility() != 0 || ak6Var2.g0) {
                    return false;
                }
                yj6 yj6Var = ak6Var2.w;
                if ((yj6Var != null && yj6Var.getVisibility() != 8) || ak6Var2.l0) {
                    return false;
                }
                return true;
            default:
                if (getVisibility() != 0) {
                    return false;
                }
                zi6 zi6Var = (zi6) yraVar;
                if (zi6Var.Q > 0 && zi6Var.O != null) {
                    return false;
                }
                return true;
        }
    }

    public yj6(zi6 zi6Var, Context context) {
        super(zi6Var.b0, context);
        this.e = (byte) 2;
        this.f = zi6Var;
    }
}
