package defpackage;
public final class x97 implements Runnable {
    public final byte a;
    public final ga7 b;

    public x97(ga7 ga7Var, byte b) {
        this.a = b;
        this.b = ga7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ga7 ga7Var = this.b;
        switch (b) {
            case 0:
                boolean z = ga7Var.d0.d.r;
                xu xuVar = ga7Var.f;
                if (z) {
                    xuVar.B0(-xuVar.computeVerticalScrollOffset(), 250, uc2.V);
                    return;
                }
                xuVar.B0(xuVar.computeVerticalScrollRange() - (xuVar.computeVerticalScrollExtent() + xuVar.computeVerticalScrollOffset()), 250, uc2.V);
                return;
            default:
                ga7Var.g(true, false);
                return;
        }
    }
}
