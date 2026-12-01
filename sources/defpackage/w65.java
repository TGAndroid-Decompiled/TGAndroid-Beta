package defpackage;
public final class w65 implements Runnable {
    public final byte a;
    public final a65 b;
    public final String c;

    public w65(a65 a65Var, String str, byte b) {
        this.a = b;
        this.b = a65Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        a65 a65Var = this.b;
        switch (b) {
            case 0:
                a65Var.a(str);
                return;
            default:
                a65Var.a(str);
                return;
        }
    }
}
