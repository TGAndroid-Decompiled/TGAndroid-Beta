package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;
public final class wp2 extends e implements kt5, nu7, za4 {
    public RadialProgressView E;
    public zc0 F;
    public lt5 G;
    public TLRPC.FileLocation H;
    public v8 I;
    public TLRPC.Chat J;
    public TLRPC.ChatFull K;
    public final ce[] L;
    public final up2 M;
    public s45 a;
    public final on0 b;
    public long c;
    public m91 d;
    public whc e;
    public String f;
    public boolean h;
    public boolean n;
    public jd r;
    public vp2 s;
    public k91 w;
    public lf0 x;
    public AnimatorSet y;

    public wp2(Bundle bundle) {
        super(bundle);
        this.b = new on0(0, this, r63.h, 320L, false);
        this.L = new ce[1];
        this.M = new up2(this);
    }

    @Override
    public final void J(float f) {
        RadialProgressView radialProgressView = this.E;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override
    public final void P(boolean z, boolean z2) {
        RadialProgressView radialProgressView = this.E;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(0.0f);
    }

    @Override
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        am.f3(new kj1(this, photoSize2, inputFile, inputFile2, videoSize, d, str, photoSize));
    }

    public final void a0() {
        boolean z;
        if (this.h == this.n && TextUtils.equals(((gu0) this.r.b).getText().toString(), this.f)) {
            z = false;
        } else {
            z = true;
        }
        this.b.a(z, true);
    }

    public final void b0(long j) {
        li7.s1(this.currentAccount).Z2(j, this.c, true, false, new sp2(this, (byte) 0));
    }

    public final void c0() {
        this.H = null;
        li7.s1(this.currentAccount).z(this.c, null, null, null, null, 0.0d, null, null, null, null);
        g0(false, true);
        this.x.n(null, null, this.F, this.J);
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        this.actionBar.setBackButtonDrawable(new oe0(false));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new ii2(this, (byte) 2));
        s45 s45Var = new s45();
        this.a = s45Var;
        s45Var.a(getThemedColor(jwb.d6));
        this.actionBar.T(new tm0(s45Var, s45Var, s45Var), o2e.o(this.resourceProvider), false);
        this.actionBar.R0 = true;
        m91 m91Var = new m91(this, context);
        this.d = m91Var;
        hxb.h(jwb.a7, null, m91Var);
        this.F = new zc0(this.J);
        vp2 vp2Var = new vp2(context);
        this.s = vp2Var;
        vp2Var.a.g(this.J, this.F);
        this.x = this.s.a;
        String l = fi3.l(this.J);
        this.f = l;
        ewb ewbVar = this.resourceProvider;
        jd jdVar = new jd(context, (byte) 15);
        gu0 gu0Var = new gu0(context, (byte) 2);
        jdVar.b = gu0Var;
        hxb.X(gu0Var, jwb.G6, ewbVar);
        hxb.G(gu0Var, jwb.Xc, ewbVar);
        hxb.D(gu0Var, jwb.H6, ewbVar);
        gu0Var.setTextSize(1, 16.0f);
        gu0Var.setMaxLines(Integer.MAX_VALUE);
        gu0Var.setBackground(null);
        gu0Var.setImeOptions(gu0Var.getImeOptions() | 268435456);
        gu0Var.setInputType(gu0Var.getInputType() | 16384);
        gu0Var.setPadding(am.M(4.0f), am.M(10.0f), am.M(4.0f), am.M(11.0f));
        gu0Var.setMinHeight(am.M(50.0f));
        if (jh6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        jdVar.addView(gu0Var, b1f.d(-1, -2.0f, i | 16, 13.0f, 0.0f, 13.0f, 0.0f));
        this.r = jdVar;
        gu0Var.setText(l);
        ((gu0) this.r.b).setSelection(l.length());
        ((gu0) this.r.b).addTextChangedListener(new d7(this, (byte) 14));
        v8 v8Var = new v8(this, context);
        this.I = v8Var;
        hxb.X(v8Var, jwb.Hi, getResourceProvider());
        this.I.setText(jh6.M0(2131745602, null));
        this.I.setTypeface(am.o());
        this.I.setTextSize(1, 14.0f);
        this.I.setGravity(17);
        this.I.setVisibility(8);
        this.I.setPadding(am.M(12.0f), 0, am.M(12.0f), 0);
        this.I.setOnClickListener(new u81(this, (byte) 18));
        n7f.a(this.I);
        this.actionBar.addView(this.I, b1f.d(-2, 56.0f, 85, 0.0f, 0.0f, 12.0f, 0.0f));
        k91 k91Var = new k91(this, context);
        this.w = k91Var;
        this.s.addView(k91Var, b1f.d(72, 72.0f, 81, 0.0f, 0.0f, 0.0f, 28.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.E = radialProgressView;
        radialProgressView.setSize(am.M(30.0f));
        this.E.setProgressColor(-1);
        this.E.setNoProgress(false);
        this.s.addView(this.E, b1f.d(64, 64.0f, 81, 0.0f, 0.0f, 0.0f, 32.0f));
        g0(false, false);
        whc whcVar = new whc(this, new sp2(this, (byte) 1), new tp2(this), new tp2(this));
        this.e = whcVar;
        whcVar.setClipToPadding(false);
        whc whcVar2 = this.e;
        rhc rhcVar = whcVar2.h3;
        rhcVar.r = false;
        rhcVar.s = true;
        whcVar2.y1();
        this.actionBar.setBackground(null);
        this.d.addView(this.e, b1f.c(-1.0f, -1));
        this.d.addView(this.actionBar, b1f.e(-1, -2, 48));
        m91 m91Var2 = this.d;
        tp2 tp2Var = new tp2(this);
        WeakHashMap weakHashMap = qpc.a;
        ipc.i(m91Var2, tp2Var);
        m91 m91Var3 = this.d;
        this.fragmentView = m91Var3;
        return m91Var3;
    }

    public final void d0(ggc ggcVar) {
        TLRPC.Chat M0;
        TLRPC.ChatPhoto chatPhoto;
        int i = ggcVar.d;
        if (i == 140) {
            if (!this.G.g() && (chatPhoto = (M0 = getMessagesController().M0(Long.valueOf(this.c))).photo) != null && chatPhoto.photo_big != null) {
                vs5 vs5Var = null;
                PhotoViewer.r0().T1(null, this, null);
                TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                int i2 = chatPhoto2.dc_id;
                if (i2 != 0) {
                    chatPhoto2.photo_big.dc_id = i2;
                }
                TLRPC.ChatFull chatFull = this.K;
                if (chatFull != null) {
                    TLRPC.Photo photo = chatFull.chat_photo;
                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                        vs5Var = vs5.j(this.K.chat_photo.video_sizes.get(0), this.K.chat_photo);
                    }
                }
                PhotoViewer.r0().m1(null, M0.photo.photo_big, null, vs5Var, null, null, null, 0, this.M, null, 0L, 0L, 0L, true, null, null);
                return;
            }
            return;
        }
        boolean z = true;
        if (i == 141) {
            lt5 lt5Var = this.G;
            if (this.H == null) {
                z = false;
            }
            lt5Var.n(z, new rp2(this, (byte) 0), new h5((byte) 6), 0);
        } else if (i == 142) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", this.c);
            bundle.putInt("type", 1);
            zh2 zh2Var = new zh2(bundle);
            zh2Var.C0(this.K);
            presentFragment(zh2Var);
        } else if (i == 144) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("chat_id", this.c);
            bundle2.putInt("type", 0);
            zh2 zh2Var2 = new zh2(bundle2);
            zh2Var2.C0(this.K);
            presentFragment(zh2Var2);
        } else if (i == 143) {
            Bundle bundle3 = new Bundle();
            bundle3.putLong("community_id", this.c);
            presentFragment(new hq2(bundle3));
        } else if (i == 150) {
            f0(true);
        } else if (i == 151) {
            f0(false);
        } else if (i == 145) {
            ck.r(this, false, this.J, null, false, true, true, false, new tp2(this));
        } else if (i == 146) {
            fr2.e(this.L, this, this.currentAccount, this.J);
        } else {
            Object obj = ggcVar.H;
            if (obj instanceof TLRPC.Chat) {
                presentFragment(hw1.ha(-((TLRPC.Chat) obj).id));
            } else if (obj instanceof TLRPC.User) {
                presentFragment(hw1.ha(((TLRPC.User) obj).id));
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == this.c) {
                this.K = chatFull;
                this.e.h3.O(true);
            }
        }
    }

    @Override
    public final void dismissCurrentDialog() {
        if (this.G.f(this.visibleDialog)) {
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        if (dialog != this.G.c && super.dismissDialogOnPause(dialog)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override
    public final boolean e() {
        return true;
    }

    public final boolean e0(ggc ggcVar, View view) {
        long j;
        boolean v;
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        Object obj = ggcVar.H;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            j = -chat.id;
            boolean V = ve2.V(chat);
            TLRPC.Chat chat2 = this.J;
            if (chat2 != null && (chat.creator || ve2.y(27, chat2))) {
                z = true;
            } else {
                z = false;
            }
            z2 = V;
            v = false;
        } else {
            if (obj instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) obj;
                j = user.id;
                v = rjc.v(user);
                TLRPC.Chat chat3 = this.J;
                if (chat3 != null && ((user.bot && user.bot_can_edit) || ve2.y(27, chat3))) {
                    z = true;
                } else {
                    z = false;
                }
                z2 = false;
            }
            return false;
        }
        boolean z4 = z;
        int b = fr2.b(this.currentAccount, j);
        if (b != 1 && b != 2) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (z4 || z3) {
            uz5 I = uz5.I(this.d, null, view);
            if (v) {
                i = 2131751869;
            } else if (z2) {
                i = 2131751868;
            } else {
                i = 2131751867;
            }
            I.l(2131232432, jh6.M0(i, null), new qp2(this, j, (byte) 1), z3);
            I.m(2131232097, new ln1(this, v, z2, j, (byte) 1), jh6.M0(2131751874, null), z4, true);
            I.Z(this.e.a1(view, true));
            I.c0();
            return true;
        }
        return false;
    }

    public final void f0(boolean z) {
        if (this.n == z) {
            return;
        }
        fa9 fa9Var = (fa9) this.e.I1(151);
        if (fa9Var != null) {
            fa9Var.a(!z);
        }
        fa9 fa9Var2 = (fa9) this.e.I1(150);
        if (fa9Var2 != null) {
            fa9Var2.a(z);
        }
        this.n = z;
        a0();
    }

    public final void g0(boolean z, boolean z2) {
        if (this.E == null) {
            return;
        }
        AnimatorSet animatorSet = this.y;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.y = null;
        }
        if (z2) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.y = animatorSet2;
            RadialProgressView radialProgressView = this.E;
            if (z) {
                radialProgressView.setVisibility(0);
                this.w.setVisibility(0);
                AnimatorSet animatorSet3 = this.y;
                RadialProgressView radialProgressView2 = this.E;
                Property property = View.ALPHA;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(radialProgressView2, property, 1.0f), ObjectAnimator.ofFloat(this.w, property, 1.0f));
            } else {
                Property property2 = View.ALPHA;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(radialProgressView, property2, 0.0f), ObjectAnimator.ofFloat(this.w, property2, 0.0f));
            }
            this.y.setDuration(180L);
            this.y.addListener(new a8((byte) 23, this, z));
            this.y.start();
            return;
        }
        RadialProgressView radialProgressView3 = this.E;
        if (z) {
            radialProgressView3.setAlpha(1.0f);
            this.E.setVisibility(0);
            this.w.setAlpha(1.0f);
            this.w.setVisibility(0);
            return;
        }
        radialProgressView3.setAlpha(0.0f);
        this.E.setVisibility(4);
        this.w.setAlpha(0.0f);
        this.w.setVisibility(4);
    }

    @Override
    public final vk8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return ((gu0) this.r.b).getText().toString();
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        this.G.h(i, i2, intent);
    }

    @Override
    public final boolean onFragmentCreate() {
        boolean z;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        this.c = this.arguments.getLong("community_id", 0L);
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.c));
        this.J = M0;
        if (M0 != null && ((tL_chatBannedRights = M0.default_banned_rights) == null || !tL_chatBannedRights.manage_linked_peers)) {
            z = true;
        } else {
            z = false;
        }
        this.h = z;
        this.n = z;
        this.K = getMessagesController().N0(this.c);
        lt5 lt5Var = new lt5(3, true, true);
        this.G = lt5Var;
        lt5Var.a = this;
        lt5Var.b = this;
        getNotificationCenter().b(this, ru7.V);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ru7.V);
        lt5 lt5Var = this.G;
        if (lt5Var != null) {
            lt5Var.c();
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        this.G.i();
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        this.G.j(i, strArr, iArr);
    }

    @Override
    public final void onResume() {
        super.onResume();
        this.G.k();
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            s45 s45Var = this.a;
            if (s45Var != null) {
                s45Var.a(getThemedColor(jwb.d6));
            }
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.invalidate();
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void q(int i, float f, float f2, ab4 ab4Var) {
        int i2;
        this.I.setAlpha(f);
        this.I.setScaleX(am.U1(0.75f, 1.0f, f));
        this.I.setScaleY(am.U1(0.75f, 1.0f, f));
        v8 v8Var = this.I;
        if (f > 0.0f) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        v8Var.setVisibility(i2);
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        lt5 lt5Var = this.G;
        if (lt5Var != null) {
            lt5Var.f = bundle.getString("path");
        }
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        lt5 lt5Var = this.G;
        if (lt5Var != null && (str = lt5Var.f) != null) {
            bundle.putString("path", str);
        }
        jd jdVar = this.r;
        if (jdVar != null) {
            String obj = ((gu0) jdVar.b).getText().toString();
            if (!obj.isEmpty()) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    @Override
    public final boolean y() {
        return false;
    }

    @Override
    public final void U() {
    }

    @Override
    public final void I(float f, int i) {
    }
}
