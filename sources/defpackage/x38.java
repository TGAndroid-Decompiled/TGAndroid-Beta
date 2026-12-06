package defpackage;
public final class x38 implements Runnable {
    public final byte a;
    public final a48 b;

    public x38(a48 a48Var, byte b) {
        this.a = b;
        this.b = a48Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        a48 a48Var = this.b;
        switch (b) {
            case 0:
                a48Var.c = null;
                cp8 cp8Var = a48Var.a;
                if (cp8Var != null) {
                    cp8Var.Y();
                    return;
                }
                return;
            default:
                a48Var.b();
                return;
        }
    }
}
