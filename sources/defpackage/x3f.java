package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class x3f {
    public static final h4f a = new Object();
    public static final v4f b = new Object();

    public abstract void a(l0f l0fVar, l0f l0fVar2, long j);

    public void b(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) gdf.l(obj, j);
        if (list instanceof c4f) {
            unmodifiableList = ((c4f) list).zze();
        } else if (!h4f.c.isAssignableFrom(list.getClass())) {
            if ((list instanceof v8f) && (list instanceof i2f)) {
                i2f i2fVar = (i2f) list;
                if (i2fVar.zza()) {
                    i2fVar.zzb();
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        } else {
            return;
        }
        gdf.d(j, obj, unmodifiableList);
    }
}
