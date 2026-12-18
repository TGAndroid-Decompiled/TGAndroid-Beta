package defpackage;

import org.telegram.tgnet.tl.TL_feed;
public final class xy7 implements Runnable {
    public final byte a;
    public final pz7 b;
    public final lz7 c;

    public xy7(pz7 pz7Var, lz7 lz7Var, byte b) {
        this.a = b;
        this.b = pz7Var;
        this.c = lz7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lz7 lz7Var = this.c;
        pz7 pz7Var = this.b;
        switch (b) {
            case 0:
                pz7Var.C1(lz7Var);
                return;
            default:
                pz7Var.getClass();
                lz7Var.I = null;
                TL_feed.TL_feed_readFeed tL_feed_readFeed = new TL_feed.TL_feed_readFeed();
                tL_feed_readFeed.max_position = lz7Var.H;
                pz7Var.getConnectionsManager().sendRequest(tL_feed_readFeed, new ty7(pz7Var, (byte) 1));
                return;
        }
    }
}
