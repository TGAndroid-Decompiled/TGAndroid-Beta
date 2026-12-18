package defpackage;
public final class xde extends uce {
    @Override
    public final void a(long j, Object obj) {
        ((j0e) ((oae) vpe.l(j, obj))).a = false;
    }

    @Override
    public final void b(x8e x8eVar, x8e x8eVar2, long j) {
        oae oaeVar = (oae) vpe.l(j, x8eVar);
        oae oaeVar2 = (oae) vpe.l(j, x8eVar2);
        int size = oaeVar.size();
        int size2 = oaeVar2.size();
        if (size > 0 && size2 > 0) {
            if (!((j0e) oaeVar).a) {
                oaeVar = oaeVar.h(size2 + size);
            }
            oaeVar.addAll(oaeVar2);
        }
        if (size > 0) {
            oaeVar2 = oaeVar;
        }
        vpe.d(j, x8eVar, oaeVar2);
    }
}
