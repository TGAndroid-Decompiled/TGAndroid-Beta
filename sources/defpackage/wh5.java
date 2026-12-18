package defpackage;
public final class wh5 extends zp {
    public final rk5 c;

    public wh5(rk5 rk5Var) {
        this.c = rk5Var;
    }

    @Override
    public final int i(int i) {
        int size = this.c.f4.e.size();
        if (size > 1 && size != 2) {
            if (size != 3 || i == 0 || i == 1) {
                return 3;
            }
            return 6;
        }
        return 6;
    }
}
