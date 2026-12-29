package defpackage;

import android.graphics.RectF;
import android.text.style.CharacterStyle;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class wra implements id2 {
    public final int a;
    public final ule b;
    public final xra c;

    public wra(xra xraVar, int i, ule uleVar) {
        this.c = xraVar;
        this.a = i;
        this.b = uleVar;
    }

    public static TLRPC.TL_message a(TLRPC.Message message) {
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = message.id;
        tL_message.from_id = message.from_id;
        tL_message.from_boosts_applied = message.from_boosts_applied;
        tL_message.peer_id = message.peer_id;
        tL_message.saved_peer_id = message.saved_peer_id;
        tL_message.date = message.date;
        tL_message.expire_date = message.expire_date;
        tL_message.action = message.action;
        tL_message.message = message.message;
        tL_message.flags = message.flags;
        tL_message.flags2 = message.flags2;
        tL_message.mentioned = message.mentioned;
        tL_message.media_unread = message.media_unread;
        tL_message.out = message.out;
        tL_message.unread = message.unread;
        tL_message.entities = message.entities;
        tL_message.via_bot_name = message.via_bot_name;
        tL_message.reply_markup = message.reply_markup;
        tL_message.views = message.views;
        tL_message.forwards = message.forwards;
        tL_message.replies = message.replies;
        tL_message.edit_date = message.edit_date;
        tL_message.silent = message.silent;
        tL_message.post = message.post;
        tL_message.from_scheduled = message.from_scheduled;
        tL_message.legacy = message.legacy;
        tL_message.edit_hide = message.edit_hide;
        tL_message.pinned = message.pinned;
        tL_message.fwd_from = message.fwd_from;
        tL_message.via_bot_id = message.via_bot_id;
        tL_message.via_business_bot_id = message.via_business_bot_id;
        tL_message.reply_to = message.reply_to;
        tL_message.post_author = message.post_author;
        tL_message.grouped_id = message.grouped_id;
        tL_message.reactions = message.reactions;
        tL_message.restriction_reason = message.restriction_reason;
        tL_message.ttl_period = message.ttl_period;
        tL_message.quick_reply_shortcut_id = message.quick_reply_shortcut_id;
        tL_message.effect = message.effect;
        tL_message.noforwards = message.noforwards;
        tL_message.invert_media = message.invert_media;
        tL_message.offline = message.offline;
        tL_message.factcheck = message.factcheck;
        tL_message.send_state = message.send_state;
        tL_message.fwd_msg_id = message.fwd_msg_id;
        tL_message.params = message.params;
        tL_message.random_id = message.random_id;
        tL_message.local_id = message.local_id;
        tL_message.dialog_id = message.dialog_id;
        tL_message.ttl = message.ttl;
        tL_message.destroyTime = message.destroyTime;
        tL_message.destroyTimeMillis = message.destroyTimeMillis;
        tL_message.layer = message.layer;
        tL_message.seq_in = message.seq_in;
        tL_message.seq_out = message.seq_out;
        tL_message.with_my_score = message.with_my_score;
        tL_message.replyMessage = message.replyMessage;
        tL_message.reqId = message.reqId;
        tL_message.realId = message.realId;
        tL_message.stickerVerified = message.stickerVerified;
        tL_message.isThreadMessage = message.isThreadMessage;
        tL_message.voiceTranscription = message.voiceTranscription;
        tL_message.voiceTranscriptionOpen = message.voiceTranscriptionOpen;
        tL_message.voiceTranscriptionRated = message.voiceTranscriptionRated;
        tL_message.voiceTranscriptionFinal = message.voiceTranscriptionFinal;
        tL_message.voiceTranscriptionForce = message.voiceTranscriptionForce;
        tL_message.voiceTranscriptionId = message.voiceTranscriptionId;
        tL_message.premiumEffectWasPlayed = message.premiumEffectWasPlayed;
        tL_message.originalLanguage = message.originalLanguage;
        tL_message.translatedToLanguage = message.translatedToLanguage;
        tL_message.translatedText = message.translatedText;
        tL_message.replyStory = message.replyStory;
        tL_message.quick_reply_shortcut = message.quick_reply_shortcut;
        return tL_message;
    }

    @Override
    public final boolean A1(pd2 pd2Var, bxb bxbVar) {
        return false;
    }

    @Override
    public final boolean C0(long j) {
        return false;
    }

    @Override
    public final boolean E1() {
        return false;
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final boolean K1(nn nnVar) {
        return false;
    }

    @Override
    public final boolean L() {
        return false;
    }

    @Override
    public final boolean M1(pd2 pd2Var, k2d k2dVar) {
        return false;
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final int P(pd2 pd2Var) {
        return 0;
    }

    @Override
    public final hw1 R() {
        return null;
    }

    @Override
    public final go8 R1() {
        return null;
    }

    @Override
    public final boolean T1(long j) {
        return false;
    }

    @Override
    public final boolean U0(pd2 pd2Var, gvc gvcVar) {
        return false;
    }

    @Override
    public final String W0(pd2 pd2Var) {
        return null;
    }

    @Override
    public final boolean X() {
        return false;
    }

    @Override
    public final boolean X1(dc7 dc7Var) {
        return true;
    }

    @Override
    public final CharacterStyle Y(pd2 pd2Var) {
        return null;
    }

    @Override
    public final boolean Z1(pd2 pd2Var) {
        return false;
    }

    @Override
    public final boolean a0() {
        return true;
    }

    @Override
    public final boolean a1(pd2 pd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean c() {
        return true;
    }

    @Override
    public final void g1(pd2 pd2Var, ArrayList arrayList, int i, int i2, int i3) {
        oha.B(this.a).v0(pd2Var.getMessageObject(), arrayList, null);
    }

    @Override
    public final boolean g2(int i) {
        return false;
    }

    @Override
    public final boolean h0(pd2 pd2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean h2(pd2 pd2Var, dc7 dc7Var) {
        return false;
    }

    @Override
    public final boolean j() {
        return true;
    }

    @Override
    public final zje k2() {
        return null;
    }

    @Override
    public final boolean m1(pd2 pd2Var, gvc gvcVar, boolean z) {
        return false;
    }

    @Override
    public final boolean n1() {
        return false;
    }

    @Override
    public final boolean o1(dc7 dc7Var) {
        return oq1.a(dc7Var);
    }

    @Override
    public final boolean p1(pd2 pd2Var, int i) {
        return false;
    }

    @Override
    public final void r(pd2 pd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        int i2;
        TLRPC.Message message;
        int i3;
        TLRPC.Document document;
        jmc jmcVar;
        TLRPC.MessageMedia messageMedia2;
        TLRPC.Document document2;
        TLRPC.Document document3;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        nsa nsaVar = this.c.s;
        dc7 messageObject = pd2Var.getMessageObject();
        TLRPC.MessageMedia r1 = dc7.r1(messageObject);
        if (messageMedia != null && messageObject != null && (r1 instanceof TLRPC.TL_messageMediaPoll)) {
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) r1;
            k3c k3cVar = messageMedia.geo;
            ule uleVar = this.b;
            int i4 = this.a;
            int i5 = 0;
            if (k3cVar != null) {
                if (nm.L1(nsaVar.k1)) {
                    lk6 lk6Var = new lk6(3);
                    lk6Var.setResourceProvider(uleVar);
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    tL_message.local_id = -1;
                    tL_message.peer_id = mk7.w1(i4).C1(nsaVar.c1);
                    TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                    tL_messageMediaGeo.geo = messageMedia.geo;
                    String str = messageMedia.address;
                    if (str == null) {
                        if (pollAnswer != null && (tL_textWithEntities = pollAnswer.text) != null) {
                            str = tL_textWithEntities.text;
                        } else {
                            str = "";
                        }
                    }
                    tL_messageMediaGeo.address = str;
                    tL_message.media = tL_messageMediaGeo;
                    lk6Var.Y0 = false;
                    lk6Var.O0(new dc7(t9f.w0, tL_message, false, false));
                    nsaVar.k1.presentFragment(lk6Var);
                }
            } else if (dc7.Z2(messageMedia.document)) {
                oy2.e().m(nsaVar.k1.getParentActivity());
                oy2.e().l(new rra(this, tL_messageMediaPoll, pollAnswer, pd2Var));
                oy2 e = oy2.e();
                TLRPC.Document document4 = messageMedia.document;
                if (dc7.T2(document4)) {
                    i5 = 2;
                }
                e.j(document4, null, "", null, null, i5, false, pd2Var.getMessageObject(), this.b, 200);
            } else {
                TLRPC.Message message2 = messageObject.k;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                TLRPC.MessageMedia messageMedia3 = tL_messageMediaPoll.attached_media;
                if (messageMedia3 != null && messageMedia3.geo == null && ((document3 = messageMedia3.document) == null || dc7.Y4(document3))) {
                    if (messageMedia3 == messageMedia) {
                        i2 = arrayList2.size();
                    } else {
                        i2 = -1;
                    }
                    TLRPC.TL_message a = a(message2);
                    a.media = messageMedia3;
                    arrayList2.add(new dc7(i4, a, false, true));
                    arrayList.add(-2);
                } else {
                    i2 = -1;
                }
                if (messageObject.L0 && (jmcVar = tL_messageMediaPoll.results) != null && (messageMedia2 = jmcVar.solution_media) != null && messageMedia2.geo == null && ((document2 = messageMedia2.document) == null || dc7.Y4(document2))) {
                    if (messageMedia2 == messageMedia) {
                        i2 = arrayList2.size();
                    }
                    TLRPC.TL_message a2 = a(message2);
                    a2.media = messageMedia2;
                    jmc jmcVar2 = tL_messageMediaPoll.results;
                    a2.message = jmcVar2.solution;
                    a2.entities = jmcVar2.solution_entities;
                    arrayList2.add(new dc7(i4, a2, false, true));
                    arrayList.add(-3);
                }
                int i6 = i4;
                hre.b(tL_messageMediaPoll.poll, t9f.h(i4).e());
                gmc gmcVar = tL_messageMediaPoll.poll;
                ArrayList<TLRPC.PollAnswer> arrayList3 = gmcVar.shuffled_answers;
                if (arrayList3 == null) {
                    arrayList3 = gmcVar.answers;
                }
                int i7 = 0;
                while (i7 < arrayList3.size()) {
                    TLRPC.PollAnswer pollAnswer2 = arrayList3.get(i7);
                    TLRPC.MessageMedia messageMedia4 = pollAnswer2.media;
                    if (messageMedia4 != null && messageMedia4.geo == null && ((document = messageMedia4.document) == null || dc7.Y4(document))) {
                        if (pollAnswer2.unshuffled_index == i) {
                            i2 = arrayList2.size();
                        }
                        TLRPC.TL_message a3 = a(message2);
                        a3.media = messageMedia4;
                        TLRPC.TL_textWithEntities tL_textWithEntities2 = pollAnswer2.text;
                        a3.message = tL_textWithEntities2.text;
                        a3.entities = tL_textWithEntities2.entities;
                        i3 = i6;
                        message = message2;
                        arrayList2.add(new dc7(i3, a3, false, true));
                        arrayList.add(Integer.valueOf(pollAnswer2.unshuffled_index));
                    } else {
                        int i8 = i6;
                        message = message2;
                        i3 = i8;
                    }
                    i7++;
                    message2 = message;
                    i6 = i3;
                }
                if (i2 > -1 && !arrayList2.isEmpty()) {
                    messageObject.s0 = arrayList;
                    PhotoViewer.s0().U1(null, nsaVar.k1, uleVar);
                    PhotoViewer.s0().o1(arrayList2, i2, nsaVar.c1, 0L, 0L, new vra(this));
                }
            }
        }
    }

    @Override
    public final boolean v0(pd2 pd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final String w(long j) {
        return null;
    }

    @Override
    public final boolean x0(pd2 pd2Var) {
        return false;
    }

    @Override
    public final void x1(pd2 pd2Var, int i) {
        if (i == 80) {
            e eVar = this.c.s.k1;
            dc7 messageObject = pd2Var.getMessageObject();
            bo boVar = at8.K1;
            if (eVar != null && eVar.getParentActivity() != null) {
                eVar.showDialog(new at8(eVar.getContext(), eVar.getCurrentAccount(), messageObject, eVar.getResourceProvider()));
            }
        }
    }

    @Override
    public final int y0() {
        return 0;
    }

    @Override
    public final void z1(pd2 pd2Var, d5d d5dVar, String str, boolean z) {
        f21.u(pd2Var.getContext(), str);
    }

    @Override
    public final void J1() {
    }

    @Override
    public final void b1() {
    }

    @Override
    public final void d2() {
    }

    @Override
    public final void i2() {
    }

    @Override
    public final void n() {
    }

    @Override
    public final void s0() {
    }

    @Override
    public final void t() {
    }

    @Override
    public final void A(pd2 pd2Var) {
    }

    @Override
    public final void D1(pd2 pd2Var) {
    }

    @Override
    public final void F(pd2 pd2Var) {
    }

    @Override
    public final void H0(pd2 pd2Var) {
    }

    @Override
    public final void O(pd2 pd2Var) {
    }

    @Override
    public final void P1(pd2 pd2Var) {
    }

    @Override
    public final void Q(pd2 pd2Var) {
    }

    @Override
    public final void Q1(pd2 pd2Var) {
    }

    @Override
    public final void S(dc7 dc7Var) {
    }

    @Override
    public final void S0(pd2 pd2Var) {
    }

    @Override
    public final void V1(pd2 pd2Var) {
    }

    @Override
    public final void W(int i) {
    }

    @Override
    public final void Y0(pd2 pd2Var) {
    }

    @Override
    public final void c0(dc7 dc7Var) {
    }

    @Override
    public final void c1(pd2 pd2Var) {
    }

    @Override
    public final void d0(String str) {
    }

    @Override
    public final void e1(pd2 pd2Var) {
    }

    @Override
    public final void e2(pd2 pd2Var) {
    }

    @Override
    public final void f1(pd2 pd2Var) {
    }

    @Override
    public final void g0(pd2 pd2Var) {
    }

    @Override
    public final void k1(pd2 pd2Var) {
    }

    @Override
    public final void l2(pd2 pd2Var) {
    }

    @Override
    public final void p(pd2 pd2Var) {
    }

    @Override
    public final void t1(zb7 zb7Var) {
    }

    @Override
    public final void G0(pd2 pd2Var, boolean z) {
    }

    @Override
    public final void G1(pd2 pd2Var, es0 es0Var) {
    }

    @Override
    public final void P0(pd2 pd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void S1(String str, String str2) {
    }

    @Override
    public final void Y1(pd2 pd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void e0(pd2 pd2Var, int i) {
    }

    @Override
    public final void j0(pd2 pd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void s1(pd2 pd2Var, boolean z) {
    }

    @Override
    public final void u(pd2 pd2Var, whc whcVar) {
    }

    @Override
    public final void u0(pd2 pd2Var, f18 f18Var) {
    }

    @Override
    public final void w0(pd2 pd2Var, long j) {
    }

    @Override
    public final void E(pd2 pd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void K(pd2 pd2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void O1(pd2 pd2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void T0(pd2 pd2Var, float f, float f2) {
    }

    @Override
    public final void b2(pd2 pd2Var, float f, float f2) {
    }

    @Override
    public final void f2(pd2 pd2Var, boolean z, boolean z2) {
    }

    @Override
    public final void j1(pd2 pd2Var, float f, float f2) {
    }

    @Override
    public final void l0(pd2 pd2Var, int i, int i2) {
    }

    @Override
    public final void y1(pd2 pd2Var, boolean z, boolean z2) {
    }

    @Override
    public final void z(pd2 pd2Var, float f, float f2) {
    }

    @Override
    public final void V0(pd2 pd2Var, k2d k2dVar, TLRPC.Document document, String str) {
    }

    @Override
    public final void W1(pd2 pd2Var, k2d k2dVar, float f, float f2) {
    }

    @Override
    public final void r0(pd2 pd2Var, float f, float f2, boolean z) {
    }

    @Override
    public final void H(pd2 pd2Var, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void d1(pd2 pd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void b0(pd2 pd2Var, bxb bxbVar, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void B1(dc7 dc7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
