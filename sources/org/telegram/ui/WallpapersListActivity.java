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
public class WallpapersListActivity extends org.telegram.ui.ActionBar.e implements a38 {
    public static final int[][] k0 = {new int[]{-2368069, -9722489, -2762611, -7817084}, new int[]{-7487253, -4599318, -3755537, -1320977}, new int[]{-6832405, -5117462, -3755537, -1067044}, new int[]{-7676942, -7827988, -1859606, -9986835}, new int[]{-5190165, -6311702, -4461867, -5053475}, new int[]{-2430264, -6114049, -1258497, -4594945}, new int[]{-2298990, -7347754, -9985038, -8006011}, new int[]{-1399954, -990074, -876865, -1523602}, new int[]{-15438, -1916673, -6222, -471346}, new int[]{-2891798}, new int[]{-5913125}, new int[]{-9463352}, new int[]{-2956375}, new int[]{-5974898}, new int[]{-8537234}, new int[]{-1647186}, new int[]{-2769263}, new int[]{-3431303}, new int[]{-1326919}, new int[]{-2054243}, new int[]{-3573648}, new int[]{-1328696}, new int[]{-2056777}, new int[]{-2984557}, new int[]{-2440467}, new int[]{-2906649}, new int[]{-4880430}, new int[]{-4013331}, new int[]{-5921305}, new int[]{-8421424}, new int[]{-4005139}, new int[]{-5908761}, new int[]{-8406320}, new int[]{-2702663}, new int[]{-6518654}, new int[]{-16777216}};
    public static final int[][] l0 = {new int[]{-14797481, -15394250, -14924974, -14006975}, new int[]{-14867905, -14870478, -14997181, -15460815}, new int[]{-14666695, -15720408, -14861254, -15260107}, new int[]{-14932175, -15066075, -14208965, -15000799}, new int[]{-12968902, -14411460, -13029826, -15067598}, new int[]{-13885157, -12307670, -14542561, -12899018}, new int[]{-14797481, -15196106, -14924974, -15325638}, new int[]{-15658442, -15449521, -16047308, -12897955}, new int[]{-13809610, -15258855, -13221071, -15715791}, new int[]{-14865092}, new int[]{-15656154}, new int[]{-16051170}, new int[]{-14731745}, new int[]{-15524075}, new int[]{-15853808}, new int[]{-13685209}, new int[]{-14014945}, new int[]{-15132649}, new int[]{-12374480}, new int[]{-13755362}, new int[]{-14740716}, new int[]{-12374468}, new int[]{-13755352}, new int[]{-14740709}, new int[]{-12833213}, new int[]{-14083026}, new int[]{-14872031}, new int[]{-13554109}, new int[]{-14803922}, new int[]{-15461855}, new int[]{-13680833}, new int[]{-14602960}, new int[]{-15458784}, new int[]{-14211804}, new int[]{-15132906}, new int[]{-16777216}};
    public static final int[] m0 = {-16746753, -65536, -30208, -13824, -16718798, -14702165, -9240406, -409915, -9224159, -16777216, -10725281, -1};
    public static final String[] n0 = {"Blue", "Red", "Orange", "Yellow", "Green", "Teal", "Purple", "Pink", "Brown", "Black", "Gray", "White"};
    public static final int[] o0 = {2131753630, 2131745907, 2131747333, 2131742192, 2131749145, 2131743702, 2131746140, 2131746798, 2131752822, 2131753651, 2131749146, 2131742229};
    public g3f H;
    public h3f I;
    public oo9 J;
    public i3f K;
    public j3f L;
    public yt M;
    public u4b N;
    public w94 O;
    public df P;
    public jq2 Q;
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
    public g3f x;
    public h3f y;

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
                arrayList.add(new g3f(iArr2[0], 0, 45, "c"));
            } else {
                arrayList.add(new g3f(iArr2[0], iArr2[1], iArr2[2], iArr2[3], "c"));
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
        TLRPC.TL_wallPaper tL_wallPaper;
        TLRPC.WallPaper wallPaper;
        int i;
        g3f g3fVar;
        int i2;
        int i3;
        g3f g3fVar2;
        int i4;
        int i5;
        String str2;
        TLRPC.TL_wallPaper tL_wallPaper2;
        Object obj2;
        boolean z = this.r;
        if (z && !z) {
            return;
        }
        kq7.g1();
        g3f g3fVar3 = this.x;
        ArrayList arrayList = this.e0;
        if (g3fVar3 != null) {
            arrayList.remove(g3fVar3);
            this.x = null;
        }
        h3f h3fVar = this.y;
        if (h3fVar != null) {
            arrayList.remove(h3fVar);
            this.y = null;
        }
        g3f g3fVar4 = this.H;
        if (g3fVar4 == null) {
            g3f g3fVar5 = new g3f(-2368069, -9722489, -2762611, -7817084, "d");
            this.H = g3fVar5;
            g3fVar5.h = 0.34f;
        } else {
            arrayList.remove(g3fVar4);
        }
        h3f h3fVar2 = this.I;
        if (h3fVar2 != null) {
            arrayList.remove(h3fVar2);
        }
        int size = arrayList.size();
        int i6 = 0;
        while (true) {
            hashMap = this.c0;
            if (i6 < size) {
                Object obj3 = arrayList.get(i6);
                if (obj3 instanceof g3f) {
                    r5 = (g3f) obj3;
                    String str3 = r5.a;
                    if (str3 != null) {
                        r5.g = (TLRPC.TL_wallPaper) hashMap.get(str3);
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
                    if (obj3 instanceof TLRPC.TL_wallPaper) {
                        r5 = (TLRPC.TL_wallPaper) obj3;
                        if (r5.settings != null && TextUtils.equals(this.S, r5.slug) && this.T == ord.a1(r5.settings.background_color) && this.U == ord.a1(r5.settings.second_background_color) && this.V == ord.a1(r5.settings.third_background_color) && this.W == ord.a1(r5.settings.fourth_background_color) && ((this.U == 0 || this.X == an.u1(r5.settings.rotation, false)) && Math.abs(ord.U0(r5.settings.intensity / 100.0f) - this.Y) <= 0.001f)) {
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
        if (r5 instanceof TLRPC.WallPaper) {
            TLRPC.TL_wallPaper tL_wallPaper3 = r5;
            jrd jrdVar = ord.I.m0;
            TLRPC.WallPaperSettings wallPaperSettings = tL_wallPaper3.settings;
            if (wallPaperSettings != null && this.T == ord.a1(wallPaperSettings.background_color) && this.U == ord.a1(tL_wallPaper3.settings.second_background_color) && this.V == ord.a1(tL_wallPaper3.settings.third_background_color) && this.W == ord.a1(tL_wallPaper3.settings.fourth_background_color) && (this.U == 0 || this.V != 0 || this.X == an.u1(tL_wallPaper3.settings.rotation, false) || Math.abs(ord.U0(tL_wallPaper3.settings.intensity / 100.0f) - this.Y) <= 0.001f)) {
                str2 = this.S;
                tL_wallPaper2 = null;
                obj2 = r5;
            } else {
                str2 = "";
                tL_wallPaper2 = tL_wallPaper3;
                obj2 = null;
            }
            str = str2;
            tL_wallPaper = tL_wallPaper2;
            obj = obj2;
            j2 = tL_wallPaper3.id;
        } else {
            String str5 = this.S;
            if ((r5 instanceof g3f) && (wallPaper = r5.k) != null) {
                j = wallPaper.id;
            } else {
                j = 0;
            }
            str = str5;
            j2 = j;
            obj = r5;
            tL_wallPaper = null;
        }
        final boolean o = ord.B0().o();
        try {
            Collections.sort(arrayList, new Comparator() {
                @Override
                public final int compare(java.lang.Object r6, java.lang.Object r7) {
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.a3f.compare(java.lang.Object, java.lang.Object):int");
                }
            });
        } catch (Exception e) {
            mk4.g(e, true);
        }
        if (ord.f1() && TextUtils.isEmpty(ord.e0)) {
            h3f h3fVar3 = this.I;
            h3f h3fVar4 = h3fVar3;
            if (h3fVar3 == null) {
                ?? obj4 = new Object();
                obj4.a = "t";
                obj4.b = -2;
                obj4.c = -2;
                this.I = obj4;
                h3fVar4 = obj4;
            }
            arrayList.add(0, h3fVar4);
        } else {
            this.I = null;
        }
        nrd nrdVar = ord.I;
        if (!TextUtils.isEmpty(this.S) && ("d".equals(this.S) || obj != null)) {
            if (obj == null && this.T != 0 && "c".equals(this.S)) {
                int i8 = this.U;
                if (i8 != 0 && (i4 = this.V) != 0 && (i5 = this.W) != 0) {
                    g3fVar2 = new g3f(this.T, i8, i4, i5, this.S);
                    this.x = g3fVar2;
                    g3fVar2.f = this.X;
                } else {
                    g3fVar2 = new g3f(this.T, i8, this.X, this.S);
                    this.x = g3fVar2;
                }
                arrayList.add(0, g3fVar2);
            }
        } else if (!"c".equals(this.S) && (i3 = this.T) != 0) {
            if (nrdVar.m0 != null) {
                g3f g3fVar6 = new g3f(this.S, i3, this.U, this.V, this.W, this.X, this.Y, this.Z);
                this.x = g3fVar6;
                g3fVar6.g = tL_wallPaper;
                arrayList.add(0, g3fVar6);
            }
        } else {
            int i9 = this.T;
            if (i9 != 0) {
                int i10 = this.U;
                if (i10 != 0 && (i2 = this.V) != 0) {
                    g3fVar = new g3f(i9, i10, i2, this.W, this.S);
                    this.x = g3fVar;
                    g3fVar.f = this.X;
                } else {
                    g3fVar = new g3f(i9, i10, this.X, this.S);
                    this.x = g3fVar;
                }
                arrayList.add(0, g3fVar);
            } else if (nrdVar.m0 != null && !hashMap.containsKey(this.S)) {
                h3f h3fVar5 = new h3f(l2f.e(nrdVar.m0.a), l2f.e(nrdVar.m0.b), this.S);
                this.y = h3fVar5;
                if (this.I != null) {
                    i = 1;
                } else {
                    i = 0;
                }
                arrayList.add(i, h3fVar5);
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
        df dfVar = new df(3, null, getParentActivity());
        this.P = dfVar;
        dfVar.m0 = false;
        dfVar.show();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod<>(), new sja(this, (byte) 25));
    }

    public final void L0(int i) {
        if (getParentActivity() != null && this.J.getAdapter() != this.L) {
            if (i == this.uploadImageRow) {
                this.Q.B();
            } else if (i == this.b) {
                WallpapersListActivity wallpapersListActivity = new WallpapersListActivity(1);
                wallpapersListActivity.g0 = this.g0;
                presentFragment(wallpapersListActivity);
            } else if (i == this.e) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = qo6.M0(2131745667, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                dfVar.X = qo6.M0(2131745668, null);
                alertDialog$Builder.j(qo6.M0(2131745679, null), new b3f(this));
                alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                showDialog(dfVar);
                TextView textView = (TextView) dfVar.d(-1);
                if (textView != null) {
                    qsd.X(textView, ord.k7, null);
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
                if (obj instanceof TLRPC.WallPaper) {
                    long j3 = ((TLRPC.WallPaper) obj).id;
                    if (j3 >= 0) {
                        j2 = q57.s(j2, j3);
                    }
                }
            }
            j = j2;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.hash = j;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new pb1((byte) 13, this, z)), this.classGuid);
    }

    public final void N0(q52 q52Var, Object obj, int i) {
        String str;
        TLRPC.WallPaperSettings wallPaperSettings;
        Object obj2;
        g3f g3fVar = obj;
        boolean z = false;
        if (this.simpleActionBar.M()) {
            if (g3fVar instanceof g3f) {
                obj2 = ((g3f) g3fVar).k;
            } else {
                obj2 = g3fVar;
            }
            if (!(obj2 instanceof TLRPC.WallPaper)) {
                return;
            }
            TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj2;
            long j = wallPaper.id;
            LongSparseArray longSparseArray = this.i0;
            int indexOfKey = longSparseArray.indexOfKey(j);
            long j2 = wallPaper.id;
            if (indexOfKey >= 0) {
                longSparseArray.remove(j2);
            } else {
                longSparseArray.put(j2, g3fVar);
            }
            int size = longSparseArray.size();
            n4b n4bVar = this.simpleActionBar;
            if (size == 0) {
                n4bVar.L();
            } else {
                n4bVar.Z(longSparseArray.size(), true);
            }
            this.j0 = false;
            if (longSparseArray.indexOfKey(wallPaper.id) >= 0) {
                z = true;
            }
            q52Var.c(i, z, true);
            return;
        }
        boolean z2 = g3fVar instanceof TLRPC.TL_wallPaper;
        if (z2) {
            str = ((TLRPC.TL_wallPaper) g3fVar).slug;
        } else if (g3fVar instanceof g3f) {
            str = ((g3f) g3fVar).a;
        } else if (g3fVar instanceof h3f) {
            str = ((h3f) g3fVar).a;
        } else {
            str = null;
        }
        if (z2) {
            TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) g3fVar;
            if (tL_wallPaper.pattern) {
                String str2 = tL_wallPaper.slug;
                TLRPC.WallPaperSettings wallPaperSettings2 = tL_wallPaper.settings;
                g3f g3fVar2 = new g3f(str2, wallPaperSettings2.background_color, wallPaperSettings2.second_background_color, wallPaperSettings2.third_background_color, wallPaperSettings2.fourth_background_color, an.u1(wallPaperSettings2.rotation, false), wallPaperSettings.intensity / 100.0f, tL_wallPaper.settings.motion);
                g3fVar2.g = tL_wallPaper;
                g3fVar2.k = tL_wallPaper;
                g3fVar = g3fVar2;
            }
        }
        ii2 ii2Var = new ii2(g3fVar, null, true, (byte) 4);
        if (this.r) {
            ii2Var.N1 = new b3f(this);
        }
        if (this.S.equals(str)) {
            boolean z3 = this.a0;
            boolean z4 = this.Z;
            float f = this.Y;
            ii2Var.K1 = z3;
            ii2Var.J1 = z4;
            ii2Var.s1 = f;
        }
        ii2Var.Z0 = this.g0;
        if (ii2Var.b == 1 || (ii2Var.G1 instanceof g3f)) {
            ((g3f) ii2Var.G1).getClass();
        }
        ii2Var.p1(0L);
        ?? obj3 = new Object();
        obj3.a = true;
        ii2Var.a.a = this.resourceProvider;
        obj3.c = new wbb((byte) 20);
        obj3.e = true;
        showAsSheet(ii2Var, obj3);
    }

    public final boolean O0(q52 q52Var, Object obj, int i) {
        Object obj2;
        boolean z = this.r;
        if (!z && !z) {
            if (obj instanceof g3f) {
                obj2 = ((g3f) obj).k;
            } else {
                obj2 = obj;
            }
            if (!this.simpleActionBar.M() && getParentActivity() != null && (obj2 instanceof TLRPC.WallPaper)) {
                an.x1(getParentActivity().getCurrentFocus());
                this.i0.put(((TLRPC.WallPaper) obj2).id, obj);
                this.simpleActionBar.Z(1, false);
                this.j0 = false;
                this.simpleActionBar.h0();
                q52Var.c(i, true, true);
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
        i3f i3fVar = this.K;
        if (i3fVar != null) {
            this.j0 = true;
            i3fVar.f();
        }
    }

    public final void Q0() {
        int childCount = this.J.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.J.getChildAt(i);
            if (childAt instanceof j2f) {
                j2f j2fVar = (j2f) childAt;
                for (int i2 = 0; i2 < 5; i2++) {
                    j2fVar.c(i2, false, true);
                }
            }
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ord.Y6));
        hashSet.add(Integer.valueOf(ord.Z6));
        hashSet.add(Integer.valueOf(ord.g6));
        hashSet.add(Integer.valueOf(ord.C6));
        hashSet.add(Integer.valueOf(ord.A6));
        hashSet.add(Integer.valueOf(ord.v6));
        hashSet.add(Integer.valueOf(ord.c6));
        hashSet.add(Integer.valueOf(ord.u8));
        hashSet.add(Integer.valueOf(ord.X5));
    }

    @Override
    public final View createView(Context context) {
        this.s = new Paint(1);
        Paint paint = new Paint(1);
        this.w = paint;
        paint.setStrokeWidth(an.M(1.0f));
        this.w.setStyle(Paint.Style.STROKE);
        this.w.setColor(855638016);
        this.Q = new jq2(getParentActivity(), this, new c3f(this));
        this.hasOwnBackground = true;
        this.simpleActionBar.setBackButtonImage(2131231249);
        boolean z = this.r;
        if (!z) {
            this.simpleActionBar.setTitle(qo6.M0(2131752168, null));
        } else if (z) {
            this.simpleActionBar.setTitle("Channel Wallpaper");
        } else if (z) {
            this.simpleActionBar.setTitle(qo6.M0(2131745218, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new e3f(this));
        if (!z) {
            u4b a = this.simpleActionBar.E().a(0, 2131232517);
            a.N();
            a.H0 = new h40(this, (byte) 25);
            this.N = a;
            a.setSearchFieldHint(qo6.M0(2131745378, null));
            t4b B = this.simpleActionBar.B();
            B.c(3, 2131232180, an.M(54.0f), qo6.M0(2131750505, null));
            B.c(4, 2131232123, an.M(54.0f), qo6.M0(2131751521, null));
            this.i0.clear();
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        oo9 oo9Var = new oo9(context, null);
        this.J = oo9Var;
        oo9Var.z1();
        oo9 oo9Var2 = this.J;
        int i = ord.U6;
        qsd.h(i, getResourceProvider(), oo9Var2);
        this.J.setHorizontalScrollBarEnabled(false);
        this.J.setVerticalScrollBarEnabled(false);
        this.J.setItemAnimator(null);
        this.J.setLayoutAnimation(null);
        oo9 oo9Var3 = this.J;
        yt ytVar = new yt((byte) 19, 1, false);
        this.M = ytVar;
        oo9Var3.setLayoutManager(ytVar);
        frameLayout.addView(this.J, tzg.e(-1, -1, 51));
        oo9 oo9Var4 = this.J;
        i3f i3fVar = new i3f(this, context);
        this.K = i3fVar;
        oo9Var4.setAdapter(i3fVar);
        this.L = new j3f(this, context);
        qsd.H(this.J, ord.Y7, null);
        this.J.setOnItemClickListener(new kbe(this, (byte) 1));
        this.J.setOnScrollListener(new ncb(this, (byte) 19));
        w94 w94Var = new w94(context, null);
        this.O = w94Var;
        w94Var.setVisibility(8);
        this.O.setShowAtCenter(true);
        qsd.h(i, null, this.O);
        this.O.setText(qo6.M0(2131747736, null));
        this.J.setEmptyView(this.O);
        frameLayout.addView(this.O, tzg.c(-1.0f, -1));
        P0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        ArrayList arrayList;
        g3f g3fVar;
        HashMap hashMap;
        TLRPC.WallPaperSettings wallPaperSettings;
        int i3;
        boolean z2;
        TLRPC.WallPaperSettings wallPaperSettings2;
        TLRPC.WallPaperSettings wallPaperSettings3;
        boolean z3 = true;
        if (i == e38.n4) {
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
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) arrayList2.get(i4);
                if ("fqv01SQemVIBAAAApND8LDRUhRU".equals(wallPaper.slug)) {
                    arrayList = arrayList2;
                    hashMap = hashMap2;
                    z = z4;
                } else {
                    if (wallPaper instanceof TLRPC.TL_wallPaper) {
                        TLRPC.Document document = wallPaper.document;
                        if (!(document instanceof TLRPC.TL_documentEmpty)) {
                            if (wallPaper.pattern && document != null) {
                                z = z4;
                                if (!hashMap2.containsKey(Long.valueOf(document.id))) {
                                    this.g0.add(wallPaper);
                                    hashMap2.put(Long.valueOf(wallPaper.document.id), wallPaper);
                                }
                            } else {
                                z = z4;
                            }
                            hashMap3.put(wallPaper.slug, wallPaper);
                            if (z != z3 && ((!(z2 = wallPaper.pattern) || ((wallPaperSettings3 = wallPaper.settings) != null && wallPaperSettings3.background_color != 0)) && ((!z || z2) && (ord.I.o() || (wallPaperSettings2 = wallPaper.settings) == null || wallPaperSettings2.intensity >= 0)))) {
                                arrayList4.add(wallPaper);
                            }
                            arrayList = arrayList2;
                            hashMap = hashMap2;
                        }
                    }
                    z = z4;
                    TLRPC.WallPaperSettings wallPaperSettings4 = wallPaper.settings;
                    int i5 = wallPaperSettings4.background_color;
                    if (i5 != 0) {
                        int i6 = wallPaperSettings4.second_background_color;
                        if (i6 != 0 && (i3 = wallPaperSettings4.third_background_color) != 0) {
                            arrayList = arrayList2;
                            g3fVar = new g3f(i5, i6, i3, wallPaperSettings4.fourth_background_color, null);
                            hashMap = hashMap2;
                        } else {
                            arrayList = arrayList2;
                            hashMap = hashMap2;
                            g3fVar = new g3f(i5, i6, wallPaperSettings4.rotation, null);
                        }
                        g3fVar.a = wallPaper.slug;
                        g3fVar.h = wallPaperSettings4.intensity / 100.0f;
                        g3fVar.f = an.u1(wallPaperSettings4.rotation, false);
                        g3fVar.k = wallPaper;
                        if (wallPaper.id < 0) {
                            String a = g3fVar.a();
                            if (hashMap4.containsKey(a)) {
                                if (arrayList6 == null) {
                                    arrayList6 = new ArrayList();
                                }
                                arrayList6.add(wallPaper);
                            } else {
                                arrayList3.add(g3fVar);
                                hashMap4.put(a, g3fVar);
                            }
                        }
                        if (ord.I.o() || (wallPaperSettings = wallPaper.settings) == null || wallPaperSettings.intensity >= 0) {
                            arrayList4.add(g3fVar);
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
                    at7 messagesStorage = getMessagesStorage();
                    messagesStorage.a.b(new bs7(messagesStorage, ((TLRPC.WallPaper) arrayList6.get(i7)).id, (byte) 3));
                }
            }
            this.S = ord.I0();
            J0();
            M0(false);
        } else if (i == e38.I4) {
            oo9 oo9Var = this.J;
            if (oo9Var != null) {
                oo9Var.n1();
            }
            n4b n4bVar = this.simpleActionBar;
            if (n4bVar != null) {
                n4bVar.y(true);
            }
        } else if (i == e38.o4) {
            getMessagesStorage().p0();
        }
    }

    @Override
    public final oo9 getListViewForSimpleGlass() {
        return this.J;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ssd(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.U6));
        arrayList.add(new ssd(this.O, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.W6));
        arrayList.add(new ssd(this.O, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.b6));
        arrayList.add(new ssd(this.O, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.X5));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        this.Q.s(i, i2, intent);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        oo9 oo9Var = this.J;
        if (oo9Var != null) {
            oo9Var.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 11));
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        int i = e38.n4;
        boolean z = this.r;
        if (z && !z) {
            I0(this.e0, ord.I.o());
            if (z && this.g0.isEmpty()) {
                e38.e().b(this, i);
                getMessagesStorage().p0();
            }
        } else {
            e38.e().b(this, i);
            e38.e().b(this, e38.I4);
            e38.e().b(this, e38.o4);
            getMessagesStorage().p0();
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        int i = e38.n4;
        boolean z = this.r;
        if (z && !z) {
            if (z) {
                e38.e().n(this, i);
            }
        } else {
            j3f j3fVar = this.L;
            if (j3fVar.s != 0) {
                ConnectionsManager.getInstance(j3fVar.I.currentAccount).cancelRequest(j3fVar.s, true);
                j3fVar.s = 0;
            }
            e38.e().n(this, i);
            e38.e().n(this, e38.I4);
            e38.e().n(this, e38.o4);
        }
        this.Q.getClass();
        super.onFragmentDestroy();
    }

    @Override
    public final void onResume() {
        String str;
        super.onResume();
        kq7.g1();
        jrd jrdVar = ord.I.m0;
        if (jrdVar != null) {
            String str2 = jrdVar.c;
            this.S = str2;
            if (str2 == null) {
                this.S = "";
            }
            this.T = jrdVar.d;
            this.U = jrdVar.e;
            this.V = jrdVar.f;
            this.W = jrdVar.g;
            this.X = jrdVar.h;
            this.Y = jrdVar.k;
            this.Z = jrdVar.j;
            this.a0 = jrdVar.i;
        } else {
            if (ord.f1()) {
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
        oo9 oo9Var = this.J;
        if (oo9Var != null) {
            oo9Var.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 11));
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
