package defpackage;
public final class w49 implements Runnable {
    public final byte a;
    public final jo0 b;
    public final m49 c;

    public w49(jo0 jo0Var, m49 m49Var, byte b) {
        this.a = b;
        this.b = jo0Var;
        this.c = m49Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        m49 m49Var = this.c;
        jo0 jo0Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new w49(jo0Var, m49Var, (byte) 1));
                return;
            default:
                jo0Var.removeView(m49Var);
                return;
        }
    }
}
