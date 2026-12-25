package defpackage;

import org.telegram.tlgen.TLMethod_feed_readFeed;
public final class yz7 implements Runnable {
    public final byte a;
    public final o08 b;
    public final k08 c;

    public yz7(o08 o08Var, k08 k08Var, byte b) {
        this.a = b;
        this.b = o08Var;
        this.c = k08Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        k08 k08Var = this.c;
        o08 o08Var = this.b;
        switch (b) {
            case 0:
                o08Var.z1(k08Var);
                return;
            default:
                o08Var.getClass();
                k08Var.K = null;
                TLMethod_feed_readFeed tLMethod_feed_readFeed = new TLMethod_feed_readFeed();
                tLMethod_feed_readFeed.max_position = k08Var.J;
                o08Var.getConnectionsManager().sendRequest(tLMethod_feed_readFeed, new sz7(o08Var, (byte) 1));
                return;
        }
    }
}
