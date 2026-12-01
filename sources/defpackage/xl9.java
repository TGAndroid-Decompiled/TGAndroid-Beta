package defpackage;
public final class xl9 implements Runnable {
    public final byte a;
    public final in9 b;
    public final int c;

    public xl9(in9 in9Var, int i, byte b) {
        this.a = b;
        this.b = in9Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        in9 in9Var = this.b;
        switch (b) {
            case 0:
                in9Var.k4(i);
                return;
            case 1:
                in9Var.j4(i);
                return;
            case 2:
                in9Var.l4(i);
                return;
            default:
                in9Var.scrollBy(0, i);
                return;
        }
    }
}
