package defpackage;
public final class ye4 implements Runnable {
    public final byte a;
    public final gf4 b;
    public final int c;

    public ye4(gf4 gf4Var, int i, byte b) {
        this.a = b;
        this.b = gf4Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        gf4 gf4Var = this.b;
        switch (b) {
            case 0:
                uf4 uf4Var = gf4Var.g0;
                if (uf4Var != null) {
                    uf4Var.b(gf4Var, i);
                }
                gf4Var.g();
                return;
            case 1:
                gf4Var.F0.add(Integer.valueOf(i));
                return;
            case 2:
                gf4Var.F0.remove(Integer.valueOf(i));
                return;
            default:
                gf4Var.F0.remove(Integer.valueOf(i));
                return;
        }
    }
}
