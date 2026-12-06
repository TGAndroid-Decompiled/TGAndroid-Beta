package defpackage;
public final class zz implements Runnable {
    public final byte a;
    public final j00 b;

    public zz(j00 j00Var, byte b) {
        this.a = b;
        this.b = j00Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        j00 j00Var = this.b;
        switch (b) {
            case 0:
                j00Var.onBackPressed();
                return;
            default:
                j00Var.V0();
                return;
        }
    }
}
