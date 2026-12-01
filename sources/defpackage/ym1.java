package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ym1 implements e89 {
    public final byte a;
    public final ov1 b;
    public final boolean c;
    public final a87 d;

    public ym1(ov1 ov1Var, boolean z, a87 a87Var, byte b) {
        this.a = b;
        this.b = ov1Var;
        this.c = z;
        this.d = a87Var;
    }

    @Override
    public final void h(long j, TLRPC.MessagePeerReaction messagePeerReaction) {
        byte b = this.a;
        a87 a87Var = this.d;
        boolean z = this.c;
        switch (b) {
            case 0:
                final ov1 ov1Var = this.b;
                ov1Var.getClass();
                if (messagePeerReaction != null && messagePeerReaction.reaction != null && j != ov1Var.getUserConfig().e() && z) {
                    final ArrayList arrayList = new ArrayList(1);
                    arrayList.add(a87Var);
                    TLObject b2 = ov1Var.getMessagesController().b2(j);
                    final ArrayList arrayList2 = new ArrayList(1);
                    arrayList2.add(b2);
                    final TLRPC.ChannelParticipant[] channelParticipantArr = new TLRPC.ChannelParticipant[1];
                    TLRPC.TL_channels_getParticipant tL_channels_getParticipant = new TLRPC.TL_channels_getParticipant();
                    tL_channels_getParticipant.channel = fg7.i1(ov1Var.e);
                    tL_channels_getParticipant.participant = fg7.k1(b2);
                    ov1Var.getConnectionsManager().sendRequestTyped(tL_channels_getParticipant, new hc((byte) 0), new lhc() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            switch (r5) {
                                case 0:
                                    TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) obj;
                                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                    ov1 ov1Var2 = ov1Var;
                                    TLRPC.ChannelParticipant[] channelParticipantArr2 = channelParticipantArr;
                                    if (tL_channels_channelParticipant != null) {
                                        ov1Var2.getMessagesController().j4(tL_channels_channelParticipant.users, false);
                                        ov1Var2.getMessagesController().c4(tL_channels_channelParticipant.chats, false);
                                        channelParticipantArr2[0] = tL_channels_channelParticipant.participant;
                                    } else {
                                        ov1Var2.getClass();
                                    }
                                    int i = ov1Var2.g4;
                                    jc jcVar = new jc((byte) 10);
                                    new sf3(ov1Var2, ov1Var2.e, arrayList, arrayList2, channelParticipantArr2, ov1Var2.d7, (int) ov1Var2.c(), i, true, jcVar).show();
                                    return;
                                default:
                                    TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant2 = (TLRPC.TL_channels_channelParticipant) obj;
                                    TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                    ov1 ov1Var3 = ov1Var;
                                    TLRPC.ChannelParticipant[] channelParticipantArr3 = channelParticipantArr;
                                    if (tL_channels_channelParticipant2 != null) {
                                        ov1Var3.getMessagesController().j4(tL_channels_channelParticipant2.users, false);
                                        ov1Var3.getMessagesController().c4(tL_channels_channelParticipant2.chats, false);
                                        channelParticipantArr3[0] = tL_channels_channelParticipant2.participant;
                                    }
                                    int i2 = ov1Var3.g4;
                                    jc jcVar2 = new jc((byte) 10);
                                    new sf3(ov1Var3, ov1Var3.e, arrayList, arrayList2, channelParticipantArr3, ov1Var3.d7, (int) ov1Var3.c(), i2, true, jcVar2).show();
                                    return;
                            }
                        }
                    });
                    ov1Var.L5(true);
                    return;
                }
                return;
            default:
                if (messagePeerReaction != null && messagePeerReaction.reaction != null) {
                    final ov1 ov1Var2 = this.b;
                    if (j != ov1Var2.getUserConfig().e() && z) {
                        final ArrayList arrayList3 = new ArrayList(1);
                        arrayList3.add(a87Var);
                        TLObject b22 = ov1Var2.getMessagesController().b2(j);
                        final ArrayList arrayList4 = new ArrayList(1);
                        arrayList4.add(b22);
                        final TLRPC.ChannelParticipant[] channelParticipantArr2 = new TLRPC.ChannelParticipant[1];
                        TLRPC.TL_channels_getParticipant tL_channels_getParticipant2 = new TLRPC.TL_channels_getParticipant();
                        tL_channels_getParticipant2.channel = fg7.i1(ov1Var2.e);
                        tL_channels_getParticipant2.participant = fg7.k1(b22);
                        ov1Var2.getConnectionsManager().sendRequestTyped(tL_channels_getParticipant2, new hc((byte) 0), new lhc() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                switch (r5) {
                                    case 0:
                                        TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        ov1 ov1Var22 = ov1Var2;
                                        TLRPC.ChannelParticipant[] channelParticipantArr22 = channelParticipantArr2;
                                        if (tL_channels_channelParticipant != null) {
                                            ov1Var22.getMessagesController().j4(tL_channels_channelParticipant.users, false);
                                            ov1Var22.getMessagesController().c4(tL_channels_channelParticipant.chats, false);
                                            channelParticipantArr22[0] = tL_channels_channelParticipant.participant;
                                        } else {
                                            ov1Var22.getClass();
                                        }
                                        int i = ov1Var22.g4;
                                        jc jcVar = new jc((byte) 10);
                                        new sf3(ov1Var22, ov1Var22.e, arrayList3, arrayList4, channelParticipantArr22, ov1Var22.d7, (int) ov1Var22.c(), i, true, jcVar).show();
                                        return;
                                    default:
                                        TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant2 = (TLRPC.TL_channels_channelParticipant) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        ov1 ov1Var3 = ov1Var2;
                                        TLRPC.ChannelParticipant[] channelParticipantArr3 = channelParticipantArr2;
                                        if (tL_channels_channelParticipant2 != null) {
                                            ov1Var3.getMessagesController().j4(tL_channels_channelParticipant2.users, false);
                                            ov1Var3.getMessagesController().c4(tL_channels_channelParticipant2.chats, false);
                                            channelParticipantArr3[0] = tL_channels_channelParticipant2.participant;
                                        }
                                        int i2 = ov1Var3.g4;
                                        jc jcVar2 = new jc((byte) 10);
                                        new sf3(ov1Var3, ov1Var3.e, arrayList3, arrayList4, channelParticipantArr3, ov1Var3.d7, (int) ov1Var3.c(), i2, true, jcVar2).show();
                                        return;
                                }
                            }
                        });
                        ov1Var2.L5(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
