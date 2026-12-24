package defpackage;
public final class yn6 implements Runnable {
    public final byte a;
    public final fo6 b;
    public final int c;

    public yn6(fo6 fo6Var, int i, byte b) {
        this.a = b;
        this.b = fo6Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        fo6 fo6Var = this.b;
        switch (b) {
            case 0:
                bm.g3(new yn6(fo6Var, i, (byte) 1));
                return;
            case 1:
                fo6Var.A(i);
                return;
            default:
                fo6Var.f.f[i].E(1.0f);
                return;
        }
    }
}
