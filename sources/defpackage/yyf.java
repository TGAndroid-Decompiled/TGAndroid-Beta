package defpackage;
public final class yyf extends azf {
    @Override
    public final void a(long j, Object obj) {
        nwf nwfVar = (nwf) ((fyf) i0g.g(obj, j));
        if (nwfVar.a) {
            nwfVar.a = false;
        }
    }

    @Override
    public final void b(long j, Object obj, Object obj2) {
        fyf fyfVar = (fyf) i0g.g(obj, j);
        fyf fyfVar2 = (fyf) i0g.g(obj2, j);
        int size = fyfVar.size();
        int size2 = fyfVar2.size();
        if (size > 0 && size2 > 0) {
            if (!((nwf) fyfVar).a) {
                fyfVar = fyfVar.zzg(size2 + size);
            }
            fyfVar.addAll(fyfVar2);
        }
        if (size > 0) {
            fyfVar2 = fyfVar;
        }
        i0g.i(obj, j, fyfVar2);
    }
}
