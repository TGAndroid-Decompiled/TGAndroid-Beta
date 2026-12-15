package defpackage;
public final class xb8 implements cnc {
    public final byte a;
    public final ad8 b;

    public xb8(ad8 ad8Var, byte b) {
        this.a = b;
        this.b = ad8Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ad8 ad8Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                rs1 rs1Var = ad8Var.J;
                if (rs1Var != null) {
                    rs1Var.E(num.intValue());
                    return;
                }
                return;
            default:
                ad8Var.r = false;
                ad8Var.R.setLoading(false);
                if (((Boolean) obj).booleanValue()) {
                    ad8Var.B0();
                    ad8Var.finishFragment();
                    ad8Var.J0();
                    return;
                }
                return;
        }
    }
}
