package defpackage;
public final class z32 implements Runnable {
    public final byte a;
    public final b42 b;

    public z32(b42 b42Var, byte b) {
        this.a = b;
        this.b = b42Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        b42 b42Var = this.b;
        switch (b) {
            case 0:
                if (b42Var.f != null) {
                    b42Var.w = yqb.k(new StringBuilder("+"), b42Var.f.phone, o98.f());
                    b42Var.s = b42Var.f;
                    hm.c3(new z32(b42Var, (byte) 1));
                    return;
                }
                return;
            default:
                b42Var.c.l(b42Var.w, false);
                return;
        }
    }
}
