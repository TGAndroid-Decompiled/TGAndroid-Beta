package defpackage;
public final class yo9 implements Runnable {
    public final byte a;
    public final jq9 b;
    public final int c;

    public yo9(jq9 jq9Var, int i, byte b) {
        this.a = b;
        this.b = jq9Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        jq9 jq9Var = this.b;
        switch (b) {
            case 0:
                jq9Var.l4(i);
                return;
            case 1:
                jq9Var.k4(i);
                return;
            case 2:
                jq9Var.m4(i);
                return;
            default:
                jq9Var.scrollBy(0, i);
                return;
        }
    }
}
