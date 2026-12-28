package defpackage;
public final class zu3 implements Runnable {
    public final byte a;
    public final bv3 b;
    public final cv3 c;

    public zu3(bv3 bv3Var, cv3 cv3Var, byte b) {
        this.a = b;
        this.b = bv3Var;
        this.c = cv3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cv3 cv3Var = this.c;
        bv3 bv3Var = this.b;
        switch (b) {
            case 0:
                cv3Var.J(bv3Var.a, bv3Var.b);
                return;
            default:
                cv3Var.z(bv3Var.a, bv3Var.b);
                return;
        }
    }
}
