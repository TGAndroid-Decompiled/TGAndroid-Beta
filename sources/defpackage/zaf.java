package defpackage;
public final class zaf extends baf {
    @Override
    public final void a(p6f p6fVar, p6f p6fVar2, long j) {
        m8f m8fVar = (m8f) ljf.l(p6fVar, j);
        m8f m8fVar2 = (m8f) ljf.l(p6fVar2, j);
        int size = m8fVar.size();
        int size2 = m8fVar2.size();
        if (size > 0 && size2 > 0) {
            if (!m8fVar.zza()) {
                m8fVar = m8fVar.zza(size2 + size);
            }
            m8fVar.addAll(m8fVar2);
        }
        if (size > 0) {
            m8fVar2 = m8fVar;
        }
        ljf.d(j, p6fVar, m8fVar2);
    }

    @Override
    public final void b(long j, Object obj) {
        ((m8f) ljf.l(obj, j)).zzb();
    }
}
