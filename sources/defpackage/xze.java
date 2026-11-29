package defpackage;
public final class xze extends zye {
    @Override
    public final void a(nve nveVar, nve nveVar2, long j) {
        kxe kxeVar = (kxe) j8f.l(nveVar, j);
        kxe kxeVar2 = (kxe) j8f.l(nveVar2, j);
        int size = kxeVar.size();
        int size2 = kxeVar2.size();
        if (size > 0 && size2 > 0) {
            if (!kxeVar.zza()) {
                kxeVar = kxeVar.zza(size2 + size);
            }
            kxeVar.addAll(kxeVar2);
        }
        if (size > 0) {
            kxeVar2 = kxeVar;
        }
        j8f.d(j, nveVar, kxeVar2);
    }

    @Override
    public final void b(long j, Object obj) {
        ((kxe) j8f.l(obj, j)).zzb();
    }
}
