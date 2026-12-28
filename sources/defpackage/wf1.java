package defpackage;
public final class wf1 implements paf {
    public final byte a;
    public final l55 b;

    public wf1(l55 l55Var, byte b) {
        this.a = b;
        this.b = l55Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        l55 l55Var = this.b;
        switch (b) {
            case 0:
                l55Var.flush();
                return;
            default:
                l55Var.b();
                return;
        }
    }
}
