package defpackage;
public final class ze2 implements Runnable {
    public final byte a;
    public final hf2 b;
    public final long c;

    public ze2(hf2 hf2Var, long j, byte b) {
        this.a = b;
        this.b = hf2Var;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        hf2 hf2Var = this.b;
        switch (b) {
            case 0:
                hf2Var.n = j;
                hf2Var.r = true;
                hf2Var.d0();
                return;
            default:
                hf2Var.i0(j);
                return;
        }
    }
}
