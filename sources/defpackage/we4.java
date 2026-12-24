package defpackage;
public final class we4 implements Runnable {
    public final byte a;
    public final ef4 b;
    public final int c;

    public we4(ef4 ef4Var, int i, byte b) {
        this.a = b;
        this.b = ef4Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ef4 ef4Var = this.b;
        switch (b) {
            case 0:
                sf4 sf4Var = ef4Var.h0;
                if (sf4Var != null) {
                    sf4Var.b(ef4Var, i);
                }
                ef4Var.g();
                return;
            case 1:
                ef4Var.G0.add(Integer.valueOf(i));
                return;
            case 2:
                ef4Var.G0.remove(Integer.valueOf(i));
                return;
            default:
                ef4Var.G0.remove(Integer.valueOf(i));
                return;
        }
    }
}
