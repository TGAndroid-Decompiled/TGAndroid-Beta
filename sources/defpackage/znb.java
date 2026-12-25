package defpackage;

import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.tl.TL_stories;
public final class znb implements cxc {
    public final byte a;
    public final uob b;

    public znb(uob uobVar, byte b) {
        this.a = b;
        this.b = uobVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        uob uobVar = this.b;
        switch (b) {
            case 0:
                nob nobVar = (nob) obj;
                HashMap hashMap = uobVar.H;
                byte b2 = nobVar.e;
                int i = nobVar.f;
                long j = nobVar.d;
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
                HashMap hashMap3 = uobVar.G[b2];
                if (hashMap3 != null) {
                    hashMap3.remove(Long.valueOf(j));
                    return;
                }
                return;
            case 1:
                uobVar.f = (LongSparseIntArray) obj;
                return;
            default:
                TL_stories.TL_stories_allStories tL_stories_allStories = (TL_stories.TL_stories_allStories) obj;
                uobVar.n = false;
                if (tL_stories_allStories != null) {
                    uobVar.a0(tL_stories_allStories, false, true, false);
                    uobVar.S(false);
                    uobVar.S(true);
                    return;
                }
                uobVar.p();
                uobVar.V();
                return;
        }
    }
}
