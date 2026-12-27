package defpackage;
public final class zp0 implements Runnable {
    public final byte a;
    public final oq0 b;

    public zp0(oq0 oq0Var, byte b) {
        this.a = b;
        this.b = oq0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        oq0 oq0Var = this.b;
        switch (b) {
            case 0:
                oq0Var.a(null);
                return;
            default:
                an.h3(new zp0(oq0Var, (byte) 0));
                return;
        }
    }
}
