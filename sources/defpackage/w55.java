package defpackage;
public final class w55 implements Runnable {
    public final byte a;
    public final p14 b;
    public final int c;

    public w55(p14 p14Var, int i, byte b) {
        this.a = b;
        this.b = p14Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        p14 p14Var = this.b;
        switch (b) {
            case 0:
                p27 p27Var = ((y55) ((lp3) p14Var.f).d).d;
                if (p27Var != null) {
                    p27Var.j(i);
                    return;
                }
                return;
            default:
                p27 p27Var2 = ((y55) ((lp3) p14Var.f).d).d;
                if (p27Var2 != null) {
                    p27Var2.k(i);
                    return;
                }
                return;
        }
    }
}
