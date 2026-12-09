package defpackage;
public final class ws1 implements Runnable {
    public final kw1 a;

    public ws1(kw1 kw1Var) {
        this.a = kw1Var;
    }

    @Override
    public final void run() {
        String G;
        kw1 kw1Var = this.a;
        pa7 pa7Var = kw1Var.v5;
        if (pa7Var != null && kw1Var.n9 != null) {
            int max = Math.max(0, pa7Var.k.ttl_period - (kw1Var.getConnectionsManager().getCurrentTime() - kw1Var.v5.k.date));
            if (max < 86400) {
                G = bm.h0(max, false, true);
            } else {
                G = kh6.G(Math.round(max / 86400.0f), "Days", new Object[0]);
            }
            kw1Var.n9.setSubtext(kh6.a0(null, null, 2131753838, G));
            bm.g3(kw1Var.o9, 1000L);
        }
    }
}
