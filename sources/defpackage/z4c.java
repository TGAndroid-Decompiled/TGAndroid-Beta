package defpackage;

import java.util.Iterator;
public final class z4c implements ed {
    public final b5c a;

    public z4c(b5c b5cVar) {
        this.a = b5cVar;
    }

    @Override
    public final void r(hd hdVar, int i) {
        e5c e5cVar = this.a.a;
        Iterator it = e5cVar.e.iterator();
        while (it.hasNext()) {
            e5cVar.Z(((Integer) it.next()).intValue());
        }
        e5cVar.e.clear();
        e5cVar.a0();
    }
}
