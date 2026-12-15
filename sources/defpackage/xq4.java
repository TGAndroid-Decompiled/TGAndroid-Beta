package defpackage;
public final class xq4 implements iq4 {
    public final byte a;
    public final lh9 b;

    public xq4(lh9 lh9Var, byte b) {
        this.a = b;
        this.b = lh9Var;
    }

    @Override
    public final Object c(Object obj, qz2 qz2Var) {
        byte b = this.a;
        lh9 lh9Var = this.b;
        switch (b) {
            case 0:
                lh9Var.a = obj;
                throw new j1(this);
            default:
                lh9Var.a = obj;
                throw new j1(this);
        }
    }
}
