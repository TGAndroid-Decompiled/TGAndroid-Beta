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
public final class xp2 extends e implements lt5, zu7, ab4 {
    public RadialProgressView E;
    public zc0 F;
    public mt5 G;
    public TLRPC.FileLocation H;
    public v8 I;
    public TLRPC.Chat J;
    public TLRPC.ChatFull K;
    public final de[] L;
    public final vp2 M;
    public s45 a;
    public final nn0 b;
    public long c;
    public m91 d;
    public gic e;
    public String f;
    public boolean h;
    public boolean n;
    public kd r;
    public wp2 s;
    public k91 w;
    public lf0 x;
    public AnimatorSet y;

    public xp2(Bundle bundle) {
        super(bundle);
        this.b = new nn0(0, this, t63.h, 320L, false);
        this.L = new de[1];
        this.M = new vp2(this);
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
        bm.f3(new jj1(this, photoSize2, inputFile, inputFile2, videoSize, d, str, photoSize));
    }

    public final void Z() {
        boolean z;
        if (this.h == this.n && TextUtils.equals(((gu0) this.r.b).getText().toString(), this.f)) {
            z = false;
        } else {
            z = true;
        }
        this.b.a(z, true);
    }

    public final void a0(long j) {
        xi7.s1(this.currentAccount).Z2(j, this.c, true, false, new tp2(this, (byte) 0));
    }

    public final void b0() {
        this.H = null;
        xi7.s1(this.currentAccount).z(this.c, null, null, null, null, 0.0d, null, null, null, null);
        f0(false, true);
        this.x.n(null, null, this.F, this.J);
    }

    public final void c0(sgc sgcVar) {
        TLRPC.Chat M0;
        TLRPC.ChatPhoto chatPhoto;
        int i = sgcVar.d;
        if (i == 140) {
            if (!this.G.g() && (chatPhoto = (M0 = getMessagesController().M0(Long.valueOf(this.c))).photo) != null && chatPhoto.photo_big != null) {
                ws5 ws5Var = null;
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
                        ws5Var = ws5.j(this.K.chat_photo.video_sizes.get(0), this.K.chat_photo);
                    }
                }
                PhotoViewer.r0().m1(null, M0.photo.photo_big, null, ws5Var, null, null, null, 0, this.M, null, 0L, 0L, 0L, true, null, null);
                return;
            }
            return;
        }
        boolean z = true;
        if (i == 141) {
            mt5 mt5Var = this.G;
            if (this.H == null) {
                z = false;
            }
            mt5Var.n(z, new sp2(this, (byte) 0), new h5((byte) 6), 0);
        } else if (i == 142) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", this.c);
            bundle.putInt("type", 1);
            ai2 ai2Var = new ai2(bundle);
            ai2Var.B0(this.K);
            presentFragment(ai2Var);
        } else if (i == 144) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("chat_id", this.c);
            bundle2.putInt("type", 0);
            ai2 ai2Var2 = new ai2(bundle2);
            ai2Var2.B0(this.K);
            presentFragment(ai2Var2);
        } else if (i == 143) {
            Bundle bundle3 = new Bundle();
            bundle3.putLong("community_id", this.c);
            presentFragment(new iq2(bundle3));
        } else if (i == 150) {
            e0(true);
        } else if (i == 151) {
            e0(false);
        } else if (i == 145) {
            dk.r(this, false, this.J, null, false, true, true, false, new up2(this));
        } else if (i == 146) {
            gr2.e(this.L, this, this.currentAccount, this.J);
        } else {
            Object obj = sgcVar.H;
            if (obj instanceof TLRPC.Chat) {
                presentFragment(kw1.ga(-((TLRPC.Chat) obj).id));
            } else if (obj instanceof TLRPC.User) {
                presentFragment(kw1.ga(((TLRPC.User) obj).id));
            }
        }
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        this.actionBar.setBackButtonDrawable(new oe0(false));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new op2(this, (byte) 1));
        s45 s45Var = new s45();
        this.a = s45Var;
        s45Var.a(getThemedColor(nwb.d6));
        this.actionBar.T(new sm0(s45Var, s45Var, s45Var), v2e.o(this.resourceProvider), false);
        this.actionBar.R0 = true;
        m91 m91Var = new m91(this, context);
        this.d = m91Var;
        lxb.h(nwb.a7, null, m91Var);
        this.F = new zc0(this.J);
        wp2 wp2Var = new wp2(context);
        this.s = wp2Var;
        wp2Var.a.g(this.J, this.F);
        this.x = this.s.a;
        String l = gi3.l(this.J);
        this.f = l;
        iwb iwbVar = this.resourceProvider;
        kd kdVar = new kd(context, (byte) 15);
        gu0 gu0Var = new gu0(context, (byte) 2);
        kdVar.b = gu0Var;
        lxb.X(gu0Var, nwb.G6, iwbVar);
        lxb.G(gu0Var, nwb.Xc, iwbVar);
        lxb.D(gu0Var, nwb.H6, iwbVar);
        gu0Var.setTextSize(1, 16.0f);
        gu0Var.setMaxLines(Integer.MAX_VALUE);
        gu0Var.setBackground(null);
        gu0Var.setImeOptions(gu0Var.getImeOptions() | 268435456);
        gu0Var.setInputType(gu0Var.getInputType() | 16384);
        gu0Var.setPadding(bm.M(4.0f), bm.M(10.0f), bm.M(4.0f), bm.M(11.0f));
        gu0Var.setMinHeight(bm.M(50.0f));
        if (kh6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        kdVar.addView(gu0Var, k1f.d(-1, -2.0f, i | 16, 13.0f, 0.0f, 13.0f, 0.0f));
        this.r = kdVar;
        gu0Var.setText(l);
        ((gu0) this.r.b).setSelection(l.length());
        ((gu0) this.r.b).addTextChangedListener(new d7(this, (byte) 15));
        v8 v8Var = new v8(this, context);
        this.I = v8Var;
        lxb.X(v8Var, nwb.Hi, getResourceProvider());
        this.I.setText(kh6.M0(2131745610, null));
        this.I.setTypeface(bm.o());
        this.I.setTextSize(1, 14.0f);
        this.I.setGravity(17);
        this.I.setVisibility(8);
        this.I.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        this.I.setOnClickListener(new u81(this, (byte) 18));
        w7f.a(this.I);
        this.actionBar.addView(this.I, k1f.d(-2, 56.0f, 85, 0.0f, 0.0f, 12.0f, 0.0f));
        k91 k91Var = new k91(this, context);
        this.w = k91Var;
        this.s.addView(k91Var, k1f.d(72, 72.0f, 81, 0.0f, 0.0f, 0.0f, 28.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.E = radialProgressView;
        radialProgressView.setSize(bm.M(30.0f));
        this.E.setProgressColor(-1);
        this.E.setNoProgress(false);
        this.s.addView(this.E, k1f.d(64, 64.0f, 81, 0.0f, 0.0f, 0.0f, 32.0f));
        f0(false, false);
        gic gicVar = new gic(this, new tp2(this, (byte) 1), new up2(this), new up2(this));
        this.e = gicVar;
        gicVar.setClipToPadding(false);
        gic gicVar2 = this.e;
        bic bicVar = gicVar2.h3;
        bicVar.r = false;
        bicVar.s = true;
        gicVar2.y1();
        this.actionBar.setBackground(null);
        this.d.addView(this.e, k1f.c(-1.0f, -1));
        this.d.addView(this.actionBar, k1f.e(-1, -2, 48));
        m91 m91Var2 = this.d;
        up2 up2Var = new up2(this);
        WeakHashMap weakHashMap = aqc.a;
        spc.i(m91Var2, up2Var);
        m91 m91Var3 = this.d;
        this.fragmentView = m91Var3;
        return m91Var3;
    }

    public final boolean d0(sgc sgcVar, View view) {
        long j;
        boolean v;
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        Object obj = sgcVar.H;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            j = -chat.id;
            boolean V = we2.V(chat);
            TLRPC.Chat chat2 = this.J;
            if (chat2 != null && (chat.creator || we2.y(27, chat2))) {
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
                v = bkc.v(user);
                TLRPC.Chat chat3 = this.J;
                if (chat3 != null && ((user.bot && user.bot_can_edit) || we2.y(27, chat3))) {
                    z = true;
                } else {
                    z = false;
                }
                z2 = false;
            }
            return false;
        }
        boolean z4 = z;
        int b = gr2.b(this.currentAccount, j);
        if (b != 1 && b != 2) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (z4 || z3) {
            wz5 I = wz5.I(this.d, null, view);
            if (v) {
                i = 2131751868;
            } else if (z2) {
                i = 2131751867;
            } else {
                i = 2131751866;
            }
            I.l(2131232432, kh6.M0(i, null), new rp2(this, j, (byte) 1), z3);
            I.m(2131232097, new on1(this, v, z2, j, (byte) 1), kh6.M0(2131751873, null), z4, true);
            I.Z(this.e.a1(view, true));
            I.c0();
            return true;
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.V) {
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

    public final void e0(boolean z) {
        if (this.n == z) {
            return;
        }
        oa9 oa9Var = (oa9) this.e.I1(151);
        if (oa9Var != null) {
            oa9Var.a(!z);
        }
        oa9 oa9Var2 = (oa9) this.e.I1(150);
        if (oa9Var2 != null) {
            oa9Var2.a(z);
        }
        this.n = z;
        Z();
    }

    public final void f0(boolean z, boolean z2) {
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
    public final el8 getCloseIntoObject() {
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
        mt5 mt5Var = new mt5(3, true, true);
        this.G = mt5Var;
        mt5Var.a = this;
        mt5Var.b = this;
        getNotificationCenter().b(this, dv7.V);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, dv7.V);
        mt5 mt5Var = this.G;
        if (mt5Var != null) {
            mt5Var.c();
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
                s45Var.a(getThemedColor(nwb.d6));
            }
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.invalidate();
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        mt5 mt5Var = this.G;
        if (mt5Var != null) {
            mt5Var.f = bundle.getString("path");
        }
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        mt5 mt5Var = this.G;
        if (mt5Var != null && (str = mt5Var.f) != null) {
            bundle.putString("path", str);
        }
        kd kdVar = this.r;
        if (kdVar != null) {
            String obj = ((gu0) kdVar.b).getText().toString();
            if (!obj.isEmpty()) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    @Override
    public final void t(int i, float f, float f2, bb4 bb4Var) {
        int i2;
        this.I.setAlpha(f);
        this.I.setScaleX(bm.U1(0.75f, 1.0f, f));
        this.I.setScaleY(bm.U1(0.75f, 1.0f, f));
        v8 v8Var = this.I;
        if (f > 0.0f) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        v8Var.setVisibility(i2);
    }

    @Override
    public final boolean y() {
        return false;
    }

    @Override
    public final void U() {
    }

    @Override
    public final void D(float f, int i) {
    }
}
