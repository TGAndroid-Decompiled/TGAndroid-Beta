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
                pl.e3(new kf7((jk1) obj2, tL_error, tLObject, (TwoStepVerificationActivity) obj, this.b, (byte) 6));
                return;
            case 1:
                pl.e3(new tg((le2) obj2, this.b, tLObject, (TL_phone.getGroupParticipants) obj, (byte) 12));
                return;
            case 2:
                pl.e3(new kf7((cl3) obj2, tL_error, tLObject, (String) obj, this.b, (byte) 8));
                return;
            case 3:
                pl.e3(new tg((ly3) obj2, tLObject, (String) obj, this.b, (byte) 16));
                return;
            case 4:
                pl.e3(new tg((nd5) obj2, tLObject, (TLRPC.ChatFull) obj, this.b, (byte) 20));
                return;
            case 5:
                no6 no6Var = (no6) obj2;
                TLRPC.TL_chatInviteExported tL_chatInviteExported2 = (TLRPC.TL_chatInviteExported) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_exportedChatInvites tL_messages_exportedChatInvites = (TLRPC.TL_messages_exportedChatInvites) tLObject;
                    if (tL_messages_exportedChatInvites.invites.size() > 0 && tL_chatInviteExported2 != null) {
                        while (i < tL_messages_exportedChatInvites.invites.size()) {
                            if (((TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvites.invites.get(i)).link.equals(tL_chatInviteExported2.link)) {
                                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvites.invites.remove(i);
                                pl.e3(new co6(no6Var, tL_chatInviteExported, tL_error, tLObject, this.b, (byte) 0));
                                return;
                            }
                            i++;
                        }
                    }
                }
                tL_chatInviteExported = null;
                pl.e3(new co6(no6Var, tL_chatInviteExported, tL_error, tLObject, this.b, (byte) 0));
                return;
            case 6:
                pl.e3(new tg((sw6) obj2, tL_error, tLObject, (String) obj, this.b));
                return;
            case 7:
                pl.e3(new tg((sw6) obj2, tLObject, (SharedPreferences) obj, this.b, (byte) 27));
                return;
            case 8:
                kh7 kh7Var = (kh7) obj2;
                kh7Var.getClass();
                pl.e3(new tg(kh7Var, tLObject, this.b, (TLRPC.TL_contacts_getBlocked) obj, (byte) 29));
                return;
            case 9:
                pl.e3(new ag7((og7) obj2, (int[]) obj, tLObject, this.b, (byte) 1));
                return;
            case 10:
                pl.e3(new ag7((sr7) obj2, (String) obj, tLObject, this.b, (byte) 3));
                return;
            case 11:
                bs7 bs7Var = (bs7) obj2;
                bs7Var.getClass();
                pl.e3(new ag7(bs7Var, tLObject, (qn1) obj, this.b, (byte) 5));
                return;
            case 12:
                pl.e3(new kf7((p) obj2, tL_error, this.b, tLObject, (String) obj, (byte) 16));
                return;
            case 13:
                j2a j2aVar = (j2a) obj2;
                String str = (String) obj;
                lm6 lm6Var = j2aVar.h;
                ArrayList arrayList = j2aVar.g;
                int i2 = j2aVar.m;
                if (tL_error == null) {
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject;
                    j2aVar.n = str.toLowerCase();
                    kh7.s1(i2).k4(tL_channels_channelParticipants.users, false);
                    kh7.s1(i2).d4(tL_channels_channelParticipants.chats, false);
                    arrayList.clear();
                    lm6Var.b();
                    arrayList.addAll(tL_channels_channelParticipants.participants);
                    long e = nic.h(i2).e();
                    int size = tL_channels_channelParticipants.participants.size();
                    while (i < size) {
                        TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipants.participants.get(i);
                        long C1 = e97.C1(channelParticipant.peer);
                        if (!this.b && C1 == e) {
                            arrayList.remove(channelParticipant);
                        } else {
                            lm6Var.k(C1, channelParticipant);
                        }
                        i++;
                    }
                    return;
                }
                return;
            case 14:
                pl.e3(new ag7((f4b) obj2, (int[]) obj, tLObject, this.b, (byte) 17));
                return;
            default:
                pl.e3(new ag7((obb) obj2, tLObject, this.b, (qd) obj, (byte) 18));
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
