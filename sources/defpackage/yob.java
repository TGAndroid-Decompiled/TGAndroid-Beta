package defpackage;

import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.tl.TL_stories;
public final class yob implements kyc {
    public final byte a;
    public final upb b;

    public yob(upb upbVar, byte b) {
        this.a = b;
        this.b = upbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        upb upbVar = this.b;
        switch (b) {
            case 0:
                mpb mpbVar = (mpb) obj;
                HashMap hashMap = upbVar.H;
                byte b2 = mpbVar.e;
                int i = mpbVar.f;
                long j = mpbVar.d;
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
                HashMap hashMap3 = upbVar.G[b2];
                if (hashMap3 != null) {
                    hashMap3.remove(Long.valueOf(j));
                    return;
                }
                return;
            case 1:
                upbVar.f = (LongSparseIntArray) obj;
                return;
            default:
                TL_stories.TL_stories_allStories tL_stories_allStories = (TL_stories.TL_stories_allStories) obj;
                upbVar.n = false;
                if (tL_stories_allStories != null) {
                    upbVar.a0(tL_stories_allStories, false, true, false);
                    upbVar.S(false);
                    upbVar.S(true);
                    return;
                }
                upbVar.p();
                upbVar.V();
                return;
        }
    }
}
