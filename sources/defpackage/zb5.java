package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
public final class zb5 implements nd, xz5 {
    public final gc5 a;

    public zb5(gc5 gc5Var) {
        this.a = gc5Var;
    }

    @Override
    public final void a(TLRPC.InputPeer inputPeer, boolean z, boolean z2, boolean z3) {
        TLObject M0;
        fd5 fd5Var = this.a.b;
        me2 me2Var = fd5Var.P2;
        k5 k5Var = fd5Var.j1;
        if (me2Var != null) {
            boolean z4 = inputPeer instanceof TLRPC.TL_inputPeerUser;
            if (z4) {
                M0 = ah7.s1(k5Var.a).X1(Long.valueOf(inputPeer.user_id));
            } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                M0 = ah7.s1(k5Var.a).M0(Long.valueOf(inputPeer.chat_id));
            } else {
                M0 = ah7.s1(k5Var.a).M0(Long.valueOf(inputPeer.channel_id));
            }
            TLObject tLObject = M0;
            if (fd5Var.P2.k()) {
                fd5Var.X0().k(0L, 37, tLObject, fd5Var.O2, null, null);
                if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                    TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                    fd5Var.q2 = tL_peerChannel;
                    tL_peerChannel.channel_id = inputPeer.channel_id;
                } else if (z4) {
                    TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                    fd5Var.q2 = tL_peerUser;
                    tL_peerUser.user_id = inputPeer.user_id;
                } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                    TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
                    fd5Var.q2 = tL_peerChat;
                    tL_peerChat.chat_id = inputPeer.chat_id;
                }
                fd5Var.N2 = inputPeer;
                TLRPC.ChatFull N0 = ah7.s1(k5Var.a).N0(fd5Var.U0());
                if (N0 != null) {
                    N0.groupcall_default_join_as = fd5Var.q2;
                    boolean z5 = N0 instanceof TLRPC.TL_chatFull;
                    int i = N0.flags;
                    if (z5) {
                        N0.flags = i | 32768;
                    } else {
                        N0.flags = i | 67108864;
                    }
                }
                TL_phone.saveDefaultGroupCallJoinAs savedefaultgroupcalljoinas = new TL_phone.saveDefaultGroupCallJoinAs();
                savedefaultgroupcalljoinas.peer = ah7.l1(fd5Var.O2);
                savedefaultgroupcalljoinas.join_as = inputPeer;
                ConnectionsManager.getInstance(k5Var.a).sendRequest(savedefaultgroupcalljoinas, new og2((byte) 0));
                fd5Var.z1();
            } else if (VoIPService.getSharedInstance() != null && z) {
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) fd5Var.P2.d.f(u87.C1(fd5Var.q2));
                VoIPService.getSharedInstance().setGroupCallPeer(inputPeer);
                fd5Var.r2 = tLObject;
            }
        }
    }

    @Override
    public final void n(qd qdVar, int i) {
        gc5 gc5Var = this.a;
        fd5 fd5Var = gc5Var.b;
        me2 me2Var = fd5Var.P2;
        k5 k5Var = fd5Var.j1;
        if (me2Var.k()) {
            int i2 = k5Var.a;
            int i3 = k5Var.a;
            TLRPC.ChatFull N0 = ah7.s1(i2).N0(fd5Var.U0());
            if (N0 != null) {
                N0.flags &= -2097153;
                N0.call = null;
                es7.f(i3).k(es7.v2, Long.valueOf(fd5Var.U0()), Long.valueOf(fd5Var.P2.b.id), Boolean.FALSE);
            }
            TL_phone.discardGroupCall discardgroupcall = new TL_phone.discardGroupCall();
            me2 me2Var2 = fd5Var.P2;
            discardgroupcall.call = me2Var2.h(me2Var2.a);
            ConnectionsManager.getInstance(i3).sendRequest(discardgroupcall, new h55(gc5Var, (byte) 2));
        } else if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        fd5Var.dismiss();
        es7.e().k(es7.u2, new Object[0]);
    }
}
