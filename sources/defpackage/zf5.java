package defpackage;
public final class zf5 implements Runnable {
    public final byte a;
    public final fe5 b;
    public final String c;

    public zf5(fe5 fe5Var, String str, byte b) {
        this.a = b;
        this.b = fe5Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        fe5 fe5Var = this.b;
        switch (b) {
            case 0:
                fe5Var.a(str);
                return;
            default:
                fe5Var.a(str);
                return;
        }
    }
}
