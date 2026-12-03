package defpackage;
public final class ye9 extends ss5 {
    public static final ye9 n;
    public final transient tv7 e;
    public final transient int f;
    public transient rs5 h;

    static {
        ?? obj = new Object();
        obj.d(3);
        n = new ye9(obj);
    }

    public ye9(tv7 tv7Var) {
        this.e = tv7Var;
        long j = 0;
        int i = 0;
        while (true) {
            int i2 = tv7Var.c;
            if (i < i2) {
                v2f.j(i, i2);
                j += tv7Var.b[i];
                i++;
            } else {
                this.f = twe.d(j);
                return;
            }
        }
    }

    @Override
    public final boolean m() {
        throw null;
    }

    @Override
    public final int size() {
        return this.f;
    }
}
