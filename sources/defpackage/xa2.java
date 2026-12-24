package defpackage;

import org.telegram.tgnet.TLRPC;
public final class xa2 implements vd, ym7, vm7, yj6 {
    public final byte a;
    public final eb2 b;

    public xa2(eb2 eb2Var, byte b) {
        this.a = b;
        this.b = eb2Var;
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        TLRPC.TL_channelLocation tL_channelLocation = new TLRPC.TL_channelLocation();
        tL_channelLocation.address = messageMedia.address;
        tL_channelLocation.geo_point = messageMedia.geo;
        eb2 eb2Var = this.b;
        TLRPC.ChatFull chatFull = eb2Var.z0;
        chatFull.location = tL_channelLocation;
        chatFull.flags |= 32768;
        eb2Var.v0(false, true);
        eb2Var.getMessagesController().g3(0, eb2Var.x0, true);
    }

    @Override
    public final void p(boolean z) {
        boolean S1 = bm.S1();
        int i = xw7.s;
        eb2 eb2Var = this.b;
        if (S1) {
            eb2Var.getNotificationCenter().k(i, Long.valueOf(-eb2Var.x0));
        } else {
            eb2Var.getNotificationCenter().k(i, new Object[0]);
        }
        eb2Var.finishFragment();
        eb2Var.getNotificationCenter().k(xw7.L2, Long.valueOf(-eb2Var.y0.id), null, eb2Var.y0, Boolean.valueOf(z));
    }

    @Override
    public final void run(long j) {
        byte b = this.a;
        eb2 eb2Var = this.b;
        switch (b) {
            case 4:
                eb2Var.z0(Long.valueOf(j));
                return;
            default:
                if (j == 0) {
                    eb2Var.P0 = false;
                    return;
                }
                eb2Var.x0 = j;
                eb2Var.y0 = eb2Var.getMessagesController().M0(Long.valueOf(j));
                eb2Var.P0 = false;
                TLRPC.ChatFull chatFull = eb2Var.z0;
                if (chatFull != null) {
                    chatFull.hidden_prehistory = true;
                }
                eb2Var.p0();
                return;
        }
    }

    @Override
    public final void u(de deVar, int i) {
        byte b = this.a;
        eb2 eb2Var = this.b;
        switch (b) {
            case 0:
                eb2Var.p0();
                return;
            case 1:
                eb2Var.finishFragment();
                return;
            case 2:
                eb2Var.p0();
                return;
            default:
                eb2Var.finishFragment();
                return;
        }
    }
}
