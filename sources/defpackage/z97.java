package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import android.util.SparseIntArray;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public abstract class z97 extends r64 {
    public int A0;
    public int B0;
    public boolean C0;
    public boolean D0;
    public final SparseIntArray E0;
    public final x97 F0;
    public n97 G0;
    public n97 H0;
    public n97 I0;
    public n97 J0;
    public n97 K0;
    public n97 L0;
    public n97 M0;
    public n97 N0;
    public final r97 s0;
    public final s97 t0;
    public final ArrayList u0;
    public final ka7 v0;
    public boolean w0;
    public boolean x0;
    public TextureView y0;
    public boolean z0;

    public z97(Context context, PointF pointF, ArrayList arrayList, bn0 bn0Var, boolean z, w10 w10Var) {
        super(context, pointF);
        sx4 sx4Var;
        TLRPC.Message message;
        TLRPC.Message tL_messageService;
        Boolean C;
        TLRPC.MessageFwdHeader messageFwdHeader;
        TLRPC.Peer peer;
        this.u0 = new ArrayList();
        this.A0 = 1;
        this.B0 = 1;
        this.C0 = true;
        this.D0 = nwb.I.o();
        this.E0 = new SparseIntArray();
        o48 o48Var = (o48) this;
        this.F0 = new x97(o48Var);
        setRotation(0.0f);
        setScale(1.0f);
        for (int i = 0; i < arrayList.size(); i++) {
            pa7 pa7Var = (pa7) arrayList.get(i);
            TLRPC.Message message2 = pa7Var.k;
            int i2 = message2.date;
            if (message2 instanceof TLRPC.TL_message) {
                tL_messageService = new TLRPC.TL_message();
            } else if (message2 instanceof TLRPC.TL_messageService) {
                tL_messageService = new TLRPC.TL_messageService();
            } else {
                message = message2;
                C = pgb.C(pa7Var);
                if (C != null && C.booleanValue() && (messageFwdHeader = message.fwd_from) != null && (peer = messageFwdHeader.from_id) != null) {
                    message.from_id = peer;
                    message.peer_id = peer;
                    message.flags &= -5;
                    message.fwd_from = null;
                }
                message.voiceTranscriptionOpen = false;
                int i3 = pa7Var.K1;
                pa7 pa7Var2 = new pa7(i3, message, pa7Var.C, xi7.s1(i3).d, xi7.s1(pa7Var.K1).b, null, null, true, true, 0L, true, z, false, 0);
                pa7Var2.M5();
                this.u0.add(pa7Var2);
            }
            tL_messageService.id = message2.id;
            tL_messageService.from_id = message2.from_id;
            tL_messageService.peer_id = message2.peer_id;
            tL_messageService.date = message2.date;
            tL_messageService.expire_date = message2.expire_date;
            tL_messageService.action = message2.action;
            tL_messageService.message = message2.message;
            tL_messageService.media = message2.media;
            tL_messageService.flags = message2.flags;
            tL_messageService.flags2 = message2.flags2;
            tL_messageService.rich_message = message2.rich_message;
            tL_messageService.translatedRichMessage = message2.translatedRichMessage;
            tL_messageService.mentioned = message2.mentioned;
            tL_messageService.media_unread = message2.media_unread;
            tL_messageService.out = message2.out;
            tL_messageService.unread = message2.unread;
            tL_messageService.entities = message2.entities;
            tL_messageService.via_bot_name = message2.via_bot_name;
            tL_messageService.reply_markup = message2.reply_markup;
            tL_messageService.views = message2.views;
            tL_messageService.forwards = message2.forwards;
            tL_messageService.replies = message2.replies;
            tL_messageService.edit_date = message2.edit_date;
            tL_messageService.silent = message2.silent;
            tL_messageService.post = message2.post;
            tL_messageService.from_scheduled = message2.from_scheduled;
            tL_messageService.legacy = message2.legacy;
            tL_messageService.edit_hide = message2.edit_hide;
            tL_messageService.pinned = message2.pinned;
            tL_messageService.fwd_from = message2.fwd_from;
            tL_messageService.via_bot_id = message2.via_bot_id;
            tL_messageService.reply_to = message2.reply_to;
            tL_messageService.post_author = message2.post_author;
            tL_messageService.grouped_id = message2.grouped_id;
            tL_messageService.reactions = message2.reactions;
            tL_messageService.restriction_reason = message2.restriction_reason;
            tL_messageService.ttl_period = message2.ttl_period;
            tL_messageService.noforwards = message2.noforwards;
            tL_messageService.invert_media = message2.invert_media;
            tL_messageService.send_state = message2.send_state;
            tL_messageService.fwd_msg_id = message2.fwd_msg_id;
            tL_messageService.attachPath = message2.attachPath;
            tL_messageService.params = message2.params;
            tL_messageService.random_id = message2.random_id;
            tL_messageService.local_id = message2.local_id;
            tL_messageService.dialog_id = message2.dialog_id;
            tL_messageService.ttl = message2.ttl;
            tL_messageService.destroyTime = message2.destroyTime;
            tL_messageService.destroyTimeMillis = message2.destroyTimeMillis;
            tL_messageService.layer = message2.layer;
            tL_messageService.seq_in = message2.seq_in;
            tL_messageService.seq_out = message2.seq_out;
            tL_messageService.with_my_score = message2.with_my_score;
            tL_messageService.replyMessage = message2.replyMessage;
            tL_messageService.reqId = message2.reqId;
            tL_messageService.realId = message2.realId;
            tL_messageService.stickerVerified = message2.stickerVerified;
            tL_messageService.isThreadMessage = message2.isThreadMessage;
            tL_messageService.voiceTranscription = message2.voiceTranscription;
            tL_messageService.voiceTranscriptionOpen = message2.voiceTranscriptionOpen;
            tL_messageService.voiceTranscriptionRated = message2.voiceTranscriptionRated;
            tL_messageService.voiceTranscriptionFinal = message2.voiceTranscriptionFinal;
            tL_messageService.voiceTranscriptionForce = message2.voiceTranscriptionForce;
            tL_messageService.voiceTranscriptionId = message2.voiceTranscriptionId;
            tL_messageService.premiumEffectWasPlayed = message2.premiumEffectWasPlayed;
            tL_messageService.originalLanguage = message2.originalLanguage;
            tL_messageService.translatedToLanguage = message2.translatedToLanguage;
            tL_messageService.translatedText = message2.translatedText;
            tL_messageService.replyStory = message2.replyStory;
            message = tL_messageService;
            C = pgb.C(pa7Var);
            if (C != null) {
                message.from_id = peer;
                message.peer_id = peer;
                message.flags &= -5;
                message.fwd_from = null;
            }
            message.voiceTranscriptionOpen = false;
            int i32 = pa7Var.K1;
            pa7 pa7Var22 = new pa7(i32, message, pa7Var.C, xi7.s1(i32).d, xi7.s1(pa7Var.K1).b, null, null, true, true, 0L, true, z, false, 0);
            pa7Var22.M5();
            this.u0.add(pa7Var22);
        }
        this.v0 = null;
        if (this.u0.size() > 1) {
            ka7 ka7Var = new ka7();
            this.v0 = ka7Var;
            ka7Var.d.addAll(this.u0);
            ka7Var.a = ((pa7) this.u0.get(0)).d1();
            ka7Var.a();
        }
        r97 r97Var = new r97(o48Var, context);
        this.s0 = r97Var;
        addView(r97Var, k1f.c(-1.0f, -1));
        s97 s97Var = new s97(o48Var, context, this.F0);
        this.t0 = s97Var;
        s97Var.setAdapter(new v97(o48Var, context, bn0Var, w10Var, z));
        w97 w97Var = new w97(o48Var, (byte) 0);
        w97Var.O = new ls1(o48Var, (byte) 8);
        s97Var.setLayoutManager(w97Var);
        s97Var.i(new ms1((byte) 8));
        r97Var.addView(s97Var, k1f.c(-1.0f, -1));
        if (w10Var != null && w10Var.g) {
            gm3 gm3Var = new gm3(o48Var, (byte) 26);
            sx4 sx4Var2 = new sx4(o48Var, (byte) 18);
            w10Var.b = gm3Var;
            w10Var.c = sx4Var2;
            TextureView textureView = (TextureView) w10Var.a;
            if (textureView != null) {
                gm3Var.a(textureView);
            }
            if (w10Var.d && (sx4Var = (sx4) w10Var.c) != null) {
                sx4Var.a(Integer.valueOf(w10Var.e), Integer.valueOf(w10Var.f));
            }
        }
        k();
    }

    public vd2 getCell() {
        s97 s97Var = this.t0;
        if (s97Var != null) {
            for (int i = 0; i < s97Var.getChildCount(); i++) {
                if (s97Var.getChildAt(i) instanceof vd2) {
                    return (vd2) s97Var.getChildAt(i);
                }
            }
            return null;
        }
        return null;
    }

    @Override
    public final q64 a() {
        return new y97(this, getContext());
    }

    @Override
    public float getBounceScale() {
        return 0.02f;
    }

    @Override
    public ee9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        return new ee9(((getPositionX() * scaleX) - (((getScale() * getMeasuredWidth()) / 2.0f) * scaleX)) - bm.M(35.5f), ((getPositionY() * scaleX) - (((getScale() * getMeasuredHeight()) / 2.0f) * scaleX)) - bm.M(35.5f), (getScale() * getMeasuredWidth() * scaleX) + bm.M(71.0f), (getScale() * getMeasuredHeight() * scaleX) + bm.M(71.0f));
    }

    @Override
    public final void k() {
        setX(getPositionX() - (getMeasuredWidth() / 2.0f));
        setY(getPositionY() - (getMeasuredHeight() / 2.0f));
        m();
        if (this.x0) {
            s();
        }
    }

    @Override
    public final void onMeasure(int r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z97.onMeasure(int, int):void");
    }

    public final float r(RectF rectF) {
        float y;
        float f;
        float f2;
        float M;
        float f3 = 2.1474836E9f;
        float f4 = -2.1474836E9f;
        int i = 0;
        float f5 = 2.1474836E9f;
        float f6 = -2.1474836E9f;
        while (true) {
            s97 s97Var = this.t0;
            if (i < s97Var.getChildCount()) {
                View childAt = s97Var.getChildAt(i);
                boolean z = childAt instanceof vd2;
                r97 r97Var = this.s0;
                if (z) {
                    vd2 vd2Var = (vd2) childAt;
                    if (vd2Var.getMessageObject() != null && vd2Var.getMessageObject().h4() && vd2Var.getPhotoImage() != null) {
                        f = vd2Var.getX() + r97Var.getX() + vd2Var.getPhotoImage().L0;
                        f2 = vd2Var.getPhotoImage().w() + vd2Var.getX() + r97Var.getX();
                        M = vd2Var.getY() + r97Var.getY() + vd2Var.getPhotoImage().M0;
                        y = vd2Var.getPhotoImage().x() + vd2Var.getY() + r97Var.getY();
                    } else {
                        float x = childAt.getX() + r97Var.getX() + vd2Var.getBackgroundDrawableLeft() + bm.M(1.0f);
                        if (this.v0 == null) {
                            x += bm.M(8.0f);
                        }
                        float x2 = ((childAt.getX() + r97Var.getX()) + vd2Var.getBackgroundDrawableRight()) - bm.M(1.66f);
                        float y2 = childAt.getY() + r97Var.getY() + vd2Var.getBackgroundDrawableTop();
                        y = ((childAt.getY() + r97Var.getY()) + vd2Var.getBackgroundDrawableBottom()) - bm.M(1.0f);
                        f = x;
                        f2 = x2;
                        M = bm.M(2.0f) + y2;
                    }
                    f3 = Math.min(Math.min(f3, f), f2);
                    f6 = Math.max(Math.max(f6, f), f2);
                    f5 = Math.min(Math.min(f5, M), y);
                    f4 = Math.max(Math.max(f4, M), y);
                } else if (childAt instanceof pm1) {
                    pm1 pm1Var = (pm1) childAt;
                    if (pm1Var.R()) {
                        float x3 = pm1Var.getX() + r97Var.getX() + pm1Var.getBoundsLeft();
                        float x4 = pm1Var.getX() + r97Var.getX() + pm1Var.getBoundsRight();
                        float y3 = pm1Var.getY() + r97Var.getY();
                        float y4 = pm1Var.getY() + r97Var.getY() + pm1Var.getMeasuredHeight();
                        f3 = Math.min(Math.min(f3, x3), x4);
                        f6 = Math.max(Math.max(f6, x3), x4);
                        f5 = Math.min(Math.min(f5, y3), y4);
                        f4 = Math.max(Math.max(f4, y3), y4);
                    }
                }
                i++;
            } else {
                rectF.set(f3, f5, f6, f4);
                return bm.M(bna.T0);
            }
        }
    }

    public final void s() {
        s97 s97Var = this.t0;
        s97Var.invalidate();
        for (int i = 0; i < s97Var.getChildCount(); i++) {
            s97Var.getChildAt(i).invalidate();
        }
    }

    public void setupTheme(defpackage.pgb r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z97.setupTheme(pgb):void");
    }
}
