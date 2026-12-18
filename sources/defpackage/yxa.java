package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class yxa extends sn9 {
    public final qxa a;
    public final rxa b;
    public final m0b c;

    public yxa(m0b m0bVar, qxa qxaVar, rxa rxaVar) {
        this.c = m0bVar;
        this.a = qxaVar;
        this.b = rxaVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        boolean z;
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        this.c.S0 = z;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int i3;
        int i4;
        m0b m0bVar = this.c;
        b0b[] b0bVarArr = m0bVar.g1;
        rxa rxaVar = this.b;
        qxa qxaVar = this.a;
        m0bVar.A(qxaVar, (bn9) recyclerView, rxaVar);
        if (i2 != 0 && ((i4 = m0bVar.b0[0].y) == 0 || i4 == 5)) {
            b0bVarArr[0].a.isEmpty();
        }
        if (i2 != 0 && ((i3 = qxaVar.y) == 0 || m0b.l0(i3))) {
            m0b.r1(qxaVar, b0bVarArr, true);
        }
        qxaVar.h.R0(true);
        if (qxaVar.H != null) {
            qxaVar.invalidate();
        }
    }
}
