package defpackage;
public final class w72 implements mkc {
    public final byte a;
    public final t82 b;
    public final int c;

    public w72(t82 t82Var, int i, byte b) {
        this.a = b;
        this.b = t82Var;
        this.c = i;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        int i = this.c;
        t82 t82Var = this.b;
        switch (b) {
            case 0:
                t82Var.v0(i, (tn8) obj);
                return;
            default:
                t82Var.v0(i, new yn8((String) obj));
                return;
        }
    }
}
