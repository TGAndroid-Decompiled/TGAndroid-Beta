package defpackage;

import org.telegram.tgnet.tl.TL_feed;
public final class xs7 implements Runnable {
    public final byte a;
    public final pt7 b;
    public final lt7 c;

    public xs7(pt7 pt7Var, lt7 lt7Var, byte b) {
        this.a = b;
        this.b = pt7Var;
        this.c = lt7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lt7 lt7Var = this.c;
        pt7 pt7Var = this.b;
        switch (b) {
            case 0:
                pt7Var.v1(lt7Var);
                return;
            default:
                pt7Var.getClass();
                lt7Var.I = null;
                TL_feed.TL_feed_readFeed tL_feed_readFeed = new TL_feed.TL_feed_readFeed();
                tL_feed_readFeed.max_position = lt7Var.H;
                pt7Var.getConnectionsManager().sendRequest(tL_feed_readFeed, new ts7(pt7Var, (byte) 1));
                return;
        }
    }
}
