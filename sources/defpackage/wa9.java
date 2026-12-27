package defpackage;
public final class wa9 implements Runnable {
    public final byte a;
    public final kb9 b;
    public final int c;

    public wa9(kb9 kb9Var, int i, byte b) {
        this.a = b;
        this.b = kb9Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        kb9 kb9Var = this.b;
        switch (b) {
            case 0:
                kb9Var.f.scrollBy(0, i);
                return;
            default:
                za zaVar = kb9Var.f;
                if (zaVar != null) {
                    zaVar.setSpanCount(i);
                    return;
                }
                return;
        }
    }
}
