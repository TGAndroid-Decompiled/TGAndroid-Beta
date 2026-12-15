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
public final class xaa extends wz0 {
    public TLRPC.Chat O1;
    public final TLRPC.User P1;
    public final be Q1;
    public TLObject R1;
    public final FrameLayout S1;
    public final paa T1;
    public final raa U1;
    public final waa V1;
    public final waa W1;
    public final waa X1;
    public final o61 Y1;
    public kjc Z1;
    public Context a2;

    public xaa(Activity activity, TLRPC.Chat chat, TLRPC.User user, be beVar, rxb rxbVar) {
        super(2, rxbVar, (Context) activity, true);
        this.A1 = bm.M(12.0f);
        this.O0 = true;
        this.O1 = chat;
        this.P1 = user;
        this.R1 = user;
        this.Q1 = beVar;
        wkc.h(this.a).f();
        FrameLayout frameLayout = new FrameLayout(activity);
        this.S1 = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M = bm.M(20.0f);
        int i = vxb.I5;
        ShapeDrawable Y = vxb.Y(M, vxb.u0(i, this.H0));
        tyb M2 = xyb.M(i);
        frameLayout2.setBackground(Y);
        xyb.j(frameLayout2, Y, M2, null, rxbVar);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232764);
        int i2 = vxb.J5;
        xyb.s(imageView, i2, rxbVar, PorterDuff.Mode.SRC_IN);
        frameLayout2.addView(imageView, x2f.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        ?? editTextBoldCursor = new EditTextBoldCursor(activity);
        this.T1 = editTextBoldCursor;
        xyb.X(editTextBoldCursor, vxb.L5, rxbVar);
        xyb.D(editTextBoldCursor, i2, rxbVar);
        editTextBoldCursor.setTextSize(1, 15.0f);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setGravity(112);
        editTextBoldCursor.setClipToPadding(true);
        editTextBoldCursor.setPadding(bm.M(46.0f), 0, bm.M(16.0f), 0);
        editTextBoldCursor.setTranslationY(-bm.M(0.66f));
        editTextBoldCursor.setInputType(editTextBoldCursor.getInputType() | 524288);
        editTextBoldCursor.setImeOptions(33554435);
        editTextBoldCursor.setTextIsSelectable(false);
        editTextBoldCursor.setOnEditorActionListener(new t6(this, (byte) 24));
        editTextBoldCursor.addTextChangedListener(new qaa(this));
        editTextBoldCursor.setHint(fi6.M0(2131745397, null));
        frameLayout2.addView((View) editTextBoldCursor, x2f.e(-1, -1, 119));
        frameLayout.addView(frameLayout2, x2f.d(-1, 40.0f, 23, 11.0f, 0.0f, 11.0f, 0.0f));
        ViewGroup viewGroup = this.b;
        int max = Math.max(0, viewGroup.indexOfChild(this.k1));
        float f = this.s0 / bm.p;
        viewGroup.addView(frameLayout, max, x2f.d(-1, 64.0f, 55, f, 0.0f, f, 0.0f));
        ?? frameLayout3 = new FrameLayout(activity);
        this.U1 = frameLayout3;
        mf0 mf0Var = new mf0(activity);
        mf0Var.setImageDrawable(new ab9(2131624318, bm.M(130.0f), bm.M(130.0f)));
        frameLayout3.addView(mf0Var, x2f.e(130, 130, 17));
        waa waaVar = new waa(this.a, chat.id, new TLRPC.TL_channelParticipantsAdmins());
        waaVar.e.add(new fv9(this, (byte) 23));
        this.V1 = waaVar;
        waa waaVar2 = new waa(this.a, chat.id, new TLRPC.TL_channelParticipantsRecent());
        waaVar2.e.add(new fv9(this, (byte) 23));
        this.W1 = waaVar2;
        waa waaVar3 = new waa(this.a, chat.id, new TLRPC.TL_channelParticipantsSearch());
        waaVar3.e.add(new fv9(this, (byte) 23));
        this.X1 = waaVar3;
        ag9 ag9Var = this.j1;
        int i3 = this.s0;
        ag9Var.setPadding(i3, 0, i3, bm.M(68.0f));
        this.j1.setClipToPadding(false);
        this.j1.setOnItemClickListener(new dc9(this, (byte) 5));
        saa saaVar = new saa(this);
        saaVar.m = false;
        saaVar.C = false;
        saaVar.o(f73.h);
        saaVar.n(350L);
        this.j1.setItemAnimator(saaVar);
        this.j1.addOnLayoutChangeListener(new taa(this));
        this.j1.k(new uaa(this));
        this.b.addView(new vaa(this, getContext()), x2f.e(-1, 68, 87));
        o61 o61Var = new o61(rxbVar, getContext(), true);
        o61Var.setRoundRadius(24);
        this.Y1 = o61Var;
        o61Var.setColor(vxb.u0(vxb.l7, this.H0));
        U0(false);
        ViewGroup viewGroup2 = this.b;
        float f2 = (this.s0 / bm.p) + 10.0f;
        viewGroup2.addView(o61Var, x2f.d(-1, 48.0f, 87, f2, 10.0f, f2, 10.0f));
        o61Var.setOnClickListener(new mu8(this, (byte) 24));
        kjc kjcVar = this.Z1;
        if (kjcVar != null) {
            kjcVar.O(false);
        }
        waaVar.b();
        waaVar2.b();
    }

    @Override
    public final zf9 B0(ag9 ag9Var) {
        kjc kjcVar = new kjc(ag9Var, getContext(), this.a, 0, false, new cr8(this, (byte) 18), this.H0);
        this.Z1 = kjcVar;
        return kjcVar;
    }

    @Override
    public final CharSequence E0() {
        return fi6.M0(2131754195, null);
    }

    public final void T0(TLRPC.User user, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity) {
        TLRPC.InputCheckPasswordSRP tL_inputCheckPasswordEmpty;
        if (getContext() != null) {
            this.a2 = getContext();
        }
        if (this.a2 != null) {
            if (tL_inputCheckPasswordSRP != null && !bf2.T(this.O1)) {
                e S = LaunchActivity.S();
                if (S == null) {
                    return;
                }
                ij7.s1(this.a).R(this.a2, this.O1.id, S, new mu(this, user, tL_inputCheckPasswordSRP, twoStepVerificationActivity, (byte) 21), null);
                return;
            }
            TLRPC.TL_channels_editCreator tL_channels_editCreator = new TLRPC.TL_channels_editCreator();
            if (bf2.T(this.O1)) {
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
            tL_channels_editCreator.user_id = ij7.s1(this.a).q1(user);
            ConnectionsManager.getInstance(this.a).sendRequest(tL_channels_editCreator, new ro0(this, tL_inputCheckPasswordSRP, user, twoStepVerificationActivity, tL_channels_editCreator, (byte) 16));
        }
    }

    public final void U0(boolean z) {
        int i;
        int M;
        String str;
        if (bf2.V(this.O1)) {
            i = 2131748721;
        } else {
            i = 2131748712;
        }
        float M2 = bm.M(32.0f);
        o61 o61Var = this.Y1;
        if (o61Var.getWidth() > 0) {
            M = o61Var.getWidth();
        } else {
            M = bm.q.x - bm.M(20.0f);
        }
        float max = Math.max(M2, (M - bm.M(16.0f)) - o61Var.getTextPaint().measureText(fi6.M0(i, null)));
        TLObject tLObject = this.R1;
        if (tLObject instanceof TLRPC.User) {
            str = klc.l((TLRPC.User) tLObject);
        } else if (tLObject instanceof TLRPC.Chat) {
            str = ((TLRPC.Chat) tLObject).title;
        } else {
            str = "";
        }
        o61Var.i(fi6.a0(null, null, i, TextUtils.ellipsize(str, o61Var.getTextPaint(), max, TextUtils.TruncateAt.MIDDLE)), z, true);
    }

    public final void V0() {
        float f = -bm.M(64.0f);
        int i = 0;
        while (true) {
            ag9 ag9Var = this.j1;
            if (i >= ag9Var.getChildCount()) {
                break;
            }
            View childAt = ag9Var.getChildAt(i);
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
            o61 o61Var = this.Y1;
            if (o61Var != null) {
                o61Var.setColor(vxb.u0(vxb.l7, this.H0));
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
