package defpackage;
public final class y58 implements wy2 {
    public final so1 a;

    public y58(so1 so1Var) {
        this.a = so1Var;
    }

    @Override
    public final jz2 getContext() {
        return y44.a;
    }

    @Override
    public final void resumeWith(Object obj) {
        boolean z = obj instanceof xk9;
        so1 so1Var = this.a;
        if (z) {
            so1Var.a(null, ((xk9) obj).a);
        } else {
            so1Var.a(obj, null);
        }
    }
}
