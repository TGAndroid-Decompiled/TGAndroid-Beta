package defpackage;
public final class zf implements nw7 {
    public final byte a;
    public final pw7 b;
    public final pw7 c;
    public final pw7 d;

    public zf(pw7 pw7Var, pw7 pw7Var2, pw7 pw7Var3, byte b) {
        this.a = b;
        this.b = pw7Var;
        this.c = pw7Var2;
        this.d = pw7Var3;
    }

    @Override
    public final void i(pw7 pw7Var, int i) {
        byte b = this.a;
        pw7 pw7Var2 = this.d;
        pw7 pw7Var3 = this.c;
        pw7 pw7Var4 = this.b;
        switch (b) {
            case 0:
                rj.v0(pw7Var4, pw7Var3, pw7Var2);
                return;
            case 1:
                rj.v0(pw7Var4, pw7Var3, pw7Var2);
                return;
            default:
                rj.b(pw7Var4, pw7Var3, pw7Var2);
                return;
        }
    }
}
