package defpackage;
public final class zi5 extends zq {
    public final ul5 c;

    public zi5(ul5 ul5Var) {
        this.c = ul5Var;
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
