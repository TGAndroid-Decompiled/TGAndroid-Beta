package defpackage;
public final class wb1 extends bc1 {
    public final xb1 l0;

    public wb1(xb1 xb1Var, int i) {
        super(i);
        this.l0 = xb1Var;
    }

    @Override
    public final void finishFragment() {
        setFinishing(true);
        this.l0.dismiss();
    }

    @Override
    public final void removeSelfFromStack() {
        this.l0.dismiss();
    }
}
