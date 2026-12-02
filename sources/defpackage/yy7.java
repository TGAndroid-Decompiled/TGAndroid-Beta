package defpackage;
public final class yy7 implements f29 {
    public static final rt7 c = new rt7((byte) 3);
    public static final ls2 d = new ls2((byte) 6);
    public qf3 a;
    public volatile f29 b;

    public yy7(rt7 rt7Var, f29 f29Var) {
        this.a = rt7Var;
        this.b = f29Var;
    }

    public final void a(qf3 qf3Var) {
        f29 f29Var;
        f29 f29Var2;
        f29 f29Var3 = this.b;
        ls2 ls2Var = d;
        if (f29Var3 != ls2Var) {
            qf3Var.i(f29Var3);
            return;
        }
        synchronized (this) {
            f29Var = this.b;
            if (f29Var != ls2Var) {
                f29Var2 = f29Var;
            } else {
                this.a = new qq6(this.a, qf3Var, (byte) 11);
                f29Var2 = null;
            }
        }
        if (f29Var2 != null) {
            qf3Var.i(f29Var);
        }
    }

    @Override
    public final Object get() {
        return this.b.get();
    }
}
