package defpackage;

import java.util.Iterator;
public final class vue implements re {
    public final xue a;

    public vue(xue xueVar) {
        this.a = xueVar;
    }

    @Override
    public final void u(ze zeVar, int i) {
        ave aveVar = this.a.a;
        Iterator it = aveVar.e.iterator();
        while (it.hasNext()) {
            aveVar.h0(((Integer) it.next()).intValue());
        }
        aveVar.e.clear();
        aveVar.i0();
    }
}
