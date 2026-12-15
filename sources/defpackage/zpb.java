package defpackage;
public abstract class zpb extends rz2 implements qw4 {
    private final int arity;

    public zpb(int i, qz2 qz2Var) {
        super(qz2Var);
        this.arity = i;
    }

    @Override
    public int getArity() {
        return this.arity;
    }

    @Override
    public String toString() {
        if (getCompletion() == null) {
            rh9.a.getClass();
            return sh9.a(this);
        }
        return super.toString();
    }
}
