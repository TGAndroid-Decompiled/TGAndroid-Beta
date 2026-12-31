package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ProfileActivity;
public final class xv8 implements zd2 {
    public final int a;
    public final ksb b;
    public final boolean c;
    public final boolean[] d;
    public final ProfileActivity e;

    public xv8(ProfileActivity profileActivity, int i, ksb ksbVar, boolean z, boolean[] zArr) {
        this.e = profileActivity;
        this.a = i;
        this.b = ksbVar;
        this.c = z;
        this.d = zArr;
    }

    @Override
    public final void a(s8d s8dVar) {
        int i;
        ProfileActivity profileActivity = this.e;
        UndoView undoView = profileActivity.P;
        long j = -profileActivity.i1;
        if (profileActivity.I2.megagroup) {
            i = 10;
        } else {
            i = 9;
        }
        undoView.m(j, s8dVar, i);
    }

    @Override
    public final void b(int i, jqb jqbVar, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        lqb lqbVar;
        boolean z;
        ?? r10;
        TLRPC.ChannelParticipant tL_channelParticipant;
        int i2 = 0;
        ksb ksbVar = this.b;
        ProfileActivity profileActivity = this.e;
        int i3 = this.a;
        if (i3 == 0) {
            if (ksbVar instanceof TLRPC.TL_chatChannelParticipant) {
                TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant = (TLRPC.TL_chatChannelParticipant) ksbVar;
                if (i == 1) {
                    tL_channelParticipant = new TLRPC.TL_channelParticipantAdmin();
                    tL_chatChannelParticipant.channelParticipant = tL_channelParticipant;
                    tL_channelParticipant.flags |= 4;
                } else {
                    tL_channelParticipant = new TLRPC.TL_channelParticipant();
                    tL_chatChannelParticipant.channelParticipant = tL_channelParticipant;
                }
                tL_channelParticipant.inviter_id = profileActivity.getUserConfig().e();
                tL_chatChannelParticipant.channelParticipant.peer = new TLObject();
                TLRPC.ChannelParticipant channelParticipant = tL_chatChannelParticipant.channelParticipant;
                channelParticipant.peer.user_id = ksbVar.user_id;
                channelParticipant.date = ksbVar.date;
                channelParticipant.banned_rights = tL_chatBannedRights;
                channelParticipant.admin_rights = jqbVar;
                channelParticipant.rank = str;
            } else if (ksbVar != null) {
                if (i == 1) {
                    r10 = new TLObject();
                } else {
                    r10 = new TLObject();
                }
                r10.user_id = ksbVar.user_id;
                r10.date = ksbVar.date;
                r10.inviter_id = ksbVar.inviter_id;
                int indexOf = profileActivity.y2.participants.participants.indexOf(ksbVar);
                if (indexOf >= 0) {
                    profileActivity.y2.participants.participants.set(indexOf, r10);
                }
            }
            if (i == 1 && !this.c) {
                this.d[0] = true;
            }
        } else if (i3 == 1 && i == 0 && profileActivity.I2.megagroup && (lqbVar = profileActivity.y2) != null && lqbVar.participants != null) {
            int i4 = 0;
            while (true) {
                if (i4 < profileActivity.y2.participants.participants.size()) {
                    if (z77.G1(((TLRPC.TL_chatChannelParticipant) profileActivity.y2.participants.participants.get(i4)).channelParticipant.peer) == ksbVar.user_id) {
                        lqb lqbVar2 = profileActivity.y2;
                        lqbVar2.participants_count--;
                        lqbVar2.participants.participants.remove(i4);
                        z = true;
                        break;
                    }
                    i4++;
                } else {
                    z = false;
                    break;
                }
            }
            lqb lqbVar3 = profileActivity.y2;
            if (lqbVar3 != null && lqbVar3.participants != null) {
                while (true) {
                    if (i2 >= profileActivity.y2.participants.participants.size()) {
                        break;
                    } else if (profileActivity.y2.participants.participants.get(i2).user_id == ksbVar.user_id) {
                        profileActivity.y2.participants.participants.remove(i2);
                        z = true;
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            if (z) {
                profileActivity.z4(true);
                profileActivity.C4();
                profileActivity.d.f();
            }
        }
    }
}
