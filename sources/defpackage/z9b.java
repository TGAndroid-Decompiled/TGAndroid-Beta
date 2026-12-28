package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Comparator$CC;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class z9b extends e implements uv7 {
    public final ArrayList A0;
    public final ArrayList B0;
    public final ArrayList C0;
    public boolean D0;
    public boolean E0;
    public n9b F0;
    public wdb G0;
    public m9b H;
    public int H0;
    public m9b I;
    public final uaa I0;
    public m9b J;
    public fha J0;
    public w9b K;
    public PorterDuffColorFilter K0;
    public m9b L;
    public int L0;
    public m9b M;
    public m9b N;
    public m9b O;
    public m9b P;
    public m9b Q;
    public final ArrayList R;
    public final ArrayList S;
    public final ArrayList T;
    public final ArrayList U;
    public u92 V;
    public qz5 W;
    public tb6 X;
    public final ur Y;
    public sa9 Z;
    public vub a;
    public f9b a0;
    public final long b;
    public b9b b0;
    public boolean c;
    public uy c0;
    public m9b d;
    public mh0 d0;
    public m9b e;
    public LinearLayout e0;
    public v9b f;
    public final boolean f0;
    public final boolean g0;
    public m9b h;
    public final boolean h0;
    public long i0;
    public long j0;
    public final ze[] k0;
    public z8b l0;
    public gi1 m0;
    public m9b n;
    public yk1 n0;
    public View o0;
    public FrameLayout p0;
    public fo0 q0;
    public m9b r;
    public final boolean r0;
    public m9b s;
    public fq6 s0;
    public FrameLayout t0;
    public g75[] u0;
    public int v0;
    public m9b w;
    public final SparseIntArray w0;
    public m9b x;
    public final SparseIntArray x0;
    public m9b y;
    public final ArrayList y0;
    public final ArrayList z0;

    public z9b(Bundle bundle) {
        super(bundle);
        this.R = new ArrayList();
        this.S = new ArrayList();
        this.T = new ArrayList();
        this.U = new ArrayList();
        this.Y = new ur(50);
        this.k0 = new ze[1];
        this.v0 = -1;
        this.w0 = new SparseIntArray();
        this.x0 = new SparseIntArray();
        this.y0 = new ArrayList();
        this.z0 = new ArrayList();
        this.A0 = new ArrayList();
        this.B0 = new ArrayList();
        this.C0 = new ArrayList();
        this.E0 = true;
        this.I0 = new uaa(this, (byte) 6);
        long j = bundle.getLong("chat_id");
        this.b = j;
        this.f0 = bundle.getBoolean("is_megagroup", false);
        this.g0 = bundle.getBoolean("start_from_boosts", false);
        this.h0 = bundle.getBoolean("start_from_monetization", false);
        this.r0 = bundle.getBoolean("only_boosts", false);
        this.a = getMessagesController().P0(j);
    }

    public static e m0(tub tubVar, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", tubVar.id);
        bundle.putBoolean("is_megagroup", tubVar.megagroup);
        bundle.putBoolean("start_from_boosts", z);
        vub P0 = gj7.w1(b6f.w0).P0(tubVar.id);
        if (P0 != null && (P0.can_view_stats || P0.can_view_stars_revenue)) {
            return new z9b(bundle);
        }
        return new hq0(-tubVar.id);
    }

    public static dm1 n0(JSONObject jSONObject, int i, boolean z) {
        if (i == 0) {
            return new dm1(jSONObject);
        }
        if (i == 1) {
            return new dm1(jSONObject);
        }
        if (i == 2) {
            ?? dm1Var = new dm1(jSONObject);
            int length = ((cm1) dm1Var.d.get(0)).a.length;
            int size = dm1Var.d.size();
            dm1Var.l = new long[length];
            int i2 = 0;
            while (true) {
                long[] jArr = dm1Var.l;
                if (i2 < length) {
                    jArr[i2] = 0;
                    for (int i3 = 0; i3 < size; i3++) {
                        long[] jArr2 = dm1Var.l;
                        jArr2[i2] = jArr2[i2] + ((cm1) dm1Var.d.get(i3)).a[i2];
                    }
                    i2++;
                } else {
                    dm1Var.m = new ck9(jArr);
                    return dm1Var;
                }
            }
        } else if (i == 4) {
            ?? dm1Var2 = new dm1(jSONObject);
            if (z) {
                long[] jArr3 = new long[dm1Var2.d.size()];
                int[] iArr = new int[dm1Var2.d.size()];
                long j = 0;
                for (int i4 = 0; i4 < dm1Var2.d.size(); i4++) {
                    int length2 = dm1Var2.a.length;
                    for (int i5 = 0; i5 < length2; i5++) {
                        long j2 = ((cm1) dm1Var2.d.get(i4)).a[i5];
                        jArr3[i4] = jArr3[i4] + j2;
                        if (j2 == 0) {
                            iArr[i4] = iArr[i4] + 1;
                        }
                    }
                    j += jArr3[i4];
                }
                ArrayList arrayList = new ArrayList();
                for (int i6 = 0; i6 < dm1Var2.d.size(); i6++) {
                    if (jArr3[i6] / j < 0.01d && iArr[i6] > dm1Var2.a.length / 2.0f) {
                        arrayList.add((cm1) dm1Var2.d.get(i6));
                    }
                }
                int size2 = arrayList.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj = arrayList.get(i7);
                    i7++;
                    dm1Var2.d.remove((cm1) obj);
                }
            }
            int length3 = ((cm1) dm1Var2.d.get(0)).a.length;
            int size3 = dm1Var2.d.size();
            dm1Var2.l = new long[length3];
            int i8 = 0;
            while (true) {
                long[] jArr4 = dm1Var2.l;
                if (i8 < length3) {
                    jArr4[i8] = 0;
                    for (int i9 = 0; i9 < size3; i9++) {
                        long[] jArr5 = dm1Var2.l;
                        jArr5[i8] = jArr5[i8] + ((cm1) dm1Var2.d.get(i9)).a[i8];
                    }
                    i8++;
                } else {
                    new ck9(jArr4);
                    return dm1Var2;
                }
            }
        } else {
            return null;
        }
    }

    public static m9b o0(grc grcVar, String str, int i, boolean z) {
        long[] jArr;
        long[] jArr2;
        if (grcVar == null || (grcVar instanceof jrc)) {
            return null;
        }
        m9b m9bVar = new m9b(str, i);
        m9bVar.m = z;
        if (grcVar instanceof hrc) {
            try {
                dm1 n0 = n0(new JSONObject(((hrc) grcVar).json.data), i, z);
                m9bVar.d = n0;
                if (n0 != null) {
                    n0.h = grcVar.rate;
                }
                m9bVar.g = ((hrc) grcVar).zoom_token;
                if (n0 == null || (jArr2 = n0.a) == null || jArr2.length < 2) {
                    m9bVar.l = true;
                }
                if (i == 4 && n0 != null && (jArr = n0.a) != null && jArr.length > 0) {
                    long j = jArr[jArr.length - 1];
                    m9bVar.e = new kya(n0, j);
                    m9bVar.c = j;
                    return m9bVar;
                }
            } catch (JSONException e) {
                e.printStackTrace();
                return null;
            }
        } else if (grcVar instanceof irc) {
            m9bVar.f = ((irc) grcVar).token;
        }
        return m9bVar;
    }

    public static void v0(m9b m9bVar, ArrayList arrayList, dke dkeVar) {
        dm1 dm1Var;
        int i;
        if (m9bVar != null && (dm1Var = m9bVar.d) != null) {
            ArrayList arrayList2 = dm1Var.d;
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                cm1 cm1Var = (cm1) obj;
                int i3 = cm1Var.g;
                if (i3 >= 0) {
                    if (!aje.e1(i3)) {
                        int i4 = cm1Var.g;
                        if (aje.I == aje.J) {
                            i = cm1Var.i;
                        } else {
                            i = cm1Var.h;
                        }
                        aje.z1(i4, i, false);
                        aje.Zl[cm1Var.g] = cm1Var.h;
                    }
                    arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, dkeVar, cm1Var.g));
                }
            }
        }
    }

    public final void A0() {
        qz5 qz5Var;
        qz5 qz5Var2;
        qz5 qz5Var3;
        qz5 qz5Var4;
        qz5 qz5Var5 = this.W;
        if (qz5Var5 != null) {
            int childCount = qz5Var5.getChildCount();
            int i = 0;
            int i2 = 0;
            while (true) {
                qz5Var = this.W;
                if (i2 >= childCount) {
                    break;
                }
                w0(qz5Var.getChildAt(i2));
                i2++;
            }
            int hiddenChildCount = qz5Var.getHiddenChildCount();
            int i3 = 0;
            while (true) {
                qz5Var2 = this.W;
                if (i3 >= hiddenChildCount) {
                    break;
                }
                w0(qz5Var2.Z(i3));
                i3++;
            }
            int cachedChildCount = qz5Var2.getCachedChildCount();
            int i4 = 0;
            while (true) {
                qz5Var3 = this.W;
                if (i4 >= cachedChildCount) {
                    break;
                }
                w0(qz5Var3.S(i4));
                i4++;
            }
            int attachedScrapChildCount = qz5Var3.getAttachedScrapChildCount();
            while (true) {
                qz5Var4 = this.W;
                if (i >= attachedScrapChildCount) {
                    break;
                }
                w0(qz5Var4.R(i));
                i++;
            }
            qz5Var4.getRecycledViewPool().a();
        }
        mh0 mh0Var = this.d0;
        if (mh0Var != null) {
            mh0Var.b = true;
        }
    }

    public final void B0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z9b.B0():void");
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.j7));
        hashSet.add(Integer.valueOf(aje.p6));
        hashSet.add(Integer.valueOf(aje.o6));
        hashSet.add(Integer.valueOf(aje.g6));
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.ak));
        hashSet.add(Integer.valueOf(aje.r6));
        hashSet.add(Integer.valueOf(aje.V6));
        hashSet.add(Integer.valueOf(aje.t6));
        hashSet.add(Integer.valueOf(aje.b5));
        hashSet.add(Integer.valueOf(aje.Mj));
        hashSet.add(Integer.valueOf(aje.Lj));
        hashSet.add(Integer.valueOf(aje.Kj));
        hashSet.add(Integer.valueOf(aje.Jj));
        hashSet.add(Integer.valueOf(aje.Ij));
        hashSet.add(Integer.valueOf(aje.Hj));
        hashSet.add(Integer.valueOf(aje.d5));
        hashSet.add(Integer.valueOf(aje.u6));
    }

    @Override
    public final View createView(Context context) {
        boolean z;
        boolean z2;
        FrameLayout frameLayout;
        int i;
        boolean z3;
        String str;
        int i2;
        boolean z4;
        z9b z9bVar = this;
        z9bVar.setHasOwnBackground(true);
        z9bVar.d0 = new mh0((wie) null);
        gj7 w1 = gj7.w1(z9bVar.currentAccount);
        long j = z9bVar.b;
        tub O0 = w1.O0(Long.valueOf(j));
        vub P0 = gj7.w1(z9bVar.currentAccount).P0(j);
        if (P0 != null && P0.can_view_stats) {
            z = true;
        } else {
            z = false;
        }
        boolean R = pe2.R(O0);
        if (P0 != null && (P0.can_view_revenue || P0.can_view_stars_revenue)) {
            z2 = true;
        } else {
            z2 = false;
        }
        ArrayList arrayList = new ArrayList(3);
        if (z) {
            arrayList.add(g75.c(context, z9bVar.resourceProvider, f75.N, 2131744345));
        }
        arrayList.add(g75.c(context, z9bVar.resourceProvider, f75.T, 2131753118));
        if (z2) {
            arrayList.add(g75.c(context, z9bVar.resourceProvider, f75.U, 2131748041));
        }
        z9bVar.u0 = (g75[]) arrayList.toArray(new g75[0]);
        fq6 fq6Var = new fq6(context, z9bVar.resourceProvider);
        z9bVar.s0 = fq6Var;
        fq6Var.setPadding(nm.M(12.0f), nm.M(12.0f), nm.M(12.0f), nm.M(12.0f));
        z9bVar.s0.setMaxWidth(nm.M(344.0f));
        z9bVar.s0.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        z9bVar.t0 = frameLayout2;
        frameLayout2.setOnClickListener(new z20((byte) 1));
        z9bVar.t0.addView(z9bVar.s0, nqh.e(-1, 72, 81));
        z9bVar.t0.setClipToPadding(false);
        int i3 = 0;
        while (true) {
            g75[] g75VarArr = z9bVar.u0;
            if (i3 >= g75VarArr.length) {
                break;
            }
            g75 g75Var = g75VarArr[i3];
            g75Var.setOnClickListener(new v0(z9bVar, i3, (byte) 28));
            z9bVar.s0.addView(z9bVar.u0[i3]);
            z9bVar.s0.j(g75Var, true, false);
            i3++;
        }
        z9bVar.l0 = new z8b(z9bVar, z9bVar.getParentActivity());
        FrameLayout frameLayout3 = new FrameLayout(context);
        if (R) {
            gi1 gi1Var = new gi1(z9bVar, -j, z9bVar.getResourceProvider());
            z9bVar.m0 = gi1Var;
            gi1Var.J.setCaptureSectionsDecoratorAllowed(true);
            z9bVar.glassEngine.b(z9bVar.m0.J);
        }
        if (z2) {
            Activity parentActivity = z9bVar.getParentActivity();
            int i4 = z9bVar.currentAccount;
            long j2 = -j;
            frameLayout = frameLayout3;
            wie resourceProvider = z9bVar.getResourceProvider();
            c65 c65Var = z9bVar.glassEngine;
            if (pe2.V(O0) && P0.can_view_revenue) {
                z4 = true;
            } else {
                z4 = false;
            }
            i = -1;
            yk1 yk1Var = new yk1(parentActivity, z9bVar, i4, j2, resourceProvider, c65Var, z4, P0.can_view_stars_revenue);
            z9bVar = z9bVar;
            z9bVar.n0 = yk1Var;
            yk1Var.a1.setCaptureSectionsDecoratorAllowed(true);
        } else {
            frameLayout = frameLayout3;
            i = -1;
        }
        boolean z5 = z;
        FrameLayout frameLayout4 = frameLayout;
        z9bVar.l0.setAdapter(new a9b(z9bVar, z5, R, z2, frameLayout4));
        boolean z6 = z9bVar.r0;
        if (R && !z6) {
            z3 = true;
        } else {
            z3 = false;
        }
        z9bVar.c = z3;
        if (z3) {
            if (z9bVar.g0) {
                z9bVar.l0.setPosition(z5 ? 1 : 0);
            } else if (z9bVar.h0) {
                z8b z8bVar = z9bVar.l0;
                if (!z6 && R) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                z8bVar.setPosition(i2 + (z5 ? 1 : 0));
            }
        }
        z9bVar.x0(z9bVar.l0.getCurrentPosition(), false);
        FrameLayout frameLayout5 = new FrameLayout(z9bVar.getParentActivity());
        frameLayout5.addView(z9bVar.l0, nqh.g());
        View view = new View(context);
        z9bVar.o0 = view;
        frameLayout5.addView(view, nqh.e(i, 0, 48));
        FrameLayout frameLayout6 = new FrameLayout(context);
        z9bVar.p0 = frameLayout6;
        frameLayout6.setVisibility(4);
        frameLayout5.addView(z9bVar.p0, nqh.g());
        frameLayout5.addView(z9bVar.simpleActionBar);
        if (z9bVar.c) {
            z9bVar.setBulletinDelegate(new o00((byte) 13));
            z9bVar.t0.setBackground(z9bVar.getBaseSimpleGlass().d(z9bVar.t0));
            frameLayout5.addView(z9bVar.t0, nqh.e(i, -2, 80));
        }
        z9bVar.fragmentView = frameLayout5;
        qz5 qz5Var = new qz5((byte) 1, context, z9bVar);
        z9bVar.W = qz5Var;
        qz5Var.setCaptureSectionsDecoratorAllowed(true);
        z9bVar.W.setSections(true);
        z9bVar.W.setClipToPadding(false);
        z9bVar.glassEngine.b(z9bVar.W);
        z9bVar.W.z1();
        LinearLayout linearLayout = new LinearLayout(context);
        z9bVar.e0 = linearLayout;
        linearLayout.setOrientation(1);
        ?? imageView = new ImageView(context);
        z9bVar.Z = imageView;
        imageView.setAutoRepeat(true);
        z9bVar.Z.f(2131624240, 120, 120, null);
        z9bVar.Z.d();
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(nm.o());
        int i5 = aje.xj;
        cke.X(textView, i5, null);
        textView.setTag(Integer.valueOf(i5));
        textView.setText(ki6.M0(2131748416, null));
        textView.setGravity(1);
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        int i6 = aje.yj;
        cke.X(textView2, i6, null);
        textView2.setTag(Integer.valueOf(i6));
        textView2.setText(ki6.M0(2131748415, null));
        textView2.setGravity(1);
        z9bVar.e0.addView(z9bVar.Z, nqh.t(120, 120, 1, 0, 0, 0, 20));
        z9bVar.e0.addView(textView, nqh.t(-2, -2, 1, 0, 0, 0, 10));
        z9bVar.e0.addView(textView2, nqh.r(-2, -2, 1));
        frameLayout4.addView(z9bVar.e0, nqh.d(240, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        f9b f9bVar = z9bVar.a0;
        if (f9bVar == null) {
            f9bVar = new f9b(z9bVar);
            z9bVar.a0 = f9bVar;
        }
        z9bVar.W.setAdapter(f9bVar);
        tb6 tb6Var = new tb6();
        z9bVar.X = tb6Var;
        z9bVar.W.setLayoutManager(tb6Var);
        z9bVar.b0 = new qe3();
        z9bVar.W.setItemAnimator(null);
        z9bVar.W.l(new hsa(z9bVar, (byte) 6));
        z9bVar.W.setOnItemClickListener(new i79(z9bVar, (byte) 17));
        z9bVar.W.setOnItemLongClickListener(new y8b(z9bVar));
        frameLayout4.addView(z9bVar.W);
        z9bVar.V = new u92(context, null, false, null);
        tub O02 = z9bVar.getMessagesController().O0(Long.valueOf(j));
        z9bVar.V.setChatAvatar(O02);
        z9bVar.simpleActionBar.setBackButtonDrawable(new ff0(false));
        mta mtaVar = z9bVar.simpleActionBar;
        if (O02 == null) {
            str = "";
        } else {
            str = O02.title;
        }
        mtaVar.setTitle(str);
        z9bVar.simpleActionBar.setActionBarMenuOnItemClick(new uv8(z9bVar, (byte) 19));
        z9bVar.V.i(aje.v0(null, i5, false), aje.v0(null, i6, false));
        boolean z7 = z9bVar.E0;
        uaa uaaVar = z9bVar.I0;
        if (z7) {
            z9bVar.e0.setAlpha(0.0f);
            nm.i3(uaaVar, 500L);
            z9bVar.e0.setVisibility(0);
            z9bVar.W.setVisibility(8);
        } else {
            nm.r(uaaVar);
            z9bVar.e0.setVisibility(8);
            z9bVar.W.setVisibility(0);
        }
        in0 c = z9bVar.getBaseSimpleGlass().c.c(z9bVar.s0, ksg.g(z9bVar.resourceProvider), false);
        vs8.s(c, nm.M(28.0f), 7.666f);
        z9bVar.s0.setBackground(c);
        z9bVar.glassEngine.c(z9bVar.l0);
        di0 baseSimpleGlass = z9bVar.getBaseSimpleGlass();
        z8b z8bVar2 = z9bVar.l0;
        mta mtaVar2 = z9bVar.simpleActionBar;
        wie wieVar = z9bVar.resourceProvider;
        baseSimpleGlass.n = frameLayout5;
        baseSimpleGlass.o = z8bVar2;
        baseSimpleGlass.a.c(z8bVar2);
        baseSimpleGlass.l(frameLayout5, mtaVar2, wieVar);
        z9bVar.q0 = new fo0(0, new y8b(z9bVar), h63.h, 380L, false);
        yk1 yk1Var2 = z9bVar.n0;
        if (yk1Var2 != null) {
            di0 baseSimpleGlass2 = z9bVar.getBaseSimpleGlass();
            View view2 = yk1Var2.d1.e;
            in0 c2 = baseSimpleGlass2.c.c(view2, null, false);
            c2.q(ksg.m(yk1Var2.q0));
            c2.r(nm.M(9.66f));
            c2.s(nm.M(18.0f));
            view2.setBackground(c2);
            View transactionTabs = z9bVar.n0.getTransactionTabs();
            ViewGroup.LayoutParams layoutParams = transactionTabs.getLayoutParams();
            nm.F2(transactionTabs);
            z9bVar.p0.addView(transactionTabs, layoutParams);
            z9bVar.n0.setTabsPinnedChangedListener(new zya(z9bVar, (byte) 14));
            z9bVar.q0.a(z9bVar.n0.i0, false);
        }
        frameLayout5.getViewTreeObserver().addOnPreDrawListener(new ec(z9bVar, (byte) 11));
        z9bVar.getBaseSimpleGlass().p = new tk3(z9bVar, frameLayout5, new bf(frameLayout5, (byte) 2), (byte) 1);
        z9bVar.getBaseSimpleGlass().o = null;
        z9bVar.simpleActionBar.setBackground(null);
        z9bVar.o0.setBackground(z9bVar.getBaseSimpleGlass().b(z9bVar.o0));
        nm.F2(z9bVar.V.e);
        frameLayout5.addView(z9bVar.V.e, nqh.e(42, 42, 53));
        z9bVar.l0();
        z9bVar.fragmentView.setBackgroundColor(z9bVar.getThemedColor(aje.U6));
        z9bVar.F0 = new n9b(z9bVar.a0, z9bVar.X);
        return z9bVar.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList;
        e eVar;
        e eVar2;
        e eVar3 = null;
        int i3 = 0;
        if (i == yv7.G5) {
            if (((wdb) objArr[0]) == this.G0) {
                u0();
                z0();
                if (this.a0 != null) {
                    this.W.setItemAnimator(null);
                    this.F0.e();
                }
            }
        } else if (i == yv7.Y2) {
            if (getParentLayout() != null) {
                tub tubVar = (tub) objArr[0];
                boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
                List fragmentStack = getParentLayout().getFragmentStack();
                if (fragmentStack.size() >= 2) {
                    eVar = (e) mq1.n(2, fragmentStack);
                } else {
                    eVar = null;
                }
                if (eVar instanceof ab2) {
                    ((ActionBarLayout) getParentLayout()).c0(eVar, false);
                }
                List fragmentStack2 = getParentLayout().getFragmentStack();
                if (fragmentStack2.size() >= 2) {
                    eVar2 = (e) mq1.n(2, fragmentStack2);
                } else {
                    eVar2 = null;
                }
                if (booleanValue) {
                    if (fragmentStack2.size() >= 3) {
                        eVar3 = (e) mq1.n(3, fragmentStack2);
                    }
                    if (eVar2 instanceof ProfileActivity) {
                        ((ActionBarLayout) getParentLayout()).c0(eVar2, false);
                    }
                    finishFragment();
                    if (eVar3 instanceof yv1) {
                        xo0.f(eVar3, tubVar, true);
                        return;
                    }
                    return;
                }
                finishFragment();
                if (eVar2 instanceof ProfileActivity) {
                    xo0.f(eVar2, tubVar, false);
                }
            }
        } else if (i == yv7.C) {
            if (((Integer) objArr[10]).intValue() == this.classGuid) {
                ArrayList arrayList2 = (ArrayList) objArr[2];
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList2.size();
                int i4 = 0;
                while (true) {
                    arrayList = this.y0;
                    if (i4 >= size) {
                        break;
                    }
                    xa7 xa7Var = (xa7) arrayList2.get(i4);
                    int i5 = this.w0.get(xa7Var.j1(), -1);
                    if (i5 >= 0 && ((x9b) arrayList.get(i5)).b() == xa7Var.j1()) {
                        if (xa7Var.Z) {
                            arrayList3.add((x9b) arrayList.get(i5));
                        } else {
                            ((x9b) arrayList.get(i5)).b = xa7Var;
                        }
                    }
                    i4++;
                }
                arrayList.removeAll(arrayList3);
                ArrayList arrayList4 = this.z0;
                arrayList4.clear();
                int size2 = arrayList.size();
                while (true) {
                    if (i3 >= size2) {
                        break;
                    }
                    x9b x9bVar = (x9b) arrayList.get(i3);
                    if (x9bVar.b == null) {
                        this.v0 = x9bVar.b();
                        break;
                    } else {
                        arrayList4.add(x9bVar);
                        i3++;
                    }
                }
                if (arrayList4.size() < 20) {
                    s0();
                }
                z0();
                if (this.a0 != null) {
                    this.W.setItemAnimator(null);
                    this.F0.e();
                }
            }
        } else if (i == yv7.V) {
            vub vubVar = (vub) objArr[0];
            if (vubVar.id == this.b && this.a == null) {
                this.a = vubVar;
                t0();
            }
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        m9b m9bVar;
        m9b m9bVar2;
        v20 v20Var = new v20(this, (byte) 19);
        ArrayList arrayList = new ArrayList();
        int i = 0;
        arrayList.add(new eke(this.W, 0, new Class[]{fm1.class}, new String[]{"textView"}, (Drawable[]) null, (dke) null, aje.d5));
        if (this.f0) {
            while (i < 6) {
                if (i == 0) {
                    m9bVar2 = this.d;
                } else if (i == 1) {
                    m9bVar2 = this.L;
                } else if (i == 2) {
                    m9bVar2 = this.M;
                } else if (i == 3) {
                    m9bVar2 = this.N;
                } else if (i == 4) {
                    m9bVar2 = this.O;
                } else {
                    m9bVar2 = this.P;
                }
                v0(m9bVar2, arrayList, v20Var);
                i++;
            }
        } else {
            while (i < 12) {
                if (i == 0) {
                    m9bVar = this.d;
                } else if (i == 1) {
                    m9bVar = this.h;
                } else if (i == 2) {
                    m9bVar = this.n;
                } else if (i == 3) {
                    m9bVar = this.r;
                } else if (i == 4) {
                    m9bVar = this.s;
                } else if (i == 5) {
                    m9bVar = this.w;
                } else if (i == 6) {
                    m9bVar = this.y;
                } else if (i == 7) {
                    m9bVar = this.e;
                } else if (i == 8) {
                    m9bVar = this.x;
                } else if (i == 9) {
                    m9bVar = this.H;
                } else if (i == 10) {
                    m9bVar = this.I;
                } else {
                    m9bVar = this.J;
                }
                v0(m9bVar, arrayList, v20Var);
                i++;
            }
        }
        return arrayList;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (ro2.h(aje.v0(null, aje.X5, false)) <= 0.699999988079071d) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        z8b z8bVar;
        if (motionEvent != null && this.n0 != null && (z8bVar = this.l0) != null) {
            View currentView = z8bVar.getCurrentView();
            yk1 yk1Var = this.n0;
            if (currentView == yk1Var && yk1Var.H((motionEvent.getX() - this.l0.getX()) - this.n0.getX(), (motionEvent.getY() - this.l0.getY()) - this.n0.getY())) {
                return false;
            }
        }
        z8b z8bVar2 = this.l0;
        if (z8bVar2 != null && (z8bVar2.b != 0 || z8bVar2.c != 1.0f)) {
            return false;
        }
        return super.isSwipeBackEnabled(motionEvent);
    }

    public final void k0() {
        uy uyVar = this.c0;
        if (uyVar != null) {
            uyVar.b = true;
        }
        int childCount = this.W.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.W.getChildAt(i);
            if (childAt instanceof l9b) {
                ((l9b) childAt).b.x0.d(false, true);
            }
        }
    }

    public final void l0() {
        int i;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        if (this.o0 != null) {
            int M = nm.M(44.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
            ViewGroup.LayoutParams layoutParams = this.o0.getLayoutParams();
            if (layoutParams.height != M) {
                layoutParams.height = M;
                this.o0.setLayoutParams(layoutParams);
            }
            B0();
        }
        if (this.c) {
            i = nm.M(72.0f);
        } else {
            i = 0;
        }
        nm.A3(this.V.e, 0, ((a.getCurrentActionBarHeight() - nm.M(42.0f)) / 2) + this.mSystemInsets.b, nm.M(6.0f), 0);
        this.t0.setPadding(0, 0, 0, this.mSystemInsets.d);
        qz5 qz5Var = this.W;
        if (qz5Var != null) {
            dx5 dx5Var = this.mSystemInsets;
            di0.i(qz5Var, dx5Var.b, dx5Var.d, currentActionBarHeight, i);
        }
        gi1 gi1Var = this.m0;
        if (gi1Var != null) {
            kf9 kf9Var = gi1Var.J;
            dx5 dx5Var2 = this.mSystemInsets;
            di0.i(kf9Var, dx5Var2.b, dx5Var2.d, currentActionBarHeight, i);
        }
        yk1 yk1Var = this.n0;
        if (yk1Var != null) {
            dx5 dx5Var3 = this.mSystemInsets;
            int i2 = dx5Var3.b;
            int i3 = dx5Var3.d;
            yk1Var.X0 = i2;
            yk1Var.Y0 = i3;
            yk1Var.Z0 = i;
            int z = h50.z(48.0f, i2, -nm.M(8.0f));
            int z2 = h50.z(48.0f, i3, -nm.M(8.0f));
            t4f t4fVar = yk1Var.a1;
            nm.A3(t4fVar, 0, z, 0, z2);
            t4fVar.setPadding(t4fVar.getPaddingLeft(), (a.getCurrentActionBarHeight() + i2) - z, t4fVar.getPaddingRight(), (i3 + i) - z2);
            yk1Var.A(-z, -z2);
            yk1Var.C();
            yk1Var.requestLayout();
            yk1Var.invalidate();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        fha fhaVar = this.J0;
        if (fhaVar != null) {
            fhaVar.a();
            this.J0 = null;
        }
        yv7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        fha fhaVar2 = new fha(notificationCenter, this);
        fhaVar2.b(yv7.C);
        fhaVar2.b(yv7.V);
        fhaVar2.b(yv7.Y2);
        fhaVar2.b(yv7.G5);
        this.J0 = fhaVar2;
        deb S1 = getMessagesController().S1();
        long j = this.b;
        wdb z = S1.z(2, -1, -j, true);
        this.G0 = z;
        if (z != null) {
            this.H0 = z.o();
        }
        if (this.a != null) {
            t0();
        } else {
            gj7.w1(this.currentAccount).j3(this.classGuid, j, true);
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        fha fhaVar = this.J0;
        if (fhaVar != null) {
            fhaVar.a();
            this.J0 = null;
        }
        ze[] zeVarArr = this.k0;
        ze zeVar = zeVarArr[0];
        if (zeVar != null) {
            zeVar.dismiss();
            zeVarArr[0] = null;
        }
        wdb wdbVar = this.G0;
        if (wdbVar != null) {
            wdbVar.z(this.H0);
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        l0();
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            u92 u92Var = this.V;
            if (u92Var != null) {
                u92Var.i(aje.v0(null, aje.xj, false), aje.v0(null, aje.yj, false));
            }
            A0();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    public final void p0(m9b[] m9bVarArr) {
        f9b f9bVar = this.a0;
        if (f9bVar != null) {
            f9bVar.E();
            this.W.setItemAnimator(null);
            this.a0.f();
        }
        this.E0 = false;
        LinearLayout linearLayout = this.e0;
        if (linearLayout != null && linearLayout.getVisibility() == 0) {
            nm.r(this.I0);
            this.e0.animate().alpha(0.0f).setDuration(230L).setListener(new jxa(this, (byte) 3));
            this.W.setVisibility(0);
            this.W.setAlpha(0.0f);
            this.W.animate().alpha(1.0f).setDuration(230L).start();
            for (m9b m9bVar : m9bVarArr) {
                if (m9bVar != null && m9bVar.d == null && m9bVar.f != null) {
                    m9bVar.a(this.currentAccount, this.classGuid, this.a.stats_dc, new hq1(this, m9bVar, (byte) 1));
                }
            }
        }
    }

    public final void q0(TLObject tLObject) {
        ArrayList arrayList = new ArrayList();
        if (tLObject instanceof pcd) {
            ArrayList<TLRPC.Message> arrayList2 = ((pcd) tLObject).messages;
            for (int i = 0; i < arrayList2.size(); i++) {
                arrayList.add(new xa7(this.currentAccount, arrayList2.get(i), false, true));
            }
            getMessagesStorage().o1(arrayList2, false, true, true, 0, false, 0, 0L);
        }
        nm.h3(new v8b(this, arrayList, (byte) 1));
    }

    public final void r0(TLObject tLObject) {
        final z9b z9bVar;
        ?? r10;
        String str;
        String str2;
        float abs;
        boolean z;
        float abs2;
        boolean z2;
        float abs3;
        boolean z3;
        float abs4;
        boolean z4;
        ArrayList arrayList;
        ArrayList arrayList2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        float abs5;
        boolean z5;
        float abs6;
        boolean z6;
        float abs7;
        boolean z7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        int i = 10;
        if (tLObject instanceof chd) {
            chd chdVar = (chd) tLObject;
            final m9b[] m9bVarArr = {o0(chdVar.iv_interactions_graph, ki6.M0(2131748915, "IVInteractionsChartTitle"), 1, false), o0(chdVar.followers_graph, ki6.M0(2131750528, "FollowersChartTitle"), 0, false), o0(chdVar.top_hours_graph, ki6.M0(2131743481, "TopHoursChartTitle"), 0, false), o0(chdVar.interactions_graph, ki6.M0(2131742976, "ViewsAndSharesChartTitle"), 1, false), o0(chdVar.growth_graph, ki6.M0(2131749017, "GrowthChartTitle"), 0, false), o0(chdVar.views_by_source_graph, ki6.M0(2131742975, "ViewsBySourceChartTitle"), 2, false), o0(chdVar.new_followers_by_source_graph, ki6.M0(2131747908, "NewFollowersBySourceChartTitle"), 2, false), o0(chdVar.languages_graph, ki6.M0(2131748680, "LanguagesChartTitle"), 4, true), o0(chdVar.mute_graph, ki6.M0(2131747485, "NotificationsChartTitle"), 0, false), o0(chdVar.reactions_by_emotion_graph, ki6.M0(2131745949, "ReactionsByEmotionChartTitle"), 2, false), o0(chdVar.story_interactions_graph, ki6.M0(2131744109, "StoryInteractionsChartTitle"), 1, false), o0(chdVar.story_reactions_by_emotion_graph, ki6.M0(2131743954, "StoryReactionsByEmotionChartTitle"), 2, false)};
            m9b m9bVar = m9bVarArr[2];
            if (m9bVar != null) {
                m9bVar.n = true;
            }
            ?? obj = new Object();
            fha a = v9b.a(chdVar.reactions_per_post);
            str2 = "+";
            obj.o = ki6.M0(2131745942, "ReactionsPerPost");
            obj.p = (String) a.b;
            obj.q = (String) a.e;
            obj.r = ((Boolean) a.c).booleanValue();
            obj.s = ((Boolean) a.d).booleanValue();
            fha a2 = v9b.a(chdVar.reactions_per_story);
            obj.t = ki6.M0(2131745941, "ReactionsPerStory");
            obj.u = (String) a2.b;
            obj.v = (String) a2.e;
            obj.w = ((Boolean) a2.c).booleanValue();
            obj.x = ((Boolean) a2.d).booleanValue();
            fha a3 = v9b.a(chdVar.views_per_story);
            obj.y = ki6.M0(2131742973, "ViewsPerStory");
            obj.z = (String) a3.b;
            obj.A = (String) a3.e;
            obj.B = ((Boolean) a3.c).booleanValue();
            obj.C = ((Boolean) a3.d).booleanValue();
            fha a4 = v9b.a(chdVar.shares_per_story);
            obj.D = ki6.M0(2131744953, "SharesPerStory");
            obj.E = (String) a4.b;
            obj.F = (String) a4.e;
            obj.G = ((Boolean) a4.c).booleanValue();
            obj.H = ((Boolean) a4.d).booleanValue();
            erc ercVar = chdVar.followers;
            String str15 = "TopHoursChartTitle";
            double d = ercVar.current;
            double d2 = ercVar.previous;
            int i2 = (int) (d - d2);
            if (d2 == 0.0d) {
                abs5 = 0.0f;
            } else {
                abs5 = Math.abs((i2 / ((float) d2)) * 100.0f);
            }
            obj.a = ki6.M0(2131750528, "FollowersChartTitle");
            obj.b = nm.p0((int) chdVar.followers.current, 0);
            if (i2 != 0 && abs5 != 0.0f) {
                int i3 = (int) abs5;
                if (abs5 == i3) {
                    Locale locale = Locale.ENGLISH;
                    if (i2 <= 0) {
                        str14 = "";
                    } else {
                        str14 = str2;
                    }
                    obj.c = (str14 + nm.p0(i2, 0)) + " (" + i3 + "%)";
                } else {
                    Locale locale2 = Locale.ENGLISH;
                    if (i2 <= 0) {
                        str13 = "";
                    } else {
                        str13 = str2;
                    }
                    obj.c = String.format(locale2, "%s (%.1f%s)", str13 + nm.p0(i2, 0), Float.valueOf(abs5), "%");
                }
            } else {
                obj.c = "";
            }
            if (i2 >= 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            obj.d = z5;
            erc ercVar2 = chdVar.shares_per_post;
            double d3 = ercVar2.current;
            double d4 = ercVar2.previous;
            int i4 = (int) (d3 - d4);
            if (d4 == 0.0d) {
                abs6 = 0.0f;
            } else {
                abs6 = Math.abs((i4 / ((float) d4)) * 100.0f);
            }
            obj.i = ki6.M0(2131744954, "SharesPerPost");
            obj.j = nm.p0((int) chdVar.shares_per_post.current, 0);
            if (i4 != 0 && abs6 != 0.0f) {
                int i5 = (int) abs6;
                if (abs6 == i5) {
                    Locale locale3 = Locale.ENGLISH;
                    if (i4 <= 0) {
                        str12 = "";
                    } else {
                        str12 = str2;
                    }
                    obj.k = (str12 + nm.p0(i4, 0)) + " (" + i5 + "%)";
                } else {
                    Locale locale4 = Locale.ENGLISH;
                    if (i4 <= 0) {
                        str11 = "";
                    } else {
                        str11 = str2;
                    }
                    obj.k = String.format(locale4, "%s (%.1f%s)", str11 + nm.p0(i4, 0), Float.valueOf(abs6), "%");
                }
            } else {
                obj.k = "";
            }
            if (i4 >= 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            obj.l = z6;
            erc ercVar3 = chdVar.views_per_post;
            double d5 = ercVar3.current;
            double d6 = ercVar3.previous;
            int i6 = (int) (d5 - d6);
            if (d6 == 0.0d) {
                abs7 = 0.0f;
            } else {
                abs7 = Math.abs((i6 / ((float) d6)) * 100.0f);
            }
            obj.e = ki6.M0(2131742974, "ViewsPerPost");
            obj.f = nm.p0((int) chdVar.views_per_post.current, 0);
            if (i6 != 0 && abs7 != 0.0f) {
                int i7 = (int) abs7;
                if (abs7 == i7) {
                    Locale locale5 = Locale.ENGLISH;
                    if (i6 <= 0) {
                        str10 = "";
                    } else {
                        str10 = str2;
                    }
                    obj.g = (str10 + nm.p0(i6, 0)) + " (" + i7 + "%)";
                } else {
                    Locale locale6 = Locale.ENGLISH;
                    if (i6 <= 0) {
                        str9 = "";
                    } else {
                        str9 = str2;
                    }
                    obj.g = String.format(locale6, "%s (%.1f%s)", str9 + nm.p0(i6, 0), Float.valueOf(abs7), "%");
                }
            } else {
                obj.g = "";
            }
            if (i6 >= 0) {
                z7 = true;
            } else {
                z7 = false;
            }
            obj.h = z7;
            nrc nrcVar = chdVar.enabled_notifications;
            float f = (float) ((nrcVar.part / nrcVar.total) * 100.0d);
            obj.m = ki6.M0(2131751066, "EnabledNotifications");
            int i8 = (int) f;
            if (f == i8) {
                Locale locale7 = Locale.ENGLISH;
                obj.n = mq1.o(i8, "%");
            } else {
                obj.n = String.format(Locale.ENGLISH, "%.2f%s", Float.valueOf(f), "%");
            }
            z9bVar = this;
            z9bVar.f = obj;
            frc frcVar = chdVar.period;
            z9bVar.i0 = frcVar.max_date * 1000;
            z9bVar.j0 = frcVar.min_date * 1000;
            ArrayList arrayList3 = z9bVar.y0;
            arrayList3.clear();
            ArrayList arrayList4 = new ArrayList();
            ArrayList<zjc> arrayList5 = chdVar.recent_posts_interactions;
            int size = arrayList5.size();
            int i9 = 0;
            int i10 = 0;
            int i11 = 0;
            while (i11 < size) {
                zjc zjcVar = arrayList5.get(i11);
                int i12 = i11 + 1;
                ArrayList<zjc> arrayList6 = arrayList5;
                zjc zjcVar2 = zjcVar;
                int i13 = size;
                ?? obj2 = new Object();
                obj2.a = zjcVar2;
                if (zjcVar2 instanceof akc) {
                    arrayList3.add(obj2);
                    str8 = str15;
                    z9bVar.w0.put(obj2.b(), i9);
                    i9++;
                } else {
                    str8 = str15;
                }
                if (zjcVar2 instanceof bkc) {
                    arrayList4.add(Integer.valueOf(obj2.b()));
                    z9bVar.A0.add(obj2);
                    z9bVar.x0.put(obj2.b(), i10);
                    i10++;
                }
                size = i13;
                arrayList5 = arrayList6;
                i11 = i12;
                str15 = str8;
            }
            str = str15;
            nm.h3(new v8b(z9bVar, arrayList4, (byte) 0));
            if (arrayList3.size() > 0) {
                int b = ((x9b) arrayList3.get(0)).b();
                int size2 = arrayList3.size();
                xl7 messagesStorage = z9bVar.getMessagesStorage();
                int i14 = z9bVar.classGuid;
                messagesStorage.getClass();
                messagesStorage.a.b(new ek7(messagesStorage, wne.d(null, "MessagesStorage.getMessages: storageQueue.postRunnable"), null, -z9bVar.b, 0L, size2, b, 0, 0, i14, 0, 0, 0L, 0, true, false));
            }
            r10 = 0;
            nm.h3(new Runnable(z9bVar) {
                public final z9b b;

                {
                    this.b = z9bVar;
                }

                @Override
                public final void run() {
                    byte b2 = r3;
                    m9b[] m9bVarArr2 = m9bVarArr;
                    z9b z9bVar2 = this.b;
                    z9bVar2.getClass();
                    switch (b2) {
                        case 0:
                            z9bVar2.r = m9bVarArr2[0];
                            z9bVar2.h = m9bVarArr2[1];
                            z9bVar2.e = m9bVarArr2[2];
                            z9bVar2.n = m9bVarArr2[3];
                            z9bVar2.d = m9bVarArr2[4];
                            z9bVar2.s = m9bVarArr2[5];
                            z9bVar2.w = m9bVarArr2[6];
                            z9bVar2.x = m9bVarArr2[7];
                            z9bVar2.y = m9bVarArr2[8];
                            z9bVar2.H = m9bVarArr2[9];
                            z9bVar2.I = m9bVarArr2[10];
                            z9bVar2.J = m9bVarArr2[11];
                            z9bVar2.p0(m9bVarArr2);
                            return;
                        default:
                            z9bVar2.d = m9bVarArr2[0];
                            z9bVar2.L = m9bVarArr2[1];
                            z9bVar2.M = m9bVarArr2[2];
                            z9bVar2.N = m9bVarArr2[3];
                            z9bVar2.O = m9bVarArr2[4];
                            z9bVar2.P = m9bVarArr2[5];
                            z9bVar2.e = m9bVarArr2[6];
                            z9bVar2.Q = m9bVarArr2[7];
                            z9bVar2.p0(m9bVarArr2);
                            return;
                    }
                }
            });
        } else {
            z9bVar = this;
            r10 = 0;
            str = "TopHoursChartTitle";
            str2 = "+";
        }
        if (tLObject instanceof ehd) {
            ehd ehdVar = (ehd) tLObject;
            m9b o0 = o0(ehdVar.growth_graph, ki6.M0(2131749017, "GrowthChartTitle"), r10, r10);
            m9b o02 = o0(ehdVar.members_graph, ki6.M0(2131749069, "GroupMembersChartTitle"), r10, r10);
            m9b o03 = o0(ehdVar.new_members_by_source_graph, ki6.M0(2131747905, "NewMembersBySourceChartTitle"), 2, r10);
            m9b o04 = o0(ehdVar.languages_graph, ki6.M0(2131748257, "MembersLanguageChartTitle"), 4, true);
            m9b o05 = o0(ehdVar.messages_graph, ki6.M0(2131748096, "MessagesChartTitle"), 2, r10);
            m9b o06 = o0(ehdVar.actions_graph, ki6.M0(2131754482, "ActionsChartTitle"), 1, r10);
            m9b o07 = o0(ehdVar.top_hours_graph, ki6.M0(2131743481, str), r10, r10);
            m9b o08 = o0(ehdVar.weekdays_graph, ki6.M0(2131743482, "TopDaysOfWeekChartTitle"), 4, r10);
            final m9b[] m9bVarArr2 = new m9b[8];
            m9bVarArr2[r10] = o0;
            m9bVarArr2[1] = o02;
            m9bVarArr2[2] = o03;
            m9bVarArr2[3] = o04;
            m9bVarArr2[4] = o05;
            m9bVarArr2[5] = o06;
            m9bVarArr2[6] = o07;
            m9bVarArr2[7] = o08;
            m9b m9bVar2 = m9bVarArr2[6];
            if (m9bVar2 != null) {
                m9bVar2.n = true;
            }
            m9b m9bVar3 = m9bVarArr2[7];
            if (m9bVar3 != null) {
                m9bVar3.o = true;
            }
            ?? obj3 = new Object();
            erc ercVar4 = ehdVar.members;
            double d7 = ercVar4.current;
            double d8 = ercVar4.previous;
            int i15 = (int) (d7 - d8);
            if (d8 == 0.0d) {
                abs = 0.0f;
            } else {
                abs = Math.abs((i15 / ((float) d8)) * 100.0f);
            }
            obj3.a = ki6.M0(2131748256, "MembersOverviewTitle");
            obj3.b = nm.p0((int) ehdVar.members.current, 0);
            if (i15 != 0 && abs != 0.0f) {
                int i16 = (int) abs;
                if (abs == i16) {
                    Locale locale8 = Locale.ENGLISH;
                    if (i15 <= 0) {
                        str7 = "";
                    } else {
                        str7 = str2;
                    }
                    obj3.c = (str7 + nm.p0(i15, 0)) + " (" + i16 + "%)";
                } else {
                    Locale locale9 = Locale.ENGLISH;
                    if (i15 <= 0) {
                        str6 = "";
                    } else {
                        str6 = str2;
                    }
                    obj3.c = String.format(locale9, "%s (%.1f%s)", str6 + nm.p0(i15, 0), Float.valueOf(abs), "%");
                }
            } else {
                obj3.c = "";
            }
            if (i15 >= 0) {
                z = true;
            } else {
                z = false;
            }
            obj3.d = z;
            erc ercVar5 = ehdVar.viewers;
            double d9 = ercVar5.current;
            double d10 = ercVar5.previous;
            int i17 = (int) (d9 - d10);
            if (d10 == 0.0d) {
                abs2 = 0.0f;
            } else {
                abs2 = Math.abs((i17 / ((float) d10)) * 100.0f);
            }
            obj3.i = ki6.M0(2131742978, "ViewingMembers");
            obj3.j = nm.p0((int) ehdVar.viewers.current, 0);
            if (i17 != 0 && abs2 != 0.0f) {
                Locale locale10 = Locale.ENGLISH;
                if (i17 <= 0) {
                    str5 = "";
                } else {
                    str5 = str2;
                }
                obj3.k = str5 + nm.p0(i17, 0);
            } else {
                obj3.k = "";
            }
            if (i17 >= 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            obj3.l = z2;
            erc ercVar6 = ehdVar.posters;
            double d11 = ercVar6.current;
            double d12 = ercVar6.previous;
            int i18 = (int) (d11 - d12);
            if (d12 == 0.0d) {
                abs3 = 0.0f;
            } else {
                abs3 = Math.abs((i18 / ((float) d12)) * 100.0f);
            }
            obj3.m = ki6.M0(2131746633, "PostingMembers");
            obj3.n = nm.p0((int) ehdVar.posters.current, 0);
            if (i18 != 0 && abs3 != 0.0f) {
                Locale locale11 = Locale.ENGLISH;
                if (i18 <= 0) {
                    str4 = "";
                } else {
                    str4 = str2;
                }
                obj3.o = str4 + nm.p0(i18, 0);
            } else {
                obj3.o = "";
            }
            if (i18 >= 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            obj3.p = z3;
            erc ercVar7 = ehdVar.messages;
            double d13 = ercVar7.current;
            double d14 = ercVar7.previous;
            int i19 = (int) (d13 - d14);
            if (d14 == 0.0d) {
                abs4 = 0.0f;
            } else {
                abs4 = Math.abs((i19 / ((float) d14)) * 100.0f);
            }
            obj3.e = ki6.M0(2131748087, "MessagesOverview");
            obj3.f = nm.p0((int) ehdVar.messages.current, 0);
            if (i19 != 0 && abs4 != 0.0f) {
                Locale locale12 = Locale.ENGLISH;
                if (i19 <= 0) {
                    str3 = "";
                } else {
                    str3 = str2;
                }
                obj3.g = str3 + nm.p0(i19, 0);
            } else {
                obj3.g = "";
            }
            if (i19 >= 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            obj3.h = z4;
            z9bVar.K = obj3;
            frc frcVar2 = ehdVar.period;
            z9bVar.i0 = frcVar2.max_date * 1000;
            z9bVar.j0 = frcVar2.min_date * 1000;
            ArrayList<mrc> arrayList7 = ehdVar.top_posters;
            if (arrayList7 != null && !arrayList7.isEmpty()) {
                int i20 = 0;
                while (true) {
                    int size3 = ehdVar.top_posters.size();
                    arrayList = z9bVar.R;
                    arrayList2 = z9bVar.S;
                    if (i20 >= size3) {
                        break;
                    }
                    mrc mrcVar = ehdVar.top_posters.get(i20);
                    ArrayList<qzc> arrayList8 = ehdVar.users;
                    ?? obj4 = new Object();
                    obj4.a = t9b.a(arrayList8, mrcVar.user_id);
                    StringBuilder sb = new StringBuilder();
                    int i21 = mrcVar.messages;
                    if (i21 > 0) {
                        sb.append(ki6.G(i21, "messages", new Object[0]));
                    }
                    if (mrcVar.avg_chars > 0) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append(ki6.a0("CharactersPerMessage", null, 2131752178, ki6.G(mrcVar.avg_chars, "Characters", new Object[0])));
                    }
                    obj4.b = sb.toString();
                    int i22 = i;
                    if (arrayList2.size() < i22) {
                        arrayList2.add(obj4);
                    }
                    arrayList.add(obj4);
                    i20++;
                    i = i22;
                }
                if (arrayList.size() - arrayList2.size() < 2) {
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                }
            }
            ArrayList<krc> arrayList9 = ehdVar.top_admins;
            if (arrayList9 != null && !arrayList9.isEmpty()) {
                for (int i23 = 0; i23 < ehdVar.top_admins.size(); i23++) {
                    krc krcVar = ehdVar.top_admins.get(i23);
                    ArrayList<qzc> arrayList10 = ehdVar.users;
                    ?? obj5 = new Object();
                    obj5.a = t9b.a(arrayList10, krcVar.user_id);
                    StringBuilder sb2 = new StringBuilder();
                    int i24 = krcVar.deleted;
                    if (i24 > 0) {
                        sb2.append(ki6.G(i24, "Deletions", new Object[0]));
                    }
                    if (krcVar.banned > 0) {
                        if (sb2.length() > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(ki6.G(krcVar.banned, "Bans", new Object[0]));
                    }
                    if (krcVar.kicked > 0) {
                        if (sb2.length() > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(ki6.G(krcVar.kicked, "Restrictions", new Object[0]));
                    }
                    obj5.b = sb2.toString();
                    z9bVar.U.add(obj5);
                }
            }
            ArrayList<lrc> arrayList11 = ehdVar.top_inviters;
            if (arrayList11 != null && !arrayList11.isEmpty()) {
                for (int i25 = 0; i25 < ehdVar.top_inviters.size(); i25++) {
                    lrc lrcVar = ehdVar.top_inviters.get(i25);
                    ArrayList<qzc> arrayList12 = ehdVar.users;
                    ?? obj6 = new Object();
                    obj6.a = t9b.a(arrayList12, lrcVar.user_id);
                    int i26 = lrcVar.invitations;
                    if (i26 > 0) {
                        obj6.b = ki6.G(i26, "Invitations", new Object[0]);
                    } else {
                        obj6.b = "";
                    }
                    z9bVar.T.add(obj6);
                }
            }
            nm.h3(new Runnable(z9bVar) {
                public final z9b b;

                {
                    this.b = z9bVar;
                }

                @Override
                public final void run() {
                    byte b2 = r3;
                    m9b[] m9bVarArr22 = m9bVarArr2;
                    z9b z9bVar2 = this.b;
                    z9bVar2.getClass();
                    switch (b2) {
                        case 0:
                            z9bVar2.r = m9bVarArr22[0];
                            z9bVar2.h = m9bVarArr22[1];
                            z9bVar2.e = m9bVarArr22[2];
                            z9bVar2.n = m9bVarArr22[3];
                            z9bVar2.d = m9bVarArr22[4];
                            z9bVar2.s = m9bVarArr22[5];
                            z9bVar2.w = m9bVarArr22[6];
                            z9bVar2.x = m9bVarArr22[7];
                            z9bVar2.y = m9bVarArr22[8];
                            z9bVar2.H = m9bVarArr22[9];
                            z9bVar2.I = m9bVarArr22[10];
                            z9bVar2.J = m9bVarArr22[11];
                            z9bVar2.p0(m9bVarArr22);
                            return;
                        default:
                            z9bVar2.d = m9bVarArr22[0];
                            z9bVar2.L = m9bVarArr22[1];
                            z9bVar2.M = m9bVarArr22[2];
                            z9bVar2.N = m9bVarArr22[3];
                            z9bVar2.O = m9bVarArr22[4];
                            z9bVar2.P = m9bVarArr22[5];
                            z9bVar2.e = m9bVarArr22[6];
                            z9bVar2.Q = m9bVarArr22[7];
                            z9bVar2.p0(m9bVarArr22);
                            return;
                    }
                }
            });
        }
    }

    public final void s0() {
        xqd xqdVar = new xqd();
        xqdVar.id = new ArrayList<>();
        ArrayList arrayList = this.y0;
        int size = arrayList.size();
        int i = 0;
        for (int i2 = this.w0.get(this.v0); i2 < size; i2++) {
            if (((x9b) arrayList.get(i2)).b == null) {
                xqdVar.id.add(gj7.l1(((x9b) arrayList.get(i2)).b()));
                i++;
                if (i > 50) {
                    break;
                }
            }
        }
        xqdVar.channel = gj7.w1(this.currentAccount).j1(this.b);
        this.D0 = true;
        getConnectionsManager().sendRequest(xqdVar, new u8b(this, (byte) 0));
    }

    public final void t0() {
        TLMethod<?> tLMethod;
        if (this.r0) {
            return;
        }
        boolean z = this.f0;
        long j = this.b;
        if (z) {
            ?? tLMethod2 = new TLMethod();
            tLMethod2.channel = gj7.w1(this.currentAccount).j1(j);
            tLMethod = tLMethod2;
        } else {
            ?? tLMethod3 = new TLMethod();
            tLMethod3.channel = gj7.w1(this.currentAccount).j1(j);
            tLMethod = tLMethod3;
        }
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod, new u8b(this, (byte) 1), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
    }

    public final void u0() {
        ArrayList arrayList = this.B0;
        arrayList.clear();
        ArrayList arrayList2 = this.A0;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            x9b x9bVar = (x9b) obj;
            xa7 f = this.G0.f(x9bVar.b());
            if (f != null) {
                x9bVar.b = f;
                arrayList.add(x9bVar);
            }
        }
        this.x0.clear();
        arrayList2.clear();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void w0(View view) {
        if (view instanceof l9b) {
            return;
        }
        if ((view instanceof yka) && !this.W.h1()) {
            Drawable background = view.getBackground();
            if (background instanceof vo2) {
                vo2 vo2Var = (vo2) background;
                if ((vo2Var.a instanceof ColorDrawable) && vo2Var.b != null) {
                    int v0 = aje.v0(null, aje.V6, false);
                    if (this.K0 == null || this.L0 != v0) {
                        this.L0 = v0;
                        this.K0 = new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY);
                    }
                    ((ColorDrawable) vo2Var.a).setColor(aje.v0(null, aje.U6, false));
                    vo2Var.b.setColorFilter(this.K0);
                    view.invalidate();
                    return;
                }
            }
            vo2 vo2Var2 = new vo2(new ColorDrawable(aje.v0(null, aje.U6, false)), aje.Y0(org.telegram.messenger.a.b, 2131231238, aje.V6), 0, 0);
            vo2Var2.x = true;
            view.setBackground(vo2Var2);
        } else if (view instanceof fm1) {
            ((fm1) view).a();
        }
    }

    public final void x0(int i, boolean z) {
        boolean z2;
        int i2 = 0;
        while (true) {
            g75[] g75VarArr = this.u0;
            if (i2 < g75VarArr.length) {
                g75 g75Var = g75VarArr[i2];
                if (i2 == i) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                g75Var.f(z2, z);
                i2++;
            } else {
                return;
            }
        }
    }

    public final void y0(boolean z, float f) {
        for (int i = 0; i < this.u0.length; i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(i - f));
            g75 g75Var = this.u0[i];
            g75Var.N = max;
            g75Var.M = z;
            g75Var.invalidate();
        }
        this.s0.invalidate();
    }

    public final void z0() {
        ArrayList arrayList = this.C0;
        arrayList.clear();
        arrayList.addAll(this.z0);
        arrayList.addAll(this.B0);
        Collections.sort(arrayList, Collections.reverseOrder(Comparator$CC.comparingLong(new pf((byte) 4))));
    }
}
