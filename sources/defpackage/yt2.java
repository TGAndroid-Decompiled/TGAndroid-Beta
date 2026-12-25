package defpackage;
public final class yt2 extends au2 {
    public final byte f;
    public final cu2 h;

    public yt2(cu2 cu2Var, byte b) {
        super(cu2Var);
        this.f = b;
        this.h = cu2Var;
    }

    @Override
    public final Object a(int i) {
        byte b = this.f;
        cu2 cu2Var = this.h;
        switch (b) {
            case 0:
                return cu2Var.g(i);
            case 1:
                return new bu2(cu2Var, i);
            default:
                return cu2Var.l(i);
        }
    }
}
