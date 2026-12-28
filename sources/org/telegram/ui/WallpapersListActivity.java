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
public class WallpapersListActivity extends org.telegram.ui.ActionBar.e implements uv7 {
    public static final int[][] k0 = {new int[]{-2368069, -9722489, -2762611, -7817084}, new int[]{-7487253, -4599318, -3755537, -1320977}, new int[]{-6832405, -5117462, -3755537, -1067044}, new int[]{-7676942, -7827988, -1859606, -9986835}, new int[]{-5190165, -6311702, -4461867, -5053475}, new int[]{-2430264, -6114049, -1258497, -4594945}, new int[]{-2298990, -7347754, -9985038, -8006011}, new int[]{-1399954, -990074, -876865, -1523602}, new int[]{-15438, -1916673, -6222, -471346}, new int[]{-2891798}, new int[]{-5913125}, new int[]{-9463352}, new int[]{-2956375}, new int[]{-5974898}, new int[]{-8537234}, new int[]{-1647186}, new int[]{-2769263}, new int[]{-3431303}, new int[]{-1326919}, new int[]{-2054243}, new int[]{-3573648}, new int[]{-1328696}, new int[]{-2056777}, new int[]{-2984557}, new int[]{-2440467}, new int[]{-2906649}, new int[]{-4880430}, new int[]{-4013331}, new int[]{-5921305}, new int[]{-8421424}, new int[]{-4005139}, new int[]{-5908761}, new int[]{-8406320}, new int[]{-2702663}, new int[]{-6518654}, new int[]{-16777216}};
    public static final int[][] l0 = {new int[]{-14797481, -15394250, -14924974, -14006975}, new int[]{-14867905, -14870478, -14997181, -15460815}, new int[]{-14666695, -15720408, -14861254, -15260107}, new int[]{-14932175, -15066075, -14208965, -15000799}, new int[]{-12968902, -14411460, -13029826, -15067598}, new int[]{-13885157, -12307670, -14542561, -12899018}, new int[]{-14797481, -15196106, -14924974, -15325638}, new int[]{-15658442, -15449521, -16047308, -12897955}, new int[]{-13809610, -15258855, -13221071, -15715791}, new int[]{-14865092}, new int[]{-15656154}, new int[]{-16051170}, new int[]{-14731745}, new int[]{-15524075}, new int[]{-15853808}, new int[]{-13685209}, new int[]{-14014945}, new int[]{-15132649}, new int[]{-12374480}, new int[]{-13755362}, new int[]{-14740716}, new int[]{-12374468}, new int[]{-13755352}, new int[]{-14740709}, new int[]{-12833213}, new int[]{-14083026}, new int[]{-14872031}, new int[]{-13554109}, new int[]{-14803922}, new int[]{-15461855}, new int[]{-13680833}, new int[]{-14602960}, new int[]{-15458784}, new int[]{-14211804}, new int[]{-15132906}, new int[]{-16777216}};
    public static final int[] m0 = {-16746753, -65536, -30208, -13824, -16718798, -14702165, -9240406, -409915, -9224159, -16777216, -10725281, -1};
    public static final String[] n0 = {"Blue", "Red", "Orange", "Yellow", "Green", "Teal", "Purple", "Pink", "Brown", "Black", "Gray", "White"};
    public static final int[] o0 = {2131753630, 2131745907, 2131747333, 2131742192, 2131749145, 2131743702, 2131746140, 2131746798, 2131752822, 2131753651, 2131749146, 2131742229};
    public qtf H;
    public rtf I;
    public kf9 J;
    public stf K;
    public ttf L;
    public lt M;
    public tta N;
    public g64 O;
    public ze P;
    public un2 Q;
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
    public qtf x;
    public rtf y;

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
                arrayList.add(new qtf(iArr2[0], 0, 45, "c"));
            } else {
                arrayList.add(new qtf(iArr2[0], iArr2[1], iArr2[2], iArr2[3], "c"));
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
        w1d w1dVar;
        s1d s1dVar;
        int i;
        qtf qtfVar;
        int i2;
        int i3;
        qtf qtfVar2;
        int i4;
        int i5;
        String str2;
        w1d w1dVar2;
        Object obj2;
        boolean z = this.r;
        if (z && !z) {
            return;
        }
        gj7.g1();
        qtf qtfVar3 = this.x;
        ArrayList arrayList = this.e0;
        if (qtfVar3 != null) {
            arrayList.remove(qtfVar3);
            this.x = null;
        }
        rtf rtfVar = this.y;
        if (rtfVar != null) {
            arrayList.remove(rtfVar);
            this.y = null;
        }
        qtf qtfVar4 = this.H;
        if (qtfVar4 == null) {
            qtf qtfVar5 = new qtf(-2368069, -9722489, -2762611, -7817084, "d");
            this.H = qtfVar5;
            qtfVar5.h = 0.34f;
        } else {
            arrayList.remove(qtfVar4);
        }
        rtf rtfVar2 = this.I;
        if (rtfVar2 != null) {
            arrayList.remove(rtfVar2);
        }
        int size = arrayList.size();
        int i6 = 0;
        while (true) {
            hashMap = this.c0;
            if (i6 < size) {
                Object obj3 = arrayList.get(i6);
                if (obj3 instanceof qtf) {
                    r5 = (qtf) obj3;
                    String str3 = r5.a;
                    if (str3 != null) {
                        r5.g = (w1d) hashMap.get(str3);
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
                    if (obj3 instanceof w1d) {
                        r5 = (w1d) obj3;
                        if (r5.settings != null && TextUtils.equals(this.S, r5.slug) && this.T == aje.a1(r5.settings.background_color) && this.U == aje.a1(r5.settings.second_background_color) && this.V == aje.a1(r5.settings.third_background_color) && this.W == aje.a1(r5.settings.fourth_background_color) && ((this.U == 0 || this.X == nm.u1(r5.settings.rotation, false)) && Math.abs(aje.U0(r5.settings.intensity / 100.0f) - this.Y) <= 0.001f)) {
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
        if (r5 instanceof s1d) {
            w1d w1dVar3 = r5;
            vie vieVar = aje.I.m0;
            t1d t1dVar = w1dVar3.settings;
            if (t1dVar != null && this.T == aje.a1(t1dVar.background_color) && this.U == aje.a1(w1dVar3.settings.second_background_color) && this.V == aje.a1(w1dVar3.settings.third_background_color) && this.W == aje.a1(w1dVar3.settings.fourth_background_color) && (this.U == 0 || this.V != 0 || this.X == nm.u1(w1dVar3.settings.rotation, false) || Math.abs(aje.U0(w1dVar3.settings.intensity / 100.0f) - this.Y) <= 0.001f)) {
                str2 = this.S;
                w1dVar2 = null;
                obj2 = r5;
            } else {
                str2 = "";
                w1dVar2 = w1dVar3;
                obj2 = null;
            }
            str = str2;
            w1dVar = w1dVar2;
            obj = obj2;
            j2 = w1dVar3.id;
        } else {
            String str5 = this.S;
            if ((r5 instanceof qtf) && (s1dVar = r5.k) != null) {
                j = s1dVar.id;
            } else {
                j = 0;
            }
            str = str5;
            j2 = j;
            obj = r5;
            w1dVar = null;
        }
        final boolean o = aje.B0().o();
        try {
            Collections.sort(arrayList, new Comparator() {
                @Override
                public final int compare(java.lang.Object r6, java.lang.Object r7) {
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.ltf.compare(java.lang.Object, java.lang.Object):int");
                }
            });
        } catch (Exception e) {
            tg4.g(e, true);
        }
        if (aje.f1() && TextUtils.isEmpty(aje.e0)) {
            rtf rtfVar3 = this.I;
            rtf rtfVar4 = rtfVar3;
            if (rtfVar3 == null) {
                ?? obj4 = new Object();
                obj4.a = "t";
                obj4.b = -2;
                obj4.c = -2;
                this.I = obj4;
                rtfVar4 = obj4;
            }
            arrayList.add(0, rtfVar4);
        } else {
            this.I = null;
        }
        zie zieVar = aje.I;
        if (!TextUtils.isEmpty(this.S) && ("d".equals(this.S) || obj != null)) {
            if (obj == null && this.T != 0 && "c".equals(this.S)) {
                int i8 = this.U;
                if (i8 != 0 && (i4 = this.V) != 0 && (i5 = this.W) != 0) {
                    qtfVar2 = new qtf(this.T, i8, i4, i5, this.S);
                    this.x = qtfVar2;
                    qtfVar2.f = this.X;
                } else {
                    qtfVar2 = new qtf(this.T, i8, this.X, this.S);
                    this.x = qtfVar2;
                }
                arrayList.add(0, qtfVar2);
            }
        } else if (!"c".equals(this.S) && (i3 = this.T) != 0) {
            if (zieVar.m0 != null) {
                qtf qtfVar6 = new qtf(this.S, i3, this.U, this.V, this.W, this.X, this.Y, this.Z);
                this.x = qtfVar6;
                qtfVar6.g = w1dVar;
                arrayList.add(0, qtfVar6);
            }
        } else {
            int i9 = this.T;
            if (i9 != 0) {
                int i10 = this.U;
                if (i10 != 0 && (i2 = this.V) != 0) {
                    qtfVar = new qtf(i9, i10, i2, this.W, this.S);
                    this.x = qtfVar;
                    qtfVar.f = this.X;
                } else {
                    qtfVar = new qtf(i9, i10, this.X, this.S);
                    this.x = qtfVar;
                }
                arrayList.add(0, qtfVar);
            } else if (zieVar.m0 != null && !hashMap.containsKey(this.S)) {
                rtf rtfVar5 = new rtf(wsf.e(zieVar.m0.a), wsf.e(zieVar.m0.b), this.S);
                this.y = rtfVar5;
                if (this.I != null) {
                    i = 1;
                } else {
                    i = 0;
                }
                arrayList.add(i, rtfVar5);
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
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod<>(), new kpa(this, (byte) 24));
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
                String M0 = ki6.M0(2131745667, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = ki6.M0(2131745668, null);
                alertDialog$Builder.j(ki6.M0(2131745679, null), new mtf(this));
                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                showDialog(zeVar);
                TextView textView = (TextView) zeVar.d(-1);
                if (textView != null) {
                    cke.X(textView, aje.k7, null);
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
                if (obj instanceof s1d) {
                    long j3 = ((s1d) obj).id;
                    if (j3 >= 0) {
                        j2 = sy6.s(j2, j3);
                    }
                }
            }
            j = j2;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.hash = j;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new ka1(this, z, (byte) 13)), this.classGuid);
    }

    public final void N0(s32 s32Var, Object obj, int i) {
        String str;
        t1d t1dVar;
        Object obj2;
        qtf qtfVar = obj;
        boolean z = false;
        if (this.simpleActionBar.N()) {
            if (qtfVar instanceof qtf) {
                obj2 = ((qtf) qtfVar).k;
            } else {
                obj2 = qtfVar;
            }
            if (!(obj2 instanceof s1d)) {
                return;
            }
            s1d s1dVar = (s1d) obj2;
            long j = s1dVar.id;
            LongSparseArray longSparseArray = this.i0;
            int indexOfKey = longSparseArray.indexOfKey(j);
            long j2 = s1dVar.id;
            if (indexOfKey >= 0) {
                longSparseArray.remove(j2);
            } else {
                longSparseArray.put(j2, qtfVar);
            }
            int size = longSparseArray.size();
            mta mtaVar = this.simpleActionBar;
            if (size == 0) {
                mtaVar.M();
            } else {
                mtaVar.Z(longSparseArray.size(), true);
            }
            this.j0 = false;
            if (longSparseArray.indexOfKey(s1dVar.id) >= 0) {
                z = true;
            }
            s32Var.c(i, z, true);
            return;
        }
        boolean z2 = qtfVar instanceof w1d;
        if (z2) {
            str = ((w1d) qtfVar).slug;
        } else if (qtfVar instanceof qtf) {
            str = ((qtf) qtfVar).a;
        } else if (qtfVar instanceof rtf) {
            str = ((rtf) qtfVar).a;
        } else {
            str = null;
        }
        if (z2) {
            w1d w1dVar = (w1d) qtfVar;
            if (w1dVar.pattern) {
                String str2 = w1dVar.slug;
                t1d t1dVar2 = w1dVar.settings;
                qtf qtfVar2 = new qtf(str2, t1dVar2.background_color, t1dVar2.second_background_color, t1dVar2.third_background_color, t1dVar2.fourth_background_color, nm.u1(t1dVar2.rotation, false), t1dVar.intensity / 100.0f, w1dVar.settings.motion);
                qtfVar2.g = w1dVar;
                qtfVar2.k = w1dVar;
                qtfVar = qtfVar2;
            }
        }
        zf2 zf2Var = new zf2(qtfVar, null, true, (byte) 4);
        if (this.r) {
            zf2Var.N1 = new mtf(this);
        }
        if (this.S.equals(str)) {
            boolean z3 = this.a0;
            boolean z4 = this.Z;
            float f = this.Y;
            zf2Var.K1 = z3;
            zf2Var.J1 = z4;
            zf2Var.s1 = f;
        }
        zf2Var.Z0 = this.g0;
        if (zf2Var.b == 1 || (zf2Var.G1 instanceof qtf)) {
            ((qtf) zf2Var.G1).getClass();
        }
        zf2Var.p1(0L);
        ?? obj3 = new Object();
        obj3.a = true;
        zf2Var.a.a = this.resourceProvider;
        obj3.c = new u0b((byte) 20);
        obj3.e = true;
        showAsSheet(zf2Var, obj3);
    }

    public final boolean O0(s32 s32Var, Object obj, int i) {
        Object obj2;
        boolean z = this.r;
        if (!z && !z) {
            if (obj instanceof qtf) {
                obj2 = ((qtf) obj).k;
            } else {
                obj2 = obj;
            }
            if (!this.simpleActionBar.N() && getParentActivity() != null && (obj2 instanceof s1d)) {
                nm.x1(getParentActivity().getCurrentFocus());
                this.i0.put(((s1d) obj2).id, obj);
                this.simpleActionBar.Z(1, false);
                this.j0 = false;
                this.simpleActionBar.h0();
                s32Var.c(i, true, true);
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
        stf stfVar = this.K;
        if (stfVar != null) {
            this.j0 = true;
            stfVar.f();
        }
    }

    public final void Q0() {
        int childCount = this.J.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.J.getChildAt(i);
            if (childAt instanceof usf) {
                usf usfVar = (usf) childAt;
                for (int i2 = 0; i2 < 5; i2++) {
                    usfVar.c(i2, false, true);
                }
            }
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.Y6));
        hashSet.add(Integer.valueOf(aje.Z6));
        hashSet.add(Integer.valueOf(aje.g6));
        hashSet.add(Integer.valueOf(aje.C6));
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.v6));
        hashSet.add(Integer.valueOf(aje.c6));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.X5));
    }

    @Override
    public final View createView(Context context) {
        this.s = new Paint(1);
        Paint paint = new Paint(1);
        this.w = paint;
        paint.setStrokeWidth(nm.M(1.0f));
        this.w.setStyle(Paint.Style.STROKE);
        this.w.setColor(855638016);
        this.Q = new un2(getParentActivity(), this, new afe(this, (byte) 6));
        this.hasOwnBackground = true;
        this.simpleActionBar.setBackButtonImage(2131231249);
        boolean z = this.r;
        if (!z) {
            this.simpleActionBar.setTitle(ki6.M0(2131752168, null));
        } else if (z) {
            this.simpleActionBar.setTitle("Channel Wallpaper");
        } else if (z) {
            this.simpleActionBar.setTitle(ki6.M0(2131745218, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new otf(this));
        if (!z) {
            tta a = this.simpleActionBar.E().a(0, 2131232517);
            a.N();
            a.H0 = new s30(this, (byte) 26);
            this.N = a;
            a.setSearchFieldHint(ki6.M0(2131745378, null));
            sta B = this.simpleActionBar.B();
            B.c(3, 2131232180, nm.M(54.0f), ki6.M0(2131750505, null));
            B.c(4, 2131232123, nm.M(54.0f), ki6.M0(2131751521, null));
            this.i0.clear();
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        kf9 kf9Var = new kf9(context, null);
        this.J = kf9Var;
        kf9Var.z1();
        kf9 kf9Var2 = this.J;
        int i = aje.U6;
        cke.h(i, getResourceProvider(), kf9Var2);
        this.J.setHorizontalScrollBarEnabled(false);
        this.J.setVerticalScrollBarEnabled(false);
        this.J.setItemAnimator(null);
        this.J.setLayoutAnimation(null);
        kf9 kf9Var3 = this.J;
        lt ltVar = new lt((byte) 19, 1, false);
        this.M = ltVar;
        kf9Var3.setLayoutManager(ltVar);
        frameLayout.addView(this.J, nqh.e(-1, -1, 51));
        kf9 kf9Var4 = this.J;
        stf stfVar = new stf((byte) 0, context, this);
        this.K = stfVar;
        kf9Var4.setAdapter(stfVar);
        this.L = new ttf(this, context);
        cke.H(this.J, aje.Y7, null);
        this.J.setOnItemClickListener(new d2f(this, (byte) 1));
        this.J.setOnScrollListener(new hsa(this, (byte) 25));
        g64 g64Var = new g64(context, null);
        this.O = g64Var;
        g64Var.setVisibility(8);
        this.O.setShowAtCenter(true);
        cke.h(i, null, this.O);
        this.O.setText(ki6.M0(2131747736, null));
        this.J.setEmptyView(this.O);
        frameLayout.addView(this.O, nqh.c(-1.0f, -1));
        P0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        ArrayList arrayList;
        qtf qtfVar;
        HashMap hashMap;
        t1d t1dVar;
        int i3;
        boolean z2;
        t1d t1dVar2;
        t1d t1dVar3;
        boolean z3 = true;
        if (i == yv7.n4) {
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
                s1d s1dVar = (s1d) arrayList2.get(i4);
                if ("fqv01SQemVIBAAAApND8LDRUhRU".equals(s1dVar.slug)) {
                    arrayList = arrayList2;
                    hashMap = hashMap2;
                    z = z4;
                } else {
                    if (s1dVar instanceof w1d) {
                        TLRPC.Document document = s1dVar.document;
                        if (!(document instanceof TLRPC.TL_documentEmpty)) {
                            if (s1dVar.pattern && document != null) {
                                z = z4;
                                if (!hashMap2.containsKey(Long.valueOf(document.id))) {
                                    this.g0.add(s1dVar);
                                    hashMap2.put(Long.valueOf(s1dVar.document.id), s1dVar);
                                }
                            } else {
                                z = z4;
                            }
                            hashMap3.put(s1dVar.slug, s1dVar);
                            if (z != z3 && ((!(z2 = s1dVar.pattern) || ((t1dVar3 = s1dVar.settings) != null && t1dVar3.background_color != 0)) && ((!z || z2) && (aje.I.o() || (t1dVar2 = s1dVar.settings) == null || t1dVar2.intensity >= 0)))) {
                                arrayList4.add(s1dVar);
                            }
                            arrayList = arrayList2;
                            hashMap = hashMap2;
                        }
                    }
                    z = z4;
                    t1d t1dVar4 = s1dVar.settings;
                    int i5 = t1dVar4.background_color;
                    if (i5 != 0) {
                        int i6 = t1dVar4.second_background_color;
                        if (i6 != 0 && (i3 = t1dVar4.third_background_color) != 0) {
                            arrayList = arrayList2;
                            qtfVar = new qtf(i5, i6, i3, t1dVar4.fourth_background_color, null);
                            hashMap = hashMap2;
                        } else {
                            arrayList = arrayList2;
                            hashMap = hashMap2;
                            qtfVar = new qtf(i5, i6, t1dVar4.rotation, null);
                        }
                        qtfVar.a = s1dVar.slug;
                        qtfVar.h = t1dVar4.intensity / 100.0f;
                        qtfVar.f = nm.u1(t1dVar4.rotation, false);
                        qtfVar.k = s1dVar;
                        if (s1dVar.id < 0) {
                            String a = qtfVar.a();
                            if (hashMap4.containsKey(a)) {
                                if (arrayList6 == null) {
                                    arrayList6 = new ArrayList();
                                }
                                arrayList6.add(s1dVar);
                            } else {
                                arrayList3.add(qtfVar);
                                hashMap4.put(a, qtfVar);
                            }
                        }
                        if (aje.I.o() || (t1dVar = s1dVar.settings) == null || t1dVar.intensity >= 0) {
                            arrayList4.add(qtfVar);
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
                    xl7 messagesStorage = getMessagesStorage();
                    messagesStorage.a.b(new wk7(messagesStorage, ((s1d) arrayList6.get(i7)).id, (byte) 3));
                }
            }
            this.S = aje.I0();
            J0();
            M0(false);
        } else if (i == yv7.I4) {
            kf9 kf9Var = this.J;
            if (kf9Var != null) {
                kf9Var.n1();
            }
            mta mtaVar = this.simpleActionBar;
            if (mtaVar != null) {
                mtaVar.y(true);
            }
        } else if (i == yv7.o4) {
            getMessagesStorage().p0();
        }
    }

    @Override
    public final kf9 getListViewForSimpleGlass() {
        return this.J;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eke(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.U6));
        arrayList.add(new eke(this.O, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.W6));
        arrayList.add(new eke(this.O, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.b6));
        arrayList.add(new eke(this.O, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.X5));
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
        kf9 kf9Var = this.J;
        if (kf9Var != null) {
            kf9Var.getViewTreeObserver().addOnPreDrawListener(new hb(this, (byte) 11));
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        int i = yv7.n4;
        boolean z = this.r;
        if (z && !z) {
            I0(this.e0, aje.I.o());
            if (z && this.g0.isEmpty()) {
                yv7.e().b(this, i);
                getMessagesStorage().p0();
            }
        } else {
            yv7.e().b(this, i);
            yv7.e().b(this, yv7.I4);
            yv7.e().b(this, yv7.o4);
            getMessagesStorage().p0();
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        int i = yv7.n4;
        boolean z = this.r;
        if (z && !z) {
            if (z) {
                yv7.e().n(this, i);
            }
        } else {
            ttf ttfVar = this.L;
            if (ttfVar.s != 0) {
                ConnectionsManager.getInstance(ttfVar.I.currentAccount).cancelRequest(ttfVar.s, true);
                ttfVar.s = 0;
            }
            yv7.e().n(this, i);
            yv7.e().n(this, yv7.I4);
            yv7.e().n(this, yv7.o4);
        }
        this.Q.getClass();
        super.onFragmentDestroy();
    }

    @Override
    public final void onResume() {
        String str;
        super.onResume();
        gj7.g1();
        vie vieVar = aje.I.m0;
        if (vieVar != null) {
            String str2 = vieVar.c;
            this.S = str2;
            if (str2 == null) {
                this.S = "";
            }
            this.T = vieVar.d;
            this.U = vieVar.e;
            this.V = vieVar.f;
            this.W = vieVar.g;
            this.X = vieVar.h;
            this.Y = vieVar.k;
            this.Z = vieVar.j;
            this.a0 = vieVar.i;
        } else {
            if (aje.f1()) {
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
        kf9 kf9Var = this.J;
        if (kf9Var != null) {
            kf9Var.getViewTreeObserver().addOnPreDrawListener(new hb(this, (byte) 11));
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
