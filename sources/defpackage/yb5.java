package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
public final class yb5 implements md, wz5 {
    public final fc5 a;

    public yb5(fc5 fc5Var) {
        this.a = fc5Var;
    }

    @Override
    public final void a(TLRPC.InputPeer inputPeer, boolean z, boolean z2, boolean z3) {
        TLObject M0;
        ed5 ed5Var = this.a.b;
        le2 le2Var = ed5Var.P2;
        k5 k5Var = ed5Var.j1;
        if (le2Var != null) {
            boolean z4 = inputPeer instanceof TLRPC.TL_inputPeerUser;
            if (z4) {
                M0 = zg7.s1(k5Var.a).X1(Long.valueOf(inputPeer.user_id));
            } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                M0 = zg7.s1(k5Var.a).M0(Long.valueOf(inputPeer.chat_id));
            } else {
                M0 = zg7.s1(k5Var.a).M0(Long.valueOf(inputPeer.channel_id));
            }
            TLObject tLObject = M0;
            if (ed5Var.P2.k()) {
                ed5Var.X0().k(0L, 37, tLObject, ed5Var.O2, null, null);
                if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                    TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                    ed5Var.q2 = tL_peerChannel;
                    tL_peerChannel.channel_id = inputPeer.channel_id;
                } else if (z4) {
                    TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                    ed5Var.q2 = tL_peerUser;
                    tL_peerUser.user_id = inputPeer.user_id;
                } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                    TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
                    ed5Var.q2 = tL_peerChat;
                    tL_peerChat.chat_id = inputPeer.chat_id;
                }
                ed5Var.N2 = inputPeer;
                TLRPC.ChatFull N0 = zg7.s1(k5Var.a).N0(ed5Var.U0());
                if (N0 != null) {
                    N0.groupcall_default_join_as = ed5Var.q2;
                    boolean z5 = N0 instanceof TLRPC.TL_chatFull;
                    int i = N0.flags;
                    if (z5) {
                        N0.flags = i | 32768;
                    } else {
                        N0.flags = i | 67108864;
                    }
                }
                TL_phone.saveDefaultGroupCallJoinAs savedefaultgroupcalljoinas = new TL_phone.saveDefaultGroupCallJoinAs();
                savedefaultgroupcalljoinas.peer = zg7.l1(ed5Var.O2);
                savedefaultgroupcalljoinas.join_as = inputPeer;
                ConnectionsManager.getInstance(k5Var.a).sendRequest(savedefaultgroupcalljoinas, new ng2((byte) 0));
                ed5Var.z1();
            } else if (VoIPService.getSharedInstance() != null && z) {
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) ed5Var.P2.d.f(t87.B1(ed5Var.q2));
                VoIPService.getSharedInstance().setGroupCallPeer(inputPeer);
                ed5Var.r2 = tLObject;
            }
        }
    }

    @Override
    public final void n(pd pdVar, int i) {
        fc5 fc5Var = this.a;
        ed5 ed5Var = fc5Var.b;
        le2 le2Var = ed5Var.P2;
        k5 k5Var = ed5Var.j1;
        if (le2Var.k()) {
            int i2 = k5Var.a;
            int i3 = k5Var.a;
            TLRPC.ChatFull N0 = zg7.s1(i2).N0(ed5Var.U0());
            if (N0 != null) {
                N0.flags &= -2097153;
                N0.call = null;
                es7.f(i3).k(es7.v2, Long.valueOf(ed5Var.U0()), Long.valueOf(ed5Var.P2.b.id), Boolean.FALSE);
            }
            TL_phone.discardGroupCall discardgroupcall = new TL_phone.discardGroupCall();
            le2 le2Var2 = ed5Var.P2;
            discardgroupcall.call = le2Var2.h(le2Var2.a);
            ConnectionsManager.getInstance(i3).sendRequest(discardgroupcall, new g55(fc5Var, (byte) 2));
        } else if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        ed5Var.dismiss();
        es7.e().k(es7.u2, new Object[0]);
    }
}
