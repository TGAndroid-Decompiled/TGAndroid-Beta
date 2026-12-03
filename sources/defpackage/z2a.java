package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.NumberTextView;
public abstract class z2a extends woc implements tj4, as7, um5 {
    public w2a A0;
    public boolean B0;
    public final HashMap C0;
    public final ArrayList D0;
    public r7 E0;
    public r7 F0;
    public r7 G0;
    public r7 H0;
    public r6 I0;
    public l1a J0;
    public final int K0;
    public boolean L0;
    public final sl3 M0;
    public String N0;
    public kj4 O0;
    public final uj4 P0;
    public int Q0;
    public boolean R0;
    public final vu2 S0;
    public final psa T0;
    public final int U0;
    public int V0;
    public final zn0 W;
    public final long W0;
    public int X0;
    public int Y0;
    public hea Z0;
    public final FrameLayout a0;
    public jm0 a1;
    public final s1a b0;
    public final m2a c0;
    public final zd3 d0;
    public final s2a e0;
    public final w86 f0;
    public final qb9 g0;
    public boolean h0;
    public final FrameLayout i0;
    public final m2a j0;
    public final w86 k0;
    public final mc9 l0;
    public final u2a m0;
    public final FrameLayout n0;
    public final m2a o0;
    public final w86 p0;
    public final mc9 q0;
    public final n2a r0;
    public final so8 s0;
    public boolean t0;
    public final FrameLayout u0;
    public final m2a v0;
    public final w86 w0;
    public final mc9 x0;
    public final q2a y0;
    public ImageView z0;

    public z2a(Activity activity, sl3 sl3Var, int i, int i2, int i3, long j, vu2 vu2Var) {
        super(activity, null);
        int i4;
        int i5;
        int i6;
        int i7;
        this.t0 = false;
        this.C0 = new HashMap();
        this.D0 = new ArrayList();
        int i8 = ygc.t0;
        this.K0 = i8;
        this.V0 = 0;
        this.U0 = i3;
        this.W0 = j;
        this.M0 = sl3Var;
        this.S0 = vu2Var;
        zd3 zd3Var = new zd3();
        this.d0 = zd3Var;
        zd3Var.c = (short) 150;
        zd3Var.e = (short) 350;
        zd3Var.f = (short) 0;
        zd3Var.g = (short) 0;
        zd3Var.d = (short) 0;
        zd3Var.i = new OvershootInterpolator(1.1f);
        zd3Var.o = k63.h;
        zk3 zk3Var = (zk3) this;
        this.e0 = new s2a(zk3Var, activity, sl3Var, i, i2, zd3Var, sl3Var.G, sl3Var, activity);
        if (i2 == 15) {
            ArrayList o3 = sl3Var.o3(i8, i2, i3, true);
            ArrayList arrayList = new ArrayList();
            for (int i9 = 0; i9 < o3.size(); i9 = t5f.c(i9, 1, ((TLRPC.Dialog) o3.get(i9)).id, arrayList)) {
            }
            this.e0.r0 = arrayList;
        }
        this.T0 = (psa) sl3Var.getFragmentView();
        s1a s1aVar = new s1a((byte) 1, activity, zk3Var);
        this.b0 = s1aVar;
        s1aVar.setItemAnimator(this.d0);
        s1aVar.setPivotY(0.0f);
        s1aVar.setClipToPadding(false);
        s1aVar.setAdapter(this.e0);
        s1aVar.setVerticalScrollBarEnabled(true);
        s1aVar.setInstantClick(true);
        if (qf6.a0) {
            i4 = 1;
        } else {
            i4 = 2;
        }
        s1aVar.setVerticalScrollbarPosition(i4);
        w86 w86Var = new w86(1, false);
        this.f0 = w86Var;
        s1aVar.setLayoutManager(w86Var);
        s1aVar.X1 = true;
        s1aVar.Y1 = false;
        s1aVar.setOnScrollListener(new o2a(zk3Var, sl3Var, (byte) 2));
        s1aVar.H0(new d1a(zk3Var, (byte) 4));
        uj4 uj4Var = new uj4(this.M0);
        this.P0 = uj4Var;
        su suVar = uj4Var.b;
        suVar.setClipToPadding(false);
        suVar.j(new r2a(zk3Var, (byte) 1));
        suVar.H0(new d1a(zk3Var, (byte) 4));
        uj4Var.setUiCallback(this);
        uj4Var.setVisibility(8);
        uj4Var.setChatPreviewDelegate(vu2Var);
        mn4 mn4Var = new mn4(activity, null);
        mn4Var.setViewType(1);
        m2a m2aVar = new m2a(zk3Var, activity, mn4Var, (byte) 2);
        this.c0 = m2aVar;
        m2aVar.d.setText(qf6.M0(2131747885, null));
        m2aVar.e.setVisibility(8);
        m2aVar.setVisibility(8);
        m2aVar.addView(mn4Var, 0);
        m2aVar.e(true, false);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.a0 = frameLayout;
        frameLayout.addView(m2aVar);
        frameLayout.addView(s1aVar);
        frameLayout.addView(uj4Var);
        s1aVar.setEmptyView(m2aVar);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.i0 = frameLayout2;
        t2a t2aVar = new t2a(zk3Var);
        t2aVar.m = false;
        t2aVar.C = false;
        k63 k63Var = k63.h;
        t2aVar.o(k63Var);
        t2aVar.n(350L);
        mc9 mc9Var = new mc9(activity, null);
        this.l0 = mc9Var;
        mc9Var.setItemAnimator(t2aVar);
        mc9Var.setPivotY(0.0f);
        mc9Var.setVerticalScrollBarEnabled(true);
        mc9Var.setInstantClick(true);
        if (qf6.a0) {
            i5 = 1;
        } else {
            i5 = 2;
        }
        mc9Var.setVerticalScrollbarPosition(i5);
        w86 w86Var2 = new w86(1, false);
        this.k0 = w86Var2;
        mc9Var.setLayoutManager(w86Var2);
        mc9Var.X1 = true;
        mc9Var.Y1 = false;
        mc9Var.setClipToPadding(false);
        mn4 mn4Var2 = new mn4(activity, null);
        mn4Var2.setViewType(1);
        m2a m2aVar2 = new m2a(zk3Var, activity, mn4Var2, (byte) 3);
        this.j0 = m2aVar2;
        m2aVar2.d.setText(qf6.M0(2131747885, null));
        m2aVar2.e.setVisibility(8);
        m2aVar2.setVisibility(8);
        m2aVar2.addView(mn4Var2, 0);
        m2aVar2.e(true, false);
        frameLayout2.addView(m2aVar2);
        frameLayout2.addView(mc9Var);
        mc9Var.setEmptyView(m2aVar2);
        u2a u2aVar = new u2a(zk3Var, mc9Var, activity, this.K0, i3, sl3Var);
        this.m0 = u2aVar;
        mc9Var.setAdapter(u2aVar);
        mc9Var.setOnScrollListener(new o2a(zk3Var, sl3Var, (byte) 3));
        mc9Var.H0(new d1a(zk3Var, (byte) 4));
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.n0 = frameLayout3;
        l2a l2aVar = new l2a(zk3Var);
        l2aVar.m = false;
        l2aVar.C = false;
        l2aVar.o(k63Var);
        l2aVar.n(350L);
        mc9 mc9Var2 = new mc9(activity, null);
        this.q0 = mc9Var2;
        mc9Var2.setItemAnimator(l2aVar);
        mc9Var2.setPivotY(0.0f);
        mc9Var2.setClipToPadding(false);
        mc9Var2.setVerticalScrollBarEnabled(true);
        mc9Var2.setInstantClick(true);
        if (qf6.a0) {
            i6 = 1;
        } else {
            i6 = 2;
        }
        mc9Var2.setVerticalScrollbarPosition(i6);
        w86 w86Var3 = new w86(1, false);
        this.p0 = w86Var3;
        mc9Var2.setLayoutManager(w86Var3);
        mc9Var2.X1 = true;
        mc9Var2.Y1 = false;
        mn4 mn4Var3 = new mn4(activity, null);
        mn4Var3.setViewType(1);
        m2a m2aVar3 = new m2a(zk3Var, activity, mn4Var3, (byte) 0);
        this.o0 = m2aVar3;
        m2aVar3.d.setText(qf6.M0(2131747885, null));
        m2aVar3.e.setVisibility(8);
        m2aVar3.setVisibility(8);
        m2aVar3.addView(mn4Var3, 0);
        m2aVar3.e(true, false);
        frameLayout3.addView(m2aVar3);
        frameLayout3.addView(mc9Var2);
        mc9Var2.setEmptyView(m2aVar3);
        n2a n2aVar = new n2a(zk3Var, mc9Var2, activity, this.K0, i3);
        this.r0 = n2aVar;
        mc9Var2.setAdapter(n2aVar);
        mc9Var2.setOnScrollListener(new o2a(zk3Var, sl3Var, (byte) 0));
        mc9Var2.H0(new d1a(zk3Var, (byte) 4));
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.u0 = frameLayout4;
        p2a p2aVar = new p2a(zk3Var);
        p2aVar.m = false;
        p2aVar.C = false;
        p2aVar.o(k63Var);
        p2aVar.n(350L);
        mc9 mc9Var3 = new mc9(activity, null);
        this.x0 = mc9Var3;
        mc9Var3.setItemAnimator(p2aVar);
        mc9Var3.setPivotY(0.0f);
        mc9Var3.setVerticalScrollBarEnabled(true);
        mc9Var3.setInstantClick(true);
        if (qf6.a0) {
            i7 = 1;
        } else {
            i7 = 2;
        }
        mc9Var3.setVerticalScrollbarPosition(i7);
        w86 w86Var4 = new w86(1, false);
        this.w0 = w86Var4;
        mc9Var3.setLayoutManager(w86Var4);
        mc9Var3.X1 = true;
        mc9Var3.Y1 = false;
        mc9Var3.setClipToPadding(false);
        mn4 mn4Var4 = new mn4(activity, null);
        mn4Var4.setViewType(1);
        m2a m2aVar4 = new m2a(zk3Var, activity, mn4Var4, (byte) 1);
        this.v0 = m2aVar4;
        m2aVar4.d.setText(qf6.M0(2131747885, null));
        m2aVar4.e.setVisibility(8);
        m2aVar4.setVisibility(8);
        m2aVar4.addView(mn4Var4, 0);
        m2aVar4.e(true, false);
        frameLayout4.addView(m2aVar4);
        frameLayout4.addView(mc9Var3);
        mc9Var3.setEmptyView(m2aVar4);
        q2a q2aVar = new q2a(zk3Var, mc9Var3, activity, this.K0);
        this.y0 = q2aVar;
        mc9Var3.setAdapter(q2aVar);
        mc9Var3.setOnScrollListener(new o2a(zk3Var, sl3Var, (byte) 1));
        mc9Var3.H0(new d1a(zk3Var, (byte) 4));
        this.g0 = new qb9(s1aVar, true);
        so8 so8Var = new so8(activity, sl3Var);
        this.s0 = so8Var;
        qfc qfcVar = so8Var.c;
        qfcVar.setClipToPadding(false);
        qfcVar.j(new r2a(zk3Var, (byte) 0));
        qfcVar.H0(new d1a(zk3Var, (byte) 4));
        zn0 zn0Var = new zn0(zk3Var);
        this.W = zn0Var;
        setAdapter(zn0Var);
    }

    public static cw1 L(int i, u87 u87Var) {
        Bundle bundle = new Bundle();
        long B0 = u87.B0(u87Var.k);
        if (vh3.B(B0)) {
            bundle.putInt("enc_id", (int) (B0 & 4294967295L));
        } else if (vh3.D(B0)) {
            bundle.putLong("user_id", B0);
        } else {
            TLRPC.Chat M0 = ah7.s1(k5.a(i).a).M0(Long.valueOf(-B0));
            if (M0 != null && M0.migrated_to != null) {
                bundle.putLong("migrated_to", B0);
                B0 = -M0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -B0);
        }
        bundle.putInt("message_id", u87Var.f1());
        return new cw1(bundle);
    }

    public static void P(FrameLayout frameLayout, mc9 mc9Var, int i, int i2, boolean z) {
        frameLayout.setClipToPadding(false);
        frameLayout.setPadding(0, i, 0, i2);
        if (z) {
            mc9Var.x1(0, i, 0, i2);
        } else {
            mc9Var.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) mc9Var.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
    }

    public final void K() {
        if (this.t0) {
            int i = 0;
            this.t0 = false;
            R();
            moc mocVar = this.N;
            if (mocVar != null && mocVar.getCurrentTabId() != 0) {
                this.N.e(0, 0);
            }
            s2a s2aVar = this.e0;
            if (s2aVar != null) {
                String str = this.N0;
                int i2 = 0;
                while (true) {
                    ArrayList arrayList = this.D0;
                    if (i2 >= arrayList.size()) {
                        break;
                    } else if (((kk4) arrayList.get(i2)).d == 7) {
                        i = 1;
                        break;
                    } else {
                        i2++;
                    }
                }
                s2aVar.T(i, str);
            }
        }
    }

    public final int M(int i) {
        int i2 = 0;
        while (true) {
            zn0 zn0Var = this.W;
            ArrayList arrayList = (ArrayList) zn0Var.b;
            if (i2 < ((ArrayList) zn0Var.b).size()) {
                if (((y2a) arrayList.get(i2)).a == 3 && ((y2a) arrayList.get(i2)).b == i) {
                    return i2;
                }
                i2++;
            } else {
                return -1;
            }
        }
    }

    public final boolean N() {
        int i = this.K0;
        if (!ygc.h(i).p() && !ah7.s1(i).N3()) {
            for (u87 u87Var : this.C0.values()) {
                if (u87Var.F0() != null && u87Var.F0().size >= 157286400) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void O(View view, int i, String str, boolean z) {
        long j;
        long j2;
        boolean z2;
        boolean z3;
        m2a m2aVar;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        long j3;
        boolean isEmpty = TextUtils.isEmpty(str);
        m2a m2aVar2 = this.c0;
        if (isEmpty) {
            m2aVar2.e.setVisibility(8);
        } else {
            m2aVar2.e.setVisibility(0);
            m2aVar2.e.setText(qf6.a0(null, null, 2131747883, str));
        }
        s2a s2aVar = this.e0;
        bl3 bl3Var = s2aVar.V;
        if (bl3Var != null) {
            j = bl3Var.a();
        } else {
            j = 0;
        }
        if (i == 0) {
            j2 = 0;
        } else {
            j2 = j;
        }
        int i2 = 0;
        int i3 = 0;
        long j4 = 0;
        long j5 = 0;
        while (true) {
            ArrayList arrayList = this.D0;
            if (i2 >= arrayList.size()) {
                break;
            }
            kk4 kk4Var = (kk4) arrayList.get(i2);
            byte b = kk4Var.d;
            if (b == 4) {
                TLObject tLObject = kk4Var.f;
                if (tLObject instanceof TLRPC.User) {
                    j3 = ((TLRPC.User) tLObject).id;
                } else if ((tLObject instanceof TLRPC.Chat) && !oe2.Y((TLRPC.Chat) tLObject)) {
                    j3 = -((TLRPC.Chat) kk4Var.f).id;
                }
                j2 = j3;
            } else if (b == 6) {
                ik4 ik4Var = kk4Var.g;
                long j6 = ik4Var.b;
                j5 = ik4Var.c;
                j4 = j6;
            } else if (b == 7) {
                i3 = 1;
            }
            i2++;
        }
        q2a q2aVar = this.y0;
        q2aVar.getClass();
        if (zi5.Y(str, null) == null) {
            K();
        }
        if (view == this.i0) {
            ah7.s1(this.K0).L0(0L);
            u2a u2aVar = this.m0;
            mc9 mc9Var = u2aVar.d;
            ArrayList arrayList2 = u2aVar.T;
            ArrayList arrayList3 = u2aVar.U;
            ArrayList arrayList4 = u2aVar.V;
            cf3 cf3Var = u2aVar.f0;
            u2aVar.X();
            if (!TextUtils.equals(str, u2aVar.e0)) {
                u2aVar.e0 = str;
                pl.r(cf3Var);
                boolean isEmpty2 = TextUtils.isEmpty(u2aVar.e0);
                ArrayList arrayList5 = u2aVar.S;
                if (isEmpty2) {
                    arrayList5.clear();
                    arrayList4.clear();
                    arrayList3.clear();
                    arrayList2.clear();
                    u2aVar.O(true);
                    u2aVar.d0++;
                    z9 = false;
                    u2aVar.Z = false;
                    u2aVar.a0 = false;
                    u2aVar.b0 = false;
                    u2aVar.c0 = 0;
                    if (mc9Var != null) {
                        mc9Var.z0(0);
                    }
                } else {
                    arrayList5.clear();
                    arrayList4.clear();
                    arrayList3.clear();
                    arrayList2.clear();
                    pl.f3(cf3Var, 1000L);
                    u2aVar.Z = true;
                    u2aVar.a0 = true;
                    u2aVar.O(true);
                    if (mc9Var != null) {
                        z9 = false;
                        mc9Var.z0(0);
                    }
                }
                this.j0.b(this.Q0, z9);
            }
            z9 = false;
            this.j0.b(this.Q0, z9);
        } else if (view == this.n0) {
            n2a n2aVar = this.r0;
            mc9 mc9Var2 = n2aVar.d;
            fm3 fm3Var = n2aVar.i0;
            if (TextUtils.equals(str, n2aVar.h0)) {
                z8 = false;
            } else {
                n2aVar.h0 = str;
                pl.r(fm3Var);
                boolean isEmpty3 = TextUtils.isEmpty(n2aVar.h0);
                ArrayList arrayList6 = n2aVar.W;
                if (isEmpty3) {
                    arrayList6.clear();
                    n2aVar.O(true);
                    n2aVar.g0++;
                    z8 = false;
                    n2aVar.c0 = false;
                    n2aVar.d0 = false;
                    n2aVar.e0 = false;
                    n2aVar.f0 = 0;
                    if (mc9Var2 != null) {
                        mc9Var2.z0(0);
                    }
                } else {
                    z8 = false;
                    arrayList6.clear();
                    pl.f3(fm3Var, 1000L);
                    n2aVar.c0 = true;
                    n2aVar.d0 = true;
                    n2aVar.O(true);
                    if (mc9Var2 != null) {
                        mc9Var2.z0(0);
                    }
                }
            }
            this.o0.b(this.Q0, z8);
            if (TextUtils.isEmpty(str)) {
                n2aVar.W();
            }
        } else {
            so8 so8Var = this.s0;
            if (view == so8Var) {
                qfc qfcVar = so8Var.c;
                ArrayList arrayList7 = so8Var.n;
                if (!TextUtils.equals(so8Var.x, str)) {
                    if (so8Var.L >= 0) {
                        ConnectionsManager.getInstance(so8Var.b).cancelRequest(so8Var.L, true);
                        so8Var.L = -1;
                    }
                    so8Var.w = false;
                    so8Var.I.setLoading(false);
                    so8Var.x = str;
                    if (TextUtils.isEmpty(str)) {
                        so8Var.r = 0;
                        z7 = true;
                        so8Var.M++;
                        so8Var.s = false;
                        arrayList7.clear();
                        so8Var.a(false);
                    } else {
                        z7 = true;
                        so8Var.b(str);
                        so8Var.r = 0;
                        so8Var.M++;
                        so8Var.s = false;
                        arrayList7.clear();
                    }
                    so8Var.d();
                    qfcVar.z0(0);
                    qfcVar.g3.O(z7);
                }
            } else if (view == this.u0) {
                if (zi5.Y(str, null) != null) {
                    if (z) {
                        this.w0.g1(0, 0);
                    }
                    q2aVar.Z(str);
                    this.v0.b(this.Q0, false);
                }
            } else if (view == this.a0) {
                int i4 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                uj4 uj4Var = this.P0;
                if ((i4 == 0 && this.W0 == 0 && j4 == 0 && j5 == 0) || j != 0) {
                    this.L0 = false;
                    s2aVar.T(i3, str);
                    s2aVar.B0 = this.O0;
                    uj4Var.animate().setListener(null).cancel();
                    uj4Var.i(null, false);
                    if (z) {
                        if (s2aVar.E0 > 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        m2aVar2.e(!z5, false);
                        if (s2aVar.E0 > 0) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        m2aVar2.e(z6, false);
                    } else if (!s2aVar.M()) {
                        if (s2aVar.E0 > 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        m2aVar2.e(z4, true);
                    }
                    if (z) {
                        uj4Var.setVisibility(8);
                    } else if (uj4Var.getVisibility() != 8) {
                        uj4Var.animate().alpha(0.0f).setListener(new rb9(this, (byte) 5)).setDuration(150L).start();
                    }
                    uj4Var.setTag(null);
                    m2aVar = m2aVar2;
                } else {
                    boolean z10 = true;
                    uj4Var.setTag(1);
                    uj4Var.i(this.O0, false);
                    uj4Var.animate().setListener(null).cancel();
                    if (z) {
                        uj4Var.setVisibility(0);
                        uj4Var.setAlpha(1.0f);
                        z3 = z;
                    } else {
                        if (uj4Var.getVisibility() != 0) {
                            uj4Var.setVisibility(0);
                            uj4Var.setAlpha(0.0f);
                        } else {
                            z10 = z;
                        }
                        uj4Var.animate().alpha(1.0f).setDuration(150L).start();
                        z3 = z10;
                    }
                    m2aVar = m2aVar2;
                    this.P0.h(j2, this.W0, j4, j5, null, i3, str, z3);
                    m2aVar.setVisibility(8);
                }
                m2aVar.b(this.Q0, false);
                uj4Var.c.b(this.Q0, false);
            } else {
                boolean z11 = i3;
                long j7 = j4;
                long j8 = j5;
                if (view instanceof uj4) {
                    uj4 uj4Var2 = (uj4) view;
                    if (j != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    uj4Var2.setUseFromUserAsAvatar(z2);
                    uj4Var2.c.b(this.Q0, false);
                    uj4Var2.h(j2, this.W0, j7, j8, mk4.k3[((y2a) ((ArrayList) this.W.b).get(i)).b], z11, str, z);
                } else if (view instanceof l1a) {
                    l1a l1aVar = (l1a) view;
                    l1aVar.a.b(this.Q0, false);
                    l1aVar.L = str;
                    l1aVar.d(false);
                }
            }
        }
    }

    public final void Q(boolean z) {
        lc9 lc9Var;
        lc9 lc9Var2;
        lc9 lc9Var3;
        int i;
        boolean z2;
        int i2;
        int i3;
        bl3 bl3Var;
        int i4;
        if (this.B0 != z) {
            sl3 sl3Var = this.M0;
            if (z) {
                if (!sl3Var.getActionBar().B()) {
                    if (!sl3Var.getActionBar().f("search_view_pager")) {
                        this.I0 = sl3Var.getActionBar().t("search_view_pager");
                        if (sl3Var.X) {
                            ImageView imageView = new ImageView(getContext());
                            this.z0 = imageView;
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            this.z0.setImageDrawable(new ee0(true));
                            uub.s(this.z0, wtb.y8, null, PorterDuff.Mode.MULTIPLY);
                            ImageView imageView2 = this.z0;
                            int i5 = wtb.z8;
                            uub.R(imageView2, wtb.f0(wtb.w0(null, i5, false), 1, -1), null, uub.M(i5), null);
                            this.z0.setOnClickListener(new xs8(this, (byte) 18));
                            this.I0.addView(this.z0, sye.p(54, 54, 0.0f, 16));
                        }
                        ?? numberTextView = new NumberTextView(this.I0.getContext());
                        this.A0 = numberTextView;
                        numberTextView.setTextSize(18);
                        this.A0.setTypeface(pl.o());
                        w2a w2aVar = this.A0;
                        int i6 = wtb.y8;
                        dx9 dx9Var = new dx9((byte) 18);
                        dx9 dx9Var2 = new dx9((byte) 19);
                        int P = uub.P(i6, -1, 0, 0.0f, null);
                        dx9Var2.a(P, w2aVar);
                        oub w = uub.w(101, w2aVar);
                        w.c(i6, -1, 0, 0.0f, null);
                        w.n = dx9Var;
                        w.o = dx9Var2;
                        w.m = false;
                        w.g = P;
                        r6 r6Var = this.I0;
                        w2a w2aVar2 = this.A0;
                        if (sl3Var.X) {
                            i4 = 18;
                        } else {
                            i4 = 72;
                        }
                        r6Var.addView(w2aVar2, sye.m(1.0f, 0, -1, i4, 0, 0));
                        this.A0.setOnTouchListener(new e12((byte) 23));
                        r7 h = this.I0.h(203, 2131230882, pl.M(54.0f), qf6.M0(2131754796, null));
                        this.E0 = h;
                        if (h.getIconView() != null) {
                            uub.s(this.E0.getIconView(), i6, null, PorterDuff.Mode.SRC_IN);
                        }
                        this.F0 = this.I0.h(200, 2131232232, pl.M(54.0f), qf6.M0(2131754873, null));
                        this.G0 = this.I0.h(201, 2131232173, pl.M(54.0f), qf6.M0(2131750539, null));
                        this.H0 = this.I0.h(202, 2131232116, pl.M(54.0f), qf6.M0(2131751555, null));
                    }
                } else {
                    return;
                }
            }
            if (this.A0 != null) {
                s2a s2aVar = this.e0;
                if (s2aVar != null && (bl3Var = s2aVar.V) != null && bl3Var.a() != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.A0.getLayoutParams();
                if (sl3Var.X) {
                    i2 = 18;
                } else {
                    i2 = 72;
                }
                if (z2) {
                    i3 = 56;
                } else {
                    i3 = 0;
                }
                marginLayoutParams.leftMargin = pl.M(i2 + i3);
                w2a w2aVar3 = this.A0;
                w2aVar3.setLayoutParams(w2aVar3.getLayoutParams());
            }
            if (sl3Var.getActionBar().getBackButton() != null && (sl3Var.getActionBar().getBackButton().getDrawable() instanceof g67)) {
                ee0 ee0Var = new ee0(false);
                sl3Var.getActionBar().setBackButtonDrawable(ee0Var);
                ee0Var.setColorFilter(null);
            }
            this.B0 = z;
            HashMap hashMap = this.C0;
            if (z) {
                pl.v1(sl3Var.getParentActivity().getCurrentFocus());
                sl3Var.getActionBar().V(null, null);
                this.A0.a(hashMap.size(), false);
                r7 r7Var = this.E0;
                if (N()) {
                    i = 0;
                } else {
                    i = 8;
                }
                r7Var.setVisibility(i);
                this.F0.setVisibility(0);
                this.G0.setVisibility(0);
                this.H0.setVisibility(0);
                return;
            }
            sl3Var.getActionBar().A();
            hashMap.clear();
            for (int i7 = 0; i7 < getChildCount(); i7++) {
                if ((getChildAt(i7) instanceof uj4) && (lc9Var3 = ((uj4) getChildAt(i7)).d) != null) {
                    lc9Var3.f();
                }
                if (getChildAt(i7) instanceof l1a) {
                    ((l1a) getChildAt(i7)).d(true);
                }
            }
            uj4 uj4Var = this.P0;
            if (uj4Var != null && (lc9Var2 = uj4Var.d) != null) {
                lc9Var2.f();
            }
            SparseArray sparseArray = this.h;
            int size = sparseArray.size();
            for (int i8 = 0; i8 < size; i8++) {
                View view = (View) sparseArray.valueAt(i8);
                if ((view instanceof uj4) && (lc9Var = ((uj4) view).d) != null) {
                    lc9Var.f();
                }
            }
        }
    }

    public final void R() {
        this.W.l();
        l(false);
        moc mocVar = this.N;
        if (mocVar != null) {
            mocVar.y.f();
        }
    }

    @Override
    public final void a(nkb nkbVar, RectF rectF) {
        nkbVar.b = true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = es7.g3;
        boolean z = false;
        u2a u2aVar = this.m0;
        if (i == i3) {
            if (ah7.s1(this.K0).L0(0L) != null) {
                z = true;
            }
            this.j0.e(z, true);
            u2aVar.X();
            u2aVar.O(true);
        } else if (i != es7.y1 && i != es7.r) {
            if (i == es7.V0) {
                this.r0.O(true);
            } else if (i == es7.A5) {
                Object obj = objArr[0];
                q2a q2aVar = this.y0;
                if (obj == q2aVar.T) {
                    q2aVar.O(true);
                }
            }
        } else {
            u2aVar.X();
            u2aVar.O(true);
        }
    }

    @Override
    public final void e(Canvas canvas, RectF rectF) {
        View[] viewPages = getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                FrameLayout frameLayout = this.a0;
                mc9 mc9Var = null;
                if (view != null) {
                    if (view == frameLayout) {
                        mc9Var = this.b0;
                    } else if (view == this.i0) {
                        mc9Var = this.l0;
                    } else if (view == this.n0) {
                        mc9Var = this.q0;
                    } else if (view == this.u0) {
                        mc9Var = this.x0;
                    } else {
                        l1a l1aVar = this.J0;
                        if (view == l1aVar) {
                            mc9Var = l1aVar.b;
                        } else {
                            so8 so8Var = this.s0;
                            if (view == so8Var) {
                                mc9Var = so8Var.c;
                            } else if (view instanceof uj4) {
                                mc9Var = ((uj4) view).b;
                            }
                        }
                    }
                }
                if (mc9Var != null) {
                    sl0.a(mc9Var, canvas, rectF, mc9Var, this);
                }
                if (view == frameLayout) {
                    uj4 uj4Var = this.P0;
                    if (uj4Var.getVisibility() == 0) {
                        su suVar = uj4Var.b;
                        sl0.a(suVar, canvas, rectF, suVar, this);
                    }
                }
            }
        }
    }

    @Override
    public final boolean f(mj4 mj4Var) {
        return this.C0.containsKey(mj4Var);
    }

    public r6 getActionMode() {
        return this.I0;
    }

    public ArrayList<kk4> getCurrentSearchFilters() {
        return this.D0;
    }

    public l1a getDownloadsContainer() {
        return this.J0;
    }

    public int getFolderId() {
        return this.U0;
    }

    @Override
    public long getManualScrollDuration() {
        return 320L;
    }

    public r7 getSpeedItem() {
        return this.E0;
    }

    public voc getTabsView() {
        return this.N;
    }

    @Override
    public final void i() {
        Q(true);
    }

    @Override
    public final void i0(u87 u87Var) {
        this.M0.presentFragment(L(this.K0, u87Var));
        Q(false);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        hea heaVar = this.Z0;
        if (heaVar != null) {
            heaVar.a();
            this.Z0 = null;
        }
        hea heaVar2 = new hea(es7.f(this.K0), this);
        heaVar2.b(es7.g3);
        heaVar2.b(es7.y1);
        heaVar2.b(es7.r);
        heaVar2.b(es7.V0);
        heaVar2.b(es7.A5);
        this.Z0 = heaVar2;
        this.h0 = true;
        u2a u2aVar = this.m0;
        if (u2aVar != null) {
            u2aVar.O(false);
        }
        n2a n2aVar = this.r0;
        if (n2aVar != null) {
            n2aVar.O(false);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.h0 = false;
        hea heaVar = this.Z0;
        if (heaVar != null) {
            heaVar.a();
            this.Z0 = null;
        }
    }

    @Override
    public final void p() {
        this.T0.L();
    }

    @Override
    public final void r(View view, View view2, int i, int i2) {
        boolean z;
        s2a s2aVar = this.e0;
        uj4 uj4Var = this.P0;
        if (i == 0) {
            if (uj4Var.getVisibility() == 0) {
                uj4Var.i(this.O0, false);
                s2aVar.B0 = null;
            } else {
                uj4Var.i(null, false);
                kj4 kj4Var = this.O0;
                s2aVar.B0 = kj4Var;
                if (kj4Var != null) {
                    ((xi3) kj4Var).i(false, null, s2aVar.z0, s2aVar.A0);
                }
            }
        } else if (view instanceof uj4) {
            if (i2 == 0 && uj4Var.getVisibility() != 0) {
                z = true;
            } else {
                z = false;
            }
            ((uj4) view).i(this.O0, z);
        }
        if (view2 instanceof uj4) {
            ((uj4) view2).i(null, false);
            return;
        }
        s2aVar.B0 = null;
        uj4Var.i(null, false);
    }

    @Override
    public final void s(u87 u87Var, View view, int i) {
        boolean z;
        int i2;
        int i3;
        mj4 mj4Var = new mj4(u87Var.f1(), u87.B0(u87Var.k));
        HashMap hashMap = this.C0;
        if (hashMap.containsKey(mj4Var)) {
            hashMap.remove(mj4Var);
        } else if (hashMap.size() < 100) {
            hashMap.put(mj4Var, u87Var);
        } else {
            return;
        }
        int i4 = 0;
        if (hashMap.size() == 0) {
            Q(false);
        } else {
            this.A0.a(hashMap.size(), true);
            r7 r7Var = this.F0;
            if (r7Var != null) {
                if (hashMap.size() == 1) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                r7Var.setVisibility(i3);
            }
            if (this.E0 != null) {
                boolean N = N();
                if (N) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                if (this.E0.getVisibility() != i2) {
                    this.E0.setVisibility(i2);
                    AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) this.E0.getIconView().getDrawable();
                    uub.x(this, animatedVectorDrawable, wtb.y8, null, PorterDuff.Mode.SRC_IN);
                    if (N) {
                        animatedVectorDrawable.start();
                    } else {
                        animatedVectorDrawable.reset();
                    }
                }
            }
            if (this.H0 != null) {
                Iterator it = hashMap.keySet().iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (!((u87) hashMap.get((mj4) it.next())).Q) {
                            z = false;
                            break;
                        }
                    } else {
                        z = true;
                        break;
                    }
                }
                r7 r7Var2 = this.H0;
                if (!z) {
                    i4 = 8;
                }
                r7Var2.setVisibility(i4);
            }
        }
        if (view instanceof oka) {
            ((oka) view).b(hashMap.containsKey(mj4Var), true);
        } else if (view instanceof zoa) {
            ((zoa) view).b(i, hashMap.containsKey(mj4Var), true);
        } else if (view instanceof rka) {
            ((rka) view).f(hashMap.containsKey(mj4Var), true);
        } else if (view instanceof kka) {
            ((kka) view).e(hashMap.containsKey(mj4Var), true);
        } else if (view instanceof ty2) {
            ((ty2) view).c(hashMap.containsKey(mj4Var), true);
        } else if (view instanceof nh3) {
            ((nh3) view).e0(hashMap.containsKey(mj4Var), true);
        }
    }

    public void setBlurredBackgroundDrawableFactory(jm0 jm0Var) {
        this.a1 = jm0Var;
    }

    public void setFilteredSearchViewDelegate(kj4 kj4Var) {
        this.O0 = kj4Var;
    }

    public void setKeyboardHeight(int i) {
        boolean z;
        this.Q0 = i;
        if (getVisibility() == 0 && getAlpha() > 0.0f) {
            z = true;
        } else {
            z = false;
        }
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            if (getChildAt(i2) instanceof uj4) {
                ((uj4) getChildAt(i2)).c.b(i, z);
            } else if (getChildAt(i2) == this.a0) {
                this.c0.b(i, z);
                this.P0.c.b(i, z);
            } else if (getChildAt(i2) instanceof l1a) {
                ((l1a) getChildAt(i2)).a.b(i, z);
            } else if (getChildAt(i2) == this.i0) {
                this.j0.b(i, z);
            }
        }
    }

    @Override
    public void setPosition(int i) {
        if (i < 0) {
            return;
        }
        super.setPosition(i);
        this.h.clear();
        moc mocVar = this.N;
        if (mocVar != null) {
            mocVar.g(1.0f, i);
        }
        invalidate();
    }

    @Override
    public final boolean x0() {
        return this.B0;
    }
}
