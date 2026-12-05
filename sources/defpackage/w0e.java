package defpackage;
public final class w0e extends szd {
    @Override
    public final void a(long j, Object obj) {
        ((end) ((lxd) sce.l(j, obj))).a = false;
    }

    @Override
    public final void b(uvd uvdVar, uvd uvdVar2, long j) {
        lxd lxdVar = (lxd) sce.l(j, uvdVar);
        lxd lxdVar2 = (lxd) sce.l(j, uvdVar2);
        int size = lxdVar.size();
        int size2 = lxdVar2.size();
        if (size > 0 && size2 > 0) {
            if (!((end) lxdVar).a) {
                lxdVar = lxdVar.f(size2 + size);
            }
            lxdVar.addAll(lxdVar2);
        }
        if (size > 0) {
            lxdVar2 = lxdVar;
        }
        sce.d(j, uvdVar, lxdVar2);
    }
}
