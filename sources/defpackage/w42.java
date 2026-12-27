package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class w42 implements jhe {
    public final byte a;
    public final d52 b;
    public final kq7 c;
    public final int d;

    public w42(d52 d52Var, kq7 kq7Var, int i, byte b) {
        this.a = b;
        this.b = d52Var;
        this.c = kq7Var;
        this.d = i;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String str;
        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio;
        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio2;
        byte b = this.a;
        boolean z = false;
        int i = this.d;
        kq7 kq7Var = this.c;
        d52 d52Var = this.b;
        switch (b) {
            case 0:
                TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                d52Var.s0 = -1;
                d52Var.B0 = false;
                if (messages_botresults != null) {
                    kq7Var.q4(messages_botresults.users, false);
                    ArrayList<TLRPC.BotInlineResult> arrayList = messages_botresults.results;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        TLRPC.BotInlineResult botInlineResult = arrayList.get(i2);
                        i2++;
                        TLRPC.BotInlineResult botInlineResult2 = botInlineResult;
                        if (botInlineResult2 instanceof TLRPC.TL_botInlineMediaResult) {
                            TLRPC.TL_botInlineMediaResult tL_botInlineMediaResult = (TLRPC.TL_botInlineMediaResult) botInlineResult2;
                            if (tL_botInlineMediaResult.document != null) {
                                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                tL_message.out = true;
                                int i3 = d52Var.A0;
                                d52Var.A0 = i3 - 1;
                                tL_message.id = i3;
                                tL_message.peer_id = new TLRPC.TL_peerUser();
                                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                tL_message.from_id = tL_peerUser;
                                TLRPC.Peer peer = tL_message.peer_id;
                                long e = mfe.h(i).e();
                                tL_peerUser.user_id = e;
                                peer.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = tL_botInlineMediaResult.document;
                                tL_message.flags |= 768;
                                ?? obj3 = new Object();
                                vh7 vh7Var = new vh7(i, tL_message, false, true);
                                obj3.e = vh7Var;
                                TLRPC.Document I0 = vh7Var.I0();
                                if (I0 != null) {
                                    int i4 = 0;
                                    while (true) {
                                        if (i4 < I0.attributes.size()) {
                                            if (I0.attributes.get(i4) instanceof TLRPC.TL_documentAttributeAudio) {
                                                tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) I0.attributes.get(i4);
                                            } else {
                                                i4++;
                                            }
                                        } else {
                                            tL_documentAttributeAudio = null;
                                        }
                                    }
                                    if (tL_documentAttributeAudio != null) {
                                        obj3.a = tL_documentAttributeAudio.performer;
                                        obj3.b = tL_documentAttributeAudio.title;
                                        obj3.c = (int) tL_documentAttributeAudio.duration;
                                        d52Var.e0.add(obj3);
                                    }
                                }
                            }
                        }
                    }
                    d52Var.z0 = messages_botresults.next_offset;
                    d52Var.v0 = !TextUtils.isEmpty(str);
                    d52Var.h0();
                    return;
                }
                return;
            default:
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                ArrayList arrayList2 = d52Var.d0;
                d52Var.m0 = -1;
                d52Var.o0 = false;
                if (messages_messages != null) {
                    kq7Var.q4(messages_messages.users, false);
                    kq7Var.j4(messages_messages.chats, false);
                    ArrayList<TLRPC.Message> arrayList3 = messages_messages.messages;
                    int size2 = arrayList3.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        TLRPC.Message message = arrayList3.get(i5);
                        i5++;
                        ?? obj4 = new Object();
                        vh7 vh7Var2 = new vh7(i, message, false, true);
                        obj4.e = vh7Var2;
                        TLRPC.Document I02 = vh7Var2.I0();
                        if (I02 != null) {
                            int i6 = 0;
                            while (true) {
                                if (i6 < I02.attributes.size()) {
                                    if (I02.attributes.get(i6) instanceof TLRPC.TL_documentAttributeAudio) {
                                        tL_documentAttributeAudio2 = (TLRPC.TL_documentAttributeAudio) I02.attributes.get(i6);
                                    } else {
                                        i6++;
                                    }
                                } else {
                                    tL_documentAttributeAudio2 = null;
                                }
                            }
                            if (tL_documentAttributeAudio2 != null) {
                                obj4.a = tL_documentAttributeAudio2.performer;
                                obj4.b = tL_documentAttributeAudio2.title;
                                obj4.c = (int) tL_documentAttributeAudio2.duration;
                                arrayList2.add(obj4);
                            }
                        }
                    }
                    int i7 = messages_messages.next_rate;
                    d52Var.q0 = i7;
                    if (i7 != 0 || (messages_messages.count > 0 && arrayList2.size() < messages_messages.count)) {
                        z = true;
                    }
                    d52Var.r0 = z;
                    d52Var.h0();
                    return;
                }
                return;
        }
    }
}
