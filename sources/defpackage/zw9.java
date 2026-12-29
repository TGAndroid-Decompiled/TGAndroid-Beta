package defpackage;
public final class zw9 {
    public final byte a;
    public final v87 b;

    public zw9(v87 v87Var, byte b) {
        this.a = b;
        this.b = v87Var;
    }

    public final void a(Exception exc) {
        byte b = this.a;
        v87 v87Var = this.b;
        switch (b) {
            case 0:
                ((iz9) v87Var.b).i.post(new yy9(v87Var, exc, (byte) 0));
                return;
            default:
                ((iz9) v87Var.b).i.post(new yy9(v87Var, exc, (byte) 1));
                return;
        }
    }
}
