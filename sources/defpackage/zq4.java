package defpackage;
public final class zq4 implements kq4 {
    public final byte a;
    public final mj9 b;

    public zq4(mj9 mj9Var, byte b) {
        this.a = b;
        this.b = mj9Var;
    }

    @Override
    public final Object c(Object obj, nz2 nz2Var) {
        byte b = this.a;
        mj9 mj9Var = this.b;
        switch (b) {
            case 0:
                mj9Var.a = obj;
                throw new j1(this);
            default:
                mj9Var.a = obj;
                throw new j1(this);
        }
    }
}
