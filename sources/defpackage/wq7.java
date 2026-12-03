package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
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
import androidx.recyclerview.widget.RecyclerView;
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
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public final class wq7 extends e implements dn6, zr7, a8d {
    public static final wc4 l0 = new wc4(null, 0, null);
    public el3 E;
    public float F;
    public ValueAnimator G;
    public int H;
    public rw8 I;
    public a61 J;
    public Boolean K;
    public mq7 L;
    public hra M;
    public boolean N;
    public boolean O;
    public int P;
    public int Q;
    public String R;
    public zp7 S;
    public gra T;
    public boolean U;
    public final uq7 V;
    public final HashMap W;
    public final HashMap X;
    public final pq7[] Y;
    public final uc4[] Z;
    public x25 a;
    public final zp7 a0;
    public final tq7[] b;
    public final fd4 b0;
    public final ArrayList c;
    public String c0;
    public final HashSet d;
    public boolean d0;
    public final HashSet e;
    public int e0;
    public boolean f;
    public final yq7[] f0;
    public k79 g0;
    public boolean h;
    public k79 h0;
    public final HashMap i0;
    public final int[] j0;
    public tb k0;
    public boolean n;
    public boolean r;
    public boolean s;
    public int w;
    public is1 x;
    public kq7 y;

    public wq7() {
        super(null);
        float f;
        this.b = new tq7[]{new tq7(), new tq7(), new tq7()};
        this.c = new ArrayList();
        this.d = new HashSet();
        this.e = new HashSet();
        this.w = lka.R0;
        this.R = "";
        boolean z = yg7.e1().getBoolean("news_expanded", false);
        this.U = z;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.V = new uq7(this, f, f);
        this.W = new HashMap();
        this.X = new HashMap();
        this.Y = new pq7[3];
        this.Z = new uc4[3];
        this.a0 = new zp7(this, (byte) 7);
        this.b0 = new fd4(new xt3((byte) 23), new pc4(vc4.i(this.currentAccount), (byte) 0));
        this.e0 = -1;
        this.f0 = new yq7[2];
        this.i0 = new HashMap();
        this.j0 = new int[]{-1, -1, -1};
    }

    public static boolean C0(tq7 tq7Var) {
        ArrayList arrayList = tq7Var.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof TL_feed.TL_feedItemInterestCategories) {
                return true;
            }
        }
        return false;
    }

    public static float D0(View view, float f) {
        int height;
        if (view instanceof gc4) {
            gc4 gc4Var = (gc4) view;
            if (f < 0.0f) {
                f = gc4Var.getProgress();
            }
            height = ol.V1(Math.max(0.0f, Math.min(1.0f, f)), gc4Var.W, gc4Var.a0);
        } else if (view instanceof rb4) {
            rb4 rb4Var = (rb4) view;
            if (f < 0.0f) {
                f = rb4Var.getProgress();
            }
            int i = rb4Var.S.p;
            int i2 = rb4Var.T.p;
            return (1.0f - rb4Var.g0) * ol.V1(Math.max(0.0f, Math.min(1.0f, f)), i, i2);
        } else {
            height = view.getHeight();
        }
        return height;
    }

    public static boolean I0(TL_feed.FeedPosition feedPosition, TL_feed.FeedPosition feedPosition2) {
        int i;
        int i2;
        if (feedPosition2 != null && (i = feedPosition.date) <= (i2 = feedPosition2.date)) {
            if (i != i2 || feedPosition.id <= feedPosition2.id) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static TLRPC.Message Y0(ArrayList arrayList) {
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TLRPC.Message message = (TLRPC.Message) obj;
                if (message != null && !TextUtils.isEmpty(message.message)) {
                    return message;
                }
            }
            return (TLRPC.Message) arrayList.get(0);
        }
        return null;
    }

    public static String a1(int i, s87 s87Var) {
        return i + "_" + s87.B0(s87Var.k) + "_" + s87Var.e1();
    }

    public static String d1(TLRPC.Message message) {
        Object valueOf;
        StringBuilder sb = new StringBuilder();
        sb.append(s87.B0(message));
        sb.append(":");
        if (message.grouped_id != 0) {
            valueOf = "g" + message.grouped_id;
        } else {
            valueOf = Integer.valueOf(message.id);
        }
        sb.append(valueOf);
        return sb.toString();
    }

    public static void h0(ViewGroup viewGroup, boolean z) {
        float f;
        nf7 nf7Var;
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
        ViewPropertyAnimator interpolator = animate.alpha(f).scaleX(1.0f).scaleY(1.0f).setDuration(220L).setInterpolator(j63.h);
        if (z) {
            nf7Var = null;
        } else {
            nf7Var = new nf7(viewGroup, (byte) 9);
        }
        interpolator.withEndAction(nf7Var).start();
    }

    public static void i0(tq7 tq7Var, List list, wc4 wc4Var) {
        HashMap hashMap = tq7Var.d;
        if (wc4Var.a != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                TLRPC.Message message = (TLRPC.Message) it.next();
                if (message != null && message.peer_id != null && !hashMap.containsKey(d1(message))) {
                    hashMap.put(d1(message), wc4Var);
                }
            }
        }
    }

    public static void q1(tq7 tq7Var) {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = tq7Var.a;
            HashSet hashSet = tq7Var.b;
            if (i < arrayList.size()) {
                if ((arrayList.get(i) instanceof s87) && (i2 = i2 + 1) > 300) {
                    int i3 = i - 1;
                    s87 s87Var = (s87) arrayList.remove(i);
                    ArrayList arrayList2 = (ArrayList) tq7Var.c.remove(s87Var);
                    if (arrayList2 != null) {
                        int size = arrayList2.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj = arrayList2.get(i4);
                            i4++;
                            s87 s87Var2 = (s87) obj;
                            if (s87Var2 != null && s87Var2.k != null) {
                                hashSet.remove(s87.B0(s87Var2.k) + ":" + s87Var2.k.id);
                            }
                        }
                    } else if (s87Var.k != null) {
                        hashSet.remove(s87.B0(s87Var.k) + ":" + s87Var.k.id);
                    }
                    i = i3;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public static void r1(tq7 tq7Var) {
        sq7 sq7Var = tq7Var.g;
        if (sq7Var != null) {
            sq7Var.g3.O(true);
        }
    }

    @Override
    public final a35 A() {
        return getBaseSimpleGlass().f();
    }

    public final int A0() {
        int i;
        ara araVar = this.simpleActionBar;
        if (araVar != null && araVar.getOccupyStatusBar()) {
            i = ol.m;
        } else {
            i = 0;
        }
        return ((a.getCurrentActionBarHeight() - ol.M(48.0f)) / 2) + i;
    }

    public final void B0() {
        try {
            View view = this.fragmentView;
            if (view != null) {
                view.performHapticFeedback(3, 2);
            }
        } catch (Exception unused) {
        }
    }

    public final void E0() {
        tb tbVar = this.k0;
        if (tbVar != null && tbVar.getVisibility() == 0) {
            this.k0.setVisibility(8);
            this.k0.setBackground(null);
            m1(true);
        }
    }

    public final boolean F0(int i) {
        if (i != 2 || !TextUtils.isEmpty(this.R)) {
            tq7 tq7Var = this.b[i];
            if ((i == 2 || tq7Var.A) && tq7Var.a.isEmpty()) {
                if (i == 2 || !tq7Var.x) {
                    if (tq7Var.s || !tq7Var.t) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final boolean G0() {
        is1 is1Var;
        if (!this.N && ((is1Var = this.x) == null || is1Var.getCurrentPosition() == 0)) {
            if (!this.f) {
                if (C0(this.b[0]) && !this.c.isEmpty()) {
                    HashSet hashSet = this.d;
                    if (!hashSet.isEmpty() && !hashSet.equals(this.e)) {
                        return true;
                    }
                }
            } else {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void H() {
        m0();
        is1 is1Var = this.x;
        if (is1Var != null) {
            U0(is1Var.getCurrentPosition());
        }
    }

    public final boolean H0() {
        if (!this.V.b()) {
            for (uq7 uq7Var : this.W.values()) {
                if (uq7Var.b()) {
                    return true;
                }
            }
            for (uq7 uq7Var2 : this.X.values()) {
                if (uq7Var2.b()) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    public final boolean J0(int i, s87 s87Var) {
        float f;
        uq7 uq7Var = (uq7) this.W.get(a1(i, s87Var));
        if (uq7Var != null) {
            f = uq7Var.b;
        } else {
            f = this.V.b;
        }
        if (f > 0.5f) {
            return true;
        }
        return false;
    }

    public final boolean K0(boolean z) {
        sq7 sq7Var;
        tq7 tq7Var;
        if (of6.a0 == z) {
            boolean z2 = this.O;
            tq7[] tq7VarArr = this.b;
            if (z2) {
                tq7Var = tq7VarArr[2];
            } else {
                is1 is1Var = this.x;
                if (is1Var != null) {
                    tq7Var = tq7VarArr[is1Var.getCurrentPosition()];
                } else {
                    sq7Var = null;
                    if (!np8.A(sq7Var) && sq7Var.o3) {
                        return true;
                    }
                }
            }
            sq7Var = tq7Var.g;
            return !np8.A(sq7Var) ? false : false;
        }
        return false;
    }

    public final void L0(int r19, defpackage.tq7 r20, android.content.Context r21, java.util.ArrayList r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wq7.L0(int, tq7, android.content.Context, java.util.ArrayList):void");
    }

    public final void M0(int i, tq7 tq7Var, bec becVar, View view, Float f, Float f2) {
        gc4 gc4Var;
        String str;
        yc4 yc4Var;
        int i2;
        int i3 = 0;
        if (view instanceof rb4) {
            rb4 rb4Var = (rb4) view;
            float floatValue = f.floatValue();
            float floatValue2 = f2.floatValue();
            float f3 = rb4Var.Q;
            ob4 ob4Var = rb4Var.S;
            float f4 = ob4Var.i;
            ob4 ob4Var2 = rb4Var.T;
            float S1 = ol.S1(f4, ob4Var2.i, f3);
            float S12 = ol.S1(ob4Var.j, ob4Var2.j, f3);
            RectF rectF = rb4Var.y;
            rectF.set(S1 - ol.M(8.0f), S12 - ol.M(16.0f), S1 + rb4Var.b0 + ol.M(8.0f), S12 + ol.M(16.0f));
            if (rectF.contains(floatValue, floatValue2)) {
                i3 = 1;
            } else if (f3 > 0.5f && rb4Var.K.b != 4) {
                rb4Var.c(rectF, f3);
                if (!rectF.contains(floatValue, floatValue2) && (!rb4Var.a() || rb4Var.K.b != 3 || !rb4Var.h0.contains(floatValue, floatValue2))) {
                    int i4 = 0;
                    while (true) {
                        RectF[] rectFArr = ob4Var2.e;
                        if (i4 >= rectFArr.length) {
                            break;
                        }
                        rb4.l(f3, rectF, ob4Var.e[i4], rectFArr[i4]);
                        if (rectF.contains(floatValue, floatValue2)) {
                            i3 = i4 + 10;
                            break;
                        }
                        i4++;
                    }
                } else {
                    i3 = 2;
                }
            }
            if (i3 == 1) {
                o1(rb4Var);
                return;
            } else if (i3 == 1) {
                qh5.U0(getParentActivity(), this, this.resourceProvider, null);
                return;
            } else {
                xq7 ad = rb4Var.getAd();
                if (ad != null) {
                    X0(ad);
                    return;
                }
                return;
            }
        }
        Object obj = becVar.H;
        int i5 = -1;
        if (obj instanceof s87) {
            s87 s87Var = (s87) obj;
            if (view instanceof gc4) {
                gc4Var = (gc4) view;
            } else {
                gc4Var = null;
            }
            if (gc4Var != null) {
                float floatValue3 = f.floatValue();
                float floatValue4 = f2.floatValue();
                zb4 zb4Var = gc4Var.E;
                if (gc4Var.T >= 1.0f && zb4Var.getVisibility() == 0 && floatValue4 >= zb4Var.getTop() && floatValue4 <= zb4Var.getBottom()) {
                    float scrollX = (floatValue3 + zb4Var.getScrollX()) - gc4.j();
                    int i6 = 0;
                    while (true) {
                        int[] iArr = gc4Var.h0;
                        if (i6 >= iArr.length) {
                            break;
                        }
                        if (scrollX >= iArr[i6] && scrollX <= i2 + gc4Var.i0[i6]) {
                            i5 = i6;
                            break;
                        }
                        i6++;
                    }
                }
            }
            if (i5 >= 0) {
                ArrayList arrayList = new ArrayList(gc4Var.getMedia());
                if (i5 < arrayList.size() && getParentActivity() != null) {
                    String f5 = vc4.f((s87) arrayList.get(i5));
                    s87 message = gc4Var.getMessage();
                    if (f5 != null) {
                        yc4Var = t0(i, message, "open_media", f5);
                    } else {
                        yc4Var = null;
                    }
                    PhotoViewer.r0().T1(null, this, null);
                    if (PhotoViewer.r0().n1(arrayList, i5, s87.B0(((s87) arrayList.get(0)).k), 0L, 0L, new jq7(this, i, message)) && yc4Var != null) {
                        j0(yc4Var, true, null);
                        return;
                    }
                    return;
                }
                return;
            } else if (gc4Var != null && gc4Var.T > 0.5f && gc4Var.N && gc4Var.d0 > gc4Var.e0 && gc4Var.U < 1.0f) {
                String a1 = a1(i, s87Var);
                HashMap hashMap = this.X;
                uq7 uq7Var = (uq7) hashMap.get(a1);
                if (uq7Var == null || uq7Var.b < 1.0f) {
                    e1(t0(i, s87Var, "expand", null));
                }
                if (uq7Var == null) {
                    uq7Var = new uq7(this, 0.0f, 0.0f);
                    hashMap.put(a1, uq7Var);
                }
                uq7Var.a(1.0f);
                return;
            } else {
                Bundle bundle = new Bundle();
                long B0 = s87.B0(s87Var.k);
                if (B0 < 0) {
                    str = "chat_id";
                } else {
                    str = "user_id";
                }
                bundle.putLong(str, Math.abs(B0));
                bundle.putInt("message_id", s87Var.e1());
                bundle.putBoolean("from_news", true);
                bundle.putBoolean("for_news", true);
                if (getMessagesController().C(bundle, this, null, null)) {
                    bw1 bw1Var = new bw1(bundle);
                    bw1Var.vb = s87Var;
                    this.b0.b();
                    c1(bw1Var, i, s87Var);
                    presentFragment(bw1Var);
                    return;
                }
                return;
            }
        }
        int i7 = becVar.d;
        if (i7 == -1) {
            S0(i, tq7Var.y);
        } else if (i7 == -2) {
            R0();
        }
    }

    public final java.lang.Boolean N0(final int r24, defpackage.bec r25, android.view.View r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wq7.N0(int, bec, android.view.View):java.lang.Boolean");
    }

    public final void O0() {
        qh5.U0(getParentActivity(), this, this.resourceProvider, null);
    }

    public final void P0(by5 by5Var, xq7 xq7Var) {
        by5Var.v();
        if (getParentActivity() != null) {
            int i = this.currentAccount;
            Activity parentActivity = getParentActivity();
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = xq7Var.b;
            b41 b0 = b41.b0(this);
            rtb rtbVar = this.resourceProvider;
            zp7 zp7Var = new zp7(this, (byte) 6);
            hq7 hq7Var = new hq7(this, xq7Var, (byte) 3);
            int i2 = xg9.r1;
            if (parentActivity == null) {
                return;
            }
            TLRPC.TL_messages_reportSponsoredMessage tL_messages_reportSponsoredMessage = new TLRPC.TL_messages_reportSponsoredMessage();
            byte[] bArr = tL_sponsoredMessage.random_id;
            tL_messages_reportSponsoredMessage.random_id = bArr;
            tL_messages_reportSponsoredMessage.option = new byte[0];
            ConnectionsManager.getInstance(i).sendRequest(tL_messages_reportSponsoredMessage, new z45(parentActivity, rtbVar, 0L, bArr, hq7Var, b0, zp7Var, i));
        }
    }

    @Override
    public final void Q() {
        int i = this.Q;
        if (this.P == i) {
            return;
        }
        this.P = i;
        s1(false);
    }

    public final void Q0() {
        this.glassEngine.g();
    }

    public final void R0() {
        if (!this.n && !this.h) {
            this.n = true;
            this.r = false;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(new TL_feed.TL_feed_getInterestCategories(), new cq7(this, (byte) 0)), this.classGuid);
        }
    }

    @Override
    public final View S() {
        return this.fragmentView;
    }

    public final void S0(int i, boolean z) {
        TL_feed.TL_feed_getForYou tL_feed_getForYou;
        TL_feed.FeedPosition feedPosition;
        lq7 lq7Var;
        tq7 tq7Var = this.b[i];
        if (!this.h) {
            if (tq7Var.s) {
                tq7Var.w |= z;
            } else if (z || !tq7Var.u) {
                if (i == 2) {
                    if (!TextUtils.isEmpty(this.R)) {
                        if (!z && (this.S != null || !tq7Var.t)) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                String str = this.R;
                tq7Var.x = z;
                tq7Var.y = z;
                if (z) {
                    tq7Var.f.clear();
                    tq7Var.D = false;
                    if (i == 0 || i == 1) {
                        tq7Var.E = System.currentTimeMillis();
                        u1(i, true);
                    }
                } else if (!tq7Var.t && (i == 0 || i == 1)) {
                    tq7Var.E = System.currentTimeMillis();
                }
                if (z && (lq7Var = tq7Var.i) != null) {
                    lq7Var.setRefreshing(true);
                }
                tq7Var.s = true;
                tq7Var.v = false;
                r1(tq7Var);
                if (z) {
                    f1(i);
                }
                if (i != 0 && i != 2) {
                    TL_feed.TL_feed_getFeed tL_feed_getFeed = new TL_feed.TL_feed_getFeed();
                    tL_feed_getFeed.limit = 30;
                    if (z) {
                        feedPosition = null;
                    } else {
                        feedPosition = tq7Var.F;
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
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_getForYou, new te7(this, tq7Var, i, str, z)), this.classGuid);
            }
        }
    }

    public final void T0(tq7 tq7Var) {
        sq7 sq7Var;
        int i;
        int i2;
        if (!this.h && (sq7Var = tq7Var.g) != null) {
            int K0 = sq7Var.f3.K0();
            int M0 = tq7Var.g.f3.M0();
            if (K0 >= 0) {
                TLRPC.Message message = null;
                while (K0 <= M0) {
                    bec G = tq7Var.g.g3.G(K0);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof s87) {
                            TLRPC.Message message2 = ((s87) obj).k;
                            if (message == null || (i = message2.date) > (i2 = message.date) || (i == i2 && message2.id > message.id)) {
                                message = message2;
                            }
                        }
                    }
                    K0++;
                }
                if (message != null) {
                    TL_feed.FeedPosition feedPosition = new TL_feed.FeedPosition();
                    feedPosition.date = message.date;
                    feedPosition.peer = message.peer_id;
                    feedPosition.id = message.id;
                    if (I0(feedPosition, tq7Var.G)) {
                        tq7Var.G = feedPosition;
                        oj7 messagesStorage = getMessagesStorage();
                        messagesStorage.a.c(new th7(messagesStorage, tq7Var.F, tq7Var.G, (byte) 5));
                        u1(1, true);
                        dq7 dq7Var = tq7Var.H;
                        if (dq7Var != null) {
                            ol.r(dq7Var);
                        }
                        dq7 dq7Var2 = new dq7(this, tq7Var, (byte) 1);
                        tq7Var.H = dq7Var2;
                        ol.e3(dq7Var2, 500L);
                    }
                }
            }
        }
    }

    public final void U0(int i) {
        TL_feed.TL_feed_getFeed tL_feed_getFeed;
        if (!this.h) {
            if (i == 0 || i == 1) {
                tq7[] tq7VarArr = this.b;
                tq7 tq7Var = tq7VarArr[i];
                if (!tq7Var.A) {
                    tq7Var.C = true;
                    return;
                }
                ArrayList arrayList = tq7Var.a;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    if (obj instanceof s87) {
                        if (!tq7Var.s && !tq7Var.B) {
                            long currentTimeMillis = System.currentTimeMillis();
                            if (i == 0) {
                                long j = tq7Var.E;
                                if (j != 0 && currentTimeMillis >= j && currentTimeMillis - j < 600000) {
                                    tq7Var.C = false;
                                    return;
                                }
                            }
                            tq7Var.C = false;
                            tq7Var.E = currentTimeMillis;
                            if (!this.h) {
                                if (i == 0 || i == 1) {
                                    tq7 tq7Var2 = tq7VarArr[i];
                                    if (!tq7Var2.B && !tq7Var2.s) {
                                        tq7Var2.B = true;
                                        if (i == 0) {
                                            TL_feed.TL_feed_getForYou tL_feed_getForYou = new TL_feed.TL_feed_getForYou();
                                            tL_feed_getForYou.limit = 30;
                                            tL_feed_getFeed = tL_feed_getForYou;
                                        } else {
                                            TL_feed.TL_feed_getFeed tL_feed_getFeed2 = new TL_feed.TL_feed_getFeed();
                                            tL_feed_getFeed2.limit = 30;
                                            tL_feed_getFeed2.offset_position = null;
                                            tL_feed_getFeed = tL_feed_getFeed2;
                                        }
                                        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_getFeed, new kf7(this, tq7Var2, i)), this.classGuid);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        tq7Var.C = false;
                        return;
                    }
                }
                tq7Var.C = false;
                tq7Var.E = System.currentTimeMillis();
            }
        }
    }

    public final void V0() {
        View m;
        float D0;
        int i = 0;
        while (true) {
            tq7[] tq7VarArr = this.b;
            if (i < tq7VarArr.length) {
                sq7 sq7Var = tq7VarArr[i].g;
                if (sq7Var != null) {
                    for (int i2 = 0; i2 < sq7Var.getChildCount(); i2++) {
                        View childAt = sq7Var.getChildAt(i2);
                        if (childAt instanceof gc4) {
                            ((gc4) childAt).u();
                        } else if (childAt instanceof rb4) {
                            ((rb4) childAt).p();
                        }
                    }
                    pq7 pq7Var = this.Y[i];
                    sq7 sq7Var2 = tq7VarArr[i].g;
                    if (pq7Var != null && sq7Var2 != null && (m = sq7Var2.f3.m(pq7Var.e)) != null) {
                        if (!pq7Var.d) {
                            pq7Var.b = Math.round(D0) - ((pq7Var.f + pq7Var.g) - (D0(m, this.V.b) / 2.0f));
                            pq7Var.d = true;
                        }
                        float D02 = ((pq7Var.f + pq7Var.g) - (D0(m, -1.0f) / 2.0f)) + pq7Var.b;
                        pq7Var.a = D02;
                        pq7Var.c = true;
                        sq7Var2.f3.g1(pq7Var.e, Math.round(D02));
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final void W0(int i) {
        if (i != 0 && i != 1) {
            return;
        }
        tq7 tq7Var = this.b[i];
        if (i == 1 && tq7Var.D) {
            tq7Var.D = false;
            u1(1, true);
            S0(1, true);
            return;
        }
        tq7Var.f.clear();
        u1(i, true);
        i1(i);
    }

    @Override
    public final boolean X(MotionEvent motionEvent, boolean z) {
        if (!K0(z)) {
            if (!this.O) {
                is1 is1Var = this.x;
                if (is1Var != null && !is1Var.q()) {
                    int[] iArr = new int[2];
                    this.simpleActionBar.getLocationOnScreen(iArr);
                    if (motionEvent.getRawY() >= this.simpleActionBar.getHeight() + iArr[1] && !z && this.x.getCurrentPosition() > 0) {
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

    public final void X0(xq7 xq7Var) {
        yq7 yq7Var;
        if (!TextUtils.isEmpty(xq7Var.f) && getParentActivity() != null) {
            yq7[] yq7VarArr = this.f0;
            int length = yq7VarArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    yq7Var = yq7VarArr[i];
                    if (yq7Var != null && (yq7Var.d.contains(xq7Var) || yq7Var.c.contains(xq7Var))) {
                        break;
                    }
                    i++;
                } else {
                    yq7Var = null;
                    break;
                }
            }
            if (yq7Var != null) {
                TLRPC.TL_messages_clickSponsoredMessage tL_messages_clickSponsoredMessage = new TLRPC.TL_messages_clickSponsoredMessage();
                tL_messages_clickSponsoredMessage.random_id = xq7Var.b.random_id;
                tL_messages_clickSponsoredMessage.media = false;
                ConnectionsManager.getInstance(yq7Var.a).sendRequest(tL_messages_clickSponsoredMessage, null);
            }
            k11.t(getParentActivity(), Uri.parse(xq7Var.f), true, false, false, null, null, false, getMessagesController().l4.K2.f, false, false);
        }
    }

    public final void Z0(int i) {
        sq7 sq7Var;
        int height;
        Iterator it;
        float size;
        xq7 xq7Var;
        int i2;
        xq7 xq7Var2;
        int indexOf;
        int i3;
        int i4;
        View view;
        Integer num;
        float f;
        yq7 f0 = f0(i);
        tq7 tq7Var = this.b[i];
        if (f0 != null) {
            ArrayList arrayList = f0.d;
            ArrayList arrayList2 = f0.c;
            if (!this.h) {
                sq7 sq7Var2 = tq7Var.g;
                HashMap hashMap = tq7Var.I;
                if (sq7Var2 != null && tq7Var.t) {
                    if ((!tq7Var.s || !tq7Var.x) && !tq7Var.v && !H0() && (height = (sq7Var = tq7Var.g).getHeight()) > 0) {
                        HashMap hashMap2 = new HashMap();
                        for (int i5 = 0; i5 < sq7Var.getChildCount(); i5++) {
                            View childAt = sq7Var.getChildAt(i5);
                            if (childAt instanceof gc4) {
                                gc4 gc4Var = (gc4) childAt;
                                if (gc4Var.getMessage() != null) {
                                    String d1 = d1(gc4Var.getMessage().k);
                                    hashMap2.put(d1, childAt);
                                    hashMap.put(d1, Integer.valueOf(childAt.getHeight()));
                                }
                            }
                        }
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = tq7Var.a;
                        int size2 = arrayList4.size();
                        int i6 = 0;
                        while (i6 < size2) {
                            Object obj = arrayList4.get(i6);
                            i6++;
                            if (obj instanceof s87) {
                                arrayList3.add(d1(((s87) obj).k));
                            }
                        }
                        if (!arrayList3.isEmpty()) {
                            int i7 = 1;
                            int i8 = -1;
                            for (int size3 = arrayList3.size() - 1; size3 >= 0 && i8 < 0; size3--) {
                                if (hashMap2.containsKey(arrayList3.get(size3))) {
                                    i8 = size3;
                                }
                            }
                            float f2 = 0.0f;
                            while (hashMap.values().iterator().hasNext()) {
                                f2 += ((Integer) it.next()).intValue();
                            }
                            if (hashMap.isEmpty()) {
                                size = height / 4.0f;
                            } else {
                                size = f2 / hashMap.size();
                            }
                            int i9 = 0;
                            while (true) {
                                xq7Var = null;
                                if (arrayList2.isEmpty()) {
                                    break;
                                }
                                if (arrayList.isEmpty()) {
                                    xq7Var2 = null;
                                } else {
                                    xq7Var2 = (xq7) z00.g(i7, arrayList);
                                }
                                if (xq7Var2 == null) {
                                    indexOf = -1;
                                } else {
                                    indexOf = arrayList3.indexOf(xq7Var2.i);
                                }
                                if (xq7Var2 != null) {
                                    if (indexOf < 0) {
                                        break;
                                    }
                                    i2 = i7;
                                    i3 = f0.f;
                                } else {
                                    i2 = i7;
                                    i3 = f0.e;
                                }
                                int i10 = i3 + indexOf;
                                int size4 = (xq7Var2 != null && tq7Var.u) ? arrayList3.size() - 1 : arrayList3.size();
                                int i11 = indexOf + 1;
                                float f3 = 0.0f;
                                while (i11 < size4) {
                                    View view2 = (View) hashMap2.get(arrayList3.get(i11));
                                    if (view2 == null && i11 > i8) {
                                        i4 = i2;
                                    } else {
                                        i4 = 0;
                                    }
                                    if (i4 != 0 && xq7Var2 != null) {
                                        break;
                                    }
                                    if (view2 != null) {
                                        view = view2;
                                        num = Integer.valueOf(view2.getHeight());
                                    } else {
                                        view = view2;
                                        num = (Integer) hashMap.get(arrayList3.get(i11));
                                    }
                                    if (num != null) {
                                        f = num.intValue();
                                    } else {
                                        f = size;
                                    }
                                    f3 += f;
                                    if (i11 >= i10 && (xq7Var2 == null || f3 >= (height << 1))) {
                                        if (view != null) {
                                            if (view.getBottom() >= height) {
                                                break;
                                            }
                                        } else if (i4 != 0) {
                                            break;
                                        }
                                    }
                                    i11++;
                                }
                                i11 = -1;
                                if (i11 < 0 && xq7Var2 == null && tq7Var.u) {
                                    i11 = Math.min(i10, arrayList3.size() - 1);
                                }
                                if (i11 < 0) {
                                    break;
                                }
                                xq7 xq7Var3 = (xq7) arrayList2.remove(0);
                                xq7Var3.i = (String) arrayList3.get(i11);
                                arrayList.add(xq7Var3);
                                i7 = i2;
                                i9 = i7;
                            }
                            i2 = i7;
                            if (i9 != 0) {
                                r1(tq7Var);
                            }
                            if (!arrayList.isEmpty()) {
                                xq7Var = (xq7) z00.g(i2, arrayList);
                            }
                            xq7 xq7Var4 = xq7Var;
                            if (arrayList2.isEmpty()) {
                                if (xq7Var4 == null || (arrayList3.indexOf(xq7Var4.i) <= i8 && !tq7Var.u)) {
                                    f1(i);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final void b1(int r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wq7.b1(int):void");
    }

    public final void c1(bw1 bw1Var, int i, s87 s87Var) {
        yc4 t0 = t0(i, s87Var, "open_post", null);
        wc4 wc4Var = t0.f;
        if (wc4Var != null) {
            bw1Var.Cb = new rz0(wc4Var, new int[]{t0.d}, s87Var.k.grouped_id, SystemClock.elapsedRealtime());
        }
        bw1Var.Db = t0;
    }

    @Override
    public final boolean clipsScrimUnderOccluders() {
        return true;
    }

    @Override
    public final View createView(Context context) {
        int i;
        this.O = false;
        this.N = false;
        this.R = "";
        this.simpleActionBar.setActionBarMenuOnItemClick(new xv5(this, (byte) 11));
        gra E = this.simpleActionBar.E();
        this.T = E;
        if (this.U) {
            i = 2131232456;
        } else {
            i = 2131232457;
        }
        this.M = E.a(1, i);
        t1(false);
        FrameLayout z56Var = new z56((byte) 5, context, this);
        xp7 xp7Var = new xp7(this);
        WeakHashMap weakHashMap = jnc.a;
        bnc.i(z56Var, xp7Var);
        int i2 = wtb.d6;
        uub.h(i2, getResourceProvider(), z56Var);
        this.fragmentView = z56Var;
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            launchActivity.g1.d.add(this);
        }
        is1 is1Var = new is1((byte) 4, context, this);
        this.x = is1Var;
        is1Var.setAllowDisallowInterceptTouch(false);
        this.x.setAdapter(new yn0((byte) 3, context, this));
        z56Var.addView(this.x, sye.e(-1, -1, 119));
        tq7[] tq7VarArr = this.b;
        tq7VarArr[2].g = r0(context, 2);
        tq7VarArr[2].g.setAlpha(0.0f);
        tq7VarArr[2].g.setVisibility(8);
        z56Var.addView(tq7VarArr[2].g, sye.c(-1.0f, -1));
        ch0 baseSimpleGlass = getBaseSimpleGlass();
        is1 is1Var2 = this.x;
        ara araVar = this.simpleActionBar;
        rtb rtbVar = this.resourceProvider;
        baseSimpleGlass.m = z56Var;
        baseSimpleGlass.n = is1Var2;
        baseSimpleGlass.a.c(is1Var2);
        baseSimpleGlass.l(z56Var, araVar, rtbVar);
        this.simpleActionBar.setButtonsGlassColorProvider(h0e.n(this.resourceProvider));
        getBaseSimpleGlass().o = new bh0(this, z56Var, (byte) 7);
        getBaseSimpleGlass().n = null;
        mq7 mq7Var = new mq7(this, context);
        this.L = mq7Var;
        mq7Var.setImportantForAccessibility(2);
        z56Var.addView(this.L, z56Var.indexOfChild(this.simpleActionBar), sye.e(-1, 0, 48));
        el3 el3Var = new el3(context, this.resourceProvider, (byte) 1);
        el3Var.setPadding(ol.M(4.0f), ol.M(4.0f), ol.M(4.0f), ol.M(4.0f));
        el3Var.setPivotX(0.0f);
        el3Var.setPivotY(0.0f);
        String M0 = of6.M0(2131745551, null);
        l7 l7Var = el3Var.r;
        l7Var.setHint(M0);
        l7Var.setContentDescription(of6.M0(2131745551, null));
        gm0 c = getBaseSimpleGlass().c.c(el3Var, null, false);
        c.q(h0e.n(this.resourceProvider));
        el3Var.setupBlurredBackground(c);
        el3Var.setBlurredBackgroundVisibility(0.0f);
        l7Var.setOnFocusChangeListener(new rt0(this, (byte) 15));
        el3Var.setCloseButtonOnClickListener(new zp7(this, (byte) 0));
        el3Var.setCloseButtonHideDuration(80L);
        l7Var.addTextChangedListener(new ol6(this, (byte) 3));
        this.E = el3Var;
        z56Var.addView(el3Var, z56Var.indexOfChild(this.L), sye.d(-1, 48.0f, 48, 7.0f, 0.0f, 7.0f, 0.0f));
        this.simpleActionBar.setBackground(null);
        ?? zi4Var = new zi4(context, this.resourceProvider);
        gm0 c2 = getBaseSimpleGlass().c.c(zi4Var, null, false);
        c2.q(h0e.r(this.resourceProvider));
        c2.s(ol.M(18.0f));
        c2.r(ol.M(6.666f));
        zi4Var.setBlurredBackground(c2);
        zi4Var.setPadding(0, ol.M(7.0f), 0, ol.M(7.0f));
        zi4Var.setDelegate(new fj4(this, (byte) 19));
        zi4Var.a(0, 0, of6.M0(2131747981, null));
        zi4Var.a(1, 1, of6.M0(2131754355, null));
        zi4Var.G.setItemAnimator(null);
        zi4Var.J.f();
        zi4Var.j(1.0f, 0);
        this.y = zi4Var;
        this.simpleActionBar.addView((View) zi4Var, sye.e(-2, -2, 1));
        x25 x25Var = new x25();
        this.a = x25Var;
        x25Var.a(getThemedColor(i2));
        im0 im0Var = new im0(x25Var, x25Var, x25Var);
        rw8 rw8Var = new rw8(context);
        this.I = rw8Var;
        gm0 c3 = im0Var.c(rw8Var, new zl0(i2, this.resourceProvider), false);
        c3.r(ol.M(8.0f));
        c3.s(ol.M(22.0f));
        this.I.setBackground(c3);
        d5f.b(this.I, 0.02f, 1.2f);
        a61 a61Var = new a61(this.resourceProvider, context, true);
        this.J = a61Var;
        a61Var.setUseWrapContent(true);
        this.J.setPadding(ol.M(16.0f), 0, ol.M(16.0f), 0);
        this.J.setRoundRadius(19);
        this.J.i(of6.M0(2131747970, null), false, true);
        this.J.setShowZero(true);
        this.J.setStateListAnimator(null);
        this.I.addView(this.J, sye.e(-2, -1, 17));
        this.I.setOnClickListener(new yp7(this, (byte) 0));
        z56Var.addView(this.I, sye.e(-2, 60, 81));
        this.K = null;
        s1(false);
        R0();
        setBulletinDelegate(new sy(this, (byte) 13));
        return z56Var;
    }

    @Override
    public final void didReceivedNotification(int r12, int r13, java.lang.Object... r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wq7.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e1(yc4 yc4Var) {
        this.b0.b();
        String i = vc4.i(this.currentAccount);
        if (i != null) {
            vc4.e.postRunnable(new oc4(i, yc4Var, (byte) 0));
        }
    }

    public final yq7 f0(int i) {
        boolean z;
        if (i >= 0) {
            yq7[] yq7VarArr = this.f0;
            if (i < yq7VarArr.length) {
                if (yq7VarArr[i] == null) {
                    int i2 = this.currentAccount;
                    if (i == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    yq7VarArr[i] = new yq7(i2, z);
                }
                return yq7VarArr[i];
            }
            return null;
        }
        return null;
    }

    public final void f1(int i) {
        yq7 f0 = f0(i);
        if (f0 != null && !this.h) {
            int i2 = this.classGuid;
            aq7 aq7Var = new aq7(this, i, (byte) 0);
            if (!f0.g && !f0.h && f0.c.isEmpty()) {
                f0.g = true;
                TL_feed.TL_feed_getSponsoredMessages tL_feed_getSponsoredMessages = new TL_feed.TL_feed_getSponsoredMessages();
                tL_feed_getSponsoredMessages.for_you = f0.b;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(f0.a);
                int sendRequestTyped = connectionsManager.sendRequestTyped(tL_feed_getSponsoredMessages, new pc((byte) 0), new le7(f0, aq7Var, (byte) 3));
                if (i2 != 0) {
                    connectionsManager.bindRequestToGuid(sendRequestTyped, i2);
                }
            }
        }
    }

    public final boolean g0(tq7 tq7Var, TLRPC.Message message, int i) {
        int i2 = 0;
        if (message != null && !(message instanceof TLRPC.TL_messageEmpty) && message.peer_id != null) {
            String str = s87.B0(message) + ":" + message.id;
            HashSet hashSet = tq7Var.b;
            ArrayList arrayList = tq7Var.a;
            if (hashSet.add(str)) {
                s87 s87Var = new s87(this.currentAccount, message, false, false);
                if (tq7Var == this.b[2]) {
                    s87Var.K5(this.R, true);
                }
                HashMap hashMap = tq7Var.e;
                String d1 = d1(message);
                int i3 = message.id;
                Integer num = (Integer) hashMap.get(d1);
                if (num == null || i3 < num.intValue()) {
                    hashMap.put(d1, Integer.valueOf(i3));
                }
                if (message.grouped_id != 0) {
                    long B0 = s87.B0(s87Var.k);
                    long j = s87Var.k.grouped_id;
                    while (true) {
                        IdentityHashMap identityHashMap = tq7Var.c;
                        if (i2 >= arrayList.size()) {
                            break;
                        }
                        Object obj = arrayList.get(i2);
                        if (obj instanceof s87) {
                            s87 s87Var2 = (s87) obj;
                            TLRPC.Message message2 = s87Var2.k;
                            if (message2.grouped_id == j && s87.B0(message2) == B0) {
                                ArrayList arrayList2 = (ArrayList) identityHashMap.get(s87Var2);
                                if (arrayList2 == null) {
                                    arrayList2 = ig4.t(s87Var2);
                                }
                                arrayList2.add(s87Var);
                                Collections.sort(arrayList2, new cd6((byte) 29));
                                if (TextUtils.isEmpty(s87Var2.k.message) && !TextUtils.isEmpty(s87Var.k.message)) {
                                    identityHashMap.remove(s87Var2);
                                    arrayList.set(i2, s87Var);
                                } else {
                                    s87Var = s87Var2;
                                }
                                identityHashMap.put(s87Var, arrayList2);
                                return true;
                            }
                        }
                        i2++;
                    }
                }
                if (i < 0) {
                    arrayList.add(s87Var);
                    return true;
                }
                arrayList.add(i, s87Var);
                return true;
            }
        }
        return false;
    }

    public final void g1() {
        if (!this.f) {
            HashSet hashSet = this.d;
            if (!hashSet.isEmpty() && !hashSet.equals(this.e)) {
                this.f = true;
                s1(true);
                TL_feed.TL_feed_setInterestCategories tL_feed_setInterestCategories = new TL_feed.TL_feed_setInterestCategories();
                tL_feed_setInterestCategories.category_ids.addAll(hashSet);
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_setInterestCategories, new qp7(this, tL_feed_setInterestCategories, (byte) 1)), this.classGuid);
            }
        }
    }

    public final void h1(int i) {
        TLRPC.Message message;
        if (i != 0 && i != 1) {
            return;
        }
        tq7 tq7Var = this.b[i];
        oj7 messagesStorage = getMessagesStorage();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = tq7Var.a;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            if (obj instanceof s87) {
                i2++;
                if (i2 > 300) {
                    break;
                }
                s87 s87Var = (s87) obj;
                ArrayList arrayList3 = (ArrayList) tq7Var.c.get(s87Var);
                if (arrayList3 != null && !arrayList3.isEmpty()) {
                    int size2 = arrayList3.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj2 = arrayList3.get(i4);
                        i4++;
                        s87 s87Var2 = (s87) obj2;
                        if (s87Var2 != null && (message = s87Var2.k) != null) {
                            arrayList.add(message);
                        }
                    }
                } else {
                    TLRPC.Message message2 = s87Var.k;
                    if (message2 != null) {
                        arrayList.add(message2);
                    }
                }
            }
        }
        TL_feed.FeedPosition feedPosition = tq7Var.F;
        TL_feed.FeedPosition feedPosition2 = tq7Var.G;
        messagesStorage.getClass();
        messagesStorage.a.c(new nb7(messagesStorage, i, new ArrayList(arrayList), feedPosition, feedPosition2, (byte) 23));
    }

    public final void i1(int i) {
        tq7 tq7Var;
        sq7 sq7Var;
        if (i >= 0) {
            tq7[] tq7VarArr = this.b;
            if (i < tq7VarArr.length && (sq7Var = (tq7Var = tq7VarArr[i]).g) != null) {
                if (sq7Var.f3.K0() < 2) {
                    tq7Var.g.C0(0);
                    return;
                }
                this.Y[i] = null;
                d07 d07Var = tq7Var.h;
                if (d07Var == null) {
                    sq7 sq7Var2 = tq7Var.g;
                    d07Var = new d07(sq7Var2, sq7Var2.f3);
                    tq7Var.h = d07Var;
                    d07Var.n = new xp7(this);
                    d07Var.r = new dy3(this, (byte) 1);
                }
                d07Var.p(1);
                tq7Var.h.o(0, 0, false, false);
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final a35 j() {
        return getBaseSimpleGlass().e();
    }

    public final void j0(yc4 yc4Var, boolean z, String str) {
        boolean z2;
        if (PhotoViewer.C0() && PhotoViewer.r0().V0()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.b0.a(yc4Var, z, z2);
        vc4.c(this.currentAccount, yc4Var, str);
    }

    public final void j1(String str) {
        boolean z;
        if (!str.equals(this.R)) {
            this.R = str;
            tq7[] tq7VarArr = this.b;
            tq7 tq7Var = tq7VarArr[2];
            zp7 zp7Var = this.S;
            if (zp7Var != null) {
                ol.r(zp7Var);
            }
            this.S = null;
            tq7Var.a.clear();
            tq7Var.b.clear();
            tq7Var.c.clear();
            tq7Var.d.clear();
            l0(2);
            tq7Var.e.clear();
            tq7Var.p = null;
            tq7Var.t = false;
            tq7Var.v = false;
            tq7Var.u = false;
            tq7Var.w = false;
            r1(tq7Var);
            if (this.N && !TextUtils.isEmpty(this.R)) {
                z = true;
            } else {
                z = false;
            }
            if (this.O != z) {
                this.O = z;
                sq7 sq7Var = tq7VarArr[2].g;
                h0(this.x, !z);
                h0(sq7Var, z);
                if (z) {
                    sq7Var.z0(0);
                }
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(240L);
                duration.addUpdateListener(new bq7(this, (byte) 1));
                duration.start();
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            zp7 zp7Var2 = new zp7(this, (byte) 1);
            this.S = zp7Var2;
            ol.e3(zp7Var2, 500L);
        }
    }

    public final void k0(ArrayList arrayList, ArrayList arrayList2) {
        getMessagesController().i4(arrayList, false);
        getMessagesController().b4(arrayList2, false);
        getMessagesStorage().n1(arrayList, arrayList2, true, true);
    }

    public final float k1(int i) {
        sq7 sq7Var;
        View m;
        int M = ol.M(48.0f);
        if (i < 0 || i >= 2 || (sq7Var = this.b[i].g) == null || sq7Var.getChildCount() == 0) {
            return 0.0f;
        }
        if (sq7Var.f3.K0() > 0 || (m = sq7Var.f3.m(0)) == null || (sq7Var.W1 && m.getTranslationY() == 0.0f)) {
            return M;
        }
        return Math.max(0.0f, Math.min(M, sq7Var.getPaddingTop() - m.getY()));
    }

    public final void l0(int i) {
        this.j0[i] = -1;
        tq7 tq7Var = this.b[i];
        Iterator it = this.i0.entrySet().iterator();
        while (it.hasNext()) {
            vq7 vq7Var = (vq7) ((Map.Entry) it.next()).getValue();
            if (vq7Var.c == i) {
                ArrayList arrayList = tq7Var.a;
                s87 s87Var = vq7Var.a;
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList.size()) {
                        if (arrayList.get(i2) == s87Var) {
                            break;
                        }
                        i2++;
                    } else {
                        i2 = -1;
                        break;
                    }
                }
                if (i2 < 0) {
                    getFileLoader().f(vq7Var.b);
                    it.remove();
                }
            }
        }
    }

    public final void l1(int i, s87 s87Var, boolean z) {
        String str;
        if (z) {
            str = "feed.likePost";
        } else {
            str = "feed.dislikePost";
        }
        e1(t0(i, s87Var, str, null));
        if (z) {
            wt2.v(null, 2131747979, b41.b0(this), 2131624109, 36);
            return;
        }
        ol.e3(new th7(this, this.b[i], s87Var, (byte) 11), 420L);
        wt2.v(null, 2131747972, b41.b0(this), 2131624108, 36);
    }

    public final void m0() {
        tq7[] tq7VarArr;
        int i = this.w;
        int i2 = lka.R0;
        if (i != i2) {
            this.w = i2;
            for (tq7 tq7Var : this.b) {
                sq7 sq7Var = tq7Var.g;
                if (sq7Var != null) {
                    sq7Var.getRecycledViewPool().a();
                    for (int i3 = 0; i3 < tq7Var.g.getChildCount(); i3++) {
                        View childAt = tq7Var.g.getChildAt(i3);
                        if (childAt instanceof gc4) {
                            gc4 gc4Var = (gc4) childAt;
                            if (gc4Var.g0 != lka.R0) {
                                s87 s87Var = gc4Var.K;
                                if (s87Var != null) {
                                    gc4Var.r(s87Var, gc4Var.L);
                                } else {
                                    gc4Var.a();
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final void m1(boolean z) {
        if (getParentLayout() != null) {
            for (e eVar : getParentLayout().getFragmentStack()) {
                if (eVar instanceof en6) {
                    ((en6) eVar).F.a(z, true);
                }
            }
        }
    }

    public final void n0() {
        el3 el3Var = this.E;
        if (el3Var != null && this.N) {
            el3Var.post(new nf7(el3Var, (byte) 11));
            this.E.r.getText().clear();
            ol.u1(this.E.r);
            this.E.r.clearFocus();
            this.E.setCloseButtonVisible(false);
            n1(false);
        }
    }

    public final void n1(boolean z) {
        float f;
        if (this.N == z) {
            return;
        }
        this.N = z;
        if (!z) {
            j1("");
        }
        ValueAnimator valueAnimator = this.G;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f2 = this.F;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.G = ofFloat;
        ofFloat.addUpdateListener(new bq7(this, (byte) 0));
        this.G.setDuration(350L);
        this.G.setInterpolator(j63.h);
        this.G.start();
        u1(0, true);
        u1(1, true);
        s1(true);
    }

    public final void o0(String str) {
        if (ol.g(str)) {
            b41.b0(this).i(of6.M0(2131743833, null)).j();
        }
    }

    public final void o1(rb4 rb4Var) {
        int i;
        boolean z;
        final xq7 ad = rb4Var.getAd();
        if (ad != null) {
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = ad.b;
            String str = ad.f;
            if (this.fragmentView != null) {
                final by5 L = by5.L(this, rb4Var);
                by5 M = L.M();
                a8 a8Var = null;
                M.b(2131232065, of6.M0(2131753741, null), new wo1(L, (byte) 0), false);
                M.k();
                if (!TextUtils.isEmpty(str)) {
                    String str2 = "";
                    if (str != null) {
                        try {
                            Uri parse = Uri.parse(str);
                            if (parse.getHost() != null) {
                                str = k11.x(parse, null, null, k11.a(parse.getHost()), null);
                            }
                        } catch (Exception unused) {
                        }
                        str2 = str.replaceFirst("(?i)^https?://", "");
                    }
                    M.b(2131232212, str2, new Runnable(this) {
                        public final wq7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r4;
                            xq7 xq7Var = ad;
                            by5 by5Var = L;
                            wq7 wq7Var = this.b;
                            switch (b) {
                                case 0:
                                    by5Var.v();
                                    wq7Var.X0(xq7Var);
                                    return;
                                default:
                                    wq7Var.P0(by5Var, xq7Var);
                                    return;
                            }
                        }
                    }, false);
                    View C = M.C();
                    if (C instanceof a8) {
                        a8 a8Var2 = (a8) C;
                        a8Var2.setMultiline(false);
                        nm textView = a8Var2.getTextView();
                        textView.setMaxWidth(ol.M(260.0f));
                        textView.setEllipsize(TextUtils.TruncateAt.END);
                    }
                    if (C != null) {
                        C.setOnLongClickListener(new v0(this, ad, (byte) 3));
                    }
                }
                String str3 = ad.g;
                if (str3 != null) {
                    M.b(2131232096, str3, new hq7(this, ad, (byte) 0), false);
                }
                String str4 = ad.h;
                if (str4 != null) {
                    M.b(2131232193, str4, new hq7(this, ad, (byte) 1), false);
                }
                L.b(2131232096, of6.M0(2131744891, null), new z10(L, M, (byte) 6), false);
                L.k();
                L.b(2131232111, of6.M0(2131751724, null), new hq7(this, ad, (byte) 2), false);
                L.b(2131232193, of6.M0(2131754939, null), new zp7(this, (byte) 3), false);
                if (tL_sponsoredMessage.can_report) {
                    L.b(2131232076, of6.M0(2131745944, null), new Runnable(this) {
                        public final wq7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r4;
                            xq7 xq7Var = ad;
                            by5 by5Var = L;
                            wq7 wq7Var = this.b;
                            switch (b) {
                                case 0:
                                    by5Var.v();
                                    wq7Var.X0(xq7Var);
                                    return;
                                default:
                                    wq7Var.P0(by5Var, xq7Var);
                                    return;
                            }
                        }
                    }, false);
                }
                LinearLayout linearLayout = M.G;
                if (linearLayout != null) {
                    a8 a8Var3 = null;
                    for (int i2 = 0; i2 < linearLayout.getChildCount(); i2++) {
                        if (linearLayout.getChildAt(i2) instanceof a8) {
                            if (a8Var == null) {
                                a8Var = (a8) linearLayout.getChildAt(i2);
                            }
                            a8Var3 = (a8) linearLayout.getChildAt(i2);
                        }
                    }
                    if (a8Var != null) {
                        if (a8Var == a8Var3) {
                            z = true;
                        } else {
                            z = false;
                        }
                        a8Var.m(12, true, z);
                    }
                    if (a8Var3 != null && a8Var3 != a8Var) {
                        a8Var3.m(12, false, true);
                    }
                }
                int M2 = ol.M(48.0f);
                if (tL_sponsoredMessage.can_report) {
                    i = 4;
                } else {
                    i = 3;
                }
                int M3 = ol.M(16.0f) + ol.M(8.0f) + (M2 * i);
                int[] iArr = new int[2];
                this.fragmentView.getLocationInWindow(iArr);
                int x0 = x0() + iArr[1];
                int M4 = ol.M(72.0f) + ((this.fragmentView.getRootView().getHeight() - iArr[1]) - this.fragmentView.getHeight()) + this.H;
                int width = rb4Var.getWidth();
                float f = width;
                float w = my6.w((((this.fragmentView.getRootView().getHeight() - x0) - M4) - M3) - ol.M(16.0f), rb4Var.getHeight(), (width - ol.M(16.0f)) / f, 0.3f);
                float M5 = ol.M(22.0f) / w;
                B0();
                L.Z(new qq7(M5, w, getThemedColor(wtb.d6)));
                L.x = true;
                L.y = true;
                L.B = 0.5f;
                L.l = (int) M5;
                L.k = 0;
                L.u = true;
                L.v = true;
                L.Q = true;
                L.Z = w;
                L.Y = true;
                L.U = x0;
                L.V = M4;
                L.h0 = true;
                L.a0 = true;
                L.R = (byte) 3;
                L.d0(((1.0f - w) * f) / 2.0f, 0.0f);
                L.c0();
            }
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.N) {
            if (z) {
                n0();
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onBecomeFullyHidden() {
        super.onBecomeFullyHidden();
        qo5 qo5Var = this.parentLayout;
        if (qo5Var != null && ((ActionBarLayout) qo5Var).w()) {
            return;
        }
        E0();
    }

    @Override
    public final boolean onFragmentCreate() {
        String str;
        int i = 0;
        if (!super.onFragmentCreate()) {
            return false;
        }
        getNotificationCenter().b(this, ds7.Q);
        getNotificationCenter().b(this, 1);
        while (true) {
            uc4[] uc4VarArr = this.Z;
            if (i >= uc4VarArr.length) {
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
            uc4VarArr[i] = new uc4(i2, str);
            i++;
        }
        ol.e3(this.a0, 100L);
        String i3 = vc4.i(this.currentAccount);
        if (i3 != null) {
            vc4.e.postRunnable(new nw2(i3, (byte) 1));
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        uc4[] uc4VarArr;
        tq7[] tq7VarArr;
        HashMap hashMap = this.i0;
        for (vq7 vq7Var : hashMap.values()) {
            getFileLoader().f(vq7Var.b);
        }
        hashMap.clear();
        E0();
        this.h = true;
        ol.r(this.a0);
        fd4 fd4Var = this.b0;
        fd4Var.e &= fd4Var.d;
        fd4Var.b();
        for (uc4 uc4Var : this.Z) {
            uc4Var.a.b(false);
            uc4Var.a();
        }
        mva mvaVar = this.V.c;
        if (mvaVar != null) {
            mvaVar.d();
        }
        for (uq7 uq7Var : this.W.values()) {
            mva mvaVar2 = uq7Var.c;
            if (mvaVar2 != null) {
                mvaVar2.d();
            }
        }
        for (uq7 uq7Var2 : this.X.values()) {
            mva mvaVar3 = uq7Var2.c;
            if (mvaVar3 != null) {
                mvaVar3.d();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            launchActivity.g1.d.remove(this);
        }
        zp7 zp7Var = this.S;
        if (zp7Var != null) {
            ol.r(zp7Var);
        }
        getNotificationCenter().n(this, ds7.Q);
        getNotificationCenter().n(this, 1);
        setBulletinDelegate(null);
        super.onFragmentDestroy();
        for (tq7 tq7Var : this.b) {
            dq7 dq7Var = tq7Var.H;
            if (dq7Var != null) {
                ol.r(dq7Var);
                tq7Var.H.run();
            }
            tq7Var.g = null;
            tq7Var.h = null;
            tq7Var.i = null;
            tq7Var.j = null;
            tq7Var.k = null;
            tq7Var.l = null;
            tq7Var.m = null;
            tq7Var.n = null;
            tq7Var.o = null;
            tq7Var.p = null;
            tq7Var.q = null;
        }
    }

    @Override
    public final void onResume() {
        is1 is1Var;
        super.onResume();
        qo5 qo5Var = this.parentLayout;
        if (qo5Var == null || !((ActionBarLayout) qo5Var).w()) {
            E0();
        }
        m0();
        if (this.d0 && (is1Var = this.x) != null) {
            U0(is1Var.getCurrentPosition());
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            x25 x25Var = this.a;
            if (x25Var != null) {
                x25Var.a(getThemedColor(wtb.d6));
            }
            el3 el3Var = this.E;
            if (el3Var != null) {
                el3Var.updateColors();
            }
            int themedColor = getThemedColor(wtb.n6);
            for (int i = 0; i < 2; i++) {
                tq7 tq7Var = this.b[i];
                TextView textView = tq7Var.n;
                if (textView != null) {
                    textView.setTextColor(themedColor);
                }
                ImageView imageView = tq7Var.m;
                if (imageView != null) {
                    imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                }
                LinearLayout linearLayout = tq7Var.l;
                if (linearLayout != null) {
                    linearLayout.setBackground(wtb.Y(wtb.p1(0.14f, themedColor), 18, 18));
                }
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            E0();
        }
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        super.onTransitionAnimationProgress(z, f);
        tb tbVar = this.k0;
        if (tbVar != null && tbVar.getVisibility() == 0) {
            tb tbVar2 = this.k0;
            if (z) {
                f = 1.0f - f;
            }
            tbVar2.setAlpha(f);
        }
    }

    @Override
    public final void p(d9d d9dVar) {
        int i = d9dVar.a.f(8).d;
        if (this.P == i) {
            return;
        }
        this.P = i;
        s1(false);
    }

    public final FrameLayout p0(Context context, int i) {
        int i2;
        int i3;
        FrameLayout frameLayout = new FrameLayout(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(ol.M(24.0f), ol.M(24.0f), ol.M(24.0f), ol.M(24.0f));
        frameLayout.addView(linearLayout, sye.e(-1, -2, 17));
        af0 af0Var = new af0(context);
        linearLayout.addView(af0Var, sye.r(130, 130, 1));
        gw6.d0(this.currentAccount).f2(af0Var, "UtyaDuck", "😎", "130_130");
        TextView textView = new TextView(context);
        if (i == 1) {
            i2 = 2131747987;
        } else if (i == 2) {
            i2 = 2131747988;
        } else {
            i2 = 2131747989;
        }
        textView.setText(of6.M0(i2, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(ol.o());
        uub.X(textView, wtb.G6, getResourceProvider());
        textView.setGravity(17);
        TextView m = np8.m(linearLayout, textView, sye.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2), context);
        if (i == 1) {
            i3 = 2131747990;
        } else if (i == 2) {
            i3 = 2131747991;
        } else {
            i3 = 2131747992;
        }
        m.setText(of6.M0(i3, null));
        m.setTextSize(14.0f);
        uub.X(m, wtb.y6, getResourceProvider());
        m.setGravity(17);
        linearLayout.addView(m, sye.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return frameLayout;
    }

    public final void p1(int i) {
        sq7 sq7Var;
        if (!this.h && !this.N) {
            if (i == 0 || i == 1) {
                is1 is1Var = this.x;
                if (is1Var == null || is1Var.getCurrentPosition() == i) {
                    tq7 tq7Var = this.b[i];
                    HashSet hashSet = tq7Var.f;
                    if (!hashSet.isEmpty() && (sq7Var = tq7Var.g) != null && sq7Var.getChildCount() != 0) {
                        sq7 sq7Var2 = tq7Var.g;
                        int round = Math.round(z0(i));
                        int height = sq7Var2.getHeight() - sq7Var2.getPaddingBottom();
                        View m = sq7Var2.f3.m(0);
                        if (m == null || m.getTop() < round - ol.M(1.0f)) {
                            int i2 = -1;
                            if (sq7Var2.canScrollVertically(-1)) {
                                for (int i3 = 0; i3 < sq7Var2.getChildCount(); i3++) {
                                    View childAt = sq7Var2.getChildAt(i3);
                                    int S = RecyclerView.S(childAt);
                                    if (S >= 0 && childAt.getTop() >= round - ol.M(1.0f) && childAt.getBottom() <= ol.M(1.0f) + height && (i2 < 0 || S < i2)) {
                                        i2 = S;
                                    }
                                }
                                if (i2 >= 0) {
                                    HashSet hashSet2 = new HashSet();
                                    for (int i4 = 0; i4 < i2; i4++) {
                                        bec G = sq7Var2.g3.G(i4);
                                        if (G != null) {
                                            Object obj = G.H;
                                            if (obj instanceof s87) {
                                                String d1 = d1(((s87) obj).k);
                                                if (hashSet.contains(d1)) {
                                                    hashSet2.add(d1);
                                                }
                                            }
                                        }
                                    }
                                    hashSet.retainAll(hashSet2);
                                    return;
                                }
                                return;
                            }
                        }
                        hashSet.clear();
                    }
                }
            }
        }
    }

    public final hi2 q0(Context context) {
        ?? imageView = new ImageView(context);
        imageView.f(2131624317, 130, 130, null);
        imageView.d();
        TextView textView = new TextView(context);
        textView.setText(of6.M0(2131745515, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(ol.o());
        uub.X(textView, wtb.G6, getResourceProvider());
        textView.setGravity(17);
        TextView textView2 = new TextView(context);
        textView2.setText(of6.M0(2131745522, null));
        textView2.setTextSize(14.0f);
        uub.X(textView2, wtb.y6, getResourceProvider());
        textView2.setGravity(17);
        hi2 hi2Var = new hi2(context, textView, textView2, imageView);
        hi2Var.setOrientation(1);
        hi2Var.setGravity(17);
        hi2Var.setPadding(ol.M(24.0f), ol.M(12.0f), ol.M(24.0f), ol.M(12.0f));
        hi2Var.addView((View) imageView, sye.t(130, 130, 1, 0, 0, 0, 16));
        hi2Var.addView(textView, sye.o(-1, -2));
        hi2Var.addView(textView2, sye.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return hi2Var;
    }

    public final sq7 r0(Context context, int i) {
        tq7 tq7Var = this.b[i];
        sq7 sq7Var = new sq7(this, context, i, new f(this, i, tq7Var, context, (byte) 7), new jf(this, i, tq7Var, (byte) 10), new dh(this, i, (byte) 16));
        sq7Var.setClipToPadding(false);
        sq7Var.setPadding(0, x0(), 0, y0(i));
        sq7Var.j(new nq7(this, i, sq7Var, tq7Var));
        this.glassEngine.b(sq7Var);
        return sq7Var;
    }

    public final void s0(Context context, int i) {
        tq7 tq7Var = this.b[i];
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        rw8 rw8Var = new rw8(context);
        gm0 c = getBaseSimpleGlass().c.c(rw8Var, h0e.n(this.resourceProvider), false);
        c.r(ol.M(8.0f));
        c.s(ol.M(18.0f));
        rw8Var.setBackground(c);
        rw8Var.setPadding(ol.M(8.0f), ol.M(8.0f), ol.M(8.0f), ol.M(8.0f));
        d5f.b(rw8Var, 0.06f, 1.5f);
        int themedColor = getThemedColor(wtb.n6);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(ol.M(14.0f), 0, ol.M(16.0f), 0);
        linearLayout.setDuplicateParentStateEnabled(true);
        linearLayout.setBackground(wtb.Y(wtb.p1(0.14f, themedColor), 18, 18));
        ImageView k = ig4.k(context, 2131232454);
        k.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
        linearLayout.addView(k, sye.r(16, 16, 16));
        TextView textView = new TextView(context);
        textView.setTextSize(16.0f);
        textView.setTypeface(ol.o());
        textView.setSingleLine(true);
        textView.setTextColor(themedColor);
        textView.setText(of6.M0(2131747975, null));
        linearLayout.addView(textView, sye.t(-2, -2, 16, 5, 0, 0, 0));
        rw8Var.addView(linearLayout, sye.e(-2, -1, 17));
        rw8Var.setOnClickListener(new w0(this, i, (byte) 13));
        rw8Var.setVisibility(8);
        rw8Var.setAlpha(0.0f);
        frameLayout.addView(rw8Var, sye.e(-2, -1, 17));
        tq7Var.j = frameLayout;
        tq7Var.k = rw8Var;
        tq7Var.l = linearLayout;
        tq7Var.m = k;
        tq7Var.n = textView;
        tq7Var.o = Boolean.FALSE;
    }

    public final void s1(boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wq7.s1(boolean):void");
    }

    public final yc4 t0(int i, s87 s87Var, String str, String str2) {
        long j;
        int e1;
        String str3;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-s87.B0(s87Var.k)));
        long B0 = s87.B0(s87Var.k);
        if (M0 != null && !M0.min) {
            j = M0.access_hash;
        } else {
            j = 0;
        }
        tq7[] tq7VarArr = this.b;
        Integer num = (Integer) tq7VarArr[i].e.get(d1(s87Var.k));
        if (num != null) {
            e1 = num.intValue();
        } else {
            e1 = s87Var.e1();
        }
        if (i == 2) {
            str3 = "search";
        } else if (i == 1) {
            str3 = "added";
        } else {
            str3 = "feed";
        }
        return new yc4(B0, j, e1, str, str2, str3, (wc4) tq7VarArr[i].d.get(d1(s87Var.k)), vc4.g(this.currentAccount), Utilities.b.nextLong());
    }

    public final void t1(boolean z) {
        int i;
        k79 k79Var;
        hra hraVar = this.M;
        if (hraVar != null) {
            if (this.U) {
                i = 2131747985;
            } else {
                i = 2131747982;
            }
            hraVar.setContentDescription(of6.M0(i, null));
            n79 iconView = this.M.getIconView();
            if (iconView == null) {
                return;
            }
            if (this.g0 == null) {
                k79 k79Var2 = new k79(2131624090, ol.M(24.0f), ol.M(24.0f));
                k79Var2.N(iconView);
                k79Var2.F(true);
                k79Var2.h = true;
                k79Var2.G(0);
                this.g0 = k79Var2;
                k79 k79Var3 = new k79(2131624087, ol.M(24.0f), ol.M(24.0f));
                k79Var3.N(iconView);
                k79Var3.F(true);
                k79Var3.h = true;
                k79Var3.G(0);
                this.h0 = k79Var3;
            }
            if (this.U) {
                k79Var = this.h0;
            } else {
                k79Var = this.g0;
            }
            if (z && (Build.VERSION.SDK_INT < 26 || ValueAnimator.areAnimatorsEnabled())) {
                this.g0.I(0);
                this.h0.I(0);
                iconView.setImageDrawable(k79Var);
                k79Var.start();
                return;
            }
            k79Var.stop();
            k79Var.J(k79Var.e[0] - 1, false, false);
            iconView.setImageDrawable(k79Var);
        }
    }

    public final LinearLayout u0(int i, Runnable runnable, Runnable runnable2) {
        boolean z;
        int i2;
        int i3;
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        linearLayout.setOrientation(0);
        linearLayout.setMinimumWidth(ol.M(220.0f));
        linearLayout.setMinimumHeight(ol.M(64.0f));
        int themedColor = getThemedColor(wtb.F8);
        int themedColor2 = getThemedColor(wtb.E8);
        int themedColor3 = getThemedColor(wtb.I5);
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
            linearLayout2.addView(imageView, sye.r(30, 30, 1));
            TextView textView = new TextView(getParentActivity());
            if (z) {
                i3 = 2131747980;
            } else {
                i3 = 2131747973;
            }
            textView.setText(of6.M0(i3, null));
            textView.setTextSize(12.0f);
            textView.setTextColor(themedColor2);
            textView.setSingleLine(true);
            linearLayout2.addView(textView, sye.t(-2, -2, 1, 0, 3, 0, 0));
            float M = ol.M(i);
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
            linearLayout2.setOnClickListener(new ey2(z, runnable, runnable2, (byte) 2));
            linearLayout.addView(linearLayout2, sye.l(1.0f, 0, -1));
        }
        return linearLayout;
    }

    public final void u1(int r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wq7.u1(int, boolean):void");
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public final void v() {
        int i;
        if (this.O) {
            i = 2;
        } else {
            is1 is1Var = this.x;
            if (is1Var != null) {
                i = is1Var.getCurrentPosition();
            } else {
                i = -1;
            }
        }
        if (i >= 0) {
            tq7[] tq7VarArr = this.b;
            if (tq7VarArr[i].g != null) {
                if (i == 1 && tq7VarArr[1].D) {
                    W0(1);
                } else {
                    i1(i);
                }
            }
        }
    }

    public final int v0(int i) {
        tq7 tq7Var = this.b[i];
        sq7 sq7Var = tq7Var.g;
        int i2 = -1;
        if (sq7Var != null && sq7Var.getChildCount() != 0) {
            int round = Math.round(z0(i));
            for (int i3 = 0; i3 < tq7Var.g.getChildCount(); i3++) {
                View childAt = tq7Var.g.getChildAt(i3);
                tq7Var.g.getClass();
                int S = RecyclerView.S(childAt);
                if (S >= 0 && childAt.getBottom() > ol.M(1.0f) + round && (i2 < 0 || S < i2)) {
                    i2 = S;
                }
            }
        }
        return i2;
    }

    public final void v1(int i) {
        FrameLayout frameLayout;
        if ((i != 0 && i != 1) || (frameLayout = this.b[i].j) == null) {
            return;
        }
        frameLayout.setTranslationY(z0(i));
    }

    public final void w0(int i, s87 s87Var, ArrayList arrayList) {
        String sb;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-s87.B0(s87Var.k)));
        if (TextUtils.isEmpty(ne2.K(M0, false))) {
            sb = null;
        } else {
            String K = ne2.K(getMessagesController().M0(Long.valueOf(-s87.B0(s87Var.k))), false);
            String k = z00.k(new StringBuilder("https://"), getMessagesController().N2, "/");
            if (!TextUtils.isEmpty(K)) {
                StringBuilder p = np8.p(k, K, "/");
                p.append(s87Var.e1());
                sb = p.toString();
            } else {
                StringBuilder l = z00.l(k, "c/");
                l.append(-s87.B0(s87Var.k));
                l.append("/");
                l.append(s87Var.e1());
                sb = l.toString();
            }
        }
        yja yjaVar = new yja(getParentActivity(), arrayList, null, ne2.V(M0), sb, false, this.resourceProvider);
        yjaVar.j2 = new wp(this, i, s87Var, (byte) 10);
        showDialog(yjaVar);
    }

    public final void w1(int i) {
        tq7 tq7Var;
        int e1;
        String str;
        tq7 tq7Var2 = this.b[i];
        ArrayList arrayList = new ArrayList();
        sq7 sq7Var = tq7Var2.g;
        int i2 = 0;
        while (sq7Var != null && i2 < sq7Var.getChildCount()) {
            View childAt = sq7Var.getChildAt(i2);
            if (childAt instanceof gc4) {
                gc4 gc4Var = (gc4) childAt;
                if (gc4Var.getMessage() != null && childAt.getAlpha() >= 0.5f) {
                    s87 message = gc4Var.getMessage();
                    float y = childAt.getY() + sq7Var.getTranslationY();
                    wc4 wc4Var = (wc4) tq7Var2.d.get(d1(message.k));
                    long B0 = s87.B0(message.k);
                    Integer num = (Integer) tq7Var2.e.get(d1(message.k));
                    if (num != null) {
                        e1 = num.intValue();
                    } else {
                        e1 = message.e1();
                    }
                    int i3 = e1;
                    long j = message.k.grouped_id;
                    float height = y + childAt.getHeight();
                    float paddingTop = sq7Var.getPaddingTop();
                    tq7Var = tq7Var2;
                    float height2 = sq7Var.getHeight() - Math.max(sq7Var.getPaddingBottom(), this.P);
                    if (wc4Var == null) {
                        wc4Var = l0;
                    }
                    s87 message2 = gc4Var.getMessage();
                    if (!J0(i, message2)) {
                        str = "card";
                    } else {
                        uq7 uq7Var = (uq7) this.X.get(a1(i, message2));
                        if (gc4Var.N && gc4Var.d0 > gc4Var.e0 && (uq7Var == null || uq7Var.b < 1.0f)) {
                            str = "cut";
                        } else {
                            str = "whole";
                        }
                    }
                    xc4 a = xre.a(B0, i3, j, y, height, paddingTop, height2, new wc4(wc4Var.a, wc4Var.b, str));
                    if (a != null) {
                        arrayList.add(a);
                    }
                    i2++;
                    tq7Var2 = tq7Var;
                }
            }
            tq7Var = tq7Var2;
            i2++;
            tq7Var2 = tq7Var;
        }
        this.Z[i].a.d(arrayList);
    }

    public final int x0() {
        int i;
        ara araVar = this.simpleActionBar;
        if (araVar == null) {
            return a.getCurrentActionBarHeight();
        }
        if (araVar.getOccupyStatusBar()) {
            i = ol.m;
        } else {
            i = 0;
        }
        return this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + i;
    }

    public final void x1() {
        is1 is1Var;
        int i;
        int i2;
        float f;
        if (this.E != null && (is1Var = this.x) != null) {
            int currentPosition = is1Var.getCurrentPosition();
            float positionAnimated = this.x.getPositionAnimated();
            float f2 = currentPosition;
            float abs = Math.abs(positionAnimated - f2);
            if (positionAnimated > f2) {
                i = currentPosition + 1;
            } else {
                i = currentPosition - 1;
            }
            float S1 = ol.S1(k1(currentPosition), k1(i), abs);
            float x0 = (x0() - ol.M(9.0f)) - S1;
            float A0 = A0();
            this.E.setTranslationY(ol.S1(x0, A0, this.F));
            this.x.setTranslationY((A0 - x0) * this.F);
            float S12 = ol.S1(1.0f - (S1 / ol.M(48.0f)), 1.0f, this.F);
            this.E.setAlpha(S12);
            el3 el3Var = this.E;
            int i3 = 4;
            if (S12 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            el3Var.setVisibility(i2);
            this.E.setBlurredBackgroundVisibility(this.F);
            el3 el3Var2 = this.E;
            if (this.F > 0.0f) {
                f = ol.M(1.0f);
            } else {
                f = 0.0f;
            }
            el3Var2.setTranslationZ(f);
            float f3 = 1.0f - this.F;
            kq7 kq7Var = this.y;
            if (kq7Var != null) {
                kq7Var.setAlpha(f3);
            }
            gra graVar = this.T;
            if (graVar != null) {
                graVar.setAlpha(f3);
                gra graVar2 = this.T;
                if (f3 > 0.0f) {
                    i3 = 0;
                }
                graVar2.setVisibility(i3);
                this.simpleActionBar.setMenuPillAlpha(f3);
            }
            v1(0);
            v1(1);
        }
    }

    public final int y0(int i) {
        int i2;
        int i3 = this.H;
        if (G0()) {
            i2 = 60;
        } else {
            i2 = 0;
        }
        int M = ol.M(i2 + 72) + i3;
        if (i == 2) {
            return Math.max(M, this.P);
        }
        return M;
    }

    public final float z0(int i) {
        float k1 = k1(i);
        int x0 = x0() - ol.M(9.0f);
        return Math.max(x0(), ((ol.M(48.0f) + x0) - ol.M(4.0f)) - k1);
    }

    @Override
    public final void w() {
    }
}
