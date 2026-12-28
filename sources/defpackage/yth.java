package defpackage;
public final class yth extends ath {
    @Override
    public final void a(oph ophVar, oph ophVar2, long j) {
        mrh mrhVar = (mrh) k2i.l(ophVar, j);
        mrh mrhVar2 = (mrh) k2i.l(ophVar2, j);
        int size = mrhVar.size();
        int size2 = mrhVar2.size();
        if (size > 0 && size2 > 0) {
            if (!mrhVar.zza()) {
                mrhVar = mrhVar.zza(size2 + size);
            }
            mrhVar.addAll(mrhVar2);
        }
        if (size > 0) {
            mrhVar2 = mrhVar;
        }
        k2i.d(j, ophVar, mrhVar2);
    }

    @Override
    public final void b(long j, Object obj) {
        ((mrh) k2i.l(obj, j)).zzb();
    }
}
