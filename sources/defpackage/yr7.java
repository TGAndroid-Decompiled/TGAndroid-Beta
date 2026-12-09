package defpackage;
public final class yr7 implements Runnable {
    public final byte a;
    public final zs7 b;
    public final int c;

    public yr7(zs7 zs7Var, int i, byte b) {
        this.a = b;
        this.b = zs7Var;
        this.c = i;
    }

    @Override
    public final void run() {
        us7 us7Var;
        byte b = this.a;
        int i = this.c;
        zs7 zs7Var = this.b;
        switch (b) {
            case 0:
                zs7Var.W1(i);
                return;
            case 1:
                if (!zs7Var.h && (us7Var = zs7Var.b[i].g) != null) {
                    us7Var.post(new yr7(zs7Var, i, (byte) 2));
                    return;
                }
                return;
            case 2:
                zs7Var.B1(i);
                return;
            case 3:
                zs7Var.D1(i);
                zs7Var.B1(i);
                zs7Var.W1(i);
                return;
            default:
                zs7Var.D1(i);
                zs7Var.B1(i);
                zs7Var.e2();
                zs7Var.b2(i, false);
                return;
        }
    }
}
