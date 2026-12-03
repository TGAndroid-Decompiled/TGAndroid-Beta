package defpackage;
public final class y5d extends d6 {
    public final a6d a;

    public y5d(a6d a6dVar) {
        this.a = a6dVar;
    }

    @Override
    public final void b(int i) {
        a6d a6dVar = this.a;
        u87 u87Var = a6dVar.n;
        if (i == -1) {
            a6dVar.finishFragment();
        } else if (i == 1) {
            if (u87Var != null) {
                u87Var.k.with_my_score = false;
                a6dVar.showDialog(zja.B0(a6dVar.getParentActivity(), u87Var, null, false, a6dVar.h));
            }
        } else if (i == 2) {
            a6d.a0(a6dVar.d, u87Var, a6dVar.getParentActivity(), a6dVar.r, a6dVar.e);
        }
    }
}
