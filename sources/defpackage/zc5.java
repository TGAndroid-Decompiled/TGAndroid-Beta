package defpackage;
public final class zc5 implements Runnable {
    public final byte a;
    public final ad5 b;

    public zc5(ad5 ad5Var, byte b) {
        this.a = b;
        this.b = ad5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ad5 ad5Var = this.b;
        switch (b) {
            case 0:
                tb tbVar = ad5Var.b;
                if (tbVar != null) {
                    tbVar.setVisibility(0);
                }
                pl.f3(new zc5(ad5Var, (byte) 2), 16L);
                return;
            case 1:
                tb tbVar2 = ad5Var.b;
                if (tbVar2 != null) {
                    tbVar2.setVisibility(4);
                    return;
                }
                return;
            default:
                ad5Var.b();
                return;
        }
    }
}
