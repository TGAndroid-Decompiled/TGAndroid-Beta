package defpackage;
public final class yc5 extends yp {
    public final sf5 c;

    public yc5(sf5 sf5Var) {
        this.c = sf5Var;
    }

    @Override
    public final int i(int i) {
        int size = this.c.c4.e.size();
        if (size > 1 && size != 2) {
            if (size != 3 || i == 0 || i == 1) {
                return 3;
            }
            return 6;
        }
        return 6;
    }
}
