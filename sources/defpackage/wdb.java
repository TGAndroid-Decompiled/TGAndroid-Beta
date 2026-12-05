package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class wdb implements Runnable {
    public final byte a;
    public final ydb b;
    public final TL_stories.PeerStories c;

    public wdb(ydb ydbVar, TL_stories.PeerStories peerStories, byte b) {
        this.a = b;
        this.b = ydbVar;
        this.c = peerStories;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_stories.PeerStories peerStories = this.c;
        ydb ydbVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < peerStories.stories.size(); i++) {
                    ydbVar.l(uh3.n(peerStories.peer), peerStories.stories.get(i));
                }
                return;
            default:
                ydbVar.g(uh3.n(peerStories.peer), peerStories);
                return;
        }
    }
}
