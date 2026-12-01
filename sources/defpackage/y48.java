package defpackage;
public final class y48 implements ed {
    public final byte a;
    public final d58 b;

    public y48(d58 d58Var, byte b) {
        this.a = b;
        this.b = d58Var;
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        d58 d58Var = this.b;
        switch (b) {
            case 0:
                d58Var.c(true);
                d58Var.R.M1(null, 0, true);
                return;
            default:
                d58Var.c(true);
                d58Var.R.finishFragment();
                return;
        }
    }
}
