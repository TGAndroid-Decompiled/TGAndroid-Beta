package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class zoa extends vy5 {
    public tna e;
    public final oqa f;

    public zoa(oqa oqaVar) {
        this.f = oqaVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, ef9 ef9Var) {
        super.a(recyclerView, ef9Var);
        ef9Var.a.setPressed(false);
    }

    @Override
    public final int f(RecyclerView recyclerView, ef9 ef9Var) {
        lqa lqaVar;
        ie9 adapter = recyclerView.getAdapter();
        tna tnaVar = null;
        if (adapter instanceof lqa) {
            lqaVar = (lqa) adapter;
        } else {
            lqaVar = null;
        }
        if (l() && lqaVar != null && lqaVar.M(ef9Var.b())) {
            jpa jpaVar = this.f.n0[0];
            if (jpaVar != null) {
                tnaVar = jpaVar.h;
            }
            this.e = tnaVar;
            if (tnaVar != null) {
                tnaVar.setItemAnimator(jpaVar.d);
            }
            return vy5.m(15, 0);
        }
        return vy5.m(0, 0);
    }

    @Override
    public final boolean l() {
        oqa oqaVar = this.f;
        if (!oqaVar.F1) {
            pna pnaVar = oqaVar.c0;
            if (pnaVar == null || !pnaVar.f) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override
    public final boolean o(RecyclerView recyclerView, ef9 ef9Var, ef9 ef9Var2) {
        lqa lqaVar;
        odb odbVar;
        ArrayList arrayList;
        ie9 adapter = recyclerView.getAdapter();
        if (adapter instanceof lqa) {
            lqaVar = (lqa) adapter;
        } else {
            lqaVar = null;
        }
        if (lqaVar == null || !lqaVar.M(ef9Var.b()) || !lqaVar.M(ef9Var2.b())) {
            return false;
        }
        int b = ef9Var.b();
        int b2 = ef9Var2.b();
        ArrayList arrayList2 = lqaVar.E;
        if (!lqaVar.h && (odbVar = lqaVar.s) != null && b >= 0 && b < odbVar.i.size() && b2 >= 0 && b2 < lqaVar.s.i.size()) {
            if (!(lqaVar.s instanceof idb) && lqaVar.n <= 0) {
                arrayList = new ArrayList(lqaVar.s.g);
            } else {
                arrayList = new ArrayList();
                for (int i = 0; i < lqaVar.s.i.size(); i++) {
                    arrayList.add(Integer.valueOf(((k97) lqaVar.s.i.get(i)).f1()));
                }
            }
            if (!lqaVar.F) {
                arrayList2.clear();
                arrayList2.addAll(arrayList);
                lqaVar.F = true;
            }
            k97 k97Var = (k97) lqaVar.s.i.get(b);
            k97 k97Var2 = (k97) lqaVar.s.i.get(b2);
            arrayList.remove(Integer.valueOf(k97Var.f1()));
            arrayList.add(Utilities.j(b2, arrayList.size(), 0), Integer.valueOf(k97Var.f1()));
            lqaVar.s.C(arrayList, false);
            lqaVar.j(b, b2);
        }
        return true;
    }

    @Override
    public final void q(ef9 ef9Var, int i) {
        odb odbVar;
        ArrayList arrayList;
        boolean z;
        tna tnaVar = this.e;
        if (tnaVar != null && ef9Var != null) {
            tnaVar.i1(false);
        }
        tna tnaVar2 = this.e;
        if (i == 0) {
            if (tnaVar2 != null && (tnaVar2.getAdapter() instanceof lqa)) {
                lqa lqaVar = (lqa) this.e.getAdapter();
                ArrayList arrayList2 = lqaVar.E;
                if (!lqaVar.h && (odbVar = lqaVar.s) != null && lqaVar.F) {
                    if (lqaVar.y) {
                        lqaVar.F = false;
                    } else {
                        if (!(odbVar instanceof idb) && lqaVar.n <= 0) {
                            arrayList = odbVar.g;
                        } else {
                            arrayList = new ArrayList();
                            for (int i2 = 0; i2 < lqaVar.s.i.size(); i2++) {
                                arrayList.add(Integer.valueOf(((k97) lqaVar.s.i.get(i2)).f1()));
                            }
                        }
                        if (arrayList2.size() != arrayList.size()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!z) {
                            int i3 = 0;
                            while (true) {
                                if (i3 >= arrayList2.size()) {
                                    break;
                                } else if (arrayList2.get(i3) != arrayList.get(i3)) {
                                    z = true;
                                    break;
                                } else {
                                    i3++;
                                }
                            }
                        }
                        if (z) {
                            lqaVar.s.C(arrayList, true);
                        }
                        lqaVar.F = false;
                    }
                }
            }
            tna tnaVar3 = this.e;
            if (tnaVar3 != null) {
                tnaVar3.setItemAnimator(null);
                return;
            }
            return;
        }
        if (tnaVar2 != null) {
            tnaVar2.N0(false);
        }
        if (ef9Var != null) {
            ef9Var.a.setPressed(true);
        }
    }

    @Override
    public final void r(ef9 ef9Var) {
    }
}
