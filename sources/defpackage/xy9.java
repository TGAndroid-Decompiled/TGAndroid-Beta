package defpackage;
public final class xy9 implements Runnable {
    public final byte a;
    public final ix9 b;
    public final int c;

    public xy9(ix9 ix9Var, int i, byte b) {
        this.a = b;
        this.b = ix9Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ix9 ix9Var = this.b;
        switch (b) {
            case 0:
                ix9Var.P();
                ix9Var.setSelection(Math.max(0, Math.min(i, ix9Var.length())));
                return;
            case 1:
                ix9Var.P();
                ix9Var.setSelection(Math.max(0, Math.min(i, ix9Var.length())));
                return;
            case 2:
                ix9Var.P();
                ix9Var.setSelection(Math.max(0, Math.min(i, ix9Var.length())));
                return;
            case 3:
                ix9Var.P();
                ix9Var.setSelection(Math.min(i, ix9Var.length()));
                return;
            default:
                ix9Var.P();
                ix9Var.setSelection(Math.max(0, Math.min(i, ix9Var.length())));
                return;
        }
    }
}
