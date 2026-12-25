package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
public final class yia implements vwc {
    public final byte a;
    public final cja b;

    public yia(cja cjaVar, byte b) {
        this.a = b;
        this.b = cjaVar;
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
                jtc jtcVar = (jtc) obj2;
                cja cjaVar = this.b;
                xp7 xp7Var = cjaVar.Y1;
                jtcVar.J = true;
                int M = cn.M(64.0f);
                arrayList.add(yrc.F(cn.M(64.0f)));
                if (cjaVar.T1 || cjaVar.b2) {
                    M += cjaVar.U0(true, arrayList, uo6.M0(2131753859, null), cjaVar.V1, false, false, -1);
                }
                if (!cjaVar.T1) {
                    if (TextUtils.isEmpty(cjaVar.k2) && !cjaVar.b2) {
                        jtcVar.V();
                        yrc c = yrc.c(1, 2131232041, uo6.M0(2131744059, null));
                        c.r = true;
                        arrayList.add(c);
                        jtcVar.U();
                        M += cn.M(50.0f);
                    }
                    if (!cjaVar.b2 && xp7Var != null) {
                        M += cjaVar.U0(true, arrayList, uo6.M0(2131753858, null), xp7Var.c, xp7Var.f, !xp7Var.e, 2);
                    }
                    String M0 = uo6.M0(2131753861, null);
                    ArrayList arrayList2 = cjaVar.W1;
                    if (!cjaVar.o2 && !cjaVar.n2) {
                        z = false;
                    } else {
                        z = true;
                    }
                    int U0 = M + cjaVar.U0(false, arrayList, M0, arrayList2, z, cjaVar.m2, 3);
                    String M02 = uo6.M0(2131753860, null);
                    ArrayList arrayList3 = cjaVar.X1;
                    if (!cjaVar.v2 && !cjaVar.u2) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    M = U0 + cjaVar.U0(false, arrayList, M02, arrayList3, z2, cjaVar.t2, 4);
                }
                int size = arrayList.size();
                if (!cjaVar.T1 && TextUtils.isEmpty(cjaVar.k2) && !cjaVar.b2) {
                    i = 2;
                } else {
                    i = 1;
                }
                if (size <= i) {
                    if (TextUtils.isEmpty(cjaVar.k2)) {
                        arrayList.add(g52.i(uo6.M0(2131747813, null), uo6.M0(2131747812, null)));
                    } else {
                        String M03 = uo6.M0(2131747812, null);
                        if (cjaVar.k2.length() >= 3) {
                            i2 = 2131747810;
                        } else {
                            i2 = 2131747811;
                        }
                        arrayList.add(g52.i(cn.W2(uo6.a0(null, null, i2, cjaVar.k2)), M03));
                    }
                }
                arrayList.add(yrc.E(null));
                arrayList.add(yrc.F(Math.max(0, cn.M(24.0f) + (((cn.q.y - (cn.M(12.0f) + M)) - cn.m) - a.getCurrentActionBarHeight()))));
                return;
            default:
                TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                cja cjaVar2 = this.b;
                ArrayList arrayList4 = cjaVar2.X1;
                cjaVar2.u2 = false;
                cjaVar2.v2 = false;
                if (messages_botresults != null) {
                    cq7.w1(cjaVar2.a).p4(messages_botresults.users, false);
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
                                int i4 = cjaVar2.B2;
                                cjaVar2.B2 = i4 - 1;
                                tL_message.id = i4;
                                tL_message.peer_id = new TLRPC.TL_peerUser();
                                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                tL_message.from_id = tL_peerUser;
                                TLRPC.Peer peer = tL_message.peer_id;
                                long e = yuc.h(cjaVar2.a).e();
                                tL_peerUser.user_id = e;
                                peer.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = tL_botInlineMediaResult.document;
                                tL_message.flags |= 768;
                                arrayList4.add(new qh7(cjaVar2.a, tL_message, false, true));
                            }
                        }
                    }
                    cjaVar2.s2 = messages_botresults.next_offset;
                    if (!arrayList4.isEmpty() && !TextUtils.isEmpty(cjaVar2.s2)) {
                        z3 = true;
                    }
                    cjaVar2.t2 = z3;
                    cjaVar2.i2.O(true);
                    return;
                }
                cjaVar2.i2.O(true);
                return;
        }
    }
}
