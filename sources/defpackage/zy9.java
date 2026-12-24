package defpackage;
public final class zy9 implements Runnable {
    public final byte a;
    public final b0a b;
    public final int c;
    public final int d;

    public zy9(b0a b0aVar, int i, int i2, byte b) {
        this.a = b;
        this.b = b0aVar;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.c2(this.c, this.d);
                return;
            default:
                this.b.o4(this.c, this.d);
                return;
        }
    }
}
