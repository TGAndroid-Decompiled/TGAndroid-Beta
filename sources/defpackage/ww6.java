package defpackage;
public final class ww6 implements Runnable {
    public final byte a;
    public final xw6 b;

    public ww6(xw6 xw6Var, byte b) {
        this.a = b;
        this.b = xw6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        this.b.l();
    }
}
