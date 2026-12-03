package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
public final class y6a implements iic {
    public final byte a;
    public final b7a b;

    public y6a(b7a b7aVar, byte b) {
        this.a = b;
        this.b = b7aVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        int i;
        int i2;
        boolean z;
        boolean z2;
        boolean z3 = false;
        switch (this.a) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                kfc kfcVar = (kfc) obj2;
                b7a b7aVar = this.b;
                tg7 tg7Var = b7aVar.V1;
                kfcVar.G = true;
                int M = ol.M(64.0f);
                arrayList.add(bec.E(ol.M(64.0f)));
                if (b7aVar.Q1 || b7aVar.Y1) {
                    M += b7aVar.T0(true, arrayList, of6.M0(2131753890, null), b7aVar.S1, false, false, -1);
                }
                if (!b7aVar.Q1) {
                    if (TextUtils.isEmpty(b7aVar.h2) && !b7aVar.Y1) {
                        kfcVar.V();
                        bec c = bec.c(1, 2131232034, of6.M0(2131744249, null));
                        c.r = true;
                        arrayList.add(c);
                        kfcVar.U();
                        M += ol.M(50.0f);
                    }
                    if (!b7aVar.Y1 && tg7Var != null) {
                        M += b7aVar.T0(true, arrayList, of6.M0(2131753889, null), tg7Var.c, tg7Var.f, !tg7Var.e, 2);
                    }
                    String M0 = of6.M0(2131753892, null);
                    ArrayList arrayList2 = b7aVar.T1;
                    if (!b7aVar.l2 && !b7aVar.k2) {
                        z = false;
                    } else {
                        z = true;
                    }
                    int T0 = M + b7aVar.T0(false, arrayList, M0, arrayList2, z, b7aVar.j2, 3);
                    String M02 = of6.M0(2131753891, null);
                    ArrayList arrayList3 = b7aVar.U1;
                    if (!b7aVar.s2 && !b7aVar.r2) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    M = T0 + b7aVar.T0(false, arrayList, M02, arrayList3, z2, b7aVar.q2, 4);
                }
                int size = arrayList.size();
                if (!b7aVar.Q1 && TextUtils.isEmpty(b7aVar.h2) && !b7aVar.Y1) {
                    i = 2;
                } else {
                    i = 1;
                }
                if (size <= i) {
                    if (TextUtils.isEmpty(b7aVar.h2)) {
                        arrayList.add(e32.i(of6.M0(2131747962, null), of6.M0(2131747961, null)));
                    } else {
                        String M03 = of6.M0(2131747961, null);
                        if (b7aVar.h2.length() >= 3) {
                            i2 = 2131747959;
                        } else {
                            i2 = 2131747960;
                        }
                        arrayList.add(e32.i(ol.T2(of6.a0(null, null, i2, b7aVar.h2)), M03));
                    }
                }
                arrayList.add(bec.D(null));
                arrayList.add(bec.E(Math.max(0, ol.M(24.0f) + (((ol.q.y - (ol.M(12.0f) + M)) - ol.m) - a.getCurrentActionBarHeight()))));
                return;
            default:
                TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                b7a b7aVar2 = this.b;
                ArrayList arrayList4 = b7aVar2.U1;
                b7aVar2.r2 = false;
                b7aVar2.s2 = false;
                if (messages_botresults != null) {
                    yg7.s1(b7aVar2.a).i4(messages_botresults.users, false);
                    ArrayList<TLRPC.BotInlineResult> arrayList5 = messages_botresults.results;
                    int size2 = arrayList5.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        TLRPC.BotInlineResult botInlineResult = arrayList5.get(i3);
                        i3++;
                        TLRPC.BotInlineResult botInlineResult2 = botInlineResult;
                        if (botInlineResult2 instanceof TLRPC.TL_botInlineMediaResult) {
                            TLRPC.TL_botInlineMediaResult tL_botInlineMediaResult = (TLRPC.TL_botInlineMediaResult) botInlineResult2;
                            if (tL_botInlineMediaResult.document != null) {
                                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                tL_message.out = true;
                                int i4 = b7aVar2.y2;
                                b7aVar2.y2 = i4 - 1;
                                tL_message.id = i4;
                                tL_message.peer_id = new TLRPC.TL_peerUser();
                                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                tL_message.from_id = tL_peerUser;
                                TLRPC.Peer peer = tL_message.peer_id;
                                long e = xgc.h(b7aVar2.a).e();
                                tL_peerUser.user_id = e;
                                peer.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = tL_botInlineMediaResult.document;
                                tL_message.flags |= 768;
                                arrayList4.add(new s87(b7aVar2.a, tL_message, false, true));
                            }
                        }
                    }
                    b7aVar2.p2 = messages_botresults.next_offset;
                    if (!arrayList4.isEmpty() && !TextUtils.isEmpty(b7aVar2.p2)) {
                        z3 = true;
                    }
                    b7aVar2.q2 = z3;
                    b7aVar2.f2.O(true);
                    return;
                }
                b7aVar2.f2.O(true);
                return;
        }
    }
}
