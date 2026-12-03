package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
public final class z6a implements jic {
    public final byte a;
    public final c7a b;

    public z6a(c7a c7aVar, byte b) {
        this.a = b;
        this.b = c7aVar;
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
                lfc lfcVar = (lfc) obj2;
                c7a c7aVar = this.b;
                vg7 vg7Var = c7aVar.V1;
                lfcVar.G = true;
                int M = pl.M(64.0f);
                arrayList.add(cec.E(pl.M(64.0f)));
                if (c7aVar.Q1 || c7aVar.Y1) {
                    M += c7aVar.T0(true, arrayList, qf6.M0(2131753890, null), c7aVar.S1, false, false, -1);
                }
                if (!c7aVar.Q1) {
                    if (TextUtils.isEmpty(c7aVar.h2) && !c7aVar.Y1) {
                        lfcVar.V();
                        cec c = cec.c(1, 2131232034, qf6.M0(2131744246, null));
                        c.r = true;
                        arrayList.add(c);
                        lfcVar.U();
                        M += pl.M(50.0f);
                    }
                    if (!c7aVar.Y1 && vg7Var != null) {
                        M += c7aVar.T0(true, arrayList, qf6.M0(2131753889, null), vg7Var.c, vg7Var.f, !vg7Var.e, 2);
                    }
                    String M0 = qf6.M0(2131753892, null);
                    ArrayList arrayList2 = c7aVar.T1;
                    if (!c7aVar.l2 && !c7aVar.k2) {
                        z = false;
                    } else {
                        z = true;
                    }
                    int T0 = M + c7aVar.T0(false, arrayList, M0, arrayList2, z, c7aVar.j2, 3);
                    String M02 = qf6.M0(2131753891, null);
                    ArrayList arrayList3 = c7aVar.U1;
                    if (!c7aVar.s2 && !c7aVar.r2) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    M = T0 + c7aVar.T0(false, arrayList, M02, arrayList3, z2, c7aVar.q2, 4);
                }
                int size = arrayList.size();
                if (!c7aVar.Q1 && TextUtils.isEmpty(c7aVar.h2) && !c7aVar.Y1) {
                    i = 2;
                } else {
                    i = 1;
                }
                if (size <= i) {
                    if (TextUtils.isEmpty(c7aVar.h2)) {
                        arrayList.add(f32.i(qf6.M0(2131747962, null), qf6.M0(2131747961, null)));
                    } else {
                        String M03 = qf6.M0(2131747961, null);
                        if (c7aVar.h2.length() >= 3) {
                            i2 = 2131747959;
                        } else {
                            i2 = 2131747960;
                        }
                        arrayList.add(f32.i(pl.U2(qf6.a0(null, null, i2, c7aVar.h2)), M03));
                    }
                }
                arrayList.add(cec.D(null));
                arrayList.add(cec.E(Math.max(0, pl.M(24.0f) + (((pl.q.y - (pl.M(12.0f) + M)) - pl.m) - a.getCurrentActionBarHeight()))));
                return;
            default:
                TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                c7a c7aVar2 = this.b;
                ArrayList arrayList4 = c7aVar2.U1;
                c7aVar2.r2 = false;
                c7aVar2.s2 = false;
                if (messages_botresults != null) {
                    ah7.s1(c7aVar2.a).k4(messages_botresults.users, false);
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
                                int i4 = c7aVar2.y2;
                                c7aVar2.y2 = i4 - 1;
                                tL_message.id = i4;
                                tL_message.peer_id = new TLRPC.TL_peerUser();
                                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                tL_message.from_id = tL_peerUser;
                                TLRPC.Peer peer = tL_message.peer_id;
                                long e = ygc.h(c7aVar2.a).e();
                                tL_peerUser.user_id = e;
                                peer.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = tL_botInlineMediaResult.document;
                                tL_message.flags |= 768;
                                arrayList4.add(new u87(c7aVar2.a, tL_message, false, true));
                            }
                        }
                    }
                    c7aVar2.p2 = messages_botresults.next_offset;
                    if (!arrayList4.isEmpty() && !TextUtils.isEmpty(c7aVar2.p2)) {
                        z3 = true;
                    }
                    c7aVar2.q2 = z3;
                    c7aVar2.f2.O(true);
                    return;
                }
                c7aVar2.f2.O(true);
                return;
        }
    }
}
