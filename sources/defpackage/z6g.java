package defpackage;
public final class z6g extends b7g {
    @Override
    public final void a(long j, Object obj) {
        o4g o4gVar = (o4g) ((g6g) j8g.g(obj, j));
        if (o4gVar.a) {
            o4gVar.a = false;
        }
    }

    @Override
    public final void b(long j, Object obj, Object obj2) {
        g6g g6gVar = (g6g) j8g.g(obj, j);
        g6g g6gVar2 = (g6g) j8g.g(obj2, j);
        int size = g6gVar.size();
        int size2 = g6gVar2.size();
        if (size > 0 && size2 > 0) {
            if (!((o4g) g6gVar).a) {
                g6gVar = g6gVar.zzg(size2 + size);
            }
            g6gVar.addAll(g6gVar2);
        }
        if (size > 0) {
            g6gVar2 = g6gVar;
        }
        j8g.i(obj, j, g6gVar2);
    }
}
