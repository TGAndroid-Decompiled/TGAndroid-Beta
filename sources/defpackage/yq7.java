package defpackage;

import org.telegram.tgnet.tl.TL_feed;
public final class yq7 implements Runnable {
    public final byte a;
    public final rr7 b;
    public final nr7 c;

    public yq7(rr7 rr7Var, nr7 nr7Var, byte b) {
        this.a = b;
        this.b = rr7Var;
        this.c = nr7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nr7 nr7Var = this.c;
        rr7 rr7Var = this.b;
        switch (b) {
            case 0:
                rr7Var.r1(nr7Var);
                return;
            default:
                rr7Var.getClass();
                nr7Var.I = null;
                TL_feed.TL_feed_readFeed tL_feed_readFeed = new TL_feed.TL_feed_readFeed();
                tL_feed_readFeed.max_position = nr7Var.H;
                rr7Var.getConnectionsManager().sendRequest(tL_feed_readFeed, new uq7(rr7Var, (byte) 1));
                return;
        }
    }
}
