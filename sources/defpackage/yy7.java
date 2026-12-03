package defpackage;
public final class yy7 implements f29 {
    public static final rt7 c = new rt7((byte) 3);
    public static final ms2 d = new ms2((byte) 6);
    public rf3 a;
    public volatile f29 b;

    public yy7(rt7 rt7Var, f29 f29Var) {
        this.a = rt7Var;
        this.b = f29Var;
    }

    public final void a(rf3 rf3Var) {
        f29 f29Var;
        f29 f29Var2;
        f29 f29Var3 = this.b;
        ms2 ms2Var = d;
        if (f29Var3 != ms2Var) {
            rf3Var.i(f29Var3);
            return;
        }
        synchronized (this) {
            f29Var = this.b;
            if (f29Var != ms2Var) {
                f29Var2 = f29Var;
            } else {
                this.a = new rq6(this.a, rf3Var, (byte) 11);
                f29Var2 = null;
            }
        }
        if (f29Var2 != null) {
            rf3Var.i(f29Var);
        }
    }

    @Override
    public final Object get() {
        return this.b.get();
    }
}
