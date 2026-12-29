package defpackage;
public final class x43 implements Runnable {
    public final byte a;
    public final d43 b;
    public final r05 c;

    public x43(d43 d43Var, r05 r05Var, byte b) {
        this.a = b;
        this.b = d43Var;
        this.c = r05Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        d43 d43Var = this.b;
        switch (b) {
            case 0:
                d43Var.r(obj);
                return;
            case 1:
                if (obj == null) {
                    obj = new q05("No provider data returned", (byte) 2);
                }
                d43Var.r(obj);
                return;
            default:
                d43Var.r(obj);
                return;
        }
    }
}
