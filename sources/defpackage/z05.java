package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class z05 extends rz0 implements ut7 {
    public static z05 o2;
    public final boolean O1;
    public final rk0 P1;
    public final v05 Q1;
    public final x05 R1;
    public uo2 S1;
    public uo2 T1;
    public uo2 U1;
    public final LinkedHashMap V1;
    public final g61 W1;
    public final ArrayList X1;
    public final HashMap Y1;
    public final ArrayList Z1;
    public final ArrayList a2;
    public final ArrayList b2;
    public final ArrayList c2;
    public final ArrayList d2;
    public hhc e2;
    public final boolean f2;
    public String g2;
    public int h2;
    public boolean i2;
    public int j2;
    public int k2;
    public final ata l2;
    public final z25 m2;
    public final o05 n2;

    public z05(Context context, int i, boolean z, rk0 rk0Var, v05 v05Var, x05 x05Var, nvb nvbVar) {
        super(context, null, true, false, nvbVar);
        rk0 rk0Var2;
        boolean z2;
        boolean z3;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.V1 = linkedHashMap;
        ArrayList arrayList = new ArrayList();
        this.X1 = arrayList;
        HashMap hashMap = new HashMap();
        this.Y1 = hashMap;
        ArrayList arrayList2 = new ArrayList();
        this.Z1 = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        this.a2 = arrayList3;
        this.b2 = new ArrayList();
        this.c2 = new ArrayList();
        this.d2 = new ArrayList();
        this.h2 = -1;
        this.n2 = new o05(this, (byte) 0);
        this.a = i;
        this.O1 = z;
        if (v05Var != null) {
            rk0Var2 = null;
        } else {
            rk0Var2 = rk0Var;
        }
        this.P1 = rk0Var2;
        this.Q1 = v05Var;
        this.R1 = x05Var;
        this.q1 = 0.35f;
        int i2 = svb.a7;
        p0(i2);
        H(i2);
        ul.D2(this.k1);
        this.r1 = false;
        hh0 hh0Var = new hh0(this.V0, new ow3(this, (byte) 28));
        ce9 ce9Var = this.j1;
        int i3 = this.s0;
        ce9Var.setPadding(i3, 0, i3, 0);
        this.j1.y1();
        ee3 ee3Var = new ee3();
        ee3Var.m = false;
        ee3Var.C = false;
        ee3Var.o(n63.h);
        ee3Var.n(350L);
        this.j1.setItemAnimator(ee3Var);
        this.j1.setOnScrollListener(new lq2(this, (byte) 14));
        this.j1.addOnLayoutChangeListener(new wl1(this, (byte) 4));
        this.j1.setOnItemClickListener(new as(this, x05Var, v05Var, (byte) 1));
        ata ataVar = new ata(context, nvbVar);
        this.l2 = ataVar;
        ataVar.setBackButtonImage(2131231246);
        ataVar.setTitle(E0());
        if (v05Var != null) {
            ataVar.setSubtitle(null);
        }
        ataVar.setActionBarMenuOnItemClick(new jp2(this, (byte) 19));
        hta a = ataVar.D().a(2, 2131232510);
        a.setContentDescription(fg6.M0(2131745509, null));
        a.N();
        a.E0 = new u20(this, (byte) 11);
        ataVar.setSearchFieldHint(fg6.M0(2131745509, null));
        hh0Var.j((FrameLayout) this.b, this.j1, ataVar, nvbVar);
        int i4 = this.s0;
        ul.x3(ataVar, i4, 0, i4, 0);
        z25 b = hh0Var.b(ataVar);
        this.m2 = b;
        ataVar.setBackground(b);
        this.V0.i(this.b);
        if (v05Var != null) {
            int M = ul.M(72.0f);
            ce9 ce9Var2 = this.j1;
            int i5 = this.s0;
            ce9Var2.setPadding(i5, 0, i5, M);
            this.j1.setClipToPadding(false);
            p02 p02Var = new p02(context);
            p02Var.setupColorKey(i2);
            p02Var.setFadeZoneBottom(M);
            p02Var.setFadeHeightBottom(ul.M(24.0f));
            ViewGroup viewGroup = this.b;
            int i6 = this.s0;
            viewGroup.addView(p02Var, n0f.f(72.0f, -1, 80, i6, 0, i6, 0));
            g61 i7 = pvb.i(24, nvbVar, context, true);
            this.W1 = i7;
            i7.setShowZero(false);
            i7.i(v05Var.b, false, true);
            i7.setOnClickListener(new qj3(this, (byte) 25));
            this.b.addView(i7, n0f.f(48.0f, -1, 80, ul.M(12.0f) + this.s0, 0, ul.M(12.0f) + this.s0, ul.M(12.0f)));
            i7.c(linkedHashMap.size(), false);
            i7.setEnabled(!linkedHashMap.isEmpty());
        }
        arrayList.addAll(nx2.r(i).f0);
        hashMap.putAll(nx2.r(i).h0);
        arrayList2.addAll(nx2.r(i).i0);
        arrayList3.addAll(yw6.d0(i).j1);
        if (!z && v05Var == null && x05Var == null) {
            z2 = true;
            ro0.l(i, null, new p05(this, (byte) 1));
            z3 = false;
            x4b.v(i, false).U();
        } else {
            z2 = true;
            z3 = false;
        }
        this.f2 = z2;
        this.e2.O(z3);
    }

    public static boolean X0(Intent intent) {
        String lowerCase;
        String path;
        Uri data = intent.getData();
        if (data != null && data.getScheme() != null) {
            String scheme = data.getScheme();
            if (!scheme.equals("http") && !scheme.equals("https")) {
                if (scheme.equals("tg")) {
                    String uri = data.toString();
                    if (uri.startsWith("tg:premium_multigift") || uri.startsWith("tg://premium_multigift")) {
                        a1(false, null);
                        return true;
                    }
                }
            } else {
                if (data.getHost() == null) {
                    lowerCase = "";
                } else {
                    lowerCase = data.getHost().toLowerCase();
                }
                if ((lowerCase.equals("telegram.me") || lowerCase.equals("t.me") || lowerCase.equals("telegram.dog")) && (path = data.getPath()) != null && path.startsWith("/premium_multigift")) {
                    a1(false, null);
                    return true;
                }
            }
        }
        return false;
    }

    public static z05 Z0(e eVar, boolean z, rk0 rk0Var, v05 v05Var) {
        if (eVar != null && eVar.getContext() != null) {
            z05 z05Var = o2;
            if (z05Var != null) {
                return z05Var;
            }
            z05 z05Var2 = new z05(eVar.getContext(), eVar.getCurrentAccount(), z, rk0Var, v05Var, null, eVar.getResourceProvider());
            if (!ul.Q1() && !ul.u1(eVar)) {
                z05Var2.U(eVar);
            }
            eVar.showDialog(z05Var2);
            o2 = z05Var2;
            return z05Var2;
        }
        return null;
    }

    public static z05 a1(boolean z, rk0 rk0Var) {
        return Z0(LaunchActivity.Q(), z, rk0Var, null);
    }

    public static void b1(rk0 rk0Var) {
        a1(true, rk0Var);
    }

    public static int d1(String str, ArrayList arrayList) {
        int i;
        if (arrayList.size() > 1) {
            arrayList.add(yfc.D(null));
            i = ul.M(12.0f);
        } else {
            i = 0;
        }
        if (str != null) {
            arrayList.add(yfc.v(str));
            return ul.M(40.0f) + i;
        }
        return i;
    }

    @Override
    public final be9 B0(ce9 ce9Var) {
        hhc hhcVar = new hhc(ce9Var, getContext(), this.a, 0, false, new ox4(this, (byte) 2), this.H0);
        this.e2 = hhcVar;
        hhcVar.r = false;
        return hhcVar;
    }

    @Override
    public final void E() {
        super.E();
        o2 = null;
        ul.r(this.n2);
        if (this.h2 > 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.h2, true);
        }
        this.h2 = -1;
    }

    @Override
    public final CharSequence E0() {
        int i;
        v05 v05Var = this.Q1;
        if (v05Var != null) {
            return v05Var.a;
        }
        x05 x05Var = this.R1;
        if (x05Var != null) {
            return x05Var.a;
        }
        if (this.O1) {
            i = 2131749371;
        } else {
            i = 2131749365;
        }
        return fg6.M0(i, null);
    }

    @Override
    public final void I0(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (size != this.j2) {
            this.j2 = size;
            this.k2 = 0;
        }
        int max = Math.max(this.k2, this.m1);
        this.k2 = max;
        this.m1 = max;
    }

    @Override
    public final void M0(Canvas canvas, View view) {
        e1();
        super.M0(canvas, view);
    }

    public final void T0(ArrayList arrayList, HashSet hashSet) {
        qh7 s1 = qh7.s1(this.a);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            long n = ai3.n((TLRPC.Peer) obj);
            int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            if (i2 != 0 && hashSet.add(Long.valueOf(n))) {
                if (i2 < 0) {
                    TLRPC.Chat M0 = s1.M0(Long.valueOf(-n));
                    if (this.R1 != null && M0 != null && se2.V(M0)) {
                        this.c2.add(M0);
                    }
                } else {
                    TLRPC.User X1 = s1.X1(Long.valueOf(n));
                    if (X1 != null) {
                        this.b2.add(X1);
                    }
                }
            }
        }
    }

    public final int U0(ArrayList arrayList, int i, String str, ArrayList arrayList2, String str2) {
        v05 v05Var;
        og3 og3Var;
        int size = arrayList2.size();
        boolean z = true;
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            TLRPC.User user = (TLRPC.User) obj;
            if (user != null && !user.bot && !ijc.C(user.id) && ((v05Var = this.Q1) == null || (!user.self && !ijc.z(user)))) {
                if (z) {
                    i2 += d1(str, arrayList);
                    z = false;
                }
                if (v05Var != null) {
                    boolean containsKey = this.V1.containsKey(Long.valueOf(user.id));
                    int i4 = u05.b;
                    yfc L = yfc.L(u05.class);
                    L.d = i;
                    L.y = user.id;
                    L.H = user;
                    L.e = containsKey;
                    arrayList.add(L);
                } else {
                    if (str2 == null && this.R1 == null) {
                        og3Var = new og3(this, user, (byte) 21);
                    } else {
                        og3Var = null;
                    }
                    int i5 = y05.b;
                    yfc L2 = yfc.L(y05.class);
                    L2.d = i;
                    L2.y = user.id;
                    L2.H = user;
                    L2.n = str2;
                    L2.E = og3Var;
                    arrayList.add(L2);
                }
                i2 += ul.M(56.0f);
            }
        }
        return i2;
    }

    public final uo2 V0(int i, int i2) {
        Drawable mutate = getContext().getResources().getDrawable(i).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        uo2 uo2Var = new uo2(svb.K(ul.M(40.0f), i2), mutate);
        int M = ul.M(24.0f);
        int M2 = ul.M(24.0f);
        uo2Var.e = M;
        uo2Var.f = M2;
        return uo2Var;
    }

    @Override
    public final void W(Configuration configuration) {
        this.e2.O(false);
    }

    public final float W0() {
        float f = Float.MAX_VALUE;
        int i = 0;
        while (true) {
            ce9 ce9Var = this.j1;
            if (i < ce9Var.getChildCount()) {
                View childAt = ce9Var.getChildAt(i);
                int S = RecyclerView.S(childAt);
                if (S == 1) {
                    return ce9Var.getY() + childAt.getY();
                }
                if (S > 1) {
                    f = -3.4028235E38f;
                }
                i++;
            } else {
                return f;
            }
        }
    }

    public final void Y0(String str) {
        if (TextUtils.equals(this.g2, str)) {
            return;
        }
        this.g2 = str;
        o05 o05Var = this.n2;
        ul.r(o05Var);
        if (this.h2 > 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.h2, true);
        }
        this.h2 = -1;
        this.b2.clear();
        this.c2.clear();
        if (!TextUtils.isEmpty(this.g2)) {
            this.h2 = 0;
            ul.f3(o05Var, 350L);
        }
        this.e2.O(true);
    }

    public final void c1(long j) {
        ul.v1(this.l2);
        mkc mkcVar = this.R1.e;
        if (mkcVar != null) {
            mkcVar.a(Long.valueOf(j));
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.V2) {
            dismiss();
        } else if (i == yt7.N) {
            ArrayList arrayList = this.X1;
            if (arrayList.isEmpty()) {
                nx2 r = nx2.r(this.a);
                arrayList.addAll(r.f0);
                this.Y1.putAll(r.h0);
                this.Z1.addAll(r.i0);
                this.e2.O(true);
            }
        } else if (i == yt7.U0) {
            ArrayList arrayList2 = this.a2;
            if (arrayList2.isEmpty()) {
                arrayList2.addAll(yw6.d0(this.a).j1);
                this.e2.O(true);
            }
        } else if (i == yt7.G0) {
            this.e2.O(true);
        }
    }

    @Override
    public final void dismiss() {
        ul.v1(this.l2);
        super.dismiss();
    }

    public final void e1() {
        float W0 = W0();
        if (W0 == Float.MAX_VALUE) {
            W0 = this.j1.getHeight();
        }
        float max = Math.max(0.0f, W0 - ul.m);
        this.l2.setTranslationY(max);
        this.m2.setAlpha((int) (Utilities.l(1.0f - (max / ul.M(24.0f))) * 255.0f));
    }

    @Override
    public final void l0() {
        super.l0();
        if (this.S1 == null && this.T1 == null && this.U1 == null) {
            return;
        }
        this.U1 = null;
        this.T1 = null;
        this.S1 = null;
        this.e2.O(false);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yt7 f = yt7.f(this.a);
        f.b(this, yt7.V2);
        f.b(this, yt7.G0);
        f.b(this, yt7.N);
        f.b(this, yt7.U0);
    }

    @Override
    public final void onBackPressed() {
        if (this.l2.R()) {
            return;
        }
        super.onBackPressed();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yt7 f = yt7.f(this.a);
        f.n(this, yt7.V2);
        f.n(this, yt7.G0);
        f.n(this, yt7.N);
        f.n(this, yt7.U0);
    }
}
