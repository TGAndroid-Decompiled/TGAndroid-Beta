package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
public final class z3a implements zec {
    public final byte a;
    public final c4a b;

    public z3a(c4a c4aVar, byte b) {
        this.a = b;
        this.b = c4aVar;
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
                ccc cccVar = (ccc) obj2;
                c4a c4aVar = this.b;
                xd7 xd7Var = c4aVar.Z1;
                cccVar.G = true;
                int M = gl.M(64.0f);
                arrayList.add(tac.D(gl.M(64.0f)));
                if (c4aVar.U1 || c4aVar.c2) {
                    M += c4aVar.Z0(true, arrayList, sc6.M0(2131753890, null), c4aVar.W1, false, false, -1);
                }
                if (!c4aVar.U1) {
                    if (TextUtils.isEmpty(c4aVar.l2) && !c4aVar.c2) {
                        cccVar.V();
                        tac c = tac.c(1, 2131232034, sc6.M0(2131744255, null));
                        c.r = true;
                        arrayList.add(c);
                        cccVar.U();
                        M += gl.M(50.0f);
                    }
                    if (!c4aVar.c2 && xd7Var != null) {
                        M += c4aVar.Z0(true, arrayList, sc6.M0(2131753889, null), xd7Var.c, xd7Var.f, !xd7Var.e, 2);
                    }
                    String M0 = sc6.M0(2131753892, null);
                    ArrayList arrayList2 = c4aVar.X1;
                    if (!c4aVar.p2 && !c4aVar.o2) {
                        z = false;
                    } else {
                        z = true;
                    }
                    int Z0 = M + c4aVar.Z0(false, arrayList, M0, arrayList2, z, c4aVar.n2, 3);
                    String M02 = sc6.M0(2131753891, null);
                    ArrayList arrayList3 = c4aVar.Y1;
                    if (!c4aVar.w2 && !c4aVar.v2) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    M = Z0 + c4aVar.Z0(false, arrayList, M02, arrayList3, z2, c4aVar.u2, 4);
                }
                int size = arrayList.size();
                if (!c4aVar.U1 && TextUtils.isEmpty(c4aVar.l2) && !c4aVar.c2) {
                    i = 2;
                } else {
                    i = 1;
                }
                if (size <= i) {
                    if (TextUtils.isEmpty(c4aVar.l2)) {
                        arrayList.add(a22.i(sc6.M0(2131747967, null), sc6.M0(2131747966, null)));
                    } else {
                        String M03 = sc6.M0(2131747966, null);
                        if (c4aVar.l2.length() >= 3) {
                            i2 = 2131747964;
                        } else {
                            i2 = 2131747965;
                        }
                        arrayList.add(a22.i(gl.T2(sc6.a0(null, null, i2, c4aVar.l2)), M03));
                    }
                }
                arrayList.add(tac.C(null));
                arrayList.add(tac.D(Math.max(0, gl.M(24.0f) + (((gl.q.y - (gl.M(12.0f) + M)) - gl.m) - a.getCurrentActionBarHeight()))));
                return;
            default:
                TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                c4a c4aVar2 = this.b;
                ArrayList arrayList4 = c4aVar2.Y1;
                c4aVar2.v2 = false;
                c4aVar2.w2 = false;
                if (messages_botresults != null) {
                    ce7.s1(c4aVar2.a).j4(messages_botresults.users, false);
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
                                int i4 = c4aVar2.C2;
                                c4aVar2.C2 = i4 - 1;
                                tL_message.id = i4;
                                tL_message.peer_id = new TLRPC.TL_peerUser();
                                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                tL_message.from_id = tL_peerUser;
                                TLRPC.Peer peer = tL_message.peer_id;
                                long e = pdc.h(c4aVar2.a).e();
                                tL_peerUser.user_id = e;
                                peer.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = tL_botInlineMediaResult.document;
                                tL_message.flags |= 768;
                                arrayList4.add(new y57(c4aVar2.a, tL_message, false, true));
                            }
                        }
                    }
                    c4aVar2.t2 = messages_botresults.next_offset;
                    if (!arrayList4.isEmpty() && !TextUtils.isEmpty(c4aVar2.t2)) {
                        z3 = true;
                    }
                    c4aVar2.u2 = z3;
                    c4aVar2.j2.O(true);
                    return;
                }
                c4aVar2.j2.O(true);
                return;
        }
    }
}
