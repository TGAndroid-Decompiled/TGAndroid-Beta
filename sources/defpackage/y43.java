package defpackage;
public final class y43 implements Runnable {
    public final byte a;
    public final e43 b;
    public final hy4 c;

    public y43(e43 e43Var, hy4 hy4Var, byte b) {
        this.a = b;
        this.b = e43Var;
        this.c = hy4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        e43 e43Var = this.b;
        switch (b) {
            case 0:
                e43Var.a(obj);
                return;
            case 1:
                if (obj == null) {
                    obj = new gy4("No provider data returned", (byte) 2);
                }
                e43Var.a(obj);
                return;
            default:
                e43Var.a(obj);
                return;
        }
    }
}
