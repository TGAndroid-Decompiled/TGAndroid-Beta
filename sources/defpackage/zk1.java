package defpackage;
public final class zk1 extends gl1 {
    public final gl1 a;
    public final gl1 b;

    public zk1(gl1 gl1Var, gl1 gl1Var2) {
        this.a = gl1Var;
        gl1Var2.getClass();
        this.b = gl1Var2;
    }

    @Override
    public final boolean b(char c) {
        if (this.a.b(c) && this.b.b(c)) {
            return true;
        }
        return false;
    }

    public final String toString() {
        return "CharMatcher.and(" + this.a + ", " + this.b + ")";
    }
}
