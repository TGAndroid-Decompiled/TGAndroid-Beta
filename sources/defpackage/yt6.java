package defpackage;
public final class yt6 implements Runnable {
    public final byte a;
    public final fu6 b;
    public final int c;

    public yt6(fu6 fu6Var, int i, byte b) {
        this.a = b;
        this.b = fu6Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        fu6 fu6Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new yt6(fu6Var, i, (byte) 1));
                return;
            case 1:
                fu6Var.z(i);
                return;
            default:
                fu6Var.f.f[i].E(1.0f);
                return;
        }
    }
}
