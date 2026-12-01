package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class x6a extends zy0 {
    public TLRPC.Chat O1;
    public final TLRPC.User P1;
    public final yd Q1;
    public TLObject R1;
    public final FrameLayout S1;
    public final p6a T1;
    public final r6a U1;
    public final w6a V1;
    public final w6a W1;
    public final w6a X1;
    public final o51 Y1;
    public qec Z1;
    public Context a2;

    public x6a(Activity activity, TLRPC.Chat chat, TLRPC.User user, yd ydVar, atb atbVar) {
        super(2, atbVar, (Context) activity, true);
        this.A1 = gl.M(12.0f);
        this.O0 = true;
        this.O1 = chat;
        this.P1 = user;
        this.R1 = user;
        this.Q1 = ydVar;
        dgc.h(this.a).f();
        FrameLayout frameLayout = new FrameLayout(activity);
        this.S1 = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M = gl.M(20.0f);
        int i = etb.O5;
        ShapeDrawable b0 = etb.b0(M, etb.v0(i, this.H0));
        ytb M2 = cub.M(i);
        frameLayout2.setBackground(b0);
        cub.j(frameLayout2, b0, M2, null, atbVar);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232757);
        int i2 = etb.P5;
        cub.s(imageView, i2, atbVar, PorterDuff.Mode.SRC_IN);
        frameLayout2.addView(imageView, vxe.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        ?? editTextBoldCursor = new EditTextBoldCursor(activity);
        this.T1 = editTextBoldCursor;
        cub.X(editTextBoldCursor, etb.R5, atbVar);
        cub.D(editTextBoldCursor, i2, atbVar);
        editTextBoldCursor.setTextSize(1, 15.0f);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setGravity(112);
        editTextBoldCursor.setClipToPadding(true);
        editTextBoldCursor.setPadding(gl.M(46.0f), 0, gl.M(16.0f), 0);
        editTextBoldCursor.setTranslationY(-gl.M(0.66f));
        editTextBoldCursor.setInputType(editTextBoldCursor.getInputType() | 524288);
        editTextBoldCursor.setImeOptions(33554435);
        editTextBoldCursor.setTextIsSelectable(false);
        editTextBoldCursor.setOnEditorActionListener(new j(this, (byte) 23));
        editTextBoldCursor.addTextChangedListener(new q6a(this));
        editTextBoldCursor.setHint(ue6.M0(2131745475, null));
        frameLayout2.addView((View) editTextBoldCursor, vxe.e(-1, -1, 119));
        frameLayout.addView(frameLayout2, vxe.d(-1, 40.0f, 23, 11.0f, 0.0f, 11.0f, 0.0f));
        ViewGroup viewGroup = this.b;
        int max = Math.max(0, viewGroup.indexOfChild(this.k1));
        float f = this.s0 / gl.p;
        viewGroup.addView(frameLayout, max, vxe.d(-1, 64.0f, 55, f, 0.0f, f, 0.0f));
        ?? frameLayout3 = new FrameLayout(activity);
        this.U1 = frameLayout3;
        ne0 ne0Var = new ne0(activity);
        ne0Var.setImageDrawable(new t69(2131624317, gl.M(130.0f), gl.M(130.0f)));
        frameLayout3.addView(ne0Var, vxe.e(130, 130, 17));
        w6a w6aVar = new w6a(this.a, chat.id, new TLRPC.TL_channelParticipantsAdmins());
        w6aVar.e.add(new n0a(this, (byte) 12));
        this.V1 = w6aVar;
        w6a w6aVar2 = new w6a(this.a, chat.id, new TLRPC.TL_channelParticipantsRecent());
        w6aVar2.e.add(new n0a(this, (byte) 12));
        this.W1 = w6aVar2;
        w6a w6aVar3 = new w6a(this.a, chat.id, new TLRPC.TL_channelParticipantsSearch());
        w6aVar3.e.add(new n0a(this, (byte) 12));
        this.X1 = w6aVar3;
        ub9 ub9Var = this.j1;
        int i3 = this.s0;
        ub9Var.setPadding(i3, 0, i3, gl.M(68.0f));
        this.j1.setClipToPadding(false);
        this.j1.setOnItemClickListener(new l89(this, (byte) 4));
        s6a s6aVar = new s6a(this);
        s6aVar.m = false;
        s6aVar.C = false;
        s6aVar.o(q53.h);
        s6aVar.n(350L);
        this.j1.setItemAnimator(s6aVar);
        this.j1.addOnLayoutChangeListener(new t6a(this));
        this.j1.j(new u6a(this));
        this.b.addView(new v6a(this, getContext()), vxe.e(-1, 68, 87));
        o51 o51Var = new o51(atbVar, getContext(), true);
        o51Var.setRoundRadius(24);
        this.Y1 = o51Var;
        o51Var.setColor(etb.v0(etb.r7, this.H0));
        U0(false);
        ViewGroup viewGroup2 = this.b;
        float f2 = (this.s0 / gl.p) + 10.0f;
        viewGroup2.addView(o51Var, vxe.d(-1, 48.0f, 87, f2, 10.0f, f2, 10.0f));
        o51Var.setOnClickListener(new is8(this, (byte) 20));
        qec qecVar = this.Z1;
        if (qecVar != null) {
            qecVar.O(false);
        }
        w6aVar.b();
        w6aVar2.b();
    }

    @Override
    public final tb9 B0(ub9 ub9Var) {
        qec qecVar = new qec(ub9Var, getContext(), this.a, 0, false, new cn8(this, (byte) 17), this.H0);
        this.Z1 = qecVar;
        return qecVar;
    }

    @Override
    public final CharSequence E0() {
        return ue6.M0(2131754195, null);
    }

    public final void T0(TLRPC.User user, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity) {
        TLRPC.InputCheckPasswordSRP tL_inputCheckPasswordEmpty;
        if (getContext() != null) {
            this.a2 = getContext();
        }
        if (this.a2 != null) {
            if (tL_inputCheckPasswordSRP != null && !ae2.T(this.O1)) {
                e S = LaunchActivity.S();
                if (S == null) {
                    return;
                }
                fg7.s1(this.a).R(this.a2, this.O1.id, S, new nt(this, user, tL_inputCheckPasswordSRP, twoStepVerificationActivity, (byte) 21), null);
                return;
            }
            TLRPC.TL_channels_editCreator tL_channels_editCreator = new TLRPC.TL_channels_editCreator();
            if (ae2.T(this.O1)) {
                TLRPC.TL_inputChannel tL_inputChannel = new TLRPC.TL_inputChannel();
                tL_channels_editCreator.channel = tL_inputChannel;
                TLRPC.Chat chat = this.O1;
                tL_inputChannel.channel_id = chat.id;
                tL_inputChannel.access_hash = chat.access_hash;
            } else {
                tL_channels_editCreator.channel = new TLRPC.TL_inputChannelEmpty();
            }
            if (tL_inputCheckPasswordSRP != null) {
                tL_inputCheckPasswordEmpty = tL_inputCheckPasswordSRP;
            } else {
                tL_inputCheckPasswordEmpty = new TLRPC.TL_inputCheckPasswordEmpty();
            }
            tL_channels_editCreator.password = tL_inputCheckPasswordEmpty;
            tL_channels_editCreator.user_id = fg7.s1(this.a).q1(user);
            ConnectionsManager.getInstance(this.a).sendRequest(tL_channels_editCreator, new tn0(this, tL_inputCheckPasswordSRP, user, twoStepVerificationActivity, tL_channels_editCreator, (byte) 16));
        }
    }

    public final void U0(boolean z) {
        int i;
        int M;
        String str;
        if (ae2.V(this.O1)) {
            i = 2131748749;
        } else {
            i = 2131748740;
        }
        float M2 = gl.M(32.0f);
        o51 o51Var = this.Y1;
        if (o51Var.getWidth() > 0) {
            M = o51Var.getWidth();
        } else {
            M = gl.q.x - gl.M(20.0f);
        }
        float max = Math.max(M2, (M - gl.M(16.0f)) - o51Var.getTextPaint().measureText(ue6.M0(i, null)));
        TLObject tLObject = this.R1;
        if (tLObject instanceof TLRPC.User) {
            str = rgc.l((TLRPC.User) tLObject);
        } else if (tLObject instanceof TLRPC.Chat) {
            str = ((TLRPC.Chat) tLObject).title;
        } else {
            str = "";
        }
        o51Var.i(ue6.a0(null, null, i, TextUtils.ellipsize(str, o51Var.getTextPaint(), max, TextUtils.TruncateAt.MIDDLE)), z, true);
    }

    public final void V0() {
        float f = -gl.M(64.0f);
        int i = 0;
        while (true) {
            ub9 ub9Var = this.j1;
            if (i >= ub9Var.getChildCount()) {
                break;
            }
            View childAt = ub9Var.getChildAt(i);
            if (childAt.getId() == 3) {
                f = childAt.getY();
                break;
            }
            i++;
        }
        this.S1.setTranslationY(f);
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.V1.a();
        this.W1.a();
        this.X1.a();
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            o51 o51Var = this.Y1;
            if (o51Var != null) {
                o51Var.setColor(etb.v0(etb.r7, this.H0));
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }
}
