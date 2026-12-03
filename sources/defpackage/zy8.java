package defpackage;
public final class zy8 implements Runnable {
    public final byte a;
    public final jz8 b;

    public zy8(jz8 jz8Var, byte b) {
        this.a = b;
        this.b = jz8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jz8 jz8Var = this.b;
        switch (b) {
            case 0:
                jz8Var.b();
                return;
            case 1:
                jz8Var.c();
                return;
            case 2:
                jz8Var.f(false);
                return;
            default:
                jz8Var.d();
                return;
        }
    }
}
