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
                hm.c3(new zc7((jk1) obj2, tL_error, tLObject, (TwoStepVerificationActivity) obj, this.b, (byte) 6));
                return;
            case 1:
                hm.c3(new lh((be2) obj2, this.b, tLObject, (TL_phone.getGroupParticipants) obj, (byte) 12));
                return;
            case 2:
                hm.c3(new zc7((lk3) obj2, tL_error, tLObject, (String) obj, this.b, (byte) 8));
                return;
            case 3:
                hm.c3(new lh((mx3) obj2, tLObject, (String) obj, this.b, (byte) 16));
                return;
            case 4:
                hm.c3(new lh((db5) obj2, tLObject, (TLRPC.ChatFull) obj, this.b, (byte) 20));
                return;
            case 5:
                cm6 cm6Var = (cm6) obj2;
                TLRPC.TL_chatInviteExported tL_chatInviteExported2 = (TLRPC.TL_chatInviteExported) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_exportedChatInvites tL_messages_exportedChatInvites = (TLRPC.TL_messages_exportedChatInvites) tLObject;
                    if (tL_messages_exportedChatInvites.invites.size() > 0 && tL_chatInviteExported2 != null) {
                        while (i < tL_messages_exportedChatInvites.invites.size()) {
                            if (((TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvites.invites.get(i)).link.equals(tL_chatInviteExported2.link)) {
                                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvites.invites.remove(i);
                                hm.c3(new rl6(cm6Var, tL_chatInviteExported, tL_error, tLObject, this.b, (byte) 0));
                                return;
                            }
                            i++;
                        }
                    }
                }
                tL_chatInviteExported = null;
                hm.c3(new rl6(cm6Var, tL_chatInviteExported, tL_error, tLObject, this.b, (byte) 0));
                return;
            case 6:
                hm.c3(new lh((iu6) obj2, tL_error, tLObject, (String) obj, this.b));
                return;
            case 7:
                hm.c3(new lh((iu6) obj2, tLObject, (SharedPreferences) obj, this.b, (byte) 27));
                return;
            case 8:
                ye7 ye7Var = (ye7) obj2;
                ye7Var.getClass();
                hm.c3(new lh(ye7Var, tLObject, this.b, (TLRPC.TL_contacts_getBlocked) obj, (byte) 29));
                return;
            case 9:
                hm.c3(new pd7((ce7) obj2, (int[]) obj, tLObject, this.b, (byte) 1));
                return;
            case 10:
                hm.c3(new zc7((p) obj2, tL_error, this.b, tLObject, (String) obj, (byte) 16));
                return;
            case 11:
                ky9 ky9Var = (ky9) obj2;
                String str = (String) obj;
                zj6 zj6Var = ky9Var.h;
                ArrayList arrayList = ky9Var.g;
                int i2 = ky9Var.m;
                if (tL_error == null) {
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject;
                    ky9Var.n = str.toLowerCase();
                    ye7.t1(i2).k4(tL_channels_channelParticipants.users, false);
                    ye7.t1(i2).d4(tL_channels_channelParticipants.chats, false);
                    arrayList.clear();
                    zj6Var.b();
                    arrayList.addAll(tL_channels_channelParticipants.participants);
                    long e = aec.h(i2).e();
                    int size = tL_channels_channelParticipants.participants.size();
                    while (i < size) {
                        TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipants.participants.get(i);
                        long B1 = s67.B1(channelParticipant.peer);
                        if (!this.b && B1 == e) {
                            arrayList.remove(channelParticipant);
                        } else {
                            zj6Var.k(B1, channelParticipant);
                        }
                        i++;
                    }
                    return;
                }
                return;
            case 12:
                hm.c3(new pd7((vza) obj2, (int[]) obj, tLObject, this.b, (byte) 14));
                return;
            default:
                hm.c3(new pd7((e7b) obj2, tLObject, this.b, (ie) obj, (byte) 15));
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
