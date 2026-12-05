package defpackage;
public final class yk6 implements Runnable {
    public final byte a;
    public final gl6 b;
    public final int c;

    public yk6(gl6 gl6Var, int i, byte b) {
        this.a = b;
        this.b = gl6Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        gl6 gl6Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new yk6(gl6Var, i, (byte) 1));
                return;
            case 1:
                gl6Var.z(i);
                return;
            default:
                gl6Var.f.f[i].E(1.0f);
                return;
        }
    }
}
