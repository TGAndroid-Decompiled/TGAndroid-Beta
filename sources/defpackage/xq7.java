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
public final class xq7 extends e implements fn6, as7, a8d {
    public static final xc4 l0 = new xc4(null, 0, null);
    public fl3 E;
    public float F;
    public ValueAnimator G;
    public int H;
    public sw8 I;
    public b61 J;
    public Boolean K;
    public nq7 L;
    public ira M;
    public boolean N;
    public boolean O;
    public int P;
    public int Q;
    public String R;
    public aq7 S;
    public hra T;
    public boolean U;
    public final vq7 V;
    public final HashMap W;
    public final HashMap X;
    public final qq7[] Y;
    public final vc4[] Z;
    public z25 a;
    public final aq7 a0;
    public final uq7[] b;
    public final gd4 b0;
    public final ArrayList c;
    public String c0;
    public final HashSet d;
    public boolean d0;
    public final HashSet e;
    public int e0;
    public boolean f;
    public final zq7[] f0;
    public l79 g0;
    public boolean h;
    public l79 h0;
    public final HashMap i0;
    public final int[] j0;
    public tb k0;
    public boolean n;
    public boolean r;
    public boolean s;
    public int w;
    public js1 x;
    public lq7 y;

    public xq7() {
        super(null);
        float f;
        this.b = new uq7[]{new uq7(), new uq7(), new uq7()};
        this.c = new ArrayList();
        this.d = new HashSet();
        this.e = new HashSet();
        this.w = mka.R0;
        this.R = "";
        boolean z = ah7.e1().getBoolean("news_expanded", false);
        this.U = z;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.V = new vq7(this, f, f);
        this.W = new HashMap();
        this.X = new HashMap();
        this.Y = new qq7[3];
        this.Z = new vc4[3];
        this.a0 = new aq7(this, (byte) 7);
        this.b0 = new gd4(new yt3((byte) 23), new qc4(wc4.i(this.currentAccount), (byte) 0));
        this.e0 = -1;
        this.f0 = new zq7[2];
        this.i0 = new HashMap();
        this.j0 = new int[]{-1, -1, -1};
    }

    public static boolean C0(uq7 uq7Var) {
        ArrayList arrayList = uq7Var.a;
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
        if (view instanceof hc4) {
            hc4 hc4Var = (hc4) view;
            if (f < 0.0f) {
                f = hc4Var.getProgress();
            }
            height = pl.W1(Math.max(0.0f, Math.min(1.0f, f)), hc4Var.W, hc4Var.a0);
        } else if (view instanceof sb4) {
            sb4 sb4Var = (sb4) view;
            if (f < 0.0f) {
                f = sb4Var.getProgress();
            }
            int i = sb4Var.S.p;
            int i2 = sb4Var.T.p;
            return (1.0f - sb4Var.g0) * pl.W1(Math.max(0.0f, Math.min(1.0f, f)), i, i2);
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

    public static String a1(int i, u87 u87Var) {
        return i + "_" + u87.B0(u87Var.k) + "_" + u87Var.f1();
    }

    public static String d1(TLRPC.Message message) {
        Object valueOf;
        StringBuilder sb = new StringBuilder();
        sb.append(u87.B0(message));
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
        pf7 pf7Var;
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
        ViewPropertyAnimator interpolator = animate.alpha(f).scaleX(1.0f).scaleY(1.0f).setDuration(220L).setInterpolator(k63.h);
        if (z) {
            pf7Var = null;
        } else {
            pf7Var = new pf7(viewGroup, (byte) 9);
        }
        interpolator.withEndAction(pf7Var).start();
    }

    public static void i0(uq7 uq7Var, List list, xc4 xc4Var) {
        HashMap hashMap = uq7Var.d;
        if (xc4Var.a != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                TLRPC.Message message = (TLRPC.Message) it.next();
                if (message != null && message.peer_id != null && !hashMap.containsKey(d1(message))) {
                    hashMap.put(d1(message), xc4Var);
                }
            }
        }
    }

    public static void q1(uq7 uq7Var) {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = uq7Var.a;
            HashSet hashSet = uq7Var.b;
            if (i < arrayList.size()) {
                if ((arrayList.get(i) instanceof u87) && (i2 = i2 + 1) > 300) {
                    int i3 = i - 1;
                    u87 u87Var = (u87) arrayList.remove(i);
                    ArrayList arrayList2 = (ArrayList) uq7Var.c.remove(u87Var);
                    if (arrayList2 != null) {
                        int size = arrayList2.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj = arrayList2.get(i4);
                            i4++;
                            u87 u87Var2 = (u87) obj;
                            if (u87Var2 != null && u87Var2.k != null) {
                                hashSet.remove(u87.B0(u87Var2.k) + ":" + u87Var2.k.id);
                            }
                        }
                    } else if (u87Var.k != null) {
                        hashSet.remove(u87.B0(u87Var.k) + ":" + u87Var.k.id);
                    }
                    i = i3;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public static void r1(uq7 uq7Var) {
        tq7 tq7Var = uq7Var.g;
        if (tq7Var != null) {
            tq7Var.g3.O(true);
        }
    }

    @Override
    public final c35 A() {
        return getBaseSimpleGlass().f();
    }

    public final int A0() {
        int i;
        bra braVar = this.simpleActionBar;
        if (braVar != null && braVar.getOccupyStatusBar()) {
            i = pl.m;
        } else {
            i = 0;
        }
        return ((a.getCurrentActionBarHeight() - pl.M(48.0f)) / 2) + i;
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
            uq7 uq7Var = this.b[i];
            if ((i == 2 || uq7Var.A) && uq7Var.a.isEmpty()) {
                if (i == 2 || !uq7Var.x) {
                    if (uq7Var.s || !uq7Var.t) {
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
        js1 js1Var;
        if (!this.N && ((js1Var = this.x) == null || js1Var.getCurrentPosition() == 0)) {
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
        js1 js1Var = this.x;
        if (js1Var != null) {
            U0(js1Var.getCurrentPosition());
        }
    }

    public final boolean H0() {
        if (!this.V.b()) {
            for (vq7 vq7Var : this.W.values()) {
                if (vq7Var.b()) {
                    return true;
                }
            }
            for (vq7 vq7Var2 : this.X.values()) {
                if (vq7Var2.b()) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    public final boolean J0(int i, u87 u87Var) {
        float f;
        vq7 vq7Var = (vq7) this.W.get(a1(i, u87Var));
        if (vq7Var != null) {
            f = vq7Var.b;
        } else {
            f = this.V.b;
        }
        if (f > 0.5f) {
            return true;
        }
        return false;
    }

    public final boolean K0(boolean z) {
        tq7 tq7Var;
        uq7 uq7Var;
        if (qf6.a0 == z) {
            boolean z2 = this.O;
            uq7[] uq7VarArr = this.b;
            if (z2) {
                uq7Var = uq7VarArr[2];
            } else {
                js1 js1Var = this.x;
                if (js1Var != null) {
                    uq7Var = uq7VarArr[js1Var.getCurrentPosition()];
                } else {
                    tq7Var = null;
                    if (!op8.A(tq7Var) && tq7Var.o3) {
                        return true;
                    }
                }
            }
            tq7Var = uq7Var.g;
            return !op8.A(tq7Var) ? false : false;
        }
        return false;
    }

    public final void L0(int r19, defpackage.uq7 r20, android.content.Context r21, java.util.ArrayList r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xq7.L0(int, uq7, android.content.Context, java.util.ArrayList):void");
    }

    public final void M0(int i, uq7 uq7Var, cec cecVar, View view, Float f, Float f2) {
        hc4 hc4Var;
        String str;
        zc4 zc4Var;
        int i2;
        int i3 = 0;
        if (view instanceof sb4) {
            sb4 sb4Var = (sb4) view;
            float floatValue = f.floatValue();
            float floatValue2 = f2.floatValue();
            float f3 = sb4Var.Q;
            pb4 pb4Var = sb4Var.S;
            float f4 = pb4Var.i;
            pb4 pb4Var2 = sb4Var.T;
            float T1 = pl.T1(f4, pb4Var2.i, f3);
            float T12 = pl.T1(pb4Var.j, pb4Var2.j, f3);
            RectF rectF = sb4Var.y;
            rectF.set(T1 - pl.M(8.0f), T12 - pl.M(16.0f), T1 + sb4Var.b0 + pl.M(8.0f), T12 + pl.M(16.0f));
            if (rectF.contains(floatValue, floatValue2)) {
                i3 = 1;
            } else if (f3 > 0.5f && sb4Var.K.b != 4) {
                sb4Var.c(rectF, f3);
                if (!rectF.contains(floatValue, floatValue2) && (!sb4Var.a() || sb4Var.K.b != 3 || !sb4Var.h0.contains(floatValue, floatValue2))) {
                    int i4 = 0;
                    while (true) {
                        RectF[] rectFArr = pb4Var2.e;
                        if (i4 >= rectFArr.length) {
                            break;
                        }
                        sb4.l(f3, rectF, pb4Var.e[i4], rectFArr[i4]);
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
                o1(sb4Var);
                return;
            } else if (i3 == 1) {
                sh5.U0(getParentActivity(), this, this.resourceProvider, null);
                return;
            } else {
                yq7 ad = sb4Var.getAd();
                if (ad != null) {
                    X0(ad);
                    return;
                }
                return;
            }
        }
        Object obj = cecVar.H;
        int i5 = -1;
        if (obj instanceof u87) {
            u87 u87Var = (u87) obj;
            if (view instanceof hc4) {
                hc4Var = (hc4) view;
            } else {
                hc4Var = null;
            }
            if (hc4Var != null) {
                float floatValue3 = f.floatValue();
                float floatValue4 = f2.floatValue();
                ac4 ac4Var = hc4Var.E;
                if (hc4Var.T >= 1.0f && ac4Var.getVisibility() == 0 && floatValue4 >= ac4Var.getTop() && floatValue4 <= ac4Var.getBottom()) {
                    float scrollX = (floatValue3 + ac4Var.getScrollX()) - hc4.j();
                    int i6 = 0;
                    while (true) {
                        int[] iArr = hc4Var.h0;
                        if (i6 >= iArr.length) {
                            break;
                        }
                        if (scrollX >= iArr[i6] && scrollX <= i2 + hc4Var.i0[i6]) {
                            i5 = i6;
                            break;
                        }
                        i6++;
                    }
                }
            }
            if (i5 >= 0) {
                ArrayList arrayList = new ArrayList(hc4Var.getMedia());
                if (i5 < arrayList.size() && getParentActivity() != null) {
                    String f5 = wc4.f((u87) arrayList.get(i5));
                    u87 message = hc4Var.getMessage();
                    if (f5 != null) {
                        zc4Var = t0(i, message, "open_media", f5);
                    } else {
                        zc4Var = null;
                    }
                    PhotoViewer.r0().T1(null, this, null);
                    if (PhotoViewer.r0().n1(arrayList, i5, u87.B0(((u87) arrayList.get(0)).k), 0L, 0L, new kq7(this, i, message)) && zc4Var != null) {
                        j0(zc4Var, true, null);
                        return;
                    }
                    return;
                }
                return;
            } else if (hc4Var != null && hc4Var.T > 0.5f && hc4Var.N && hc4Var.d0 > hc4Var.e0 && hc4Var.U < 1.0f) {
                String a1 = a1(i, u87Var);
                HashMap hashMap = this.X;
                vq7 vq7Var = (vq7) hashMap.get(a1);
                if (vq7Var == null || vq7Var.b < 1.0f) {
                    e1(t0(i, u87Var, "expand", null));
                }
                if (vq7Var == null) {
                    vq7Var = new vq7(this, 0.0f, 0.0f);
                    hashMap.put(a1, vq7Var);
                }
                vq7Var.a(1.0f);
                return;
            } else {
                Bundle bundle = new Bundle();
                long B0 = u87.B0(u87Var.k);
                if (B0 < 0) {
                    str = "chat_id";
                } else {
                    str = "user_id";
                }
                bundle.putLong(str, Math.abs(B0));
                bundle.putInt("message_id", u87Var.f1());
                bundle.putBoolean("from_news", true);
                bundle.putBoolean("for_news", true);
                if (getMessagesController().C(bundle, this, null, null)) {
                    cw1 cw1Var = new cw1(bundle);
                    cw1Var.vb = u87Var;
                    this.b0.b();
                    c1(cw1Var, i, u87Var);
                    presentFragment(cw1Var);
                    return;
                }
                return;
            }
        }
        int i7 = cecVar.d;
        if (i7 == -1) {
            S0(i, uq7Var.y);
        } else if (i7 == -2) {
            R0();
        }
    }

    public final java.lang.Boolean N0(final int r24, defpackage.cec r25, android.view.View r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xq7.N0(int, cec, android.view.View):java.lang.Boolean");
    }

    public final void O0() {
        sh5.U0(getParentActivity(), this, this.resourceProvider, null);
    }

    public final void P0(dy5 dy5Var, yq7 yq7Var) {
        dy5Var.v();
        if (getParentActivity() != null) {
            int i = this.currentAccount;
            Activity parentActivity = getParentActivity();
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = yq7Var.b;
            c41 b0 = c41.b0(this);
            stb stbVar = this.resourceProvider;
            aq7 aq7Var = new aq7(this, (byte) 6);
            iq7 iq7Var = new iq7(this, yq7Var, (byte) 3);
            int i2 = yg9.r1;
            if (parentActivity == null) {
                return;
            }
            TLRPC.TL_messages_reportSponsoredMessage tL_messages_reportSponsoredMessage = new TLRPC.TL_messages_reportSponsoredMessage();
            byte[] bArr = tL_sponsoredMessage.random_id;
            tL_messages_reportSponsoredMessage.random_id = bArr;
            tL_messages_reportSponsoredMessage.option = new byte[0];
            ConnectionsManager.getInstance(i).sendRequest(tL_messages_reportSponsoredMessage, new b55(parentActivity, stbVar, 0L, bArr, iq7Var, b0, aq7Var, i));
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
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(new TL_feed.TL_feed_getInterestCategories(), new dq7(this, (byte) 0)), this.classGuid);
        }
    }

    @Override
    public final View S() {
        return this.fragmentView;
    }

    public final void S0(int i, boolean z) {
        TL_feed.TL_feed_getForYou tL_feed_getForYou;
        TL_feed.FeedPosition feedPosition;
        mq7 mq7Var;
        uq7 uq7Var = this.b[i];
        if (!this.h) {
            if (uq7Var.s) {
                uq7Var.w |= z;
            } else if (z || !uq7Var.u) {
                if (i == 2) {
                    if (!TextUtils.isEmpty(this.R)) {
                        if (!z && (this.S != null || !uq7Var.t)) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                String str = this.R;
                uq7Var.x = z;
                uq7Var.y = z;
                if (z) {
                    uq7Var.f.clear();
                    uq7Var.D = false;
                    if (i == 0 || i == 1) {
                        uq7Var.E = System.currentTimeMillis();
                        u1(i, true);
                    }
                } else if (!uq7Var.t && (i == 0 || i == 1)) {
                    uq7Var.E = System.currentTimeMillis();
                }
                if (z && (mq7Var = uq7Var.i) != null) {
                    mq7Var.setRefreshing(true);
                }
                uq7Var.s = true;
                uq7Var.v = false;
                r1(uq7Var);
                if (z) {
                    f1(i);
                }
                if (i != 0 && i != 2) {
                    TL_feed.TL_feed_getFeed tL_feed_getFeed = new TL_feed.TL_feed_getFeed();
                    tL_feed_getFeed.limit = 30;
                    if (z) {
                        feedPosition = null;
                    } else {
                        feedPosition = uq7Var.F;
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
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_getForYou, new ve7(this, uq7Var, i, str, z)), this.classGuid);
            }
        }
    }

    public final void T0(uq7 uq7Var) {
        tq7 tq7Var;
        int i;
        int i2;
        if (!this.h && (tq7Var = uq7Var.g) != null) {
            int K0 = tq7Var.f3.K0();
            int M0 = uq7Var.g.f3.M0();
            if (K0 >= 0) {
                TLRPC.Message message = null;
                while (K0 <= M0) {
                    cec G = uq7Var.g.g3.G(K0);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof u87) {
                            TLRPC.Message message2 = ((u87) obj).k;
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
                    if (I0(feedPosition, uq7Var.G)) {
                        uq7Var.G = feedPosition;
                        pj7 messagesStorage = getMessagesStorage();
                        messagesStorage.a.b(new vh7(messagesStorage, uq7Var.F, uq7Var.G, (byte) 5));
                        u1(1, true);
                        eq7 eq7Var = uq7Var.H;
                        if (eq7Var != null) {
                            pl.r(eq7Var);
                        }
                        eq7 eq7Var2 = new eq7(this, uq7Var, (byte) 1);
                        uq7Var.H = eq7Var2;
                        pl.f3(eq7Var2, 500L);
                    }
                }
            }
        }
    }

    public final void U0(int i) {
        TL_feed.TL_feed_getFeed tL_feed_getFeed;
        if (!this.h) {
            if (i == 0 || i == 1) {
                uq7[] uq7VarArr = this.b;
                uq7 uq7Var = uq7VarArr[i];
                if (!uq7Var.A) {
                    uq7Var.C = true;
                    return;
                }
                ArrayList arrayList = uq7Var.a;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    if (obj instanceof u87) {
                        if (!uq7Var.s && !uq7Var.B) {
                            long currentTimeMillis = System.currentTimeMillis();
                            if (i == 0) {
                                long j = uq7Var.E;
                                if (j != 0 && currentTimeMillis >= j && currentTimeMillis - j < 600000) {
                                    uq7Var.C = false;
                                    return;
                                }
                            }
                            uq7Var.C = false;
                            uq7Var.E = currentTimeMillis;
                            if (!this.h) {
                                if (i == 0 || i == 1) {
                                    uq7 uq7Var2 = uq7VarArr[i];
                                    if (!uq7Var2.B && !uq7Var2.s) {
                                        uq7Var2.B = true;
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
                                        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_getFeed, new mf7(this, uq7Var2, i)), this.classGuid);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        uq7Var.C = false;
                        return;
                    }
                }
                uq7Var.C = false;
                uq7Var.E = System.currentTimeMillis();
            }
        }
    }

    public final void V0() {
        View m;
        float D0;
        int i = 0;
        while (true) {
            uq7[] uq7VarArr = this.b;
            if (i < uq7VarArr.length) {
                tq7 tq7Var = uq7VarArr[i].g;
                if (tq7Var != null) {
                    for (int i2 = 0; i2 < tq7Var.getChildCount(); i2++) {
                        View childAt = tq7Var.getChildAt(i2);
                        if (childAt instanceof hc4) {
                            ((hc4) childAt).u();
                        } else if (childAt instanceof sb4) {
                            ((sb4) childAt).p();
                        }
                    }
                    qq7 qq7Var = this.Y[i];
                    tq7 tq7Var2 = uq7VarArr[i].g;
                    if (qq7Var != null && tq7Var2 != null && (m = tq7Var2.f3.m(qq7Var.e)) != null) {
                        if (!qq7Var.d) {
                            qq7Var.b = Math.round(D0) - ((qq7Var.f + qq7Var.g) - (D0(m, this.V.b) / 2.0f));
                            qq7Var.d = true;
                        }
                        float D02 = ((qq7Var.f + qq7Var.g) - (D0(m, -1.0f) / 2.0f)) + qq7Var.b;
                        qq7Var.a = D02;
                        qq7Var.c = true;
                        tq7Var2.f3.g1(qq7Var.e, Math.round(D02));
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
        uq7 uq7Var = this.b[i];
        if (i == 1 && uq7Var.D) {
            uq7Var.D = false;
            u1(1, true);
            S0(1, true);
            return;
        }
        uq7Var.f.clear();
        u1(i, true);
        i1(i);
    }

    @Override
    public final boolean X(MotionEvent motionEvent, boolean z) {
        if (!K0(z)) {
            if (!this.O) {
                js1 js1Var = this.x;
                if (js1Var != null && this.simpleActionBar != null && !js1Var.q()) {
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

    public final void X0(yq7 yq7Var) {
        zq7 zq7Var;
        if (!TextUtils.isEmpty(yq7Var.f) && getParentActivity() != null) {
            zq7[] zq7VarArr = this.f0;
            int length = zq7VarArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    zq7Var = zq7VarArr[i];
                    if (zq7Var != null && (zq7Var.d.contains(yq7Var) || zq7Var.c.contains(yq7Var))) {
                        break;
                    }
                    i++;
                } else {
                    zq7Var = null;
                    break;
                }
            }
            if (zq7Var != null) {
                TLRPC.TL_messages_clickSponsoredMessage tL_messages_clickSponsoredMessage = new TLRPC.TL_messages_clickSponsoredMessage();
                tL_messages_clickSponsoredMessage.random_id = yq7Var.b.random_id;
                tL_messages_clickSponsoredMessage.media = false;
                ConnectionsManager.getInstance(zq7Var.a).sendRequest(tL_messages_clickSponsoredMessage, null);
            }
            l11.t(getParentActivity(), Uri.parse(yq7Var.f), true, false, false, null, null, false, getMessagesController().n4.K2.f, false, false);
        }
    }

    public final void Z0(int i) {
        tq7 tq7Var;
        int height;
        Iterator it;
        float size;
        yq7 yq7Var;
        int i2;
        yq7 yq7Var2;
        int indexOf;
        int i3;
        int i4;
        View view;
        Integer num;
        float f;
        zq7 f0 = f0(i);
        uq7 uq7Var = this.b[i];
        if (f0 != null) {
            ArrayList arrayList = f0.d;
            ArrayList arrayList2 = f0.c;
            if (!this.h) {
                tq7 tq7Var2 = uq7Var.g;
                HashMap hashMap = uq7Var.I;
                if (tq7Var2 != null && uq7Var.t) {
                    if ((!uq7Var.s || !uq7Var.x) && !uq7Var.v && !H0() && (height = (tq7Var = uq7Var.g).getHeight()) > 0) {
                        HashMap hashMap2 = new HashMap();
                        for (int i5 = 0; i5 < tq7Var.getChildCount(); i5++) {
                            View childAt = tq7Var.getChildAt(i5);
                            if (childAt instanceof hc4) {
                                hc4 hc4Var = (hc4) childAt;
                                if (hc4Var.getMessage() != null) {
                                    String d1 = d1(hc4Var.getMessage().k);
                                    hashMap2.put(d1, childAt);
                                    hashMap.put(d1, Integer.valueOf(childAt.getHeight()));
                                }
                            }
                        }
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = uq7Var.a;
                        int size2 = arrayList4.size();
                        int i6 = 0;
                        while (i6 < size2) {
                            Object obj = arrayList4.get(i6);
                            i6++;
                            if (obj instanceof u87) {
                                arrayList3.add(d1(((u87) obj).k));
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
                                yq7Var = null;
                                if (arrayList2.isEmpty()) {
                                    break;
                                }
                                if (arrayList.isEmpty()) {
                                    yq7Var2 = null;
                                } else {
                                    yq7Var2 = (yq7) a10.g(i7, arrayList);
                                }
                                if (yq7Var2 == null) {
                                    indexOf = -1;
                                } else {
                                    indexOf = arrayList3.indexOf(yq7Var2.i);
                                }
                                if (yq7Var2 != null) {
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
                                int size4 = (yq7Var2 != null && uq7Var.u) ? arrayList3.size() - 1 : arrayList3.size();
                                int i11 = indexOf + 1;
                                float f3 = 0.0f;
                                while (i11 < size4) {
                                    View view2 = (View) hashMap2.get(arrayList3.get(i11));
                                    if (view2 == null && i11 > i8) {
                                        i4 = i2;
                                    } else {
                                        i4 = 0;
                                    }
                                    if (i4 != 0 && yq7Var2 != null) {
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
                                    if (i11 >= i10 && (yq7Var2 == null || f3 >= (height << 1))) {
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
                                if (i11 < 0 && yq7Var2 == null && uq7Var.u) {
                                    i11 = Math.min(i10, arrayList3.size() - 1);
                                }
                                if (i11 < 0) {
                                    break;
                                }
                                yq7 yq7Var3 = (yq7) arrayList2.remove(0);
                                yq7Var3.i = (String) arrayList3.get(i11);
                                arrayList.add(yq7Var3);
                                i7 = i2;
                                i9 = i7;
                            }
                            i2 = i7;
                            if (i9 != 0) {
                                r1(uq7Var);
                            }
                            if (!arrayList.isEmpty()) {
                                yq7Var = (yq7) a10.g(i2, arrayList);
                            }
                            yq7 yq7Var4 = yq7Var;
                            if (arrayList2.isEmpty()) {
                                if (yq7Var4 == null || (arrayList3.indexOf(yq7Var4.i) <= i8 && !uq7Var.u)) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xq7.b1(int):void");
    }

    public final void c1(cw1 cw1Var, int i, u87 u87Var) {
        zc4 t0 = t0(i, u87Var, "open_post", null);
        xc4 xc4Var = t0.f;
        if (xc4Var != null) {
            cw1Var.Cb = new sz0(xc4Var, new int[]{t0.d}, u87Var.k.grouped_id, SystemClock.elapsedRealtime());
        }
        cw1Var.Db = t0;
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
        this.simpleActionBar.setActionBarMenuOnItemClick(new zv5(this, (byte) 11));
        hra C = this.simpleActionBar.C();
        this.T = C;
        if (this.U) {
            i = 2131232456;
        } else {
            i = 2131232457;
        }
        this.M = C.a(1, i);
        t1(false);
        FrameLayout b66Var = new b66((byte) 5, context, this);
        yp7 yp7Var = new yp7(this);
        WeakHashMap weakHashMap = knc.a;
        cnc.i(b66Var, yp7Var);
        int i2 = wtb.d6;
        uub.h(i2, getResourceProvider(), b66Var);
        this.fragmentView = b66Var;
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            launchActivity.g1.d.add(this);
        }
        js1 js1Var = new js1((byte) 4, context, this);
        this.x = js1Var;
        js1Var.setAllowDisallowInterceptTouch(false);
        this.x.setAdapter(new zn0((byte) 3, context, this));
        b66Var.addView(this.x, sye.e(-1, -1, 119));
        uq7[] uq7VarArr = this.b;
        uq7VarArr[2].g = r0(context, 2);
        uq7VarArr[2].g.setAlpha(0.0f);
        uq7VarArr[2].g.setVisibility(8);
        b66Var.addView(uq7VarArr[2].g, sye.c(-1.0f, -1));
        dh0 baseSimpleGlass = getBaseSimpleGlass();
        js1 js1Var2 = this.x;
        bra braVar = this.simpleActionBar;
        stb stbVar = this.resourceProvider;
        baseSimpleGlass.m = b66Var;
        baseSimpleGlass.n = js1Var2;
        baseSimpleGlass.a.c(js1Var2);
        baseSimpleGlass.l(b66Var, braVar, stbVar);
        this.simpleActionBar.setButtonsGlassColorProvider(h0e.n(this.resourceProvider));
        getBaseSimpleGlass().o = new ch0(this, b66Var, (byte) 7);
        getBaseSimpleGlass().n = null;
        nq7 nq7Var = new nq7(this, context);
        this.L = nq7Var;
        nq7Var.setImportantForAccessibility(2);
        b66Var.addView(this.L, b66Var.indexOfChild(this.simpleActionBar), sye.e(-1, 0, 48));
        fl3 fl3Var = new fl3(context, this.resourceProvider, (byte) 1);
        fl3Var.setPadding(pl.M(4.0f), pl.M(4.0f), pl.M(4.0f), pl.M(4.0f));
        fl3Var.setPivotX(0.0f);
        fl3Var.setPivotY(0.0f);
        String M0 = qf6.M0(2131745548, null);
        l7 l7Var = fl3Var.r;
        l7Var.setHint(M0);
        l7Var.setContentDescription(qf6.M0(2131745548, null));
        hm0 c = getBaseSimpleGlass().c.c(fl3Var, null, false);
        c.q(h0e.n(this.resourceProvider));
        fl3Var.setupBlurredBackground(c);
        fl3Var.setBlurredBackgroundVisibility(0.0f);
        l7Var.setOnFocusChangeListener(new st0(this, (byte) 15));
        fl3Var.setCloseButtonOnClickListener(new aq7(this, (byte) 0));
        fl3Var.setCloseButtonHideDuration(80L);
        l7Var.addTextChangedListener(new ql6(this, (byte) 3));
        this.E = fl3Var;
        b66Var.addView(fl3Var, b66Var.indexOfChild(this.L), sye.d(-1, 48.0f, 48, 7.0f, 0.0f, 7.0f, 0.0f));
        this.simpleActionBar.setBackground(null);
        ?? aj4Var = new aj4(context, this.resourceProvider);
        hm0 c2 = getBaseSimpleGlass().c.c(aj4Var, null, false);
        c2.q(h0e.r(this.resourceProvider));
        c2.s(pl.M(18.0f));
        c2.r(pl.M(6.666f));
        aj4Var.setBlurredBackground(c2);
        aj4Var.setPadding(0, pl.M(7.0f), 0, pl.M(7.0f));
        aj4Var.setDelegate(new gj4(this, (byte) 19));
        aj4Var.a(0, 0, qf6.M0(2131747981, null));
        aj4Var.a(1, 1, qf6.M0(2131754355, null));
        aj4Var.G.setItemAnimator(null);
        aj4Var.J.f();
        aj4Var.j(1.0f, 0);
        this.y = aj4Var;
        this.simpleActionBar.addView((View) aj4Var, sye.e(-2, -2, 1));
        z25 z25Var = new z25();
        this.a = z25Var;
        z25Var.a(getThemedColor(i2));
        jm0 jm0Var = new jm0(z25Var, z25Var, z25Var);
        sw8 sw8Var = new sw8(context);
        this.I = sw8Var;
        hm0 c3 = jm0Var.c(sw8Var, new am0(i2, this.resourceProvider), false);
        c3.r(pl.M(8.0f));
        c3.s(pl.M(22.0f));
        this.I.setBackground(c3);
        d5f.b(this.I, 0.02f, 1.2f);
        b61 b61Var = new b61(this.resourceProvider, context, true);
        this.J = b61Var;
        b61Var.setUseWrapContent(true);
        this.J.setPadding(pl.M(16.0f), 0, pl.M(16.0f), 0);
        this.J.setRoundRadius(19);
        this.J.i(qf6.M0(2131747970, null), false, true);
        this.J.setShowZero(true);
        this.J.setStateListAnimator(null);
        this.I.addView(this.J, sye.e(-2, -1, 17));
        this.I.setOnClickListener(new zp7(this, (byte) 0));
        b66Var.addView(this.I, sye.e(-2, 60, 81));
        this.K = null;
        s1(false);
        R0();
        setBulletinDelegate(new ty(this, (byte) 13));
        return b66Var;
    }

    @Override
    public final void didReceivedNotification(int r12, int r13, java.lang.Object... r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xq7.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e1(zc4 zc4Var) {
        this.b0.b();
        String i = wc4.i(this.currentAccount);
        if (i != null) {
            wc4.e.postRunnable(new pc4(i, zc4Var, (byte) 0));
        }
    }

    public final zq7 f0(int i) {
        boolean z;
        if (i >= 0) {
            zq7[] zq7VarArr = this.f0;
            if (i < zq7VarArr.length) {
                if (zq7VarArr[i] == null) {
                    int i2 = this.currentAccount;
                    if (i == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    zq7VarArr[i] = new zq7(i2, z);
                }
                return zq7VarArr[i];
            }
            return null;
        }
        return null;
    }

    public final void f1(int i) {
        zq7 f0 = f0(i);
        if (f0 != null && !this.h) {
            int i2 = this.classGuid;
            bq7 bq7Var = new bq7(this, i, (byte) 0);
            if (!f0.g && !f0.h && f0.c.isEmpty()) {
                f0.g = true;
                TL_feed.TL_feed_getSponsoredMessages tL_feed_getSponsoredMessages = new TL_feed.TL_feed_getSponsoredMessages();
                tL_feed_getSponsoredMessages.for_you = f0.b;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(f0.a);
                int sendRequestTyped = connectionsManager.sendRequestTyped(tL_feed_getSponsoredMessages, new qc((byte) 0), new ne7(f0, bq7Var, (byte) 3));
                if (i2 != 0) {
                    connectionsManager.bindRequestToGuid(sendRequestTyped, i2);
                }
            }
        }
    }

    public final boolean g0(uq7 uq7Var, TLRPC.Message message, int i) {
        int i2 = 0;
        if (message != null && !(message instanceof TLRPC.TL_messageEmpty) && message.peer_id != null) {
            String str = u87.B0(message) + ":" + message.id;
            HashSet hashSet = uq7Var.b;
            ArrayList arrayList = uq7Var.a;
            if (hashSet.add(str)) {
                u87 u87Var = new u87(this.currentAccount, message, false, false);
                if (uq7Var == this.b[2]) {
                    u87Var.L5(this.R, true);
                }
                HashMap hashMap = uq7Var.e;
                String d1 = d1(message);
                int i3 = message.id;
                Integer num = (Integer) hashMap.get(d1);
                if (num == null || i3 < num.intValue()) {
                    hashMap.put(d1, Integer.valueOf(i3));
                }
                if (message.grouped_id != 0) {
                    long B0 = u87.B0(u87Var.k);
                    long j = u87Var.k.grouped_id;
                    while (true) {
                        IdentityHashMap identityHashMap = uq7Var.c;
                        if (i2 >= arrayList.size()) {
                            break;
                        }
                        Object obj = arrayList.get(i2);
                        if (obj instanceof u87) {
                            u87 u87Var2 = (u87) obj;
                            TLRPC.Message message2 = u87Var2.k;
                            if (message2.grouped_id == j && u87.B0(message2) == B0) {
                                ArrayList arrayList2 = (ArrayList) identityHashMap.get(u87Var2);
                                if (arrayList2 == null) {
                                    arrayList2 = en4.t(u87Var2);
                                }
                                arrayList2.add(u87Var);
                                Collections.sort(arrayList2, new ed6((byte) 29));
                                if (TextUtils.isEmpty(u87Var2.k.message) && !TextUtils.isEmpty(u87Var.k.message)) {
                                    identityHashMap.remove(u87Var2);
                                    arrayList.set(i2, u87Var);
                                } else {
                                    u87Var = u87Var2;
                                }
                                identityHashMap.put(u87Var, arrayList2);
                                return true;
                            }
                        }
                        i2++;
                    }
                }
                if (i < 0) {
                    arrayList.add(u87Var);
                    return true;
                }
                arrayList.add(i, u87Var);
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
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_feed_setInterestCategories, new rp7(this, tL_feed_setInterestCategories, (byte) 1)), this.classGuid);
            }
        }
    }

    public final void h1(int i) {
        TLRPC.Message message;
        if (i != 0 && i != 1) {
            return;
        }
        uq7 uq7Var = this.b[i];
        pj7 messagesStorage = getMessagesStorage();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = uq7Var.a;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            if (obj instanceof u87) {
                i2++;
                if (i2 > 300) {
                    break;
                }
                u87 u87Var = (u87) obj;
                ArrayList arrayList3 = (ArrayList) uq7Var.c.get(u87Var);
                if (arrayList3 != null && !arrayList3.isEmpty()) {
                    int size2 = arrayList3.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj2 = arrayList3.get(i4);
                        i4++;
                        u87 u87Var2 = (u87) obj2;
                        if (u87Var2 != null && (message = u87Var2.k) != null) {
                            arrayList.add(message);
                        }
                    }
                } else {
                    TLRPC.Message message2 = u87Var.k;
                    if (message2 != null) {
                        arrayList.add(message2);
                    }
                }
            }
        }
        TL_feed.FeedPosition feedPosition = uq7Var.F;
        TL_feed.FeedPosition feedPosition2 = uq7Var.G;
        messagesStorage.getClass();
        messagesStorage.a.b(new ob7(messagesStorage, i, new ArrayList(arrayList), feedPosition, feedPosition2, (byte) 23));
    }

    public final void i1(int i) {
        uq7 uq7Var;
        tq7 tq7Var;
        if (i >= 0) {
            uq7[] uq7VarArr = this.b;
            if (i < uq7VarArr.length && (tq7Var = (uq7Var = uq7VarArr[i]).g) != null) {
                if (tq7Var.f3.K0() < 2) {
                    uq7Var.g.C0(0);
                    return;
                }
                this.Y[i] = null;
                e07 e07Var = uq7Var.h;
                if (e07Var == null) {
                    tq7 tq7Var2 = uq7Var.g;
                    e07Var = new e07(tq7Var2, tq7Var2.f3);
                    uq7Var.h = e07Var;
                    e07Var.n = new yp7(this);
                    e07Var.r = new ey3(this, (byte) 1);
                }
                e07Var.o(1);
                uq7Var.h.n(0, 0, false, false);
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final c35 j() {
        return getBaseSimpleGlass().e();
    }

    public final void j0(zc4 zc4Var, boolean z, String str) {
        boolean z2;
        if (PhotoViewer.C0() && PhotoViewer.r0().V0()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.b0.a(zc4Var, z, z2);
        wc4.c(this.currentAccount, zc4Var, str);
    }

    public final void j1(String str) {
        boolean z;
        if (!str.equals(this.R)) {
            this.R = str;
            uq7[] uq7VarArr = this.b;
            uq7 uq7Var = uq7VarArr[2];
            aq7 aq7Var = this.S;
            if (aq7Var != null) {
                pl.r(aq7Var);
            }
            this.S = null;
            uq7Var.a.clear();
            uq7Var.b.clear();
            uq7Var.c.clear();
            uq7Var.d.clear();
            l0(2);
            uq7Var.e.clear();
            uq7Var.p = null;
            uq7Var.t = false;
            uq7Var.v = false;
            uq7Var.u = false;
            uq7Var.w = false;
            r1(uq7Var);
            if (this.N && !TextUtils.isEmpty(this.R)) {
                z = true;
            } else {
                z = false;
            }
            if (this.O != z) {
                this.O = z;
                tq7 tq7Var = uq7VarArr[2].g;
                h0(this.x, !z);
                h0(tq7Var, z);
                if (z) {
                    tq7Var.z0(0);
                }
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(240L);
                duration.addUpdateListener(new cq7(this, (byte) 1));
                duration.start();
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            aq7 aq7Var2 = new aq7(this, (byte) 1);
            this.S = aq7Var2;
            pl.f3(aq7Var2, 500L);
        }
    }

    public final void k0(ArrayList arrayList, ArrayList arrayList2) {
        getMessagesController().k4(arrayList, false);
        getMessagesController().d4(arrayList2, false);
        getMessagesStorage().o1(arrayList, arrayList2, true, true);
    }

    public final float k1(int i) {
        tq7 tq7Var;
        View m;
        int M = pl.M(48.0f);
        if (i < 0 || i >= 2 || (tq7Var = this.b[i].g) == null || tq7Var.getChildCount() == 0) {
            return 0.0f;
        }
        if (tq7Var.f3.K0() > 0 || (m = tq7Var.f3.m(0)) == null || (tq7Var.W1 && m.getTranslationY() == 0.0f)) {
            return M;
        }
        return Math.max(0.0f, Math.min(M, tq7Var.getPaddingTop() - m.getY()));
    }

    public final void l0(int i) {
        this.j0[i] = -1;
        uq7 uq7Var = this.b[i];
        Iterator it = this.i0.entrySet().iterator();
        while (it.hasNext()) {
            wq7 wq7Var = (wq7) ((Map.Entry) it.next()).getValue();
            if (wq7Var.c == i) {
                ArrayList arrayList = uq7Var.a;
                u87 u87Var = wq7Var.a;
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList.size()) {
                        if (arrayList.get(i2) == u87Var) {
                            break;
                        }
                        i2++;
                    } else {
                        i2 = -1;
                        break;
                    }
                }
                if (i2 < 0) {
                    getFileLoader().f(wq7Var.b);
                    it.remove();
                }
            }
        }
    }

    public final void l1(int i, u87 u87Var, boolean z) {
        String str;
        if (z) {
            str = "feed.likePost";
        } else {
            str = "feed.dislikePost";
        }
        e1(t0(i, u87Var, str, null));
        if (z) {
            zt2.v(null, 2131747979, c41.b0(this), 2131624109, 36);
            return;
        }
        pl.f3(new vh7(this, this.b[i], u87Var, (byte) 11), 420L);
        zt2.v(null, 2131747972, c41.b0(this), 2131624108, 36);
    }

    public final void m0() {
        uq7[] uq7VarArr;
        int i = this.w;
        int i2 = mka.R0;
        if (i != i2) {
            this.w = i2;
            for (uq7 uq7Var : this.b) {
                tq7 tq7Var = uq7Var.g;
                if (tq7Var != null) {
                    tq7Var.getRecycledViewPool().a();
                    for (int i3 = 0; i3 < uq7Var.g.getChildCount(); i3++) {
                        View childAt = uq7Var.g.getChildAt(i3);
                        if (childAt instanceof hc4) {
                            hc4 hc4Var = (hc4) childAt;
                            if (hc4Var.g0 != mka.R0) {
                                u87 u87Var = hc4Var.K;
                                if (u87Var != null) {
                                    hc4Var.r(u87Var, hc4Var.L);
                                } else {
                                    hc4Var.a();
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
                if (eVar instanceof gn6) {
                    ((gn6) eVar).F.a(z, true);
                }
            }
        }
    }

    public final void n0() {
        fl3 fl3Var = this.E;
        if (fl3Var != null && this.N) {
            fl3Var.post(new pf7(fl3Var, (byte) 11));
            this.E.r.getText().clear();
            pl.v1(this.E.r);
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
        ofFloat.addUpdateListener(new cq7(this, (byte) 0));
        this.G.setDuration(350L);
        this.G.setInterpolator(k63.h);
        this.G.start();
        u1(0, true);
        u1(1, true);
        s1(true);
    }

    public final void o0(String str) {
        if (pl.g(str)) {
            c41.b0(this).i(qf6.M0(2131743830, null)).j();
        }
    }

    public final void o1(sb4 sb4Var) {
        int i;
        boolean z;
        final yq7 ad = sb4Var.getAd();
        if (ad != null) {
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = ad.b;
            String str = ad.f;
            if (this.fragmentView != null) {
                final dy5 L = dy5.L(this, sb4Var);
                dy5 M = L.M();
                a8 a8Var = null;
                M.b(2131232065, qf6.M0(2131753741, null), new jo1(L, (byte) 0), false);
                M.k();
                if (!TextUtils.isEmpty(str)) {
                    String str2 = "";
                    if (str != null) {
                        try {
                            Uri parse = Uri.parse(str);
                            if (parse.getHost() != null) {
                                str = l11.x(parse, null, null, l11.a(parse.getHost()), null);
                            }
                        } catch (Exception unused) {
                        }
                        str2 = str.replaceFirst("(?i)^https?://", "");
                    }
                    M.b(2131232212, str2, new Runnable(this) {
                        public final xq7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r4;
                            yq7 yq7Var = ad;
                            dy5 dy5Var = L;
                            xq7 xq7Var = this.b;
                            switch (b) {
                                case 0:
                                    dy5Var.v();
                                    xq7Var.X0(yq7Var);
                                    return;
                                default:
                                    xq7Var.P0(dy5Var, yq7Var);
                                    return;
                            }
                        }
                    }, false);
                    View C = M.C();
                    if (C instanceof a8) {
                        a8 a8Var2 = (a8) C;
                        a8Var2.setMultiline(false);
                        om textView = a8Var2.getTextView();
                        textView.setMaxWidth(pl.M(260.0f));
                        textView.setEllipsize(TextUtils.TruncateAt.END);
                    }
                    if (C != null) {
                        C.setOnLongClickListener(new v0(this, ad, (byte) 3));
                    }
                }
                String str3 = ad.g;
                if (str3 != null) {
                    M.b(2131232096, str3, new iq7(this, ad, (byte) 0), false);
                }
                String str4 = ad.h;
                if (str4 != null) {
                    M.b(2131232193, str4, new iq7(this, ad, (byte) 1), false);
                }
                L.b(2131232096, qf6.M0(2131744888, null), new a20(L, M, (byte) 6), false);
                L.k();
                L.b(2131232111, qf6.M0(2131751724, null), new iq7(this, ad, (byte) 2), false);
                L.b(2131232193, qf6.M0(2131754939, null), new aq7(this, (byte) 3), false);
                if (tL_sponsoredMessage.can_report) {
                    L.b(2131232076, qf6.M0(2131745942, null), new Runnable(this) {
                        public final xq7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r4;
                            yq7 yq7Var = ad;
                            dy5 dy5Var = L;
                            xq7 xq7Var = this.b;
                            switch (b) {
                                case 0:
                                    dy5Var.v();
                                    xq7Var.X0(yq7Var);
                                    return;
                                default:
                                    xq7Var.P0(dy5Var, yq7Var);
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
                int M2 = pl.M(48.0f);
                if (tL_sponsoredMessage.can_report) {
                    i = 4;
                } else {
                    i = 3;
                }
                int M3 = pl.M(16.0f) + pl.M(8.0f) + (M2 * i);
                int[] iArr = new int[2];
                this.fragmentView.getLocationInWindow(iArr);
                int x0 = x0() + iArr[1];
                int M4 = pl.M(72.0f) + ((this.fragmentView.getRootView().getHeight() - iArr[1]) - this.fragmentView.getHeight()) + this.H;
                int width = sb4Var.getWidth();
                float f = width;
                float d = x07.d((((this.fragmentView.getRootView().getHeight() - x0) - M4) - M3) - pl.M(16.0f), sb4Var.getHeight(), (width - pl.M(16.0f)) / f, 0.3f);
                float M5 = pl.M(22.0f) / d;
                B0();
                L.Z(new rq7(M5, d, getThemedColor(wtb.d6)));
                L.x = true;
                L.y = true;
                L.B = 0.5f;
                L.l = (int) M5;
                L.k = 0;
                L.u = true;
                L.v = true;
                L.Q = true;
                L.Z = d;
                L.Y = true;
                L.U = x0;
                L.V = M4;
                L.h0 = true;
                L.a0 = true;
                L.R = (byte) 3;
                L.d0(((1.0f - d) * f) / 2.0f, 0.0f);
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
        so5 so5Var = this.parentLayout;
        if (so5Var != null && ((ActionBarLayout) so5Var).w()) {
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
        getNotificationCenter().b(this, es7.Q);
        getNotificationCenter().b(this, 1);
        while (true) {
            vc4[] vc4VarArr = this.Z;
            if (i >= vc4VarArr.length) {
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
            vc4VarArr[i] = new vc4(i2, str);
            i++;
        }
        pl.f3(this.a0, 100L);
        String i3 = wc4.i(this.currentAccount);
        if (i3 != null) {
            wc4.e.postRunnable(new ow2(i3, (byte) 1));
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        vc4[] vc4VarArr;
        uq7[] uq7VarArr;
        HashMap hashMap = this.i0;
        for (wq7 wq7Var : hashMap.values()) {
            getFileLoader().f(wq7Var.b);
        }
        hashMap.clear();
        E0();
        this.h = true;
        pl.r(this.a0);
        gd4 gd4Var = this.b0;
        gd4Var.e &= gd4Var.d;
        gd4Var.b();
        for (vc4 vc4Var : this.Z) {
            vc4Var.a.b(false);
            vc4Var.a();
        }
        nva nvaVar = this.V.c;
        if (nvaVar != null) {
            nvaVar.d();
        }
        for (vq7 vq7Var : this.W.values()) {
            nva nvaVar2 = vq7Var.c;
            if (nvaVar2 != null) {
                nvaVar2.d();
            }
        }
        for (vq7 vq7Var2 : this.X.values()) {
            nva nvaVar3 = vq7Var2.c;
            if (nvaVar3 != null) {
                nvaVar3.d();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            launchActivity.g1.d.remove(this);
        }
        aq7 aq7Var = this.S;
        if (aq7Var != null) {
            pl.r(aq7Var);
        }
        getNotificationCenter().n(this, es7.Q);
        getNotificationCenter().n(this, 1);
        setBulletinDelegate(null);
        super.onFragmentDestroy();
        for (uq7 uq7Var : this.b) {
            eq7 eq7Var = uq7Var.H;
            if (eq7Var != null) {
                pl.r(eq7Var);
                uq7Var.H.run();
            }
            uq7Var.g = null;
            uq7Var.h = null;
            uq7Var.i = null;
            uq7Var.j = null;
            uq7Var.k = null;
            uq7Var.l = null;
            uq7Var.m = null;
            uq7Var.n = null;
            uq7Var.o = null;
            uq7Var.p = null;
            uq7Var.q = null;
        }
    }

    @Override
    public final void onResume() {
        js1 js1Var;
        super.onResume();
        so5 so5Var = this.parentLayout;
        if (so5Var == null || !((ActionBarLayout) so5Var).w()) {
            E0();
        }
        m0();
        if (this.d0 && (js1Var = this.x) != null) {
            U0(js1Var.getCurrentPosition());
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            z25 z25Var = this.a;
            if (z25Var != null) {
                z25Var.a(getThemedColor(wtb.d6));
            }
            fl3 fl3Var = this.E;
            if (fl3Var != null) {
                fl3Var.updateColors();
            }
            int themedColor = getThemedColor(wtb.n6);
            for (int i = 0; i < 2; i++) {
                uq7 uq7Var = this.b[i];
                TextView textView = uq7Var.n;
                if (textView != null) {
                    textView.setTextColor(themedColor);
                }
                ImageView imageView = uq7Var.m;
                if (imageView != null) {
                    imageView.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                }
                LinearLayout linearLayout = uq7Var.l;
                if (linearLayout != null) {
                    linearLayout.setBackground(wtb.Y(wtb.p1(0.14f, themedColor), 18, 18));
                }
            }
        } catch (Exception e) {
            ve4.g(e, true);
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
        linearLayout.setPadding(pl.M(24.0f), pl.M(24.0f), pl.M(24.0f), pl.M(24.0f));
        frameLayout.addView(linearLayout, sye.e(-1, -2, 17));
        bf0 bf0Var = new bf0(context);
        linearLayout.addView(bf0Var, sye.r(130, 130, 1));
        iw6.d0(this.currentAccount).f2(bf0Var, "UtyaDuck", "😎", "130_130");
        TextView textView = new TextView(context);
        if (i == 1) {
            i2 = 2131747987;
        } else if (i == 2) {
            i2 = 2131747988;
        } else {
            i2 = 2131747989;
        }
        textView.setText(qf6.M0(i2, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(pl.o());
        uub.X(textView, wtb.G6, getResourceProvider());
        textView.setGravity(17);
        TextView m = op8.m(linearLayout, textView, sye.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2), context);
        if (i == 1) {
            i3 = 2131747990;
        } else if (i == 2) {
            i3 = 2131747991;
        } else {
            i3 = 2131747992;
        }
        m.setText(qf6.M0(i3, null));
        m.setTextSize(14.0f);
        uub.X(m, wtb.y6, getResourceProvider());
        m.setGravity(17);
        linearLayout.addView(m, sye.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return frameLayout;
    }

    public final void p1(int i) {
        tq7 tq7Var;
        if (!this.h && !this.N) {
            if (i == 0 || i == 1) {
                js1 js1Var = this.x;
                if (js1Var == null || js1Var.getCurrentPosition() == i) {
                    uq7 uq7Var = this.b[i];
                    HashSet hashSet = uq7Var.f;
                    if (!hashSet.isEmpty() && (tq7Var = uq7Var.g) != null && tq7Var.getChildCount() != 0) {
                        tq7 tq7Var2 = uq7Var.g;
                        int round = Math.round(z0(i));
                        int height = tq7Var2.getHeight() - tq7Var2.getPaddingBottom();
                        View m = tq7Var2.f3.m(0);
                        if (m == null || m.getTop() < round - pl.M(1.0f)) {
                            int i2 = -1;
                            if (tq7Var2.canScrollVertically(-1)) {
                                for (int i3 = 0; i3 < tq7Var2.getChildCount(); i3++) {
                                    View childAt = tq7Var2.getChildAt(i3);
                                    int S = RecyclerView.S(childAt);
                                    if (S >= 0 && childAt.getTop() >= round - pl.M(1.0f) && childAt.getBottom() <= pl.M(1.0f) + height && (i2 < 0 || S < i2)) {
                                        i2 = S;
                                    }
                                }
                                if (i2 >= 0) {
                                    HashSet hashSet2 = new HashSet();
                                    for (int i4 = 0; i4 < i2; i4++) {
                                        cec G = tq7Var2.g3.G(i4);
                                        if (G != null) {
                                            Object obj = G.H;
                                            if (obj instanceof u87) {
                                                String d1 = d1(((u87) obj).k);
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

    public final ii2 q0(Context context) {
        ?? imageView = new ImageView(context);
        imageView.f(2131624317, 130, 130, null);
        imageView.d();
        TextView textView = new TextView(context);
        textView.setText(qf6.M0(2131745512, null));
        textView.setTextSize(20.0f);
        textView.setTypeface(pl.o());
        uub.X(textView, wtb.G6, getResourceProvider());
        textView.setGravity(17);
        TextView textView2 = new TextView(context);
        textView2.setText(qf6.M0(2131745519, null));
        textView2.setTextSize(14.0f);
        uub.X(textView2, wtb.y6, getResourceProvider());
        textView2.setGravity(17);
        ii2 ii2Var = new ii2(context, textView, textView2, imageView);
        ii2Var.setOrientation(1);
        ii2Var.setGravity(17);
        ii2Var.setPadding(pl.M(24.0f), pl.M(12.0f), pl.M(24.0f), pl.M(12.0f));
        ii2Var.addView((View) imageView, sye.t(130, 130, 1, 0, 0, 0, 16));
        ii2Var.addView(textView, sye.o(-1, -2));
        ii2Var.addView(textView2, sye.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        return ii2Var;
    }

    public final tq7 r0(Context context, int i) {
        uq7 uq7Var = this.b[i];
        tq7 tq7Var = new tq7(this, context, i, new f(this, i, uq7Var, context, (byte) 7), new kf(this, i, uq7Var, (byte) 10), new eh(this, i, (byte) 16));
        tq7Var.setClipToPadding(false);
        tq7Var.setPadding(0, x0(), 0, y0(i));
        tq7Var.j(new oq7(this, i, tq7Var, uq7Var));
        this.glassEngine.b(tq7Var);
        return tq7Var;
    }

    public final void s0(Context context, int i) {
        uq7 uq7Var = this.b[i];
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        sw8 sw8Var = new sw8(context);
        hm0 c = getBaseSimpleGlass().c.c(sw8Var, h0e.n(this.resourceProvider), false);
        c.r(pl.M(8.0f));
        c.s(pl.M(18.0f));
        sw8Var.setBackground(c);
        sw8Var.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
        d5f.b(sw8Var, 0.06f, 1.5f);
        int themedColor = getThemedColor(wtb.n6);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(pl.M(14.0f), 0, pl.M(16.0f), 0);
        linearLayout.setDuplicateParentStateEnabled(true);
        linearLayout.setBackground(wtb.Y(wtb.p1(0.14f, themedColor), 18, 18));
        ImageView k = en4.k(context, 2131232454);
        k.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
        linearLayout.addView(k, sye.r(16, 16, 16));
        TextView textView = new TextView(context);
        textView.setTextSize(16.0f);
        textView.setTypeface(pl.o());
        textView.setSingleLine(true);
        textView.setTextColor(themedColor);
        textView.setText(qf6.M0(2131747975, null));
        linearLayout.addView(textView, sye.t(-2, -2, 16, 5, 0, 0, 0));
        sw8Var.addView(linearLayout, sye.e(-2, -1, 17));
        sw8Var.setOnClickListener(new w0(this, i, (byte) 13));
        sw8Var.setVisibility(8);
        sw8Var.setAlpha(0.0f);
        frameLayout.addView(sw8Var, sye.e(-2, -1, 17));
        uq7Var.j = frameLayout;
        uq7Var.k = sw8Var;
        uq7Var.l = linearLayout;
        uq7Var.m = k;
        uq7Var.n = textView;
        uq7Var.o = Boolean.FALSE;
    }

    public final void s1(boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xq7.s1(boolean):void");
    }

    public final zc4 t0(int i, u87 u87Var, String str, String str2) {
        long j;
        int f1;
        String str3;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-u87.B0(u87Var.k)));
        long B0 = u87.B0(u87Var.k);
        if (M0 != null && !M0.min) {
            j = M0.access_hash;
        } else {
            j = 0;
        }
        uq7[] uq7VarArr = this.b;
        Integer num = (Integer) uq7VarArr[i].e.get(d1(u87Var.k));
        if (num != null) {
            f1 = num.intValue();
        } else {
            f1 = u87Var.f1();
        }
        if (i == 2) {
            str3 = "search";
        } else if (i == 1) {
            str3 = "added";
        } else {
            str3 = "feed";
        }
        return new zc4(B0, j, f1, str, str2, str3, (xc4) uq7VarArr[i].d.get(d1(u87Var.k)), wc4.g(this.currentAccount), Utilities.b.nextLong());
    }

    public final void t1(boolean z) {
        int i;
        l79 l79Var;
        ira iraVar = this.M;
        if (iraVar != null) {
            if (this.U) {
                i = 2131747985;
            } else {
                i = 2131747982;
            }
            iraVar.setContentDescription(qf6.M0(i, null));
            o79 iconView = this.M.getIconView();
            if (iconView == null) {
                return;
            }
            if (this.g0 == null) {
                l79 l79Var2 = new l79(2131624090, pl.M(24.0f), pl.M(24.0f));
                l79Var2.N(iconView);
                l79Var2.F(true);
                l79Var2.h = true;
                l79Var2.G(0);
                this.g0 = l79Var2;
                l79 l79Var3 = new l79(2131624087, pl.M(24.0f), pl.M(24.0f));
                l79Var3.N(iconView);
                l79Var3.F(true);
                l79Var3.h = true;
                l79Var3.G(0);
                this.h0 = l79Var3;
            }
            if (this.U) {
                l79Var = this.h0;
            } else {
                l79Var = this.g0;
            }
            if (z && (Build.VERSION.SDK_INT < 26 || ValueAnimator.areAnimatorsEnabled())) {
                this.g0.I(0);
                this.h0.I(0);
                iconView.setImageDrawable(l79Var);
                l79Var.start();
                return;
            }
            l79Var.stop();
            l79Var.J(l79Var.e[0] - 1, false, false);
            iconView.setImageDrawable(l79Var);
        }
    }

    public final LinearLayout u0(int i, Runnable runnable, Runnable runnable2) {
        boolean z;
        int i2;
        int i3;
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        linearLayout.setOrientation(0);
        linearLayout.setMinimumWidth(pl.M(220.0f));
        linearLayout.setMinimumHeight(pl.M(64.0f));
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
            textView.setText(qf6.M0(i3, null));
            textView.setTextSize(12.0f);
            textView.setTextColor(themedColor2);
            textView.setSingleLine(true);
            linearLayout2.addView(textView, sye.t(-2, -2, 1, 0, 3, 0, 0));
            float M = pl.M(i);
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
            linearLayout2.setOnClickListener(new fy2(z, runnable, runnable2, (byte) 2));
            linearLayout.addView(linearLayout2, sye.l(1.0f, 0, -1));
        }
        return linearLayout;
    }

    public final void u1(int r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xq7.u1(int, boolean):void");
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
            js1 js1Var = this.x;
            if (js1Var != null) {
                i = js1Var.getCurrentPosition();
            } else {
                i = -1;
            }
        }
        if (i >= 0) {
            uq7[] uq7VarArr = this.b;
            if (uq7VarArr[i].g != null) {
                if (i == 1 && uq7VarArr[1].D) {
                    W0(1);
                } else {
                    i1(i);
                }
            }
        }
    }

    public final int v0(int i) {
        uq7 uq7Var = this.b[i];
        tq7 tq7Var = uq7Var.g;
        int i2 = -1;
        if (tq7Var != null && tq7Var.getChildCount() != 0) {
            int round = Math.round(z0(i));
            for (int i3 = 0; i3 < uq7Var.g.getChildCount(); i3++) {
                View childAt = uq7Var.g.getChildAt(i3);
                uq7Var.g.getClass();
                int S = RecyclerView.S(childAt);
                if (S >= 0 && childAt.getBottom() > pl.M(1.0f) + round && (i2 < 0 || S < i2)) {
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

    public final void w0(int i, u87 u87Var, ArrayList arrayList) {
        String sb;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-u87.B0(u87Var.k)));
        if (TextUtils.isEmpty(oe2.K(M0, false))) {
            sb = null;
        } else {
            String K = oe2.K(getMessagesController().M0(Long.valueOf(-u87.B0(u87Var.k))), false);
            String k = a10.k(new StringBuilder("https://"), getMessagesController().P2, "/");
            if (!TextUtils.isEmpty(K)) {
                StringBuilder p = op8.p(k, K, "/");
                p.append(u87Var.f1());
                sb = p.toString();
            } else {
                StringBuilder l = a10.l(k, "c/");
                l.append(-u87.B0(u87Var.k));
                l.append("/");
                l.append(u87Var.f1());
                sb = l.toString();
            }
        }
        zja zjaVar = new zja(getParentActivity(), arrayList, null, oe2.V(M0), sb, false, this.resourceProvider);
        zjaVar.j2 = new xp(this, i, u87Var, (byte) 10);
        showDialog(zjaVar);
    }

    public final void w1(int i) {
        uq7 uq7Var;
        int f1;
        String str;
        uq7 uq7Var2 = this.b[i];
        ArrayList arrayList = new ArrayList();
        tq7 tq7Var = uq7Var2.g;
        int i2 = 0;
        while (tq7Var != null && i2 < tq7Var.getChildCount()) {
            View childAt = tq7Var.getChildAt(i2);
            if (childAt instanceof hc4) {
                hc4 hc4Var = (hc4) childAt;
                if (hc4Var.getMessage() != null && childAt.getAlpha() >= 0.5f) {
                    u87 message = hc4Var.getMessage();
                    float y = childAt.getY() + tq7Var.getTranslationY();
                    xc4 xc4Var = (xc4) uq7Var2.d.get(d1(message.k));
                    long B0 = u87.B0(message.k);
                    Integer num = (Integer) uq7Var2.e.get(d1(message.k));
                    if (num != null) {
                        f1 = num.intValue();
                    } else {
                        f1 = message.f1();
                    }
                    int i3 = f1;
                    long j = message.k.grouped_id;
                    float height = y + childAt.getHeight();
                    float paddingTop = tq7Var.getPaddingTop();
                    uq7Var = uq7Var2;
                    float height2 = tq7Var.getHeight() - Math.max(tq7Var.getPaddingBottom(), this.P);
                    if (xc4Var == null) {
                        xc4Var = l0;
                    }
                    u87 message2 = hc4Var.getMessage();
                    if (!J0(i, message2)) {
                        str = "card";
                    } else {
                        vq7 vq7Var = (vq7) this.X.get(a1(i, message2));
                        if (hc4Var.N && hc4Var.d0 > hc4Var.e0 && (vq7Var == null || vq7Var.b < 1.0f)) {
                            str = "cut";
                        } else {
                            str = "whole";
                        }
                    }
                    yc4 a = xre.a(B0, i3, j, y, height, paddingTop, height2, new xc4(xc4Var.a, xc4Var.b, str));
                    if (a != null) {
                        arrayList.add(a);
                    }
                    i2++;
                    uq7Var2 = uq7Var;
                }
            }
            uq7Var = uq7Var2;
            i2++;
            uq7Var2 = uq7Var;
        }
        this.Z[i].a.d(arrayList);
    }

    public final int x0() {
        int i;
        bra braVar = this.simpleActionBar;
        if (braVar == null) {
            return a.getCurrentActionBarHeight();
        }
        if (braVar.getOccupyStatusBar()) {
            i = pl.m;
        } else {
            i = 0;
        }
        return this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + i;
    }

    public final void x1() {
        js1 js1Var;
        int i;
        int i2;
        float f;
        if (this.E != null && (js1Var = this.x) != null) {
            int currentPosition = js1Var.getCurrentPosition();
            float positionAnimated = this.x.getPositionAnimated();
            float f2 = currentPosition;
            float abs = Math.abs(positionAnimated - f2);
            if (positionAnimated > f2) {
                i = currentPosition + 1;
            } else {
                i = currentPosition - 1;
            }
            float T1 = pl.T1(k1(currentPosition), k1(i), abs);
            float x0 = (x0() - pl.M(9.0f)) - T1;
            float A0 = A0();
            this.E.setTranslationY(pl.T1(x0, A0, this.F));
            this.x.setTranslationY((A0 - x0) * this.F);
            float T12 = pl.T1(1.0f - (T1 / pl.M(48.0f)), 1.0f, this.F);
            this.E.setAlpha(T12);
            fl3 fl3Var = this.E;
            int i3 = 4;
            if (T12 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            fl3Var.setVisibility(i2);
            this.E.setBlurredBackgroundVisibility(this.F);
            fl3 fl3Var2 = this.E;
            if (this.F > 0.0f) {
                f = pl.M(1.0f);
            } else {
                f = 0.0f;
            }
            fl3Var2.setTranslationZ(f);
            float f3 = 1.0f - this.F;
            lq7 lq7Var = this.y;
            if (lq7Var != null) {
                lq7Var.setAlpha(f3);
            }
            hra hraVar = this.T;
            if (hraVar != null) {
                hraVar.setAlpha(f3);
                hra hraVar2 = this.T;
                if (f3 > 0.0f) {
                    i3 = 0;
                }
                hraVar2.setVisibility(i3);
                bra braVar = this.simpleActionBar;
                if (braVar != null) {
                    braVar.setMenuPillAlpha(f3);
                }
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
        int M = pl.M(i2 + 72) + i3;
        if (i == 2) {
            return Math.max(M, this.P);
        }
        return M;
    }

    public final float z0(int i) {
        float k1 = k1(i);
        int x0 = x0() - pl.M(9.0f);
        return Math.max(x0(), ((pl.M(48.0f) + x0) - pl.M(4.0f)) - k1);
    }

    @Override
    public final void w() {
    }
}
