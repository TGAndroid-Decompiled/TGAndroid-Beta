package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class wpa extends gf9 {
    public final Context c;
    public TLRPC.ChatFull d;
    public ArrayList e;
    public final kra f;

    public wpa(kra kraVar, Context context) {
        this.f = kraVar;
        this.c = context;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        return true;
    }

    @Override
    public final int b() {
        TLRPC.ChatFull chatFull = this.d;
        if (chatFull != null && chatFull.participants.participants.isEmpty()) {
            return 1;
        }
        TLRPC.ChatFull chatFull2 = this.d;
        if (chatFull2 != null) {
            return chatFull2.participants.participants.size();
        }
        return 0;
    }

    @Override
    public final int d(int i) {
        TLRPC.ChatFull chatFull = this.d;
        if (chatFull != null && chatFull.participants.participants.isEmpty()) {
            return 20;
        }
        return 21;
    }

    @Override
    public final void t(ig9 ig9Var, int i) {
        TLRPC.ChatParticipant chatParticipant;
        String str;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        kra kraVar = this.f;
        e eVar = kraVar.y1;
        View view = ig9Var.a;
        if (view instanceof kjc) {
            kjc kjcVar = (kjc) view;
            boolean isEmpty = this.e.isEmpty();
            TLRPC.ChatFull chatFull = this.d;
            if (!isEmpty) {
                chatParticipant = chatFull.participants.participants.get(((Integer) this.e.get(i)).intValue());
            } else {
                chatParticipant = chatFull.participants.participants.get(i);
            }
            if (chatParticipant != null) {
                boolean z9 = true;
                if (chatParticipant instanceof TLRPC.TL_chatChannelParticipant) {
                    TLRPC.ChannelParticipant channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant;
                    String str2 = channelParticipant.rank;
                    if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                        if (TextUtils.isEmpty(str2)) {
                            str2 = kh6.M0(2131752390, "ChannelCreator");
                        }
                        z7 = true;
                        z8 = true;
                        z6 = false;
                    } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                        if (TextUtils.isEmpty(str2)) {
                            str2 = kh6.M0(2131752488, "ChannelAdmin");
                        }
                        if (channelParticipant.promoted_by == eVar.getUserConfig().e()) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        z7 = true;
                        z8 = false;
                    } else {
                        z6 = false;
                        z7 = false;
                        z8 = false;
                    }
                    boolean z10 = z8;
                    z3 = z6;
                    z = z7;
                    z2 = z10;
                    str = str2;
                } else {
                    String str3 = chatParticipant.rank;
                    if (chatParticipant instanceof TLRPC.TL_chatParticipantCreator) {
                        if (TextUtils.isEmpty(str3)) {
                            str3 = kh6.M0(2131752390, "ChannelCreator");
                        }
                        str = str3;
                        z = true;
                        z2 = true;
                        z3 = false;
                    } else if (chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) {
                        if (TextUtils.isEmpty(str3)) {
                            str3 = kh6.M0(2131752488, "ChannelAdmin");
                        }
                        if (chatParticipant.inviter_id == eVar.getUserConfig().e()) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z3 = z4;
                        str = str3;
                        z = true;
                        z2 = false;
                    } else {
                        str = str3;
                        z = false;
                        z2 = false;
                        z3 = false;
                    }
                }
                TLRPC.User X1 = eVar.getMessagesController().X1(Long.valueOf(chatParticipant.user_id));
                if (bkc.D(X1) && we2.h(eVar.getMessagesController().M0(Long.valueOf(-kraVar.m1)))) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                kjcVar.a(str, z, z2, z5, new fy5(this, X1, str, z, z2, z3, (byte) 2));
                if (i == this.d.participants.participants.size() - 1) {
                    z9 = false;
                }
                kjcVar.d(X1, null, null, z9);
            }
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        kra kraVar = this.f;
        if (i == 20) {
            wi H = kra.H(7, kraVar.m1, kraVar.I1, this.c);
            H.setLayoutParams(new uf9(-1, -1));
            return new ig9(H);
        }
        kjc kjcVar = new kjc(9, 0, kraVar.I1, this.c, true, false);
        kjcVar.setLayoutParams(new uf9(-1, -2));
        return new ig9(kjcVar);
    }
}
