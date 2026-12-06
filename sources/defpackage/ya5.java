package defpackage;
public final class ya5 extends qp {
    public final td5 c;

    public ya5(td5 td5Var) {
        this.c = td5Var;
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
