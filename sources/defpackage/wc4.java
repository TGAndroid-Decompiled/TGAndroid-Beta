package defpackage;
public final class wc4 implements Runnable {
    public final byte a;
    public final ed4 b;
    public final int c;

    public wc4(ed4 ed4Var, int i, byte b) {
        this.a = b;
        this.b = ed4Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ed4 ed4Var = this.b;
        switch (b) {
            case 0:
                sd4 sd4Var = ed4Var.g0;
                if (sd4Var != null) {
                    sd4Var.b(ed4Var, i);
                }
                ed4Var.g();
                return;
            case 1:
                ed4Var.F0.add(Integer.valueOf(i));
                return;
            case 2:
                ed4Var.F0.remove(Integer.valueOf(i));
                return;
            default:
                ed4Var.F0.remove(Integer.valueOf(i));
                return;
        }
    }
}
