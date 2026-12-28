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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class z35 extends d01 implements uv7 {
    public static z35 r2;
    public final boolean R1;
    public final ewf S1;
    public final bl2 T1;
    public final x35 U1;
    public vo2 V1;
    public vo2 W1;
    public vo2 X1;
    public final LinkedHashMap Y1;
    public final v61 Z1;
    public final ArrayList a2;
    public final HashMap b2;
    public final ArrayList c2;
    public final ArrayList d2;
    public final ArrayList e2;
    public final ArrayList f2;
    public final ArrayList g2;
    public o4f h2;
    public final boolean i2;
    public String j2;
    public int k2;
    public boolean l2;
    public int m2;
    public int n2;
    public final mta o2;
    public final i65 p2;
    public final p35 q2;

    public z35(Context context, int i, boolean z, ewf ewfVar, bl2 bl2Var, x35 x35Var, wie wieVar) {
        super(context, (e) null, true, false, wieVar);
        ewf ewfVar2;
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
        this.q2 = new p35(this, (byte) 0);
        this.a = i;
        this.R1 = z;
        if (bl2Var != null) {
            ewfVar2 = null;
        } else {
            ewfVar2 = ewfVar;
        }
        this.S1 = ewfVar2;
        this.T1 = bl2Var;
        this.U1 = x35Var;
        this.t1 = 0.35f;
        int i2 = aje.U6;
        q0(i2);
        F(i2);
        nm.F2(this.n1);
        this.u1 = false;
        di0 di0Var = new di0(this.Y0, new s15(this, (byte) 2));
        kf9 kf9Var = this.m1;
        int i3 = this.v0;
        kf9Var.setPadding(i3, 0, i3, 0);
        this.m1.z1();
        qe3 qe3Var = new qe3();
        qe3Var.m = false;
        qe3Var.C = false;
        qe3Var.o(h63.h);
        qe3Var.n(350L);
        this.m1.setItemAnimator(qe3Var);
        this.m1.setOnScrollListener(new eq2(this, (byte) 16));
        this.m1.addOnLayoutChangeListener(new em1(this, (byte) 4));
        this.m1.setOnItemClickListener(new us(this, x35Var, bl2Var, (byte) 1));
        mta mtaVar = new mta(context, wieVar);
        this.o2 = mtaVar;
        mtaVar.setBackButtonImage(2131231249);
        mtaVar.setTitle(F0());
        if (bl2Var != null) {
            mtaVar.setSubtitle(null);
        }
        mtaVar.setActionBarMenuOnItemClick(new fi2(this, (byte) 20));
        tta a = mtaVar.E().a(2, 2131232517);
        a.setContentDescription(ki6.M0(2131745398, null));
        a.N();
        a.H0 = new s30(this, (byte) 11);
        mtaVar.setSearchFieldHint(ki6.M0(2131745398, null));
        di0Var.j((FrameLayout) this.b, this.m1, mtaVar, wieVar);
        int i4 = this.v0;
        nm.A3(mtaVar, i4, 0, i4, 0);
        i65 b = di0Var.b(mtaVar);
        this.p2 = b;
        mtaVar.setBackground(b);
        this.Y0.i(this.b);
        if (bl2Var != null) {
            int M = nm.M(72.0f);
            kf9 kf9Var2 = this.m1;
            int i5 = this.v0;
            kf9Var2.setPadding(i5, 0, i5, M);
            this.m1.setClipToPadding(false);
            n02 n02Var = new n02(context);
            n02Var.setupColorKey(i2);
            n02Var.setFadeZoneBottom(M);
            n02Var.setFadeHeightBottom(nm.M(24.0f));
            ViewGroup viewGroup = this.b;
            int i6 = this.v0;
            viewGroup.addView(n02Var, nqh.f(72.0f, -1, 80, i6, 0, i6, 0));
            v61 h = emb.h(24, wieVar, context, true);
            this.Z1 = h;
            h.setShowZero(false);
            h.i((String) bl2Var.d, false, true);
            h.setOnClickListener(new s35(this, (byte) 0));
            this.b.addView(h, nqh.f(48.0f, -1, 80, nm.M(12.0f) + this.v0, 0, nm.M(12.0f) + this.v0, nm.M(12.0f)));
            h.c(linkedHashMap.size(), false);
            h.setEnabled(!linkedHashMap.isEmpty());
        }
        arrayList.addAll(hx2.r(i).i0);
        hashMap.putAll(hx2.r(i).k0);
        arrayList2.addAll(hx2.r(i).l0);
        arrayList3.addAll(sy6.e0(i).m1);
        if (!z && bl2Var == null && x35Var == null) {
            z2 = true;
            mp0.l(i, null, new q35(this, (byte) 1));
            z3 = false;
            o5b.v(i, false).U();
        } else {
            z2 = true;
            z3 = false;
        }
        this.i2 = z2;
        this.h2.O(z3);
    }

    public static SpannableStringBuilder X0(int i, String str) {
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
            spannableStringBuilder.setSpan(new t35(i, z), length2, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    public static boolean Z0(Intent intent) {
        String lowerCase;
        String path;
        Uri data = intent.getData();
        if (data != null && data.getScheme() != null) {
            String scheme = data.getScheme();
            if (!scheme.equals("http") && !scheme.equals("https")) {
                if (scheme.equals("tg")) {
                    String uri = data.toString();
                    if (uri.startsWith("tg:premium_multigift") || uri.startsWith("tg://premium_multigift")) {
                        c1(false, null);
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
                    c1(false, null);
                    return true;
                }
            }
        }
        return false;
    }

    public static z35 b1(e eVar, boolean z, ewf ewfVar, bl2 bl2Var) {
        if (eVar != null && eVar.getContext() != null) {
            z35 z35Var = r2;
            if (z35Var != null) {
                return z35Var;
            }
            z35 z35Var2 = new z35(eVar.getContext(), eVar.getCurrentAccount(), z, ewfVar, bl2Var, null, eVar.getResourceProvider());
            if (!nm.S1() && !nm.w1(eVar)) {
                z35Var2.U(eVar);
            }
            eVar.showDialog(z35Var2);
            r2 = z35Var2;
            return z35Var2;
        }
        return null;
    }

    public static z35 c1(boolean z, ewf ewfVar) {
        return b1(LaunchActivity.R(), z, ewfVar, null);
    }

    public static void d1(ewf ewfVar) {
        c1(true, ewfVar);
    }

    public static int f1(String str, ArrayList arrayList) {
        int i;
        if (arrayList.size() > 1) {
            arrayList.add(d3f.E(null));
            i = nm.M(12.0f);
        } else {
            i = 0;
        }
        if (str != null) {
            arrayList.add(d3f.v(str));
            return nm.M(40.0f) + i;
        }
        return i;
    }

    @Override
    public final void C() {
        super.C();
        r2 = null;
        nm.r(this.q2);
        if (this.k2 > 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.k2, true);
        }
        this.k2 = -1;
    }

    @Override
    public final jf9 C0(kf9 kf9Var) {
        o4f o4fVar = new o4f(kf9Var, getContext(), this.a, 0, false, new iz4(this, (byte) 2), this.K0);
        this.h2 = o4fVar;
        o4fVar.r = false;
        return o4fVar;
    }

    @Override
    public final CharSequence F0() {
        int i;
        bl2 bl2Var = this.T1;
        if (bl2Var != null) {
            return (String) bl2Var.c;
        }
        x35 x35Var = this.U1;
        if (x35Var != null) {
            return x35Var.a;
        }
        if (this.R1) {
            i = 2131749278;
        } else {
            i = 2131749272;
        }
        return ki6.M0(i, null);
    }

    @Override
    public final void J0(int i, int i2) {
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
    public final void N0(Canvas canvas, View view) {
        g1();
        super.N0(canvas, view);
    }

    public final void U0(ArrayList arrayList, HashSet hashSet) {
        gj7 w1 = gj7.w1(this.a);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            long n = fj3.n((cic) obj);
            int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            if (i2 != 0 && hashSet.add(Long.valueOf(n))) {
                if (i2 < 0) {
                    tub O0 = w1.O0(Long.valueOf(-n));
                    if (this.U1 != null && O0 != null && pe2.V(O0)) {
                        this.f2.add(O0);
                    }
                } else {
                    qzc b2 = w1.b2(Long.valueOf(n));
                    if (b2 != null) {
                        this.e2.add(b2);
                    }
                }
            }
        }
    }

    public final int V0(ArrayList arrayList, int i, String str, ArrayList arrayList2, String str2) {
        bl2 bl2Var;
        uh3 uh3Var;
        int size = arrayList2.size();
        boolean z = true;
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            qzc qzcVar = (qzc) obj;
            if (qzcVar != null && !qzcVar.bot && !n6f.C(qzcVar.id) && ((bl2Var = this.T1) == null || (!qzcVar.self && !n6f.z(qzcVar)))) {
                if (z) {
                    i2 += f1(str, arrayList);
                    z = false;
                }
                if (bl2Var != null) {
                    boolean containsKey = this.Y1.containsKey(Long.valueOf(qzcVar.id));
                    int i4 = v35.b;
                    d3f M = d3f.M(v35.class);
                    M.d = i;
                    M.y = qzcVar.id;
                    M.H = qzcVar;
                    M.e = containsKey;
                    arrayList.add(M);
                } else {
                    if (str2 == null && this.U1 == null) {
                        uh3Var = new uh3(this, qzcVar, (byte) 23);
                    } else {
                        uh3Var = null;
                    }
                    int i5 = y35.b;
                    d3f M2 = d3f.M(y35.class);
                    M2.d = i;
                    M2.y = qzcVar.id;
                    M2.H = qzcVar;
                    M2.n = str2;
                    M2.E = uh3Var;
                    arrayList.add(M2);
                }
                i2 += nm.M(56.0f);
            }
        }
        return i2;
    }

    @Override
    public final void W(Configuration configuration) {
        this.h2.O(false);
    }

    public final vo2 W0(int i, int i2) {
        Drawable mutate = getContext().getResources().getDrawable(i).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        vo2 vo2Var = new vo2(aje.I(nm.M(40.0f), i2), mutate);
        int M = nm.M(24.0f);
        int M2 = nm.M(24.0f);
        vo2Var.e = M;
        vo2Var.f = M2;
        return vo2Var;
    }

    public final float Y0() {
        float f = Float.MAX_VALUE;
        int i = 0;
        while (true) {
            kf9 kf9Var = this.m1;
            if (i < kf9Var.getChildCount()) {
                View childAt = kf9Var.getChildAt(i);
                int U = RecyclerView.U(childAt);
                if (U == 1) {
                    return kf9Var.getY() + childAt.getY();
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

    public final void a1(String str) {
        if (TextUtils.equals(this.j2, str)) {
            return;
        }
        this.j2 = str;
        p35 p35Var = this.q2;
        nm.r(p35Var);
        if (this.k2 > 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.k2, true);
        }
        this.k2 = -1;
        this.e2.clear();
        this.f2.clear();
        if (!TextUtils.isEmpty(this.j2)) {
            this.k2 = 0;
            nm.i3(p35Var, 350L);
        }
        this.h2.O(true);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.V2) {
            dismiss();
        } else if (i == yv7.N) {
            ArrayList arrayList = this.a2;
            if (arrayList.isEmpty()) {
                hx2 r = hx2.r(this.a);
                arrayList.addAll(r.i0);
                this.b2.putAll(r.k0);
                this.c2.addAll(r.l0);
                this.h2.O(true);
            }
        } else if (i == yv7.U0) {
            ArrayList arrayList2 = this.d2;
            if (arrayList2.isEmpty()) {
                arrayList2.addAll(sy6.e0(this.a).m1);
                this.h2.O(true);
            }
        } else if (i == yv7.G0) {
            this.h2.O(true);
        }
    }

    @Override
    public final void dismiss() {
        nm.x1(this.o2);
        super.dismiss();
    }

    public final void e1(long j) {
        nm.x1(this.o2);
        d8f d8fVar = this.U1.e;
        if (d8fVar != null) {
            d8fVar.a(Long.valueOf(j));
        }
    }

    public final void g1() {
        float Y0 = Y0();
        if (Y0 == Float.MAX_VALUE) {
            Y0 = this.m1.getHeight();
        }
        float max = Math.max(0.0f, Y0 - nm.m);
        this.o2.setTranslationY(max);
        this.p2.setAlpha((int) (Utilities.l(1.0f - (max / nm.M(24.0f))) * 255.0f));
    }

    @Override
    public final void m0() {
        super.m0();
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
        yv7 f = yv7.f(this.a);
        f.b(this, yv7.V2);
        f.b(this, yv7.G0);
        f.b(this, yv7.N);
        f.b(this, yv7.U0);
    }

    @Override
    public final void onBackPressed() {
        if (this.o2.S()) {
            return;
        }
        super.onBackPressed();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yv7 f = yv7.f(this.a);
        f.n(this, yv7.V2);
        f.n(this, yv7.G0);
        f.n(this, yv7.N);
        f.n(this, yv7.U0);
    }
}
