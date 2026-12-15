package defpackage;
public abstract class wm9 extends yg0 implements ow4 {
    public final byte a;

    public wm9(int i, qz2 qz2Var) {
        super(qz2Var);
        if (qz2Var != null && qz2Var.getContext() != s54.a) {
            ei6.j("Coroutines with restricted suspension must have EmptyCoroutineContext");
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
        return s54.a;
    }

    @Override
    public final String toString() {
        if (getCompletion() == null) {
            oh9.a.getClass();
            return ph9.a(this);
        }
        return super.toString();
    }
}
