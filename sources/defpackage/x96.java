package defpackage;
public final class x96 implements Runnable {
    public final byte a;
    public final ea6 b;

    public x96(ea6 ea6Var, byte b) {
        this.a = b;
        this.b = ea6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ea6 ea6Var = this.b;
        switch (b) {
            case 0:
                l11.u(ea6Var.getParentActivity(), ag6.M0(2131745828, null));
                return;
            case 1:
                ea6Var.r.d.requestFocus();
                pl.G3(ea6Var.r.d);
                return;
            default:
                ea6Var.r.d.clearFocus();
                pl.v1(ea6Var.r.d);
                return;
        }
    }
}
