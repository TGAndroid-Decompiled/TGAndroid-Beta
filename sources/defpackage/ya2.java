package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ya2 implements vd, ul7, kj6, rl7 {
    public final byte a;
    public final fb2 b;

    public ya2(fb2 fb2Var, byte b) {
        this.a = b;
        this.b = fb2Var;
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        TLRPC.TL_channelLocation tL_channelLocation = new TLRPC.TL_channelLocation();
        tL_channelLocation.address = messageMedia.address;
        tL_channelLocation.geo_point = messageMedia.geo;
        fb2 fb2Var = this.b;
        TLRPC.ChatFull chatFull = fb2Var.y0;
        chatFull.location = tL_channelLocation;
        chatFull.flags |= 32768;
        fb2Var.v0(false, true);
        fb2Var.getMessagesController().e3(0, fb2Var.w0, true);
    }

    @Override
    public final void n(boolean z) {
        boolean R1 = bm.R1();
        int i = sv7.s;
        fb2 fb2Var = this.b;
        if (R1) {
            fb2Var.getNotificationCenter().k(i, Long.valueOf(-fb2Var.w0));
        } else {
            fb2Var.getNotificationCenter().k(i, new Object[0]);
        }
        fb2Var.finishFragment();
        fb2Var.getNotificationCenter().k(sv7.L2, Long.valueOf(-fb2Var.x0.id), null, fb2Var.x0, Boolean.valueOf(z));
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        fb2 fb2Var = this.b;
        switch (b) {
            case 0:
                fb2Var.p0();
                return;
            case 1:
                fb2Var.finishFragment();
                return;
            case 2:
                fb2Var.p0();
                return;
            default:
                fb2Var.finishFragment();
                return;
        }
    }

    @Override
    public final void run(long j) {
        byte b = this.a;
        fb2 fb2Var = this.b;
        switch (b) {
            case 4:
                fb2Var.z0(Long.valueOf(j));
                return;
            default:
                if (j == 0) {
                    fb2Var.O0 = false;
                    return;
                }
                fb2Var.w0 = j;
                fb2Var.x0 = fb2Var.getMessagesController().M0(Long.valueOf(j));
                fb2Var.O0 = false;
                TLRPC.ChatFull chatFull = fb2Var.y0;
                if (chatFull != null) {
                    chatFull.hidden_prehistory = true;
                }
                fb2Var.p0();
                return;
        }
    }
}
