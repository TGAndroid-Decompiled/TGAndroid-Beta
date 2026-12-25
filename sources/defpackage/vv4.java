package defpackage;
public final class vv4 implements hv4 {
    public final byte a;
    public final fp9 b;

    public vv4(fp9 fp9Var, byte b) {
        this.a = b;
        this.b = fp9Var;
    }

    @Override
    public final Object c(Object obj, v13 v13Var) {
        byte b = this.a;
        fp9 fp9Var = this.b;
        switch (b) {
            case 0:
                fp9Var.a = obj;
                throw new i1(this);
            default:
                fp9Var.a = obj;
                throw new i1(this);
        }
    }
}
