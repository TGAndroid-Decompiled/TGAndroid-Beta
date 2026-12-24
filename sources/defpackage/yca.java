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
import org.telegram.tlgen.TLMethod_channels_editCreator_layer222;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class yca extends sz0 {
    public TLRPC.Chat O1;
    public final TLRPC.User P1;
    public final be Q1;
    public TLObject R1;
    public final FrameLayout S1;
    public final qca T1;
    public final sca U1;
    public final xca V1;
    public final xca W1;
    public final xca X1;
    public final l61 Y1;
    public jmc Z1;
    public Context a2;

    public yca(Activity activity, TLRPC.Chat chat, TLRPC.User user, be beVar, k0c k0cVar) {
        super(2, k0cVar, (Context) activity, true);
        this.A1 = bm.M(12.0f);
        this.O0 = true;
        this.O1 = chat;
        this.P1 = user;
        this.R1 = user;
        this.Q1 = beVar;
        znc.h(this.a).f();
        FrameLayout frameLayout = new FrameLayout(activity);
        this.S1 = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M = bm.M(20.0f);
        int i = p0c.I5;
        ShapeDrawable Z = p0c.Z(M, p0c.u0(i, this.H0));
        n1c M2 = r1c.M(i);
        frameLayout2.setBackground(Z);
        r1c.j(frameLayout2, Z, M2, null, k0cVar);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232768);
        int i2 = p0c.J5;
        r1c.s(imageView, i2, k0cVar, PorterDuff.Mode.SRC_IN);
        frameLayout2.addView(imageView, o6f.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        ?? editTextBoldCursor = new EditTextBoldCursor(activity);
        this.T1 = editTextBoldCursor;
        r1c.X(editTextBoldCursor, p0c.L5, k0cVar);
        r1c.D(editTextBoldCursor, i2, k0cVar);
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
        editTextBoldCursor.addTextChangedListener(new rca(this));
        editTextBoldCursor.setHint(wi6.M0(2131745347, null));
        frameLayout2.addView((View) editTextBoldCursor, o6f.e(-1, -1, 119));
        frameLayout.addView(frameLayout2, o6f.d(-1, 40.0f, 23, 11.0f, 0.0f, 11.0f, 0.0f));
        ViewGroup viewGroup = this.b;
        int max = Math.max(0, viewGroup.indexOfChild(this.k1));
        float f = this.s0 / bm.p;
        viewGroup.addView(frameLayout, max, o6f.d(-1, 64.0f, 55, f, 0.0f, f, 0.0f));
        ?? frameLayout3 = new FrameLayout(activity);
        this.U1 = frameLayout3;
        mf0 mf0Var = new mf0(activity);
        mf0Var.setImageDrawable(new cd9(2131624319, bm.M(130.0f), bm.M(130.0f)));
        frameLayout3.addView(mf0Var, o6f.e(130, 130, 17));
        xca xcaVar = new xca(this.a, chat.id, new TLRPC.TL_channelParticipantsAdmins());
        xcaVar.e.add(new gx9(this, (byte) 22));
        this.V1 = xcaVar;
        xca xcaVar2 = new xca(this.a, chat.id, new TLRPC.TL_channelParticipantsRecent());
        xcaVar2.e.add(new gx9(this, (byte) 22));
        this.W1 = xcaVar2;
        xca xcaVar3 = new xca(this.a, chat.id, new TLRPC.TL_channelParticipantsSearch());
        xcaVar3.e.add(new gx9(this, (byte) 22));
        this.X1 = xcaVar3;
        bi9 bi9Var = this.j1;
        int i3 = this.s0;
        bi9Var.setPadding(i3, 0, i3, bm.M(68.0f));
        this.j1.setClipToPadding(false);
        this.j1.setOnItemClickListener(new fe9(this, (byte) 5));
        tca tcaVar = new tca(this);
        tcaVar.m = false;
        tcaVar.C = false;
        tcaVar.o(a73.h);
        tcaVar.n(350L);
        this.j1.setItemAnimator(tcaVar);
        this.j1.addOnLayoutChangeListener(new uca(this));
        this.j1.l(new vca(this));
        this.b.addView(new wca(this, getContext()), o6f.e(-1, 68, 87));
        l61 l61Var = new l61(k0cVar, getContext(), true);
        l61Var.setRoundRadius(24);
        this.Y1 = l61Var;
        l61Var.setColor(p0c.u0(p0c.l7, this.H0));
        V0(false);
        ViewGroup viewGroup2 = this.b;
        float f2 = (this.s0 / bm.p) + 10.0f;
        viewGroup2.addView(l61Var, o6f.d(-1, 48.0f, 87, f2, 10.0f, f2, 10.0f));
        l61Var.setOnClickListener(new aw8(this, (byte) 25));
        jmc jmcVar = this.Z1;
        if (jmcVar != null) {
            jmcVar.O(false);
        }
        xcaVar.b();
        xcaVar2.b();
    }

    @Override
    public final ai9 C0(bi9 bi9Var) {
        jmc jmcVar = new jmc(bi9Var, getContext(), this.a, 0, false, new ys8(this, (byte) 18), this.H0);
        this.Z1 = jmcVar;
        return jmcVar;
    }

    @Override
    public final CharSequence F0() {
        return wi6.M0(2131754195, null);
    }

    public final void U0(TLRPC.User user, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity) {
        TLRPC.InputCheckPasswordSRP tL_inputCheckPasswordEmpty;
        if (getContext() != null) {
            this.a2 = getContext();
        }
        if (this.a2 != null) {
            if (tL_inputCheckPasswordSRP != null && !bf2.T(this.O1)) {
                e T = LaunchActivity.T();
                if (T == null) {
                    return;
                }
                pk7.u1(this.a).R(this.a2, this.O1.id, T, new mu(this, user, tL_inputCheckPasswordSRP, twoStepVerificationActivity, (byte) 21), null);
                return;
            }
            TLMethod_channels_editCreator_layer222 tLMethod_channels_editCreator_layer222 = new TLMethod_channels_editCreator_layer222();
            if (bf2.T(this.O1)) {
                TLRPC.TL_inputChannel tL_inputChannel = new TLRPC.TL_inputChannel();
                tLMethod_channels_editCreator_layer222.channel = tL_inputChannel;
                TLRPC.Chat chat = this.O1;
                tL_inputChannel.channel_id = chat.id;
                tL_inputChannel.access_hash = chat.access_hash;
            } else {
                tLMethod_channels_editCreator_layer222.channel = new TLRPC.TL_inputChannelEmpty();
            }
            if (tL_inputCheckPasswordSRP != null) {
                tL_inputCheckPasswordEmpty = tL_inputCheckPasswordSRP;
            } else {
                tL_inputCheckPasswordEmpty = new TLRPC.TL_inputCheckPasswordEmpty();
            }
            tLMethod_channels_editCreator_layer222.password = tL_inputCheckPasswordEmpty;
            tLMethod_channels_editCreator_layer222.user_id = pk7.u1(this.a).s1(user);
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_channels_editCreator_layer222, new po0(this, tL_inputCheckPasswordSRP, user, twoStepVerificationActivity, tLMethod_channels_editCreator_layer222, (byte) 15));
        }
    }

    public final void V0(boolean z) {
        int i;
        int M;
        String str;
        if (bf2.V(this.O1)) {
            i = 2131748672;
        } else {
            i = 2131748663;
        }
        float M2 = bm.M(32.0f);
        l61 l61Var = this.Y1;
        if (l61Var.getWidth() > 0) {
            M = l61Var.getWidth();
        } else {
            M = bm.q.x - bm.M(20.0f);
        }
        float max = Math.max(M2, (M - bm.M(16.0f)) - l61Var.getTextPaint().measureText(wi6.M0(i, null)));
        TLObject tLObject = this.R1;
        if (tLObject instanceof TLRPC.User) {
            str = moc.l((TLRPC.User) tLObject);
        } else if (tLObject instanceof TLRPC.Chat) {
            str = ((TLRPC.Chat) tLObject).title;
        } else {
            str = "";
        }
        l61Var.i(wi6.a0(null, null, i, TextUtils.ellipsize(str, l61Var.getTextPaint(), max, TextUtils.TruncateAt.MIDDLE)), z, true);
    }

    public final void W0() {
        float f = -bm.M(64.0f);
        int i = 0;
        while (true) {
            bi9 bi9Var = this.j1;
            if (i >= bi9Var.getChildCount()) {
                break;
            }
            View childAt = bi9Var.getChildAt(i);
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
            l61 l61Var = this.Y1;
            if (l61Var != null) {
                l61Var.setColor(p0c.u0(p0c.l7, this.H0));
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
