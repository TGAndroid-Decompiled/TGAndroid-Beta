package defpackage;
public final class zs1 extends v07 {
    public final gw1 x;

    public zs1(gw1 gw1Var, cs1 cs1Var, fs1 fs1Var) {
        super(cs1Var, fs1Var);
        this.x = gw1Var;
    }

    @Override
    public final void p(int i) {
        if (this.x.pb) {
            if (i == 0) {
                i = 1;
            } else if (i == 1) {
                i = 0;
            }
        }
        this.b = i;
    }
}
