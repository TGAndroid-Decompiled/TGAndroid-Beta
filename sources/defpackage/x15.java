package defpackage;
public final class x15 implements Runnable {
    public int a;
    public int b;
    public final x3a c;
    public final d25 d;

    public x15(d25 d25Var, x3a x3aVar) {
        this.d = d25Var;
        this.c = x3aVar;
    }

    @Override
    public final void run() {
        x3a x3aVar = this.c;
        int scrollX = x3aVar.getScrollX();
        int scrollY = x3aVar.getScrollY();
        d25 d25Var = this.d;
        d25Var.k = (scrollX - this.a) + d25Var.k;
        d25Var.l = (scrollY - this.b) + d25Var.l;
        this.a = scrollX;
        this.b = scrollY;
        d25Var.g++;
    }
}
