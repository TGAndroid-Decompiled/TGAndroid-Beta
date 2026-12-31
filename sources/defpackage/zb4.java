package defpackage;
public final class zb4 implements Runnable {
    public final byte a;
    public final ec4 b;

    public zb4(ec4 ec4Var, byte b) {
        this.a = b;
        this.b = ec4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ec4 ec4Var = this.b;
        switch (b) {
            case 0:
                ec4Var.a0 = false;
                ec4Var.W = true;
                ec4Var.h();
                return;
            default:
                ec4Var.post(new zb4(ec4Var, (byte) 0));
                return;
        }
    }
}
