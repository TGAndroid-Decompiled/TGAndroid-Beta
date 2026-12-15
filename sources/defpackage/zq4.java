package defpackage;
public final class zq4 implements kq4 {
    public final byte a;
    public final oh9 b;

    public zq4(oh9 oh9Var, byte b) {
        this.a = b;
        this.b = oh9Var;
    }

    @Override
    public final Object c(Object obj, qz2 qz2Var) {
        byte b = this.a;
        oh9 oh9Var = this.b;
        switch (b) {
            case 0:
                oh9Var.a = obj;
                throw new j1(this);
            default:
                oh9Var.a = obj;
                throw new j1(this);
        }
    }
}
