package org.telegram.ui;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public class WallpapersListActivity extends org.telegram.ui.ActionBar.e implements ss7 {
    public static final int[][] k0 = {new int[]{-2368069, -9722489, -2762611, -7817084}, new int[]{-7487253, -4599318, -3755537, -1320977}, new int[]{-6832405, -5117462, -3755537, -1067044}, new int[]{-7676942, -7827988, -1859606, -9986835}, new int[]{-5190165, -6311702, -4461867, -5053475}, new int[]{-2430264, -6114049, -1258497, -4594945}, new int[]{-2298990, -7347754, -9985038, -8006011}, new int[]{-1399954, -990074, -876865, -1523602}, new int[]{-15438, -1916673, -6222, -471346}, new int[]{-2891798}, new int[]{-5913125}, new int[]{-9463352}, new int[]{-2956375}, new int[]{-5974898}, new int[]{-8537234}, new int[]{-1647186}, new int[]{-2769263}, new int[]{-3431303}, new int[]{-1326919}, new int[]{-2054243}, new int[]{-3573648}, new int[]{-1328696}, new int[]{-2056777}, new int[]{-2984557}, new int[]{-2440467}, new int[]{-2906649}, new int[]{-4880430}, new int[]{-4013331}, new int[]{-5921305}, new int[]{-8421424}, new int[]{-4005139}, new int[]{-5908761}, new int[]{-8406320}, new int[]{-2702663}, new int[]{-6518654}, new int[]{-16777216}};
    public static final int[][] l0 = {new int[]{-14797481, -15394250, -14924974, -14006975}, new int[]{-14867905, -14870478, -14997181, -15460815}, new int[]{-14666695, -15720408, -14861254, -15260107}, new int[]{-14932175, -15066075, -14208965, -15000799}, new int[]{-12968902, -14411460, -13029826, -15067598}, new int[]{-13885157, -12307670, -14542561, -12899018}, new int[]{-14797481, -15196106, -14924974, -15325638}, new int[]{-15658442, -15449521, -16047308, -12897955}, new int[]{-13809610, -15258855, -13221071, -15715791}, new int[]{-14865092}, new int[]{-15656154}, new int[]{-16051170}, new int[]{-14731745}, new int[]{-15524075}, new int[]{-15853808}, new int[]{-13685209}, new int[]{-14014945}, new int[]{-15132649}, new int[]{-12374480}, new int[]{-13755362}, new int[]{-14740716}, new int[]{-12374468}, new int[]{-13755352}, new int[]{-14740709}, new int[]{-12833213}, new int[]{-14083026}, new int[]{-14872031}, new int[]{-13554109}, new int[]{-14803922}, new int[]{-15461855}, new int[]{-13680833}, new int[]{-14602960}, new int[]{-15458784}, new int[]{-14211804}, new int[]{-15132906}, new int[]{-16777216}};
    public static final int[] m0 = {-16746753, -65536, -30208, -13824, -16718798, -14702165, -9240406, -409915, -9224159, -16777216, -10725281, -1};
    public static final String[] n0 = {"Blue", "Red", "Orange", "Yellow", "Green", "Teal", "Purple", "Pink", "Brown", "Black", "Gray", "White"};
    public static final int[] o0 = {2131753630, 2131745874, 2131747300, 2131742155, 2131749145, 2131743666, 2131746107, 2131746765, 2131752822, 2131753651, 2131749146, 2131742192};
    public g5g H;
    public h5g I;
    public rb9 J;
    public qma K;
    public i5g L;
    public nt M;
    public woa N;
    public j44 O;
    public bf P;
    public hm2 Q;
    public byte R;
    public String S;
    public int T;
    public int U;
    public int V;
    public int W;
    public int X;
    public float Y;
    public boolean Z;
    public int a;
    public boolean a0;
    public int b;
    public final ArrayList b0;
    public int c;
    public final HashMap c0;
    public int d;
    public final HashMap d0;
    public int e;
    public final ArrayList e0;
    public int f;
    public final ArrayList f0;
    public ArrayList g0;
    public int h;
    public final HashMap h0;
    public final LongSparseArray i0;
    public boolean j0;
    public int n;
    public final boolean r;
    public Paint s;
    private int uploadImageRow;
    public Paint w;
    public g5g x;
    public h5g y;

    public WallpapersListActivity(int i) {
        super(null);
        this.R = (byte) 3;
        this.S = "";
        this.b0 = new ArrayList();
        this.c0 = new HashMap();
        this.d0 = new HashMap();
        this.e0 = new ArrayList();
        this.f0 = new ArrayList();
        this.g0 = new ArrayList();
        this.h0 = new HashMap();
        this.i0 = new LongSparseArray();
        this.r = i;
    }

    public static void I0(ArrayList arrayList, boolean z) {
        int[][] iArr;
        if (z) {
            iArr = l0;
        } else {
            iArr = k0;
        }
        for (int[] iArr2 : iArr) {
            if (iArr2.length == 1) {
                arrayList.add(new g5g(iArr2[0], 0, 45, "c"));
            } else {
                arrayList.add(new g5g(iArr2[0], iArr2[1], iArr2[2], iArr2[3], "c"));
            }
        }
    }

    public final void J0() {
        HashMap hashMap;
        ?? r5;
        long j;
        final String str;
        final long j2;
        Object obj;
        mbd mbdVar;
        ibd ibdVar;
        int i;
        g5g g5gVar;
        int i2;
        int i3;
        g5g g5gVar2;
        int i4;
        int i5;
        String str2;
        mbd mbdVar2;
        Object obj2;
        boolean z = this.r;
        if (z && !z) {
            return;
        }
        gg7.g1();
        g5g g5gVar3 = this.x;
        ArrayList arrayList = this.e0;
        if (g5gVar3 != null) {
            arrayList.remove(g5gVar3);
            this.x = null;
        }
        h5g h5gVar = this.y;
        if (h5gVar != null) {
            arrayList.remove(h5gVar);
            this.y = null;
        }
        g5g g5gVar4 = this.H;
        if (g5gVar4 == null) {
            g5g g5gVar5 = new g5g(-2368069, -9722489, -2762611, -7817084, "d");
            this.H = g5gVar5;
            g5gVar5.h = 0.34f;
        } else {
            arrayList.remove(g5gVar4);
        }
        h5g h5gVar2 = this.I;
        if (h5gVar2 != null) {
            arrayList.remove(h5gVar2);
        }
        int size = arrayList.size();
        int i6 = 0;
        while (true) {
            hashMap = this.c0;
            if (i6 < size) {
                Object obj3 = arrayList.get(i6);
                if (obj3 instanceof g5g) {
                    r5 = (g5g) obj3;
                    String str3 = r5.a;
                    if (str3 != null) {
                        r5.g = (mbd) hashMap.get(str3);
                    }
                    if (!"c".equals(r5.a)) {
                        String str4 = r5.a;
                        if (str4 != null && !TextUtils.equals(this.S, str4)) {
                            i6++;
                        }
                    }
                    if (this.T == r5.b) {
                        int i7 = this.U;
                        if (i7 != r5.c) {
                            continue;
                        } else if (this.V != r5.d) {
                            continue;
                        } else if (this.W != r5.e) {
                            continue;
                        } else if (i7 == 0 || this.X == r5.f) {
                            break;
                        }
                    } else {
                        continue;
                    }
                    i6++;
                } else {
                    if (obj3 instanceof mbd) {
                        r5 = (mbd) obj3;
                        if (r5.settings != null && TextUtils.equals(this.S, r5.slug) && this.T == ave.a1(r5.settings.background_color) && this.U == ave.a1(r5.settings.second_background_color) && this.V == ave.a1(r5.settings.third_background_color) && this.W == ave.a1(r5.settings.fourth_background_color) && ((this.U == 0 || this.X == pm.u1(r5.settings.rotation, false)) && Math.abs(ave.U0(r5.settings.intensity / 100.0f) - this.Y) <= 0.001f)) {
                            break;
                        }
                    } else {
                        continue;
                    }
                    i6++;
                }
            } else {
                r5 = 0;
                break;
            }
        }
        if (r5 instanceof ibd) {
            mbd mbdVar3 = r5;
            vue vueVar = ave.I.m0;
            jbd jbdVar = mbdVar3.settings;
            if (jbdVar != null && this.T == ave.a1(jbdVar.background_color) && this.U == ave.a1(mbdVar3.settings.second_background_color) && this.V == ave.a1(mbdVar3.settings.third_background_color) && this.W == ave.a1(mbdVar3.settings.fourth_background_color) && (this.U == 0 || this.V != 0 || this.X == pm.u1(mbdVar3.settings.rotation, false) || Math.abs(ave.U0(mbdVar3.settings.intensity / 100.0f) - this.Y) <= 0.001f)) {
                str2 = this.S;
                mbdVar2 = null;
                obj2 = r5;
            } else {
                str2 = "";
                mbdVar2 = mbdVar3;
                obj2 = null;
            }
            str = str2;
            mbdVar = mbdVar2;
            obj = obj2;
            j2 = mbdVar3.id;
        } else {
            String str5 = this.S;
            if ((r5 instanceof g5g) && (ibdVar = r5.k) != null) {
                j = ibdVar.id;
            } else {
                j = 0;
            }
            str = str5;
            j2 = j;
            obj = r5;
            mbdVar = null;
        }
        final boolean o = ave.B0().o();
        try {
            Collections.sort(arrayList, new Comparator() {
                @Override
                public final int compare(java.lang.Object r6, java.lang.Object r7) {
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.z4g.compare(java.lang.Object, java.lang.Object):int");
                }
            });
        } catch (Exception e) {
            qe4.g(e, true);
        }
        if (ave.f1() && TextUtils.isEmpty(ave.e0)) {
            h5g h5gVar3 = this.I;
            h5g h5gVar4 = h5gVar3;
            if (h5gVar3 == null) {
                ?? obj4 = new Object();
                obj4.a = "t";
                obj4.b = -2;
                obj4.c = -2;
                this.I = obj4;
                h5gVar4 = obj4;
            }
            arrayList.add(0, h5gVar4);
        } else {
            this.I = null;
        }
        zue zueVar = ave.I;
        if (!TextUtils.isEmpty(this.S) && ("d".equals(this.S) || obj != null)) {
            if (obj == null && this.T != 0 && "c".equals(this.S)) {
                int i8 = this.U;
                if (i8 != 0 && (i4 = this.V) != 0 && (i5 = this.W) != 0) {
                    g5gVar2 = new g5g(this.T, i8, i4, i5, this.S);
                    this.x = g5gVar2;
                    g5gVar2.f = this.X;
                } else {
                    g5gVar2 = new g5g(this.T, i8, this.X, this.S);
                    this.x = g5gVar2;
                }
                arrayList.add(0, g5gVar2);
            }
        } else if (!"c".equals(this.S) && (i3 = this.T) != 0) {
            if (zueVar.m0 != null) {
                g5g g5gVar6 = new g5g(this.S, i3, this.U, this.V, this.W, this.X, this.Y, this.Z);
                this.x = g5gVar6;
                g5gVar6.g = mbdVar;
                arrayList.add(0, g5gVar6);
            }
        } else {
            int i9 = this.T;
            if (i9 != 0) {
                int i10 = this.U;
                if (i10 != 0 && (i2 = this.V) != 0) {
                    g5gVar = new g5g(i9, i10, i2, this.W, this.S);
                    this.x = g5gVar;
                    g5gVar.f = this.X;
                } else {
                    g5gVar = new g5g(i9, i10, this.X, this.S);
                    this.x = g5gVar;
                }
                arrayList.add(0, g5gVar);
            } else if (zueVar.m0 != null && !hashMap.containsKey(this.S)) {
                h5g h5gVar5 = new h5g(k4g.e(zueVar.m0.a), k4g.e(zueVar.m0.b), this.S);
                this.y = h5gVar5;
                if (this.I != null) {
                    i = 1;
                } else {
                    i = 0;
                }
                arrayList.add(i, h5gVar5);
            }
        }
        if (!"d".equals(this.S) && !arrayList.isEmpty()) {
            arrayList.add(1, this.H);
        } else {
            arrayList.add(0, this.H);
        }
        P0();
    }

    public final void K0() {
        if (this.simpleActionBar.M()) {
            this.i0.clear();
            this.simpleActionBar.L();
            Q0();
        }
        bf bfVar = new bf(3, null, getParentActivity());
        this.P = bfVar;
        bfVar.m0 = false;
        bfVar.show();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod<>(), new oka(this, (byte) 24));
    }

    public final void L0(int i) {
        if (getParentActivity() != null && this.J.getAdapter() != this.L) {
            if (i == this.uploadImageRow) {
                this.Q.I();
            } else if (i == this.b) {
                WallpapersListActivity wallpapersListActivity = new WallpapersListActivity(1);
                wallpapersListActivity.g0 = this.g0;
                presentFragment(wallpapersListActivity);
            } else if (i == this.e) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = rf6.M0(2131745634, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = rf6.M0(2131745635, null);
                alertDialog$Builder.j(rf6.M0(2131745646, null), new a5g(this));
                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                showDialog(bfVar);
                TextView textView = (TextView) bfVar.d(-1);
                if (textView != null) {
                    bwe.X(textView, ave.k7, null);
                }
            }
        }
    }

    public final void M0(boolean z) {
        long j = 0;
        if (!z) {
            ArrayList arrayList = this.b0;
            int size = arrayList.size();
            long j2 = 0;
            for (int i = 0; i < size; i++) {
                Object obj = arrayList.get(i);
                if (obj instanceof ibd) {
                    long j3 = ((ibd) obj).id;
                    if (j3 >= 0) {
                        j2 = cw6.s(j2, j3);
                    }
                }
            }
            j = j2;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.hash = j;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new x91(this, z, (byte) 13)), this.classGuid);
    }

    public final void N0(p22 p22Var, Object obj, int i) {
        String str;
        jbd jbdVar;
        Object obj2;
        g5g g5gVar = obj;
        boolean z = false;
        if (this.simpleActionBar.M()) {
            if (g5gVar instanceof g5g) {
                obj2 = ((g5g) g5gVar).k;
            } else {
                obj2 = g5gVar;
            }
            if (!(obj2 instanceof ibd)) {
                return;
            }
            ibd ibdVar = (ibd) obj2;
            long j = ibdVar.id;
            LongSparseArray longSparseArray = this.i0;
            int indexOfKey = longSparseArray.indexOfKey(j);
            long j2 = ibdVar.id;
            if (indexOfKey >= 0) {
                longSparseArray.remove(j2);
            } else {
                longSparseArray.put(j2, g5gVar);
            }
            int size = longSparseArray.size();
            poa poaVar = this.simpleActionBar;
            if (size == 0) {
                poaVar.L();
            } else {
                poaVar.Z(longSparseArray.size(), true);
            }
            this.j0 = false;
            if (longSparseArray.indexOfKey(ibdVar.id) >= 0) {
                z = true;
            }
            p22Var.c(i, z, true);
            return;
        }
        boolean z2 = g5gVar instanceof mbd;
        if (z2) {
            str = ((mbd) g5gVar).slug;
        } else if (g5gVar instanceof g5g) {
            str = ((g5g) g5gVar).a;
        } else if (g5gVar instanceof h5g) {
            str = ((h5g) g5gVar).a;
        } else {
            str = null;
        }
        if (z2) {
            mbd mbdVar = (mbd) g5gVar;
            if (mbdVar.pattern) {
                String str2 = mbdVar.slug;
                jbd jbdVar2 = mbdVar.settings;
                g5g g5gVar2 = new g5g(str2, jbdVar2.background_color, jbdVar2.second_background_color, jbdVar2.third_background_color, jbdVar2.fourth_background_color, pm.u1(jbdVar2.rotation, false), jbdVar.intensity / 100.0f, mbdVar.settings.motion);
                g5gVar2.g = mbdVar;
                g5gVar2.k = mbdVar;
                g5gVar = g5gVar2;
            }
        }
        qe2 qe2Var = new qe2(g5gVar, null, true, (byte) 4);
        if (this.r) {
            qe2Var.N1 = new a5g(this);
        }
        if (this.S.equals(str)) {
            qe2Var.q1(this.a0, this.Z, this.Y);
        }
        qe2Var.Z0 = this.g0;
        if (qe2Var.b == 1 || (qe2Var.G1 instanceof g5g)) {
            ((g5g) qe2Var.G1).getClass();
        }
        qe2Var.p1(0L);
        ?? obj3 = new Object();
        obj3.a = true;
        qe2Var.a.a = this.resourceProvider;
        obj3.c = new doa((byte) 24);
        obj3.e = true;
        showAsSheet(qe2Var, obj3);
    }

    public final boolean O0(p22 p22Var, Object obj, int i) {
        Object obj2;
        boolean z = this.r;
        if (!z && !z) {
            if (obj instanceof g5g) {
                obj2 = ((g5g) obj).k;
            } else {
                obj2 = obj;
            }
            if (!this.simpleActionBar.M() && getParentActivity() != null && (obj2 instanceof ibd)) {
                pm.x1(getParentActivity().getCurrentFocus());
                this.i0.put(((ibd) obj2).id, obj);
                this.simpleActionBar.Z(1, false);
                this.j0 = false;
                this.simpleActionBar.g0();
                p22Var.c(i, true, true);
                return true;
            }
        }
        return false;
    }

    public final void P0() {
        this.a = 0;
        boolean z = this.r;
        if (!z) {
            this.uploadImageRow = 0;
            this.a = 2;
            this.b = 1;
            this.h = -1;
            this.n = -1;
        } else if (z) {
            this.uploadImageRow = -1;
            this.b = -1;
            this.h = 0;
            this.a = 2;
            this.n = 1;
        } else {
            this.uploadImageRow = -1;
            this.b = -1;
            this.h = -1;
            this.n = -1;
        }
        ArrayList arrayList = this.e0;
        if (!arrayList.isEmpty()) {
            int ceil = (int) Math.ceil(arrayList.size() / this.R);
            this.d = ceil;
            int i = this.a;
            this.c = i;
            this.a = i + ceil;
        } else {
            this.c = -1;
        }
        if (!z) {
            int i2 = this.a;
            this.e = i2;
            this.a = i2 + 2;
            this.f = i2 + 1;
        } else {
            this.e = -1;
            this.f = -1;
        }
        qma qmaVar = this.K;
        if (qmaVar != null) {
            this.j0 = true;
            qmaVar.f();
        }
    }

    public final void Q0() {
        int childCount = this.J.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.J.getChildAt(i);
            if (childAt instanceof i4g) {
                i4g i4gVar = (i4g) childAt;
                for (int i2 = 0; i2 < 5; i2++) {
                    i4gVar.c(i2, false, true);
                }
            }
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.Y6));
        hashSet.add(Integer.valueOf(ave.Z6));
        hashSet.add(Integer.valueOf(ave.g6));
        hashSet.add(Integer.valueOf(ave.C6));
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.v6));
        hashSet.add(Integer.valueOf(ave.c6));
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.X5));
    }

    @Override
    public final View createView(Context context) {
        this.s = new Paint(1);
        Paint paint = new Paint(1);
        this.w = paint;
        paint.setStrokeWidth(pm.M(1.0f));
        this.w.setStyle(Paint.Style.STROKE);
        this.w.setColor(855638016);
        this.Q = new hm2(getParentActivity(), this, new m59(this, (byte) 25));
        this.hasOwnBackground = true;
        this.simpleActionBar.setBackButtonImage(2131231249);
        boolean z = this.r;
        if (!z) {
            this.simpleActionBar.setTitle(rf6.M0(2131752168, null));
        } else if (z) {
            this.simpleActionBar.setTitle("Channel Wallpaper");
        } else if (z) {
            this.simpleActionBar.setTitle(rf6.M0(2131745185, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new e5g(this));
        if (!z) {
            woa a = this.simpleActionBar.E().a(0, 2131232517);
            a.O();
            a.H0 = new n30(this, (byte) 26);
            this.N = a;
            a.setSearchFieldHint(rf6.M0(2131745345, null));
            voa B = this.simpleActionBar.B();
            B.c(3, 2131232180, pm.M(54.0f), rf6.M0(2131750505, null));
            B.c(4, 2131232123, pm.M(54.0f), rf6.M0(2131751521, null));
            this.i0.clear();
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        rb9 rb9Var = new rb9(context, null);
        this.J = rb9Var;
        rb9Var.z1();
        rb9 rb9Var2 = this.J;
        int i = ave.U6;
        bwe.h(i, getResourceProvider(), rb9Var2);
        this.J.setHorizontalScrollBarEnabled(false);
        this.J.setVerticalScrollBarEnabled(false);
        this.J.setItemAnimator(null);
        this.J.setLayoutAnimation(null);
        rb9 rb9Var3 = this.J;
        nt ntVar = new nt((byte) 19, 1, false);
        this.M = ntVar;
        rb9Var3.setLayoutManager(ntVar);
        frameLayout.addView(this.J, g2i.e(-1, -1, 51));
        rb9 rb9Var4 = this.J;
        qma qmaVar = new qma(this, context, (byte) 6);
        this.K = qmaVar;
        rb9Var4.setAdapter(qmaVar);
        this.L = new i5g(this, context);
        bwe.H(this.J, ave.Y7, null);
        this.J.setOnItemClickListener(new bef(this, (byte) 1));
        this.J.setOnScrollListener(new pma(this, (byte) 26));
        j44 j44Var = new j44(context, null);
        this.O = j44Var;
        j44Var.setVisibility(8);
        this.O.setShowAtCenter(true);
        bwe.h(i, null, this.O);
        this.O.setText(rf6.M0(2131747703, null));
        this.J.setEmptyView(this.O);
        frameLayout.addView(this.O, g2i.c(-1.0f, -1));
        P0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        ArrayList arrayList;
        g5g g5gVar;
        HashMap hashMap;
        jbd jbdVar;
        int i3;
        boolean z2;
        jbd jbdVar2;
        jbd jbdVar3;
        boolean z3 = true;
        if (i == ws7.n4) {
            ArrayList arrayList2 = (ArrayList) objArr[0];
            this.g0.clear();
            HashMap hashMap2 = this.h0;
            hashMap2.clear();
            HashMap hashMap3 = this.c0;
            ArrayList arrayList3 = this.f0;
            boolean z4 = this.r;
            HashMap hashMap4 = this.d0;
            ArrayList arrayList4 = this.e0;
            if (!z4 && !z4) {
                arrayList4.clear();
                arrayList3.clear();
                hashMap4.clear();
                ArrayList arrayList5 = this.b0;
                arrayList5.clear();
                hashMap3.clear();
                arrayList5.addAll(arrayList2);
            }
            int size = arrayList2.size();
            int i4 = 0;
            ArrayList arrayList6 = null;
            while (i4 < size) {
                ibd ibdVar = (ibd) arrayList2.get(i4);
                if ("fqv01SQemVIBAAAApND8LDRUhRU".equals(ibdVar.slug)) {
                    arrayList = arrayList2;
                    hashMap = hashMap2;
                    z = z4;
                } else {
                    if (ibdVar instanceof mbd) {
                        TLRPC.Document document = ibdVar.document;
                        if (!(document instanceof TLRPC.TL_documentEmpty)) {
                            if (ibdVar.pattern && document != null) {
                                z = z4;
                                if (!hashMap2.containsKey(Long.valueOf(document.id))) {
                                    this.g0.add(ibdVar);
                                    hashMap2.put(Long.valueOf(ibdVar.document.id), ibdVar);
                                }
                            } else {
                                z = z4;
                            }
                            hashMap3.put(ibdVar.slug, ibdVar);
                            if (z != z3 && ((!(z2 = ibdVar.pattern) || ((jbdVar3 = ibdVar.settings) != null && jbdVar3.background_color != 0)) && ((!z || z2) && (ave.I.o() || (jbdVar2 = ibdVar.settings) == null || jbdVar2.intensity >= 0)))) {
                                arrayList4.add(ibdVar);
                            }
                            arrayList = arrayList2;
                            hashMap = hashMap2;
                        }
                    }
                    z = z4;
                    jbd jbdVar4 = ibdVar.settings;
                    int i5 = jbdVar4.background_color;
                    if (i5 != 0) {
                        int i6 = jbdVar4.second_background_color;
                        if (i6 != 0 && (i3 = jbdVar4.third_background_color) != 0) {
                            arrayList = arrayList2;
                            g5gVar = new g5g(i5, i6, i3, jbdVar4.fourth_background_color, null);
                            hashMap = hashMap2;
                        } else {
                            arrayList = arrayList2;
                            hashMap = hashMap2;
                            g5gVar = new g5g(i5, i6, jbdVar4.rotation, null);
                        }
                        g5gVar.a = ibdVar.slug;
                        g5gVar.h = jbdVar4.intensity / 100.0f;
                        g5gVar.f = pm.u1(jbdVar4.rotation, false);
                        g5gVar.k = ibdVar;
                        if (ibdVar.id < 0) {
                            String a = g5gVar.a();
                            if (hashMap4.containsKey(a)) {
                                if (arrayList6 == null) {
                                    arrayList6 = new ArrayList();
                                }
                                arrayList6.add(ibdVar);
                            } else {
                                arrayList3.add(g5gVar);
                                hashMap4.put(a, g5gVar);
                            }
                        }
                        if (ave.I.o() || (jbdVar = ibdVar.settings) == null || jbdVar.intensity >= 0) {
                            arrayList4.add(g5gVar);
                        }
                    }
                    arrayList = arrayList2;
                    hashMap = hashMap2;
                }
                i4++;
                z4 = z;
                hashMap2 = hashMap;
                arrayList2 = arrayList;
                z3 = true;
            }
            if (arrayList6 != null) {
                int size2 = arrayList6.size();
                for (int i7 = 0; i7 < size2; i7++) {
                    wi7 messagesStorage = getMessagesStorage();
                    messagesStorage.a.b(new yh7(messagesStorage, ((ibd) arrayList6.get(i7)).id, (byte) 3));
                }
            }
            this.S = ave.I0();
            J0();
            M0(false);
        } else if (i == ws7.I4) {
            rb9 rb9Var = this.J;
            if (rb9Var != null) {
                rb9Var.n1();
            }
            poa poaVar = this.simpleActionBar;
            if (poaVar != null) {
                poaVar.y(true);
            }
        } else if (i == ws7.o4) {
            getMessagesStorage().q0();
        }
    }

    @Override
    public final rb9 getListViewForSimpleGlass() {
        return this.J;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new dwe(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.U6));
        arrayList.add(new dwe(this.O, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.W6));
        arrayList.add(new dwe(this.O, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.b6));
        arrayList.add(new dwe(this.O, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.X5));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        this.Q.A(i, i2, intent);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        rb9 rb9Var = this.J;
        if (rb9Var != null) {
            rb9Var.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 11));
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        int i = ws7.n4;
        boolean z = this.r;
        if (z && !z) {
            I0(this.e0, ave.I.o());
            if (z && this.g0.isEmpty()) {
                ws7.e().b(this, i);
                getMessagesStorage().q0();
            }
        } else {
            ws7.e().b(this, i);
            ws7.e().b(this, ws7.I4);
            ws7.e().b(this, ws7.o4);
            getMessagesStorage().q0();
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        int i = ws7.n4;
        boolean z = this.r;
        if (z && !z) {
            if (z) {
                ws7.e().n(this, i);
            }
        } else {
            i5g i5gVar = this.L;
            if (i5gVar.s != 0) {
                ConnectionsManager.getInstance(i5gVar.I.currentAccount).cancelRequest(i5gVar.s, true);
                i5gVar.s = 0;
            }
            ws7.e().n(this, i);
            ws7.e().n(this, ws7.I4);
            ws7.e().n(this, ws7.o4);
        }
        this.Q.getClass();
        super.onFragmentDestroy();
    }

    @Override
    public final void onResume() {
        String str;
        super.onResume();
        gg7.g1();
        vue vueVar = ave.I.m0;
        if (vueVar != null) {
            String str2 = vueVar.c;
            this.S = str2;
            if (str2 == null) {
                this.S = "";
            }
            this.T = vueVar.d;
            this.U = vueVar.e;
            this.V = vueVar.f;
            this.W = vueVar.g;
            this.X = vueVar.h;
            this.Y = vueVar.k;
            this.Z = vueVar.j;
            this.a0 = vueVar.i;
        } else {
            if (ave.f1()) {
                str = "t";
            } else {
                str = "d";
            }
            this.S = str;
            this.T = 0;
            this.U = 0;
            this.V = 0;
            this.W = 0;
            this.X = 45;
            this.Y = 1.0f;
            this.Z = false;
            this.a0 = false;
        }
        J0();
        rb9 rb9Var = this.J;
        if (rb9Var != null) {
            rb9Var.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 11));
        }
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        this.Q.b = bundle.getString("path");
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str = (String) this.Q.b;
        if (str != null) {
            bundle.putString("path", str);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
