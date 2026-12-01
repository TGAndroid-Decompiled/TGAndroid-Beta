package defpackage;
public final class yr1 implements Runnable {
    public final ov1 a;

    public yr1(ov1 ov1Var) {
        this.a = ov1Var;
    }

    @Override
    public final void run() {
        String G;
        ov1 ov1Var = this.a;
        z77 z77Var = ov1Var.v5;
        if (z77Var != null && ov1Var.n9 != null) {
            int max = Math.max(0, z77Var.k.ttl_period - (ov1Var.getConnectionsManager().getCurrentTime() - ov1Var.v5.k.date));
            if (max < 86400) {
                G = gl.h0(max, false, true);
            } else {
                G = ue6.G(Math.round(max / 86400.0f), "Days", new Object[0]);
            }
            ov1Var.n9.setSubtext(ue6.a0(null, null, 2131753838, G));
            gl.e3(ov1Var.o9, 1000L);
        }
    }
}
