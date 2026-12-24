package defpackage;

import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
import org.telegram.tlgen.TLMethod_channels_getAdminedPublicChannels;
import org.telegram.ui.ActionBar.e;
public abstract class zt2 {
    public static SpannableStringBuilder a(fi7 fi7Var, String str, String str2, boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        TLRPC.Message message = fi7Var.k;
        TLRPC.TL_messageActionChangeCommunity tL_messageActionChangeCommunity = (TLRPC.TL_messageActionChangeCommunity) message.action;
        if (km3.n(message.peer_id) == km3.n(message.from_id)) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (tL_messageActionChangeCommunity.community_id == 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z3) {
            if (z4) {
                if (z2) {
                    i6 = 2131751791;
                } else if (z) {
                    i6 = 2131751785;
                } else {
                    i6 = 2131751779;
                }
                return cn.W2(xo6.M0(i6, null));
            }
            if (z2) {
                i5 = 2131751793;
            } else if (z) {
                i5 = 2131751787;
            } else {
                i5 = 2131751781;
            }
            return cn.W2(xo6.a0(null, null, i5, str));
        } else if (fi7Var.Z3()) {
            if (z4) {
                if (z2) {
                    i4 = 2131751789;
                } else if (z) {
                    i4 = 2131751783;
                } else {
                    i4 = 2131751777;
                }
                return cn.W2(xo6.M0(i4, null));
            }
            if (z2) {
                i3 = 2131751790;
            } else if (z) {
                i3 = 2131751784;
            } else {
                i3 = 2131751778;
            }
            return cn.W2(xo6.a0(null, null, i3, str));
        } else if (z4) {
            if (z2) {
                i2 = 2131751792;
            } else if (z) {
                i2 = 2131751786;
            } else {
                i2 = 2131751780;
            }
            return cn.W2(xo6.a0(null, null, i2, str2));
        } else {
            if (z2) {
                i = 2131751794;
            } else if (z) {
                i = 2131751788;
            } else {
                i = 2131751782;
            }
            return cn.W2(xo6.a0(null, null, i, str2, str));
        }
    }

    public static int b(int i, long j) {
        TLRPC.Chat N0;
        long j2;
        TLRPC.User user;
        TLRPC.ChatFull O0;
        ArrayList<TL_communities.CommunityPeer> arrayList;
        TLRPC.Dialog dialog = null;
        if (j > 0) {
            TLRPC.User a2 = pq7.v1(i).a2(Long.valueOf(j));
            if (a2 == null) {
                return 0;
            }
            j2 = a2.linked_community_id;
            user = a2;
            N0 = null;
        } else {
            N0 = pq7.v1(i).N0(Long.valueOf(-j));
            if (N0 == null) {
                return 0;
            }
            j2 = N0.linked_community_id;
            user = null;
        }
        if (j2 != 0 && (O0 = pq7.v1(i).O0(j2)) != null && (arrayList = O0.linked_peers) != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                TL_communities.CommunityPeer communityPeer = arrayList.get(i2);
                i2++;
                TL_communities.CommunityPeer communityPeer2 = communityPeer;
                if (km3.n(communityPeer2.peer) == j) {
                    if (user != null) {
                        dialog = pq7.v1(i).T0(user.id);
                    }
                    return c(N0, dialog, user, communityPeer2);
                }
            }
        }
        return 0;
    }

    public static int c(TLRPC.Chat chat, TLRPC.Dialog dialog, TLRPC.User user, TL_communities.CommunityPeer communityPeer) {
        if (user != null) {
            if (dialog == null) {
                return 2;
            }
        } else if (chat != null) {
            if (!hh2.j0(chat)) {
                if (!hh2.t0(chat) && !communityPeer.can_view_history) {
                    if (the.a(communityPeer.flags, 1) && !communityPeer.visible) {
                        return 4;
                    }
                    return 3;
                }
                return 2;
            }
        } else {
            return 0;
        }
        return 1;
    }

    public static void d(int r8, long r9, org.telegram.ui.ActionBar.e r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zt2.d(int, long, org.telegram.ui.ActionBar.e):void");
    }

    public static void e(ef[] efVarArr, e eVar, int i, TLRPC.Chat chat) {
        if (efVarArr[0] != null) {
            return;
        }
        pq7 v1 = pq7.v1(i);
        e eVar2 = new e(efVarArr, eVar, i, chat, (byte) 5);
        TLMethod_channels_getAdminedPublicChannels tLMethod_channels_getAdminedPublicChannels = new TLMethod_channels_getAdminedPublicChannels();
        tLMethod_channels_getAdminedPublicChannels.for_community_peer = true;
        int sendRequestTyped = v1.getConnectionsManager().sendRequestTyped(tLMethod_channels_getAdminedPublicChannels, new oc((byte) 0), new ej2(v1, eVar2, (byte) 29));
        ConnectionsManager.getInstance(i).bindRequestToGuid(sendRequestTyped, eVar.getClassGuid());
        ef efVar = new ef(3, null, eVar.getContext());
        efVarArr[0] = efVar;
        efVar.r(500L);
        efVarArr[0].setOnCancelListener(new rt2(i, sendRequestTyped, efVarArr, (byte) 0));
    }

    public static void f(d61 d61Var, int i, boolean z) {
        int i2;
        int i3;
        String M0;
        int i4;
        if (i == 2) {
            i2 = 2131624305;
            i3 = 24;
        } else {
            i2 = 2131623990;
            i3 = 36;
        }
        if (i == 0) {
            M0 = xo6.M0(2131751866, null);
        } else if (i == 1) {
            if (z) {
                i4 = 2131751865;
            } else {
                i4 = 2131751864;
            }
            M0 = xo6.M0(i4, null);
        } else {
            M0 = xo6.M0(2131751863, null);
        }
        d61Var.G(i2, i3, M0).j();
    }
}
