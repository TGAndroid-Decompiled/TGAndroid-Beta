package defpackage;
public final class yx9 implements Runnable {
    public final byte a;
    public final az9 b;
    public final int c;
    public final int d;

    public yx9(az9 az9Var, int i, int i2, byte b) {
        this.a = b;
        this.b = az9Var;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.d2(this.c, this.d);
                return;
            default:
                this.b.p4(this.c, this.d);
                return;
        }
    }
}
