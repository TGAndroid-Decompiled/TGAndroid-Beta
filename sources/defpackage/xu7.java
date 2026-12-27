package defpackage;
public final class xu7 implements Runnable {
    public final byte a;
    public final zu7 b;

    public xu7(zu7 zu7Var, byte b) {
        this.a = b;
        this.b = zu7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zu7 zu7Var = this.b;
        switch (b) {
            case 0:
                zu7Var.A();
                return;
            case 1:
                zu7Var.a();
                return;
            default:
                zu7Var.p(true);
                return;
        }
    }
}
