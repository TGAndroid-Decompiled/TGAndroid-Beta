package defpackage;
public abstract class zg9 extends qg0 implements ut4 {
    public final byte a;

    public zg9(int i, fy2 fy2Var) {
        super(fy2Var);
        if (fy2Var != null && fy2Var.getContext() != z34.a) {
            no5.i("Coroutines with restricted suspension must have EmptyCoroutineContext");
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
    public final sy2 getContext() {
        return z34.a;
    }

    @Override
    public final String toString() {
        if (getCompletion() == null) {
            kb9.a.getClass();
            return lb9.a(this);
        }
        return super.toString();
    }
}
