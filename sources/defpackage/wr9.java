package defpackage;
public final class wr9 {
    public final byte a;
    public final tm8 b;

    public wr9(tm8 tm8Var, byte b) {
        this.a = b;
        this.b = tm8Var;
    }

    public final void a(Exception exc) {
        byte b = this.a;
        tm8 tm8Var = this.b;
        switch (b) {
            case 0:
                ((zt9) tm8Var.b).i.post(new pt9(tm8Var, exc, (byte) 0));
                return;
            default:
                ((zt9) tm8Var.b).i.post(new pt9(tm8Var, exc, (byte) 1));
                return;
        }
    }
}
