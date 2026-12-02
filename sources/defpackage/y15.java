package defpackage;
public final class y15 implements Runnable {
    public int a;
    public int b;
    public final y3a c;
    public final e25 d;

    public y15(e25 e25Var, y3a y3aVar) {
        this.d = e25Var;
        this.c = y3aVar;
    }

    @Override
    public final void run() {
        y3a y3aVar = this.c;
        int scrollX = y3aVar.getScrollX();
        int scrollY = y3aVar.getScrollY();
        e25 e25Var = this.d;
        e25Var.k = (scrollX - this.a) + e25Var.k;
        e25Var.l = (scrollY - this.b) + e25Var.l;
        this.a = scrollX;
        this.b = scrollY;
        e25Var.g++;
    }
}
