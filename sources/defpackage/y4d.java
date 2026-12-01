package defpackage;
public final class y4d extends d6 {
    public final a5d a;

    public y4d(a5d a5dVar) {
        this.a = a5dVar;
    }

    @Override
    public final void b(int i) {
        a5d a5dVar = this.a;
        a87 a87Var = a5dVar.n;
        if (i == -1) {
            a5dVar.finishFragment();
        } else if (i == 1) {
            if (a87Var != null) {
                a87Var.k.with_my_score = false;
                a5dVar.showDialog(ija.B0(a5dVar.getParentActivity(), a87Var, null, false, a5dVar.h));
            }
        } else if (i == 2) {
            a5d.Z(a5dVar.d, a87Var, a5dVar.getParentActivity(), a5dVar.r, a5dVar.e);
        }
    }
}
