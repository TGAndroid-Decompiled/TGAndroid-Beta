package defpackage;

import org.telegram.tgnet.TLRPC;
public final class xa2 implements vd, gl7, mi6, dl7 {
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
        TLRPC.ChatFull chatFull = eb2Var.y0;
        chatFull.location = tL_channelLocation;
        chatFull.flags |= 32768;
        eb2Var.u0(false, true);
        eb2Var.getMessagesController().e3(0, eb2Var.w0, true);
    }

    @Override
    public final void g(boolean z) {
        boolean R1 = bm.R1();
        int i = dv7.s;
        eb2 eb2Var = this.b;
        if (R1) {
            eb2Var.getNotificationCenter().k(i, Long.valueOf(-eb2Var.w0));
        } else {
            eb2Var.getNotificationCenter().k(i, new Object[0]);
        }
        eb2Var.finishFragment();
        eb2Var.getNotificationCenter().k(dv7.L2, Long.valueOf(-eb2Var.x0.id), null, eb2Var.x0, Boolean.valueOf(z));
    }

    @Override
    public final void m(de deVar, int i) {
        byte b = this.a;
        eb2 eb2Var = this.b;
        switch (b) {
            case 0:
                eb2Var.o0();
                return;
            case 1:
                eb2Var.finishFragment();
                return;
            case 2:
                eb2Var.o0();
                return;
            default:
                eb2Var.finishFragment();
                return;
        }
    }

    @Override
    public final void run(long j) {
        byte b = this.a;
        eb2 eb2Var = this.b;
        switch (b) {
            case 4:
                eb2Var.y0(Long.valueOf(j));
                return;
            default:
                if (j == 0) {
                    eb2Var.O0 = false;
                    return;
                }
                eb2Var.w0 = j;
                eb2Var.x0 = eb2Var.getMessagesController().M0(Long.valueOf(j));
                eb2Var.O0 = false;
                TLRPC.ChatFull chatFull = eb2Var.y0;
                if (chatFull != null) {
                    chatFull.hidden_prehistory = true;
                }
                eb2Var.o0();
                return;
        }
    }
}
