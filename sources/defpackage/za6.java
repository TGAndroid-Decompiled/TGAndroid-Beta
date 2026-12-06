package defpackage;
public final class za6 implements Runnable {
    public final byte a;
    public final ab6 b;
    public final eb6 c;

    public za6(ab6 ab6Var, eb6 eb6Var, byte b) {
        this.a = b;
        this.b = ab6Var;
        this.c = eb6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        eb6 eb6Var = this.c;
        ab6 ab6Var = this.b;
        switch (b) {
            case 0:
                ab6Var.l(eb6Var, false);
                return;
            default:
                ab6Var.l(eb6Var, false);
                return;
        }
    }
}
