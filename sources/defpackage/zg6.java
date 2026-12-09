package defpackage;
public final class zg6 implements Runnable {
    public final byte a;
    public final kh6 b;
    public final int c;

    public zg6(kh6 kh6Var, int i, byte b) {
        this.a = b;
        this.b = kh6Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        kh6 kh6Var = this.b;
        switch (b) {
            case 0:
                kh6Var.P = false;
                kh6Var.j(i);
                return;
            case 1:
                kh6Var.P = false;
                kh6Var.j(i);
                return;
            case 2:
                kh6Var.Z0(i, null, true, null);
                return;
            default:
                kh6Var.Z0(i, null, true, null);
                return;
        }
    }
}
