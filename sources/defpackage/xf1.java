package defpackage;
public final class xf1 implements lef {
    public final byte a;
    public final m55 b;

    public xf1(m55 m55Var, byte b) {
        this.a = b;
        this.b = m55Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        m55 m55Var = this.b;
        switch (b) {
            case 0:
                m55Var.flush();
                return;
            default:
                m55Var.b();
                return;
        }
    }
}
