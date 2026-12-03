package defpackage;
public final class yk6 implements Runnable {
    public final byte a;
    public final wl3 b;

    public yk6(wl3 wl3Var, byte b) {
        this.a = b;
        this.b = wl3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wl3 wl3Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new yk6(wl3Var, (byte) 1));
                return;
            default:
                wl3Var.a("CANCELLED");
                return;
        }
    }
}
