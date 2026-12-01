package defpackage;

import java.util.Iterator;
public final class x4c implements ed {
    public final z4c a;

    public x4c(z4c z4cVar) {
        this.a = z4cVar;
    }

    @Override
    public final void r(hd hdVar, int i) {
        c5c c5cVar = this.a.a;
        Iterator it = c5cVar.e.iterator();
        while (it.hasNext()) {
            c5cVar.Y(((Integer) it.next()).intValue());
        }
        c5cVar.e.clear();
        c5cVar.Z();
    }
}
