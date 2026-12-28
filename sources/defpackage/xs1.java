package defpackage;
public final class xs1 extends m27 {
    public final yv1 l;

    public xs1(yv1 yv1Var, cs1 cs1Var, fs1 fs1Var) {
        super(cs1Var, fs1Var);
        this.l = yv1Var;
    }

    @Override
    public final void e(int i) {
        if (this.l.zb) {
            if (i == 0) {
                i = 1;
            } else if (i == 1) {
                i = 0;
            }
        }
        this.b = i;
    }
}
