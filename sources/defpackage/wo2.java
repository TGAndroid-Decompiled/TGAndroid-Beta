package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
public final class wo2 implements ihc {
    public final byte a;
    public final ap2 b;

    public wo2(ap2 ap2Var, byte b) {
        this.a = b;
        this.b = ap2Var;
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
        ap2 ap2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    p31.b0(ap2Var).g0(tL_error, false);
                    return;
                }
                return;
            default:
                ArrayList arrayList2 = (ArrayList) obj;
                lec lecVar = (lec) obj2;
                arrayList2.add(cdc.l(140, ap2Var.s));
                if (ae2.y(1, ap2Var.J)) {
                    TLRPC.Chat chat = ap2Var.J;
                    if (chat != null && (chatPhoto = chat.photo) != null && !(chatPhoto instanceof TLRPC.TL_chatPhotoEmpty)) {
                        i = 2131751809;
                    } else {
                        i = 2131751808;
                    }
                    cdc c = cdc.c(141, 2131232515, ue6.M0(i, null));
                    c.r = true;
                    arrayList2.add(c);
                    arrayList2.add(cdc.E(2, gl.M(14.0f)));
                    arrayList2.add(cdc.t(0, ue6.M0(2131751831, null)));
                    arrayList2.add(cdc.j(7, ap2Var.r));
                    arrayList2.add(cdc.E(1, gl.M(14.0f)));
                }
                if (ae2.w(2, ap2Var.J)) {
                    arrayList2.add(cdc.t(3, ue6.M0(2131751829, null)));
                    cdc y = cdc.y(150, ue6.M0(2131751800, null), ue6.M0(2131751799, null));
                    y.L(ap2Var.n);
                    arrayList2.add(y);
                    cdc y2 = cdc.y(151, ue6.M0(2131751798, null), ue6.M0(2131751797, null));
                    y2.L(!ap2Var.n);
                    arrayList2.add(y2);
                    arrayList2.add(cdc.E(4, gl.M(14.0f)));
                }
                if (ae2.N(ap2Var.J)) {
                    String M0 = ue6.M0(2131751922, null);
                    TLRPC.ChatFull chatFull = ap2Var.K;
                    String str3 = "";
                    if (chatFull == null) {
                        str = "";
                    } else {
                        str = Integer.toString(chatFull.admins_count);
                    }
                    arrayList2.add(cdc.d(142, 2131232057, M0, str));
                    String M02 = ue6.M0(2131751852, null);
                    TLRPC.ChatFull chatFull2 = ap2Var.K;
                    if (chatFull2 == null) {
                        str2 = "";
                    } else {
                        str2 = Integer.toString(chatFull2.requests_pending);
                    }
                    arrayList2.add(cdc.d(143, 2131231034, M02, str2));
                    String M03 = ue6.M0(2131751838, null);
                    TLRPC.ChatFull chatFull3 = ap2Var.K;
                    if (chatFull3 != null) {
                        str3 = Integer.toString(chatFull3.kicked_count);
                    }
                    arrayList2.add(cdc.d(144, 2131232423, M03, str3));
                }
                arrayList2.add(cdc.E(5, gl.M(14.0f)));
                cdc c2 = cdc.c(146, 2131232184, ue6.M0(2131751875, null));
                c2.r = true;
                arrayList2.add(c2);
                TLRPC.ChatFull chatFull4 = ap2Var.K;
                if (chatFull4 != null && (arrayList = chatFull4.linked_peers) != null) {
                    int size = arrayList.size();
                    while (i2 < size) {
                        TL_communities.CommunityPeer communityPeer = arrayList.get(i2);
                        i2++;
                        arrayList2.add(cdc.w(ap2Var.getMessagesController().b2(bh3.n(communityPeer.peer))));
                    }
                    return;
                }
                return;
        }
    }
}
