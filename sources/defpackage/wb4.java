package defpackage;
public final class wb4 implements Runnable {
    public final byte a;
    public final gc4 b;

    public wb4(gc4 gc4Var, byte b) {
        this.a = b;
        this.b = gc4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gc4 gc4Var = this.b;
        switch (b) {
            case 0:
                gc4Var.v();
                return;
            default:
                gc4Var.requestLayout();
                return;
        }
    }
}
