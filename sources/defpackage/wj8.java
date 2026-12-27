package defpackage;
public final class wj8 implements qhe {
    public final byte a;
    public final yk8 b;

    public wj8(yk8 yk8Var, byte b) {
        this.a = b;
        this.b = yk8Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        yk8 yk8Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                zt1 zt1Var = yk8Var.M;
                if (zt1Var != null) {
                    zt1Var.E(num.intValue());
                    return;
                }
                return;
            default:
                yk8Var.r = false;
                yk8Var.U.setLoading(false);
                if (((Boolean) obj).booleanValue()) {
                    yk8Var.I0();
                    yk8Var.finishFragment();
                    yk8Var.Q0();
                    return;
                }
                return;
        }
    }
}
