package defpackage;
public final class ze9 extends us5 {
    public static final ze9 n;
    public final transient uv7 e;
    public final transient int f;
    public transient ts5 h;

    static {
        ?? obj = new Object();
        obj.d(3);
        n = new ze9(obj);
    }

    public ze9(uv7 uv7Var) {
        this.e = uv7Var;
        long j = 0;
        int i = 0;
        while (true) {
            int i2 = uv7Var.c;
            if (i < i2) {
                v2f.j(i, i2);
                j += uv7Var.b[i];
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
