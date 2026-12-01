package defpackage;
public final class zl9 implements Runnable {
    public final byte a;
    public final en9 b;
    public final dc9 c;

    public zl9(en9 en9Var, dc9 dc9Var, byte b) {
        this.a = b;
        this.b = en9Var;
        this.c = dc9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dc9 dc9Var = this.c;
        en9 en9Var = this.b;
        switch (b) {
            case 0:
                en9Var.setItemAnimator(dc9Var);
                return;
            case 1:
                en9Var.setItemAnimator(dc9Var);
                return;
            default:
                en9Var.setItemAnimator(dc9Var);
                return;
        }
    }
}
