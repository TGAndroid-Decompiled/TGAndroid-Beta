package defpackage;
public final class yk1 extends fl1 {
    public final fl1 a;
    public final fl1 b;

    public yk1(fl1 fl1Var, fl1 fl1Var2) {
        this.a = fl1Var;
        fl1Var2.getClass();
        this.b = fl1Var2;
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
