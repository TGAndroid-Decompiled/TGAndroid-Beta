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
public abstract class zz9 extends mlc implements uh4, ap7, xj5 {
    public wz9 A0;
    public boolean B0;
    public final HashMap C0;
    public final ArrayList D0;
    public r7 E0;
    public r7 F0;
    public r7 G0;
    public r7 H0;
    public r6 I0;
    public ky9 J0;
    public final int K0;
    public boolean L0;
    public final dk3 M0;
    public String N0;
    public lh4 O0;
    public final vh4 P0;
    public int Q0;
    public boolean R0;
    public final jj3 S0;
    public final jpa T0;
    public final int U0;
    public int V0;
    public final bn0 W;
    public final long W0;
    public int X0;
    public int Y0;
    public hba Z0;
    public final FrameLayout a0;
    public ll0 a1;
    public final ry9 b0;
    public final mz9 c0;
    public final ic3 d0;
    public final sz9 e0;
    public final a66 f0;
    public final q89 g0;
    public boolean h0;
    public final FrameLayout i0;
    public final mz9 j0;
    public final a66 k0;
    public final l99 l0;
    public final uz9 m0;
    public final FrameLayout n0;
    public final mz9 o0;
    public final a66 p0;
    public final l99 q0;
    public final nz9 r0;
    public final ol8 s0;
    public boolean t0;
    public final FrameLayout u0;
    public final mz9 v0;
    public final a66 w0;
    public final l99 x0;
    public final qz9 y0;
    public ImageView z0;

    public zz9(Activity activity, dk3 dk3Var, int i, int i2, int i3, long j, jj3 jj3Var) {
        super(activity, null);
        int i4;
        int i5;
        int i6;
        int i7;
        this.t0 = false;
        this.C0 = new HashMap();
        this.D0 = new ArrayList();
        int i8 = pdc.t0;
        this.K0 = i8;
        this.V0 = 0;
        this.U0 = i3;
        this.W0 = j;
        this.M0 = dk3Var;
        this.S0 = jj3Var;
        ic3 ic3Var = new ic3();
        this.d0 = ic3Var;
        ic3Var.c = (short) 150;
        ic3Var.e = (short) 350;
        ic3Var.f = (short) 0;
        ic3Var.g = (short) 0;
        ic3Var.d = (short) 0;
        ic3Var.i = new OvershootInterpolator(1.1f);
        ic3Var.o = t43.h;
        kj3 kj3Var = (kj3) this;
        this.e0 = new sz9(kj3Var, activity, dk3Var, i, i2, ic3Var, dk3Var.G, dk3Var, activity);
        if (i2 == 15) {
            ArrayList n3 = dk3Var.n3(i8, i2, i3, true);
            ArrayList arrayList = new ArrayList();
            for (int i9 = 0; i9 < n3.size(); i9 = a2f.c(i9, 1, ((TLRPC.Dialog) n3.get(i9)).id, arrayList)) {
            }
            this.e0.r0 = arrayList;
        }
        this.T0 = (jpa) dk3Var.getFragmentView();
        ry9 ry9Var = new ry9((byte) 1, activity, kj3Var);
        this.b0 = ry9Var;
        ry9Var.setItemAnimator(this.d0);
        ry9Var.setPivotY(0.0f);
        ry9Var.setClipToPadding(false);
        ry9Var.setAdapter(this.e0);
        ry9Var.setVerticalScrollBarEnabled(true);
        ry9Var.setInstantClick(true);
        if (sc6.a0) {
            i4 = 1;
        } else {
            i4 = 2;
        }
        ry9Var.setVerticalScrollbarPosition(i4);
        a66 a66Var = new a66(1, false);
        this.f0 = a66Var;
        ry9Var.setLayoutManager(a66Var);
        ry9Var.X1 = true;
        ry9Var.Y1 = false;
        ry9Var.setOnScrollListener(new oz9(kj3Var, dk3Var, (byte) 2));
        ry9Var.G0(new jz9(kj3Var, (byte) 0));
        vh4 vh4Var = new vh4(this.M0);
        this.P0 = vh4Var;
        fu fuVar = vh4Var.b;
        fuVar.setClipToPadding(false);
        fuVar.j(new rz9(kj3Var, (byte) 1));
        fuVar.G0(new jz9(kj3Var, (byte) 0));
        vh4Var.setUiCallback(this);
        vh4Var.setVisibility(8);
        vh4Var.setChatPreviewDelegate(jj3Var);
        pl4 pl4Var = new pl4(activity, null);
        pl4Var.setViewType(1);
        mz9 mz9Var = new mz9(kj3Var, activity, pl4Var, (byte) 2);
        this.c0 = mz9Var;
        mz9Var.d.setText(sc6.M0(2131747890, null));
        mz9Var.e.setVisibility(8);
        mz9Var.setVisibility(8);
        mz9Var.addView(pl4Var, 0);
        mz9Var.e(true, false);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.a0 = frameLayout;
        frameLayout.addView(mz9Var);
        frameLayout.addView(ry9Var);
        frameLayout.addView(vh4Var);
        ry9Var.setEmptyView(mz9Var);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.i0 = frameLayout2;
        tz9 tz9Var = new tz9(kj3Var);
        tz9Var.m = false;
        tz9Var.C = false;
        t43 t43Var = t43.h;
        tz9Var.o(t43Var);
        tz9Var.n(350L);
        l99 l99Var = new l99(activity, null);
        this.l0 = l99Var;
        l99Var.setItemAnimator(tz9Var);
        l99Var.setPivotY(0.0f);
        l99Var.setVerticalScrollBarEnabled(true);
        l99Var.setInstantClick(true);
        if (sc6.a0) {
            i5 = 1;
        } else {
            i5 = 2;
        }
        l99Var.setVerticalScrollbarPosition(i5);
        a66 a66Var2 = new a66(1, false);
        this.k0 = a66Var2;
        l99Var.setLayoutManager(a66Var2);
        l99Var.X1 = true;
        l99Var.Y1 = false;
        l99Var.setClipToPadding(false);
        pl4 pl4Var2 = new pl4(activity, null);
        pl4Var2.setViewType(1);
        mz9 mz9Var2 = new mz9(kj3Var, activity, pl4Var2, (byte) 3);
        this.j0 = mz9Var2;
        mz9Var2.d.setText(sc6.M0(2131747890, null));
        mz9Var2.e.setVisibility(8);
        mz9Var2.setVisibility(8);
        mz9Var2.addView(pl4Var2, 0);
        mz9Var2.e(true, false);
        frameLayout2.addView(mz9Var2);
        frameLayout2.addView(l99Var);
        l99Var.setEmptyView(mz9Var2);
        uz9 uz9Var = new uz9(kj3Var, l99Var, activity, this.K0, i3, dk3Var);
        this.m0 = uz9Var;
        l99Var.setAdapter(uz9Var);
        l99Var.setOnScrollListener(new oz9(kj3Var, dk3Var, (byte) 3));
        l99Var.G0(new jz9(kj3Var, (byte) 0));
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.n0 = frameLayout3;
        lz9 lz9Var = new lz9(kj3Var);
        lz9Var.m = false;
        lz9Var.C = false;
        lz9Var.o(t43Var);
        lz9Var.n(350L);
        l99 l99Var2 = new l99(activity, null);
        this.q0 = l99Var2;
        l99Var2.setItemAnimator(lz9Var);
        l99Var2.setPivotY(0.0f);
        l99Var2.setClipToPadding(false);
        l99Var2.setVerticalScrollBarEnabled(true);
        l99Var2.setInstantClick(true);
        if (sc6.a0) {
            i6 = 1;
        } else {
            i6 = 2;
        }
        l99Var2.setVerticalScrollbarPosition(i6);
        a66 a66Var3 = new a66(1, false);
        this.p0 = a66Var3;
        l99Var2.setLayoutManager(a66Var3);
        l99Var2.X1 = true;
        l99Var2.Y1 = false;
        pl4 pl4Var3 = new pl4(activity, null);
        pl4Var3.setViewType(1);
        mz9 mz9Var3 = new mz9(kj3Var, activity, pl4Var3, (byte) 0);
        this.o0 = mz9Var3;
        mz9Var3.d.setText(sc6.M0(2131747890, null));
        mz9Var3.e.setVisibility(8);
        mz9Var3.setVisibility(8);
        mz9Var3.addView(pl4Var3, 0);
        mz9Var3.e(true, false);
        frameLayout3.addView(mz9Var3);
        frameLayout3.addView(l99Var2);
        l99Var2.setEmptyView(mz9Var3);
        nz9 nz9Var = new nz9(kj3Var, l99Var2, activity, this.K0, i3);
        this.r0 = nz9Var;
        l99Var2.setAdapter(nz9Var);
        l99Var2.setOnScrollListener(new oz9(kj3Var, dk3Var, (byte) 0));
        l99Var2.G0(new jz9(kj3Var, (byte) 0));
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.u0 = frameLayout4;
        pz9 pz9Var = new pz9(kj3Var);
        pz9Var.m = false;
        pz9Var.C = false;
        pz9Var.o(t43Var);
        pz9Var.n(350L);
        l99 l99Var3 = new l99(activity, null);
        this.x0 = l99Var3;
        l99Var3.setItemAnimator(pz9Var);
        l99Var3.setPivotY(0.0f);
        l99Var3.setVerticalScrollBarEnabled(true);
        l99Var3.setInstantClick(true);
        if (sc6.a0) {
            i7 = 1;
        } else {
            i7 = 2;
        }
        l99Var3.setVerticalScrollbarPosition(i7);
        a66 a66Var4 = new a66(1, false);
        this.w0 = a66Var4;
        l99Var3.setLayoutManager(a66Var4);
        l99Var3.X1 = true;
        l99Var3.Y1 = false;
        l99Var3.setClipToPadding(false);
        pl4 pl4Var4 = new pl4(activity, null);
        pl4Var4.setViewType(1);
        mz9 mz9Var4 = new mz9(kj3Var, activity, pl4Var4, (byte) 1);
        this.v0 = mz9Var4;
        mz9Var4.d.setText(sc6.M0(2131747890, null));
        mz9Var4.e.setVisibility(8);
        mz9Var4.setVisibility(8);
        mz9Var4.addView(pl4Var4, 0);
        mz9Var4.e(true, false);
        frameLayout4.addView(mz9Var4);
        frameLayout4.addView(l99Var3);
        l99Var3.setEmptyView(mz9Var4);
        qz9 qz9Var = new qz9(kj3Var, l99Var3, activity, this.K0);
        this.y0 = qz9Var;
        l99Var3.setAdapter(qz9Var);
        l99Var3.setOnScrollListener(new oz9(kj3Var, dk3Var, (byte) 1));
        l99Var3.G0(new jz9(kj3Var, (byte) 0));
        this.g0 = new q89(ry9Var, true);
        ol8 ol8Var = new ol8(activity, dk3Var);
        this.s0 = ol8Var;
        hcc hccVar = ol8Var.c;
        hccVar.setClipToPadding(false);
        hccVar.j(new rz9(kj3Var, (byte) 0));
        hccVar.G0(new jz9(kj3Var, (byte) 0));
        bn0 bn0Var = new bn0(kj3Var);
        this.W = bn0Var;
        setAdapter(bn0Var);
    }

    public static cv1 N(int i, y57 y57Var) {
        Bundle bundle = new Bundle();
        long B0 = y57.B0(y57Var.k);
        if (fg3.B(B0)) {
            bundle.putInt("enc_id", (int) (B0 & 4294967295L));
        } else if (fg3.D(B0)) {
            bundle.putLong("user_id", B0);
        } else {
            TLRPC.Chat M0 = ce7.s1(k5.a(i).a).M0(Long.valueOf(-B0));
            if (M0 != null && M0.migrated_to != null) {
                bundle.putLong("migrated_to", B0);
                B0 = -M0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -B0);
        }
        bundle.putInt("message_id", y57Var.e1());
        return new cv1(bundle);
    }

    public static void R(FrameLayout frameLayout, l99 l99Var, int i, int i2, boolean z) {
        frameLayout.setClipToPadding(false);
        frameLayout.setPadding(0, i, 0, i2);
        if (z) {
            l99Var.t1(0, i, 0, i2);
        } else {
            l99Var.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) l99Var.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
    }

    public final void M() {
        if (this.t0) {
            int i = 0;
            this.t0 = false;
            T();
            clc clcVar = this.N;
            if (clcVar != null && clcVar.getCurrentTabId() != 0) {
                this.N.e(0, 0);
            }
            sz9 sz9Var = this.e0;
            if (sz9Var != null) {
                String str = this.N0;
                int i2 = 0;
                while (true) {
                    ArrayList arrayList = this.D0;
                    if (i2 >= arrayList.size()) {
                        break;
                    } else if (((mi4) arrayList.get(i2)).d == 7) {
                        i = 1;
                        break;
                    } else {
                        i2++;
                    }
                }
                sz9Var.T(i, str);
            }
        }
    }

    public final int O(int i) {
        int i2 = 0;
        while (true) {
            bn0 bn0Var = this.W;
            ArrayList arrayList = (ArrayList) bn0Var.b;
            if (i2 < ((ArrayList) bn0Var.b).size()) {
                if (((yz9) arrayList.get(i2)).a == 3 && ((yz9) arrayList.get(i2)).b == i) {
                    return i2;
                }
                i2++;
            } else {
                return -1;
            }
        }
    }

    public final boolean P() {
        int i = this.K0;
        if (!pdc.h(i).p() && !ce7.s1(i).M3()) {
            for (y57 y57Var : this.C0.values()) {
                if (y57Var.F0() != null && y57Var.F0().size >= 157286400) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void Q(View view, int i, String str, boolean z) {
        long j;
        long j2;
        boolean z2;
        boolean z3;
        mz9 mz9Var;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        long j3;
        boolean isEmpty = TextUtils.isEmpty(str);
        mz9 mz9Var2 = this.c0;
        if (isEmpty) {
            mz9Var2.e.setVisibility(8);
        } else {
            mz9Var2.e.setVisibility(0);
            mz9Var2.e.setText(sc6.a0(null, null, 2131747888, str));
        }
        sz9 sz9Var = this.e0;
        mj3 mj3Var = sz9Var.V;
        if (mj3Var != null) {
            j = mj3Var.a();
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
            mi4 mi4Var = (mi4) arrayList.get(i2);
            byte b = mi4Var.d;
            if (b == 4) {
                TLObject tLObject = mi4Var.f;
                if (tLObject instanceof TLRPC.User) {
                    j3 = ((TLRPC.User) tLObject).id;
                } else if ((tLObject instanceof TLRPC.Chat) && !fd2.Y((TLRPC.Chat) tLObject)) {
                    j3 = -((TLRPC.Chat) mi4Var.f).id;
                }
                j2 = j3;
            } else if (b == 6) {
                ki4 ki4Var = mi4Var.g;
                long j6 = ki4Var.b;
                j5 = ki4Var.c;
                j4 = j6;
            } else if (b == 7) {
                i3 = 1;
            }
            i2++;
        }
        qz9 qz9Var = this.y0;
        qz9Var.getClass();
        if (cg5.Y(str, null) == null) {
            M();
        }
        if (view == this.i0) {
            ce7.s1(this.K0).L0(0L);
            uz9 uz9Var = this.m0;
            l99 l99Var = uz9Var.d;
            ArrayList arrayList2 = uz9Var.T;
            ArrayList arrayList3 = uz9Var.U;
            ArrayList arrayList4 = uz9Var.V;
            ih3 ih3Var = uz9Var.f0;
            uz9Var.X();
            if (!TextUtils.equals(str, uz9Var.e0)) {
                uz9Var.e0 = str;
                gl.r(ih3Var);
                boolean isEmpty2 = TextUtils.isEmpty(uz9Var.e0);
                ArrayList arrayList5 = uz9Var.S;
                if (isEmpty2) {
                    arrayList5.clear();
                    arrayList4.clear();
                    arrayList3.clear();
                    arrayList2.clear();
                    uz9Var.O(true);
                    uz9Var.d0++;
                    z9 = false;
                    uz9Var.Z = false;
                    uz9Var.a0 = false;
                    uz9Var.b0 = false;
                    uz9Var.c0 = 0;
                    if (l99Var != null) {
                        l99Var.y0(0);
                    }
                } else {
                    arrayList5.clear();
                    arrayList4.clear();
                    arrayList3.clear();
                    arrayList2.clear();
                    gl.e3(ih3Var, 1000L);
                    uz9Var.Z = true;
                    uz9Var.a0 = true;
                    uz9Var.O(true);
                    if (l99Var != null) {
                        z9 = false;
                        l99Var.y0(0);
                    }
                }
                this.j0.b(this.Q0, z9);
            }
            z9 = false;
            this.j0.b(this.Q0, z9);
        } else if (view == this.n0) {
            nz9 nz9Var = this.r0;
            l99 l99Var2 = nz9Var.d;
            rk3 rk3Var = nz9Var.i0;
            if (TextUtils.equals(str, nz9Var.h0)) {
                z8 = false;
            } else {
                nz9Var.h0 = str;
                gl.r(rk3Var);
                boolean isEmpty3 = TextUtils.isEmpty(nz9Var.h0);
                ArrayList arrayList6 = nz9Var.W;
                if (isEmpty3) {
                    arrayList6.clear();
                    nz9Var.O(true);
                    nz9Var.g0++;
                    z8 = false;
                    nz9Var.c0 = false;
                    nz9Var.d0 = false;
                    nz9Var.e0 = false;
                    nz9Var.f0 = 0;
                    if (l99Var2 != null) {
                        l99Var2.y0(0);
                    }
                } else {
                    z8 = false;
                    arrayList6.clear();
                    gl.e3(rk3Var, 1000L);
                    nz9Var.c0 = true;
                    nz9Var.d0 = true;
                    nz9Var.O(true);
                    if (l99Var2 != null) {
                        l99Var2.y0(0);
                    }
                }
            }
            this.o0.b(this.Q0, z8);
            if (TextUtils.isEmpty(str)) {
                nz9Var.W();
            }
        } else {
            ol8 ol8Var = this.s0;
            if (view == ol8Var) {
                hcc hccVar = ol8Var.c;
                ArrayList arrayList7 = ol8Var.n;
                if (!TextUtils.equals(ol8Var.x, str)) {
                    if (ol8Var.L >= 0) {
                        ConnectionsManager.getInstance(ol8Var.b).cancelRequest(ol8Var.L, true);
                        ol8Var.L = -1;
                    }
                    ol8Var.w = false;
                    ol8Var.I.setLoading(false);
                    ol8Var.x = str;
                    if (TextUtils.isEmpty(str)) {
                        ol8Var.r = 0;
                        z7 = true;
                        ol8Var.M++;
                        ol8Var.s = false;
                        arrayList7.clear();
                        ol8Var.a(false);
                    } else {
                        z7 = true;
                        ol8Var.b(str);
                        ol8Var.r = 0;
                        ol8Var.M++;
                        ol8Var.s = false;
                        arrayList7.clear();
                    }
                    ol8Var.d();
                    hccVar.y0(0);
                    hccVar.g3.O(z7);
                }
            } else if (view == this.u0) {
                if (cg5.Y(str, null) != null) {
                    if (z) {
                        this.w0.g1(0, 0);
                    }
                    qz9Var.Z(str);
                    this.v0.b(this.Q0, false);
                }
            } else if (view == this.a0) {
                int i4 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                vh4 vh4Var = this.P0;
                if ((i4 == 0 && this.W0 == 0 && j4 == 0 && j5 == 0) || j != 0) {
                    this.L0 = false;
                    sz9Var.T(i3, str);
                    sz9Var.B0 = this.O0;
                    vh4Var.animate().setListener(null).cancel();
                    vh4Var.i(null, false);
                    if (z) {
                        if (sz9Var.E0 > 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        mz9Var2.e(!z5, false);
                        if (sz9Var.E0 > 0) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        mz9Var2.e(z6, false);
                    } else if (!sz9Var.M()) {
                        if (sz9Var.E0 > 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        mz9Var2.e(z4, true);
                    }
                    if (z) {
                        vh4Var.setVisibility(8);
                    } else if (vh4Var.getVisibility() != 8) {
                        vh4Var.animate().alpha(0.0f).setListener(new zq9(this, (byte) 3)).setDuration(150L).start();
                    }
                    vh4Var.setTag(null);
                    mz9Var = mz9Var2;
                } else {
                    boolean z10 = true;
                    vh4Var.setTag(1);
                    vh4Var.i(this.O0, false);
                    vh4Var.animate().setListener(null).cancel();
                    if (z) {
                        vh4Var.setVisibility(0);
                        vh4Var.setAlpha(1.0f);
                        z3 = z;
                    } else {
                        if (vh4Var.getVisibility() != 0) {
                            vh4Var.setVisibility(0);
                            vh4Var.setAlpha(0.0f);
                        } else {
                            z10 = z;
                        }
                        vh4Var.animate().alpha(1.0f).setDuration(150L).start();
                        z3 = z10;
                    }
                    mz9Var = mz9Var2;
                    this.P0.h(j2, this.W0, j4, j5, null, i3, str, z3);
                    mz9Var.setVisibility(8);
                }
                mz9Var.b(this.Q0, false);
                vh4Var.c.b(this.Q0, false);
            } else {
                boolean z11 = i3;
                long j7 = j4;
                long j8 = j5;
                if (view instanceof vh4) {
                    vh4 vh4Var2 = (vh4) view;
                    if (j != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    vh4Var2.setUseFromUserAsAvatar(z2);
                    vh4Var2.c.b(this.Q0, false);
                    vh4Var2.h(j2, this.W0, j7, j8, oi4.k3[((yz9) ((ArrayList) this.W.b).get(i)).b], z11, str, z);
                } else if (view instanceof ky9) {
                    ky9 ky9Var = (ky9) view;
                    ky9Var.a.b(this.Q0, false);
                    ky9Var.L = str;
                    ky9Var.d(false);
                }
            }
        }
    }

    public final void S(boolean z) {
        k99 k99Var;
        k99 k99Var2;
        k99 k99Var3;
        int i;
        boolean z2;
        int i2;
        int i3;
        mj3 mj3Var;
        int i4;
        if (this.B0 != z) {
            dk3 dk3Var = this.M0;
            if (z) {
                if (!dk3Var.getActionBar().z()) {
                    if (!dk3Var.getActionBar().e("search_view_pager")) {
                        this.I0 = dk3Var.getActionBar().q("search_view_pager");
                        if (dk3Var.X) {
                            ImageView imageView = new ImageView(getContext());
                            this.z0 = imageView;
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            this.z0.setImageDrawable(new gd0(true));
                            nrb.s(this.z0, pqb.y8, null, PorterDuff.Mode.MULTIPLY);
                            ImageView imageView2 = this.z0;
                            int i5 = pqb.z8;
                            nrb.R(imageView2, pqb.f0(pqb.w0(null, i5, false), 1, -1), null, nrb.M(i5), null);
                            this.z0.setOnClickListener(new up8(this, (byte) 18));
                            this.I0.addView(this.z0, que.p(54, 54, 0.0f, 16));
                        }
                        ?? numberTextView = new NumberTextView(this.I0.getContext());
                        this.A0 = numberTextView;
                        numberTextView.setTextSize(18);
                        this.A0.setTypeface(gl.o());
                        wz9 wz9Var = this.A0;
                        int i6 = pqb.y8;
                        eu9 eu9Var = new eu9((byte) 8);
                        eu9 eu9Var2 = new eu9((byte) 9);
                        int P = nrb.P(i6, -1, 0, 0.0f, null);
                        eu9Var2.d(P, wz9Var);
                        hrb w = nrb.w(101, wz9Var);
                        w.c(i6, -1, 0, 0.0f, null);
                        w.n = eu9Var;
                        w.o = eu9Var2;
                        w.m = false;
                        w.g = P;
                        r6 r6Var = this.I0;
                        wz9 wz9Var2 = this.A0;
                        if (dk3Var.X) {
                            i4 = 18;
                        } else {
                            i4 = 72;
                        }
                        r6Var.addView(wz9Var2, que.m(1.0f, 0, -1, i4, 0, 0));
                        this.A0.setOnTouchListener(new e02((byte) 23));
                        r7 h = this.I0.h(203, 2131230882, gl.M(54.0f), sc6.M0(2131754796, null));
                        this.E0 = h;
                        if (h.getIconView() != null) {
                            nrb.s(this.E0.getIconView(), i6, null, PorterDuff.Mode.SRC_IN);
                        }
                        this.F0 = this.I0.h(200, 2131232232, gl.M(54.0f), sc6.M0(2131754873, null));
                        this.G0 = this.I0.h(201, 2131232173, gl.M(54.0f), sc6.M0(2131750539, null));
                        this.H0 = this.I0.h(202, 2131232116, gl.M(54.0f), sc6.M0(2131751555, null));
                    }
                } else {
                    return;
                }
            }
            if (this.A0 != null) {
                sz9 sz9Var = this.e0;
                if (sz9Var != null && (mj3Var = sz9Var.V) != null && mj3Var.a() != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.A0.getLayoutParams();
                if (dk3Var.X) {
                    i2 = 18;
                } else {
                    i2 = 72;
                }
                if (z2) {
                    i3 = 56;
                } else {
                    i3 = 0;
                }
                marginLayoutParams.leftMargin = gl.M(i2 + i3);
                wz9 wz9Var3 = this.A0;
                wz9Var3.setLayoutParams(wz9Var3.getLayoutParams());
            }
            if (dk3Var.getActionBar().getBackButton() != null && (dk3Var.getActionBar().getBackButton().getDrawable() instanceof l37)) {
                gd0 gd0Var = new gd0(false);
                dk3Var.getActionBar().setBackButtonDrawable(gd0Var);
                gd0Var.setColorFilter(null);
            }
            this.B0 = z;
            HashMap hashMap = this.C0;
            if (z) {
                gl.u1(dk3Var.getParentActivity().getCurrentFocus());
                dk3Var.getActionBar().R(null, null);
                this.A0.a(hashMap.size(), false);
                r7 r7Var = this.E0;
                if (P()) {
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
            dk3Var.getActionBar().y();
            hashMap.clear();
            for (int i7 = 0; i7 < getChildCount(); i7++) {
                if ((getChildAt(i7) instanceof vh4) && (k99Var3 = ((vh4) getChildAt(i7)).d) != null) {
                    k99Var3.f();
                }
                if (getChildAt(i7) instanceof ky9) {
                    ((ky9) getChildAt(i7)).d(true);
                }
            }
            vh4 vh4Var = this.P0;
            if (vh4Var != null && (k99Var2 = vh4Var.d) != null) {
                k99Var2.f();
            }
            SparseArray sparseArray = this.h;
            int size = sparseArray.size();
            for (int i8 = 0; i8 < size; i8++) {
                View view = (View) sparseArray.valueAt(i8);
                if ((view instanceof vh4) && (k99Var = ((vh4) view).d) != null) {
                    k99Var.f();
                }
            }
        }
    }

    public final void T() {
        this.W.l();
        m(false);
        clc clcVar = this.N;
        if (clcVar != null) {
            clcVar.y.f();
        }
    }

    @Override
    public final void a(hhb hhbVar, RectF rectF) {
        hhbVar.b = true;
    }

    @Override
    public final boolean d(nh4 nh4Var) {
        return this.C0.containsKey(nh4Var);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ep7.h3;
        boolean z = false;
        uz9 uz9Var = this.m0;
        if (i == i3) {
            if (ce7.s1(this.K0).L0(0L) != null) {
                z = true;
            }
            this.j0.e(z, true);
            uz9Var.X();
            uz9Var.O(true);
        } else if (i != ep7.y1 && i != ep7.r) {
            if (i == ep7.V0) {
                this.r0.O(true);
            } else if (i == ep7.A5) {
                Object obj = objArr[0];
                qz9 qz9Var = this.y0;
                if (obj == qz9Var.T) {
                    qz9Var.O(true);
                }
            }
        } else {
            uz9Var.X();
            uz9Var.O(true);
        }
    }

    @Override
    public final void e() {
        S(true);
    }

    @Override
    public final void g(Canvas canvas, RectF rectF) {
        View[] viewPages = getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                FrameLayout frameLayout = this.a0;
                l99 l99Var = null;
                if (view != null) {
                    if (view == frameLayout) {
                        l99Var = this.b0;
                    } else if (view == this.i0) {
                        l99Var = this.l0;
                    } else if (view == this.n0) {
                        l99Var = this.q0;
                    } else if (view == this.u0) {
                        l99Var = this.x0;
                    } else {
                        ky9 ky9Var = this.J0;
                        if (view == ky9Var) {
                            l99Var = ky9Var.b;
                        } else {
                            ol8 ol8Var = this.s0;
                            if (view == ol8Var) {
                                l99Var = ol8Var.c;
                            } else if (view instanceof vh4) {
                                l99Var = ((vh4) view).b;
                            }
                        }
                    }
                }
                if (l99Var != null) {
                    uk0.a(l99Var, canvas, rectF, l99Var, this);
                }
                if (view == frameLayout) {
                    vh4 vh4Var = this.P0;
                    if (vh4Var.getVisibility() == 0) {
                        fu fuVar = vh4Var.b;
                        uk0.a(fuVar, canvas, rectF, fuVar, this);
                    }
                }
            }
        }
    }

    public r6 getActionMode() {
        return this.I0;
    }

    public ArrayList<mi4> getCurrentSearchFilters() {
        return this.D0;
    }

    public ky9 getDownloadsContainer() {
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

    public llc getTabsView() {
        return this.N;
    }

    @Override
    public final void h(y57 y57Var, View view, int i) {
        boolean z;
        int i2;
        int i3;
        nh4 nh4Var = new nh4(y57Var.e1(), y57.B0(y57Var.k));
        HashMap hashMap = this.C0;
        if (hashMap.containsKey(nh4Var)) {
            hashMap.remove(nh4Var);
        } else if (hashMap.size() < 100) {
            hashMap.put(nh4Var, y57Var);
        } else {
            return;
        }
        int i4 = 0;
        if (hashMap.size() == 0) {
            S(false);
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
                boolean P = P();
                if (P) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                if (this.E0.getVisibility() != i2) {
                    this.E0.setVisibility(i2);
                    AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) this.E0.getIconView().getDrawable();
                    nrb.x(this, animatedVectorDrawable, pqb.y8, null, PorterDuff.Mode.SRC_IN);
                    if (P) {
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
                        if (!((y57) hashMap.get((nh4) it.next())).Q) {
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
        if (view instanceof mha) {
            ((mha) view).b(hashMap.containsKey(nh4Var), true);
        } else if (view instanceof wla) {
            ((wla) view).b(i, hashMap.containsKey(nh4Var), true);
        } else if (view instanceof pha) {
            ((pha) view).f(hashMap.containsKey(nh4Var), true);
        } else if (view instanceof iha) {
            ((iha) view).e(hashMap.containsKey(nh4Var), true);
        } else if (view instanceof ex2) {
            ((ex2) view).c(hashMap.containsKey(nh4Var), true);
        } else if (view instanceof xf3) {
            ((xf3) view).d0(hashMap.containsKey(nh4Var), true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        hba hbaVar = this.Z0;
        if (hbaVar != null) {
            hbaVar.a();
            this.Z0 = null;
        }
        hba hbaVar2 = new hba(ep7.f(this.K0), this);
        hbaVar2.b(ep7.h3);
        hbaVar2.b(ep7.y1);
        hbaVar2.b(ep7.r);
        hbaVar2.b(ep7.V0);
        hbaVar2.b(ep7.A5);
        this.Z0 = hbaVar2;
        this.h0 = true;
        uz9 uz9Var = this.m0;
        if (uz9Var != null) {
            uz9Var.O(false);
        }
        nz9 nz9Var = this.r0;
        if (nz9Var != null) {
            nz9Var.O(false);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.h0 = false;
        hba hbaVar = this.Z0;
        if (hbaVar != null) {
            hbaVar.a();
            this.Z0 = null;
        }
    }

    @Override
    public final void q() {
        this.T0.L();
    }

    @Override
    public final void r(y57 y57Var) {
        this.M0.presentFragment(N(this.K0, y57Var));
        S(false);
    }

    public void setBlurredBackgroundDrawableFactory(ll0 ll0Var) {
        this.a1 = ll0Var;
    }

    public void setFilteredSearchViewDelegate(lh4 lh4Var) {
        this.O0 = lh4Var;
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
            if (getChildAt(i2) instanceof vh4) {
                ((vh4) getChildAt(i2)).c.b(i, z);
            } else if (getChildAt(i2) == this.a0) {
                this.c0.b(i, z);
                this.P0.c.b(i, z);
            } else if (getChildAt(i2) instanceof ky9) {
                ((ky9) getChildAt(i2)).a.b(i, z);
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
        clc clcVar = this.N;
        if (clcVar != null) {
            clcVar.g(1.0f, i);
        }
        invalidate();
    }

    @Override
    public final void t(View view, View view2, int i, int i2) {
        boolean z;
        sz9 sz9Var = this.e0;
        vh4 vh4Var = this.P0;
        if (i == 0) {
            if (vh4Var.getVisibility() == 0) {
                vh4Var.i(this.O0, false);
                sz9Var.B0 = null;
            } else {
                vh4Var.i(null, false);
                lh4 lh4Var = this.O0;
                sz9Var.B0 = lh4Var;
                if (lh4Var != null) {
                    ((gh3) lh4Var).i(false, null, sz9Var.z0, sz9Var.A0);
                }
            }
        } else if (view instanceof vh4) {
            if (i2 == 0 && vh4Var.getVisibility() != 0) {
                z = true;
            } else {
                z = false;
            }
            ((vh4) view).i(this.O0, z);
        }
        if (view2 instanceof vh4) {
            ((vh4) view2).i(null, false);
            return;
        }
        sz9Var.B0 = null;
        vh4Var.i(null, false);
    }

    @Override
    public final boolean u() {
        return this.B0;
    }
}
