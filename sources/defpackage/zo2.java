package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
public final class zo2 implements kfc {
    public final byte a;
    public final dp2 b;

    public zo2(dp2 dp2Var, byte b) {
        this.a = b;
        this.b = dp2Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        ArrayList<TL_communities.CommunityPeer> arrayList;
        String str;
        String str2;
        int i;
        TLRPC.ChatPhoto chatPhoto;
        byte b = this.a;
        int i2 = 0;
        dp2 dp2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    d41.b0(dp2Var).g0(tL_error, false);
                    return;
                }
                return;
            default:
                ArrayList arrayList2 = (ArrayList) obj;
                ncc nccVar = (ncc) obj2;
                arrayList2.add(ebc.l(140, dp2Var.s));
                if (de2.y(1, dp2Var.J)) {
                    TLRPC.Chat chat = dp2Var.J;
                    if (chat != null && (chatPhoto = chat.photo) != null && !(chatPhoto instanceof TLRPC.TL_chatPhotoEmpty)) {
                        i = 2131751785;
                    } else {
                        i = 2131751784;
                    }
                    ebc c = ebc.c(141, 2131232513, nd6.M0(i, null));
                    c.r = true;
                    arrayList2.add(c);
                    arrayList2.add(ebc.E(2, hm.L(14.0f)));
                    arrayList2.add(ebc.t(0, nd6.M0(2131751807, null)));
                    arrayList2.add(ebc.j(7, dp2Var.r));
                    arrayList2.add(ebc.E(1, hm.L(14.0f)));
                }
                if (de2.w(2, dp2Var.J)) {
                    arrayList2.add(ebc.t(3, nd6.M0(2131751805, null)));
                    ebc y = ebc.y(150, nd6.M0(2131751776, null), nd6.M0(2131751775, null));
                    y.L(dp2Var.n);
                    arrayList2.add(y);
                    ebc y2 = ebc.y(151, nd6.M0(2131751774, null), nd6.M0(2131751773, null));
                    y2.L(!dp2Var.n);
                    arrayList2.add(y2);
                    arrayList2.add(ebc.E(4, hm.L(14.0f)));
                }
                if (de2.N(dp2Var.J)) {
                    String M0 = nd6.M0(2131751898, null);
                    TLRPC.ChatFull chatFull = dp2Var.K;
                    String str3 = "";
                    if (chatFull == null) {
                        str = "";
                    } else {
                        str = Integer.toString(chatFull.admins_count);
                    }
                    arrayList2.add(ebc.d(142, 2131232055, M0, str));
                    String M02 = nd6.M0(2131751828, null);
                    TLRPC.ChatFull chatFull2 = dp2Var.K;
                    if (chatFull2 == null) {
                        str2 = "";
                    } else {
                        str2 = Integer.toString(chatFull2.requests_pending);
                    }
                    arrayList2.add(ebc.d(143, 2131231032, M02, str2));
                    String M03 = nd6.M0(2131751814, null);
                    TLRPC.ChatFull chatFull3 = dp2Var.K;
                    if (chatFull3 != null) {
                        str3 = Integer.toString(chatFull3.kicked_count);
                    }
                    arrayList2.add(ebc.d(144, 2131232421, M03, str3));
                }
                arrayList2.add(ebc.E(5, hm.L(14.0f)));
                ebc c2 = ebc.c(146, 2131232182, nd6.M0(2131751851, null));
                c2.r = true;
                arrayList2.add(c2);
                TLRPC.ChatFull chatFull4 = dp2Var.K;
                if (chatFull4 != null && (arrayList = chatFull4.linked_peers) != null) {
                    int size = arrayList.size();
                    while (i2 < size) {
                        TL_communities.CommunityPeer communityPeer = arrayList.get(i2);
                        i2++;
                        arrayList2.add(ebc.w(dp2Var.getMessagesController().c2(fh3.n(communityPeer.peer))));
                    }
                    return;
                }
                return;
        }
    }
}
