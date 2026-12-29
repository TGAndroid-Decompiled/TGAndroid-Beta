package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import j$.util.Objects;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.NumberTextView;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public class xxe extends e implements ax7, p02, xq6 {
    public static final HashSet v1 = new HashSet();
    public final boolean A0;
    public final boolean B0;
    public String C0;
    public boolean D0;
    public HashSet E0;
    public boolean F0;
    public boolean G0;
    public byte H;
    public p42 H0;
    public boolean I;
    public oxe I0;
    public bxe J;
    public FrameLayout J0;
    public boolean K;
    public sa1 K0;
    public boolean L;
    public oe2 L0;
    public boolean M;
    public mxe M0;
    public dxb N;
    public boolean N0;
    public boolean O;
    public hg9 O0;
    public v8f P;
    public an3 P0;
    public boolean Q;
    public an3 Q0;
    public kxe R;
    public boolean R0;
    public dxe S;
    public final cp S0;
    public wxe T;
    public vv8 T0;
    public a8 U;
    public long U0;
    public a8 V;
    public u02 V0;
    public a8 W;
    public float W0;
    public a8 X;
    public boolean X0;
    public a8 Y;
    public dn3 Y0;
    public boolean Z;
    public final boolean Z0;
    public final long a;
    public float a0;
    public ImageView a1;
    public final ArrayList b;
    public ujd b0;
    public float b1;
    public int c;
    public long c0;
    public ValueAnimator c1;
    public gxe d;
    public boolean d0;
    public boolean d1;
    public c3b e;
    public final HashSet e0;
    public pjf e1;
    public v92 f;
    public boolean f0;
    public boolean f1;
    public NumberTextView g0;
    public uxe g1;
    public ru4 h;
    public r7 h0;
    public boolean h1;
    public r7 i0;
    public int i1;
    public r7 j0;
    public int j1;
    public r7 k0;
    public int k1;
    public r7 l0;
    public final ju3 l1;
    public r7 m0;
    public final e75 m1;
    public awe n;
    public a8 n0;
    public final e75 n1;
    public a8 o0;
    public final a75 o1;
    public a8 p0;
    public final kn0 p1;
    public r7 q0;
    public fif q1;
    public final pxe r;
    public RadialProgressView r0;
    public final ArrayList r1;
    public final wwe s;
    public sn8 s0;
    public final RectF s1;
    public r7 t0;
    public final RectF t1;
    public r7 u0;
    public int u1;
    public txe v0;
    public yxe w;
    public boolean w0;
    public gl3 x;
    public final boolean x0;
    public int y;
    public final boolean y0;
    public final boolean z0;

    public xxe(Bundle bundle) {
        super(bundle);
        this.b = new ArrayList();
        this.r = new pxe(this);
        this.y = 0;
        this.I = true;
        this.K = true;
        this.Z = true;
        this.a0 = 0.0f;
        this.e0 = new HashSet();
        this.F0 = false;
        this.S0 = new cp(new int[]{ex7.z5});
        this.W0 = 1.0f;
        ArrayList arrayList = new ArrayList();
        this.r1 = arrayList;
        RectF rectF = new RectF();
        this.s1 = rectF;
        RectF rectF2 = new RectF();
        this.t1 = rectF2;
        arrayList.add(rectF);
        arrayList.add(rectF2);
        long j = this.arguments.getLong("chat_id", 0L);
        this.a = j;
        this.x0 = this.arguments.getBoolean("for_select", false);
        this.y0 = this.arguments.getBoolean("forward_to", false);
        this.B0 = this.arguments.getBoolean("bot_share_to", false);
        this.z0 = this.arguments.getBoolean("quote", false);
        this.A0 = this.arguments.getBoolean("reply_to", false);
        this.C0 = this.arguments.getString("voicechat", null);
        this.D0 = this.arguments.getBoolean("videochat", false);
        this.s = getMessagesController().m4;
        this.Z0 = !zt6.y("topics_end_reached_", j, getUserConfig().j(), false);
        a75 a75Var = new a75();
        this.o1 = a75Var;
        a75Var.a(getThemedColor(yle.X5));
        if (Build.VERSION.SDK_INT >= 31) {
            this.l1 = new ju3(false);
            this.m1 = new e75(null);
            e75 e75Var = new e75(null);
            this.n1 = e75Var;
            kn0 kn0Var = new kn0(e75Var, e75Var, e75Var);
            this.p1 = kn0Var;
            kn0Var.k = true;
            return;
        }
        this.l1 = null;
        this.m1 = null;
        this.n1 = null;
        this.p1 = new kn0(a75Var, a75Var, a75Var);
    }

    public static e N0(mk7 mk7Var, cn7 cn7Var, Bundle bundle) {
        long j = bundle.getLong("chat_id");
        if (j != 0) {
            g0c U0 = mk7Var.U0(-j);
            if (U0 != null && U0.view_forum_as_messages) {
                return new yv1(bundle);
            }
            dxb P0 = mk7Var.P0(j);
            if (P0 == null) {
                P0 = cn7Var.J0(j, true, new CountDownLatch(1), false, false, 0);
            }
            if (P0 != null && P0.view_forum_as_messages) {
                return new yv1(bundle);
            }
        }
        return new xxe(bundle);
    }

    public static e O0(LaunchActivity launchActivity, Bundle bundle) {
        return N0(mk7.w1(launchActivity.S), cn7.c0(launchActivity.S), bundle);
    }

    public static void U0(defpackage.yv1 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xxe.U0(yv1):void");
    }

    public static int y0(xxe xxeVar) {
        return xxeVar.currentAccount;
    }

    @Override
    public final e75 F() {
        return this.n1;
    }

    public final void F0(boolean z) {
        float f;
        boolean z2;
        ul3 ul3Var;
        this.w0 = z;
        ValueAnimator valueAnimator = this.c1;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.c1.cancel();
        }
        if (this.e1 == null) {
            pjf l = this.v0.l(8, false);
            this.e1 = l;
            if (this.Q0 != null) {
                ane.h(yle.X5, getResourceProvider(), l);
            }
            this.e.addView(this.e1, euh.c(44.0f, -1));
        }
        float f2 = this.a0;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.c1 = ValueAnimator.ofFloat(f2, f);
        nm.Y3(this.v0, false, 1.0f, true, true);
        an3 an3Var = this.Q0;
        if (an3Var != null && (ul3Var = an3Var.K3) != null) {
            ul3Var.Q = !z;
        }
        if (!z && this.v0.getVisibility() == 0 && this.v0.getAlpha() == 1.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.d1 = z2;
        this.c1.addUpdateListener(new jib(this, (byte) 13));
        this.v0.setVisibility(0);
        if (!z) {
            this.u0.setVisibility(0);
        } else {
            nm.a3(getParentActivity(), this.classGuid);
            c1(false);
        }
        this.c1.addListener(new ixe(this, z, (byte) 0));
        this.c1.setDuration(200L);
        this.c1.setInterpolator(i63.f);
        this.c1.start();
        ex7.e().k(ex7.A4, Boolean.TRUE);
    }

    public final void G0() {
        ju3 ju3Var;
        View view;
        a aVar;
        float f;
        int i;
        if (Build.VERSION.SDK_INT >= 31 && (ju3Var = this.l1) != null) {
            int M = nm.M(48.0f);
            int M2 = nm.M(48.0f) + ((int) this.Y0.c(nm.M(14.0f)));
            an3 an3Var = this.Q0;
            if (an3Var != null) {
                view = an3Var.fragmentView;
                aVar = an3Var.getActionBar();
            } else {
                view = this.fragmentView;
                aVar = this.actionBar;
            }
            int measuredHeight = (view.getMeasuredHeight() - this.k1) - nm.M(8.0f);
            this.s1.set(0.0f, -M, view.getMeasuredWidth(), aVar.getMeasuredHeight() + M + M2);
            RectF rectF = this.t1;
            rectF.set(0.0f, measuredHeight - nm.M(56.0f), view.getMeasuredWidth(), measuredHeight);
            if (tuh.e(262144)) {
                f = 0.0f;
            } else {
                f = -nm.M(48.0f);
            }
            rectF.inset(0.0f, f);
            if (this.Q0 != null) {
                i = 2;
            } else {
                i = 1;
            }
            ju3Var.g(i, this.r1);
            ju3Var.e(this.q1, view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }

    public final void H0() {
        bxe bxeVar;
        wwe wweVar = this.s;
        long j = this.a;
        if (!wweVar.f(j) && (bxeVar = this.J) != null) {
            int M0 = bxeVar.M0();
            if (this.b.isEmpty() || M0 >= this.r.b() - 5) {
                wweVar.p(j);
            }
            J0();
        }
    }

    @Override
    public final uwa I() {
        return this.d;
    }

    public final void I0(boolean z) {
        String str;
        mk7 messagesController = getMessagesController();
        long j = this.a;
        bxb O0 = messagesController.O0(Long.valueOf(j));
        dxb P0 = getMessagesController().P0(j);
        oe2 oe2Var = this.L0;
        if (oe2Var != null && ((str = this.C0) != null || this.D0)) {
            ulf.l(O0, str, false, Boolean.valueOf(!oe2Var.b.rtmp_stream), getParentActivity(), this, getAccountInstance());
            this.C0 = null;
            this.D0 = false;
        } else if (this.C0 != null && z && P0 != null && P0.call == null && this.fragmentView != null && getParentActivity() != null) {
            eu2.v(null, 2131748549, v41.b0(this), 2131624098, 36);
            this.C0 = null;
        }
    }

    public final void J0() {
        boolean z;
        wwe wweVar = this.s;
        sp6 sp6Var = wweVar.a;
        LongSparseIntArray longSparseIntArray = wweVar.c;
        long j = this.a;
        if (longSparseIntArray.get(j, 0) == 1 && (sp6Var.f(j) == null || ((ArrayList) sp6Var.f(j)).isEmpty())) {
            z = true;
        } else {
            z = false;
        }
        this.N0 = z;
        if (this.H0 != null) {
            ArrayList arrayList = this.b;
            if (arrayList.size() == 0 || (arrayList.size() == 1 && ((qxe) arrayList.get(0)).c != null && ((qxe) arrayList.get(0)).c.id == 1)) {
                this.H0.e(this.N0, this.fragmentBeginToShow);
            }
        }
        kxe kxeVar = this.R;
        if (kxeVar != null) {
            kxeVar.R0(kxeVar.E1());
        }
        c1(true);
    }

    public final void K0() {
        int i;
        float f;
        float f2;
        an3 an3Var = this.Q0;
        float f3 = 0.0f;
        if (an3Var != null) {
            int M = nm.M(14.0f);
            dn3 dn3Var = an3Var.O1;
            if (dn3Var != null) {
                f = dn3Var.c(M);
            } else {
                f = 0.0f;
            }
            float f4 = f + 0.0f;
            dn3 dn3Var2 = this.Y0;
            if (dn3Var2 != null) {
                float M2 = nm.M(7.0f);
                dn3 dn3Var3 = this.Q0.O1;
                if (dn3Var3 != null) {
                    f2 = dn3Var3.getMetadata().c.a;
                } else {
                    f2 = 0.0f;
                }
                dn3Var2.setTranslationY(f4 - (f2 * M2));
                dn3 dn3Var4 = this.Y0;
                int M3 = nm.M(14.0f);
                int M4 = nm.M(7.0f);
                dn3 dn3Var5 = this.Q0.O1;
                if (dn3Var5 != null) {
                    f3 = dn3Var5.getMetadata().c.a;
                }
                f3 = dn3Var4.c(nm.Y1(f3, M3, M4)) + f4;
            } else {
                f3 = f4;
            }
        } else {
            dn3 dn3Var6 = this.Y0;
            if (dn3Var6 != null) {
                f3 = 0.0f + dn3Var6.c(nm.M(14.0f));
            }
        }
        int i2 = this.k1 + this.i1;
        if (this.Z) {
            i = nm.M(51.0f);
        } else {
            i = 0;
        }
        this.R.setPadding(0, (int) f3, 0, i2 + i);
    }

    public final void L0() {
        this.e0.clear();
        this.actionBar.C();
        nm.a4(this.R);
        d1();
    }

    public final void M0(HashSet hashSet, Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String J0 = fj6.J0(hashSet.size(), "DeleteTopics");
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = J0;
        ArrayList arrayList = new ArrayList(hashSet);
        if (hashSet.size() == 1) {
            zeVar.X = fj6.a0(null, null, 2131751421, this.s.g(this.a, ((Integer) arrayList.get(0)).intValue()).title);
        } else {
            zeVar.X = fj6.M0(2131751420, null);
        }
        alertDialog$Builder.j(fj6.M0(2131751521, null), new yu(this, hashSet, arrayList, runnable, (byte) 27));
        alertDialog$Builder.g(fj6.M0(2131752532, null), new rfe((byte) 29));
        zeVar.show();
        TextView textView = (TextView) zeVar.d(-1);
        if (textView != null) {
            ane.X(textView, yle.k7, getResourceProvider());
        }
    }

    public final void P0(boolean z, boolean z2) {
        boolean z3 = true;
        this.h.e(!z, (this.fragmentBeginToShow && z2) ? false : false);
    }

    @Override
    public final boolean Q() {
        return false;
    }

    public final void Q0(View view) {
        long j;
        if (getParentLayout() != null && !((ActionBarLayout) getParentLayout()).w() && (view instanceof uxe)) {
            TLRPC.TL_forumTopic tL_forumTopic = ((uxe) view).Q;
            mk7 messagesController = getMessagesController();
            long j2 = this.a;
            long j3 = -j2;
            boolean F2 = messagesController.F2(j3);
            if (tL_forumTopic == null) {
                j = 0;
            } else if (F2) {
                j = gj3.n(tL_forumTopic.from_id);
            } else {
                j = tL_forumTopic.id;
            }
            if (this.x0) {
                yxe yxeVar = this.w;
                if (yxeVar != null) {
                    aye ayeVar = yxeVar.a;
                    Bundle bundle = new Bundle();
                    dye dyeVar = ayeVar.a;
                    bundle.putLong("dialog_id", dyeVar.c);
                    bundle.putLong("topic_id", tL_forumTopic.id);
                    bundle.putBoolean("exception", true);
                    j59 j59Var = new j59(bundle, null);
                    j59Var.s = new hv9(ayeVar, tL_forumTopic, (byte) 21);
                    dyeVar.presentFragment(j59Var);
                }
                an3 an3Var = this.P0;
                if (an3Var != null) {
                    an3Var.r3(j3, j, true, this);
                }
            } else if (this.e0.size() > 0) {
                Z0(view);
            } else {
                if (this.inPreviewMode && nm.S1()) {
                    for (e eVar : getParentLayout().getFragmentStack()) {
                        if (eVar instanceof an3) {
                            an3 an3Var2 = (an3) eVar;
                            if (an3Var2.R3()) {
                                bn7 bn7Var = an3Var2.u2;
                                if (bn7Var.a == j3 && bn7Var.b == j) {
                                    return;
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                    this.U0 = j;
                    h1(false, false);
                }
                lt4.m(this, j2, tL_forumTopic, 0);
            }
        }
    }

    public final boolean R0(View view, float f) {
        if (this.x0 || getParentLayout() == null || ((ActionBarLayout) getParentLayout()).w()) {
            return false;
        }
        if (!this.actionBar.D() && !nm.S1() && (view instanceof uxe)) {
            uxe uxeVar = (uxe) view;
            if (uxeVar.Z(f)) {
                Y0(uxeVar);
                this.R.P0(true);
                this.R.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                return false;
            }
        }
        Z0(view);
        try {
            view.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        return true;
    }

    @Override
    public final long S() {
        return 0L;
    }

    public final boolean S0(TLRPC.TL_error tL_error) {
        if (tL_error == null || !"INVITE_REQUEST_SENT".equals(tL_error.text)) {
            return true;
        }
        SharedPreferences.Editor edit = mk7.w1(this.currentAccount).c4.edit();
        edit.putLong("dialog_join_requested_time_" + (-this.a), System.currentTimeMillis()).commit();
        Activity parentActivity = getParentActivity();
        boolean V = qe2.V(e());
        int i = h36.s1;
        h36.A0(parentActivity, this, v41.b0(this), V);
        a1(true);
        return false;
    }

    public final void T0(boolean z) {
        int i;
        bxb e;
        TLRPC.ChatPhoto chatPhoto;
        if (z && (e = e()) != null && ((chatPhoto = e.photo) == null || (chatPhoto instanceof TLRPC.TL_chatPhotoEmpty))) {
            z = false;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", this.a);
        ProfileActivity profileActivity = new ProfileActivity(bundle, this.f.getSharedMediaPreloader());
        profileActivity.O3(this.N);
        if (this.fragmentView.getMeasuredHeight() > this.fragmentView.getMeasuredWidth() && this.f.getAvatarImageView().getImageReceiver().B() && z) {
            i = 2;
        } else {
            i = 1;
        }
        profileActivity.V3(i);
        presentFragment(profileActivity);
    }

    public final void V0(int i) {
        int i2;
        int i3;
        if (this.Q != i) {
            this.Q = i;
            v8f v8fVar = this.P;
            if (i == 0) {
                i2 = yle.mf;
            } else {
                i2 = yle.k7;
            }
            v8fVar.setTextColorKey(i2);
            ImageView imageView = this.a1;
            if (i == 1) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            imageView.setVisibility(i3);
            a1(false);
        }
    }

    public final void W0(boolean z) {
        if (apa.o() == 0) {
            return;
        }
        gxe gxeVar = this.d;
        if (gxeVar != null) {
            if (z) {
                gxeVar.setLayerType(2, null);
                gxeVar.setClipChildren(false);
                gxeVar.setClipToPadding(false);
            } else {
                gxeVar.setLayerType(0, null);
                gxeVar.setClipChildren(true);
                gxeVar.setClipToPadding(true);
            }
        }
        this.d.requestLayout();
        this.actionBar.requestLayout();
    }

    public final void X0(float f) {
        if (apa.o() != 0) {
            this.W0 = f;
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
            kxe kxeVar = this.R;
            if (kxeVar != null) {
                float d = y69.d(1.0f, this.W0, 0.05f, 1.0f);
                kxeVar.setPivotX(0.0f);
                kxeVar.setPivotY(0.0f);
                kxeVar.setScaleX(d);
                kxeVar.setScaleY(d);
                this.actionBar.setPivotX(0.0f);
                this.actionBar.setPivotY(0.0f);
                this.actionBar.setScaleX(d);
                this.actionBar.setScaleY(d);
            }
        }
    }

    public final void Y0(yi3 yi3Var) {
        boolean z;
        long j;
        try {
            yi3Var.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        ?? r3 = {new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232595, 1, getResourceProvider(), getParentActivity())};
        final TLRPC.TL_forumTopic tL_forumTopic = yi3Var.Q;
        ie2 ie2Var = new ie2(getParentActivity(), this.currentAccount, r3[0].getSwipeBack(), false, new fxe(this, tL_forumTopic), getResourceProvider());
        int b = r3[0].b(ie2Var.f);
        ie2Var.o = true;
        long j2 = this.a;
        long j3 = -j2;
        ie2Var.e(j3, tL_forumTopic.id, null);
        if (qe2.y(15, e())) {
            a8 a8Var = new a8(getParentActivity(), true, false);
            if (tL_forumTopic.pinned) {
                a8Var.k(fj6.M0(2131751375, null), 2131232428, null);
            } else {
                a8Var.k(fj6.M0(2131751376, null), 2131232308, null);
            }
            a8Var.setMinimumWidth(160);
            z = false;
            a8Var.setOnClickListener(new View.OnClickListener(this) {
                public final xxe b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b2 = r3;
                    xxe xxeVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b2) {
                        case 0:
                            xxe xxeVar2 = this.b;
                            xxeVar2.G0 = true;
                            xxeVar2.R0 = true;
                            xxeVar2.s.u(xxeVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, xxeVar2);
                            xxeVar2.finishPreviewFragment();
                            return;
                        case 1:
                            xxeVar.R0 = true;
                            xxeVar.s.A(tL_forumTopic2.id, xxeVar.a, !tL_forumTopic2.closed);
                            xxeVar.finishPreviewFragment();
                            return;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            xxeVar.M0(hashSet, new jt4(xxeVar, (byte) 5));
                            return;
                    }
                }
            });
            r3[0].addView(a8Var);
        } else {
            z = false;
        }
        a8 a8Var2 = new a8(getParentActivity(), z, z);
        if (getMessagesController().t2(j3, tL_forumTopic.id, null)) {
            a8Var2.k(fj6.M0(2131743264, null), 2131232271, null);
        } else {
            a8Var2.k(fj6.M0(2131747915, null), 2131232427, null);
        }
        a8Var2.setMinimumWidth(160);
        a8Var2.setOnClickListener(new ah(this, tL_forumTopic, (Serializable) r3, b, (byte) 7));
        boolean z2 = false;
        r3[0].addView(a8Var2);
        if (qe2.i(this.currentAccount, e(), tL_forumTopic)) {
            a8 a8Var3 = new a8(getParentActivity(), false, false);
            if (tL_forumTopic.closed) {
                a8Var3.k(fj6.M0(2131745612, null), 2131232421, null);
            } else {
                a8Var3.k(fj6.M0(2131751962, null), 2131232419, null);
            }
            a8Var3.setMinimumWidth(160);
            a8Var3.setOnClickListener(new View.OnClickListener(this) {
                public final xxe b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b2 = r3;
                    xxe xxeVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b2) {
                        case 0:
                            xxe xxeVar2 = this.b;
                            xxeVar2.G0 = true;
                            xxeVar2.R0 = true;
                            xxeVar2.s.u(xxeVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, xxeVar2);
                            xxeVar2.finishPreviewFragment();
                            return;
                        case 1:
                            xxeVar.R0 = true;
                            xxeVar.s.A(tL_forumTopic2.id, xxeVar.a, !tL_forumTopic2.closed);
                            xxeVar.finishPreviewFragment();
                            return;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            xxeVar.M0(hashSet, new jt4(xxeVar, (byte) 5));
                            return;
                    }
                }
            });
            z2 = false;
            r3[0].addView(a8Var3);
        }
        if (qe2.e(this.currentAccount, e(), tL_forumTopic)) {
            a8 a8Var4 = new a8(getParentActivity(), z2, true);
            a8Var4.k(fj6.J0(1, "DeleteTopics"), 2131232123, null);
            a8Var4.c(yle.k7, yle.j7);
            a8Var4.setMinimumWidth(160);
            a8Var4.setOnClickListener(new View.OnClickListener(this) {
                public final xxe b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b2 = r3;
                    xxe xxeVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b2) {
                        case 0:
                            xxe xxeVar2 = this.b;
                            xxeVar2.G0 = true;
                            xxeVar2.R0 = true;
                            xxeVar2.s.u(xxeVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, xxeVar2);
                            xxeVar2.finishPreviewFragment();
                            return;
                        case 1:
                            xxeVar.R0 = true;
                            xxeVar.s.A(tL_forumTopic2.id, xxeVar.a, !tL_forumTopic2.closed);
                            xxeVar.finishPreviewFragment();
                            return;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            xxeVar.M0(hashSet, new jt4(xxeVar, (byte) 5));
                            return;
                    }
                }
            });
            r3[0].addView(a8Var4);
        }
        boolean F2 = getMessagesController().F2(j3);
        if (this.T0 != null && this.parentLayout != null) {
            int measuredWidth = (int) (this.fragmentView.getMeasuredWidth() / 6.0f);
            int measuredHeight = (int) (this.fragmentView.getMeasuredHeight() / 6.0f);
            Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            canvas.scale(0.16666667f, 0.16666667f);
            this.parentLayout.getView().draw(canvas);
            Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight) / 180));
            this.T0.setBackground(new BitmapDrawable(createBitmap));
            this.T0.setAlpha(0.0f);
            if (this.T0.getParent() != null) {
                ((ViewGroup) this.T0.getParent()).removeView(this.T0);
            }
            this.parentLayout.getOverlayContainerView().addView(this.T0, euh.c(-1.0f, -1));
        }
        yv1 yv1Var = new yv1(zt6.k(j2, "chat_id"));
        TLRPC.TL_forumTopic tL_forumTopic2 = yi3Var.Q;
        if (F2) {
            j = gj3.n(tL_forumTopic2.from_id);
        } else {
            j = tL_forumTopic2.id;
        }
        lt4.a(yv1Var, bn7.a(j3, j));
        presentFragmentAsPreviewWithMenu(yv1Var, r3[0]);
    }

    public final void Z0(android.view.View r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xxe.Z0(android.view.View):void");
    }

    @Override
    public final long a() {
        return -this.a;
    }

    public final void a1(boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xxe.a1(boolean):void");
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.p8));
        hashSet.add(Integer.valueOf(yle.m8));
    }

    @Override
    public final boolean allowFinishFragmentInsteadOfRemoveFromStack() {
        return false;
    }

    @Override
    public final long b() {
        return 0L;
    }

    public final void b1() {
        RadialProgressView radialProgressView = this.r0;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgressColor(getThemedColor(yle.mf));
        this.h.updateColors();
        sn8 sn8Var = this.s0;
        int i = yle.X5;
        sn8Var.setBackgroundColor(getThemedColor(i));
        this.actionBar.setActionModeColor(getThemedColor(i));
        if (!this.inPreviewMode) {
            this.actionBar.setBackgroundColor(getThemedColor(yle.m8));
        }
        this.v0.setBackgroundColor(getThemedColor(i));
    }

    public final void c1(boolean z) {
        boolean z2;
        if (this.U == null) {
            return;
        }
        mk7 messagesController = getMessagesController();
        long j = this.a;
        bxb O0 = messagesController.O0(Long.valueOf(j));
        int i = 0;
        if (!qe2.r0(getMessagesController().O0(Long.valueOf(j))) && qe2.w(15, O0) && !this.w0 && !this.x0 && !this.N0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.O = z2;
        a8 a8Var = this.U;
        if (!z2) {
            i = 8;
        }
        a8Var.setVisibility(i);
        P0(!this.O, z);
    }

    @Override
    public final View createView(Context context) {
        int i;
        int i2;
        boolean z;
        int i3;
        boolean z2;
        float f;
        boolean z3;
        byte b;
        boolean z4;
        SpannableStringBuilder spannableStringBuilder;
        float f2;
        float f3;
        lr5 lr5Var;
        lr5 lr5Var2;
        an3 an3Var = this.Q0;
        if (an3Var != null && an3Var.a0) {
            i = nm.M(72.0f);
        } else {
            i = 0;
        }
        this.i1 = i;
        an3 an3Var2 = this.Q0;
        if (an3Var2 != null && an3Var2.a0) {
            i2 = nm.M(64.0f);
        } else {
            i2 = 0;
        }
        this.j1 = i2;
        gxe gxeVar = new gxe(this, context);
        this.d = gxeVar;
        this.fragmentView = gxeVar;
        ane.h(yle.X5, getResourceProvider(), gxeVar);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setClipContent(true);
        a aVar = this.actionBar;
        if ((!nm.S1() || ((lr5Var2 = this.parentLayout) != null && ((ActionBarLayout) lr5Var2).b)) && !this.inPreviewMode) {
            z = true;
        } else {
            z = false;
        }
        aVar.setOccupyStatusBar(z);
        if (this.inPreviewMode) {
            this.actionBar.setBackgroundColor(0);
            this.actionBar.setInterceptTouches(false);
        }
        this.actionBar.setBackButtonDrawable(new ff0(false));
        this.actionBar.setActionBarMenuOnItemClick(new jxe(this, context));
        this.actionBar.setOnClickListener(new View.OnClickListener(this) {
            public final xxe b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                r7 r7Var;
                byte b2 = r2;
                xxe xxeVar = this.b;
                switch (b2) {
                    case 0:
                        if (!xxeVar.w0) {
                            xxeVar.T0(false);
                            return;
                        }
                        return;
                    case 1:
                        xxeVar.presentFragment(cwe.n0(xxeVar.a, 0L));
                        return;
                    case 2:
                        xxeVar.getMessagesController().j2(-xxeVar.a, null, xxeVar.e());
                        xxeVar.a1(false);
                        return;
                    case 3:
                        xxeVar.finishPreviewFragment();
                        return;
                    default:
                        an3 an3Var3 = xxeVar.Q0;
                        if (an3Var3 != null && (r7Var = an3Var3.n0) != null) {
                            r7Var.performClick();
                            return;
                        }
                        return;
                }
            }
        });
        r6 y = this.actionBar.y();
        if (this.Q0 != null) {
            r7 a = y.a(0, 2131232517);
            this.t0 = a;
            a.setOnClickListener(new View.OnClickListener(this) {
                public final xxe b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    r7 r7Var;
                    byte b2 = r2;
                    xxe xxeVar = this.b;
                    switch (b2) {
                        case 0:
                            if (!xxeVar.w0) {
                                xxeVar.T0(false);
                                return;
                            }
                            return;
                        case 1:
                            xxeVar.presentFragment(cwe.n0(xxeVar.a, 0L));
                            return;
                        case 2:
                            xxeVar.getMessagesController().j2(-xxeVar.a, null, xxeVar.e());
                            xxeVar.a1(false);
                            return;
                        case 3:
                            xxeVar.finishPreviewFragment();
                            return;
                        default:
                            an3 an3Var3 = xxeVar.Q0;
                            if (an3Var3 != null && (r7Var = an3Var3.n0) != null) {
                                r7Var.performClick();
                                return;
                            }
                            return;
                    }
                }
            });
        } else {
            r7 a2 = y.a(0, 2131232517);
            this.t0 = a2;
            a2.O();
            a2.L(new s30(this, (byte) 25));
            this.t0.setSearchPaddingStart(56);
            this.t0.setSearchFieldHint(fj6.M0(2131745365, null));
            EditTextBoldCursor searchField = this.t0.getSearchField();
            ane.X(searchField, yle.A6, getResourceProvider());
            ane.D(searchField, yle.Bj, getResourceProvider());
            ane.v(searchField, yle.He, getResourceProvider());
        }
        boolean z5 = y.c;
        a aVar2 = y.b;
        if (z5) {
            i3 = aVar2.u0;
        } else {
            i3 = aVar2.t0;
        }
        r7 b2 = y.b(0, 2131231253, null, i3, null, nm.M(48.0f), null, null);
        this.u0 = b2;
        b2.setContentDescription(fj6.M0(2131754834, null));
        this.u0.e(1, 2131232128, fj6.M0(2131743419, null));
        this.V = this.u0.e(2, 2131232060, fj6.M0(2131754394, null));
        r7 r7Var = this.u0;
        this.X = r7Var.d(14, 0, new ic9(2131623944, nm.M(24.0f), nm.M(24.0f)), fj6.M0(2131753540, null), true, false, r7Var.q0);
        this.U = this.u0.e(3, 2131232420, fj6.M0(2131751625, null));
        this.Y = this.u0.e(15, 2131232348, fj6.M0(2131745759, null));
        this.W = this.u0.d(11, 2131232210, null, fj6.M0(2131748626, null), true, false, null);
        v92 v92Var = new v92(context, this, false, this.resourceProvider);
        this.f = v92Var;
        v92Var.getAvatarImageView().setRoundRadius(nm.M(16.0f));
        v92 v92Var2 = this.f;
        if ((!nm.S1() || ((lr5Var = this.parentLayout) != null && ((ActionBarLayout) lr5Var).b)) && !this.inPreviewMode) {
            z2 = true;
        } else {
            z2 = false;
        }
        v92Var2.setOccupyStatusBar(z2);
        v92 v92Var3 = this.f;
        long j = -this.a;
        if (j < 0) {
            f = 24.0f;
            z3 = true;
        } else {
            f = 24.0f;
            z3 = false;
        }
        v92Var3.b = z3;
        v92Var3.setClipChildren(false);
        this.actionBar.addView(this.f, 0, euh.d(-2, -1.0f, 51, 56.0f, 0.0f, 86.0f, 0.0f));
        if (!this.x0) {
            this.f.getAvatarImageView().setOnClickListener(new g6(this, (byte) 19));
        }
        this.R = new kxe(this, context);
        tjf tjfVar = new tjf(this.d);
        ViewGroup viewGroup = this.d;
        kn0 kn0Var = this.p1;
        kn0Var.h = tjfVar;
        kn0Var.i = viewGroup;
        kxe kxeVar = this.R;
        an3 an3Var3 = this.Q0;
        if (an3Var3 != null) {
            viewGroup = (ViewGroup) an3Var3.getFragmentView();
        }
        kxe kxeVar2 = this.R;
        Objects.requireNonNull(kxeVar2);
        this.q1 = new fif(kxeVar, viewGroup, new cj5(kxeVar2, (byte) 2));
        this.R.J0(new jt4(this, (byte) 6));
        SpannableString spannableString = new SpannableString("#");
        kt4 c = lt4.c(getParentActivity(), 0.85f, -1, false);
        c.setBounds(0, nm.M(2.0f), nm.M(16.0f), nm.M(18.0f));
        spannableString.setSpan(new ImageSpan(c, 2), 0, 1, 33);
        gl3 gl3Var = new gl3(this, nm.L2(fj6.M0(2131754714, null), spannableString, "#"), nm.L2(fj6.M0(2131754716, null), spannableString, "#"));
        this.x = gl3Var;
        gl3Var.b();
        if (this.I) {
            b = 2;
        } else {
            b = 0;
        }
        this.H = b;
        gl3 gl3Var2 = this.x;
        if (b != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        gl3Var2.X = z4;
        mxe mxeVar = new mxe(this);
        this.R.setHideIfEmpty(false);
        mxeVar.m = false;
        mxeVar.C = false;
        kxe kxeVar3 = this.R;
        this.M0 = mxeVar;
        kxeVar3.setItemAnimator(mxeVar);
        this.R.setOnScrollListener(new nxe(this, (byte) 0));
        kxe kxeVar4 = this.R;
        kxeVar4.a2 = true;
        kxeVar4.b2 = false;
        hg9 hg9Var = new hg9(kxeVar4, true);
        this.O0 = hg9Var;
        this.R.setItemsEnterAnimator(hg9Var);
        this.R.setOnItemClickListener(new c99(this, (byte) 26));
        this.R.setOnItemLongClickListener(new ywe(this));
        this.R.setOnScrollListener(new nxe(this, (byte) 1));
        kxe kxeVar5 = this.R;
        bxe bxeVar = new bxe(this);
        this.J = bxeVar;
        kxeVar5.setLayoutManager(bxeVar);
        this.R.setAdapter(this.r);
        this.R.setClipToPadding(false);
        this.R.l(new cxe(this));
        wxe wxeVar = new wxe(this);
        this.T = wxeVar;
        dxe dxeVar = new dxe(this, wxeVar);
        this.S = dxeVar;
        dxeVar.h(this.R);
        this.d.addView(this.R, euh.c(-1.0f, -1));
        ((ViewGroup.MarginLayoutParams) this.R.getLayoutParams()).topMargin = -nm.M(100.0f);
        ru4 ru4Var = new ru4(this.resourceProvider, getParentActivity(), false);
        this.h = ru4Var;
        this.d.addView(ru4Var, ru4.b());
        this.h.setOnClickListener(new View.OnClickListener(this) {
            public final xxe b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                r7 r7Var2;
                byte b22 = r2;
                xxe xxeVar = this.b;
                switch (b22) {
                    case 0:
                        if (!xxeVar.w0) {
                            xxeVar.T0(false);
                            return;
                        }
                        return;
                    case 1:
                        xxeVar.presentFragment(cwe.n0(xxeVar.a, 0L));
                        return;
                    case 2:
                        xxeVar.getMessagesController().j2(-xxeVar.a, null, xxeVar.e());
                        xxeVar.a1(false);
                        return;
                    case 3:
                        xxeVar.finishPreviewFragment();
                        return;
                    default:
                        an3 an3Var32 = xxeVar.Q0;
                        if (an3Var32 != null && (r7Var2 = an3Var32.n0) != null) {
                            r7Var2.performClick();
                            return;
                        }
                        return;
                }
            }
        });
        this.h.c.setImageResource(2131231275);
        this.h.c.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.h.c.setPadding(nm.M(12.0f), nm.M(12.0f), nm.M(12.0f), nm.M(12.0f));
        this.h.setContentDescription(fj6.M0(2131751625, null));
        lp4 lp4Var = new lp4(context, null);
        lp4Var.setViewType(24);
        lp4Var.setVisibility(8);
        lp4Var.x = true;
        awe aweVar = new awe(context, (byte) 1);
        TextView textView = new TextView(context);
        aweVar.d = textView;
        if (fj6.a0) {
            spannableStringBuilder = new SpannableStringBuilder("  ");
            spannableStringBuilder.setSpan(new to2(2131230878, 0), 0, 1, 0);
            spannableStringBuilder.append((CharSequence) fj6.M0(2131743674, null));
        } else {
            spannableStringBuilder = new SpannableStringBuilder(fj6.M0(2131743674, null));
            spannableStringBuilder.append((CharSequence) "  ");
            spannableStringBuilder.setSpan(new to2(2131230876, 0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        }
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 14.0f);
        textView.setLayerType(2, null);
        ane.X(textView, yle.s6, getResourceProvider());
        boolean z6 = fj6.a0;
        if (z6) {
            f2 = 72.0f;
        } else {
            f2 = 32.0f;
        }
        if (z6) {
            f3 = 32.0f;
        } else {
            f3 = 72.0f;
        }
        aweVar.addView(textView, euh.d(-2, -2.0f, 81, f2, 0.0f, f3, 32.0f));
        this.n = aweVar;
        textView.setAlpha(0.0f);
        p42 p42Var = new p42(this, context, lp4Var);
        this.H0 = p42Var;
        try {
            p42Var.b.getImageReceiver().L(2);
        } catch (Exception unused) {
        }
        this.H0.e(this.N0, this.fragmentBeginToShow);
        this.H0.d.setText(fj6.M0(2131747674, null));
        g1();
        this.n.addView(lp4Var);
        this.n.addView(this.H0);
        this.d.addView(this.n);
        this.R.setEmptyView(this.n);
        this.s0 = new sn8(context, (byte) 23);
        v8f v8fVar = new v8f(context);
        this.P = v8fVar;
        this.s0.addView(v8fVar);
        this.d.addView(this.s0, euh.e(-1, 51, 80));
        this.P.setOnClickListener(new exe(this));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.r0 = radialProgressView;
        radialProgressView.setSize(nm.M(22.0f));
        this.r0.setVisibility(4);
        this.s0.addView(this.r0, euh.e(30, 30, 17));
        ImageView imageView = new ImageView(context);
        this.a1 = imageView;
        imageView.setImageResource(2131231997);
        this.a1.setContentDescription(fj6.M0(2131751964, null));
        ImageView imageView2 = this.a1;
        int i4 = yle.Oe;
        imageView2.setBackground(qle.c(null, qle.b(getThemedColor(i4))));
        ane.s(this.a1, i4, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
        this.a1.setScaleType(ImageView.ScaleType.CENTER);
        this.s0.addView(this.a1, euh.d(36, 36.0f, 53, 0.0f, 6.0f, 2.0f, 0.0f));
        this.a1.setOnClickListener(new View.OnClickListener(this) {
            public final xxe b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                r7 r7Var2;
                byte b22 = r2;
                xxe xxeVar = this.b;
                switch (b22) {
                    case 0:
                        if (!xxeVar.w0) {
                            xxeVar.T0(false);
                            return;
                        }
                        return;
                    case 1:
                        xxeVar.presentFragment(cwe.n0(xxeVar.a, 0L));
                        return;
                    case 2:
                        xxeVar.getMessagesController().j2(-xxeVar.a, null, xxeVar.e());
                        xxeVar.a1(false);
                        return;
                    case 3:
                        xxeVar.finishPreviewFragment();
                        return;
                    default:
                        an3 an3Var32 = xxeVar.Q0;
                        if (an3Var32 != null && (r7Var2 = an3Var32.n0) != null) {
                            r7Var2.performClick();
                            return;
                        }
                        return;
                }
            }
        });
        this.a1.setVisibility(8);
        a1(false);
        c3b c3bVar = new c3b((byte) 8, context, this);
        this.e = c3bVar;
        if (this.Q0 == null) {
            this.d.addView(c3bVar, euh.e(-1, -1, 119));
        }
        txe txeVar = new txe(this, context);
        this.v0 = txeVar;
        txeVar.setVisibility(8);
        this.e.addView(this.v0, euh.d(-1, -1.0f, 119, 0.0f, 44.0f, 0.0f, 0.0f));
        txe txeVar2 = this.v0;
        int i5 = yle.X5;
        ane.h(i5, getResourceProvider(), txeVar2);
        this.actionBar.setDrawBlurBackground(new ywe(this));
        getMessagesStorage().J0(this.a, true, null, true, false, 0);
        dn3 dn3Var = new dn3(context);
        this.Y0 = dn3Var;
        dn3Var.setPadding(nm.M(11.0f), nm.M(21.0f), nm.M(11.0f), nm.M(21.0f));
        in0 c2 = kn0Var.c(this.Y0, awg.o(this.resourceProvider), false);
        nu8.s(c2, nm.M(f), 7.0f);
        this.Y0.setBlurredBackground(c2);
        this.Y0.setOnAnimatedHeightChangedListener(new jt4(this, (byte) 1));
        this.d.addView(this.Y0, euh.d(-1, -2.0f, 48, 0.0f, -14.0f, 0.0f, 0.0f));
        bxb e = e();
        if (e != null) {
            u02 u02Var = new u02(this, e);
            this.V0 = u02Var;
            this.Y0.addView(u02Var.f(), euh.o(-1, 40));
            this.Y0.i(3, this.V0.f());
            this.Y0.h(this.V0.f());
            u02 u02Var2 = this.V0;
            u02Var2.m = new ywe(this);
            dxb dxbVar = this.N;
            u02Var2.l = dxbVar;
            if (dxbVar != null) {
                u02Var2.g(dxbVar.requests_pending, dxbVar.recent_requesters, false);
            }
        }
        if (!this.inPreviewMode) {
            FrameLayout frameLayout = new FrameLayout(context);
            this.J0 = frameLayout;
            this.Y0.addView(frameLayout);
            this.Y0.i(4, this.J0);
            this.Y0.h(this.J0);
            this.Y0.j(this.J0, true, false);
            sa1 sa1Var = new sa1(this, context, this);
            this.K0 = sa1Var;
            this.J0.addView(sa1Var);
            this.Y0.setCallFragmentContextView(this.K0);
        }
        FrameLayout.LayoutParams c3 = euh.c(-2.0f, -1);
        if (this.inPreviewMode) {
            c3.topMargin = nm.m;
        }
        if (!isInPreviewMode()) {
            this.d.addView(this.actionBar, c3);
        }
        H0();
        vv8 vv8Var = new vv8((byte) 16, context, this);
        this.T0 = vv8Var;
        vv8Var.setForeground(new ColorDrawable(so2.p(getThemedColor(i5), 100)));
        this.T0.setFocusable(false);
        this.T0.setImportantForAccessibility(2);
        this.T0.setOnClickListener(new View.OnClickListener(this) {
            public final xxe b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                r7 r7Var2;
                byte b22 = r2;
                xxe xxeVar = this.b;
                switch (b22) {
                    case 0:
                        if (!xxeVar.w0) {
                            xxeVar.T0(false);
                            return;
                        }
                        return;
                    case 1:
                        xxeVar.presentFragment(cwe.n0(xxeVar.a, 0L));
                        return;
                    case 2:
                        xxeVar.getMessagesController().j2(-xxeVar.a, null, xxeVar.e());
                        xxeVar.a1(false);
                        return;
                    case 3:
                        xxeVar.finishPreviewFragment();
                        return;
                    default:
                        an3 an3Var32 = xxeVar.Q0;
                        if (an3Var32 != null && (r7Var2 = an3Var32.n0) != null) {
                            r7Var2.performClick();
                            return;
                        }
                        return;
                }
            }
        });
        this.T0.setFitsSystemWindows(true);
        this.Z = true;
        if (this.inPreviewMode && nm.S1()) {
            Iterator it = getParentLayout().getFragmentStack().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                e eVar = (e) it.next();
                if (eVar instanceof an3) {
                    an3 an3Var4 = (an3) eVar;
                    if (an3Var4.R3()) {
                        bn7 bn7Var = an3Var4.u2;
                        if (bn7Var.a == j) {
                            this.U0 = bn7Var.b;
                            break;
                        }
                    } else {
                        continue;
                    }
                }
            }
            h1(false, false);
        }
        a1(false);
        b1();
        if (qe2.R(e())) {
            getMessagesController().I0().a(j, new fq9(this, (byte) 26));
        }
        View view = this.fragmentView;
        ywe yweVar = new ywe(this);
        WeakHashMap weakHashMap = cif.a;
        uhf.i(view, yweVar);
        return this.fragmentView;
    }

    public final void d1() {
        boolean z;
        if (qe2.y(15, e()) && !this.e0.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (this.f0 != z) {
            this.f0 = z;
            pxe pxeVar = this.r;
            pxeVar.m(0, pxeVar.b());
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        dxb dxbVar;
        int i3 = ex7.V;
        long j = this.a;
        if (i == i3) {
            dxb dxbVar2 = (dxb) objArr[0];
            tyb tybVar = dxbVar2.participants;
            if (tybVar != null && (dxbVar = this.N) != null) {
                dxbVar.participants = tybVar;
            }
            if (dxbVar2.id == j) {
                a1(false);
                u02 u02Var = this.V0;
                if (u02Var != null) {
                    u02Var.l = dxbVar2;
                    u02Var.g(dxbVar2.requests_pending, dxbVar2.recent_requesters, true);
                }
                I0(((Boolean) objArr[3]).booleanValue());
            }
        } else if (i == ex7.E5) {
            a1(false);
        } else if (i == ex7.v3) {
            if (j == (-((Long) objArr[2]).longValue())) {
                this.b0 = (ujd) objArr[0];
            }
        } else if (i == ex7.z5) {
            if (j == ((Long) objArr[0]).longValue()) {
                h1(false, true);
                if (objArr.length > 1 && ((Boolean) objArr[1]).booleanValue()) {
                    H0();
                }
                J0();
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = mk7.A5;
            if (intValue == 8192) {
                a1(false);
            }
            if ((intValue & 512) > 0) {
                getMessagesController().m4.z(j, false);
                boolean canScrollVertically = this.R.canScrollVertically(-1);
                h1(true, false);
                if (!canScrollVertically) {
                    this.J.m0(0);
                }
            }
        } else if (i == ex7.r) {
            h1(false, false);
        } else if (i == ex7.x2) {
            Long l = (Long) objArr[0];
            if (j == l.longValue()) {
                this.L0 = getMessagesController().i1(l.longValue(), false, null);
                sa1 sa1Var = this.K0;
                if (sa1Var != null) {
                    sa1Var.a(!this.fragmentBeginToShow);
                }
                I0(false);
            }
        } else if (i == ex7.h0) {
            h1(false, false);
            a1(true);
        } else if (i != ex7.A5 && i == ex7.s) {
            removeSelfFromStack(true);
        }
        if (i == ex7.j0 && getParentActivity() != null && this.inPreviewMode && nm.S1()) {
            boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
            long longValue = ((Long) objArr[0]).longValue();
            long longValue2 = ((Long) objArr[1]).longValue();
            if (longValue == (-j) && !booleanValue) {
                if (this.U0 != longValue2) {
                    this.U0 = longValue2;
                    h1(false, false);
                }
            } else if (this.U0 != 0) {
                this.U0 = 0L;
                h1(false, false);
            }
        }
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override
    public final bxb e() {
        return getMessagesController().O0(Long.valueOf(this.a));
    }

    @Override
    public final boolean e0(MotionEvent motionEvent, boolean z) {
        return false;
    }

    public final void e1(float f) {
        this.a0 = f;
        f1();
        this.f1 = true;
        float f2 = 1.0f - f;
        this.f.getTitleTextView().setAlpha(f2);
        this.f.getSubtitleTextView().setAlpha(f2);
        pjf pjfVar = this.e1;
        if (pjfVar != null) {
            pjfVar.setTranslationY((-nm.M(16.0f)) * f2);
            this.e1.setAlpha(f);
        }
        this.v0.setTranslationY((-nm.M(16.0f)) * f2);
        this.v0.setAlpha(f);
        if (isInPreviewMode()) {
            this.e.invalidate();
        }
        this.d.invalidate();
        this.R.setAlpha(f2);
        if (this.d1) {
            float z = sh4.z(1.0f, this.a0, 0.02f, 0.98f);
            this.R.setScaleX(z);
            this.R.setScaleY(z);
        }
    }

    public final void f1() {
        int themedColor = getThemedColor(yle.p8);
        a aVar = this.actionBar;
        int i = yle.s8;
        aVar.M(so2.f(this.a0, themedColor, getThemedColor(i)), false);
        this.actionBar.M(so2.f(this.a0, getThemedColor(i), getThemedColor(i)), true);
        this.actionBar.L(so2.f(this.a0, getThemedColor(yle.n8), getThemedColor(yle.t8)), false);
        if (!this.inPreviewMode) {
            this.actionBar.setBackgroundColor(so2.f(this.a0, getThemedColor(yle.m8), getThemedColor(yle.X5)));
        }
    }

    public final void g1() {
        p42 p42Var = this.H0;
        if (p42Var != null && p42Var.e != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
            to2 to2Var = new to2(2131231253, 0);
            to2Var.c(nm.M(16.0f));
            spannableStringBuilder.setSpan(to2Var, 0, 1, 0);
            if (qe2.y(15, e())) {
                this.H0.e.setText(nm.L2(nm.X2(fj6.M0(2131747672, null)), spannableStringBuilder, "%s"));
                return;
            }
            String M0 = fj6.M0(2131750354, null);
            TLRPC.TL_forumTopic g = getMessagesController().m4.g(this.a, 1L);
            if (g != null) {
                M0 = g.title;
            }
            this.H0.e.setText(nm.X2(fj6.a0("NoTopicsDescriptionUser", null, 2131747671, M0)));
        }
    }

    @Override
    public final oe2 getGroupCall() {
        oe2 oe2Var = this.L0;
        if (oe2Var != null && (oe2Var.b instanceof a4c)) {
            return oe2Var;
        }
        return null;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        txe txeVar = this.v0;
        if (txeVar != null && txeVar.d0 != null) {
            int i = kd5.h;
        }
        return arrayList;
    }

    public final void h1(boolean z, boolean z2) {
        bxe bxeVar;
        mxe mxeVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        if (!z && this.R0) {
            z = true;
        }
        this.R0 = false;
        wwe wweVar = this.s;
        long j = this.a;
        ArrayList m = wweVar.m(j);
        if (m != null) {
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            ArrayList arrayList2 = new ArrayList(arrayList);
            arrayList.clear();
            mxe mxeVar2 = null;
            if (faf.w(mk7.w1(this.currentAccount).b2(Long.valueOf(-j))) && this.y0) {
                arrayList.add(new qxe(3, null));
            }
            for (int i = 0; i < m.size(); i++) {
                HashSet hashSet = this.E0;
                if (hashSet == null || !hashSet.contains(Integer.valueOf(((TLRPC.TL_forumTopic) m.get(i)).id))) {
                    arrayList.add(new qxe(0, (TLRPC.TL_forumTopic) m.get(i)));
                }
            }
            if (!arrayList.isEmpty() && !wweVar.f(j) && this.Z0) {
                arrayList.add(new qxe(1, null));
            }
            int size2 = arrayList.size();
            if (this.fragmentBeginToShow && z2 && size2 > size) {
                this.O0.b(size + 4);
                z = false;
            }
            this.y = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                qxe qxeVar = (qxe) arrayList.get(i2);
                if (qxeVar != null && (tL_forumTopic = qxeVar.c) != null && tL_forumTopic.hidden) {
                    this.y++;
                }
            }
            kxe kxeVar = this.R;
            if (kxeVar != null) {
                lh9 itemAnimator = kxeVar.getItemAnimator();
                if (z) {
                    mxeVar = this.M0;
                } else {
                    mxeVar = null;
                }
                if (itemAnimator != mxeVar) {
                    kxe kxeVar2 = this.R;
                    if (z) {
                        mxeVar2 = this.M0;
                    }
                    kxeVar2.setItemAnimator(mxeVar2);
                }
            }
            pxe pxeVar = this.r;
            if (pxeVar != null) {
                pxeVar.E(arrayList2, arrayList);
            }
            if ((this.G0 || size == 0) && (bxeVar = this.J) != null) {
                bxeVar.g1(0, 0);
                this.G0 = false;
            }
        }
        J0();
        g1();
    }

    @Override
    public final k2d i() {
        return null;
    }

    @Override
    public final boolean isLightStatusBar() {
        int i;
        if (this.w0) {
            i = yle.X5;
        } else {
            i = yle.m8;
        }
        int themedColor = getThemedColor(i);
        if (this.actionBar.D()) {
            themedColor = getThemedColor(yle.q8);
        }
        if (so2.h(themedColor) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final e75 k() {
        return this.m1;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (!this.e0.isEmpty()) {
            if (z) {
                L0();
                return false;
            }
        } else if (this.w0) {
            if (z) {
                this.actionBar.H(this.t0.U(false));
            }
        } else {
            return super.onBackPressed(z);
        }
        return false;
    }

    @Override
    public final void onBecomeFullyHidden() {
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.t(true);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        mk7 messagesController = getMessagesController();
        long j = this.a;
        messagesController.h3(0, j, true);
        long j2 = -j;
        this.h1 = getMessagesController().G4(j2);
        ex7.f(this.currentAccount).b(this, ex7.E5);
        ex7.f(this.currentAccount).b(this, ex7.v3);
        ex7.f(this.currentAccount).b(this, ex7.V);
        ex7.f(this.currentAccount).b(this, ex7.z5);
        ex7.f(this.currentAccount).b(this, 2);
        ex7.f(this.currentAccount).b(this, ex7.r);
        ex7.f(this.currentAccount).b(this, ex7.x2);
        ex7.f(this.currentAccount).b(this, ex7.h0);
        ex7.f(this.currentAccount).b(this, ex7.A5);
        ex7.f(this.currentAccount).b(this, ex7.s);
        ex7.f(this.currentAccount).b(this, ex7.j0);
        h1(false, false);
        qba.r(this.currentAccount);
        bxb O0 = getMessagesController().O0(Long.valueOf(j));
        if (qe2.T(O0)) {
            getMessagesController().o5(O0, this.classGuid, false, null);
        }
        Long valueOf = Long.valueOf(j);
        HashSet hashSet = v1;
        if (!hashSet.contains(valueOf)) {
            hashSet.add(Long.valueOf(j));
            ?? tLMethod = new TLMethod();
            ?? tLObject = new TLObject();
            tLMethod.peer = tLObject;
            tLObject.peer = getMessagesController().n1(j2);
            getConnectionsManager().sendRequest(tLMethod, null);
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        this.S0.e();
        ex7.f(this.currentAccount).n(this, ex7.E5);
        ex7.f(this.currentAccount).n(this, ex7.v3);
        ex7.f(this.currentAccount).n(this, ex7.V);
        ex7.f(this.currentAccount).n(this, ex7.z5);
        ex7.f(this.currentAccount).n(this, 2);
        ex7.f(this.currentAccount).n(this, ex7.r);
        ex7.f(this.currentAccount).n(this, ex7.x2);
        ex7.f(this.currentAccount).n(this, ex7.h0);
        ex7.f(this.currentAccount).n(this, ex7.A5);
        ex7.f(this.currentAccount).n(this, ex7.s);
        ex7.f(this.currentAccount).n(this, ex7.j0);
        mk7 messagesController = getMessagesController();
        long j = this.a;
        bxb O0 = messagesController.O0(Long.valueOf(j));
        if (qe2.T(O0)) {
            getMessagesController().o5(O0, this.classGuid, true, null);
        }
        super.onFragmentDestroy();
        if (this.h1) {
            this.h1 = false;
            getMessagesController().q4(-j);
        }
        an3 an3Var = this.Q0;
        if (an3Var != null && an3Var.K3 != null) {
            an3Var.getActionBar().setSearchAvatarImageView(null);
            this.Q0.K3.Q = true;
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        LongSparseIntArray longSparseIntArray = getMessagesController().m4.r;
        long j = this.a;
        int i = 0;
        int i2 = longSparseIntArray.get(j, 0) - 1;
        if (i2 >= 0) {
            i = i2;
        }
        longSparseIntArray.put(j, i);
        setBulletinDelegate(null);
    }

    @Override
    public final void onResume() {
        super.onResume();
        wwe wweVar = getMessagesController().m4;
        LongSparseIntArray longSparseIntArray = wweVar.r;
        long j = this.a;
        longSparseIntArray.put(j, longSparseIntArray.get(j, 0) + 1);
        wweVar.z(j, true);
        this.K = false;
        nm.a4(this.R);
        this.K = true;
        setBulletinDelegate(new tz(this, (byte) 25));
        if (this.inPreviewMode && !getMessagesController().z2(-j)) {
            finishFragment();
        }
    }

    @Override
    public final void onSlideProgress(boolean z, float f) {
        if (apa.o() != 0 && this.X0) {
            X0(f);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        int b;
        super.onThemeColorsChanged();
        a75 a75Var = this.o1;
        if (a75Var != null) {
            a75Var.a(getThemedColor(yle.X5));
        }
        if (this.a1 != null && (b = qle.b(getThemedColor(yle.Oe))) != this.u1) {
            this.u1 = b;
            yle.G1(this.a1.getBackground(), b, true);
        }
        for (int i = 0; i < 2; i++) {
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.N(getThemedColor(yle.A8), true);
            this.actionBar.O(getThemedColor(yle.y8), false, true);
            this.actionBar.O(getThemedColor(yle.z8), true, true);
            this.actionBar.P(getThemedColor(yle.C5), true);
        }
        vv8 vv8Var = this.T0;
        if (vv8Var != null && (vv8Var.getForeground() instanceof ColorDrawable)) {
            ((ColorDrawable) this.T0.getForeground()).setColor(so2.p(getThemedColor(yle.X5), 100));
        }
        b1();
        try {
            a aVar2 = this.actionBar;
            if (aVar2 != null) {
                aVar2.setActionModeColor(getThemedColor(yle.X5));
            }
            gl3 gl3Var = this.x;
            if (gl3Var != null) {
                gl3Var.h();
            }
            if (this.actionBar != null && this.f1) {
                f1();
            }
            NumberTextView numberTextView = this.g0;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(yle.s8));
            }
            r7 r7Var = this.t0;
            if (r7Var != null && r7Var.getSearchField() != null) {
                this.t0.getSearchField().setCursorColor(getThemedColor(yle.He));
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        ul3 ul3Var;
        vv8 vv8Var;
        super.onTransitionAnimationEnd(z, z2);
        if (z && (vv8Var = this.T0) != null) {
            if (vv8Var.getParent() != null) {
                ((ViewGroup) this.T0.getParent()).removeView(this.T0);
            }
            this.T0.setBackground(null);
        }
        if (z) {
            I0(false);
        }
        this.S0.e();
        if (!z) {
            if (this.x0 && this.L) {
                removeSelfFromStack();
                an3 an3Var = this.P0;
                if (an3Var != null) {
                    an3Var.removeSelfFromStack();
                }
            } else if (this.M) {
                removeSelfFromStack();
                an3 an3Var2 = this.Q0;
                if (an3Var2 != null && (ul3Var = an3Var2.K3) != null && ul3Var.c()) {
                    this.Q0.K3.a();
                }
            }
        }
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        vv8 vv8Var = this.T0;
        if (vv8Var != null && vv8Var.getVisibility() == 0) {
            vv8 vv8Var2 = this.T0;
            if (z) {
                vv8Var2.setAlpha(1.0f - f);
            } else {
                vv8Var2.setAlpha(f);
            }
        }
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        super.onTransitionAnimationStart(z, z2);
        this.S0.d();
    }

    @Override
    public final void prepareFragmentToSlide(boolean z, boolean z2) {
        if (!z && z2) {
            this.X0 = true;
            W0(true);
            return;
        }
        this.X0 = false;
        W0(false);
        X0(1.0f);
    }

    @Override
    public final boolean q() {
        return false;
    }

    @Override
    public final v92 s() {
        return this.f;
    }

    @Override
    public final void setPreviewOpenedProgress(float f) {
        v92 v92Var = this.f;
        if (v92Var != null) {
            v92Var.setAlpha(f);
            this.u0.setAlpha(f);
            r7 r7Var = this.t0;
            if (r7Var != null) {
                r7Var.setAlpha(f);
            }
            this.actionBar.getBackButton().setAlpha(f);
        }
    }

    @Override
    public final void setPreviewReplaceProgress(float f) {
        v92 v92Var = this.f;
        if (v92Var != null) {
            v92Var.setAlpha(f);
            this.f.setTranslationX((1.0f - f) * nm.M(40.0f));
        }
    }

    @Override
    public final void y() {
        this.R.E0(0);
    }

    @Override
    public final void L() {
    }

    @Override
    public final void u() {
    }

    @Override
    public final void l(int i, int i2, boolean z, int i3, boolean z2, int i4) {
    }
}
