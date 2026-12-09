package defpackage;
public final class ya8 implements glc {
    public final byte a;
    public final bc8 b;

    public ya8(bc8 bc8Var, byte b) {
        this.a = b;
        this.b = bc8Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        bc8 bc8Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                ts1 ts1Var = bc8Var.J;
                if (ts1Var != null) {
                    ts1Var.E(num.intValue());
                    return;
                }
                return;
            default:
                bc8Var.r = false;
                bc8Var.R.setLoading(false);
                if (((Boolean) obj).booleanValue()) {
                    bc8Var.A0();
                    bc8Var.finishFragment();
                    bc8Var.I0();
                    return;
                }
                return;
        }
    }
}
