package defpackage;

import android.content.Context;
public final class ws6 extends vq6 {
    public final byte e;
    public final r4b f;

    public ws6(ys6 ys6Var, Context context, byte b) {
        super(ys6Var.y0, context);
        this.e = b;
        switch (b) {
            case 1:
                this.f = ys6Var;
                super(ys6Var.y0, context);
                return;
            default:
                this.f = ys6Var;
                return;
        }
    }

    @Override
    public final boolean a() {
        byte b = this.e;
        r4b r4bVar = this.f;
        switch (b) {
            case 0:
                return ((ys6) r4bVar).o0;
            case 1:
                return ((ys6) r4bVar).o0;
            default:
                return ((ur6) r4bVar).Q;
        }
    }

    @Override
    public final boolean b() {
        byte b = this.e;
        r4b r4bVar = this.f;
        switch (b) {
            case 0:
                if (getVisibility() != 0) {
                    return false;
                }
                ys6 ys6Var = (ys6) r4bVar;
                if (ys6Var.e0 > 0 && ys6Var.a0 != null) {
                    return false;
                }
                return true;
            case 1:
                ys6 ys6Var2 = (ys6) r4bVar;
                if (!isClickable() || getVisibility() != 0 || ys6Var2.j0) {
                    return false;
                }
                ws6 ws6Var = ys6Var2.w;
                if ((ws6Var != null && ws6Var.getVisibility() != 8) || ys6Var2.o0) {
                    return false;
                }
                return true;
            default:
                if (getVisibility() != 0) {
                    return false;
                }
                ur6 ur6Var = (ur6) r4bVar;
                if (ur6Var.T > 0 && ur6Var.R != null) {
                    return false;
                }
                return true;
        }
    }

    public ws6(ur6 ur6Var, Context context) {
        super(ur6Var.e0, context);
        this.e = (byte) 2;
        this.f = ur6Var;
    }
}
