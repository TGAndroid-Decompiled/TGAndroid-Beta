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
public class WallpapersListActivity extends org.telegram.ui.ActionBar.e implements ax7 {
    public static final int[][] k0 = {new int[]{-2368069, -9722489, -2762611, -7817084}, new int[]{-7487253, -4599318, -3755537, -1320977}, new int[]{-6832405, -5117462, -3755537, -1067044}, new int[]{-7676942, -7827988, -1859606, -9986835}, new int[]{-5190165, -6311702, -4461867, -5053475}, new int[]{-2430264, -6114049, -1258497, -4594945}, new int[]{-2298990, -7347754, -9985038, -8006011}, new int[]{-1399954, -990074, -876865, -1523602}, new int[]{-15438, -1916673, -6222, -471346}, new int[]{-2891798}, new int[]{-5913125}, new int[]{-9463352}, new int[]{-2956375}, new int[]{-5974898}, new int[]{-8537234}, new int[]{-1647186}, new int[]{-2769263}, new int[]{-3431303}, new int[]{-1326919}, new int[]{-2054243}, new int[]{-3573648}, new int[]{-1328696}, new int[]{-2056777}, new int[]{-2984557}, new int[]{-2440467}, new int[]{-2906649}, new int[]{-4880430}, new int[]{-4013331}, new int[]{-5921305}, new int[]{-8421424}, new int[]{-4005139}, new int[]{-5908761}, new int[]{-8406320}, new int[]{-2702663}, new int[]{-6518654}, new int[]{-16777216}};
    public static final int[][] l0 = {new int[]{-14797481, -15394250, -14924974, -14006975}, new int[]{-14867905, -14870478, -14997181, -15460815}, new int[]{-14666695, -15720408, -14861254, -15260107}, new int[]{-14932175, -15066075, -14208965, -15000799}, new int[]{-12968902, -14411460, -13029826, -15067598}, new int[]{-13885157, -12307670, -14542561, -12899018}, new int[]{-14797481, -15196106, -14924974, -15325638}, new int[]{-15658442, -15449521, -16047308, -12897955}, new int[]{-13809610, -15258855, -13221071, -15715791}, new int[]{-14865092}, new int[]{-15656154}, new int[]{-16051170}, new int[]{-14731745}, new int[]{-15524075}, new int[]{-15853808}, new int[]{-13685209}, new int[]{-14014945}, new int[]{-15132649}, new int[]{-12374480}, new int[]{-13755362}, new int[]{-14740716}, new int[]{-12374468}, new int[]{-13755352}, new int[]{-14740709}, new int[]{-12833213}, new int[]{-14083026}, new int[]{-14872031}, new int[]{-13554109}, new int[]{-14803922}, new int[]{-15461855}, new int[]{-13680833}, new int[]{-14602960}, new int[]{-15458784}, new int[]{-14211804}, new int[]{-15132906}, new int[]{-16777216}};
    public static final int[] m0 = {-16746753, -65536, -30208, -13824, -16718798, -14702165, -9240406, -409915, -9224159, -16777216, -10725281, -1};
    public static final String[] n0 = {"Blue", "Red", "Orange", "Yellow", "Green", "Teal", "Purple", "Pink", "Brown", "Black", "Gray", "White"};
    public static final int[] o0 = {2131753630, 2131745874, 2131747300, 2131742157, 2131749145, 2131743668, 2131746107, 2131746765, 2131752822, 2131753651, 2131749146, 2131742194};
    public mxf H;
    public nxf I;
    public ch9 J;
    public oxf K;
    public pxf L;
    public lt M;
    public nva N;
    public h64 O;
    public ze P;
    public vn2 Q;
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
    public mxf x;
    public nxf y;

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
                arrayList.add(new mxf(iArr2[0], 0, 45, "c"));
            } else {
                arrayList.add(new mxf(iArr2[0], iArr2[1], iArr2[2], iArr2[3], "c"));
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
        q4d q4dVar;
        m4d m4dVar;
        int i;
        mxf mxfVar;
        int i2;
        int i3;
        mxf mxfVar2;
        int i4;
        int i5;
        String str2;
        q4d q4dVar2;
        Object obj2;
        boolean z = this.r;
        if (z && !z) {
            return;
        }
        mk7.g1();
        mxf mxfVar3 = this.x;
        ArrayList arrayList = this.e0;
        if (mxfVar3 != null) {
            arrayList.remove(mxfVar3);
            this.x = null;
        }
        nxf nxfVar = this.y;
        if (nxfVar != null) {
            arrayList.remove(nxfVar);
            this.y = null;
        }
        mxf mxfVar4 = this.H;
        if (mxfVar4 == null) {
            mxf mxfVar5 = new mxf(-2368069, -9722489, -2762611, -7817084, "d");
            this.H = mxfVar5;
            mxfVar5.h = 0.34f;
        } else {
            arrayList.remove(mxfVar4);
        }
        nxf nxfVar2 = this.I;
        if (nxfVar2 != null) {
            arrayList.remove(nxfVar2);
        }
        int size = arrayList.size();
        int i6 = 0;
        while (true) {
            hashMap = this.c0;
            if (i6 < size) {
                Object obj3 = arrayList.get(i6);
                if (obj3 instanceof mxf) {
                    r5 = (mxf) obj3;
                    String str3 = r5.a;
                    if (str3 != null) {
                        r5.g = (q4d) hashMap.get(str3);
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
                    if (obj3 instanceof q4d) {
                        r5 = (q4d) obj3;
                        if (r5.settings != null && TextUtils.equals(this.S, r5.slug) && this.T == yle.a1(r5.settings.background_color) && this.U == yle.a1(r5.settings.second_background_color) && this.V == yle.a1(r5.settings.third_background_color) && this.W == yle.a1(r5.settings.fourth_background_color) && ((this.U == 0 || this.X == nm.u1(r5.settings.rotation, false)) && Math.abs(yle.U0(r5.settings.intensity / 100.0f) - this.Y) <= 0.001f)) {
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
        if (r5 instanceof m4d) {
            q4d q4dVar3 = r5;
            tle tleVar = yle.I.m0;
            n4d n4dVar = q4dVar3.settings;
            if (n4dVar != null && this.T == yle.a1(n4dVar.background_color) && this.U == yle.a1(q4dVar3.settings.second_background_color) && this.V == yle.a1(q4dVar3.settings.third_background_color) && this.W == yle.a1(q4dVar3.settings.fourth_background_color) && (this.U == 0 || this.V != 0 || this.X == nm.u1(q4dVar3.settings.rotation, false) || Math.abs(yle.U0(q4dVar3.settings.intensity / 100.0f) - this.Y) <= 0.001f)) {
                str2 = this.S;
                q4dVar2 = null;
                obj2 = r5;
            } else {
                str2 = "";
                q4dVar2 = q4dVar3;
                obj2 = null;
            }
            str = str2;
            q4dVar = q4dVar2;
            obj = obj2;
            j2 = q4dVar3.id;
        } else {
            String str5 = this.S;
            if ((r5 instanceof mxf) && (m4dVar = r5.k) != null) {
                j = m4dVar.id;
            } else {
                j = 0;
            }
            str = str5;
            j2 = j;
            obj = r5;
            q4dVar = null;
        }
        final boolean o = yle.B0().o();
        try {
            Collections.sort(arrayList, new Comparator() {
                @Override
                public final int compare(java.lang.Object r6, java.lang.Object r7) {
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.gxf.compare(java.lang.Object, java.lang.Object):int");
                }
            });
        } catch (Exception e) {
            ug4.g(e, true);
        }
        if (yle.f1() && TextUtils.isEmpty(yle.e0)) {
            nxf nxfVar3 = this.I;
            nxf nxfVar4 = nxfVar3;
            if (nxfVar3 == null) {
                ?? obj4 = new Object();
                obj4.a = "t";
                obj4.b = -2;
                obj4.c = -2;
                this.I = obj4;
                nxfVar4 = obj4;
            }
            arrayList.add(0, nxfVar4);
        } else {
            this.I = null;
        }
        xle xleVar = yle.I;
        if (!TextUtils.isEmpty(this.S) && ("d".equals(this.S) || obj != null)) {
            if (obj == null && this.T != 0 && "c".equals(this.S)) {
                int i8 = this.U;
                if (i8 != 0 && (i4 = this.V) != 0 && (i5 = this.W) != 0) {
                    mxfVar2 = new mxf(this.T, i8, i4, i5, this.S);
                    this.x = mxfVar2;
                    mxfVar2.f = this.X;
                } else {
                    mxfVar2 = new mxf(this.T, i8, this.X, this.S);
                    this.x = mxfVar2;
                }
                arrayList.add(0, mxfVar2);
            }
        } else if (!"c".equals(this.S) && (i3 = this.T) != 0) {
            if (xleVar.m0 != null) {
                mxf mxfVar6 = new mxf(this.S, i3, this.U, this.V, this.W, this.X, this.Y, this.Z);
                this.x = mxfVar6;
                mxfVar6.g = q4dVar;
                arrayList.add(0, mxfVar6);
            }
        } else {
            int i9 = this.T;
            if (i9 != 0) {
                int i10 = this.U;
                if (i10 != 0 && (i2 = this.V) != 0) {
                    mxfVar = new mxf(i9, i10, i2, this.W, this.S);
                    this.x = mxfVar;
                    mxfVar.f = this.X;
                } else {
                    mxfVar = new mxf(i9, i10, this.X, this.S);
                    this.x = mxfVar;
                }
                arrayList.add(0, mxfVar);
            } else if (xleVar.m0 != null && !hashMap.containsKey(this.S)) {
                nxf nxfVar5 = new nxf(qwf.e(xleVar.m0.a), qwf.e(xleVar.m0.b), this.S);
                this.y = nxfVar5;
                if (this.I != null) {
                    i = 1;
                } else {
                    i = 0;
                }
                arrayList.add(i, nxfVar5);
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
        if (this.simpleActionBar.N()) {
            this.i0.clear();
            this.simpleActionBar.M();
            Q0();
        }
        ze zeVar = new ze(3, null, getParentActivity());
        this.P = zeVar;
        zeVar.m0 = false;
        zeVar.show();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod<>(), new dra(this, (byte) 24));
    }

    public final void L0(int i) {
        if (getParentActivity() != null && this.J.getAdapter() != this.L) {
            if (i == this.uploadImageRow) {
                this.Q.F();
            } else if (i == this.b) {
                WallpapersListActivity wallpapersListActivity = new WallpapersListActivity(1);
                wallpapersListActivity.g0 = this.g0;
                presentFragment(wallpapersListActivity);
            } else if (i == this.e) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = fj6.M0(2131745634, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = fj6.M0(2131745635, null);
                alertDialog$Builder.j(fj6.M0(2131745646, null), new hxf(this));
                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                showDialog(zeVar);
                TextView textView = (TextView) zeVar.d(-1);
                if (textView != null) {
                    ane.X(textView, yle.k7, null);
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
                if (obj instanceof m4d) {
                    long j3 = ((m4d) obj).id;
                    if (j3 >= 0) {
                        j2 = zz6.s(j2, j3);
                    }
                }
            }
            j = j2;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.hash = j;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new la1(this, z, (byte) 13)), this.classGuid);
    }

    public final void N0(t32 t32Var, Object obj, int i) {
        String str;
        n4d n4dVar;
        Object obj2;
        mxf mxfVar = obj;
        boolean z = false;
        if (this.simpleActionBar.N()) {
            if (mxfVar instanceof mxf) {
                obj2 = ((mxf) mxfVar).k;
            } else {
                obj2 = mxfVar;
            }
            if (!(obj2 instanceof m4d)) {
                return;
            }
            m4d m4dVar = (m4d) obj2;
            long j = m4dVar.id;
            LongSparseArray longSparseArray = this.i0;
            int indexOfKey = longSparseArray.indexOfKey(j);
            long j2 = m4dVar.id;
            if (indexOfKey >= 0) {
                longSparseArray.remove(j2);
            } else {
                longSparseArray.put(j2, mxfVar);
            }
            int size = longSparseArray.size();
            gva gvaVar = this.simpleActionBar;
            if (size == 0) {
                gvaVar.M();
            } else {
                gvaVar.a0(longSparseArray.size(), true);
            }
            this.j0 = false;
            if (longSparseArray.indexOfKey(m4dVar.id) >= 0) {
                z = true;
            }
            t32Var.c(i, z, true);
            return;
        }
        boolean z2 = mxfVar instanceof q4d;
        if (z2) {
            str = ((q4d) mxfVar).slug;
        } else if (mxfVar instanceof mxf) {
            str = ((mxf) mxfVar).a;
        } else if (mxfVar instanceof nxf) {
            str = ((nxf) mxfVar).a;
        } else {
            str = null;
        }
        if (z2) {
            q4d q4dVar = (q4d) mxfVar;
            if (q4dVar.pattern) {
                String str2 = q4dVar.slug;
                n4d n4dVar2 = q4dVar.settings;
                mxf mxfVar2 = new mxf(str2, n4dVar2.background_color, n4dVar2.second_background_color, n4dVar2.third_background_color, n4dVar2.fourth_background_color, nm.u1(n4dVar2.rotation, false), n4dVar.intensity / 100.0f, q4dVar.settings.motion);
                mxfVar2.g = q4dVar;
                mxfVar2.k = q4dVar;
                mxfVar = mxfVar2;
            }
        }
        ag2 ag2Var = new ag2(mxfVar, null, true, (byte) 4);
        if (this.r) {
            ag2Var.N1 = new hxf(this);
        }
        if (this.S.equals(str)) {
            ag2Var.q1(this.a0, this.Z, this.Y);
        }
        ag2Var.Z0 = this.g0;
        if (ag2Var.b == 1 || (ag2Var.G1 instanceof mxf)) {
            ((mxf) ag2Var.G1).getClass();
        }
        ag2Var.p1(0L);
        ?? obj3 = new Object();
        obj3.a = true;
        ag2Var.a.a = this.resourceProvider;
        obj3.c = new uua((byte) 24);
        obj3.e = true;
        showAsSheet(ag2Var, obj3);
    }

    public final boolean O0(t32 t32Var, Object obj, int i) {
        Object obj2;
        boolean z = this.r;
        if (!z && !z) {
            if (obj instanceof mxf) {
                obj2 = ((mxf) obj).k;
            } else {
                obj2 = obj;
            }
            if (!this.simpleActionBar.N() && getParentActivity() != null && (obj2 instanceof m4d)) {
                nm.x1(getParentActivity().getCurrentFocus());
                this.i0.put(((m4d) obj2).id, obj);
                this.simpleActionBar.a0(1, false);
                this.j0 = false;
                this.simpleActionBar.h0();
                t32Var.c(i, true, true);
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
        oxf oxfVar = this.K;
        if (oxfVar != null) {
            this.j0 = true;
            oxfVar.f();
        }
    }

    public final void Q0() {
        int childCount = this.J.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.J.getChildAt(i);
            if (childAt instanceof owf) {
                owf owfVar = (owf) childAt;
                for (int i2 = 0; i2 < 5; i2++) {
                    owfVar.c(i2, false, true);
                }
            }
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.Y6));
        hashSet.add(Integer.valueOf(yle.Z6));
        hashSet.add(Integer.valueOf(yle.g6));
        hashSet.add(Integer.valueOf(yle.C6));
        hashSet.add(Integer.valueOf(yle.A6));
        hashSet.add(Integer.valueOf(yle.v6));
        hashSet.add(Integer.valueOf(yle.c6));
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.X5));
    }

    @Override
    public final View createView(Context context) {
        this.s = new Paint(1);
        Paint paint = new Paint(1);
        this.w = paint;
        paint.setStrokeWidth(nm.M(1.0f));
        this.w.setStyle(Paint.Style.STROKE);
        this.w.setColor(855638016);
        this.Q = new vn2(getParentActivity(), this, new whe(this, (byte) 6));
        this.hasOwnBackground = true;
        this.simpleActionBar.setBackButtonImage(2131231249);
        boolean z = this.r;
        if (!z) {
            this.simpleActionBar.setTitle(fj6.M0(2131752168, null));
        } else if (z) {
            this.simpleActionBar.setTitle("Channel Wallpaper");
        } else if (z) {
            this.simpleActionBar.setTitle(fj6.M0(2131745185, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new kxf(this));
        if (!z) {
            nva a = this.simpleActionBar.E().a(0, 2131232517);
            a.O();
            a.H0 = new s30(this, (byte) 26);
            this.N = a;
            a.setSearchFieldHint(fj6.M0(2131745345, null));
            mva B = this.simpleActionBar.B();
            B.c(3, 2131232180, nm.M(54.0f), fj6.M0(2131750505, null));
            B.c(4, 2131232123, nm.M(54.0f), fj6.M0(2131751521, null));
            this.i0.clear();
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ch9 ch9Var = new ch9(context, null);
        this.J = ch9Var;
        ch9Var.z1();
        ch9 ch9Var2 = this.J;
        int i = yle.U6;
        ane.h(i, getResourceProvider(), ch9Var2);
        this.J.setHorizontalScrollBarEnabled(false);
        this.J.setVerticalScrollBarEnabled(false);
        this.J.setItemAnimator(null);
        this.J.setLayoutAnimation(null);
        ch9 ch9Var3 = this.J;
        lt ltVar = new lt((byte) 19, 1, false);
        this.M = ltVar;
        ch9Var3.setLayoutManager(ltVar);
        frameLayout.addView(this.J, euh.e(-1, -1, 51));
        ch9 ch9Var4 = this.J;
        oxf oxfVar = new oxf((byte) 0, context, this);
        this.K = oxfVar;
        ch9Var4.setAdapter(oxfVar);
        this.L = new pxf(this, context);
        ane.H(this.J, yle.Y7, null);
        this.J.setOnItemClickListener(new v5f(this, (byte) 1));
        this.J.setOnScrollListener(new aua(this, (byte) 25));
        h64 h64Var = new h64(context, null);
        this.O = h64Var;
        h64Var.setVisibility(8);
        this.O.setShowAtCenter(true);
        ane.h(i, null, this.O);
        this.O.setText(fj6.M0(2131747703, null));
        this.J.setEmptyView(this.O);
        frameLayout.addView(this.O, euh.c(-1.0f, -1));
        P0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        ArrayList arrayList;
        mxf mxfVar;
        HashMap hashMap;
        n4d n4dVar;
        int i3;
        boolean z2;
        n4d n4dVar2;
        n4d n4dVar3;
        boolean z3 = true;
        if (i == ex7.n4) {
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
                m4d m4dVar = (m4d) arrayList2.get(i4);
                if ("fqv01SQemVIBAAAApND8LDRUhRU".equals(m4dVar.slug)) {
                    arrayList = arrayList2;
                    hashMap = hashMap2;
                    z = z4;
                } else {
                    if (m4dVar instanceof q4d) {
                        TLRPC.Document document = m4dVar.document;
                        if (!(document instanceof TLRPC.TL_documentEmpty)) {
                            if (m4dVar.pattern && document != null) {
                                z = z4;
                                if (!hashMap2.containsKey(Long.valueOf(document.id))) {
                                    this.g0.add(m4dVar);
                                    hashMap2.put(Long.valueOf(m4dVar.document.id), m4dVar);
                                }
                            } else {
                                z = z4;
                            }
                            hashMap3.put(m4dVar.slug, m4dVar);
                            if (z != z3 && ((!(z2 = m4dVar.pattern) || ((n4dVar3 = m4dVar.settings) != null && n4dVar3.background_color != 0)) && ((!z || z2) && (yle.I.o() || (n4dVar2 = m4dVar.settings) == null || n4dVar2.intensity >= 0)))) {
                                arrayList4.add(m4dVar);
                            }
                            arrayList = arrayList2;
                            hashMap = hashMap2;
                        }
                    }
                    z = z4;
                    n4d n4dVar4 = m4dVar.settings;
                    int i5 = n4dVar4.background_color;
                    if (i5 != 0) {
                        int i6 = n4dVar4.second_background_color;
                        if (i6 != 0 && (i3 = n4dVar4.third_background_color) != 0) {
                            arrayList = arrayList2;
                            mxfVar = new mxf(i5, i6, i3, n4dVar4.fourth_background_color, null);
                            hashMap = hashMap2;
                        } else {
                            arrayList = arrayList2;
                            hashMap = hashMap2;
                            mxfVar = new mxf(i5, i6, n4dVar4.rotation, null);
                        }
                        mxfVar.a = m4dVar.slug;
                        mxfVar.h = n4dVar4.intensity / 100.0f;
                        mxfVar.f = nm.u1(n4dVar4.rotation, false);
                        mxfVar.k = m4dVar;
                        if (m4dVar.id < 0) {
                            String a = mxfVar.a();
                            if (hashMap4.containsKey(a)) {
                                if (arrayList6 == null) {
                                    arrayList6 = new ArrayList();
                                }
                                arrayList6.add(m4dVar);
                            } else {
                                arrayList3.add(mxfVar);
                                hashMap4.put(a, mxfVar);
                            }
                        }
                        if (yle.I.o() || (n4dVar = m4dVar.settings) == null || n4dVar.intensity >= 0) {
                            arrayList4.add(mxfVar);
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
                    cn7 messagesStorage = getMessagesStorage();
                    messagesStorage.a.b(new cm7(messagesStorage, ((m4d) arrayList6.get(i7)).id, (byte) 3));
                }
            }
            this.S = yle.I0();
            J0();
            M0(false);
        } else if (i == ex7.I4) {
            ch9 ch9Var = this.J;
            if (ch9Var != null) {
                ch9Var.n1();
            }
            gva gvaVar = this.simpleActionBar;
            if (gvaVar != null) {
                gvaVar.y(true);
            }
        } else if (i == ex7.o4) {
            getMessagesStorage().q0();
        }
    }

    @Override
    public final ch9 getListViewForSimpleGlass() {
        return this.J;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cne(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.U6));
        arrayList.add(new cne(this.O, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.W6));
        arrayList.add(new cne(this.O, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.b6));
        arrayList.add(new cne(this.O, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.X5));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        this.Q.x(i, i2, intent);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ch9 ch9Var = this.J;
        if (ch9Var != null) {
            ch9Var.getViewTreeObserver().addOnPreDrawListener(new hb(this, (byte) 11));
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        int i = ex7.n4;
        boolean z = this.r;
        if (z && !z) {
            I0(this.e0, yle.I.o());
            if (z && this.g0.isEmpty()) {
                ex7.e().b(this, i);
                getMessagesStorage().q0();
            }
        } else {
            ex7.e().b(this, i);
            ex7.e().b(this, ex7.I4);
            ex7.e().b(this, ex7.o4);
            getMessagesStorage().q0();
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        int i = ex7.n4;
        boolean z = this.r;
        if (z && !z) {
            if (z) {
                ex7.e().n(this, i);
            }
        } else {
            pxf pxfVar = this.L;
            if (pxfVar.s != 0) {
                ConnectionsManager.getInstance(pxfVar.I.currentAccount).cancelRequest(pxfVar.s, true);
                pxfVar.s = 0;
            }
            ex7.e().n(this, i);
            ex7.e().n(this, ex7.I4);
            ex7.e().n(this, ex7.o4);
        }
        this.Q.getClass();
        super.onFragmentDestroy();
    }

    @Override
    public final void onResume() {
        String str;
        super.onResume();
        mk7.g1();
        tle tleVar = yle.I.m0;
        if (tleVar != null) {
            String str2 = tleVar.c;
            this.S = str2;
            if (str2 == null) {
                this.S = "";
            }
            this.T = tleVar.d;
            this.U = tleVar.e;
            this.V = tleVar.f;
            this.W = tleVar.g;
            this.X = tleVar.h;
            this.Y = tleVar.k;
            this.Z = tleVar.j;
            this.a0 = tleVar.i;
        } else {
            if (yle.f1()) {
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
        ch9 ch9Var = this.J;
        if (ch9Var != null) {
            ch9Var.getViewTreeObserver().addOnPreDrawListener(new hb(this, (byte) 11));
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
