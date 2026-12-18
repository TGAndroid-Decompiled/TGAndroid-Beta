package defpackage;
public final class yhf extends ahf {
    @Override
    public final void a(odf odfVar, odf odfVar2, long j) {
        lff lffVar = (lff) jqf.l(odfVar, j);
        lff lffVar2 = (lff) jqf.l(odfVar2, j);
        int size = lffVar.size();
        int size2 = lffVar2.size();
        if (size > 0 && size2 > 0) {
            if (!lffVar.zza()) {
                lffVar = lffVar.zza(size2 + size);
            }
            lffVar.addAll(lffVar2);
        }
        if (size > 0) {
            lffVar2 = lffVar;
        }
        jqf.d(j, odfVar, lffVar2);
    }

    @Override
    public final void b(long j, Object obj) {
        ((lff) jqf.l(obj, j)).zzb();
    }
}
