package defpackage;
public final class w5g extends y5g {
    @Override
    public final void a(long j, Object obj) {
        l3g l3gVar = (l3g) ((d5g) g7g.g(obj, j));
        if (l3gVar.a) {
            l3gVar.a = false;
        }
    }

    @Override
    public final void b(long j, Object obj, Object obj2) {
        d5g d5gVar = (d5g) g7g.g(obj, j);
        d5g d5gVar2 = (d5g) g7g.g(obj2, j);
        int size = d5gVar.size();
        int size2 = d5gVar2.size();
        if (size > 0 && size2 > 0) {
            if (!((l3g) d5gVar).a) {
                d5gVar = d5gVar.zzg(size2 + size);
            }
            d5gVar.addAll(d5gVar2);
        }
        if (size > 0) {
            d5gVar2 = d5gVar;
        }
        g7g.i(obj, j, d5gVar2);
    }
}
