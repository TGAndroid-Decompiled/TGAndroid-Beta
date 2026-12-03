package defpackage;
public final class xy7 implements e29 {
    public static final qt7 c = new qt7((byte) 3);
    public static final ls2 d = new ls2((byte) 6);
    public qf3 a;
    public volatile e29 b;

    public xy7(qt7 qt7Var, e29 e29Var) {
        this.a = qt7Var;
        this.b = e29Var;
    }

    public final void a(qf3 qf3Var) {
        e29 e29Var;
        e29 e29Var2;
        e29 e29Var3 = this.b;
        ls2 ls2Var = d;
        if (e29Var3 != ls2Var) {
            qf3Var.i(e29Var3);
            return;
        }
        synchronized (this) {
            e29Var = this.b;
            if (e29Var != ls2Var) {
                e29Var2 = e29Var;
            } else {
                this.a = new pq6(this.a, qf3Var, (byte) 11);
                e29Var2 = null;
            }
        }
        if (e29Var2 != null) {
            qf3Var.i(e29Var);
        }
    }

    @Override
    public final Object get() {
        return this.b.get();
    }
}
