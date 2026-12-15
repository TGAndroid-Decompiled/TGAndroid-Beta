package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class zqa extends v06 {
    public tpa e;
    public final qsa f;

    public zqa(qsa qsaVar) {
        this.f = qsaVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, eh9 eh9Var) {
        super.a(recyclerView, eh9Var);
        eh9Var.a.setPressed(false);
    }

    @Override
    public final int f(RecyclerView recyclerView, eh9 eh9Var) {
        nsa nsaVar;
        ig9 adapter = recyclerView.getAdapter();
        tpa tpaVar = null;
        if (adapter instanceof nsa) {
            nsaVar = (nsa) adapter;
        } else {
            nsaVar = null;
        }
        if (l() && nsaVar != null && nsaVar.M(eh9Var.b())) {
            kra kraVar = this.f.n0[0];
            if (kraVar != null) {
                tpaVar = kraVar.h;
            }
            this.e = tpaVar;
            if (tpaVar != null) {
                tpaVar.setItemAnimator(kraVar.d);
            }
            return v06.m(15, 0);
        }
        return v06.m(0, 0);
    }

    @Override
    public final boolean l() {
        qsa qsaVar = this.f;
        if (!qsaVar.F1) {
            ppa ppaVar = qsaVar.c0;
            if (ppaVar == null || !ppaVar.f) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override
    public final boolean o(RecyclerView recyclerView, eh9 eh9Var, eh9 eh9Var2) {
        nsa nsaVar;
        ufb ufbVar;
        ArrayList arrayList;
        ig9 adapter = recyclerView.getAdapter();
        if (adapter instanceof nsa) {
            nsaVar = (nsa) adapter;
        } else {
            nsaVar = null;
        }
        if (nsaVar == null || !nsaVar.M(eh9Var.b()) || !nsaVar.M(eh9Var2.b())) {
            return false;
        }
        int b = eh9Var.b();
        int b2 = eh9Var2.b();
        ArrayList arrayList2 = nsaVar.E;
        if (!nsaVar.h && (ufbVar = nsaVar.s) != null && b >= 0 && b < ufbVar.i.size() && b2 >= 0 && b2 < nsaVar.s.i.size()) {
            if (!(nsaVar.s instanceof ofb) && nsaVar.n <= 0) {
                arrayList = new ArrayList(nsaVar.s.g);
            } else {
                arrayList = new ArrayList();
                for (int i = 0; i < nsaVar.s.i.size(); i++) {
                    arrayList.add(Integer.valueOf(((ab7) nsaVar.s.i.get(i)).f1()));
                }
            }
            if (!nsaVar.F) {
                arrayList2.clear();
                arrayList2.addAll(arrayList);
                nsaVar.F = true;
            }
            ab7 ab7Var = (ab7) nsaVar.s.i.get(b);
            ab7 ab7Var2 = (ab7) nsaVar.s.i.get(b2);
            arrayList.remove(Integer.valueOf(ab7Var.f1()));
            arrayList.add(Utilities.j(b2, arrayList.size(), 0), Integer.valueOf(ab7Var.f1()));
            nsaVar.s.C(arrayList, false);
            nsaVar.j(b, b2);
        }
        return true;
    }

    @Override
    public final void q(eh9 eh9Var, int i) {
        ufb ufbVar;
        ArrayList arrayList;
        boolean z;
        tpa tpaVar = this.e;
        if (tpaVar != null && eh9Var != null) {
            tpaVar.i1(false);
        }
        tpa tpaVar2 = this.e;
        if (i == 0) {
            if (tpaVar2 != null && (tpaVar2.getAdapter() instanceof nsa)) {
                nsa nsaVar = (nsa) this.e.getAdapter();
                ArrayList arrayList2 = nsaVar.E;
                if (!nsaVar.h && (ufbVar = nsaVar.s) != null && nsaVar.F) {
                    if (nsaVar.y) {
                        nsaVar.F = false;
                    } else {
                        if (!(ufbVar instanceof ofb) && nsaVar.n <= 0) {
                            arrayList = ufbVar.g;
                        } else {
                            arrayList = new ArrayList();
                            for (int i2 = 0; i2 < nsaVar.s.i.size(); i2++) {
                                arrayList.add(Integer.valueOf(((ab7) nsaVar.s.i.get(i2)).f1()));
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
                            nsaVar.s.C(arrayList, true);
                        }
                        nsaVar.F = false;
                    }
                }
            }
            tpa tpaVar3 = this.e;
            if (tpaVar3 != null) {
                tpaVar3.setItemAnimator(null);
                return;
            }
            return;
        }
        if (tpaVar2 != null) {
            tpaVar2.O0(false);
        }
        if (eh9Var != null) {
            eh9Var.a.setPressed(true);
        }
    }

    @Override
    public final void r(eh9 eh9Var) {
    }
}
