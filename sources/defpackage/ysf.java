package defpackage;
public final class ysf extends atf {
    @Override
    public final void a(long j, Object obj) {
        nqf nqfVar = (nqf) ((fsf) iuf.g(obj, j));
        if (nqfVar.a) {
            nqfVar.a = false;
        }
    }

    @Override
    public final void b(long j, Object obj, Object obj2) {
        fsf fsfVar = (fsf) iuf.g(obj, j);
        fsf fsfVar2 = (fsf) iuf.g(obj2, j);
        int size = fsfVar.size();
        int size2 = fsfVar2.size();
        if (size > 0 && size2 > 0) {
            if (!((nqf) fsfVar).a) {
                fsfVar = fsfVar.zzg(size2 + size);
            }
            fsfVar.addAll(fsfVar2);
        }
        if (size > 0) {
            fsfVar2 = fsfVar;
        }
        iuf.i(obj, j, fsfVar2);
    }
}
