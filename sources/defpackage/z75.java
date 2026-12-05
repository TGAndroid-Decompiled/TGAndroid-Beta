package defpackage;
public final class z75 implements Runnable {
    public final byte a;
    public final d75 b;
    public final String c;

    public z75(d75 d75Var, String str, byte b) {
        this.a = b;
        this.b = d75Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        d75 d75Var = this.b;
        switch (b) {
            case 0:
                d75Var.a(str);
                return;
            default:
                d75Var.a(str);
                return;
        }
    }
}
