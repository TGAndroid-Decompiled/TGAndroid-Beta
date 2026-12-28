package defpackage;
public final class w43 implements Runnable {
    public final byte a;
    public final c43 b;
    public final q05 c;

    public w43(c43 c43Var, q05 q05Var, byte b) {
        this.a = b;
        this.b = c43Var;
        this.c = q05Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        c43 c43Var = this.b;
        switch (b) {
            case 0:
                c43Var.r(obj);
                return;
            case 1:
                if (obj == null) {
                    obj = new p05("No provider data returned", (byte) 2);
                }
                c43Var.r(obj);
                return;
            default:
                c43Var.r(obj);
                return;
        }
    }
}
