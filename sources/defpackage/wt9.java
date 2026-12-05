package defpackage;
public final class wt9 {
    public final byte a;
    public final mc9 b;

    public wt9(mc9 mc9Var, byte b) {
        this.a = b;
        this.b = mc9Var;
    }

    public final void a(Exception exc) {
        byte b = this.a;
        mc9 mc9Var = this.b;
        switch (b) {
            case 0:
                ((yv9) mc9Var.b).i.post(new ov9(mc9Var, exc, (byte) 0));
                return;
            default:
                ((yv9) mc9Var.b).i.post(new ov9(mc9Var, exc, (byte) 1));
                return;
        }
    }
}
