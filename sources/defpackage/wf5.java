package defpackage;
public final class wf5 implements Runnable {
    public final byte a;
    public final ee5 b;
    public final String c;

    public wf5(ee5 ee5Var, String str, byte b) {
        this.a = b;
        this.b = ee5Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        ee5 ee5Var = this.b;
        switch (b) {
            case 0:
                ee5Var.a(str);
                return;
            default:
                ee5Var.a(str);
                return;
        }
    }
}
