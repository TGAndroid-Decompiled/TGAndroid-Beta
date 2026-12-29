package defpackage;
public final class x55 implements Runnable {
    public int a;
    public int b;
    public final m8a c;
    public final d65 d;

    public x55(d65 d65Var, m8a m8aVar) {
        this.d = d65Var;
        this.c = m8aVar;
    }

    @Override
    public final void run() {
        m8a m8aVar = this.c;
        int scrollX = m8aVar.getScrollX();
        int scrollY = m8aVar.getScrollY();
        d65 d65Var = this.d;
        d65Var.k = (scrollX - this.a) + d65Var.k;
        d65Var.l = (scrollY - this.b) + d65Var.l;
        this.a = scrollX;
        this.b = scrollY;
        d65Var.g++;
    }
}
