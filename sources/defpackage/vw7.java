package defpackage;
public final class vw7 implements Runnable {
    public final byte a;
    public final ex7 b;

    public vw7(ex7 ex7Var, byte b) {
        this.a = b;
        this.b = ex7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ex7 ex7Var = this.b;
        switch (b) {
            case 0:
            case 2:
                ex7Var.c();
                return;
            case 1:
                ex7Var.getClass();
                ex7Var.i = new vw7(ex7Var, (byte) 2);
                return;
            default:
                ex7Var.o();
                return;
        }
    }
}
