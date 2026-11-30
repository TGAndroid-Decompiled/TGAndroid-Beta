package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public final class zn7 extends e implements jk6, ap7, f4d {
    public static final bb4 i0 = new bb4(null, 0, null);
    public float E;
    public ValueAnimator F;
    public int G;
    public ot8 H;
    public d51 I;
    public Boolean J;
    public qn7 K;
    public doa L;
    public boolean M;
    public boolean N;
    public int O;
    public int P;
    public String Q;
    public hn7 R;
    public coa S;
    public boolean T;
    public final xn7 U;
    public final HashMap V;
    public final HashMap W;
    public final tn7[] X;
    public final za4[] Y;
    public final hn7 Z;
    public l05 a;
    public final jb4 a0;
    public final wn7[] b;
    public String b0;
    public final ArrayList c;
    public boolean c0;
    public final HashSet d;
    public j49 d0;
    public final HashSet e;
    public j49 e0;
    public boolean f;
    public final HashMap f0;
    public final int[] g0;
    public boolean h;
    public sb h0;
    public boolean n;
    public boolean r;
    public boolean s;
    public kr1 w;
    public pn7 x;
    public qj3 y;

    public zn7() {
        super(null);
        float f;
        this.b = new wn7[]{new wn7(), new wn7(), new wn7()};
        this.c = new ArrayList();
        this.d = new HashSet();
        this.e = new HashSet();
        this.Q = "";
        boolean z = ce7.e1().getBoolean("news_expanded", false);
        this.T = z;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.U = new xn7(this, f, f);
        this.V = new HashMap();
        this.W = new HashMap();
        this.X = new tn7[3];
        this.Y = new za4[3];
        this.Z = new hn7(this, (byte) 2);
        this.a0 = new jb4(new bv3((byte) 21), new ua4(ab4.i(this.currentAccount), (byte) 0));
        this.f0 = new HashMap();
        this.g0 = new int[]{-1, -1, -1};
    }

    public static String E0(int i, y57 y57Var) {
        return i + "_" + y57.B0(y57Var.k) + "_" + y57Var.e1();
    }

    public static String H0(TLRPC.Message message) {
        Object valueOf;
        StringBuilder sb = new StringBuilder();
        sb.append(y57.B0(message));
        sb.append(":");
        if (message.grouped_id != 0) {
            valueOf = "g" + message.grouped_id;
        } else {
            valueOf = Integer.valueOf(message.id);
        }
        sb.append(valueOf);
        return sb.toString();
    }

    public static void P0(wn7 wn7Var) {
        vn7 vn7Var = wn7Var.f;
        if (vn7Var != null) {
            vn7Var.g3.O(true);
        }
    }

    public static kqb X(zn7 zn7Var) {
        return zn7Var.resourceProvider;
    }

    public static kqb Y(zn7 zn7Var) {
        return zn7Var.resourceProvider;
    }

    public static void e0(ViewGroup viewGroup, boolean z) {
        float f;
        vi7 vi7Var;
        viewGroup.animate().cancel();
        if (z) {
            viewGroup.setVisibility(0);
        }
        ViewPropertyAnimator animate = viewGroup.animate();
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ViewPropertyAnimator interpolator = animate.alpha(f).scaleX(1.0f).scaleY(1.0f).setDuration(220L).setInterpolator(t43.h);
        if (z) {
            vi7Var = null;
        } else {
            vi7Var = new vi7(viewGroup, (byte) 6);
        }
        interpolator.withEndAction(vi7Var).start();
    }

    public static void f0(wn7 wn7Var, List list, bb4 bb4Var) {
        HashMap hashMap = wn7Var.d;
        if (bb4Var.a != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                TLRPC.Message message = (TLRPC.Message) it.next();
                if (message != null && message.peer_id != null && !hashMap.containsKey(H0(message))) {
                    hashMap.put(H0(message), bb4Var);
                }
            }
        }
    }

    public static float s0(View view, float f) {
        int height;
        if (view instanceof la4) {
            la4 la4Var = (la4) view;
            if (f < 0.0f) {
                f = la4Var.getProgress();
            }
            height = gl.V1(Math.max(0.0f, Math.min(1.0f, f)), la4Var.V, la4Var.W);
        } else if (view instanceof w94) {
            w94 w94Var = (w94) view;
            if (f < 0.0f) {
                w94Var.b();
            }
            throw null;
        } else {
            height = view.getHeight();
        }
        return height;
    }

    @Override
    public final o05 A() {
        return getBaseSimpleGlass().d();
    }

    public final void A0() {
        if (!this.n && !this.h) {
            this.n = true;
            this.r = false;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(new TL_feed.TL_feed_getInterestCategories(), new in7(this, (byte) 0)), this.classGuid);
        }
    }

    public final void B0(int i, boolean z) {
        TL_feed.TL_feed_getForYou tL_feed_getForYou;
        TL_feed.FeedPosition feedPosition;
        sa4 sa4Var;
        wn7 wn7Var = this.b[i];
        if (!this.h) {
            if (wn7Var.k) {
                wn7Var.o |= z;
            } else if (z || !wn7Var.m) {
                if (i == 2) {
                    if (!TextUtils.isEmpty(this.Q)) {
                        if (!z && (this.R != null || !wn7Var.l)) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                String str = this.Q;
                wn7Var.p = z;
                wn7Var.q = z;
                if (z && (sa4Var = wn7Var.h) != null) {
                    sa4Var.setRefreshing(true);
                }
                wn7Var.k = true;
                wn7Var.n = false;
                P0(wn7Var);
                if (i != 0 && i != 2) {
                    TL_feed.TL_feed_getFeed tL_feed_getFeed = new TL_feed.TL_feed_getFeed();
                    tL_feed_getFeed.limit = 30;
                    if (z) {
                        feedPosition = null;
                    } else {
                        feedPosition = wn7Var.r;
                    }
                    tL_feed_getFeed.offset_position = feedPosition;
                    tL_feed_getForYou = tL_feed_getFeed;
                } else {
                    TL_feed.TL_feed_getForYou tL_feed_getForYou2 = new TL_feed.TL_feed_getForYou();
                    tL_feed_getForYou2.limit = 30;
                    if (i == 2) {
                        tL_feed_getForYou2.query = str;
                    }
                    tL_feed_getForYou = tL_feed_getForYou2;
                }
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_getForYou, new yb7(this, wn7Var, i, str, z)), this.classGuid);
            }
        }
    }

    public final void C0(wn7 wn7Var) {
        vn7 vn7Var;
        int i;
        int i2;
        int i3;
        if (!this.h && (vn7Var = wn7Var.f) != null) {
            int K0 = vn7Var.f3.K0();
            int M0 = wn7Var.f.f3.M0();
            if (K0 >= 0) {
                TLRPC.Message message = null;
                while (K0 <= M0) {
                    tac G = wn7Var.f.g3.G(K0);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof y57) {
                            TLRPC.Message message2 = ((y57) obj).k;
                            if (message == null || (i2 = message2.date) > (i3 = message.date) || (i2 == i3 && message2.id > message.id)) {
                                message = message2;
                            }
                        }
                    }
                    K0++;
                }
                if (message != null) {
                    TL_feed.FeedPosition feedPosition = new TL_feed.FeedPosition();
                    int i4 = message.date;
                    feedPosition.date = i4;
                    feedPosition.peer = message.peer_id;
                    int i5 = message.id;
                    feedPosition.id = i5;
                    TL_feed.FeedPosition feedPosition2 = wn7Var.s;
                    if (feedPosition2 != null && i4 <= (i = feedPosition2.date) && (i4 != i || i5 <= feedPosition2.id)) {
                        return;
                    }
                    wn7Var.s = feedPosition;
                    jn7 jn7Var = wn7Var.t;
                    if (jn7Var != null) {
                        gl.r(jn7Var);
                    }
                    jn7 jn7Var2 = new jn7(this, wn7Var, (byte) 1);
                    wn7Var.t = jn7Var2;
                    gl.e3(jn7Var2, 500L);
                }
            }
        }
    }

    public final void D0() {
        View m;
        float s0;
        int i = 0;
        while (true) {
            wn7[] wn7VarArr = this.b;
            if (i < wn7VarArr.length) {
                vn7 vn7Var = wn7VarArr[i].f;
                if (vn7Var != null) {
                    for (int i2 = 0; i2 < vn7Var.getChildCount(); i2++) {
                        View childAt = vn7Var.getChildAt(i2);
                        if (childAt instanceof la4) {
                            ((la4) childAt).s();
                        }
                    }
                    tn7 tn7Var = this.X[i];
                    vn7 vn7Var2 = wn7VarArr[i].f;
                    if (tn7Var != null && vn7Var2 != null && (m = vn7Var2.f3.m(tn7Var.e)) != null) {
                        if (!tn7Var.d) {
                            tn7Var.b = Math.round(s0) - ((tn7Var.f + tn7Var.g) - (s0(m, this.U.b) / 2.0f));
                            tn7Var.d = true;
                        }
                        float s02 = ((tn7Var.f + tn7Var.g) - (s0(m, -1.0f) / 2.0f)) + tn7Var.b;
                        tn7Var.a = s02;
                        tn7Var.c = true;
                        vn7Var2.f3.g1(tn7Var.e, Math.round(s02));
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final void F0(int r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zn7.F0(int):void");
    }

    public final void G0(cv1 cv1Var, int i, y57 y57Var) {
        db4 m0 = m0(i, y57Var, "open_post", null);
        bb4 bb4Var = m0.f;
        if (bb4Var != null) {
            cv1Var.zb = new uy0(bb4Var, new int[]{m0.d}, y57Var.k.grouped_id, SystemClock.elapsedRealtime());
        }
        cv1Var.Ab = m0;
    }

    public final void I0(db4 db4Var) {
        this.a0.b();
        String i = ab4.i(this.currentAccount);
        if (i != null) {
            ab4.e.postRunnable(new ta4(i, db4Var, (byte) 0));
        }
    }

    public final void J0() {
        if (!this.f) {
            HashSet hashSet = this.d;
            if (!hashSet.isEmpty() && !hashSet.equals(this.e)) {
                this.f = true;
                Q0(true);
                TL_feed.TL_feed_setInterestCategories tL_feed_setInterestCategories = new TL_feed.TL_feed_setInterestCategories();
                tL_feed_setInterestCategories.category_ids.addAll(hashSet);
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_setInterestCategories, new zm7(this, tL_feed_setInterestCategories, (byte) 1)), this.classGuid);
            }
        }
    }

    public final void K0(String str) {
        boolean z;
        if (!str.equals(this.Q)) {
            this.Q = str;
            wn7[] wn7VarArr = this.b;
            wn7 wn7Var = wn7VarArr[2];
            hn7 hn7Var = this.R;
            if (hn7Var != null) {
                gl.r(hn7Var);
            }
            this.R = null;
            wn7Var.a.clear();
            wn7Var.b.clear();
            wn7Var.c.clear();
            wn7Var.d.clear();
            h0(2);
            wn7Var.e.clear();
            wn7Var.i = null;
            wn7Var.l = false;
            wn7Var.n = false;
            wn7Var.m = false;
            wn7Var.o = false;
            P0(wn7Var);
            if (this.M && !TextUtils.isEmpty(this.Q)) {
                z = true;
            } else {
                z = false;
            }
            if (this.N != z) {
                this.N = z;
                vn7 vn7Var = wn7VarArr[2].f;
                e0(this.w, !z);
                e0(vn7Var, z);
                if (z) {
                    vn7Var.y0(0);
                }
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(240L);
                duration.addUpdateListener(new gn7(this, (byte) 1));
                duration.start();
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            hn7 hn7Var2 = new hn7(this, (byte) 0);
            this.R = hn7Var2;
            gl.e3(hn7Var2, 500L);
        }
    }

    public final float L0(int i) {
        vn7 vn7Var;
        View m;
        int M = gl.M(48.0f);
        if (i >= 0 && i < 2 && (vn7Var = this.b[i].f) != null && vn7Var.getChildCount() != 0) {
            if (vn7Var.f3.K0() > 0 || (m = vn7Var.f3.m(0)) == null) {
                return M;
            }
            return Math.max(0, Math.min(M, vn7Var.getPaddingTop() - m.getTop()));
        }
        return 0.0f;
    }

    public final void M0(int i, y57 y57Var, boolean z) {
        String str;
        if (z) {
            str = "feed.likePost";
        } else {
            str = "feed.dislikePost";
        }
        I0(m0(i, y57Var, str, null));
        if (z) {
            ks2.v(null, 2131747982, e31.b0(this), 2131624109, 36);
            return;
        }
        gl.e3(new oe7(this, this.b[i], y57Var, (byte) 11), 420L);
        ks2.v(null, 2131747977, e31.b0(this), 2131624108, 36);
    }

    public final void N0(boolean z) {
        if (getParentLayout() != null) {
            for (e eVar : getParentLayout().getFragmentStack()) {
                if (eVar instanceof kk6) {
                    ((kk6) eVar).F.a(z, true);
                }
            }
        }
    }

    @Override
    public final void O() {
        int i = this.P;
        if (this.O == i) {
            return;
        }
        this.O = i;
        Q0(false);
    }

    public final void O0(boolean z) {
        float f;
        if (this.M == z) {
            return;
        }
        this.M = z;
        if (!z) {
            K0("");
        }
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f2 = this.E;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.F = ofFloat;
        ofFloat.addUpdateListener(new gn7(this, (byte) 0));
        this.F.setDuration(350L);
        this.F.setInterpolator(t43.h);
        this.F.start();
    }

    @Override
    public final View Q() {
        return this.fragmentView;
    }

    public final void Q0(boolean z) {
        int q0;
        float f;
        float f2;
        int i;
        HashSet hashSet;
        boolean u0 = u0();
        if (this.H != null) {
            Boolean bool = this.J;
            if (bool == null || bool.booleanValue() != u0) {
                this.J = Boolean.valueOf(u0);
                this.H.animate().cancel();
                ot8 ot8Var = this.H;
                float f3 = 0.0f;
                float f4 = 1.0f;
                if (z) {
                    if (u0) {
                        if (ot8Var.getVisibility() != 0) {
                            this.H.setAlpha(0.0f);
                            this.H.setScaleX(0.7f);
                            this.H.setScaleY(0.7f);
                            this.H.setTranslationY(gl.M(10.0f));
                        }
                        this.H.setVisibility(0);
                        this.H.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setDuration(320L).setInterpolator(t43.h).withEndAction(null).start();
                    } else {
                        ot8Var.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).translationY(gl.M(10.0f)).setDuration(320L).setInterpolator(t43.h).withEndAction(new hn7(this, (byte) 3)).start();
                    }
                } else {
                    if (u0) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    ot8Var.setAlpha(f);
                    ot8 ot8Var2 = this.H;
                    if (u0) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.7f;
                    }
                    ot8Var2.setScaleX(f2);
                    ot8 ot8Var3 = this.H;
                    if (!u0) {
                        f4 = 0.7f;
                    }
                    ot8Var3.setScaleY(f4);
                    ot8 ot8Var4 = this.H;
                    if (!u0) {
                        f3 = gl.M(10.0f);
                    }
                    ot8Var4.setTranslationY(f3);
                    ot8 ot8Var5 = this.H;
                    if (u0) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    ot8Var5.setVisibility(i);
                }
            }
            this.H.setEnabled(!this.f);
            this.I.setLoading(this.f);
            this.I.c(this.d.size(), z);
            this.H.setContentDescription(sc6.M0(2131747975, null) + ", " + hashSet.size());
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.H.getLayoutParams();
            layoutParams.bottomMargin = gl.M(72.0f) + this.G;
            this.H.setLayoutParams(layoutParams);
        }
        int i2 = 0;
        while (true) {
            wn7[] wn7VarArr = this.b;
            if (i2 < wn7VarArr.length) {
                wn7 wn7Var = wn7VarArr[i2];
                if (wn7Var.f != null && wn7Var.f.getPaddingBottom() != (q0 = q0(i2))) {
                    vn7 vn7Var = wn7Var.f;
                    vn7Var.setPadding(0, vn7Var.getPaddingTop(), 0, q0);
                    ViewGroup viewGroup = wn7Var.i;
                    if (viewGroup != null) {
                        viewGroup.requestLayout();
                    }
                }
                i2++;
            } else {
                return;
            }
        }
    }

    public final void R0(boolean z) {
        int i;
        j49 j49Var;
        doa doaVar = this.L;
        if (doaVar != null) {
            if (this.T) {
                i = 2131747988;
            } else {
                i = 2131747985;
            }
            doaVar.setContentDescription(sc6.M0(i, null));
            m49 iconView = this.L.getIconView();
            if (iconView == null) {
                return;
            }
            if (this.d0 == null) {
                j49 j49Var2 = new j49(2131624090, gl.M(24.0f), gl.M(24.0f));
                j49Var2.M(iconView);
                j49Var2.E(true);
                j49Var2.h = true;
                j49Var2.F(0);
                this.d0 = j49Var2;
                j49 j49Var3 = new j49(2131624087, gl.M(24.0f), gl.M(24.0f));
                j49Var3.M(iconView);
                j49Var3.E(true);
                j49Var3.h = true;
                j49Var3.F(0);
                this.e0 = j49Var3;
            }
            if (this.T) {
                j49Var = this.e0;
            } else {
                j49Var = this.d0;
            }
            if (z && (Build.VERSION.SDK_INT < 26 || ValueAnimator.areAnimatorsEnabled())) {
                this.d0.H(0);
                this.e0.H(0);
                iconView.setImageDrawable(j49Var);
                j49Var.start();
                return;
            }
            j49Var.stop();
            j49Var.I(j49Var.e[0] - 1, false, false);
            iconView.setImageDrawable(j49Var);
        }
    }

    public final void S0(int i) {
        wn7 wn7Var;
        int e1;
        String str;
        wn7 wn7Var2 = this.b[i];
        ArrayList arrayList = new ArrayList();
        vn7 vn7Var = wn7Var2.f;
        int i2 = 0;
        while (vn7Var != null && i2 < vn7Var.getChildCount()) {
            View childAt = vn7Var.getChildAt(i2);
            if (childAt instanceof la4) {
                la4 la4Var = (la4) childAt;
                if (la4Var.getMessage() != null && childAt.getAlpha() >= 0.5f) {
                    y57 message = la4Var.getMessage();
                    float y = childAt.getY() + vn7Var.getTranslationY();
                    bb4 bb4Var = (bb4) wn7Var2.d.get(H0(message.k));
                    long B0 = y57.B0(message.k);
                    Integer num = (Integer) wn7Var2.e.get(H0(message.k));
                    if (num != null) {
                        e1 = num.intValue();
                    } else {
                        e1 = message.e1();
                    }
                    int i3 = e1;
                    long j = message.k.grouped_id;
                    float height = y + childAt.getHeight();
                    float paddingTop = vn7Var.getPaddingTop();
                    wn7Var = wn7Var2;
                    float height2 = vn7Var.getHeight() - Math.max(vn7Var.getPaddingBottom(), this.O);
                    if (bb4Var == null) {
                        bb4Var = i0;
                    }
                    y57 message2 = la4Var.getMessage();
                    if (!w0(i, message2)) {
                        str = "card";
                    } else {
                        xn7 xn7Var = (xn7) this.W.get(E0(i, message2));
                        if (la4Var.M && la4Var.b0 > la4Var.c0 && (xn7Var == null || xn7Var.b < 1.0f)) {
                            str = "cut";
                        } else {
                            str = "whole";
                        }
                    }
                    cb4 a = sne.a(B0, i3, j, y, height, paddingTop, height2, new bb4(bb4Var.a, bb4Var.b, str));
                    if (a != null) {
                        arrayList.add(a);
                    }
                    i2++;
                    wn7Var2 = wn7Var;
                }
            }
            wn7Var = wn7Var2;
            i2++;
            wn7Var2 = wn7Var;
        }
        this.Y[i].a.d(arrayList);
    }

    public final void T0() {
        kr1 kr1Var;
        int i;
        int i2;
        float f;
        if (this.y != null && (kr1Var = this.w) != null) {
            int currentPosition = kr1Var.getCurrentPosition();
            float positionAnimated = this.w.getPositionAnimated();
            float f2 = currentPosition;
            float abs = Math.abs(positionAnimated - f2);
            if (positionAnimated > f2) {
                i = currentPosition + 1;
            } else {
                i = currentPosition - 1;
            }
            float S1 = gl.S1(L0(currentPosition), L0(i), abs);
            float p0 = (p0() - gl.M(9.0f)) - S1;
            float r0 = r0();
            this.y.setTranslationY(gl.S1(p0, r0, this.E));
            this.w.setTranslationY((r0 - p0) * this.E);
            float S12 = gl.S1(1.0f - (S1 / gl.M(48.0f)), 1.0f, this.E);
            this.y.setAlpha(S12);
            qj3 qj3Var = this.y;
            int i3 = 4;
            if (S12 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            qj3Var.setVisibility(i2);
            this.y.setBlurredBackgroundVisibility(this.E);
            qj3 qj3Var2 = this.y;
            if (this.E > 0.0f) {
                f = gl.M(1.0f);
            } else {
                f = 0.0f;
            }
            qj3Var2.setTranslationZ(f);
            float f3 = 1.0f - this.E;
            pn7 pn7Var = this.x;
            if (pn7Var != null) {
                pn7Var.setAlpha(f3);
            }
            coa coaVar = this.S;
            if (coaVar != null) {
                coaVar.setAlpha(f3);
                coa coaVar2 = this.S;
                if (f3 > 0.0f) {
                    i3 = 0;
                }
                coaVar2.setVisibility(i3);
                this.simpleActionBar.setMenuPillAlpha(f3);
            }
        }
    }

    @Override
    public final boolean V(MotionEvent motionEvent, boolean z) {
        if (!x0(z)) {
            if (!this.N) {
                kr1 kr1Var = this.w;
                if (kr1Var != null && !kr1Var.s()) {
                    int[] iArr = new int[2];
                    this.simpleActionBar.getLocationOnScreen(iArr);
                    if (motionEvent.getRawY() >= this.simpleActionBar.getHeight() + iArr[1] && !z && this.w.getCurrentPosition() > 0) {
                        return false;
                    }
                } else {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public final boolean clipsScrimUnderOccluders() {
        return true;
    }

    @Override
    public final View createView(Context context) {
        int i;
        this.N = false;
        this.M = false;
        this.Q = "";
        this.simpleActionBar.setActionBarMenuOnItemClick(new ym5(this, (byte) 12));
        coa v = this.simpleActionBar.v();
        this.S = v;
        if (this.T) {
            i = 2131232455;
        } else {
            i = 2131232456;
        }
        this.L = v.a(1, i);
        R0(false);
        FrameLayout f36Var = new f36((byte) 5, context, this);
        gn6 gn6Var = new gn6(this, (byte) 18);
        WeakHashMap weakHashMap = zjc.a;
        rjc.i(f36Var, gn6Var);
        int i2 = pqb.d6;
        nrb.h(i2, getResourceProvider(), f36Var);
        this.fragmentView = f36Var;
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            launchActivity.g1.d.add(this);
        }
        kr1 kr1Var = new kr1((byte) 4, context, this);
        this.w = kr1Var;
        kr1Var.setAllowDisallowInterceptTouch(false);
        this.w.setAdapter(new bn0((byte) 3, context, this));
        f36Var.addView(this.w, que.e(-1, -1, 119));
        wn7[] wn7VarArr = this.b;
        wn7VarArr[2].f = l0(context, 2);
        wn7VarArr[2].f.setAlpha(0.0f);
        wn7VarArr[2].f.setVisibility(8);
        f36Var.addView(wn7VarArr[2].f, que.c(-1.0f, -1));
        eg0 baseSimpleGlass = getBaseSimpleGlass();
        kr1 kr1Var2 = this.w;
        vna vnaVar = this.simpleActionBar;
        kqb kqbVar = this.resourceProvider;
        baseSimpleGlass.m = f36Var;
        baseSimpleGlass.n = kr1Var2;
        baseSimpleGlass.a.c(kr1Var2);
        baseSimpleGlass.j(f36Var, vnaVar, kqbVar);
        this.simpleActionBar.setButtonsGlassColorProvider(awd.n(this.resourceProvider));
        getBaseSimpleGlass().o = new dg0(this, f36Var, (byte) 7);
        getBaseSimpleGlass().n = null;
        qn7 qn7Var = new qn7(this, context);
        this.K = qn7Var;
        qn7Var.setImportantForAccessibility(2);
        f36Var.addView(this.K, f36Var.indexOfChild(this.simpleActionBar), que.e(-1, 0, 48));
        qj3 qj3Var = new qj3(context, this.resourceProvider, (byte) 1);
        qj3Var.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
        qj3Var.setPivotX(0.0f);
        qj3Var.setPivotY(0.0f);
        String M0 = sc6.M0(2131745556, null);
        l7 l7Var = qj3Var.r;
        l7Var.setHint(M0);
        l7Var.setContentDescription(sc6.M0(2131745556, null));
        jl0 c = getBaseSimpleGlass().c.c(qj3Var, null, false);
        c.q(awd.n(this.resourceProvider));
        qj3Var.setupBlurredBackground(c);
        qj3Var.setBlurredBackgroundVisibility(0.0f);
        l7Var.setOnFocusChangeListener(new ts0(this, (byte) 15));
        qj3Var.setCloseButtonOnClickListener(new hn7(this, (byte) 4));
        qj3Var.setCloseButtonHideDuration(80L);
        l7Var.addTextChangedListener(new si6(this, (byte) 3));
        this.y = qj3Var;
        f36Var.addView(qj3Var, f36Var.indexOfChild(this.K), que.d(-1, 48.0f, 48, 7.0f, 0.0f, 7.0f, 0.0f));
        this.simpleActionBar.setBackground(null);
        ?? ch4Var = new ch4(context, this.resourceProvider);
        jl0 c2 = getBaseSimpleGlass().c.c(ch4Var, null, false);
        c2.q(awd.r(this.resourceProvider));
        c2.s(gl.M(18.0f));
        c2.r(gl.M(6.666f));
        ch4Var.setBlurredBackground(c2);
        ch4Var.setPadding(0, gl.M(7.0f), 0, gl.M(7.0f));
        ch4Var.setDelegate(new ui4(this, (byte) 17));
        ch4Var.a(0, 0, sc6.M0(2131747984, null));
        ch4Var.a(1, 1, sc6.M0(2131754355, null));
        ch4Var.G.setItemAnimator(null);
        ch4Var.J.f();
        ch4Var.j(1.0f, 0);
        this.x = ch4Var;
        this.simpleActionBar.addView((View) ch4Var, que.e(-2, -2, 1));
        l05 l05Var = new l05();
        this.a = l05Var;
        l05Var.a(getThemedColor(i2));
        ll0 ll0Var = new ll0(l05Var, l05Var, l05Var);
        ot8 ot8Var = new ot8(context);
        this.H = ot8Var;
        jl0 c3 = ll0Var.c(ot8Var, new cl0(i2, this.resourceProvider), false);
        c3.r(gl.M(8.0f));
        c3.s(gl.M(22.0f));
        this.H.setBackground(c3);
        g1f.b(this.H, 0.02f, 1.2f);
        d51 d51Var = new d51(this.resourceProvider, context, true);
        this.I = d51Var;
        d51Var.setUseWrapContent(true);
        this.I.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
        this.I.setRoundRadius(19);
        this.I.i(sc6.M0(2131747975, null), false, true);
        this.I.setShowZero(true);
        this.I.setStateListAnimator(null);
        this.H.addView(this.I, que.e(-2, -1, 17));
        this.H.setOnClickListener(new nn7(this, (byte) 1));
        f36Var.addView(this.H, que.e(-2, 60, 81));
        Q0(false);
        A0();
        setBulletinDelegate(new s10(this, (byte) 13));
        return f36Var;
    }

    public final boolean d0(wn7 wn7Var, TLRPC.Message message, int i) {
        int i2 = 0;
        if (message != null && !(message instanceof TLRPC.TL_messageEmpty) && message.peer_id != null) {
            String str = y57.B0(message) + ":" + message.id;
            HashSet hashSet = wn7Var.b;
            ArrayList arrayList = wn7Var.a;
            if (hashSet.add(str)) {
                y57 y57Var = new y57(this.currentAccount, message, false, false);
                if (wn7Var == this.b[2]) {
                    y57Var.J5(this.Q, true);
                }
                HashMap hashMap = wn7Var.e;
                String H0 = H0(message);
                int i3 = message.id;
                Integer num = (Integer) hashMap.get(H0);
                if (num == null || i3 < num.intValue()) {
                    hashMap.put(H0, Integer.valueOf(i3));
                }
                if (message.grouped_id != 0) {
                    long B0 = y57.B0(y57Var.k);
                    long j = y57Var.k.grouped_id;
                    while (true) {
                        IdentityHashMap identityHashMap = wn7Var.c;
                        if (i2 >= arrayList.size()) {
                            break;
                        }
                        Object obj = arrayList.get(i2);
                        if (obj instanceof y57) {
                            y57 y57Var2 = (y57) obj;
                            TLRPC.Message message2 = y57Var2.k;
                            if (message2.grouped_id == j && y57.B0(message2) == B0) {
                                ArrayList arrayList2 = (ArrayList) identityHashMap.get(y57Var2);
                                if (arrayList2 == null) {
                                    arrayList2 = me4.t(y57Var2);
                                }
                                arrayList2.add(y57Var);
                                Collections.sort(arrayList2, new am6((byte) 29));
                                if (TextUtils.isEmpty(y57Var2.k.message) && !TextUtils.isEmpty(y57Var.k.message)) {
                                    identityHashMap.remove(y57Var2);
                                    arrayList.set(i2, y57Var);
                                } else {
                                    y57Var = y57Var2;
                                }
                                identityHashMap.put(y57Var, arrayList2);
                                return true;
                            }
                        }
                        i2++;
                    }
                }
                if (i < 0) {
                    arrayList.add(y57Var);
                    return true;
                }
                arrayList.add(i, y57Var);
                return true;
            }
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z = true;
        if (i == ep7.Q) {
            B0(1, true);
        } else if (i == 1) {
            long longValue = ((Long) objArr[0]).longValue();
            if (!((Boolean) objArr[2]).booleanValue() && ((Integer) objArr[3]).intValue() == 0 && longValue < 0) {
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-longValue));
                if (fd2.V(M0) && !fd2.r0(M0)) {
                    wn7 wn7Var = this.b[1];
                    if (wn7Var.l) {
                        if (!wn7Var.k || !wn7Var.p) {
                            ArrayList arrayList = (ArrayList) objArr[1];
                            vn7 vn7Var = wn7Var.f;
                            if (vn7Var == null || vn7Var.canScrollVertically(-1)) {
                                z = false;
                            }
                            int size = arrayList.size();
                            int i3 = 0;
                            int i4 = 0;
                            while (i4 < size) {
                                Object obj = arrayList.get(i4);
                                i4++;
                                TLRPC.Message message = ((y57) obj).k;
                                if (message != null && message.id > 0 && !(message instanceof TLRPC.TL_messageService) && d0(wn7Var, message, 0)) {
                                    i3++;
                                }
                            }
                            if (i3 > 0) {
                                P0(wn7Var);
                                if (z) {
                                    wn7Var.f.y0(0);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final void g0(db4 db4Var, boolean z, String str) {
        boolean z2;
        if (PhotoViewer.C0() && PhotoViewer.q0().V0()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.a0.a(db4Var, z, z2);
        ab4.c(this.currentAccount, db4Var, str);
    }

    public final void h0(int i) {
        this.g0[i] = -1;
        wn7 wn7Var = this.b[i];
        Iterator it = this.f0.entrySet().iterator();
        while (it.hasNext()) {
            yn7 yn7Var = (yn7) ((Map.Entry) it.next()).getValue();
            if (yn7Var.c == i) {
                ArrayList arrayList = wn7Var.a;
                y57 y57Var = yn7Var.a;
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList.size()) {
                        if (arrayList.get(i2) == y57Var) {
                            break;
                        }
                        i2++;
                    } else {
                        i2 = -1;
                        break;
                    }
                }
                if (i2 < 0) {
                    getFileLoader().f(yn7Var.b);
                    it.remove();
                }
            }
        }
    }

    public final void i0() {
        qj3 qj3Var = this.y;
        if (qj3Var != null && this.M) {
            qj3Var.post(new vi7(qj3Var, (byte) 7));
            this.y.r.getText().clear();
            gl.u1(this.y.r);
            this.y.r.clearFocus();
            this.y.setCloseButtonVisible(false);
            O0(false);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final o05 j() {
        return getBaseSimpleGlass().c();
    }

    public final FrameLayout j0(Context context, int i) {
        int i2;
        int i3;
        FrameLayout frameLayout = new FrameLayout(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(gl.M(24.0f), gl.M(24.0f), gl.M(24.0f), gl.M(24.0f));
        frameLayout.addView(linearLayout, que.e(-1, -2, 17));
        de0 de0Var = new de0(context);
        linearLayout.addView(de0Var, que.r(130, 130, 1));
        ot6.d0(this.currentAccount).f2(de0Var, "UtyaDuck", "😎", "130_130");
        TextView textView = new TextView(context);
        if (i == 1) {
            i2 = 2131747990;
        } else if (i == 2) {
            i2 = 2131747991;
        } else {
            i2 = 2131747992;
        }
        textView.setText(sc6.M0(i2, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(gl.o());
        nrb.X(textView, pqb.G6, getResourceProvider());
        textView.setGravity(17);
        TextView m = km8.m(linearLayout, textView, que.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2), context);
        if (i == 1) {
            i3 = 2131747993;
        } else if (i == 2) {
            i3 = 2131747994;
        } else {
            i3 = 2131747995;
        }
        m.setText(sc6.M0(i3, null));
        m.setTextSize(14.0f);
        nrb.X(m, pqb.y6, getResourceProvider());
        m.setGravity(17);
        linearLayout.addView(m, que.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return frameLayout;
    }

    public final ah2 k0(Context context) {
        ?? imageView = new ImageView(context);
        imageView.f(2131624317, 130, 130, null);
        imageView.d();
        TextView textView = new TextView(context);
        textView.setText(sc6.M0(2131745520, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(gl.o());
        nrb.X(textView, pqb.G6, getResourceProvider());
        textView.setGravity(17);
        TextView textView2 = new TextView(context);
        textView2.setText(sc6.M0(2131745527, null));
        textView2.setTextSize(14.0f);
        nrb.X(textView2, pqb.y6, getResourceProvider());
        textView2.setGravity(17);
        ah2 ah2Var = new ah2(context, textView, textView2, imageView);
        ah2Var.setOrientation(1);
        ah2Var.setGravity(17);
        ah2Var.setPadding(gl.M(24.0f), gl.M(12.0f), gl.M(24.0f), gl.M(12.0f));
        ah2Var.addView((View) imageView, que.t(130, 130, 1, 0, 0, 0, 16));
        ah2Var.addView(textView, que.o(-1, -2));
        ah2Var.addView(textView2, que.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return ah2Var;
    }

    public final vn7 l0(Context context, int i) {
        wn7 wn7Var = this.b[i];
        vn7 vn7Var = new vn7(this, context, i, new f(this, i, wn7Var, context, (byte) 7), new af(this, i, wn7Var, (byte) 10), new vg(this, i, (byte) 16));
        vn7Var.setClipToPadding(false);
        vn7Var.setPadding(0, p0(), 0, q0(i));
        vn7Var.j(new rn7(this, i, vn7Var, wn7Var));
        this.glassEngine.b(vn7Var);
        return vn7Var;
    }

    public final db4 m0(int i, y57 y57Var, String str, String str2) {
        long j;
        int e1;
        String str3;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-y57.B0(y57Var.k)));
        long B0 = y57.B0(y57Var.k);
        if (M0 != null && !M0.min) {
            j = M0.access_hash;
        } else {
            j = 0;
        }
        wn7[] wn7VarArr = this.b;
        Integer num = (Integer) wn7VarArr[i].e.get(H0(y57Var.k));
        if (num != null) {
            e1 = num.intValue();
        } else {
            e1 = y57Var.e1();
        }
        if (i == 2) {
            str3 = "search";
        } else if (i == 1) {
            str3 = "added";
        } else {
            str3 = "feed";
        }
        return new db4(B0, j, e1, str, str2, str3, (bb4) wn7VarArr[i].d.get(H0(y57Var.k)), ab4.g(this.currentAccount), Utilities.b.nextLong());
    }

    public final LinearLayout n0(int i, Runnable runnable, Runnable runnable2) {
        boolean z;
        int i2;
        int i3;
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        linearLayout.setOrientation(0);
        linearLayout.setMinimumWidth(gl.M(220.0f));
        linearLayout.setMinimumHeight(gl.M(64.0f));
        int themedColor = getThemedColor(pqb.F8);
        int themedColor2 = getThemedColor(pqb.E8);
        int themedColor3 = getThemedColor(pqb.I5);
        for (int i4 = 0; i4 < 2; i4++) {
            if (i4 == 0) {
                z = true;
            } else {
                z = false;
            }
            LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
            linearLayout2.setOrientation(1);
            linearLayout2.setGravity(17);
            ImageView imageView = new ImageView(getParentActivity());
            if (z) {
                i2 = 2131232330;
            } else {
                i2 = 2131232329;
            }
            imageView.setImageResource(i2);
            imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            linearLayout2.addView(imageView, que.r(30, 30, 1));
            TextView textView = new TextView(getParentActivity());
            if (z) {
                i3 = 2131747983;
            } else {
                i3 = 2131747978;
            }
            textView.setText(sc6.M0(i3, null));
            textView.setTextSize(12.0f);
            textView.setTextColor(themedColor2);
            textView.setSingleLine(true);
            linearLayout2.addView(textView, que.t(-2, -2, 1, 0, 3, 0, 0));
            float M = gl.M(i);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-1);
            float[] fArr = new float[8];
            if (z) {
                fArr[0] = M;
                fArr[1] = M;
                fArr[2] = 0.0f;
                fArr[3] = 0.0f;
                fArr[4] = 0.0f;
                fArr[5] = 0.0f;
                fArr[6] = 0.0f;
                fArr[7] = 0.0f;
            } else {
                fArr[0] = 0.0f;
                fArr[1] = 0.0f;
                fArr[2] = M;
                fArr[3] = M;
                fArr[4] = 0.0f;
                fArr[5] = 0.0f;
                fArr[6] = 0.0f;
                fArr[7] = 0.0f;
            }
            gradientDrawable.setCornerRadii(fArr);
            linearLayout2.setBackground(new RippleDrawable(ColorStateList.valueOf(themedColor3), null, gradientDrawable));
            linearLayout2.setOnClickListener(new qw2(z, runnable, runnable2, (byte) 2));
            linearLayout.addView(linearLayout2, que.l(1.0f, 0, -1));
        }
        return linearLayout;
    }

    @Override
    public final void o(i5d i5dVar) {
        int i = i5dVar.a.f(8).d;
        if (this.O == i) {
            return;
        }
        this.O = i;
        Q0(false);
    }

    public final void o0(int i, y57 y57Var, ArrayList arrayList) {
        String sb;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-y57.B0(y57Var.k)));
        if (TextUtils.isEmpty(fd2.K(M0, false))) {
            sb = null;
        } else {
            String K = fd2.K(getMessagesController().M0(Long.valueOf(-y57.B0(y57Var.k))), false);
            String k = b00.k(new StringBuilder("https://"), getMessagesController().N2, "/");
            if (!TextUtils.isEmpty(K)) {
                StringBuilder p = km8.p(k, K, "/");
                p.append(y57Var.e1());
                sb = p.toString();
            } else {
                StringBuilder l = b00.l(k, "c/");
                l.append(-y57.B0(y57Var.k));
                l.append("/");
                l.append(y57Var.e1());
                sb = l.toString();
            }
        }
        xga xgaVar = new xga(getParentActivity(), arrayList, null, fd2.V(M0), sb, false, this.resourceProvider);
        xgaVar.n2 = new kp(this, i, y57Var, (byte) 11);
        showDialog(xgaVar);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.M) {
            if (z) {
                i0();
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        String str;
        int i = 0;
        if (!super.onFragmentCreate()) {
            return false;
        }
        getNotificationCenter().b(this, ep7.Q);
        getNotificationCenter().b(this, 1);
        while (true) {
            za4[] za4VarArr = this.Y;
            if (i >= za4VarArr.length) {
                break;
            }
            int i2 = this.currentAccount;
            if (i == 2) {
                str = "search";
            } else if (i == 1) {
                str = "added";
            } else {
                str = "feed";
            }
            za4VarArr[i] = new za4(i2, str);
            i++;
        }
        gl.e3(this.Z, 100L);
        String i3 = ab4.i(this.currentAccount);
        if (i3 != null) {
            ab4.e.postRunnable(new zu2(i3, (byte) 1));
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        za4[] za4VarArr;
        wn7[] wn7VarArr;
        HashMap hashMap = this.f0;
        for (yn7 yn7Var : hashMap.values()) {
            getFileLoader().f(yn7Var.b);
        }
        hashMap.clear();
        t0();
        this.h = true;
        gl.r(this.Z);
        jb4 jb4Var = this.a0;
        jb4Var.e &= jb4Var.d;
        jb4Var.b();
        for (za4 za4Var : this.Y) {
            za4Var.a.b(false);
            za4Var.a();
        }
        hsa hsaVar = this.U.c;
        if (hsaVar != null) {
            hsaVar.d();
        }
        for (xn7 xn7Var : this.V.values()) {
            hsa hsaVar2 = xn7Var.c;
            if (hsaVar2 != null) {
                hsaVar2.d();
            }
        }
        for (xn7 xn7Var2 : this.W.values()) {
            hsa hsaVar3 = xn7Var2.c;
            if (hsaVar3 != null) {
                hsaVar3.d();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            launchActivity.g1.d.remove(this);
        }
        hn7 hn7Var = this.R;
        if (hn7Var != null) {
            gl.r(hn7Var);
        }
        getNotificationCenter().n(this, ep7.Q);
        getNotificationCenter().n(this, 1);
        setBulletinDelegate(null);
        super.onFragmentDestroy();
        for (wn7 wn7Var : this.b) {
            jn7 jn7Var = wn7Var.t;
            if (jn7Var != null) {
                gl.r(jn7Var);
                wn7Var.t.run();
            }
            wn7Var.f = null;
            wn7Var.g = null;
            wn7Var.h = null;
            wn7Var.i = null;
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            l05 l05Var = this.a;
            if (l05Var != null) {
                l05Var.a(getThemedColor(pqb.d6));
            }
            qj3 qj3Var = this.y;
            if (qj3Var != null) {
                qj3Var.updateColors();
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            t0();
        }
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        super.onTransitionAnimationProgress(z, f);
        sb sbVar = this.h0;
        if (sbVar != null && sbVar.getVisibility() == 0) {
            sb sbVar2 = this.h0;
            if (z) {
                f = 1.0f - f;
            }
            sbVar2.setAlpha(f);
        }
    }

    public final int p0() {
        int i;
        vna vnaVar = this.simpleActionBar;
        if (vnaVar == null) {
            return a.getCurrentActionBarHeight();
        }
        if (vnaVar.getOccupyStatusBar()) {
            i = gl.m;
        } else {
            i = 0;
        }
        return this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + i;
    }

    public final int q0(int i) {
        int i2;
        int i3 = this.G;
        if (u0()) {
            i2 = 60;
        } else {
            i2 = 0;
        }
        int M = gl.M(i2 + 72) + i3;
        if (i == 2) {
            return Math.max(M, this.O);
        }
        return M;
    }

    public final int r0() {
        int i;
        vna vnaVar = this.simpleActionBar;
        if (vnaVar != null && vnaVar.getOccupyStatusBar()) {
            i = gl.m;
        } else {
            i = 0;
        }
        return ((a.getCurrentActionBarHeight() - gl.M(48.0f)) / 2) + i;
    }

    public final void t0() {
        sb sbVar = this.h0;
        if (sbVar != null && sbVar.getVisibility() == 0) {
            this.h0.setVisibility(8);
            this.h0.setBackground(null);
            N0(true);
        }
    }

    public final boolean u0() {
        if (!this.f) {
            HashSet hashSet = this.d;
            if (hashSet.isEmpty() || hashSet.equals(this.e)) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public final void v() {
        int i;
        wn7 wn7Var;
        vn7 vn7Var;
        if (this.N) {
            i = 2;
        } else {
            kr1 kr1Var = this.w;
            if (kr1Var != null) {
                i = kr1Var.getCurrentPosition();
            } else {
                i = -1;
            }
        }
        if (i >= 0 && (vn7Var = (wn7Var = this.b[i]).f) != null) {
            if (vn7Var.f3.K0() < 2) {
                wn7Var.f.B0(0);
                return;
            }
            this.X[i] = null;
            lx6 lx6Var = wn7Var.g;
            if (lx6Var == null) {
                vn7 vn7Var2 = wn7Var.f;
                lx6Var = new lx6(vn7Var2, vn7Var2.f3);
                wn7Var.g = lx6Var;
            }
            lx6Var.l(1);
            wn7Var.g.k(0, 0, false, false);
        }
    }

    public final boolean w0(int i, y57 y57Var) {
        float f;
        xn7 xn7Var = (xn7) this.V.get(E0(i, y57Var));
        if (xn7Var != null) {
            f = xn7Var.b;
        } else {
            f = this.U.b;
        }
        if (f > 0.5f) {
            return true;
        }
        return false;
    }

    public final boolean x0(boolean z) {
        vn7 vn7Var;
        wn7 wn7Var;
        if (sc6.a0 == z) {
            boolean z2 = this.N;
            wn7[] wn7VarArr = this.b;
            if (z2) {
                wn7Var = wn7VarArr[2];
            } else {
                kr1 kr1Var = this.w;
                if (kr1Var != null) {
                    wn7Var = wn7VarArr[kr1Var.getCurrentPosition()];
                } else {
                    vn7Var = null;
                    if (!km8.A(vn7Var) && vn7Var.o3) {
                        return true;
                    }
                }
            }
            vn7Var = wn7Var.f;
            return !km8.A(vn7Var) ? false : false;
        }
        return false;
    }

    public final Boolean y0(final int i, tac tacVar, View view) {
        boolean z;
        gv5 gv5Var;
        int i2;
        boolean z2;
        zn7 zn7Var = this;
        if (view instanceof w94) {
            ((w94) view).a();
            return Boolean.TRUE;
        }
        Object obj = tacVar.H;
        if ((obj instanceof y57) && (view instanceof la4)) {
            la4 la4Var = (la4) view;
            final y57 y57Var = (y57) obj;
            ArrayList arrayList = (ArrayList) tacVar.I;
            xn7 xn7Var = (xn7) zn7Var.V.get(E0(i, y57Var));
            if (xn7Var == null) {
                xn7Var = zn7Var.U;
            }
            if (!xn7Var.b() && zn7Var.fragmentView != null) {
                if (i != 1) {
                    z = true;
                } else {
                    z = false;
                }
                if (arrayList == null || arrayList.isEmpty()) {
                    arrayList = new ArrayList(Collections.singletonList(y57Var));
                }
                ArrayList arrayList2 = arrayList;
                if (!zn7Var.w0(i, y57Var)) {
                    if (zn7Var.getParentActivity() != null) {
                        Point point = gl.q;
                        if (point.x <= point.y) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", -y57.B0(y57Var.k));
                            bundle.putInt("message_id", y57Var.e1());
                            if (zn7Var.getMessagesController().C(bundle, zn7Var, null, null)) {
                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232586, 2, zn7Var.resourceProvider, zn7Var.getParentActivity());
                                if (z) {
                                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(zn7Var.n0(12, new Runnable(zn7Var) {
                                        public final zn7 b;

                                        {
                                            this.b = zn7Var;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            y57 y57Var2 = y57Var;
                                            int i3 = i;
                                            zn7 zn7Var2 = this.b;
                                            switch (b) {
                                                case 0:
                                                    zn7Var2.finishPreviewFragment();
                                                    zn7Var2.M0(i3, y57Var2, true);
                                                    return;
                                                default:
                                                    zn7Var2.finishPreviewFragment();
                                                    zn7Var2.M0(i3, y57Var2, false);
                                                    return;
                                            }
                                        }
                                    }, new Runnable(zn7Var) {
                                        public final zn7 b;

                                        {
                                            this.b = zn7Var;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            y57 y57Var2 = y57Var;
                                            int i3 = i;
                                            zn7 zn7Var2 = this.b;
                                            switch (b) {
                                                case 0:
                                                    zn7Var2.finishPreviewFragment();
                                                    zn7Var2.M0(i3, y57Var2, true);
                                                    return;
                                                default:
                                                    zn7Var2.finishPreviewFragment();
                                                    zn7Var2.M0(i3, y57Var2, false);
                                                    return;
                                            }
                                        }
                                    }), que.o(-1, 64));
                                    z2 = true;
                                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(new j8(zn7Var.getParentActivity(), zn7Var.resourceProvider), que.o(-1, 8));
                                } else {
                                    z2 = true;
                                }
                                String M0 = sc6.M0(2131745179, null);
                                ln7 ln7Var = new ln7(zn7Var, i, y57Var, arrayList2, (byte) 1);
                                a8 a8Var = new a8(0, zn7Var.resourceProvider, zn7Var.getParentActivity(), !z, true);
                                a8Var.j(M0, 2131232371, null);
                                a8Var.setMinimumWidth(160);
                                a8Var.setOnClickListener(new vw5(zn7Var, ln7Var, (byte) 12));
                                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                                try {
                                    View view2 = zn7Var.fragmentView;
                                    if (view2 != null) {
                                        view2.performHapticFeedback(3, 2);
                                    }
                                } catch (Exception unused) {
                                }
                                View view3 = zn7Var.fragmentView;
                                if (view3 != null && view3.getWidth() != 0) {
                                    if (zn7Var.h0 == null) {
                                        sb sbVar = new sb((byte) 22, zn7Var.getParentActivity(), zn7Var);
                                        zn7Var.h0 = sbVar;
                                        sbVar.setForeground(new ColorDrawable(en2.o(zn7Var.getThemedColor(pqb.d6), 100)));
                                        zn7Var.h0.setImportantForAccessibility(2);
                                        zn7Var.h0.setOnClickListener(new nn7(zn7Var, (byte) 0));
                                        ((FrameLayout) zn7Var.fragmentView).addView(zn7Var.h0, que.c(-1.0f, -1));
                                    }
                                    int measuredWidth = (int) (zn7Var.fragmentView.getMeasuredWidth() / 9.0f);
                                    int measuredHeight = (int) (zn7Var.fragmentView.getMeasuredHeight() / 9.0f);
                                    Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                                    createBitmap.eraseColor(zn7Var.getThemedColor(pqb.d6));
                                    Canvas canvas = new Canvas(createBitmap);
                                    canvas.scale(0.11111111f, 0.11111111f);
                                    zn7Var.h0.setVisibility(8);
                                    zn7Var.fragmentView.draw(canvas);
                                    Utilities.stackBlurBitmap(createBitmap, Math.max(9, Math.max(measuredWidth, measuredHeight) / 180));
                                    zn7Var.h0.setBackground(new BitmapDrawable(zn7Var.getParentActivity().getResources(), createBitmap));
                                    zn7Var.h0.setAlpha(0.0f);
                                    zn7Var.h0.setVisibility(0);
                                    zn7Var.h0.bringToFront();
                                    zn7Var.N0(false);
                                }
                                cv1 cv1Var = new cv1(bundle);
                                if (zn7Var.presentFragmentAsPreviewWithMenu(cv1Var, actionBarPopupWindow$ActionBarPopupWindowLayout)) {
                                    cv1Var.ha = z2;
                                } else {
                                    zn7Var.t0();
                                }
                            }
                        }
                    }
                } else {
                    final gv5 K = gv5.K(zn7Var, la4Var);
                    if (z) {
                        Runnable runnable = new Runnable(zn7Var) {
                            public final zn7 b;

                            {
                                this.b = zn7Var;
                            }

                            @Override
                            public final void run() {
                                byte b = r5;
                                y57 y57Var2 = y57Var;
                                int i3 = i;
                                gv5 gv5Var2 = K;
                                zn7 zn7Var2 = this.b;
                                zn7Var2.getClass();
                                switch (b) {
                                    case 0:
                                        gv5Var2.v();
                                        zn7Var2.M0(i3, y57Var2, true);
                                        return;
                                    default:
                                        gv5Var2.v();
                                        zn7Var2.M0(i3, y57Var2, false);
                                        return;
                                }
                            }
                        };
                        zn7Var = this;
                        Runnable runnable2 = new Runnable(zn7Var) {
                            public final zn7 b;

                            {
                                this.b = zn7Var;
                            }

                            @Override
                            public final void run() {
                                byte b = r5;
                                y57 y57Var2 = y57Var;
                                int i3 = i;
                                gv5 gv5Var2 = K;
                                zn7 zn7Var2 = this.b;
                                zn7Var2.getClass();
                                switch (b) {
                                    case 0:
                                        gv5Var2.v();
                                        zn7Var2.M0(i3, y57Var2, true);
                                        return;
                                    default:
                                        gv5Var2.v();
                                        zn7Var2.M0(i3, y57Var2, false);
                                        return;
                                }
                            }
                        };
                        gv5Var = K;
                        y57Var = y57Var;
                        gv5Var.q(zn7Var.n0(22, runnable, runnable2));
                        gv5Var.k();
                    } else {
                        gv5Var = K;
                    }
                    gv5Var.b(2131232371, sc6.M0(2131745179, null), new ln7(zn7Var, i, y57Var, arrayList2, (byte) 0), false);
                    if (z) {
                        i2 = gl.M(72.0f);
                    } else {
                        i2 = 0;
                    }
                    int M = gl.M(16.0f) + gl.M(48.0f) + i2;
                    int[] iArr = new int[2];
                    zn7Var.fragmentView.getLocationInWindow(iArr);
                    int p0 = zn7Var.p0() + iArr[1];
                    int M2 = gl.M(72.0f) + ((zn7Var.fragmentView.getRootView().getHeight() - iArr[1]) - zn7Var.fragmentView.getHeight()) + zn7Var.G;
                    int width = la4Var.getWidth();
                    float w = uv6.w((((zn7Var.fragmentView.getRootView().getHeight() - p0) - M2) - M) - gl.M(16.0f), la4Var.getHeight(), (width - gl.M(16.0f)) / width, 0.3f);
                    float M3 = gl.M(22.0f) / w;
                    gv5Var.Z(new un7(M3, w, zn7Var.getThemedColor(pqb.d6)));
                    gv5Var.A = gl.M(22.0f);
                    gv5Var.x = true;
                    gv5Var.y = true;
                    gv5Var.B = 0.5f;
                    gv5Var.l = (int) M3;
                    gv5Var.k = 0;
                    gv5Var.u = true;
                    gv5Var.v = true;
                    gv5Var.Q = true;
                    gv5Var.Z = w;
                    gv5Var.Y = true;
                    gv5Var.U = p0;
                    gv5Var.V = M2;
                    gv5Var.h0 = true;
                    gv5Var.a0 = true;
                    gv5Var.c0();
                }
            }
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    public final void z0() {
        this.glassEngine.g();
    }

    @Override
    public final void w() {
    }
}
