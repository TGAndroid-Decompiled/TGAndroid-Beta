package defpackage;
public final class zq9 extends d16 {
    public static final zq9 n;
    public final transient q68 e;
    public final transient int f;
    public transient c16 h;

    static {
        ?? obj = new Object();
        obj.d(3);
        n = new zq9(obj);
    }

    public zq9(q68 q68Var) {
        this.e = q68Var;
        long j = 0;
        int i = 0;
        while (true) {
            int i2 = q68Var.c;
            if (i < i2) {
                i4h.j(i, i2);
                j += q68Var.b[i];
                i++;
            } else {
                this.f = wxg.e(j);
                return;
            }
        }
    }

    @Override
    public final boolean m() {
        throw null;
    }

    @Override
    public final f16 o() {
        c16 c16Var = this.h;
        if (c16Var == null) {
            c16 c16Var2 = new c16(this, (byte) 1);
            this.h = c16Var2;
            return c16Var2;
        }
        return c16Var;
    }

    @Override
    public final int size() {
        return this.f;
    }
}
