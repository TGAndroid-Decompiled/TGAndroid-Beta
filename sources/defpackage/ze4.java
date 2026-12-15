package defpackage;
public final class ze4 implements Runnable {
    public final byte a;
    public final hf4 b;
    public final int c;

    public ze4(hf4 hf4Var, int i, byte b) {
        this.a = b;
        this.b = hf4Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        hf4 hf4Var = this.b;
        switch (b) {
            case 0:
                vf4 vf4Var = hf4Var.g0;
                if (vf4Var != null) {
                    vf4Var.b(hf4Var, i);
                }
                hf4Var.g();
                return;
            case 1:
                hf4Var.F0.add(Integer.valueOf(i));
                return;
            case 2:
                hf4Var.F0.remove(Integer.valueOf(i));
                return;
            default:
                hf4Var.F0.remove(Integer.valueOf(i));
                return;
        }
    }
}
