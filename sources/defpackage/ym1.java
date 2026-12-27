package defpackage;
public final class ym1 extends fn1 {
    public final fn1 a;
    public final fn1 b;

    public ym1(fn1 fn1Var, fn1 fn1Var2) {
        this.a = fn1Var;
        fn1Var2.getClass();
        this.b = fn1Var2;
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
