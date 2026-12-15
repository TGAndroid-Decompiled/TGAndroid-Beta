package defpackage;
public abstract class zm9 extends yg0 implements qw4 {
    public final byte a;

    public zm9(int i, qz2 qz2Var) {
        super(qz2Var);
        if (qz2Var != null && qz2Var.getContext() != u54.a) {
            gi6.j("Coroutines with restricted suspension must have EmptyCoroutineContext");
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
    public final d03 getContext() {
        return u54.a;
    }

    @Override
    public final String toString() {
        if (getCompletion() == null) {
            rh9.a.getClass();
            return sh9.a(this);
        }
        return super.toString();
    }
}
