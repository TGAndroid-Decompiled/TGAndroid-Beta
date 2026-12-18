package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories;
public final class xi4 implements Runnable {
    public final byte a = 0;
    public final long b;
    public final boolean c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;

    public xi4(kj4 kj4Var, boolean z, String str, long j, long j2, Float f) {
        this.e = kj4Var;
        this.c = z;
        this.f = str;
        this.b = j;
        this.d = j2;
        this.h = f;
    }

    @Override
    public final void run() {
        dl4 dl4Var;
        switch (this.a) {
            case 0:
                kj4 kj4Var = (kj4) this.e;
                boolean z = this.c;
                String str = (String) this.f;
                long j = this.b;
                long j2 = this.d;
                Float f = (Float) this.h;
                if (z) {
                    dl4Var = (dl4) kj4Var.n.get(str);
                } else {
                    dl4Var = (dl4) kj4Var.h.get(str);
                }
                dl4 dl4Var2 = dl4Var;
                if (dl4Var2 != null) {
                    Utilities.d.b(new g50(dl4Var2, f, j2, j, (byte) 3));
                    return;
                } else if (j2 != 0) {
                    kj4Var.y.put(str, Long.valueOf(j2));
                    return;
                } else {
                    return;
                }
            default:
                vnb vnbVar = (vnb) this.e;
                long j3 = this.b;
                boolean z2 = this.c;
                TL_stories.PeerStories peerStories = (TL_stories.PeerStories) this.f;
                long j4 = this.d;
                TLObject tLObject = (TLObject) this.h;
                vnbVar.D.remove(Long.valueOf(j3));
                if (!z2) {
                    peerStories = vnbVar.x(j4);
                }
                if (peerStories != null) {
                    if (tLObject instanceof TL_stories.TL_stories_stories) {
                        TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                        for (int i = 0; i < tL_stories_stories.stories.size(); i++) {
                            for (int i2 = 0; i2 < peerStories.stories.size(); i2++) {
                                if (peerStories.stories.get(i2).id == tL_stories_stories.stories.get(i).id) {
                                    peerStories.stories.set(i2, tL_stories_stories.stories.get(i));
                                    vnbVar.Y(j4, tL_stories_stories.stories.get(i));
                                }
                            }
                        }
                        if (!z2) {
                            gob gobVar = vnbVar.k;
                            gobVar.b.a.b(new fob(gobVar, peerStories, (byte) 0));
                        }
                    }
                    v18.f(vnbVar.a).k(330, new Object[0]);
                    return;
                }
                return;
        }
    }

    public xi4(vnb vnbVar, long j, boolean z, TL_stories.PeerStories peerStories, long j2, TLObject tLObject) {
        this.e = vnbVar;
        this.b = j;
        this.c = z;
        this.f = peerStories;
        this.d = j2;
        this.h = tLObject;
    }
}
