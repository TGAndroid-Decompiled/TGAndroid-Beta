package defpackage;
public final class wu9 implements Runnable {
    public final byte a;
    public final zu9 b;

    public wu9(zu9 zu9Var, byte b) {
        this.a = b;
        this.b = zu9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zu9 zu9Var = this.b;
        switch (b) {
            case 0:
                if (zu9Var.W != 0) {
                    zu9Var.V = true;
                    return;
                }
                return;
            default:
                zu9Var.c();
                return;
        }
    }
}
