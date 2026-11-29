package defpackage;
public final class zp9 {
    public final byte a;
    public final et8 b;

    public zp9(et8 et8Var, byte b) {
        this.a = b;
        this.b = et8Var;
    }

    public final void a(Exception exc) {
        byte b = this.a;
        et8 et8Var = this.b;
        switch (b) {
            case 0:
                ((bs9) et8Var.b).i.post(new rr9(et8Var, exc, (byte) 0));
                return;
            default:
                ((bs9) et8Var.b).i.post(new rr9(et8Var, exc, (byte) 1));
                return;
        }
    }
}
