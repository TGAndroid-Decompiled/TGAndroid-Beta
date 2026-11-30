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
public final class yx4 extends oy0 implements ap7 {
    public static yx4 s2;
    public final boolean S1;
    public final nj0 T1;
    public final ux4 U1;
    public final wx4 V1;
    public in2 W1;
    public in2 X1;
    public in2 Y1;
    public final LinkedHashMap Z1;
    public final d51 a2;
    public final ArrayList b2;
    public final HashMap c2;
    public final ArrayList d2;
    public final ArrayList e2;
    public final ArrayList f2;
    public final ArrayList g2;
    public final ArrayList h2;
    public ccc i2;
    public final boolean j2;
    public String k2;
    public int l2;
    public boolean m2;
    public int n2;
    public int o2;
    public final vna p2;
    public final yz4 q2;
    public final nx4 r2;

    public yx4(Context context, int i, boolean z, nj0 nj0Var, ux4 ux4Var, wx4 wx4Var, kqb kqbVar) {
        super(context, null, true, false, kqbVar);
        nj0 nj0Var2;
        boolean z2;
        boolean z3;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.Z1 = linkedHashMap;
        ArrayList arrayList = new ArrayList();
        this.b2 = arrayList;
        HashMap hashMap = new HashMap();
        this.c2 = hashMap;
        ArrayList arrayList2 = new ArrayList();
        this.d2 = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        this.e2 = arrayList3;
        this.f2 = new ArrayList();
        this.g2 = new ArrayList();
        this.h2 = new ArrayList();
        this.l2 = -1;
        this.r2 = new nx4(this, (byte) 0);
        this.a = i;
        this.S1 = z;
        if (ux4Var != null) {
            nj0Var2 = null;
        } else {
            nj0Var2 = nj0Var;
        }
        this.T1 = nj0Var2;
        this.U1 = ux4Var;
        this.V1 = wx4Var;
        this.u1 = 0.35f;
        int i2 = pqb.a7;
        t0(i2);
        L(i2);
        gl.C2(this.o1);
        this.v1 = false;
        eg0 eg0Var = new eg0(this.X0, new ou3(this, (byte) 28));
        l99 l99Var = this.n1;
        int i3 = this.u0;
        l99Var.setPadding(i3, 0, i3, 0);
        this.n1.u1();
        ic3 ic3Var = new ic3();
        ic3Var.m = false;
        ic3Var.C = false;
        ic3Var.o(t43.h);
        ic3Var.n(350L);
        this.n1.setItemAnimator(ic3Var);
        this.n1.setOnScrollListener(new cp2(this, (byte) 13));
        this.n1.addOnLayoutChangeListener(new rk1(this, (byte) 2));
        this.n1.setOnItemClickListener(new ir(this, wx4Var, ux4Var, (byte) 1));
        vna vnaVar = new vna(context, kqbVar);
        this.p2 = vnaVar;
        vnaVar.setBackButtonImage(2131231246);
        vnaVar.setTitle(K0());
        if (ux4Var != null) {
            vnaVar.setSubtitle(null);
        }
        vnaVar.setActionBarMenuOnItemClick(new tg2(this, (byte) 20));
        doa a = vnaVar.v().a(2, 2131232505);
        a.setContentDescription(sc6.M0(2131745556, null));
        a.N();
        a.C0 = new q10(this, (byte) 11);
        vnaVar.setSearchFieldHint(sc6.M0(2131745556, null));
        eg0Var.h((FrameLayout) this.b, this.n1, vnaVar, kqbVar);
        int i4 = this.u0;
        gl.w3(vnaVar, i4, 0, i4, 0);
        yz4 a2 = eg0Var.a(vnaVar);
        this.q2 = a2;
        vnaVar.setBackground(a2);
        this.X0.i(this.b);
        if (ux4Var != null) {
            int M = gl.M(72.0f);
            l99 l99Var2 = this.n1;
            int i5 = this.u0;
            l99Var2.setPadding(i5, 0, i5, M);
            this.n1.setClipToPadding(false);
            mz1 mz1Var = new mz1(context);
            mz1Var.setupColorKey(i2);
            mz1Var.setFadeZoneBottom(M);
            mz1Var.setFadeHeightBottom(gl.M(24.0f));
            ViewGroup viewGroup = this.b;
            int i6 = this.u0;
            viewGroup.addView(mz1Var, que.f(72.0f, -1, 80, i6, 0, i6, 0));
            d51 i7 = mqb.i(24, kqbVar, context, true);
            this.a2 = i7;
            i7.setShowZero(false);
            i7.i(ux4Var.b, false, true);
            i7.setOnClickListener(new vh3(this, (byte) 25));
            this.b.addView(i7, que.f(48.0f, -1, 80, gl.M(12.0f) + this.u0, 0, gl.M(12.0f) + this.u0, gl.M(12.0f)));
            i7.c(linkedHashMap.size(), false);
            i7.setEnabled(!linkedHashMap.isEmpty());
        }
        arrayList.addAll(uv2.r(i).f0);
        hashMap.putAll(uv2.r(i).h0);
        arrayList2.addAll(uv2.r(i).i0);
        arrayList3.addAll(ot6.d0(i).j1);
        if (!z && ux4Var == null && wx4Var == null) {
            z2 = true;
            on0.l(i, null, new ox4(this, (byte) 1));
            z3 = false;
            wza.v(i, false).U();
        } else {
            z2 = true;
            z3 = false;
        }
        this.j2 = z2;
        this.i2.O(z3);
    }

    public static boolean d1(Intent intent) {
        String lowerCase;
        String path;
        Uri data = intent.getData();
        if (data != null && data.getScheme() != null) {
            String scheme = data.getScheme();
            if (!scheme.equals("http") && !scheme.equals("https")) {
                if (scheme.equals("tg")) {
                    String uri = data.toString();
                    if (uri.startsWith("tg:premium_multigift") || uri.startsWith("tg://premium_multigift")) {
                        g1(false, null);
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
                    g1(false, null);
                    return true;
                }
            }
        }
        return false;
    }

    public static yx4 f1(e eVar, boolean z, nj0 nj0Var, ux4 ux4Var) {
        if (eVar != null && eVar.getContext() != null) {
            yx4 yx4Var = s2;
            if (yx4Var != null) {
                return yx4Var;
            }
            yx4 yx4Var2 = new yx4(eVar.getContext(), eVar.getCurrentAccount(), z, nj0Var, ux4Var, null, eVar.getResourceProvider());
            if (!gl.P1() && !gl.t1(eVar)) {
                yx4Var2.X(eVar);
            }
            eVar.showDialog(yx4Var2);
            s2 = yx4Var2;
            return yx4Var2;
        }
        return null;
    }

    public static yx4 g1(boolean z, nj0 nj0Var) {
        return f1(LaunchActivity.Q(), z, nj0Var, null);
    }

    public static void h1(nj0 nj0Var) {
        g1(true, nj0Var);
    }

    public static int j1(String str, ArrayList arrayList) {
        int i;
        if (arrayList.size() > 1) {
            arrayList.add(tac.C(null));
            i = gl.M(12.0f);
        } else {
            i = 0;
        }
        if (str != null) {
            arrayList.add(tac.u(str));
            return gl.M(40.0f) + i;
        }
        return i;
    }

    @Override
    public final void H() {
        super.H();
        s2 = null;
        gl.r(this.r2);
        if (this.l2 > 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.l2, true);
        }
        this.l2 = -1;
    }

    @Override
    public final k99 H0(l99 l99Var) {
        ccc cccVar = new ccc(l99Var, getContext(), this.a, 0, false, new vu4(this, (byte) 2), this.J0);
        this.i2 = cccVar;
        cccVar.r = false;
        return cccVar;
    }

    @Override
    public final CharSequence K0() {
        int i;
        ux4 ux4Var = this.U1;
        if (ux4Var != null) {
            return ux4Var.a;
        }
        wx4 wx4Var = this.V1;
        if (wx4Var != null) {
            return wx4Var.a;
        }
        if (this.S1) {
            i = 2131749370;
        } else {
            i = 2131749364;
        }
        return sc6.M0(i, null);
    }

    @Override
    public final void O0(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (size != this.n2) {
            this.n2 = size;
            this.o2 = 0;
        }
        int max = Math.max(this.o2, this.q1);
        this.o2 = max;
        this.q1 = max;
    }

    @Override
    public final void S0(Canvas canvas, View view) {
        k1();
        super.S0(canvas, view);
    }

    @Override
    public final void Z(Configuration configuration) {
        this.i2.O(false);
    }

    public final void Z0(ArrayList arrayList, HashSet hashSet) {
        ce7 s1 = ce7.s1(this.a);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            long n = fg3.n((TLRPC.Peer) obj);
            int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            if (i2 != 0 && hashSet.add(Long.valueOf(n))) {
                if (i2 < 0) {
                    TLRPC.Chat M0 = s1.M0(Long.valueOf(-n));
                    if (this.V1 != null && M0 != null && fd2.V(M0)) {
                        this.g2.add(M0);
                    }
                } else {
                    TLRPC.User X1 = s1.X1(Long.valueOf(n));
                    if (X1 != null) {
                        this.f2.add(X1);
                    }
                }
            }
        }
    }

    public final int a1(ArrayList arrayList, int i, String str, ArrayList arrayList2, String str2) {
        ux4 ux4Var;
        se3 se3Var;
        int size = arrayList2.size();
        boolean z = true;
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            TLRPC.User user = (TLRPC.User) obj;
            if (user != null && !user.bot && !cec.C(user.id) && ((ux4Var = this.U1) == null || (!user.self && !cec.z(user)))) {
                if (z) {
                    i2 += j1(str, arrayList);
                    z = false;
                }
                if (ux4Var != null) {
                    boolean containsKey = this.Z1.containsKey(Long.valueOf(user.id));
                    int i4 = tx4.b;
                    tac K = tac.K(tx4.class);
                    K.d = i;
                    K.y = user.id;
                    K.H = user;
                    K.e = containsKey;
                    arrayList.add(K);
                } else {
                    if (str2 == null && this.V1 == null) {
                        se3Var = new se3(this, user, (byte) 20);
                    } else {
                        se3Var = null;
                    }
                    int i5 = xx4.b;
                    tac K2 = tac.K(xx4.class);
                    K2.d = i;
                    K2.y = user.id;
                    K2.H = user;
                    K2.n = str2;
                    K2.E = se3Var;
                    arrayList.add(K2);
                }
                i2 += gl.M(56.0f);
            }
        }
        return i2;
    }

    public final in2 b1(int i, int i2) {
        Drawable mutate = getContext().getResources().getDrawable(i).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        in2 in2Var = new in2(pqb.K(gl.M(40.0f), i2), mutate);
        int M = gl.M(24.0f);
        int M2 = gl.M(24.0f);
        in2Var.e = M;
        in2Var.f = M2;
        return in2Var;
    }

    public final float c1() {
        float f = Float.MAX_VALUE;
        int i = 0;
        while (true) {
            l99 l99Var = this.n1;
            if (i < l99Var.getChildCount()) {
                View childAt = l99Var.getChildAt(i);
                int S = RecyclerView.S(childAt);
                if (S == 1) {
                    return l99Var.getY() + childAt.getY();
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

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.U2) {
            dismiss();
        } else if (i == ep7.N) {
            ArrayList arrayList = this.b2;
            if (arrayList.isEmpty()) {
                uv2 r = uv2.r(this.a);
                arrayList.addAll(r.f0);
                this.c2.putAll(r.h0);
                this.d2.addAll(r.i0);
                this.i2.O(true);
            }
        } else if (i == ep7.S0) {
            ArrayList arrayList2 = this.e2;
            if (arrayList2.isEmpty()) {
                arrayList2.addAll(ot6.d0(this.a).j1);
                this.i2.O(true);
            }
        } else if (i == ep7.E0) {
            this.i2.O(true);
        }
    }

    @Override
    public final void dismiss() {
        gl.u1(this.p2);
        super.dismiss();
    }

    public final void e1(String str) {
        if (TextUtils.equals(this.k2, str)) {
            return;
        }
        this.k2 = str;
        nx4 nx4Var = this.r2;
        gl.r(nx4Var);
        if (this.l2 > 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.l2, true);
        }
        this.l2 = -1;
        this.f2.clear();
        this.g2.clear();
        if (!TextUtils.isEmpty(this.k2)) {
            this.l2 = 0;
            gl.e3(nx4Var, 350L);
        }
        this.i2.O(true);
    }

    public final void i1(long j) {
        gl.u1(this.p2);
        gfc gfcVar = this.V1.e;
        if (gfcVar != null) {
            gfcVar.a(Long.valueOf(j));
        }
    }

    public final void k1() {
        float c1 = c1();
        if (c1 == Float.MAX_VALUE) {
            c1 = this.n1.getHeight();
        }
        float max = Math.max(0.0f, c1 - gl.m);
        this.p2.setTranslationY(max);
        this.q2.setAlpha((int) (Utilities.l(1.0f - (max / gl.M(24.0f))) * 255.0f));
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ep7 f = ep7.f(this.a);
        f.b(this, ep7.U2);
        f.b(this, ep7.E0);
        f.b(this, ep7.N);
        f.b(this, ep7.S0);
    }

    @Override
    public final void onBackPressed() {
        if (this.p2.E()) {
            return;
        }
        super.onBackPressed();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ep7 f = ep7.f(this.a);
        f.n(this, ep7.U2);
        f.n(this, ep7.E0);
        f.n(this, ep7.N);
        f.n(this, ep7.S0);
    }

    @Override
    public final void p0() {
        super.p0();
        if (this.W1 == null && this.X1 == null && this.Y1 == null) {
            return;
        }
        this.Y1 = null;
        this.X1 = null;
        this.W1 = null;
        this.i2.O(false);
    }
}
