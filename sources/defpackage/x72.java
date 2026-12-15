package defpackage;
public final class x72 implements qmc {
    public final byte a;
    public final v82 b;
    public final int c;

    public x72(v82 v82Var, int i, byte b) {
        this.a = b;
        this.b = v82Var;
        this.c = i;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        int i = this.c;
        v82 v82Var = this.b;
        switch (b) {
            case 0:
                v82Var.w0(i, (qp8) obj);
                return;
            default:
                v82Var.w0(i, new vp8((String) obj));
                return;
        }
    }
}
