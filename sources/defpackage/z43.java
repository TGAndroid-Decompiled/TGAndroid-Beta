package defpackage;
public final class z43 implements Runnable {
    public final byte a;
    public final f43 b;
    public final iy4 c;

    public z43(f43 f43Var, iy4 iy4Var, byte b) {
        this.a = b;
        this.b = f43Var;
        this.c = iy4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        f43 f43Var = this.b;
        switch (b) {
            case 0:
                f43Var.a(obj);
                return;
            case 1:
                if (obj == null) {
                    obj = new hy4("No provider data returned", (byte) 2);
                }
                f43Var.a(obj);
                return;
            default:
                f43Var.a(obj);
                return;
        }
    }
}
