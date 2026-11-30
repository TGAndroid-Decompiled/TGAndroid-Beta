package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;
public final class xi1 implements RequestDelegate {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public xi1(Object obj, Object obj2, boolean z, byte b) {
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
                hl.d3(new fd7((kj1) obj2, tL_error, tLObject, (TwoStepVerificationActivity) obj, this.b, (byte) 6));
                return;
            case 1:
                hl.d3(new lg((ed2) obj2, this.b, tLObject, (TL_phone.getGroupParticipants) obj, (byte) 12));
                return;
            case 2:
                hl.d3(new fd7((qj3) obj2, tL_error, tLObject, (String) obj, this.b, (byte) 8));
                return;
            case 3:
                hl.d3(new lg((rw3) obj2, tLObject, (String) obj, this.b, (byte) 16));
                return;
            case 4:
                hl.d3(new lg((lb5) obj2, tLObject, (TLRPC.ChatFull) obj, this.b, (byte) 20));
                return;
            case 5:
                lm6 lm6Var = (lm6) obj2;
                TLRPC.TL_chatInviteExported tL_chatInviteExported2 = (TLRPC.TL_chatInviteExported) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_exportedChatInvites tL_messages_exportedChatInvites = (TLRPC.TL_messages_exportedChatInvites) tLObject;
                    if (tL_messages_exportedChatInvites.invites.size() > 0 && tL_chatInviteExported2 != null) {
                        while (i < tL_messages_exportedChatInvites.invites.size()) {
                            if (((TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvites.invites.get(i)).link.equals(tL_chatInviteExported2.link)) {
                                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvites.invites.remove(i);
                                hl.d3(new am6(lm6Var, tL_chatInviteExported, tL_error, tLObject, this.b, (byte) 0));
                                return;
                            }
                            i++;
                        }
                    }
                }
                tL_chatInviteExported = null;
                hl.d3(new am6(lm6Var, tL_chatInviteExported, tL_error, tLObject, this.b, (byte) 0));
                return;
            case 6:
                hl.d3(new lg((qu6) obj2, tL_error, tLObject, (String) obj, this.b));
                return;
            case 7:
                hl.d3(new lg((qu6) obj2, tLObject, (SharedPreferences) obj, this.b, (byte) 27));
                return;
            case 8:
                ef7 ef7Var = (ef7) obj2;
                ef7Var.getClass();
                hl.d3(new lg(ef7Var, tLObject, this.b, (TLRPC.TL_contacts_getBlocked) obj, (byte) 29));
                return;
            case 9:
                hl.d3(new vd7((ie7) obj2, (int[]) obj, tLObject, this.b, (byte) 1));
                return;
            case 10:
                np7 np7Var = (np7) obj2;
                np7Var.getClass();
                hl.d3(new vd7(np7Var, tLObject, (rm1) obj, this.b, (byte) 3));
                return;
            case 11:
                hl.d3(new fd7((p) obj2, tL_error, this.b, tLObject, (String) obj, (byte) 16));
                return;
            case 12:
                jz9 jz9Var = (jz9) obj2;
                String str = (String) obj;
                ik6 ik6Var = jz9Var.h;
                ArrayList arrayList = jz9Var.g;
                int i2 = jz9Var.m;
                if (tL_error == null) {
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject;
                    jz9Var.n = str.toLowerCase();
                    ef7.s1(i2).j4(tL_channels_channelParticipants.users, false);
                    ef7.s1(i2).c4(tL_channels_channelParticipants.chats, false);
                    arrayList.clear();
                    ik6Var.b();
                    arrayList.addAll(tL_channels_channelParticipants.participants);
                    long e = wec.h(i2).e();
                    int size = tL_channels_channelParticipants.participants.size();
                    while (i < size) {
                        TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipants.participants.get(i);
                        long B1 = a77.B1(channelParticipant.peer);
                        if (!this.b && B1 == e) {
                            arrayList.remove(channelParticipant);
                        } else {
                            ik6Var.k(B1, channelParticipant);
                        }
                        i++;
                    }
                    return;
                }
                return;
            case 13:
                hl.d3(new vd7((v0b) obj2, (int[]) obj, tLObject, this.b, (byte) 15));
                return;
            default:
                hl.d3(new vd7((e8b) obj2, tLObject, this.b, (id) obj, (byte) 16));
                return;
        }
    }

    public xi1(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
