package defpackage;
public abstract class zo9 extends yg0 implements yw4 {
    public final byte a;

    public zo9(int i, nz2 nz2Var) {
        super(nz2Var);
        if (nz2Var != null && nz2Var.getContext() != t54.a) {
            vi6.i("Coroutines with restricted suspension must have EmptyCoroutineContext");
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
    public final a03 getContext() {
        return t54.a;
    }

    @Override
    public final String toString() {
        if (getCompletion() == null) {
            pj9.a.getClass();
            return qj9.a(this);
        }
        return super.toString();
    }
}
