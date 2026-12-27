package defpackage;
public final class y95 implements Runnable {
    public int a;
    public int b;
    public final lga c;
    public final ea5 d;

    public y95(ea5 ea5Var, lga lgaVar) {
        this.d = ea5Var;
        this.c = lgaVar;
    }

    @Override
    public final void run() {
        lga lgaVar = this.c;
        int scrollX = lgaVar.getScrollX();
        int scrollY = lgaVar.getScrollY();
        ea5 ea5Var = this.d;
        ea5Var.k = (scrollX - this.a) + ea5Var.k;
        ea5Var.l = (scrollY - this.b) + ea5Var.l;
        this.a = scrollX;
        this.b = scrollY;
        ea5Var.g++;
    }
}
