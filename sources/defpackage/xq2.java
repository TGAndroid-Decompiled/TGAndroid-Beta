package defpackage;
public final class xq2 extends zq2 {
    public final byte f;
    public final br2 h;

    public xq2(br2 br2Var, byte b) {
        super(br2Var);
        this.f = b;
        this.h = br2Var;
    }

    @Override
    public final Object a(int i) {
        byte b = this.f;
        br2 br2Var = this.h;
        switch (b) {
            case 0:
                return br2Var.g(i);
            case 1:
                return new ar2(br2Var, i);
            default:
                return br2Var.l(i);
        }
    }
}
