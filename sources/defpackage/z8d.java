package defpackage;

import java.lang.ref.WeakReference;
public final class z8d extends n6f {
    public final WeakReference a;

    public z8d(a9d a9dVar) {
        this.a = new WeakReference(a9dVar);
    }

    @Override
    public final void a() {
        a9d a9dVar = (a9d) this.a.get();
        if (a9dVar == null) {
            return;
        }
        a9dVar.g();
    }
}
