package defpackage;
public abstract class wk9 extends og0 implements tv4 {
    public final byte a;

    public wk9(int i, wy2 wy2Var) {
        super(wy2Var);
        if (wy2Var != null && wy2Var.getContext() != y44.a) {
            zf6.i("Coroutines with restricted suspension must have EmptyCoroutineContext");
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
    public final jz2 getContext() {
        return y44.a;
    }

    @Override
    public final String toString() {
        if (getCompletion() == null) {
            hf9.a.getClass();
            return if9.a(this);
        }
        return super.toString();
    }
}
