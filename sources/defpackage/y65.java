package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.SpannableStringBuilder;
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
public final class y65 extends k01 implements r18 {
    public static y65 r2;
    public final boolean R1;
    public final il0 S1;
    public final u65 T1;
    public final w65 U1;
    public pq2 V1;
    public pq2 W1;
    public pq2 X1;
    public final LinkedHashMap Y1;
    public final f71 Z1;
    public final ArrayList a2;
    public final HashMap b2;
    public final ArrayList c2;
    public final ArrayList d2;
    public final ArrayList e2;
    public final ArrayList f2;
    public final ArrayList g2;
    public ksc h2;
    public final boolean i2;
    public String j2;
    public int k2;
    public boolean l2;
    public int m2;
    public int n2;
    public final z2b o2;
    public final h95 p2;
    public final n65 q2;

    public y65(Context context, int i, boolean z, il0 il0Var, u65 u65Var, w65 w65Var, f6c f6cVar) {
        super(context, null, true, false, f6cVar);
        il0 il0Var2;
        boolean z2;
        boolean z3;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.Y1 = linkedHashMap;
        ArrayList arrayList = new ArrayList();
        this.a2 = arrayList;
        HashMap hashMap = new HashMap();
        this.b2 = hashMap;
        ArrayList arrayList2 = new ArrayList();
        this.c2 = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        this.d2 = arrayList3;
        this.e2 = new ArrayList();
        this.f2 = new ArrayList();
        this.g2 = new ArrayList();
        this.k2 = -1;
        this.q2 = new n65(this, (byte) 0);
        this.a = i;
        this.R1 = z;
        if (u65Var != null) {
            il0Var2 = null;
        } else {
            il0Var2 = il0Var;
        }
        this.S1 = il0Var2;
        this.T1 = u65Var;
        this.U1 = w65Var;
        this.t1 = 0.35f;
        int i2 = j6c.U6;
        o0(i2);
        G(i2);
        cm.E2(this.n1);
        this.u1 = false;
        zh0 zh0Var = new zh0(this.Y0, new b04(this, (byte) 28));
        bn9 bn9Var = this.m1;
        int i3 = this.v0;
        bn9Var.setPadding(i3, 0, i3, 0);
        this.m1.y1();
        pg3 pg3Var = new pg3();
        pg3Var.m = false;
        pg3Var.C = false;
        pg3Var.o(i83.h);
        pg3Var.n(350L);
        this.m1.setItemAnimator(pg3Var);
        this.m1.setOnScrollListener(new gs2(this, (byte) 15));
        this.m1.addOnLayoutChangeListener(new xm1(this, (byte) 4));
        this.m1.setOnItemClickListener(new js(this, w65Var, u65Var, (byte) 1));
        z2b z2bVar = new z2b(context, f6cVar);
        this.o2 = z2bVar;
        z2bVar.setBackButtonImage(2131231248);
        z2bVar.setTitle(E0());
        if (u65Var != null) {
            z2bVar.setSubtitle(null);
        }
        z2bVar.setActionBarMenuOnItemClick(new xj2(this, (byte) 20));
        g3b a = z2bVar.C().a(2, 2131232516);
        a.setContentDescription(on6.M0(2131745440, null));
        a.N();
        a.H0 = new i30(this, (byte) 11);
        z2bVar.setSearchFieldHint(on6.M0(2131745440, null));
        zh0Var.j((FrameLayout) this.b, this.m1, z2bVar, f6cVar);
        int i4 = this.v0;
        cm.y3(z2bVar, i4, 0, i4, 0);
        h95 b = zh0Var.b(z2bVar);
        this.p2 = b;
        z2bVar.setBackground(b);
        this.Y0.i(this.b);
        if (u65Var != null) {
            int M = cm.M(72.0f);
            bn9 bn9Var2 = this.m1;
            int i5 = this.v0;
            bn9Var2.setPadding(i5, 0, i5, M);
            this.m1.setClipToPadding(false);
            s12 s12Var = new s12(context);
            s12Var.setupColorKey(i2);
            s12Var.setFadeZoneBottom(M);
            s12Var.setFadeHeightBottom(cm.M(24.0f));
            ViewGroup viewGroup = this.b;
            int i6 = this.v0;
            viewGroup.addView(s12Var, zdf.f(72.0f, -1, 80, i6, 0, i6, 0));
            f71 f = cyb.f(24, f6cVar, context, true);
            this.Z1 = f;
            f.setShowZero(false);
            f.i(u65Var.b, false, true);
            f.setOnClickListener(new kk3(this, (byte) 28));
            this.b.addView(f, zdf.f(48.0f, -1, 80, cm.M(12.0f) + this.v0, 0, cm.M(12.0f) + this.v0, cm.M(12.0f)));
            f.c(linkedHashMap.size(), false);
            f.setEnabled(!linkedHashMap.isEmpty());
        }
        arrayList.addAll(gz2.r(i).i0);
        hashMap.putAll(gz2.r(i).k0);
        arrayList2.addAll(gz2.r(i).l0);
        arrayList3.addAll(l47.d0(i).m1);
        if (!z && u65Var == null && w65Var == null) {
            z2 = true;
            np0.l(i, null, new o65(this, (byte) 1));
            z3 = false;
            afb.v(i, false).U();
        } else {
            z2 = true;
            z3 = false;
        }
        this.i2 = z2;
        this.h2.O(z3);
    }

    public static SpannableStringBuilder W0(int i, String str) {
        boolean z;
        int length = str.length();
        int i2 = length - 8;
        int i3 = length - 4;
        String[] strArr = {str.substring(0, 4), str.substring(4, 8), str.substring(8, 10).concat(str.substring(length - 10, i2)), str.substring(i2, i3), str.substring(i3, length)};
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (int i4 = 0; i4 < 5; i4++) {
            int length2 = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) strArr[i4]);
            if (i4 == 2) {
                z = true;
            } else {
                z = false;
            }
            spannableStringBuilder.setSpan(new r65(i, z), length2, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    public static boolean Y0(Intent intent) {
        String lowerCase;
        String path;
        Uri data = intent.getData();
        if (data != null && data.getScheme() != null) {
            String scheme = data.getScheme();
            if (!scheme.equals("http") && !scheme.equals("https")) {
                if (scheme.equals("tg")) {
                    String uri = data.toString();
                    if (uri.startsWith("tg:premium_multigift") || uri.startsWith("tg://premium_multigift")) {
                        b1(false, null);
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
                    b1(false, null);
                    return true;
                }
            }
        }
        return false;
    }

    public static y65 a1(e eVar, boolean z, il0 il0Var, u65 u65Var) {
        if (eVar != null && eVar.getContext() != null) {
            y65 y65Var = r2;
            if (y65Var != null) {
                return y65Var;
            }
            y65 y65Var2 = new y65(eVar.getContext(), eVar.getCurrentAccount(), z, il0Var, u65Var, null, eVar.getResourceProvider());
            if (!cm.R1() && !cm.v1(eVar)) {
                y65Var2.T(eVar);
            }
            eVar.showDialog(y65Var2);
            r2 = y65Var2;
            return y65Var2;
        }
        return null;
    }

    public static y65 b1(boolean z, il0 il0Var) {
        return a1(LaunchActivity.Q(), z, il0Var, null);
    }

    public static void c1(il0 il0Var) {
        b1(true, il0Var);
    }

    public static int e1(String str, ArrayList arrayList) {
        int i;
        if (arrayList.size() > 1) {
            arrayList.add(zqc.E(null));
            i = cm.M(12.0f);
        } else {
            i = 0;
        }
        if (str != null) {
            arrayList.add(zqc.v(str));
            return cm.M(40.0f) + i;
        }
        return i;
    }

    @Override
    public final an9 B0(bn9 bn9Var) {
        ksc kscVar = new ksc(bn9Var, getContext(), this.a, 0, false, new k25(this, (byte) 2), this.K0);
        this.h2 = kscVar;
        kscVar.r = false;
        return kscVar;
    }

    @Override
    public final void C() {
        super.C();
        r2 = null;
        cm.r(this.q2);
        if (this.k2 > 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.k2, true);
        }
        this.k2 = -1;
    }

    @Override
    public final CharSequence E0() {
        int i;
        u65 u65Var = this.T1;
        if (u65Var != null) {
            return u65Var.a;
        }
        w65 w65Var = this.U1;
        if (w65Var != null) {
            return w65Var.a;
        }
        if (this.R1) {
            i = 2131749321;
        } else {
            i = 2131749315;
        }
        return on6.M0(i, null);
    }

    @Override
    public final void I0(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (size != this.m2) {
            this.m2 = size;
            this.n2 = 0;
        }
        int max = Math.max(this.n2, this.p1);
        this.n2 = max;
        this.p1 = max;
    }

    @Override
    public final void M0(Canvas canvas, View view) {
        f1();
        super.M0(canvas, view);
    }

    public final void T0(ArrayList arrayList, HashSet hashSet) {
        ep7 s1 = ep7.s1(this.a);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            long n = gl3.n((TLRPC.Peer) obj);
            int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            if (i2 != 0 && hashSet.add(Long.valueOf(n))) {
                if (i2 < 0) {
                    TLRPC.Chat M0 = s1.M0(Long.valueOf(-n));
                    if (this.U1 != null && M0 != null && dg2.V(M0)) {
                        this.f2.add(M0);
                    }
                } else {
                    TLRPC.User X1 = s1.X1(Long.valueOf(n));
                    if (X1 != null) {
                        this.e2.add(X1);
                    }
                }
            }
        }
    }

    public final int U0(ArrayList arrayList, int i, String str, ArrayList arrayList2, String str2) {
        u65 u65Var;
        tj3 tj3Var;
        int size = arrayList2.size();
        boolean z = true;
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            TLRPC.User user = (TLRPC.User) obj;
            if (user != null && !user.bot && !muc.C(user.id) && ((u65Var = this.T1) == null || (!user.self && !muc.z(user)))) {
                if (z) {
                    i2 += e1(str, arrayList);
                    z = false;
                }
                if (u65Var != null) {
                    boolean containsKey = this.Y1.containsKey(Long.valueOf(user.id));
                    int i4 = t65.b;
                    zqc M = zqc.M(t65.class);
                    M.d = i;
                    M.y = user.id;
                    M.H = user;
                    M.e = containsKey;
                    arrayList.add(M);
                } else {
                    if (str2 == null && this.U1 == null) {
                        tj3Var = new tj3(this, user, (byte) 23);
                    } else {
                        tj3Var = null;
                    }
                    int i5 = x65.b;
                    zqc M2 = zqc.M(x65.class);
                    M2.d = i;
                    M2.y = user.id;
                    M2.H = user;
                    M2.n = str2;
                    M2.E = tj3Var;
                    arrayList.add(M2);
                }
                i2 += cm.M(56.0f);
            }
        }
        return i2;
    }

    @Override
    public final void V(Configuration configuration) {
        this.h2.O(false);
    }

    public final pq2 V0(int i, int i2) {
        Drawable mutate = getContext().getResources().getDrawable(i).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        pq2 pq2Var = new pq2(j6c.H(cm.M(40.0f), i2), mutate);
        int M = cm.M(24.0f);
        int M2 = cm.M(24.0f);
        pq2Var.e = M;
        pq2Var.f = M2;
        return pq2Var;
    }

    public final float X0() {
        float f = Float.MAX_VALUE;
        int i = 0;
        while (true) {
            bn9 bn9Var = this.m1;
            if (i < bn9Var.getChildCount()) {
                View childAt = bn9Var.getChildAt(i);
                int U = RecyclerView.U(childAt);
                if (U == 1) {
                    return bn9Var.getY() + childAt.getY();
                }
                if (U > 1) {
                    f = -3.4028235E38f;
                }
                i++;
            } else {
                return f;
            }
        }
    }

    public final void Z0(String str) {
        if (TextUtils.equals(this.j2, str)) {
            return;
        }
        this.j2 = str;
        n65 n65Var = this.q2;
        cm.r(n65Var);
        if (this.k2 > 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.k2, true);
        }
        this.k2 = -1;
        this.e2.clear();
        this.f2.clear();
        if (!TextUtils.isEmpty(this.j2)) {
            this.k2 = 0;
            cm.g3(n65Var, 350L);
        }
        this.h2.O(true);
    }

    public final void d1(long j) {
        cm.w1(this.o2);
        yvc yvcVar = this.U1.e;
        if (yvcVar != null) {
            yvcVar.a(Long.valueOf(j));
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.V2) {
            dismiss();
        } else if (i == v18.N) {
            ArrayList arrayList = this.a2;
            if (arrayList.isEmpty()) {
                gz2 r = gz2.r(this.a);
                arrayList.addAll(r.i0);
                this.b2.putAll(r.k0);
                this.c2.addAll(r.l0);
                this.h2.O(true);
            }
        } else if (i == v18.U0) {
            ArrayList arrayList2 = this.d2;
            if (arrayList2.isEmpty()) {
                arrayList2.addAll(l47.d0(this.a).m1);
                this.h2.O(true);
            }
        } else if (i == v18.G0) {
            this.h2.O(true);
        }
    }

    @Override
    public final void dismiss() {
        cm.w1(this.o2);
        super.dismiss();
    }

    public final void f1() {
        float X0 = X0();
        if (X0 == Float.MAX_VALUE) {
            X0 = this.m1.getHeight();
        }
        float max = Math.max(0.0f, X0 - cm.m);
        this.o2.setTranslationY(max);
        this.p2.setAlpha((int) (Utilities.l(1.0f - (max / cm.M(24.0f))) * 255.0f));
    }

    @Override
    public final void k0() {
        super.k0();
        if (this.V1 == null && this.W1 == null && this.X1 == null) {
            return;
        }
        this.X1 = null;
        this.W1 = null;
        this.V1 = null;
        this.h2.O(false);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v18 f = v18.f(this.a);
        f.b(this, v18.V2);
        f.b(this, v18.G0);
        f.b(this, v18.N);
        f.b(this, v18.U0);
    }

    @Override
    public final void onBackPressed() {
        if (this.o2.Q()) {
            return;
        }
        super.onBackPressed();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v18 f = v18.f(this.a);
        f.n(this, v18.V2);
        f.n(this, v18.G0);
        f.n(this, v18.N);
        f.n(this, v18.U0);
    }
}
