package defpackage;
public final class z52 implements Runnable {
    public final byte a;
    public final h62 b;
    public final go5 c;

    public z52(h62 h62Var, go5 go5Var, byte b) {
        this.a = b;
        this.b = h62Var;
        this.c = go5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        go5 go5Var = this.c;
        h62 h62Var = this.b;
        switch (b) {
            case 0:
                try {
                    ((vn2) go5Var).y();
                } catch (Exception unused) {
                }
                ul.e3(new z52(h62Var, go5Var, (byte) 1));
                return;
            default:
                h62Var.i0(go5Var);
                return;
        }
    }
}
