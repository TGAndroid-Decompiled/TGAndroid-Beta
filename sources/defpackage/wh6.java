package defpackage;

import android.content.Context;
public final class wh6 extends yf6 {
    public final byte e;
    public final ppa f;

    public wh6(yh6 yh6Var, Context context, byte b) {
        super(yh6Var.v0, context);
        this.e = b;
        switch (b) {
            case 1:
                this.f = yh6Var;
                super(yh6Var.v0, context);
                return;
            default:
                this.f = yh6Var;
                return;
        }
    }

    @Override
    public final boolean a() {
        byte b = this.e;
        ppa ppaVar = this.f;
        switch (b) {
            case 0:
                return ((yh6) ppaVar).l0;
            case 1:
                return ((yh6) ppaVar).l0;
            default:
                return ((xg6) ppaVar).N;
        }
    }

    @Override
    public final boolean b() {
        byte b = this.e;
        ppa ppaVar = this.f;
        switch (b) {
            case 0:
                if (getVisibility() != 0) {
                    return false;
                }
                yh6 yh6Var = (yh6) ppaVar;
                if (yh6Var.b0 > 0 && yh6Var.U != null) {
                    return false;
                }
                return true;
            case 1:
                yh6 yh6Var2 = (yh6) ppaVar;
                if (!isClickable() || getVisibility() != 0 || yh6Var2.g0) {
                    return false;
                }
                wh6 wh6Var = yh6Var2.w;
                if ((wh6Var != null && wh6Var.getVisibility() != 8) || yh6Var2.l0) {
                    return false;
                }
                return true;
            default:
                if (getVisibility() != 0) {
                    return false;
                }
                xg6 xg6Var = (xg6) ppaVar;
                if (xg6Var.Q > 0 && xg6Var.O != null) {
                    return false;
                }
                return true;
        }
    }

    public wh6(xg6 xg6Var, Context context) {
        super(xg6Var.b0, context);
        this.e = (byte) 2;
        this.f = xg6Var;
    }
}
