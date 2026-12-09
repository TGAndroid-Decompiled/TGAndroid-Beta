package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class wn1 implements ub9 {
    public final byte a;
    public final kw1 b;
    public final boolean c;
    public final pa7 d;

    public wn1(kw1 kw1Var, boolean z, pa7 pa7Var, byte b) {
        this.a = b;
        this.b = kw1Var;
        this.c = z;
        this.d = pa7Var;
    }

    @Override
    public final void i(long j, TLRPC.MessagePeerReaction messagePeerReaction) {
        byte b = this.a;
        pa7 pa7Var = this.d;
        boolean z = this.c;
        switch (b) {
            case 0:
                final kw1 kw1Var = this.b;
                kw1Var.getClass();
                if (messagePeerReaction != null && messagePeerReaction.reaction != null && j != kw1Var.getUserConfig().e() && z) {
                    final ArrayList arrayList = new ArrayList(1);
                    arrayList.add(pa7Var);
                    TLObject b2 = kw1Var.getMessagesController().b2(j);
                    final ArrayList arrayList2 = new ArrayList(1);
                    arrayList2.add(b2);
                    final TLRPC.ChannelParticipant[] channelParticipantArr = new TLRPC.ChannelParticipant[1];
                    TLRPC.TL_channels_getParticipant tL_channels_getParticipant = new TLRPC.TL_channels_getParticipant();
                    tL_channels_getParticipant.channel = xi7.i1(kw1Var.e);
                    tL_channels_getParticipant.participant = xi7.k1(b2);
                    kw1Var.getConnectionsManager().sendRequestTyped(tL_channels_getParticipant, new tc((byte) 0), new zkc() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            switch (r5) {
                                case 0:
                                    TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) obj;
                                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                    kw1 kw1Var2 = kw1Var;
                                    TLRPC.ChannelParticipant[] channelParticipantArr2 = channelParticipantArr;
                                    if (tL_channels_channelParticipant != null) {
                                        kw1Var2.getMessagesController().k4(tL_channels_channelParticipant.users, false);
                                        kw1Var2.getMessagesController().d4(tL_channels_channelParticipant.chats, false);
                                        channelParticipantArr2[0] = tL_channels_channelParticipant.participant;
                                    } else {
                                        kw1Var2.getClass();
                                    }
                                    int i = kw1Var2.g4;
                                    vc vcVar = new vc((byte) 10);
                                    new wg3(kw1Var2, kw1Var2.e, arrayList, arrayList2, channelParticipantArr2, kw1Var2.d7, (int) kw1Var2.c(), i, true, vcVar).show();
                                    return;
                                default:
                                    TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant2 = (TLRPC.TL_channels_channelParticipant) obj;
                                    TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                    kw1 kw1Var3 = kw1Var;
                                    TLRPC.ChannelParticipant[] channelParticipantArr3 = channelParticipantArr;
                                    if (tL_channels_channelParticipant2 != null) {
                                        kw1Var3.getMessagesController().k4(tL_channels_channelParticipant2.users, false);
                                        kw1Var3.getMessagesController().d4(tL_channels_channelParticipant2.chats, false);
                                        channelParticipantArr3[0] = tL_channels_channelParticipant2.participant;
                                    }
                                    int i2 = kw1Var3.g4;
                                    vc vcVar2 = new vc((byte) 10);
                                    new wg3(kw1Var3, kw1Var3.e, arrayList, arrayList2, channelParticipantArr3, kw1Var3.d7, (int) kw1Var3.c(), i2, true, vcVar2).show();
                                    return;
                            }
                        }
                    });
                    kw1Var.M5(true);
                    return;
                }
                return;
            default:
                if (messagePeerReaction != null && messagePeerReaction.reaction != null) {
                    final kw1 kw1Var2 = this.b;
                    if (j != kw1Var2.getUserConfig().e() && z) {
                        final ArrayList arrayList3 = new ArrayList(1);
                        arrayList3.add(pa7Var);
                        TLObject b22 = kw1Var2.getMessagesController().b2(j);
                        final ArrayList arrayList4 = new ArrayList(1);
                        arrayList4.add(b22);
                        final TLRPC.ChannelParticipant[] channelParticipantArr2 = new TLRPC.ChannelParticipant[1];
                        TLRPC.TL_channels_getParticipant tL_channels_getParticipant2 = new TLRPC.TL_channels_getParticipant();
                        tL_channels_getParticipant2.channel = xi7.i1(kw1Var2.e);
                        tL_channels_getParticipant2.participant = xi7.k1(b22);
                        kw1Var2.getConnectionsManager().sendRequestTyped(tL_channels_getParticipant2, new tc((byte) 0), new zkc() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                switch (r5) {
                                    case 0:
                                        TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        kw1 kw1Var22 = kw1Var2;
                                        TLRPC.ChannelParticipant[] channelParticipantArr22 = channelParticipantArr2;
                                        if (tL_channels_channelParticipant != null) {
                                            kw1Var22.getMessagesController().k4(tL_channels_channelParticipant.users, false);
                                            kw1Var22.getMessagesController().d4(tL_channels_channelParticipant.chats, false);
                                            channelParticipantArr22[0] = tL_channels_channelParticipant.participant;
                                        } else {
                                            kw1Var22.getClass();
                                        }
                                        int i = kw1Var22.g4;
                                        vc vcVar = new vc((byte) 10);
                                        new wg3(kw1Var22, kw1Var22.e, arrayList3, arrayList4, channelParticipantArr22, kw1Var22.d7, (int) kw1Var22.c(), i, true, vcVar).show();
                                        return;
                                    default:
                                        TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant2 = (TLRPC.TL_channels_channelParticipant) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        kw1 kw1Var3 = kw1Var2;
                                        TLRPC.ChannelParticipant[] channelParticipantArr3 = channelParticipantArr2;
                                        if (tL_channels_channelParticipant2 != null) {
                                            kw1Var3.getMessagesController().k4(tL_channels_channelParticipant2.users, false);
                                            kw1Var3.getMessagesController().d4(tL_channels_channelParticipant2.chats, false);
                                            channelParticipantArr3[0] = tL_channels_channelParticipant2.participant;
                                        }
                                        int i2 = kw1Var3.g4;
                                        vc vcVar2 = new vc((byte) 10);
                                        new wg3(kw1Var3, kw1Var3.e, arrayList3, arrayList4, channelParticipantArr3, kw1Var3.d7, (int) kw1Var3.c(), i2, true, vcVar2).show();
                                        return;
                                }
                            }
                        });
                        kw1Var2.M5(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
