package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
public final class yja implements dyc {
    public final byte a;
    public final cka b;

    public yja(cka ckaVar, byte b) {
        this.a = b;
        this.b = ckaVar;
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
                suc sucVar = (suc) obj2;
                cka ckaVar = this.b;
                kq7 kq7Var = ckaVar.Y1;
                sucVar.J = true;
                int M = cn.M(64.0f);
                arrayList.add(htc.F(cn.M(64.0f)));
                if (ckaVar.T1 || ckaVar.b2) {
                    M += ckaVar.U0(true, arrayList, xo6.M0(2131753859, null), ckaVar.V1, false, false, -1);
                }
                if (!ckaVar.T1) {
                    if (TextUtils.isEmpty(ckaVar.k2) && !ckaVar.b2) {
                        sucVar.V();
                        htc c = htc.c(1, 2131232041, xo6.M0(2131744056, null));
                        c.r = true;
                        arrayList.add(c);
                        sucVar.U();
                        M += cn.M(50.0f);
                    }
                    if (!ckaVar.b2 && kq7Var != null) {
                        M += ckaVar.U0(true, arrayList, xo6.M0(2131753858, null), kq7Var.c, kq7Var.f, !kq7Var.e, 2);
                    }
                    String M0 = xo6.M0(2131753861, null);
                    ArrayList arrayList2 = ckaVar.W1;
                    if (!ckaVar.o2 && !ckaVar.n2) {
                        z = false;
                    } else {
                        z = true;
                    }
                    int U0 = M + ckaVar.U0(false, arrayList, M0, arrayList2, z, ckaVar.m2, 3);
                    String M02 = xo6.M0(2131753860, null);
                    ArrayList arrayList3 = ckaVar.X1;
                    if (!ckaVar.v2 && !ckaVar.u2) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    M = U0 + ckaVar.U0(false, arrayList, M02, arrayList3, z2, ckaVar.t2, 4);
                }
                int size = arrayList.size();
                if (!ckaVar.T1 && TextUtils.isEmpty(ckaVar.k2) && !ckaVar.b2) {
                    i = 2;
                } else {
                    i = 1;
                }
                if (size <= i) {
                    if (TextUtils.isEmpty(ckaVar.k2)) {
                        arrayList.add(i52.i(xo6.M0(2131747810, null), xo6.M0(2131747809, null)));
                    } else {
                        String M03 = xo6.M0(2131747809, null);
                        if (ckaVar.k2.length() >= 3) {
                            i2 = 2131747807;
                        } else {
                            i2 = 2131747808;
                        }
                        arrayList.add(i52.i(cn.W2(xo6.a0(null, null, i2, ckaVar.k2)), M03));
                    }
                }
                arrayList.add(htc.E(null));
                arrayList.add(htc.F(Math.max(0, cn.M(24.0f) + (((cn.q.y - (cn.M(12.0f) + M)) - cn.m) - a.getCurrentActionBarHeight()))));
                return;
            default:
                TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                cka ckaVar2 = this.b;
                ArrayList arrayList4 = ckaVar2.X1;
                ckaVar2.u2 = false;
                ckaVar2.v2 = false;
                if (messages_botresults != null) {
                    pq7.v1(ckaVar2.a).o4(messages_botresults.users, false);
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
                                int i4 = ckaVar2.B2;
                                ckaVar2.B2 = i4 - 1;
                                tL_message.id = i4;
                                tL_message.peer_id = new TLRPC.TL_peerUser();
                                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                tL_message.from_id = tL_peerUser;
                                TLRPC.Peer peer = tL_message.peer_id;
                                long e = hwc.h(ckaVar2.a).e();
                                tL_peerUser.user_id = e;
                                peer.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = tL_botInlineMediaResult.document;
                                tL_message.flags |= 768;
                                arrayList4.add(new fi7(ckaVar2.a, tL_message, false, true));
                            }
                        }
                    }
                    ckaVar2.s2 = messages_botresults.next_offset;
                    if (!arrayList4.isEmpty() && !TextUtils.isEmpty(ckaVar2.s2)) {
                        z3 = true;
                    }
                    ckaVar2.t2 = z3;
                    ckaVar2.i2.O(true);
                    return;
                }
                ckaVar2.i2.O(true);
                return;
        }
    }
}
