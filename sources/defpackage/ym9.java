package defpackage;
public final class ym9 implements Runnable {
    public final byte a;
    public final ml9 b;
    public final int c;

    public ym9(ml9 ml9Var, int i, byte b) {
        this.a = b;
        this.b = ml9Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ml9 ml9Var = this.b;
        switch (b) {
            case 0:
                ml9Var.P();
                ml9Var.setSelection(Math.max(0, Math.min(i, ml9Var.length())));
                return;
            case 1:
                ml9Var.P();
                ml9Var.setSelection(Math.max(0, Math.min(i, ml9Var.length())));
                return;
            case 2:
                ml9Var.P();
                ml9Var.setSelection(Math.max(0, Math.min(i, ml9Var.length())));
                return;
            case 3:
                ml9Var.P();
                ml9Var.setSelection(Math.min(i, ml9Var.length()));
                return;
            default:
                ml9Var.P();
                ml9Var.setSelection(Math.max(0, Math.min(i, ml9Var.length())));
                return;
        }
    }
}
