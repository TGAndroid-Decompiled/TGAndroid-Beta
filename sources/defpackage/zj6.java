package defpackage;

import android.content.Context;
public final class zj6 extends bi6 {
    public final byte e;
    public final bsa f;

    public zj6(bk6 bk6Var, Context context, byte b) {
        super(bk6Var.v0, context);
        this.e = b;
        switch (b) {
            case 1:
                this.f = bk6Var;
                super(bk6Var.v0, context);
                return;
            default:
                this.f = bk6Var;
                return;
        }
    }

    @Override
    public final boolean a() {
        byte b = this.e;
        bsa bsaVar = this.f;
        switch (b) {
            case 0:
                return ((bk6) bsaVar).l0;
            case 1:
                return ((bk6) bsaVar).l0;
            default:
                return ((aj6) bsaVar).N;
        }
    }

    @Override
    public final boolean b() {
        byte b = this.e;
        bsa bsaVar = this.f;
        switch (b) {
            case 0:
                if (getVisibility() != 0) {
                    return false;
                }
                bk6 bk6Var = (bk6) bsaVar;
                if (bk6Var.b0 > 0 && bk6Var.U != null) {
                    return false;
                }
                return true;
            case 1:
                bk6 bk6Var2 = (bk6) bsaVar;
                if (!isClickable() || getVisibility() != 0 || bk6Var2.g0) {
                    return false;
                }
                zj6 zj6Var = bk6Var2.w;
                if ((zj6Var != null && zj6Var.getVisibility() != 8) || bk6Var2.l0) {
                    return false;
                }
                return true;
            default:
                if (getVisibility() != 0) {
                    return false;
                }
                aj6 aj6Var = (aj6) bsaVar;
                if (aj6Var.Q > 0 && aj6Var.O != null) {
                    return false;
                }
                return true;
        }
    }

    public zj6(aj6 aj6Var, Context context) {
        super(aj6Var.b0, context);
        this.e = (byte) 2;
        this.f = aj6Var;
    }
}
