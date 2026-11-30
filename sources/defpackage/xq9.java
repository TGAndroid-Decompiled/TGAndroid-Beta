package defpackage;
public final class xq9 {
    public final byte a;
    public final du8 b;

    public xq9(du8 du8Var, byte b) {
        this.a = b;
        this.b = du8Var;
    }

    public final void a(Exception exc) {
        byte b = this.a;
        du8 du8Var = this.b;
        switch (b) {
            case 0:
                ((at9) du8Var.b).i.post(new qs9(du8Var, exc, (byte) 0));
                return;
            default:
                ((at9) du8Var.b).i.post(new qs9(du8Var, exc, (byte) 1));
                return;
        }
    }
}
