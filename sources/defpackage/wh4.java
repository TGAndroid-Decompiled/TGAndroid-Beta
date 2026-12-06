package defpackage;
public final class wh4 implements Runnable {
    public final byte a;
    public final vi4 b;

    public wh4(vi4 vi4Var, byte b) {
        this.a = b;
        this.b = vi4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vi4 vi4Var = this.b;
        switch (b) {
            case 0:
                vi4Var.p0();
                return;
            default:
                vi4Var.o0();
                return;
        }
    }
}
