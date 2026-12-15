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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stories;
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
public class z9c extends e implements nv7, r02, xp6 {
    public static final HashSet s1 = new HashSet();
    public boolean A0;
    public HashSet B0;
    public boolean C0;
    public boolean D0;
    public byte E;
    public u42 E0;
    public boolean F;
    public q9c F0;
    public d9c G;
    public FrameLayout G0;
    public boolean H;
    public ma1 H0;
    public boolean I;
    public ze2 I0;
    public boolean J;
    public o9c J0;
    public TLRPC.ChatFull K;
    public boolean K0;
    public boolean L;
    public hf9 L0;
    public ekc M;
    public om3 M0;
    public boolean N;
    public om3 N0;
    public m9c O;
    public boolean O0;
    public f9c P;
    public final qo P0;
    public y9c Q;
    public pz8 Q0;
    public c8 R;
    public long R0;
    public c8 S;
    public w02 S0;
    public c8 T;
    public float T0;
    public c8 U;
    public boolean U0;
    public c8 V;
    public rm3 V0;
    public boolean W;
    public final boolean W0;
    public float X;
    public ImageView X0;
    public TL_stories.TL_premium_boostsStatus Y;
    public float Y0;
    public long Z;
    public ValueAnimator Z0;
    public final long a;
    public boolean a0;
    public boolean a1;
    public final ArrayList b;
    public final HashSet b0;
    public ctc b1;
    public int c;
    public boolean c0;
    public boolean c1;
    public i9c d;
    public NumberTextView d0;
    public w9c d1;
    public iib e;
    public t7 e0;
    public boolean e1;
    public aa2 f;
    public t7 f0;
    public int f1;
    public t7 g0;
    public int g1;
    public vt4 h;
    public t7 h0;
    public int h1;
    public t7 i0;
    public final st3 i1;
    public t7 j0;
    public final m55 j1;
    public c8 k0;
    public final m55 k1;
    public c8 l0;
    public final i55 l1;
    public c8 m0;
    public final tm0 m1;
    public d8c n;
    public t7 n0;
    public urc n1;
    public RadialProgressView o0;
    public final ArrayList o1;
    public j09 p0;
    public final RectF p1;
    public t7 q0;
    public final RectF q1;
    public final r9c r;
    public t7 r0;
    public int r1;
    public final z8c s;
    public v9c s0;
    public boolean t0;
    public final boolean u0;
    public final boolean v0;
    public aac w;
    public final boolean w0;
    public sk3 x;
    public final boolean x0;
    public int y;
    public final boolean y0;
    public String z0;

    public z9c(Bundle bundle) {
        super(bundle);
        this.b = new ArrayList();
        this.r = new r9c(this);
        this.y = 0;
        this.F = true;
        this.H = true;
        this.W = true;
        this.X = 0.0f;
        this.b0 = new HashSet();
        this.C0 = false;
        this.P0 = new qo(new int[]{rv7.v5});
        this.T0 = 1.0f;
        ArrayList arrayList = new ArrayList();
        this.o1 = arrayList;
        RectF rectF = new RectF();
        this.p1 = rectF;
        RectF rectF2 = new RectF();
        this.q1 = rectF2;
        arrayList.add(rectF);
        arrayList.add(rectF2);
        long j = this.arguments.getLong("chat_id", 0L);
        this.a = j;
        this.u0 = this.arguments.getBoolean("for_select", false);
        this.v0 = this.arguments.getBoolean("forward_to", false);
        this.y0 = this.arguments.getBoolean("bot_share_to", false);
        this.w0 = this.arguments.getBoolean("quote", false);
        this.x0 = this.arguments.getBoolean("reply_to", false);
        this.z0 = this.arguments.getString("voicechat", null);
        this.A0 = this.arguments.getBoolean("videochat", false);
        this.s = getMessagesController().j4;
        this.W0 = !d37.v("topics_end_reached_", j, getUserConfig().j(), false);
        i55 i55Var = new i55();
        this.l1 = i55Var;
        i55Var.a(getThemedColor(cyb.X5));
        if (Build.VERSION.SDK_INT >= 31) {
            this.i1 = new st3(false);
            this.j1 = new m55(null);
            m55 m55Var = new m55(null);
            this.k1 = m55Var;
            tm0 tm0Var = new tm0(m55Var, m55Var, m55Var);
            this.m1 = tm0Var;
            tm0Var.k = true;
            return;
        }
        this.i1 = null;
        this.j1 = null;
        this.k1 = null;
        this.m1 = new tm0(i55Var, i55Var, i55Var);
    }

    public static e G0(lj7 lj7Var, zl7 zl7Var, Bundle bundle) {
        long j = bundle.getLong("chat_id");
        if (j != 0) {
            TLRPC.Dialog S0 = lj7Var.S0(-j);
            if (S0 != null && S0.view_forum_as_messages) {
                return new gw1(bundle);
            }
            TLRPC.ChatFull N0 = lj7Var.N0(j);
            if (N0 == null) {
                N0 = zl7Var.H0(j, true, new CountDownLatch(1), false, false, 0);
            }
            if (N0 != null && N0.view_forum_as_messages) {
                return new gw1(bundle);
            }
        }
        return new z9c(bundle);
    }

    public static e H0(LaunchActivity launchActivity, Bundle bundle) {
        return G0(lj7.s1(launchActivity.P), zl7.a0(launchActivity.P), bundle);
    }

    public static void N0(defpackage.gw1 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z9c.N0(gw1):void");
    }

    public static int r0(z9c z9cVar) {
        return z9cVar.currentAccount;
    }

    public final void A0() {
        d9c d9cVar;
        z8c z8cVar = this.s;
        long j = this.a;
        if (!z8cVar.e(j) && (d9cVar = this.G) != null) {
            int M0 = d9cVar.M0();
            if (this.b.isEmpty() || M0 >= this.r.b() - 5) {
                z8cVar.o(j);
            }
            C0();
        }
    }

    @Override
    public final m55 B() {
        return this.k1;
    }

    public final void B0(boolean z) {
        String str;
        lj7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        TLRPC.ChatFull N0 = getMessagesController().N0(j);
        ze2 ze2Var = this.I0;
        if (ze2Var != null && ((str = this.z0) != null || this.A0)) {
            hvc.l(M0, str, false, Boolean.valueOf(!ze2Var.b.rtmp_stream), getParentActivity(), this, getAccountInstance());
            this.z0 = null;
            this.A0 = false;
        } else if (this.z0 != null && z && N0 != null && N0.call == null && this.fragmentView != null && getParentActivity() != null) {
            zu2.u(null, 2131748631, m41.b0(this), 2131624081, 36);
            this.z0 = null;
        }
    }

    public final void C0() {
        boolean z;
        z8c z8cVar = this.s;
        to6 to6Var = z8cVar.a;
        LongSparseIntArray longSparseIntArray = z8cVar.c;
        long j = this.a;
        if (longSparseIntArray.get(j, 0) == 1 && (to6Var.f(j) == null || ((ArrayList) to6Var.f(j)).isEmpty())) {
            z = true;
        } else {
            z = false;
        }
        this.K0 = z;
        if (this.E0 != null) {
            ArrayList arrayList = this.b;
            if (arrayList.size() == 0 || (arrayList.size() == 1 && ((s9c) arrayList.get(0)).c != null && ((s9c) arrayList.get(0)).c.id == 1)) {
                this.E0.e(this.K0, this.fragmentBeginToShow);
            }
        }
        m9c m9cVar = this.O;
        if (m9cVar != null) {
            m9cVar.Q0(m9cVar.D1());
        }
        V0(true);
    }

    @Override
    public final mwa D() {
        return this.d;
    }

    public final void D0() {
        int i;
        float f;
        float f2;
        om3 om3Var = this.N0;
        float f3 = 0.0f;
        if (om3Var != null) {
            int M = bm.M(14.0f);
            rm3 rm3Var = om3Var.L1;
            if (rm3Var != null) {
                f = rm3Var.c(M);
            } else {
                f = 0.0f;
            }
            float f4 = f + 0.0f;
            rm3 rm3Var2 = this.V0;
            if (rm3Var2 != null) {
                float M2 = bm.M(7.0f);
                rm3 rm3Var3 = this.N0.L1;
                if (rm3Var3 != null) {
                    f2 = rm3Var3.getMetadata().c.a;
                } else {
                    f2 = 0.0f;
                }
                rm3Var2.setTranslationY(f4 - (f2 * M2));
                rm3 rm3Var4 = this.V0;
                int M3 = bm.M(14.0f);
                int M4 = bm.M(7.0f);
                rm3 rm3Var5 = this.N0.L1;
                if (rm3Var5 != null) {
                    f3 = rm3Var5.getMetadata().c.a;
                }
                f3 = rm3Var4.c(bm.X1(f3, M3, M4)) + f4;
            } else {
                f3 = f4;
            }
        } else {
            rm3 rm3Var6 = this.V0;
            if (rm3Var6 != null) {
                f3 = 0.0f + rm3Var6.c(bm.M(14.0f));
            }
        }
        int i2 = this.h1 + this.f1;
        if (this.W) {
            i = bm.M(51.0f);
        } else {
            i = 0;
        }
        this.O.setPadding(0, (int) f3, 0, i2 + i);
    }

    public final void E0() {
        this.b0.clear();
        this.actionBar.B();
        bm.Y3(this.O);
        W0();
    }

    public final void F0(HashSet hashSet, Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String J0 = hi6.J0(hashSet.size(), "DeleteTopics");
        de deVar = alertDialog$Builder.a;
        deVar.S = J0;
        ArrayList arrayList = new ArrayList(hashSet);
        if (hashSet.size() == 1) {
            deVar.U = hi6.a0(null, null, 2131751457, this.s.f(this.a, ((Integer) arrayList.get(0)).intValue()).title);
        } else {
            deVar.U = hi6.M0(2131751456, null);
        }
        alertDialog$Builder.j(hi6.M0(2131751557, null), new mu(this, hashSet, arrayList, runnable, (byte) 26));
        alertDialog$Builder.g(hi6.M0(2131752564, null), new prb((byte) 23));
        deVar.show();
        TextView textView = (TextView) deVar.d(-1);
        if (textView != null) {
            ezb.X(textView, cyb.k7, getResourceProvider());
        }
    }

    public final void I0(boolean z, boolean z2) {
        boolean z3 = true;
        this.h.e(!z, (this.fragmentBeginToShow && z2) ? false : false);
    }

    public final void J0(View view) {
        long j;
        if (getParentLayout() != null && !((ActionBarLayout) getParentLayout()).v() && (view instanceof w9c)) {
            TLRPC.TL_forumTopic tL_forumTopic = ((w9c) view).N;
            lj7 messagesController = getMessagesController();
            long j2 = this.a;
            long j3 = -j2;
            boolean B2 = messagesController.B2(j3);
            if (tL_forumTopic == null) {
                j = 0;
            } else if (B2) {
                j = si3.n(tL_forumTopic.from_id);
            } else {
                j = tL_forumTopic.id;
            }
            if (this.u0) {
                aac aacVar = this.w;
                if (aacVar != null) {
                    cac cacVar = aacVar.a;
                    Bundle bundle = new Bundle();
                    fac facVar = cacVar.a;
                    bundle.putLong("dialog_id", facVar.c);
                    bundle.putLong("topic_id", tL_forumTopic.id);
                    bundle.putBoolean("exception", true);
                    e49 e49Var = new e49(bundle, null);
                    e49Var.s = new x0a(cacVar, tL_forumTopic, (byte) 18);
                    facVar.presentFragment(e49Var);
                }
                om3 om3Var = this.M0;
                if (om3Var != null) {
                    om3Var.k3(j3, j, true, this);
                }
            } else if (this.b0.size() > 0) {
                S0(view);
            } else {
                if (this.inPreviewMode && bm.R1()) {
                    for (e eVar : getParentLayout().getFragmentStack()) {
                        if (eVar instanceof om3) {
                            om3 om3Var2 = (om3) eVar;
                            if (om3Var2.K3()) {
                                yl7 yl7Var = om3Var2.r2;
                                if (yl7Var.a == j3 && yl7Var.b == j) {
                                    return;
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                    this.R0 = j;
                    a1(false, false);
                }
                os4.m(this, j2, tL_forumTopic, 0);
            }
        }
    }

    public final boolean K0(View view, float f) {
        if (this.u0 || getParentLayout() == null || ((ActionBarLayout) getParentLayout()).v()) {
            return false;
        }
        if (!this.actionBar.C() && !bm.R1() && (view instanceof w9c)) {
            w9c w9cVar = (w9c) view;
            if (w9cVar.Z(f)) {
                R0(w9cVar);
                this.O.O0(true);
                this.O.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                return false;
            }
        }
        S0(view);
        try {
            view.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        return true;
    }

    @Override
    public final boolean L() {
        return false;
    }

    public final boolean L0(TLRPC.TL_error tL_error) {
        if (tL_error == null || !"INVITE_REQUEST_SENT".equals(tL_error.text)) {
            return true;
        }
        SharedPreferences.Editor edit = lj7.s1(this.currentAccount).Z3.edit();
        edit.putLong("dialog_join_requested_time_" + (-this.a), System.currentTimeMillis()).commit();
        Activity parentActivity = getParentActivity();
        boolean V = bf2.V(f());
        int i = v26.p1;
        v26.z0(parentActivity, this, m41.b0(this), V);
        T0(true);
        return false;
    }

    public final void M0(boolean z) {
        int i;
        TLRPC.Chat f;
        TLRPC.ChatPhoto chatPhoto;
        if (z && (f = f()) != null && ((chatPhoto = f.photo) == null || (chatPhoto instanceof TLRPC.TL_chatPhotoEmpty))) {
            z = false;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", this.a);
        ProfileActivity profileActivity = new ProfileActivity(bundle, this.f.getSharedMediaPreloader());
        profileActivity.C3(this.K);
        if (this.fragmentView.getMeasuredHeight() > this.fragmentView.getMeasuredWidth() && this.f.getAvatarImageView().getImageReceiver().C() && z) {
            i = 2;
        } else {
            i = 1;
        }
        profileActivity.J3(i);
        presentFragment(profileActivity);
    }

    @Override
    public final long N() {
        return 0L;
    }

    public final void O0(int i) {
        int i2;
        int i3;
        if (this.N != i) {
            this.N = i;
            ekc ekcVar = this.M;
            if (i == 0) {
                i2 = cyb.mf;
            } else {
                i2 = cyb.k7;
            }
            ekcVar.setTextColorKey(i2);
            ImageView imageView = this.X0;
            if (i == 1) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            imageView.setVisibility(i3);
            T0(false);
        }
    }

    public final void P0(boolean z) {
        if (goa.o() == 0) {
            return;
        }
        i9c i9cVar = this.d;
        if (i9cVar != null) {
            if (z) {
                i9cVar.setLayerType(2, null);
                i9cVar.setClipChildren(false);
                i9cVar.setClipToPadding(false);
            } else {
                i9cVar.setLayerType(0, null);
                i9cVar.setClipChildren(true);
                i9cVar.setClipToPadding(true);
            }
        }
        this.d.requestLayout();
        this.actionBar.requestLayout();
    }

    public final void Q0(float f) {
        if (goa.o() != 0) {
            this.T0 = f;
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
            m9c m9cVar = this.O;
            if (m9cVar != null) {
                float z = d37.z(1.0f, this.T0, 0.05f, 1.0f);
                m9cVar.setPivotX(0.0f);
                m9cVar.setPivotY(0.0f);
                m9cVar.setScaleX(z);
                m9cVar.setScaleY(z);
                this.actionBar.setPivotX(0.0f);
                this.actionBar.setPivotY(0.0f);
                this.actionBar.setScaleX(z);
                this.actionBar.setScaleY(z);
            }
        }
    }

    public final void R0(ki3 ki3Var) {
        boolean z;
        long j;
        try {
            ki3Var.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        ?? r3 = {new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232590, 1, getResourceProvider(), getParentActivity())};
        final TLRPC.TL_forumTopic tL_forumTopic = ki3Var.N;
        se2 se2Var = new se2(getParentActivity(), this.currentAccount, r3[0].getSwipeBack(), false, new h9c(this, tL_forumTopic), getResourceProvider());
        int b = r3[0].b(se2Var.f);
        se2Var.o = true;
        long j2 = this.a;
        long j3 = -j2;
        se2Var.e(j3, tL_forumTopic.id, null);
        if (bf2.y(15, f())) {
            c8 c8Var = new c8(getParentActivity(), true, false);
            if (tL_forumTopic.pinned) {
                c8Var.k(hi6.M0(2131751411, null), 2131232423, null);
            } else {
                c8Var.k(hi6.M0(2131751412, null), 2131232303, null);
            }
            c8Var.setMinimumWidth(160);
            z = false;
            c8Var.setOnClickListener(new View.OnClickListener(this) {
                public final z9c b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b2 = r3;
                    z9c z9cVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b2) {
                        case 0:
                            z9c z9cVar2 = this.b;
                            z9cVar2.D0 = true;
                            z9cVar2.O0 = true;
                            z9cVar2.s.t(z9cVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, z9cVar2);
                            z9cVar2.finishPreviewFragment();
                            return;
                        case 1:
                            z9cVar.O0 = true;
                            z9cVar.s.z(tL_forumTopic2.id, z9cVar.a, !tL_forumTopic2.closed);
                            z9cVar.finishPreviewFragment();
                            return;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            z9cVar.F0(hashSet, new ms4(z9cVar, (byte) 5));
                            return;
                    }
                }
            });
            r3[0].addView(c8Var);
        } else {
            z = false;
        }
        c8 c8Var2 = new c8(getParentActivity(), z, z);
        if (getMessagesController().p2(j3, tL_forumTopic.id, null)) {
            c8Var2.k(hi6.M0(2131743407, null), 2131232266, null);
        } else {
            c8Var2.k(hi6.M0(2131748025, null), 2131232422, null);
        }
        c8Var2.setMinimumWidth(160);
        c8Var2.setOnClickListener(new dg(this, tL_forumTopic, (Serializable) r3, b, (byte) 7));
        boolean z2 = false;
        r3[0].addView(c8Var2);
        if (bf2.i(this.currentAccount, f(), tL_forumTopic)) {
            c8 c8Var3 = new c8(getParentActivity(), false, false);
            if (tL_forumTopic.closed) {
                c8Var3.k(hi6.M0(2131745723, null), 2131232416, null);
            } else {
                c8Var3.k(hi6.M0(2131751998, null), 2131232414, null);
            }
            c8Var3.setMinimumWidth(160);
            c8Var3.setOnClickListener(new View.OnClickListener(this) {
                public final z9c b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b2 = r3;
                    z9c z9cVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b2) {
                        case 0:
                            z9c z9cVar2 = this.b;
                            z9cVar2.D0 = true;
                            z9cVar2.O0 = true;
                            z9cVar2.s.t(z9cVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, z9cVar2);
                            z9cVar2.finishPreviewFragment();
                            return;
                        case 1:
                            z9cVar.O0 = true;
                            z9cVar.s.z(tL_forumTopic2.id, z9cVar.a, !tL_forumTopic2.closed);
                            z9cVar.finishPreviewFragment();
                            return;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            z9cVar.F0(hashSet, new ms4(z9cVar, (byte) 5));
                            return;
                    }
                }
            });
            z2 = false;
            r3[0].addView(c8Var3);
        }
        if (bf2.e(this.currentAccount, f(), tL_forumTopic)) {
            c8 c8Var4 = new c8(getParentActivity(), z2, true);
            c8Var4.k(hi6.J0(1, "DeleteTopics"), 2131232118, null);
            c8Var4.c(cyb.k7, cyb.j7);
            c8Var4.setMinimumWidth(160);
            c8Var4.setOnClickListener(new View.OnClickListener(this) {
                public final z9c b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b2 = r3;
                    z9c z9cVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b2) {
                        case 0:
                            z9c z9cVar2 = this.b;
                            z9cVar2.D0 = true;
                            z9cVar2.O0 = true;
                            z9cVar2.s.t(z9cVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, z9cVar2);
                            z9cVar2.finishPreviewFragment();
                            return;
                        case 1:
                            z9cVar.O0 = true;
                            z9cVar.s.z(tL_forumTopic2.id, z9cVar.a, !tL_forumTopic2.closed);
                            z9cVar.finishPreviewFragment();
                            return;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            z9cVar.F0(hashSet, new ms4(z9cVar, (byte) 5));
                            return;
                    }
                }
            });
            r3[0].addView(c8Var4);
        }
        boolean B2 = getMessagesController().B2(j3);
        if (this.Q0 != null && this.parentLayout != null) {
            int measuredWidth = (int) (this.fragmentView.getMeasuredWidth() / 6.0f);
            int measuredHeight = (int) (this.fragmentView.getMeasuredHeight() / 6.0f);
            Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            canvas.scale(0.16666667f, 0.16666667f);
            this.parentLayout.getView().draw(canvas);
            Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight) / 180));
            this.Q0.setBackground(new BitmapDrawable(createBitmap));
            this.Q0.setAlpha(0.0f);
            if (this.Q0.getParent() != null) {
                ((ViewGroup) this.Q0.getParent()).removeView(this.Q0);
            }
            this.parentLayout.getOverlayContainerView().addView(this.Q0, h3f.c(-1.0f, -1));
        }
        gw1 gw1Var = new gw1(d37.k(j2, "chat_id"));
        TLRPC.TL_forumTopic tL_forumTopic2 = ki3Var.N;
        if (B2) {
            j = si3.n(tL_forumTopic2.from_id);
        } else {
            j = tL_forumTopic2.id;
        }
        os4.a(gw1Var, yl7.a(j3, j));
        presentFragmentAsPreviewWithMenu(gw1Var, r3[0]);
    }

    public final void S0(android.view.View r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z9c.S0(android.view.View):void");
    }

    public final void T0(boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z9c.T0(boolean):void");
    }

    public final void U0() {
        RadialProgressView radialProgressView = this.o0;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgressColor(getThemedColor(cyb.mf));
        this.h.updateColors();
        j09 j09Var = this.p0;
        int i = cyb.X5;
        j09Var.setBackgroundColor(getThemedColor(i));
        this.actionBar.setActionModeColor(getThemedColor(i));
        if (!this.inPreviewMode) {
            this.actionBar.setBackgroundColor(getThemedColor(cyb.m8));
        }
        this.s0.setBackgroundColor(getThemedColor(i));
    }

    public final void V0(boolean z) {
        boolean z2;
        if (this.R == null) {
            return;
        }
        lj7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        int i = 0;
        if (!bf2.r0(getMessagesController().M0(Long.valueOf(j))) && bf2.w(15, M0) && !this.t0 && !this.u0 && !this.K0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.L = z2;
        c8 c8Var = this.R;
        if (!z2) {
            i = 8;
        }
        c8Var.setVisibility(i);
        I0(!this.L, z);
    }

    public final void W0() {
        boolean z;
        if (bf2.y(15, f()) && !this.b0.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (this.c0 != z) {
            this.c0 = z;
            r9c r9cVar = this.r;
            r9cVar.m(0, r9cVar.b());
        }
    }

    @Override
    public final boolean X(MotionEvent motionEvent, boolean z) {
        return false;
    }

    public final void X0(float f) {
        this.X = f;
        Y0();
        this.c1 = true;
        float f2 = 1.0f - f;
        this.f.getTitleTextView().setAlpha(f2);
        this.f.getSubtitleTextView().setAlpha(f2);
        ctc ctcVar = this.b1;
        if (ctcVar != null) {
            ctcVar.setTranslationY((-bm.M(16.0f)) * f2);
            this.b1.setAlpha(f);
        }
        this.s0.setTranslationY((-bm.M(16.0f)) * f2);
        this.s0.setAlpha(f);
        if (isInPreviewMode()) {
            this.e.invalidate();
        }
        this.d.invalidate();
        this.O.setAlpha(f2);
        if (this.a1) {
            float z = io4.z(1.0f, this.X, 0.02f, 0.98f);
            this.O.setScaleX(z);
            this.O.setScaleY(z);
        }
    }

    public final void Y0() {
        int themedColor = getThemedColor(cyb.p8);
        a aVar = this.actionBar;
        int i = cyb.s8;
        aVar.L(hp2.f(this.X, themedColor, getThemedColor(i)), false);
        this.actionBar.L(hp2.f(this.X, getThemedColor(i), getThemedColor(i)), true);
        this.actionBar.K(hp2.f(this.X, getThemedColor(cyb.n8), getThemedColor(cyb.t8)), false);
        if (!this.inPreviewMode) {
            this.actionBar.setBackgroundColor(hp2.f(this.X, getThemedColor(cyb.m8), getThemedColor(cyb.X5)));
        }
    }

    public final void Z0() {
        u42 u42Var = this.E0;
        if (u42Var != null && u42Var.e != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
            ip2 ip2Var = new ip2(2131231250, 0);
            ip2Var.c(bm.M(16.0f));
            spannableStringBuilder.setSpan(ip2Var, 0, 1, 0);
            if (bf2.y(15, f())) {
                this.E0.e.setText(bm.J2(bm.V2(hi6.M0(2131747782, null)), spannableStringBuilder, "%s"));
                return;
            }
            String M0 = hi6.M0(2131750425, null);
            TLRPC.TL_forumTopic f = getMessagesController().j4.f(this.a, 1L);
            if (f != null) {
                M0 = f.title;
            }
            this.E0.e.setText(bm.V2(hi6.a0("NoTopicsDescriptionUser", null, 2131747781, M0)));
        }
    }

    @Override
    public final long a() {
        return -this.a;
    }

    public final void a1(boolean z, boolean z2) {
        d9c d9cVar;
        o9c o9cVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        if (!z && this.O0) {
            z = true;
        }
        this.O0 = false;
        z8c z8cVar = this.s;
        long j = this.a;
        ArrayList l = z8cVar.l(j);
        if (l != null) {
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            ArrayList arrayList2 = new ArrayList(arrayList);
            arrayList.clear();
            o9c o9cVar2 = null;
            if (rlc.w(lj7.s1(this.currentAccount).X1(Long.valueOf(-j))) && this.v0) {
                arrayList.add(new s9c(3, null));
            }
            for (int i = 0; i < l.size(); i++) {
                HashSet hashSet = this.B0;
                if (hashSet == null || !hashSet.contains(Integer.valueOf(((TLRPC.TL_forumTopic) l.get(i)).id))) {
                    arrayList.add(new s9c(0, (TLRPC.TL_forumTopic) l.get(i)));
                }
            }
            if (!arrayList.isEmpty() && !z8cVar.e(j) && this.W0) {
                arrayList.add(new s9c(1, null));
            }
            int size2 = arrayList.size();
            if (this.fragmentBeginToShow && z2 && size2 > size) {
                this.L0.b(size + 4);
                z = false;
            }
            this.y = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                s9c s9cVar = (s9c) arrayList.get(i2);
                if (s9cVar != null && (tL_forumTopic = s9cVar.c) != null && tL_forumTopic.hidden) {
                    this.y++;
                }
            }
            m9c m9cVar = this.O;
            if (m9cVar != null) {
                ng9 itemAnimator = m9cVar.getItemAnimator();
                if (z) {
                    o9cVar = this.J0;
                } else {
                    o9cVar = null;
                }
                if (itemAnimator != o9cVar) {
                    m9c m9cVar2 = this.O;
                    if (z) {
                        o9cVar2 = this.J0;
                    }
                    m9cVar2.setItemAnimator(o9cVar2);
                }
            }
            r9c r9cVar = this.r;
            if (r9cVar != null) {
                r9cVar.E(arrayList2, arrayList);
            }
            if ((this.D0 || size == 0) && (d9cVar = this.G) != null) {
                d9cVar.g1(0, 0);
                this.D0 = false;
            }
        }
        C0();
        Z0();
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(cyb.n8));
        hashSet.add(Integer.valueOf(cyb.u8));
        hashSet.add(Integer.valueOf(cyb.p8));
        hashSet.add(Integer.valueOf(cyb.m8));
    }

    @Override
    public final boolean allowFinishFragmentInsteadOfRemoveFromStack() {
        return false;
    }

    @Override
    public final long c() {
        return 0L;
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
        fr5 fr5Var;
        fr5 fr5Var2;
        om3 om3Var = this.N0;
        if (om3Var != null && om3Var.X) {
            i = bm.M(72.0f);
        } else {
            i = 0;
        }
        this.f1 = i;
        om3 om3Var2 = this.N0;
        if (om3Var2 != null && om3Var2.X) {
            i2 = bm.M(64.0f);
        } else {
            i2 = 0;
        }
        this.g1 = i2;
        i9c i9cVar = new i9c(this, context);
        this.d = i9cVar;
        this.fragmentView = i9cVar;
        ezb.h(cyb.X5, getResourceProvider(), i9cVar);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setClipContent(true);
        a aVar = this.actionBar;
        if ((!bm.R1() || ((fr5Var2 = this.parentLayout) != null && ((ActionBarLayout) fr5Var2).b)) && !this.inPreviewMode) {
            z = true;
        } else {
            z = false;
        }
        aVar.setOccupyStatusBar(z);
        if (this.inPreviewMode) {
            this.actionBar.setBackgroundColor(0);
            this.actionBar.setInterceptTouches(false);
        }
        this.actionBar.setBackButtonDrawable(new pe0(false));
        this.actionBar.setActionBarMenuOnItemClick(new l9c(this, context));
        this.actionBar.setOnClickListener(new View.OnClickListener(this) {
            public final z9c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                t7 t7Var;
                byte b2 = r2;
                z9c z9cVar = this.b;
                switch (b2) {
                    case 0:
                        if (!z9cVar.t0) {
                            z9cVar.M0(false);
                            return;
                        }
                        return;
                    case 1:
                        z9cVar.presentFragment(f8c.g0(z9cVar.a, 0L));
                        return;
                    case 2:
                        z9cVar.getMessagesController().f2(-z9cVar.a, null, z9cVar.f());
                        z9cVar.T0(false);
                        return;
                    case 3:
                        z9cVar.finishPreviewFragment();
                        return;
                    default:
                        om3 om3Var3 = z9cVar.N0;
                        if (om3Var3 != null && (t7Var = om3Var3.k0) != null) {
                            t7Var.performClick();
                            return;
                        }
                        return;
                }
            }
        });
        s6 x = this.actionBar.x();
        if (this.N0 != null) {
            t7 a = x.a(0, 2131232512);
            this.q0 = a;
            a.setOnClickListener(new View.OnClickListener(this) {
                public final z9c b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    t7 t7Var;
                    byte b2 = r2;
                    z9c z9cVar = this.b;
                    switch (b2) {
                        case 0:
                            if (!z9cVar.t0) {
                                z9cVar.M0(false);
                                return;
                            }
                            return;
                        case 1:
                            z9cVar.presentFragment(f8c.g0(z9cVar.a, 0L));
                            return;
                        case 2:
                            z9cVar.getMessagesController().f2(-z9cVar.a, null, z9cVar.f());
                            z9cVar.T0(false);
                            return;
                        case 3:
                            z9cVar.finishPreviewFragment();
                            return;
                        default:
                            om3 om3Var3 = z9cVar.N0;
                            if (om3Var3 != null && (t7Var = om3Var3.k0) != null) {
                                t7Var.performClick();
                                return;
                            }
                            return;
                    }
                }
            });
        } else {
            t7 a2 = x.a(0, 2131232512);
            this.q0 = a2;
            a2.N();
            a2.K(new y20(this, (byte) 24));
            this.q0.setSearchPaddingStart(56);
            this.q0.setSearchFieldHint(hi6.M0(2131745476, null));
            EditTextBoldCursor searchField = this.q0.getSearchField();
            ezb.X(searchField, cyb.A6, getResourceProvider());
            ezb.D(searchField, cyb.Bj, getResourceProvider());
            ezb.v(searchField, cyb.He, getResourceProvider());
        }
        boolean z5 = x.c;
        a aVar2 = x.b;
        if (z5) {
            i3 = aVar2.r0;
        } else {
            i3 = aVar2.q0;
        }
        t7 b2 = x.b(0, 2131231250, null, i3, null, bm.M(48.0f), null, null);
        this.r0 = b2;
        b2.setContentDescription(hi6.M0(2131754834, null));
        this.r0.e(1, 2131232123, hi6.M0(2131743562, null));
        this.S = this.r0.e(2, 2131232055, hi6.M0(2131754394, null));
        t7 t7Var = this.r0;
        this.U = t7Var.d(14, 0, new db9(2131623944, bm.M(24.0f), bm.M(24.0f)), hi6.M0(2131753572, null), true, false, t7Var.n0);
        this.R = this.r0.e(3, 2131232415, hi6.M0(2131751661, null));
        this.V = this.r0.e(15, 2131232343, hi6.M0(2131745870, null));
        this.T = this.r0.d(11, 2131232205, null, hi6.M0(2131748708, null), true, false, null);
        aa2 aa2Var = new aa2(context, this, false, this.resourceProvider);
        this.f = aa2Var;
        aa2Var.getAvatarImageView().setRoundRadius(bm.M(16.0f));
        aa2 aa2Var2 = this.f;
        if ((!bm.R1() || ((fr5Var = this.parentLayout) != null && ((ActionBarLayout) fr5Var).b)) && !this.inPreviewMode) {
            z2 = true;
        } else {
            z2 = false;
        }
        aa2Var2.setOccupyStatusBar(z2);
        aa2 aa2Var3 = this.f;
        long j = -this.a;
        if (j < 0) {
            f = 16.0f;
            z3 = true;
        } else {
            f = 16.0f;
            z3 = false;
        }
        aa2Var3.b = z3;
        aa2Var3.setClipChildren(false);
        this.actionBar.addView(this.f, 0, h3f.d(-2, -1.0f, 51, 56.0f, 0.0f, 86.0f, 0.0f));
        if (!this.u0) {
            this.f.getAvatarImageView().setOnClickListener(new h6(this, (byte) 17));
        }
        this.O = new m9c(this, context);
        gtc gtcVar = new gtc(this.d);
        ViewGroup viewGroup = this.d;
        tm0 tm0Var = this.m1;
        tm0Var.h = gtcVar;
        tm0Var.i = viewGroup;
        m9c m9cVar = this.O;
        om3 om3Var3 = this.N0;
        if (om3Var3 != null) {
            viewGroup = (ViewGroup) om3Var3.getFragmentView();
        }
        m9c m9cVar2 = this.O;
        Objects.requireNonNull(m9cVar2);
        this.n1 = new urc(m9cVar, viewGroup, new ri5(m9cVar2, (byte) 2));
        this.O.I0(new ms4(this, (byte) 6));
        SpannableString spannableString = new SpannableString("#");
        ns4 c = os4.c(getParentActivity(), 0.85f, -1, false);
        c.setBounds(0, bm.M(2.0f), bm.M(f), bm.M(18.0f));
        spannableString.setSpan(new ImageSpan(c, 2), 0, 1, 33);
        sk3 sk3Var = new sk3(this, bm.J2(hi6.M0(2131754714, null), spannableString, "#"), bm.J2(hi6.M0(2131754716, null), spannableString, "#"));
        this.x = sk3Var;
        sk3Var.b();
        if (this.F) {
            b = 2;
        } else {
            b = 0;
        }
        this.E = b;
        sk3 sk3Var2 = this.x;
        if (b != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        sk3Var2.X = z4;
        o9c o9cVar = new o9c(this);
        this.O.setHideIfEmpty(false);
        o9cVar.m = false;
        o9cVar.C = false;
        m9c m9cVar3 = this.O;
        this.J0 = o9cVar;
        m9cVar3.setItemAnimator(o9cVar);
        this.O.setOnScrollListener(new p9c(this, (byte) 0));
        m9c m9cVar4 = this.O;
        m9cVar4.X1 = true;
        m9cVar4.Y1 = false;
        hf9 hf9Var = new hf9(m9cVar4, true);
        this.L0 = hf9Var;
        this.O.setItemsEnterAnimator(hf9Var);
        this.O.setOnItemClickListener(new gc9(this, (byte) 25));
        this.O.setOnItemLongClickListener(new b9c(this));
        this.O.setOnScrollListener(new p9c(this, (byte) 1));
        m9c m9cVar5 = this.O;
        d9c d9cVar = new d9c(this);
        this.G = d9cVar;
        m9cVar5.setLayoutManager(d9cVar);
        this.O.setAdapter(this.r);
        this.O.setClipToPadding(false);
        this.O.k(new e9c(this));
        y9c y9cVar = new y9c(this);
        this.Q = y9cVar;
        f9c f9cVar = new f9c(this, y9cVar);
        this.P = f9cVar;
        f9cVar.h(this.O);
        this.d.addView(this.O, h3f.c(-1.0f, -1));
        ((ViewGroup.MarginLayoutParams) this.O.getLayoutParams()).topMargin = -bm.M(100.0f);
        vt4 vt4Var = new vt4(this.resourceProvider, getParentActivity(), false);
        this.h = vt4Var;
        this.d.addView(vt4Var, vt4.b());
        this.h.setOnClickListener(new View.OnClickListener(this) {
            public final z9c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                t7 t7Var2;
                byte b22 = r2;
                z9c z9cVar = this.b;
                switch (b22) {
                    case 0:
                        if (!z9cVar.t0) {
                            z9cVar.M0(false);
                            return;
                        }
                        return;
                    case 1:
                        z9cVar.presentFragment(f8c.g0(z9cVar.a, 0L));
                        return;
                    case 2:
                        z9cVar.getMessagesController().f2(-z9cVar.a, null, z9cVar.f());
                        z9cVar.T0(false);
                        return;
                    case 3:
                        z9cVar.finishPreviewFragment();
                        return;
                    default:
                        om3 om3Var32 = z9cVar.N0;
                        if (om3Var32 != null && (t7Var2 = om3Var32.k0) != null) {
                            t7Var2.performClick();
                            return;
                        }
                        return;
                }
            }
        });
        this.h.c.setImageResource(2131231272);
        this.h.c.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.h.c.setPadding(bm.M(12.0f), bm.M(12.0f), bm.M(12.0f), bm.M(12.0f));
        this.h.setContentDescription(hi6.M0(2131751661, null));
        qo4 qo4Var = new qo4(context, null);
        qo4Var.setViewType(24);
        qo4Var.setVisibility(8);
        qo4Var.x = true;
        d8c d8cVar = new d8c(context, (byte) 1);
        TextView textView = new TextView(context);
        d8cVar.d = textView;
        if (hi6.a0) {
            spannableStringBuilder = new SpannableStringBuilder("  ");
            spannableStringBuilder.setSpan(new ip2(2131230877, 0), 0, 1, 0);
            spannableStringBuilder.append((CharSequence) hi6.M0(2131743815, null));
        } else {
            spannableStringBuilder = new SpannableStringBuilder(hi6.M0(2131743815, null));
            spannableStringBuilder.append((CharSequence) "  ");
            spannableStringBuilder.setSpan(new ip2(2131230875, 0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        }
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 14.0f);
        textView.setLayerType(2, null);
        ezb.X(textView, cyb.s6, getResourceProvider());
        boolean z6 = hi6.a0;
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
        d8cVar.addView(textView, h3f.d(-2, -2.0f, 81, f2, 0.0f, f3, 32.0f));
        this.n = d8cVar;
        textView.setAlpha(0.0f);
        u42 u42Var = new u42(this, context, qo4Var);
        this.E0 = u42Var;
        try {
            u42Var.b.getImageReceiver().M(2);
        } catch (Exception unused) {
        }
        this.E0.e(this.K0, this.fragmentBeginToShow);
        this.E0.d.setText(hi6.M0(2131747784, null));
        Z0();
        this.n.addView(qo4Var);
        this.n.addView(this.E0);
        this.d.addView(this.n);
        this.O.setEmptyView(this.n);
        this.p0 = new j09(context, (byte) 18);
        ekc ekcVar = new ekc(context);
        this.M = ekcVar;
        this.p0.addView(ekcVar);
        this.d.addView(this.p0, h3f.e(-1, 51, 80));
        this.M.setOnClickListener(new g9c(this));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.o0 = radialProgressView;
        radialProgressView.setSize(bm.M(22.0f));
        this.o0.setVisibility(4);
        this.p0.addView(this.o0, h3f.e(30, 30, 17));
        ImageView imageView = new ImageView(context);
        this.X0 = imageView;
        imageView.setImageResource(2131231992);
        this.X0.setContentDescription(hi6.M0(2131752000, null));
        ImageView imageView2 = this.X0;
        int i4 = cyb.Oe;
        imageView2.setBackground(uxb.c(null, uxb.b(getThemedColor(i4))));
        ezb.s(this.X0, i4, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
        this.X0.setScaleType(ImageView.ScaleType.CENTER);
        this.p0.addView(this.X0, h3f.d(36, 36.0f, 53, 0.0f, 6.0f, 2.0f, 0.0f));
        this.X0.setOnClickListener(new View.OnClickListener(this) {
            public final z9c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                t7 t7Var2;
                byte b22 = r2;
                z9c z9cVar = this.b;
                switch (b22) {
                    case 0:
                        if (!z9cVar.t0) {
                            z9cVar.M0(false);
                            return;
                        }
                        return;
                    case 1:
                        z9cVar.presentFragment(f8c.g0(z9cVar.a, 0L));
                        return;
                    case 2:
                        z9cVar.getMessagesController().f2(-z9cVar.a, null, z9cVar.f());
                        z9cVar.T0(false);
                        return;
                    case 3:
                        z9cVar.finishPreviewFragment();
                        return;
                    default:
                        om3 om3Var32 = z9cVar.N0;
                        if (om3Var32 != null && (t7Var2 = om3Var32.k0) != null) {
                            t7Var2.performClick();
                            return;
                        }
                        return;
                }
            }
        });
        this.X0.setVisibility(8);
        T0(false);
        iib iibVar = new iib((byte) 4, context, this);
        this.e = iibVar;
        if (this.N0 == null) {
            this.d.addView(iibVar, h3f.e(-1, -1, 119));
        }
        v9c v9cVar = new v9c(this, context);
        this.s0 = v9cVar;
        v9cVar.setVisibility(8);
        this.e.addView(this.s0, h3f.d(-1, -1.0f, 119, 0.0f, 44.0f, 0.0f, 0.0f));
        v9c v9cVar2 = this.s0;
        int i5 = cyb.X5;
        ezb.h(i5, getResourceProvider(), v9cVar2);
        this.actionBar.setDrawBlurBackground(new b9c(this));
        getMessagesStorage().H0(this.a, true, null, true, false, 0);
        rm3 rm3Var = new rm3(context);
        this.V0 = rm3Var;
        rm3Var.setPadding(bm.M(11.0f), bm.M(21.0f), bm.M(11.0f), bm.M(21.0f));
        rm0 c2 = tm0Var.c(this.V0, q4e.n(this.resourceProvider), false);
        ct8.s(c2, bm.M(24.0f), 7.0f);
        this.V0.setBlurredBackground(c2);
        this.V0.setOnAnimatedHeightChangedListener(new ms4(this, (byte) 1));
        this.d.addView(this.V0, h3f.d(-1, -2.0f, 48, 0.0f, -14.0f, 0.0f, 0.0f));
        TLRPC.Chat f4 = f();
        if (f4 != null) {
            w02 w02Var = new w02(this, f4);
            this.S0 = w02Var;
            this.V0.addView(w02Var.b(), h3f.o(-1, 40));
            this.V0.i(3, this.S0.b());
            this.V0.h(this.S0.b());
            w02 w02Var2 = this.S0;
            w02Var2.m = new b9c(this);
            TLRPC.ChatFull chatFull = this.K;
            w02Var2.j = chatFull;
            if (chatFull != null) {
                w02Var2.c(chatFull.requests_pending, chatFull.recent_requesters, false);
            }
        }
        if (!this.inPreviewMode) {
            FrameLayout frameLayout = new FrameLayout(context);
            this.G0 = frameLayout;
            this.V0.addView(frameLayout);
            this.V0.i(4, this.G0);
            this.V0.h(this.G0);
            this.V0.j(this.G0, true, false);
            ma1 ma1Var = new ma1(this, context, this);
            this.H0 = ma1Var;
            this.G0.addView(ma1Var);
            this.V0.setCallFragmentContextView(this.H0);
        }
        FrameLayout.LayoutParams c3 = h3f.c(-2.0f, -1);
        if (this.inPreviewMode) {
            c3.topMargin = bm.m;
        }
        if (!isInPreviewMode()) {
            this.d.addView(this.actionBar, c3);
        }
        A0();
        pz8 pz8Var = new pz8((byte) 15, context, this);
        this.Q0 = pz8Var;
        pz8Var.setForeground(new ColorDrawable(hp2.o(getThemedColor(i5), 100)));
        this.Q0.setFocusable(false);
        this.Q0.setImportantForAccessibility(2);
        this.Q0.setOnClickListener(new View.OnClickListener(this) {
            public final z9c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                t7 t7Var2;
                byte b22 = r2;
                z9c z9cVar = this.b;
                switch (b22) {
                    case 0:
                        if (!z9cVar.t0) {
                            z9cVar.M0(false);
                            return;
                        }
                        return;
                    case 1:
                        z9cVar.presentFragment(f8c.g0(z9cVar.a, 0L));
                        return;
                    case 2:
                        z9cVar.getMessagesController().f2(-z9cVar.a, null, z9cVar.f());
                        z9cVar.T0(false);
                        return;
                    case 3:
                        z9cVar.finishPreviewFragment();
                        return;
                    default:
                        om3 om3Var32 = z9cVar.N0;
                        if (om3Var32 != null && (t7Var2 = om3Var32.k0) != null) {
                            t7Var2.performClick();
                            return;
                        }
                        return;
                }
            }
        });
        this.Q0.setFitsSystemWindows(true);
        this.W = true;
        if (this.inPreviewMode && bm.R1()) {
            Iterator it = getParentLayout().getFragmentStack().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                e eVar = (e) it.next();
                if (eVar instanceof om3) {
                    om3 om3Var4 = (om3) eVar;
                    if (om3Var4.K3()) {
                        yl7 yl7Var = om3Var4.r2;
                        if (yl7Var.a == j) {
                            this.R0 = yl7Var.b;
                            break;
                        }
                    } else {
                        continue;
                    }
                }
            }
            a1(false, false);
        }
        T0(false);
        U0();
        if (bf2.R(f())) {
            getMessagesController().G0().a(j, new hp9(this, (byte) 24));
        }
        View view = this.fragmentView;
        b9c b9cVar = new b9c(this);
        WeakHashMap weakHashMap = rrc.a;
        jrc.i(view, b9cVar);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatFull chatFull;
        int i3 = rv7.V;
        long j = this.a;
        if (i == i3) {
            TLRPC.ChatFull chatFull2 = (TLRPC.ChatFull) objArr[0];
            TLRPC.ChatParticipants chatParticipants = chatFull2.participants;
            if (chatParticipants != null && (chatFull = this.K) != null) {
                chatFull.participants = chatParticipants;
            }
            if (chatFull2.id == j) {
                T0(false);
                w02 w02Var = this.S0;
                if (w02Var != null) {
                    w02Var.j = chatFull2;
                    w02Var.c(chatFull2.requests_pending, chatFull2.recent_requesters, true);
                }
                B0(((Boolean) objArr[3]).booleanValue());
            }
        } else if (i == rv7.A5) {
            T0(false);
        } else if (i == rv7.s3) {
            if (j == (-((Long) objArr[2]).longValue())) {
                this.Y = (TL_stories.TL_premium_boostsStatus) objArr[0];
            }
        } else if (i == rv7.v5) {
            if (j == ((Long) objArr[0]).longValue()) {
                a1(false, true);
                if (objArr.length > 1 && ((Boolean) objArr[1]).booleanValue()) {
                    A0();
                }
                C0();
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = lj7.w5;
            if (intValue == 8192) {
                T0(false);
            }
            if ((intValue & 512) > 0) {
                getMessagesController().j4.y(j, false);
                boolean canScrollVertically = this.O.canScrollVertically(-1);
                a1(true, false);
                if (!canScrollVertically) {
                    this.G.m0(0);
                }
            }
        } else if (i == rv7.r) {
            a1(false, false);
        } else if (i == rv7.x2) {
            Long l = (Long) objArr[0];
            if (j == l.longValue()) {
                this.I0 = getMessagesController().g1(l.longValue(), false, null);
                ma1 ma1Var = this.H0;
                if (ma1Var != null) {
                    ma1Var.a(!this.fragmentBeginToShow);
                }
                B0(false);
            }
        } else if (i == rv7.h0) {
            a1(false, false);
            T0(true);
        } else if (i != rv7.w5 && i == rv7.s) {
            removeSelfFromStack(true);
        }
        if (i == rv7.j0 && getParentActivity() != null && this.inPreviewMode && bm.R1()) {
            boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
            long longValue = ((Long) objArr[0]).longValue();
            long longValue2 = ((Long) objArr[1]).longValue();
            if (longValue == (-j) && !booleanValue) {
                if (this.R0 != longValue2) {
                    this.R0 = longValue2;
                    a1(false, false);
                }
            } else if (this.R0 != 0) {
                this.R0 = 0L;
                a1(false, false);
            }
        }
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override
    public final TLRPC.Chat f() {
        return getMessagesController().M0(Long.valueOf(this.a));
    }

    @Override
    public final ze2 getGroupCall() {
        ze2 ze2Var = this.I0;
        if (ze2Var != null && (ze2Var.b instanceof TLRPC.TL_groupCall)) {
            return ze2Var;
        }
        return null;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        v9c v9cVar = this.s0;
        if (v9cVar != null && v9cVar.a0 != null) {
            int i = ub5.h;
        }
        return arrayList;
    }

    @Override
    public final TLRPC.User h() {
        return null;
    }

    @Override
    public final boolean isLightStatusBar() {
        int i;
        if (this.t0) {
            i = cyb.X5;
        } else {
            i = cyb.m8;
        }
        int themedColor = getThemedColor(i);
        if (this.actionBar.C()) {
            themedColor = getThemedColor(cyb.q8);
        }
        if (hp2.h(themedColor) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final m55 j() {
        return this.j1;
    }

    @Override
    public final boolean o() {
        return false;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (!this.b0.isEmpty()) {
            if (z) {
                E0();
                return false;
            }
        } else if (this.t0) {
            if (z) {
                this.actionBar.G(this.q0.T(false));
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
            aVar.r(true);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        lj7 messagesController = getMessagesController();
        long j = this.a;
        messagesController.e3(0, j, true);
        long j2 = -j;
        this.e1 = getMessagesController().C4(j2);
        rv7.f(this.currentAccount).b(this, rv7.A5);
        rv7.f(this.currentAccount).b(this, rv7.s3);
        rv7.f(this.currentAccount).b(this, rv7.V);
        rv7.f(this.currentAccount).b(this, rv7.v5);
        rv7.f(this.currentAccount).b(this, 2);
        rv7.f(this.currentAccount).b(this, rv7.r);
        rv7.f(this.currentAccount).b(this, rv7.x2);
        rv7.f(this.currentAccount).b(this, rv7.h0);
        rv7.f(this.currentAccount).b(this, rv7.w5);
        rv7.f(this.currentAccount).b(this, rv7.s);
        rv7.f(this.currentAccount).b(this, rv7.j0);
        a1(false, false);
        maa.s(this.currentAccount);
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j));
        if (bf2.T(M0)) {
            getMessagesController().k5(M0, this.classGuid, false, null);
        }
        Long valueOf = Long.valueOf(j);
        HashSet hashSet = s1;
        if (!hashSet.contains(valueOf)) {
            hashSet.add(Long.valueOf(j));
            TL_account.getNotifyExceptions getnotifyexceptions = new TL_account.getNotifyExceptions();
            TLRPC.TL_inputNotifyPeer tL_inputNotifyPeer = new TLRPC.TL_inputNotifyPeer();
            getnotifyexceptions.peer = tL_inputNotifyPeer;
            getnotifyexceptions.flags |= 1;
            tL_inputNotifyPeer.peer = getMessagesController().j1(j2);
            getConnectionsManager().sendRequest(getnotifyexceptions, null);
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        this.P0.e();
        rv7.f(this.currentAccount).n(this, rv7.A5);
        rv7.f(this.currentAccount).n(this, rv7.s3);
        rv7.f(this.currentAccount).n(this, rv7.V);
        rv7.f(this.currentAccount).n(this, rv7.v5);
        rv7.f(this.currentAccount).n(this, 2);
        rv7.f(this.currentAccount).n(this, rv7.r);
        rv7.f(this.currentAccount).n(this, rv7.x2);
        rv7.f(this.currentAccount).n(this, rv7.h0);
        rv7.f(this.currentAccount).n(this, rv7.w5);
        rv7.f(this.currentAccount).n(this, rv7.s);
        rv7.f(this.currentAccount).n(this, rv7.j0);
        lj7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        if (bf2.T(M0)) {
            getMessagesController().k5(M0, this.classGuid, true, null);
        }
        super.onFragmentDestroy();
        if (this.e1) {
            this.e1 = false;
            getMessagesController().m4(-j);
        }
        om3 om3Var = this.N0;
        if (om3Var != null && om3Var.H3 != null) {
            om3Var.getActionBar().setSearchAvatarImageView(null);
            this.N0.H3.N = true;
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        LongSparseIntArray longSparseIntArray = getMessagesController().j4.r;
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
        z8c z8cVar = getMessagesController().j4;
        LongSparseIntArray longSparseIntArray = z8cVar.r;
        long j = this.a;
        longSparseIntArray.put(j, longSparseIntArray.get(j, 0) + 1);
        z8cVar.y(j, true);
        this.H = false;
        bm.Y3(this.O);
        this.H = true;
        setBulletinDelegate(new dz(this, (byte) 24));
        if (this.inPreviewMode && !getMessagesController().v2(-j)) {
            finishFragment();
        }
    }

    @Override
    public final void onSlideProgress(boolean z, float f) {
        if (goa.o() != 0 && this.U0) {
            Q0(f);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        int b;
        super.onThemeColorsChanged();
        i55 i55Var = this.l1;
        if (i55Var != null) {
            i55Var.a(getThemedColor(cyb.X5));
        }
        if (this.X0 != null && (b = uxb.b(getThemedColor(cyb.Oe))) != this.r1) {
            this.r1 = b;
            cyb.F1(this.X0.getBackground(), b, true);
        }
        for (int i = 0; i < 2; i++) {
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.M(getThemedColor(cyb.A8), true);
            this.actionBar.N(getThemedColor(cyb.y8), false, true);
            this.actionBar.N(getThemedColor(cyb.z8), true, true);
            this.actionBar.O(getThemedColor(cyb.C5), true);
        }
        pz8 pz8Var = this.Q0;
        if (pz8Var != null && (pz8Var.getForeground() instanceof ColorDrawable)) {
            ((ColorDrawable) this.Q0.getForeground()).setColor(hp2.o(getThemedColor(cyb.X5), 100));
        }
        U0();
        try {
            a aVar2 = this.actionBar;
            if (aVar2 != null) {
                aVar2.setActionModeColor(getThemedColor(cyb.X5));
            }
            sk3 sk3Var = this.x;
            if (sk3Var != null) {
                sk3Var.h();
            }
            if (this.actionBar != null && this.c1) {
                Y0();
            }
            NumberTextView numberTextView = this.d0;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(cyb.s8));
            }
            t7 t7Var = this.q0;
            if (t7Var != null && t7Var.getSearchField() != null) {
                this.q0.getSearchField().setCursorColor(getThemedColor(cyb.He));
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        gl3 gl3Var;
        pz8 pz8Var;
        super.onTransitionAnimationEnd(z, z2);
        if (z && (pz8Var = this.Q0) != null) {
            if (pz8Var.getParent() != null) {
                ((ViewGroup) this.Q0.getParent()).removeView(this.Q0);
            }
            this.Q0.setBackground(null);
        }
        if (z) {
            B0(false);
        }
        this.P0.e();
        if (!z) {
            if (this.u0 && this.I) {
                removeSelfFromStack();
                om3 om3Var = this.M0;
                if (om3Var != null) {
                    om3Var.removeSelfFromStack();
                }
            } else if (this.J) {
                removeSelfFromStack();
                om3 om3Var2 = this.N0;
                if (om3Var2 != null && (gl3Var = om3Var2.H3) != null && gl3Var.c()) {
                    this.N0.H3.a();
                }
            }
        }
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        pz8 pz8Var = this.Q0;
        if (pz8Var != null && pz8Var.getVisibility() == 0) {
            pz8 pz8Var2 = this.Q0;
            if (z) {
                pz8Var2.setAlpha(1.0f - f);
            } else {
                pz8Var2.setAlpha(f);
            }
        }
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        super.onTransitionAnimationStart(z, z2);
        this.P0.d();
    }

    @Override
    public final void prepareFragmentToSlide(boolean z, boolean z2) {
        if (!z && z2) {
            this.U0 = true;
            P0(true);
            return;
        }
        this.U0 = false;
        P0(false);
        Q0(1.0f);
    }

    @Override
    public final aa2 q() {
        return this.f;
    }

    @Override
    public final void setPreviewOpenedProgress(float f) {
        aa2 aa2Var = this.f;
        if (aa2Var != null) {
            aa2Var.setAlpha(f);
            this.r0.setAlpha(f);
            t7 t7Var = this.q0;
            if (t7Var != null) {
                t7Var.setAlpha(f);
            }
            this.actionBar.getBackButton().setAlpha(f);
        }
    }

    @Override
    public final void setPreviewReplaceProgress(float f) {
        aa2 aa2Var = this.f;
        if (aa2Var != null) {
            aa2Var.setAlpha(f);
            this.f.setTranslationX((1.0f - f) * bm.M(40.0f));
        }
    }

    @Override
    public final void w() {
        this.O.D0(0);
    }

    public final void y0(boolean z) {
        float f;
        boolean z2;
        gl3 gl3Var;
        this.t0 = z;
        ValueAnimator valueAnimator = this.Z0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.Z0.cancel();
        }
        if (this.b1 == null) {
            ctc l = this.s0.l(8, false);
            this.b1 = l;
            if (this.N0 != null) {
                ezb.h(cyb.X5, getResourceProvider(), l);
            }
            this.e.addView(this.b1, h3f.c(44.0f, -1));
        }
        float f2 = this.X;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.Z0 = ValueAnimator.ofFloat(f2, f);
        bm.W3(this.s0, false, 1.0f, true, true);
        om3 om3Var = this.N0;
        if (om3Var != null && (gl3Var = om3Var.H3) != null) {
            gl3Var.N = !z;
        }
        if (!z && this.s0.getVisibility() == 0 && this.s0.getAlpha() == 1.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.a1 = z2;
        this.Z0.addUpdateListener(new tjb(this, (byte) 10));
        this.s0.setVisibility(0);
        if (!z) {
            this.r0.setVisibility(0);
        } else {
            bm.Y2(getParentActivity(), this.classGuid);
            V0(false);
        }
        this.Z0.addListener(new k9c(this, z, (byte) 0));
        this.Z0.setDuration(200L);
        this.Z0.setInterpolator(f73.f);
        this.Z0.start();
        rv7.e().k(rv7.w4, Boolean.TRUE);
    }

    public final void z0() {
        st3 st3Var;
        View view;
        a aVar;
        float f;
        int i;
        if (Build.VERSION.SDK_INT >= 31 && (st3Var = this.i1) != null) {
            int M = bm.M(48.0f);
            int M2 = bm.M(48.0f) + ((int) this.V0.c(bm.M(14.0f)));
            om3 om3Var = this.N0;
            if (om3Var != null) {
                view = om3Var.fragmentView;
                aVar = om3Var.getActionBar();
            } else {
                view = this.fragmentView;
                aVar = this.actionBar;
            }
            int measuredHeight = (view.getMeasuredHeight() - this.h1) - bm.M(8.0f);
            this.p1.set(0.0f, -M, view.getMeasuredWidth(), aVar.getMeasuredHeight() + M + M2);
            RectF rectF = this.q1;
            rectF.set(0.0f, measuredHeight - bm.M(56.0f), view.getMeasuredWidth(), measuredHeight);
            if (ye6.e(262144)) {
                f = 0.0f;
            } else {
                f = -bm.M(48.0f);
            }
            rectF.inset(0.0f, f);
            if (this.N0 != null) {
                i = 2;
            } else {
                i = 1;
            }
            st3Var.g(i, this.o1);
            st3Var.e(this.n1, view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }

    @Override
    public final void H() {
    }

    @Override
    public final void s() {
    }

    @Override
    public final void k(int i, int i2, boolean z, int i3, boolean z2, int i4) {
    }
}
