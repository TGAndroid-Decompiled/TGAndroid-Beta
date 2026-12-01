package defpackage;
public final class zn8 implements Runnable {
    public final byte a;
    public final co8 b;

    public zn8(co8 co8Var, byte b) {
        this.a = b;
        this.b = co8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        co8 co8Var = this.b;
        switch (b) {
            case 0:
                co8Var.a(true);
                return;
            default:
                co8Var.d();
                return;
        }
    }
}
