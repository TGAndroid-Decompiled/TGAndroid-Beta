package defpackage;
public final class xb1 extends cc1 {
    public final yb1 l0;

    public xb1(yb1 yb1Var, int i) {
        super(i);
        this.l0 = yb1Var;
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
