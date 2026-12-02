package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;
public final class wj1 implements RequestDelegate {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public wj1(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        byte b = this.a;
        int i = 0;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ol.d3(new ze7((jk1) obj2, tL_error, tLObject, (TwoStepVerificationActivity) obj, this.b, (byte) 6));
                return;
            case 1:
                ol.d3(new sg((le2) obj2, this.b, tLObject, (TL_phone.getGroupParticipants) obj, (byte) 12));
                return;
            case 2:
                ol.d3(new ze7((cl3) obj2, tL_error, tLObject, (String) obj, this.b, (byte) 8));
                return;
            case 3:
                ol.d3(new sg((jy3) obj2, tLObject, (String) obj, this.b, (byte) 16));
                return;
            case 4:
                ol.d3(new sg((ed5) obj2, tLObject, (TLRPC.ChatFull) obj, this.b, (byte) 20));
                return;
            case 5:
                co6 co6Var = (co6) obj2;
                TLRPC.TL_chatInviteExported tL_chatInviteExported2 = (TLRPC.TL_chatInviteExported) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_exportedChatInvites tL_messages_exportedChatInvites = (TLRPC.TL_messages_exportedChatInvites) tLObject;
                    if (tL_messages_exportedChatInvites.invites.size() > 0 && tL_chatInviteExported2 != null) {
                        while (i < tL_messages_exportedChatInvites.invites.size()) {
                            if (((TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvites.invites.get(i)).link.equals(tL_chatInviteExported2.link)) {
                                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvites.invites.remove(i);
                                ol.d3(new rn6(co6Var, tL_chatInviteExported, tL_error, tLObject, this.b, (byte) 0));
                                return;
                            }
                            i++;
                        }
                    }
                }
                tL_chatInviteExported = null;
                ol.d3(new rn6(co6Var, tL_chatInviteExported, tL_error, tLObject, this.b, (byte) 0));
                return;
            case 6:
                ol.d3(new sg((hw6) obj2, tL_error, tLObject, (String) obj, this.b));
                return;
            case 7:
                ol.d3(new sg((hw6) obj2, tLObject, (SharedPreferences) obj, this.b, (byte) 27));
                return;
            case 8:
                zg7 zg7Var = (zg7) obj2;
                zg7Var.getClass();
                ol.d3(new sg(zg7Var, tLObject, this.b, (TLRPC.TL_contacts_getBlocked) obj, (byte) 29));
                return;
            case 9:
                ol.d3(new qf7((dg7) obj2, (int[]) obj, tLObject, this.b, (byte) 1));
                return;
            case 10:
                gr7 gr7Var = (gr7) obj2;
                gr7Var.getClass();
                ol.d3(new qf7(gr7Var, tLObject, (qn1) obj, this.b, (byte) 3));
                return;
            case 11:
                ol.d3(new ze7((p) obj2, tL_error, this.b, tLObject, (String) obj, (byte) 16));
                return;
            case 12:
                c1a c1aVar = (c1a) obj2;
                String str = (String) obj;
                am6 am6Var = c1aVar.h;
                ArrayList arrayList = c1aVar.g;
                int i2 = c1aVar.m;
                if (tL_error == null) {
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject;
                    c1aVar.n = str.toLowerCase();
                    zg7.s1(i2).i4(tL_channels_channelParticipants.users, false);
                    zg7.s1(i2).b4(tL_channels_channelParticipants.chats, false);
                    arrayList.clear();
                    am6Var.b();
                    arrayList.addAll(tL_channels_channelParticipants.participants);
                    long e = ygc.h(i2).e();
                    int size = tL_channels_channelParticipants.participants.size();
                    while (i < size) {
                        TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipants.participants.get(i);
                        long B1 = t87.B1(channelParticipant.peer);
                        if (!this.b && B1 == e) {
                            arrayList.remove(channelParticipant);
                        } else {
                            am6Var.k(B1, channelParticipant);
                        }
                        i++;
                    }
                    return;
                }
                return;
            case 13:
                ol.d3(new qf7((t2b) obj2, (int[]) obj, tLObject, this.b, (byte) 15));
                return;
            default:
                ol.d3(new qf7((cab) obj2, tLObject, this.b, (pd) obj, (byte) 16));
                return;
        }
    }

    public wj1(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
