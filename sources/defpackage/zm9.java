package defpackage;
public final class zm9 implements Runnable {
    public final byte a;
    public final nl9 b;
    public final int c;

    public zm9(nl9 nl9Var, int i, byte b) {
        this.a = b;
        this.b = nl9Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        nl9 nl9Var = this.b;
        switch (b) {
            case 0:
                nl9Var.P();
                nl9Var.setSelection(Math.max(0, Math.min(i, nl9Var.length())));
                return;
            case 1:
                nl9Var.P();
                nl9Var.setSelection(Math.max(0, Math.min(i, nl9Var.length())));
                return;
            case 2:
                nl9Var.P();
                nl9Var.setSelection(Math.max(0, Math.min(i, nl9Var.length())));
                return;
            case 3:
                nl9Var.P();
                nl9Var.setSelection(Math.min(i, nl9Var.length()));
                return;
            default:
                nl9Var.P();
                nl9Var.setSelection(Math.max(0, Math.min(i, nl9Var.length())));
                return;
        }
    }
}
