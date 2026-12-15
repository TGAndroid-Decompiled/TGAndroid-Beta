package defpackage;
public final class yq8 implements Runnable {
    public final byte a;
    public final gr8 b;

    public yq8(gr8 gr8Var, boolean z) {
        this.a = (byte) 0;
        this.b = gr8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gr8 gr8Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new yq8(gr8Var, (byte) 3));
                yd2 yd2Var = gr8Var.M;
                if (yd2Var != null) {
                    yd2Var.setVisibility(0);
                    yd2 yd2Var2 = gr8Var.M;
                    yd2Var2.g6 = null;
                    yd2Var2.invalidate();
                }
                zu1 zu1Var = gr8Var.f0;
                if (zu1Var != null) {
                    bm.f3(zu1Var);
                    gr8Var.f0 = null;
                    return;
                }
                return;
            case 1:
                gr8Var.b(false);
                return;
            case 2:
                gr8Var.b(false);
                return;
            default:
                gr8Var.c();
                return;
        }
    }

    public yq8(gr8 gr8Var, byte b) {
        this.a = b;
        this.b = gr8Var;
    }
}
