package defpackage;
public final class zs1 extends t37 {
    public final yv1 l;

    public zs1(yv1 yv1Var, es1 es1Var, hs1 hs1Var) {
        super(es1Var, hs1Var);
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
