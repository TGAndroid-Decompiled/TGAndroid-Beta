package defpackage;
public final class zx6 implements Runnable {
    public final byte a;
    public final ay6 b;

    public zx6(ay6 ay6Var, byte b) {
        this.a = b;
        this.b = ay6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        this.b.l();
    }
}
