package defpackage;
public final class yj9 implements Runnable {
    public final byte a;
    public final mi9 b;
    public final int c;

    public yj9(mi9 mi9Var, int i, byte b) {
        this.a = b;
        this.b = mi9Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        mi9 mi9Var = this.b;
        switch (b) {
            case 0:
                mi9Var.O();
                mi9Var.setSelection(Math.max(0, Math.min(i, mi9Var.length())));
                return;
            case 1:
                mi9Var.O();
                mi9Var.setSelection(Math.max(0, Math.min(i, mi9Var.length())));
                return;
            case 2:
                mi9Var.O();
                mi9Var.setSelection(Math.max(0, Math.min(i, mi9Var.length())));
                return;
            case 3:
                mi9Var.O();
                mi9Var.setSelection(Math.min(i, mi9Var.length()));
                return;
            default:
                mi9Var.O();
                mi9Var.setSelection(Math.max(0, Math.min(i, mi9Var.length())));
                return;
        }
    }
}
