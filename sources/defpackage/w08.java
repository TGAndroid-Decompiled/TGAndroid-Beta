package defpackage;
public final class w08 implements Runnable {
    public final byte a;
    public final y08 b;

    public w08(y08 y08Var, byte b) {
        this.a = b;
        this.b = y08Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        y08 y08Var = this.b;
        switch (b) {
            case 0:
                y08Var.c0();
                return;
            default:
                y08Var.b0();
                return;
        }
    }
}
