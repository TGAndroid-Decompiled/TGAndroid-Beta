package defpackage;
public final class y5d extends d6 {
    public final a6d a;

    public y5d(a6d a6dVar) {
        this.a = a6dVar;
    }

    @Override
    public final void b(int i) {
        a6d a6dVar = this.a;
        t87 t87Var = a6dVar.n;
        if (i == -1) {
            a6dVar.finishFragment();
        } else if (i == 1) {
            if (t87Var != null) {
                t87Var.k.with_my_score = false;
                a6dVar.showDialog(zja.B0(a6dVar.getParentActivity(), t87Var, null, false, a6dVar.h));
            }
        } else if (i == 2) {
            a6d.a0(a6dVar.d, t87Var, a6dVar.getParentActivity(), a6dVar.r, a6dVar.e);
        }
    }
}
