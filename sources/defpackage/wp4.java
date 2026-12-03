package defpackage;
public final class wp4 implements hp4 {
    public final byte a;
    public final zd9 b;

    public wp4(zd9 zd9Var, byte b) {
        this.a = b;
        this.b = zd9Var;
    }

    @Override
    public final Object c(Object obj, xy2 xy2Var) {
        byte b = this.a;
        zd9 zd9Var = this.b;
        switch (b) {
            case 0:
                zd9Var.a = obj;
                throw new j1(this);
            default:
                zd9Var.a = obj;
                throw new j1(this);
        }
    }
}
