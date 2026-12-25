package defpackage;
public final class xh4 implements Runnable {
    public final byte a;
    public final ci4 b;

    public xh4(ci4 ci4Var, byte b) {
        this.a = b;
        this.b = ci4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ci4 ci4Var = this.b;
        switch (b) {
            case 0:
                ci4Var.a0 = false;
                ci4Var.W = true;
                ci4Var.g();
                return;
            default:
                ci4Var.post(new xh4(ci4Var, (byte) 0));
                return;
        }
    }
}
