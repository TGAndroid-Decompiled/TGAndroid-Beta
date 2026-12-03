package defpackage;
public final class yq2 extends ar2 {
    public final byte f;
    public final cr2 h;

    public yq2(cr2 cr2Var, byte b) {
        super(cr2Var);
        this.f = b;
        this.h = cr2Var;
    }

    @Override
    public final Object a(int i) {
        byte b = this.f;
        cr2 cr2Var = this.h;
        switch (b) {
            case 0:
                return cr2Var.g(i);
            case 1:
                return new br2(cr2Var, i);
            default:
                return cr2Var.l(i);
        }
    }
}
