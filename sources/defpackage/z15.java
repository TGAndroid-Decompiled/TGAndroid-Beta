package defpackage;
public final class z15 implements Runnable {
    public int a;
    public int b;
    public final y3a c;
    public final f25 d;

    public z15(f25 f25Var, y3a y3aVar) {
        this.d = f25Var;
        this.c = y3aVar;
    }

    @Override
    public final void run() {
        y3a y3aVar = this.c;
        int scrollX = y3aVar.getScrollX();
        int scrollY = y3aVar.getScrollY();
        f25 f25Var = this.d;
        f25Var.k = (scrollX - this.a) + f25Var.k;
        f25Var.l = (scrollY - this.b) + f25Var.l;
        this.a = scrollX;
        this.b = scrollY;
        f25Var.g++;
    }
}
