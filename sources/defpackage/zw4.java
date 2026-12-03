package defpackage;
public final class zw4 implements Runnable {
    public final byte a;
    public final cx4 b;

    public zw4(cx4 cx4Var, byte b) {
        this.a = b;
        this.b = cx4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cx4 cx4Var = this.b;
        switch (b) {
            case 0:
                cx4Var.dismiss();
                return;
            default:
                cx4Var.z0();
                return;
        }
    }
}
