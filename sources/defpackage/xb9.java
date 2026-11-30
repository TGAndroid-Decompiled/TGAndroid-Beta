package defpackage;
public final class xb9 extends yp5 {
    public static final xb9 n;
    public final transient rs7 e;
    public final transient int f;
    public transient xp5 h;

    static {
        ?? obj = new Object();
        obj.d(3);
        n = new xb9(obj);
    }

    public xb9(rs7 rs7Var) {
        this.e = rs7Var;
        long j = 0;
        int i = 0;
        while (true) {
            int i2 = rs7Var.c;
            if (i < i2) {
                yye.j(i, i2);
                j += rs7Var.b[i];
                i++;
            } else {
                this.f = vse.d(j);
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
