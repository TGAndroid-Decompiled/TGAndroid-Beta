package defpackage;
public final class y38 implements fd {
    public final byte a;
    public final c48 b;

    public y38(c48 c48Var, byte b) {
        this.a = b;
        this.b = c48Var;
    }

    @Override
    public final void u(id idVar, int i) {
        byte b = this.a;
        c48 c48Var = this.b;
        switch (b) {
            case 0:
                c48Var.c(true);
                c48Var.R.M1(null, 0, true);
                return;
            default:
                c48Var.c(true);
                c48Var.R.finishFragment();
                return;
        }
    }
}
