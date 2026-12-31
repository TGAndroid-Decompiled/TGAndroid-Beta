package defpackage;
public final class ywg implements Runnable {
    public final f2h a;
    public final l0h b;

    public ywg(f2h f2hVar, l0h l0hVar) {
        this.a = f2hVar;
        this.b = l0hVar;
    }

    @Override
    public final void run() {
        if (this.a.a == this) {
            l0h l0hVar = this.b;
            if (oxg.h.f(this.a, this, f2h.h(l0hVar))) {
                f2h.j(this.a);
            }
        }
    }
}
