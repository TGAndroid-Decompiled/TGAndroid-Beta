package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class xpa extends rg9 {
    public final npa a;
    public final opa b;
    public final nsa c;

    public xpa(nsa nsaVar, npa npaVar, opa opaVar) {
        this.c = nsaVar;
        this.a = npaVar;
        this.b = opaVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        boolean z;
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        this.c.e1 = z;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int i3;
        int i4;
        nsa nsaVar = this.c;
        csa[] csaVarArr = nsaVar.w1;
        opa opaVar = this.b;
        npa npaVar = this.a;
        nsaVar.A(npaVar, (ag9) recyclerView, opaVar);
        if (i2 != 0 && ((i4 = nsaVar.n0[0].F) == 0 || i4 == 5)) {
            csaVarArr[0].a.isEmpty();
        }
        if (i2 != 0 && ((i3 = npaVar.F) == 0 || nsa.m0(i3))) {
            nsa.q1(npaVar, csaVarArr, true);
        }
        npaVar.h.R0(true);
        if (npaVar.G != null) {
            npaVar.invalidate();
        }
    }
}
