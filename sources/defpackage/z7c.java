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
public class z7c extends e implements nu7, r02, ap6 {
    public static final HashSet s1 = new HashSet();
    public boolean A0;
    public HashSet B0;
    public boolean C0;
    public boolean D0;
    public byte E;
    public u42 E0;
    public boolean F;
    public q7c F0;
    public d7c G;
    public FrameLayout G0;
    public boolean H;
    public ja1 H0;
    public boolean I;
    public te2 I0;
    public boolean J;
    public o7c J0;
    public TLRPC.ChatFull K;
    public boolean K0;
    public boolean L;
    public ce9 L0;
    public eic M;
    public am3 M0;
    public boolean N;
    public am3 N0;
    public m7c O;
    public boolean O0;
    public f7c P;
    public final po P0;
    public y7c Q;
    public ly8 Q0;
    public c8 R;
    public long R0;
    public c8 S;
    public w02 S0;
    public c8 T;
    public float T0;
    public c8 U;
    public boolean U0;
    public c8 V;
    public dm3 V0;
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
    public brc b1;
    public int c;
    public boolean c0;
    public boolean c1;
    public i7c d;
    public NumberTextView d0;
    public w7c d1;
    public pgb e;
    public t7 e0;
    public boolean e1;
    public aa2 f;
    public t7 f0;
    public int f1;
    public t7 g0;
    public int g1;
    public gt4 h;
    public t7 h0;
    public int h1;
    public t7 i0;
    public final ct3 i1;
    public t7 j0;
    public final v45 j1;
    public c8 k0;
    public final v45 k1;
    public c8 l0;
    public final s45 l1;
    public c8 m0;
    public final tm0 m1;
    public d6c n;
    public t7 n0;
    public tpc n1;
    public RadialProgressView o0;
    public final ArrayList o1;
    public dz8 p0;
    public final RectF p1;
    public t7 q0;
    public final RectF q1;
    public final r7c r;
    public t7 r0;
    public int r1;
    public final z6c s;
    public v7c s0;
    public boolean t0;
    public final boolean u0;
    public final boolean v0;
    public a8c w;
    public final boolean w0;
    public ek3 x;
    public final boolean x0;
    public int y;
    public final boolean y0;
    public String z0;

    public z7c(Bundle bundle) {
        super(bundle);
        this.b = new ArrayList();
        this.r = new r7c(this);
        this.y = 0;
        this.F = true;
        this.H = true;
        this.W = true;
        this.X = 0.0f;
        this.b0 = new HashSet();
        this.C0 = false;
        this.P0 = new po(new int[]{ru7.v5});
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
        this.W0 = !xz6.v("topics_end_reached_", j, getUserConfig().j(), false);
        s45 s45Var = new s45();
        this.l1 = s45Var;
        s45Var.a(getThemedColor(jwb.d6));
        if (Build.VERSION.SDK_INT >= 31) {
            this.i1 = new ct3(false);
            this.j1 = new v45(null);
            v45 v45Var = new v45(null);
            this.k1 = v45Var;
            tm0 tm0Var = new tm0(v45Var, v45Var, v45Var);
            this.m1 = tm0Var;
            tm0Var.k = true;
            return;
        }
        this.i1 = null;
        this.j1 = null;
        this.k1 = null;
        this.m1 = new tm0(s45Var, s45Var, s45Var);
    }

    public static e G0(li7 li7Var, zk7 zk7Var, Bundle bundle) {
        long j = bundle.getLong("chat_id");
        if (j != 0) {
            TLRPC.Dialog S0 = li7Var.S0(-j);
            if (S0 != null && S0.view_forum_as_messages) {
                return new hw1(bundle);
            }
            TLRPC.ChatFull N0 = li7Var.N0(j);
            if (N0 == null) {
                N0 = zk7Var.F0(j, true, new CountDownLatch(1), false, false, 0);
            }
            if (N0 != null && N0.view_forum_as_messages) {
                return new hw1(bundle);
            }
        }
        return new z7c(bundle);
    }

    public static e H0(LaunchActivity launchActivity, Bundle bundle) {
        return G0(li7.s1(launchActivity.P), zk7.a0(launchActivity.P), bundle);
    }

    public static void N0(defpackage.hw1 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z7c.N0(hw1):void");
    }

    public static int r0(z7c z7cVar) {
        return z7cVar.currentAccount;
    }

    public final void A0() {
        d7c d7cVar;
        z6c z6cVar = this.s;
        long j = this.a;
        if (!z6cVar.e(j) && (d7cVar = this.G) != null) {
            int M0 = d7cVar.M0();
            if (this.b.isEmpty() || M0 >= this.r.b() - 5) {
                z6cVar.o(j);
            }
            C0();
        }
    }

    @Override
    public final v45 B() {
        return this.k1;
    }

    public final void B0(boolean z) {
        String str;
        li7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        TLRPC.ChatFull N0 = getMessagesController().N0(j);
        te2 te2Var = this.I0;
        if (te2Var != null && ((str = this.z0) != null || this.A0)) {
            gtc.l(M0, str, false, Boolean.valueOf(!te2Var.b.rtmp_stream), getParentActivity(), this, getAccountInstance());
            this.z0 = null;
            this.A0 = false;
        } else if (this.z0 != null && z && N0 != null && N0.call == null && this.fragmentView != null && getParentActivity() != null) {
            ku2.u(null, 2131748640, m41.b0(this), 2131624081, 36);
            this.z0 = null;
        }
    }

    public final void C0() {
        boolean z;
        z6c z6cVar = this.s;
        vn6 vn6Var = z6cVar.a;
        LongSparseIntArray longSparseIntArray = z6cVar.c;
        long j = this.a;
        if (longSparseIntArray.get(j, 0) == 1 && (vn6Var.f(j) == null || ((ArrayList) vn6Var.f(j)).isEmpty())) {
            z = true;
        } else {
            z = false;
        }
        this.K0 = z;
        if (this.E0 != null) {
            ArrayList arrayList = this.b;
            if (arrayList.size() == 0 || (arrayList.size() == 1 && ((s7c) arrayList.get(0)).c != null && ((s7c) arrayList.get(0)).c.id == 1)) {
                this.E0.e(this.K0, this.fragmentBeginToShow);
            }
        }
        m7c m7cVar = this.O;
        if (m7cVar != null) {
            m7cVar.P0(m7cVar.D1());
        }
        V0(true);
    }

    @Override
    public final bva D() {
        return this.d;
    }

    public final void D0() {
        int i;
        float f;
        float f2;
        am3 am3Var = this.N0;
        float f3 = 0.0f;
        if (am3Var != null) {
            int M = am.M(14.0f);
            dm3 dm3Var = am3Var.L1;
            if (dm3Var != null) {
                f = dm3Var.c(M);
            } else {
                f = 0.0f;
            }
            float f4 = f + 0.0f;
            dm3 dm3Var2 = this.V0;
            if (dm3Var2 != null) {
                float M2 = am.M(7.0f);
                dm3 dm3Var3 = this.N0.L1;
                if (dm3Var3 != null) {
                    f2 = dm3Var3.getMetadata().c.a;
                } else {
                    f2 = 0.0f;
                }
                dm3Var2.setTranslationY(f4 - (f2 * M2));
                dm3 dm3Var4 = this.V0;
                int M3 = am.M(14.0f);
                int M4 = am.M(7.0f);
                dm3 dm3Var5 = this.N0.L1;
                if (dm3Var5 != null) {
                    f3 = dm3Var5.getMetadata().c.a;
                }
                f3 = dm3Var4.c(am.X1(f3, M3, M4)) + f4;
            } else {
                f3 = f4;
            }
        } else {
            dm3 dm3Var6 = this.V0;
            if (dm3Var6 != null) {
                f3 = 0.0f + dm3Var6.c(am.M(14.0f));
            }
        }
        int i2 = this.h1 + this.f1;
        if (this.W) {
            i = am.M(51.0f);
        } else {
            i = 0;
        }
        this.O.setPadding(0, (int) f3, 0, i2 + i);
    }

    public final void E0() {
        this.b0.clear();
        this.actionBar.B();
        am.Y3(this.O);
        W0();
    }

    public final void F0(HashSet hashSet, Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String J0 = jh6.J0(hashSet.size(), "DeleteTopics");
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = J0;
        ArrayList arrayList = new ArrayList(hashSet);
        if (hashSet.size() == 1) {
            ceVar.U = jh6.a0(null, null, 2131751457, this.s.f(this.a, ((Integer) arrayList.get(0)).intValue()).title);
        } else {
            ceVar.U = jh6.M0(2131751456, null);
        }
        alertDialog$Builder.j(jh6.M0(2131751557, null), new lu(this, hashSet, arrayList, runnable, (byte) 26));
        alertDialog$Builder.g(jh6.M0(2131752564, null), new xpb((byte) 20));
        ceVar.show();
        TextView textView = (TextView) ceVar.d(-1);
        if (textView != null) {
            hxb.X(textView, jwb.q7, getResourceProvider());
        }
    }

    public final void I0(boolean z, boolean z2) {
        boolean z3 = true;
        this.h.e(!z, (this.fragmentBeginToShow && z2) ? false : false);
    }

    public final void J0(View view) {
        long j;
        if (getParentLayout() != null && !((ActionBarLayout) getParentLayout()).v() && (view instanceof w7c)) {
            TLRPC.TL_forumTopic tL_forumTopic = ((w7c) view).N;
            li7 messagesController = getMessagesController();
            long j2 = this.a;
            long j3 = -j2;
            boolean B2 = messagesController.B2(j3);
            if (tL_forumTopic == null) {
                j = 0;
            } else if (B2) {
                j = fi3.n(tL_forumTopic.from_id);
            } else {
                j = tL_forumTopic.id;
            }
            if (this.u0) {
                a8c a8cVar = this.w;
                if (a8cVar != null) {
                    c8c c8cVar = a8cVar.a;
                    Bundle bundle = new Bundle();
                    f8c f8cVar = c8cVar.a;
                    bundle.putLong("dialog_id", f8cVar.c);
                    bundle.putLong("topic_id", tL_forumTopic.id);
                    bundle.putBoolean("exception", true);
                    z29 z29Var = new z29(bundle, null);
                    z29Var.s = new n4a(c8cVar, tL_forumTopic, (byte) 16);
                    f8cVar.presentFragment(z29Var);
                }
                am3 am3Var = this.M0;
                if (am3Var != null) {
                    am3Var.k3(j3, j, true, this);
                }
            } else if (this.b0.size() > 0) {
                S0(view);
            } else {
                if (this.inPreviewMode && am.R1()) {
                    for (e eVar : getParentLayout().getFragmentStack()) {
                        if (eVar instanceof am3) {
                            am3 am3Var2 = (am3) eVar;
                            if (am3Var2.K3()) {
                                yk7 yk7Var = am3Var2.r2;
                                if (yk7Var.a == j3 && yk7Var.b == j) {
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
                zr4.n(this, j2, tL_forumTopic, 0);
            }
        }
    }

    public final boolean K0(View view, float f) {
        if (this.u0 || getParentLayout() == null || ((ActionBarLayout) getParentLayout()).v()) {
            return false;
        }
        if (!this.actionBar.C() && !am.R1() && (view instanceof w7c)) {
            w7c w7cVar = (w7c) view;
            if (w7cVar.Y(f)) {
                R0(w7cVar);
                this.O.N0(true);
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
        SharedPreferences.Editor edit = li7.s1(this.currentAccount).Z3.edit();
        edit.putLong("dialog_join_requested_time_" + (-this.a), System.currentTimeMillis()).commit();
        Activity parentActivity = getParentActivity();
        boolean V = ve2.V(f());
        int i = x16.p1;
        x16.z0(parentActivity, this, m41.b0(this), V);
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
            eic eicVar = this.M;
            if (i == 0) {
                i2 = jwb.sf;
            } else {
                i2 = jwb.q7;
            }
            eicVar.setTextColorKey(i2);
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
        if (uma.o() == 0) {
            return;
        }
        i7c i7cVar = this.d;
        if (i7cVar != null) {
            if (z) {
                i7cVar.setLayerType(2, null);
                i7cVar.setClipChildren(false);
                i7cVar.setClipToPadding(false);
            } else {
                i7cVar.setLayerType(0, null);
                i7cVar.setClipChildren(true);
                i7cVar.setClipToPadding(true);
            }
        }
        this.d.requestLayout();
        this.actionBar.requestLayout();
    }

    public final void Q0(float f) {
        if (uma.o() != 0) {
            this.T0 = f;
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
            m7c m7cVar = this.O;
            if (m7cVar != null) {
                float B = xz6.B(1.0f, this.T0, 0.05f, 1.0f);
                m7cVar.setPivotX(0.0f);
                m7cVar.setPivotY(0.0f);
                m7cVar.setScaleX(B);
                m7cVar.setScaleY(B);
                this.actionBar.setPivotX(0.0f);
                this.actionBar.setPivotY(0.0f);
                this.actionBar.setScaleX(B);
                this.actionBar.setScaleY(B);
            }
        }
    }

    public final void R0(xh3 xh3Var) {
        boolean z;
        long j;
        try {
            xh3Var.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        ?? r3 = {new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232590, 1, getResourceProvider(), getParentActivity())};
        final TLRPC.TL_forumTopic tL_forumTopic = xh3Var.N;
        me2 me2Var = new me2(getParentActivity(), this.currentAccount, r3[0].getSwipeBack(), false, new h7c(this, tL_forumTopic), getResourceProvider());
        int b = r3[0].b(me2Var.f);
        me2Var.o = true;
        long j2 = this.a;
        long j3 = -j2;
        me2Var.e(j3, tL_forumTopic.id, null);
        if (ve2.y(15, f())) {
            c8 c8Var = new c8(getParentActivity(), true, false);
            if (tL_forumTopic.pinned) {
                c8Var.k(jh6.M0(2131751411, null), 2131232423, null);
            } else {
                c8Var.k(jh6.M0(2131751412, null), 2131232303, null);
            }
            c8Var.setMinimumWidth(160);
            z = false;
            c8Var.setOnClickListener(new View.OnClickListener(this) {
                public final z7c b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b2 = r3;
                    z7c z7cVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b2) {
                        case 0:
                            z7c z7cVar2 = this.b;
                            z7cVar2.D0 = true;
                            z7cVar2.O0 = true;
                            z7cVar2.s.t(z7cVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, z7cVar2);
                            z7cVar2.finishPreviewFragment();
                            return;
                        case 1:
                            z7cVar.O0 = true;
                            z7cVar.s.z(tL_forumTopic2.id, z7cVar.a, !tL_forumTopic2.closed);
                            z7cVar.finishPreviewFragment();
                            return;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            z7cVar.F0(hashSet, new xr4(z7cVar, (byte) 5));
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
            c8Var2.k(jh6.M0(2131743423, null), 2131232266, null);
        } else {
            c8Var2.k(jh6.M0(2131748041, null), 2131232422, null);
        }
        c8Var2.setMinimumWidth(160);
        c8Var2.setOnClickListener(new cg(this, tL_forumTopic, (Serializable) r3, b, (byte) 7));
        boolean z2 = false;
        r3[0].addView(c8Var2);
        if (ve2.i(this.currentAccount, f(), tL_forumTopic)) {
            c8 c8Var3 = new c8(getParentActivity(), false, false);
            if (tL_forumTopic.closed) {
                c8Var3.k(jh6.M0(2131745739, null), 2131232416, null);
            } else {
                c8Var3.k(jh6.M0(2131751998, null), 2131232414, null);
            }
            c8Var3.setMinimumWidth(160);
            c8Var3.setOnClickListener(new View.OnClickListener(this) {
                public final z7c b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b2 = r3;
                    z7c z7cVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b2) {
                        case 0:
                            z7c z7cVar2 = this.b;
                            z7cVar2.D0 = true;
                            z7cVar2.O0 = true;
                            z7cVar2.s.t(z7cVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, z7cVar2);
                            z7cVar2.finishPreviewFragment();
                            return;
                        case 1:
                            z7cVar.O0 = true;
                            z7cVar.s.z(tL_forumTopic2.id, z7cVar.a, !tL_forumTopic2.closed);
                            z7cVar.finishPreviewFragment();
                            return;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            z7cVar.F0(hashSet, new xr4(z7cVar, (byte) 5));
                            return;
                    }
                }
            });
            z2 = false;
            r3[0].addView(c8Var3);
        }
        if (ve2.e(this.currentAccount, f(), tL_forumTopic)) {
            c8 c8Var4 = new c8(getParentActivity(), z2, true);
            c8Var4.k(jh6.J0(1, "DeleteTopics"), 2131232118, null);
            c8Var4.c(jwb.q7, jwb.p7);
            c8Var4.setMinimumWidth(160);
            c8Var4.setOnClickListener(new View.OnClickListener(this) {
                public final z7c b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b2 = r3;
                    z7c z7cVar = this.b;
                    TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                    switch (b2) {
                        case 0:
                            z7c z7cVar2 = this.b;
                            z7cVar2.D0 = true;
                            z7cVar2.O0 = true;
                            z7cVar2.s.t(z7cVar2.a, tL_forumTopic2.id, !tL_forumTopic2.pinned, z7cVar2);
                            z7cVar2.finishPreviewFragment();
                            return;
                        case 1:
                            z7cVar.O0 = true;
                            z7cVar.s.z(tL_forumTopic2.id, z7cVar.a, !tL_forumTopic2.closed);
                            z7cVar.finishPreviewFragment();
                            return;
                        default:
                            HashSet hashSet = new HashSet();
                            hashSet.add(Integer.valueOf(tL_forumTopic2.id));
                            z7cVar.F0(hashSet, new xr4(z7cVar, (byte) 5));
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
            this.parentLayout.getOverlayContainerView().addView(this.Q0, b1f.c(-1.0f, -1));
        }
        hw1 hw1Var = new hw1(xz6.k(j2, "chat_id"));
        TLRPC.TL_forumTopic tL_forumTopic2 = xh3Var.N;
        if (B2) {
            j = fi3.n(tL_forumTopic2.from_id);
        } else {
            j = tL_forumTopic2.id;
        }
        zr4.a(hw1Var, yk7.a(j3, j));
        presentFragmentAsPreviewWithMenu(hw1Var, r3[0]);
    }

    public final void S0(android.view.View r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z7c.S0(android.view.View):void");
    }

    public final void T0(boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z7c.T0(boolean):void");
    }

    public final void U0() {
        RadialProgressView radialProgressView = this.o0;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgressColor(getThemedColor(jwb.sf));
        this.h.updateColors();
        dz8 dz8Var = this.p0;
        int i = jwb.d6;
        dz8Var.setBackgroundColor(getThemedColor(i));
        this.actionBar.setActionModeColor(getThemedColor(i));
        if (!this.inPreviewMode) {
            this.actionBar.setBackgroundColor(getThemedColor(jwb.s8));
        }
        this.s0.setBackgroundColor(getThemedColor(i));
    }

    public final void V0(boolean z) {
        boolean z2;
        if (this.R == null) {
            return;
        }
        li7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        int i = 0;
        if (!ve2.r0(getMessagesController().M0(Long.valueOf(j))) && ve2.w(15, M0) && !this.t0 && !this.u0 && !this.K0) {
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
        if (ve2.y(15, f()) && !this.b0.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (this.c0 != z) {
            this.c0 = z;
            r7c r7cVar = this.r;
            r7cVar.m(0, r7cVar.b());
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
        brc brcVar = this.b1;
        if (brcVar != null) {
            brcVar.setTranslationY((-am.M(16.0f)) * f2);
            this.b1.setAlpha(f);
        }
        this.s0.setTranslationY((-am.M(16.0f)) * f2);
        this.s0.setAlpha(f);
        if (isInPreviewMode()) {
            this.e.invalidate();
        }
        this.d.invalidate();
        this.O.setAlpha(f2);
        if (this.a1) {
            float A = ah4.A(1.0f, this.X, 0.02f, 0.98f);
            this.O.setScaleX(A);
            this.O.setScaleY(A);
        }
    }

    public final void Y0() {
        int themedColor = getThemedColor(jwb.v8);
        a aVar = this.actionBar;
        int i = jwb.y8;
        aVar.L(vo2.f(this.X, themedColor, getThemedColor(i)), false);
        this.actionBar.L(vo2.f(this.X, getThemedColor(i), getThemedColor(i)), true);
        this.actionBar.K(vo2.f(this.X, getThemedColor(jwb.t8), getThemedColor(jwb.z8)), false);
        if (!this.inPreviewMode) {
            this.actionBar.setBackgroundColor(vo2.f(this.X, getThemedColor(jwb.s8), getThemedColor(jwb.d6)));
        }
    }

    public final void Z0() {
        u42 u42Var = this.E0;
        if (u42Var != null && u42Var.e != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
            wo2 wo2Var = new wo2(2131231250, 0);
            wo2Var.c(am.M(16.0f));
            spannableStringBuilder.setSpan(wo2Var, 0, 1, 0);
            if (ve2.y(15, f())) {
                this.E0.e.setText(am.J2(am.V2(jh6.M0(2131747798, null)), spannableStringBuilder, "%s"));
                return;
            }
            String M0 = jh6.M0(2131750429, null);
            TLRPC.TL_forumTopic f = getMessagesController().j4.f(this.a, 1L);
            if (f != null) {
                M0 = f.title;
            }
            this.E0.e.setText(am.V2(jh6.a0("NoTopicsDescriptionUser", null, 2131747797, M0)));
        }
    }

    @Override
    public final long a() {
        return -this.a;
    }

    public final void a1(boolean z, boolean z2) {
        d7c d7cVar;
        o7c o7cVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        if (!z && this.O0) {
            z = true;
        }
        this.O0 = false;
        z6c z6cVar = this.s;
        long j = this.a;
        ArrayList l = z6cVar.l(j);
        if (l != null) {
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            ArrayList arrayList2 = new ArrayList(arrayList);
            arrayList.clear();
            o7c o7cVar2 = null;
            if (rjc.w(li7.s1(this.currentAccount).X1(Long.valueOf(-j))) && this.v0) {
                arrayList.add(new s7c(3, null));
            }
            for (int i = 0; i < l.size(); i++) {
                HashSet hashSet = this.B0;
                if (hashSet == null || !hashSet.contains(Integer.valueOf(((TLRPC.TL_forumTopic) l.get(i)).id))) {
                    arrayList.add(new s7c(0, (TLRPC.TL_forumTopic) l.get(i)));
                }
            }
            if (!arrayList.isEmpty() && !z6cVar.e(j) && this.W0) {
                arrayList.add(new s7c(1, null));
            }
            int size2 = arrayList.size();
            if (this.fragmentBeginToShow && z2 && size2 > size) {
                this.L0.b(size + 4);
                z = false;
            }
            this.y = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                s7c s7cVar = (s7c) arrayList.get(i2);
                if (s7cVar != null && (tL_forumTopic = s7cVar.c) != null && tL_forumTopic.hidden) {
                    this.y++;
                }
            }
            m7c m7cVar = this.O;
            if (m7cVar != null) {
                if9 itemAnimator = m7cVar.getItemAnimator();
                if (z) {
                    o7cVar = this.J0;
                } else {
                    o7cVar = null;
                }
                if (itemAnimator != o7cVar) {
                    m7c m7cVar2 = this.O;
                    if (z) {
                        o7cVar2 = this.J0;
                    }
                    m7cVar2.setItemAnimator(o7cVar2);
                }
            }
            r7c r7cVar = this.r;
            if (r7cVar != null) {
                r7cVar.E(arrayList2, arrayList);
            }
            if ((this.D0 || size == 0) && (d7cVar = this.G) != null) {
                d7cVar.g1(0, 0);
                this.D0 = false;
            }
        }
        C0();
        Z0();
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(jwb.t8));
        hashSet.add(Integer.valueOf(jwb.A8));
        hashSet.add(Integer.valueOf(jwb.v8));
        hashSet.add(Integer.valueOf(jwb.s8));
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
        iq5 iq5Var;
        iq5 iq5Var2;
        am3 am3Var = this.N0;
        if (am3Var != null && am3Var.X) {
            i = am.M(72.0f);
        } else {
            i = 0;
        }
        this.f1 = i;
        am3 am3Var2 = this.N0;
        if (am3Var2 != null && am3Var2.X) {
            i2 = am.M(64.0f);
        } else {
            i2 = 0;
        }
        this.g1 = i2;
        i7c i7cVar = new i7c(this, context);
        this.d = i7cVar;
        this.fragmentView = i7cVar;
        hxb.h(jwb.d6, getResourceProvider(), i7cVar);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setClipContent(true);
        a aVar = this.actionBar;
        if ((!am.R1() || ((iq5Var2 = this.parentLayout) != null && ((ActionBarLayout) iq5Var2).b)) && !this.inPreviewMode) {
            z = true;
        } else {
            z = false;
        }
        aVar.setOccupyStatusBar(z);
        if (this.inPreviewMode) {
            this.actionBar.setBackgroundColor(0);
            this.actionBar.setInterceptTouches(false);
        }
        this.actionBar.setBackButtonDrawable(new oe0(false));
        this.actionBar.setActionBarMenuOnItemClick(new l7c(this, context));
        this.actionBar.setOnClickListener(new View.OnClickListener(this) {
            public final z7c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                t7 t7Var;
                byte b2 = r2;
                z7c z7cVar = this.b;
                switch (b2) {
                    case 0:
                        if (!z7cVar.t0) {
                            z7cVar.M0(false);
                            return;
                        }
                        return;
                    case 1:
                        z7cVar.presentFragment(f6c.g0(z7cVar.a, 0L));
                        return;
                    case 2:
                        z7cVar.getMessagesController().f2(-z7cVar.a, null, z7cVar.f());
                        z7cVar.T0(false);
                        return;
                    case 3:
                        z7cVar.finishPreviewFragment();
                        return;
                    default:
                        am3 am3Var3 = z7cVar.N0;
                        if (am3Var3 != null && (t7Var = am3Var3.k0) != null) {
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
                public final z7c b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    t7 t7Var;
                    byte b2 = r2;
                    z7c z7cVar = this.b;
                    switch (b2) {
                        case 0:
                            if (!z7cVar.t0) {
                                z7cVar.M0(false);
                                return;
                            }
                            return;
                        case 1:
                            z7cVar.presentFragment(f6c.g0(z7cVar.a, 0L));
                            return;
                        case 2:
                            z7cVar.getMessagesController().f2(-z7cVar.a, null, z7cVar.f());
                            z7cVar.T0(false);
                            return;
                        case 3:
                            z7cVar.finishPreviewFragment();
                            return;
                        default:
                            am3 am3Var3 = z7cVar.N0;
                            if (am3Var3 != null && (t7Var = am3Var3.k0) != null) {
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
            this.q0.setSearchFieldHint(jh6.M0(2131745492, null));
            EditTextBoldCursor searchField = this.q0.getSearchField();
            hxb.X(searchField, jwb.G6, getResourceProvider());
            hxb.D(searchField, jwb.Hj, getResourceProvider());
            hxb.v(searchField, jwb.Ne, getResourceProvider());
        }
        boolean z5 = x.c;
        a aVar2 = x.b;
        if (z5) {
            i3 = aVar2.r0;
        } else {
            i3 = aVar2.q0;
        }
        t7 b2 = x.b(0, 2131231250, null, i3, null, am.M(48.0f), null, null);
        this.r0 = b2;
        b2.setContentDescription(jh6.M0(2131754834, null));
        this.r0.e(1, 2131232123, jh6.M0(2131743578, null));
        this.S = this.r0.e(2, 2131232055, jh6.M0(2131754394, null));
        t7 t7Var = this.r0;
        this.U = t7Var.d(14, 0, new z99(2131623944, am.M(24.0f), am.M(24.0f)), jh6.M0(2131753572, null), true, false, t7Var.n0);
        this.R = this.r0.e(3, 2131232415, jh6.M0(2131751661, null));
        this.V = this.r0.e(15, 2131232343, jh6.M0(2131745886, null));
        this.T = this.r0.d(11, 2131232205, null, jh6.M0(2131748717, null), true, false, null);
        aa2 aa2Var = new aa2(context, this, false, this.resourceProvider);
        this.f = aa2Var;
        aa2Var.getAvatarImageView().setRoundRadius(am.M(16.0f));
        aa2 aa2Var2 = this.f;
        if ((!am.R1() || ((iq5Var = this.parentLayout) != null && ((ActionBarLayout) iq5Var).b)) && !this.inPreviewMode) {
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
        this.actionBar.addView(this.f, 0, b1f.d(-2, -1.0f, 51, 56.0f, 0.0f, 86.0f, 0.0f));
        if (!this.u0) {
            this.f.getAvatarImageView().setOnClickListener(new h6(this, (byte) 17));
        }
        this.O = new m7c(this, context);
        frc frcVar = new frc(this.d);
        ViewGroup viewGroup = this.d;
        tm0 tm0Var = this.m1;
        tm0Var.h = frcVar;
        tm0Var.i = viewGroup;
        m7c m7cVar = this.O;
        am3 am3Var3 = this.N0;
        if (am3Var3 != null) {
            viewGroup = (ViewGroup) am3Var3.getFragmentView();
        }
        m7c m7cVar2 = this.O;
        Objects.requireNonNull(m7cVar2);
        this.n1 = new tpc(m7cVar, viewGroup, new uh5(m7cVar2, (byte) 2));
        this.O.H0(new xr4(this, (byte) 6));
        SpannableString spannableString = new SpannableString("#");
        yr4 d = zr4.d(getParentActivity(), 0.85f, -1, false);
        d.setBounds(0, am.M(2.0f), am.M(f), am.M(18.0f));
        spannableString.setSpan(new ImageSpan(d, 2), 0, 1, 33);
        ek3 ek3Var = new ek3(this, am.J2(jh6.M0(2131754714, null), spannableString, "#"), am.J2(jh6.M0(2131754716, null), spannableString, "#"));
        this.x = ek3Var;
        ek3Var.b();
        if (this.F) {
            b = 2;
        } else {
            b = 0;
        }
        this.E = b;
        ek3 ek3Var2 = this.x;
        if (b != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        ek3Var2.X = z4;
        o7c o7cVar = new o7c(this);
        this.O.setHideIfEmpty(false);
        o7cVar.m = false;
        o7cVar.C = false;
        m7c m7cVar3 = this.O;
        this.J0 = o7cVar;
        m7cVar3.setItemAnimator(o7cVar);
        this.O.setOnScrollListener(new p7c(this, (byte) 0));
        m7c m7cVar4 = this.O;
        m7cVar4.X1 = true;
        m7cVar4.Y1 = false;
        ce9 ce9Var = new ce9(m7cVar4, true);
        this.L0 = ce9Var;
        this.O.setItemsEnterAnimator(ce9Var);
        this.O.setOnItemClickListener(new cb9(this, (byte) 25));
        this.O.setOnItemLongClickListener(new b7c(this));
        this.O.setOnScrollListener(new p7c(this, (byte) 1));
        m7c m7cVar5 = this.O;
        d7c d7cVar = new d7c(this);
        this.G = d7cVar;
        m7cVar5.setLayoutManager(d7cVar);
        this.O.setAdapter(this.r);
        this.O.setClipToPadding(false);
        this.O.j(new e7c(this));
        y7c y7cVar = new y7c(this);
        this.Q = y7cVar;
        f7c f7cVar = new f7c(this, y7cVar);
        this.P = f7cVar;
        f7cVar.h(this.O);
        this.d.addView(this.O, b1f.c(-1.0f, -1));
        ((ViewGroup.MarginLayoutParams) this.O.getLayoutParams()).topMargin = -am.M(100.0f);
        gt4 gt4Var = new gt4(this.resourceProvider, getParentActivity(), false);
        this.h = gt4Var;
        this.d.addView(gt4Var, gt4.b());
        this.h.setOnClickListener(new View.OnClickListener(this) {
            public final z7c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                t7 t7Var2;
                byte b22 = r2;
                z7c z7cVar = this.b;
                switch (b22) {
                    case 0:
                        if (!z7cVar.t0) {
                            z7cVar.M0(false);
                            return;
                        }
                        return;
                    case 1:
                        z7cVar.presentFragment(f6c.g0(z7cVar.a, 0L));
                        return;
                    case 2:
                        z7cVar.getMessagesController().f2(-z7cVar.a, null, z7cVar.f());
                        z7cVar.T0(false);
                        return;
                    case 3:
                        z7cVar.finishPreviewFragment();
                        return;
                    default:
                        am3 am3Var32 = z7cVar.N0;
                        if (am3Var32 != null && (t7Var2 = am3Var32.k0) != null) {
                            t7Var2.performClick();
                            return;
                        }
                        return;
                }
            }
        });
        this.h.c.setImageResource(2131231272);
        this.h.c.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.h.c.setPadding(am.M(12.0f), am.M(12.0f), am.M(12.0f), am.M(12.0f));
        this.h.setContentDescription(jh6.M0(2131751661, null));
        ao4 ao4Var = new ao4(context, null);
        ao4Var.setViewType(24);
        ao4Var.setVisibility(8);
        ao4Var.x = true;
        d6c d6cVar = new d6c(context, (byte) 1);
        TextView textView = new TextView(context);
        d6cVar.d = textView;
        if (jh6.a0) {
            spannableStringBuilder = new SpannableStringBuilder("  ");
            spannableStringBuilder.setSpan(new wo2(2131230877, 0), 0, 1, 0);
            spannableStringBuilder.append((CharSequence) jh6.M0(2131743831, null));
        } else {
            spannableStringBuilder = new SpannableStringBuilder(jh6.M0(2131743831, null));
            spannableStringBuilder.append((CharSequence) "  ");
            spannableStringBuilder.setSpan(new wo2(2131230875, 0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        }
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 14.0f);
        textView.setLayerType(2, null);
        hxb.X(textView, jwb.y6, getResourceProvider());
        boolean z6 = jh6.a0;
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
        d6cVar.addView(textView, b1f.d(-2, -2.0f, 81, f2, 0.0f, f3, 32.0f));
        this.n = d6cVar;
        textView.setAlpha(0.0f);
        u42 u42Var = new u42(this, context, ao4Var);
        this.E0 = u42Var;
        try {
            u42Var.b.getImageReceiver().M(2);
        } catch (Exception unused) {
        }
        this.E0.e(this.K0, this.fragmentBeginToShow);
        this.E0.d.setText(jh6.M0(2131747800, null));
        Z0();
        this.n.addView(ao4Var);
        this.n.addView(this.E0);
        this.d.addView(this.n);
        this.O.setEmptyView(this.n);
        this.p0 = new dz8(context, (byte) 18);
        eic eicVar = new eic(context);
        this.M = eicVar;
        this.p0.addView(eicVar);
        this.d.addView(this.p0, b1f.e(-1, 51, 80));
        this.M.setOnClickListener(new g7c(this));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.o0 = radialProgressView;
        radialProgressView.setSize(am.M(22.0f));
        this.o0.setVisibility(4);
        this.p0.addView(this.o0, b1f.e(30, 30, 17));
        ImageView imageView = new ImageView(context);
        this.X0 = imageView;
        imageView.setImageResource(2131231992);
        this.X0.setContentDescription(jh6.M0(2131752000, null));
        ImageView imageView2 = this.X0;
        int i4 = jwb.Ue;
        imageView2.setBackground(awb.c(null, awb.b(getThemedColor(i4))));
        hxb.s(this.X0, i4, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
        this.X0.setScaleType(ImageView.ScaleType.CENTER);
        this.p0.addView(this.X0, b1f.d(36, 36.0f, 53, 0.0f, 6.0f, 2.0f, 0.0f));
        this.X0.setOnClickListener(new View.OnClickListener(this) {
            public final z7c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                t7 t7Var2;
                byte b22 = r2;
                z7c z7cVar = this.b;
                switch (b22) {
                    case 0:
                        if (!z7cVar.t0) {
                            z7cVar.M0(false);
                            return;
                        }
                        return;
                    case 1:
                        z7cVar.presentFragment(f6c.g0(z7cVar.a, 0L));
                        return;
                    case 2:
                        z7cVar.getMessagesController().f2(-z7cVar.a, null, z7cVar.f());
                        z7cVar.T0(false);
                        return;
                    case 3:
                        z7cVar.finishPreviewFragment();
                        return;
                    default:
                        am3 am3Var32 = z7cVar.N0;
                        if (am3Var32 != null && (t7Var2 = am3Var32.k0) != null) {
                            t7Var2.performClick();
                            return;
                        }
                        return;
                }
            }
        });
        this.X0.setVisibility(8);
        T0(false);
        pgb pgbVar = new pgb((byte) 4, context, this);
        this.e = pgbVar;
        if (this.N0 == null) {
            this.d.addView(pgbVar, b1f.e(-1, -1, 119));
        }
        v7c v7cVar = new v7c(this, context);
        this.s0 = v7cVar;
        v7cVar.setVisibility(8);
        this.e.addView(this.s0, b1f.d(-1, -1.0f, 119, 0.0f, 44.0f, 0.0f, 0.0f));
        v7c v7cVar2 = this.s0;
        int i5 = jwb.d6;
        hxb.h(i5, getResourceProvider(), v7cVar2);
        this.actionBar.setDrawBlurBackground(new b7c(this));
        getMessagesStorage().F0(this.a, true, null, true, false, 0);
        dm3 dm3Var = new dm3(context);
        this.V0 = dm3Var;
        dm3Var.setPadding(am.M(11.0f), am.M(21.0f), am.M(11.0f), am.M(21.0f));
        rm0 c = tm0Var.c(this.V0, o2e.n(this.resourceProvider), false);
        zr8.r(c, am.M(24.0f), 7.0f);
        this.V0.setBlurredBackground(c);
        this.V0.setOnAnimatedHeightChangedListener(new xr4(this, (byte) 1));
        this.d.addView(this.V0, b1f.d(-1, -2.0f, 48, 0.0f, -14.0f, 0.0f, 0.0f));
        TLRPC.Chat f4 = f();
        if (f4 != null) {
            w02 w02Var = new w02(this, f4);
            this.S0 = w02Var;
            this.V0.addView(w02Var.b(), b1f.o(-1, 40));
            this.V0.i(3, this.S0.b());
            this.V0.h(this.S0.b());
            w02 w02Var2 = this.S0;
            w02Var2.m = new b7c(this);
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
            ja1 ja1Var = new ja1(this, context, this);
            this.H0 = ja1Var;
            this.G0.addView(ja1Var);
            this.V0.setCallFragmentContextView(this.H0);
        }
        FrameLayout.LayoutParams c2 = b1f.c(-2.0f, -1);
        if (this.inPreviewMode) {
            c2.topMargin = am.m;
        }
        if (!isInPreviewMode()) {
            this.d.addView(this.actionBar, c2);
        }
        A0();
        ly8 ly8Var = new ly8((byte) 15, context, this);
        this.Q0 = ly8Var;
        ly8Var.setForeground(new ColorDrawable(vo2.o(getThemedColor(i5), 100)));
        this.Q0.setFocusable(false);
        this.Q0.setImportantForAccessibility(2);
        this.Q0.setOnClickListener(new View.OnClickListener(this) {
            public final z7c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                t7 t7Var2;
                byte b22 = r2;
                z7c z7cVar = this.b;
                switch (b22) {
                    case 0:
                        if (!z7cVar.t0) {
                            z7cVar.M0(false);
                            return;
                        }
                        return;
                    case 1:
                        z7cVar.presentFragment(f6c.g0(z7cVar.a, 0L));
                        return;
                    case 2:
                        z7cVar.getMessagesController().f2(-z7cVar.a, null, z7cVar.f());
                        z7cVar.T0(false);
                        return;
                    case 3:
                        z7cVar.finishPreviewFragment();
                        return;
                    default:
                        am3 am3Var32 = z7cVar.N0;
                        if (am3Var32 != null && (t7Var2 = am3Var32.k0) != null) {
                            t7Var2.performClick();
                            return;
                        }
                        return;
                }
            }
        });
        this.Q0.setFitsSystemWindows(true);
        this.W = true;
        if (this.inPreviewMode && am.R1()) {
            Iterator it = getParentLayout().getFragmentStack().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                e eVar = (e) it.next();
                if (eVar instanceof am3) {
                    am3 am3Var4 = (am3) eVar;
                    if (am3Var4.K3()) {
                        yk7 yk7Var = am3Var4.r2;
                        if (yk7Var.a == j) {
                            this.R0 = yk7Var.b;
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
        if (ve2.R(f())) {
            getMessagesController().G0().a(j, new ox9(this, (byte) 22));
        }
        View view = this.fragmentView;
        b7c b7cVar = new b7c(this);
        WeakHashMap weakHashMap = qpc.a;
        ipc.i(view, b7cVar);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatFull chatFull;
        int i3 = ru7.V;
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
        } else if (i == ru7.A5) {
            T0(false);
        } else if (i == ru7.s3) {
            if (j == (-((Long) objArr[2]).longValue())) {
                this.Y = (TL_stories.TL_premium_boostsStatus) objArr[0];
            }
        } else if (i == ru7.v5) {
            if (j == ((Long) objArr[0]).longValue()) {
                a1(false, true);
                if (objArr.length > 1 && ((Boolean) objArr[1]).booleanValue()) {
                    A0();
                }
                C0();
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = li7.w5;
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
        } else if (i == ru7.r) {
            a1(false, false);
        } else if (i == ru7.x2) {
            Long l = (Long) objArr[0];
            if (j == l.longValue()) {
                this.I0 = getMessagesController().g1(l.longValue(), false, null);
                ja1 ja1Var = this.H0;
                if (ja1Var != null) {
                    ja1Var.a(!this.fragmentBeginToShow);
                }
                B0(false);
            }
        } else if (i == ru7.h0) {
            a1(false, false);
            T0(true);
        } else if (i != ru7.w5 && i == ru7.s) {
            removeSelfFromStack(true);
        }
        if (i == ru7.j0 && getParentActivity() != null && this.inPreviewMode && am.R1()) {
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
    public final te2 getGroupCall() {
        te2 te2Var = this.I0;
        if (te2Var != null && (te2Var.b instanceof TLRPC.TL_groupCall)) {
            return te2Var;
        }
        return null;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        v7c v7cVar = this.s0;
        if (v7cVar != null && v7cVar.a0 != null) {
            int i = ab5.h;
        }
        return arrayList;
    }

    @Override
    public final TLRPC.User i() {
        return null;
    }

    @Override
    public final boolean isLightStatusBar() {
        int i;
        if (this.t0) {
            i = jwb.d6;
        } else {
            i = jwb.s8;
        }
        int themedColor = getThemedColor(i);
        if (this.actionBar.C()) {
            themedColor = getThemedColor(jwb.w8);
        }
        if (vo2.h(themedColor) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final v45 j() {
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
                this.actionBar.F(this.q0.T(false));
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
            aVar.s(true);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        li7 messagesController = getMessagesController();
        long j = this.a;
        messagesController.e3(0, j, true);
        long j2 = -j;
        this.e1 = getMessagesController().C4(j2);
        ru7.f(this.currentAccount).b(this, ru7.A5);
        ru7.f(this.currentAccount).b(this, ru7.s3);
        ru7.f(this.currentAccount).b(this, ru7.V);
        ru7.f(this.currentAccount).b(this, ru7.v5);
        ru7.f(this.currentAccount).b(this, 2);
        ru7.f(this.currentAccount).b(this, ru7.r);
        ru7.f(this.currentAccount).b(this, ru7.x2);
        ru7.f(this.currentAccount).b(this, ru7.h0);
        ru7.f(this.currentAccount).b(this, ru7.w5);
        ru7.f(this.currentAccount).b(this, ru7.s);
        ru7.f(this.currentAccount).b(this, ru7.j0);
        a1(false, false);
        e9a.s(this.currentAccount);
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j));
        if (ve2.T(M0)) {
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
        ru7.f(this.currentAccount).n(this, ru7.A5);
        ru7.f(this.currentAccount).n(this, ru7.s3);
        ru7.f(this.currentAccount).n(this, ru7.V);
        ru7.f(this.currentAccount).n(this, ru7.v5);
        ru7.f(this.currentAccount).n(this, 2);
        ru7.f(this.currentAccount).n(this, ru7.r);
        ru7.f(this.currentAccount).n(this, ru7.x2);
        ru7.f(this.currentAccount).n(this, ru7.h0);
        ru7.f(this.currentAccount).n(this, ru7.w5);
        ru7.f(this.currentAccount).n(this, ru7.s);
        ru7.f(this.currentAccount).n(this, ru7.j0);
        li7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        if (ve2.T(M0)) {
            getMessagesController().k5(M0, this.classGuid, true, null);
        }
        super.onFragmentDestroy();
        if (this.e1) {
            this.e1 = false;
            getMessagesController().m4(-j);
        }
        am3 am3Var = this.N0;
        if (am3Var != null && am3Var.H3 != null) {
            am3Var.getActionBar().setSearchAvatarImageView(null);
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
        z6c z6cVar = getMessagesController().j4;
        LongSparseIntArray longSparseIntArray = z6cVar.r;
        long j = this.a;
        longSparseIntArray.put(j, longSparseIntArray.get(j, 0) + 1);
        z6cVar.y(j, true);
        this.H = false;
        am.Y3(this.O);
        this.H = true;
        setBulletinDelegate(new cz(this, (byte) 23));
        if (this.inPreviewMode && !getMessagesController().v2(-j)) {
            finishFragment();
        }
    }

    @Override
    public final void onSlideProgress(boolean z, float f) {
        if (uma.o() != 0 && this.U0) {
            Q0(f);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        int b;
        super.onThemeColorsChanged();
        s45 s45Var = this.l1;
        if (s45Var != null) {
            s45Var.a(getThemedColor(jwb.d6));
        }
        if (this.X0 != null && (b = awb.b(getThemedColor(jwb.Ue))) != this.r1) {
            this.r1 = b;
            jwb.H1(this.X0.getBackground(), b, true);
        }
        for (int i = 0; i < 2; i++) {
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.M(getThemedColor(jwb.G8), true);
            this.actionBar.N(getThemedColor(jwb.E8), false, true);
            this.actionBar.N(getThemedColor(jwb.F8), true, true);
            this.actionBar.O(getThemedColor(jwb.I5), true);
        }
        ly8 ly8Var = this.Q0;
        if (ly8Var != null && (ly8Var.getForeground() instanceof ColorDrawable)) {
            ((ColorDrawable) this.Q0.getForeground()).setColor(vo2.o(getThemedColor(jwb.d6), 100));
        }
        U0();
        try {
            a aVar2 = this.actionBar;
            if (aVar2 != null) {
                aVar2.setActionModeColor(getThemedColor(jwb.d6));
            }
            ek3 ek3Var = this.x;
            if (ek3Var != null) {
                ek3Var.h();
            }
            if (this.actionBar != null && this.c1) {
                Y0();
            }
            NumberTextView numberTextView = this.d0;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(jwb.y8));
            }
            t7 t7Var = this.q0;
            if (t7Var != null && t7Var.getSearchField() != null) {
                this.q0.getSearchField().setCursorColor(getThemedColor(jwb.Ne));
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        sk3 sk3Var;
        ly8 ly8Var;
        super.onTransitionAnimationEnd(z, z2);
        if (z && (ly8Var = this.Q0) != null) {
            if (ly8Var.getParent() != null) {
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
                am3 am3Var = this.M0;
                if (am3Var != null) {
                    am3Var.removeSelfFromStack();
                }
            } else if (this.J) {
                removeSelfFromStack();
                am3 am3Var2 = this.N0;
                if (am3Var2 != null && (sk3Var = am3Var2.H3) != null && sk3Var.c()) {
                    this.N0.H3.a();
                }
            }
        }
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        ly8 ly8Var = this.Q0;
        if (ly8Var != null && ly8Var.getVisibility() == 0) {
            ly8 ly8Var2 = this.Q0;
            if (z) {
                ly8Var2.setAlpha(1.0f - f);
            } else {
                ly8Var2.setAlpha(f);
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
    public final aa2 r() {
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
            this.f.setTranslationX((1.0f - f) * am.M(40.0f));
        }
    }

    @Override
    public final void w() {
        this.O.C0(0);
    }

    public final void y0(boolean z) {
        float f;
        boolean z2;
        sk3 sk3Var;
        this.t0 = z;
        ValueAnimator valueAnimator = this.Z0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.Z0.cancel();
        }
        if (this.b1 == null) {
            brc k = this.s0.k(8, false);
            this.b1 = k;
            if (this.N0 != null) {
                hxb.h(jwb.d6, getResourceProvider(), k);
            }
            this.e.addView(this.b1, b1f.c(44.0f, -1));
        }
        float f2 = this.X;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.Z0 = ValueAnimator.ofFloat(f2, f);
        am.W3(this.s0, false, 1.0f, true, true);
        am3 am3Var = this.N0;
        if (am3Var != null && (sk3Var = am3Var.H3) != null) {
            sk3Var.N = !z;
        }
        if (!z && this.s0.getVisibility() == 0 && this.s0.getAlpha() == 1.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.a1 = z2;
        this.Z0.addUpdateListener(new pmb(this, (byte) 8));
        this.s0.setVisibility(0);
        if (!z) {
            this.r0.setVisibility(0);
        } else {
            am.Y2(getParentActivity(), this.classGuid);
            V0(false);
        }
        this.Z0.addListener(new k7c(this, z, (byte) 0));
        this.Z0.setDuration(200L);
        this.Z0.setInterpolator(r63.f);
        this.Z0.start();
        ru7.e().k(ru7.w4, Boolean.TRUE);
    }

    public final void z0() {
        ct3 ct3Var;
        View view;
        a aVar;
        float f;
        int i;
        if (Build.VERSION.SDK_INT >= 31 && (ct3Var = this.i1) != null) {
            int M = am.M(48.0f);
            int M2 = am.M(48.0f) + ((int) this.V0.c(am.M(14.0f)));
            am3 am3Var = this.N0;
            if (am3Var != null) {
                view = am3Var.fragmentView;
                aVar = am3Var.getActionBar();
            } else {
                view = this.fragmentView;
                aVar = this.actionBar;
            }
            int measuredHeight = (view.getMeasuredHeight() - this.h1) - am.M(8.0f);
            this.p1.set(0.0f, -M, view.getMeasuredWidth(), aVar.getMeasuredHeight() + M + M2);
            RectF rectF = this.q1;
            rectF.set(0.0f, measuredHeight - am.M(56.0f), view.getMeasuredWidth(), measuredHeight);
            if (ae6.e(262144)) {
                f = 0.0f;
            } else {
                f = -am.M(48.0f);
            }
            rectF.inset(0.0f, f);
            if (this.N0 != null) {
                i = 2;
            } else {
                i = 1;
            }
            ct3Var.g(i, this.o1);
            ct3Var.e(this.n1, view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }

    @Override
    public final void G() {
    }

    @Override
    public final void s() {
    }

    @Override
    public final void k(int i, int i2, boolean z, int i3, boolean z2, int i4) {
    }
}
