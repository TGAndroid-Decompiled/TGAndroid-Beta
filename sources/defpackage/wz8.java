package defpackage;
public final class wz8 implements Runnable {
    public final byte a;
    public final zz8 b;
    public final int c;

    public wz8(zz8 zz8Var, int i, byte b) {
        this.a = b;
        this.b = zz8Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        zz8 zz8Var = this.b;
        switch (b) {
            case 0:
                zz8Var.b.e(i, zz8Var.d.i(i));
                return;
            default:
                zz8Var.b.e(i, zz8Var.d.i(i));
                return;
        }
    }
}
