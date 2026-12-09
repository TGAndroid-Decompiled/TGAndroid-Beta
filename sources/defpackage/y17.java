package defpackage;
public final class y17 implements Runnable {
    public final byte a;
    public final z17 b;

    public y17(z17 z17Var, byte b) {
        this.a = b;
        this.b = z17Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        this.b.m();
    }
}
