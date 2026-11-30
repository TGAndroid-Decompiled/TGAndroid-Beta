package defpackage;
public abstract class wh9 extends qf0 implements ut4 {
    public final byte a;

    public wh9(int i, kx2 kx2Var) {
        super(kx2Var);
        if (kx2Var != null && kx2Var.getContext() != g34.a) {
            wd6.i("Coroutines with restricted suspension must have EmptyCoroutineContext");
            throw null;
        } else {
            this.a = i;
        }
    }

    @Override
    public final int getArity() {
        return this.a;
    }

    @Override
    public final xx2 getContext() {
        return g34.a;
    }

    @Override
    public final String toString() {
        if (getCompletion() == null) {
            hc9.a.getClass();
            return ic9.a(this);
        }
        return super.toString();
    }
}
