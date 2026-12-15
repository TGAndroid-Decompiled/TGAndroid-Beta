package defpackage;
public final class z58 implements Runnable {
    public final byte a;
    public final c68 b;

    public z58(c68 c68Var, byte b) {
        this.a = b;
        this.b = c68Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        c68 c68Var = this.b;
        switch (b) {
            case 0:
                c68Var.c = null;
                jv8 jv8Var = c68Var.a;
                if (jv8Var != null) {
                    jv8Var.o2();
                    return;
                }
                return;
            default:
                c68Var.b();
                return;
        }
    }
}
