package defpackage;

import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.tl.TL_stories;
public final class x7b implements gfc {
    public final byte a;
    public final s8b b;

    public x7b(s8b s8bVar, byte b) {
        this.a = b;
        this.b = s8bVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        s8b s8bVar = this.b;
        switch (b) {
            case 0:
                l8b l8bVar = (l8b) obj;
                HashMap hashMap = s8bVar.H;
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
                HashMap hashMap3 = s8bVar.G[b2];
                if (hashMap3 != null) {
                    hashMap3.remove(Long.valueOf(j));
                    return;
                }
                return;
            case 1:
                s8bVar.f = (LongSparseIntArray) obj;
                return;
            default:
                TL_stories.TL_stories_allStories tL_stories_allStories = (TL_stories.TL_stories_allStories) obj;
                s8bVar.n = false;
                if (tL_stories_allStories != null) {
                    s8bVar.a0(tL_stories_allStories, false, true, false);
                    s8bVar.S(false);
                    s8bVar.S(true);
                    return;
                }
                s8bVar.p();
                s8bVar.V();
                return;
        }
    }
}
