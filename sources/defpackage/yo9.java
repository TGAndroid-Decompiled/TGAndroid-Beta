package defpackage;
public final class yo9 implements Runnable {
    public final byte a;
    public final cq9 b;
    public final int c;
    public final int d;

    public yo9(cq9 cq9Var, int i, int i2, byte b) {
        this.a = b;
        this.b = cq9Var;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.b2(this.c, this.d);
                return;
            default:
                this.b.n4(this.c, this.d);
                return;
        }
    }
}
