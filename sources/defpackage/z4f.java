package defpackage;
public final class z4f extends b4f {
    @Override
    public final void a(p0f p0fVar, p0f p0fVar2, long j) {
        m2f m2fVar = (m2f) mdf.l(p0fVar, j);
        m2f m2fVar2 = (m2f) mdf.l(p0fVar2, j);
        int size = m2fVar.size();
        int size2 = m2fVar2.size();
        if (size > 0 && size2 > 0) {
            if (!m2fVar.zza()) {
                m2fVar = m2fVar.zza(size2 + size);
            }
            m2fVar.addAll(m2fVar2);
        }
        if (size > 0) {
            m2fVar2 = m2fVar;
        }
        mdf.d(j, p0fVar, m2fVar2);
    }

    @Override
    public final void b(long j, Object obj) {
        ((m2f) mdf.l(obj, j)).zzb();
    }
}
