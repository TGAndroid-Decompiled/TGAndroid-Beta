package defpackage;

import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
public final class z7b implements yjf {
    public final byte a;
    public final t8b b;

    public z7b(t8b t8bVar, byte b) {
        this.a = b;
        this.b = t8bVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        t8b t8bVar = this.b;
        switch (b) {
            case 0:
                l8b l8bVar = (l8b) obj;
                HashMap hashMap = t8bVar.H;
                byte b2 = l8bVar.e;
                int i = l8bVar.f;
                long j = l8bVar.d;
                if (b2 == 0 && i > 0) {
                    HashMap hashMap2 = (HashMap) hashMap.get(Long.valueOf(j));
                    if (hashMap2 != null) {
                        hashMap2.remove(Integer.valueOf(i));
                        if (hashMap2.isEmpty()) {
                            hashMap.remove(Long.valueOf(j));
                            return;
                        }
                        return;
                    }
                    return;
                }
                HashMap hashMap3 = t8bVar.G[b2];
                if (hashMap3 != null) {
                    hashMap3.remove(Long.valueOf(j));
                    return;
                }
                return;
            case 1:
                t8bVar.f = (LongSparseIntArray) obj;
                return;
            default:
                dtd dtdVar = (dtd) obj;
                t8bVar.n = false;
                if (dtdVar != null) {
                    t8bVar.a0(dtdVar, false, true, false);
                    t8bVar.S(false);
                    t8bVar.S(true);
                    return;
                }
                t8bVar.p();
                t8bVar.V();
                return;
        }
    }
}
