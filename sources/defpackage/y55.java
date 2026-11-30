package defpackage;
public final class y55 implements Runnable {
    public final byte a;
    public final c55 b;
    public final String c;

    public y55(c55 c55Var, String str, byte b) {
        this.a = b;
        this.b = c55Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        c55 c55Var = this.b;
        switch (b) {
            case 0:
                c55Var.a(str);
                return;
            default:
                c55Var.a(str);
                return;
        }
    }
}
