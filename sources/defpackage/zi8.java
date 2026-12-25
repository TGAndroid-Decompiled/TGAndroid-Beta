package defpackage;
public final class zi8 implements cxc {
    public final byte a;
    public final ck8 b;

    public zi8(ck8 ck8Var, byte b) {
        this.a = b;
        this.b = ck8Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ck8 ck8Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                eu1 eu1Var = ck8Var.M;
                if (eu1Var != null) {
                    eu1Var.E(num.intValue());
                    return;
                }
                return;
            default:
                ck8Var.r = false;
                ck8Var.U.setLoading(false);
                if (((Boolean) obj).booleanValue()) {
                    ck8Var.I0();
                    ck8Var.finishFragment();
                    ck8Var.Q0();
                    return;
                }
                return;
        }
    }
}
