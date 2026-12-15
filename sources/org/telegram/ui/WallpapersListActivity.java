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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public class WallpapersListActivity extends org.telegram.ui.ActionBar.e implements qv7 {
    public static final int[][] h0 = {new int[]{-2368069, -9722489, -2762611, -7817084}, new int[]{-7487253, -4599318, -3755537, -1320977}, new int[]{-6832405, -5117462, -3755537, -1067044}, new int[]{-7676942, -7827988, -1859606, -9986835}, new int[]{-5190165, -6311702, -4461867, -5053475}, new int[]{-2430264, -6114049, -1258497, -4594945}, new int[]{-2298990, -7347754, -9985038, -8006011}, new int[]{-1399954, -990074, -876865, -1523602}, new int[]{-15438, -1916673, -6222, -471346}, new int[]{-2891798}, new int[]{-5913125}, new int[]{-9463352}, new int[]{-2956375}, new int[]{-5974898}, new int[]{-8537234}, new int[]{-1647186}, new int[]{-2769263}, new int[]{-3431303}, new int[]{-1326919}, new int[]{-2054243}, new int[]{-3573648}, new int[]{-1328696}, new int[]{-2056777}, new int[]{-2984557}, new int[]{-2440467}, new int[]{-2906649}, new int[]{-4880430}, new int[]{-4013331}, new int[]{-5921305}, new int[]{-8421424}, new int[]{-4005139}, new int[]{-5908761}, new int[]{-8406320}, new int[]{-2702663}, new int[]{-6518654}, new int[]{-16777216}};
    public static final int[][] i0 = {new int[]{-14797481, -15394250, -14924974, -14006975}, new int[]{-14867905, -14870478, -14997181, -15460815}, new int[]{-14666695, -15720408, -14861254, -15260107}, new int[]{-14932175, -15066075, -14208965, -15000799}, new int[]{-12968902, -14411460, -13029826, -15067598}, new int[]{-13885157, -12307670, -14542561, -12899018}, new int[]{-14797481, -15196106, -14924974, -15325638}, new int[]{-15658442, -15449521, -16047308, -12897955}, new int[]{-13809610, -15258855, -13221071, -15715791}, new int[]{-14865092}, new int[]{-15656154}, new int[]{-16051170}, new int[]{-14731745}, new int[]{-15524075}, new int[]{-15853808}, new int[]{-13685209}, new int[]{-14014945}, new int[]{-15132649}, new int[]{-12374480}, new int[]{-13755362}, new int[]{-14740716}, new int[]{-12374468}, new int[]{-13755352}, new int[]{-14740709}, new int[]{-12833213}, new int[]{-14083026}, new int[]{-14872031}, new int[]{-13554109}, new int[]{-14803922}, new int[]{-15461855}, new int[]{-13680833}, new int[]{-14602960}, new int[]{-15458784}, new int[]{-14211804}, new int[]{-15132906}, new int[]{-16777216}};
    public static final int[] j0 = {-16746753, -65536, -30208, -13824, -16718798, -14702165, -9240406, -409915, -9224159, -16777216, -10725281, -1};
    public static final String[] k0 = {"Blue", "Red", "Orange", "Yellow", "Green", "Teal", "Purple", "Pink", "Brown", "Black", "Gray", "White"};
    public static final int[] l0 = {2131753662, 2131745985, 2131747410, 2131742303, 2131749224, 2131743809, 2131746218, 2131746876, 2131752854, 2131753683, 2131749225, 2131742340};
    public d7d E;
    public e7d F;
    public gg9 G;
    public f7d H;
    public g7d I;
    public ys J;
    public lva K;
    public c64 L;
    public de M;
    public mo2 N;
    public byte O;
    public String P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public float V;
    public boolean W;
    public boolean X;
    public final ArrayList Y;
    public final HashMap Z;
    public int a;
    public final HashMap a0;
    public int b;
    public final ArrayList b0;
    public int c;
    public final ArrayList c0;
    public int d;
    public ArrayList d0;
    public int e;
    public final HashMap e0;
    public int f;
    public final LongSparseArray f0;
    public boolean g0;
    public int h;
    public int n;
    public final boolean r;
    public Paint s;
    private int uploadImageRow;
    public Paint w;
    public d7d x;
    public e7d y;

    public WallpapersListActivity(int i) {
        super(null);
        this.O = (byte) 3;
        this.P = "";
        this.Y = new ArrayList();
        this.Z = new HashMap();
        this.a0 = new HashMap();
        this.b0 = new ArrayList();
        this.c0 = new ArrayList();
        this.d0 = new ArrayList();
        this.e0 = new HashMap();
        this.f0 = new LongSparseArray();
        this.r = i;
    }

    public static void B0(ArrayList arrayList, boolean z) {
        int[][] iArr;
        if (z) {
            iArr = i0;
        } else {
            iArr = h0;
        }
        for (int[] iArr2 : iArr) {
            if (iArr2.length == 1) {
                arrayList.add(new d7d(iArr2[0], 0, 45, "c"));
            } else {
                arrayList.add(new d7d(iArr2[0], iArr2[1], iArr2[2], iArr2[3], "c"));
            }
        }
    }

    public final void C0() {
        HashMap hashMap;
        ?? r5;
        long j;
        final String str;
        final long j2;
        Object obj;
        TLRPC.TL_wallPaper tL_wallPaper;
        TLRPC.WallPaper wallPaper;
        int i;
        d7d d7dVar;
        int i2;
        int i3;
        d7d d7dVar2;
        int i4;
        int i5;
        String str2;
        TLRPC.TL_wallPaper tL_wallPaper2;
        Object obj2;
        boolean z = this.r;
        if (z && !z) {
            return;
        }
        oj7.e1();
        d7d d7dVar3 = this.x;
        ArrayList arrayList = this.b0;
        if (d7dVar3 != null) {
            arrayList.remove(d7dVar3);
            this.x = null;
        }
        e7d e7dVar = this.y;
        if (e7dVar != null) {
            arrayList.remove(e7dVar);
            this.y = null;
        }
        d7d d7dVar4 = this.E;
        if (d7dVar4 == null) {
            d7d d7dVar5 = new d7d(-2368069, -9722489, -2762611, -7817084, "d");
            this.E = d7dVar5;
            d7dVar5.h = 0.34f;
        } else {
            arrayList.remove(d7dVar4);
        }
        e7d e7dVar2 = this.F;
        if (e7dVar2 != null) {
            arrayList.remove(e7dVar2);
        }
        int size = arrayList.size();
        int i6 = 0;
        while (true) {
            hashMap = this.Z;
            if (i6 < size) {
                Object obj3 = arrayList.get(i6);
                if (obj3 instanceof d7d) {
                    r5 = (d7d) obj3;
                    String str3 = r5.a;
                    if (str3 != null) {
                        r5.g = (TLRPC.TL_wallPaper) hashMap.get(str3);
                    }
                    if (!"c".equals(r5.a)) {
                        String str4 = r5.a;
                        if (str4 != null && !TextUtils.equals(this.P, str4)) {
                            i6++;
                        }
                    }
                    if (this.Q == r5.b) {
                        int i7 = this.R;
                        if (i7 != r5.c) {
                            continue;
                        } else if (this.S != r5.d) {
                            continue;
                        } else if (this.T != r5.e) {
                            continue;
                        } else if (i7 == 0 || this.U == r5.f) {
                            break;
                        }
                    } else {
                        continue;
                    }
                    i6++;
                } else {
                    if (obj3 instanceof TLRPC.TL_wallPaper) {
                        r5 = (TLRPC.TL_wallPaper) obj3;
                        if (r5.settings != null && TextUtils.equals(this.P, r5.slug) && this.Q == gyb.Y0(r5.settings.background_color) && this.R == gyb.Y0(r5.settings.second_background_color) && this.S == gyb.Y0(r5.settings.third_background_color) && this.T == gyb.Y0(r5.settings.fourth_background_color) && ((this.R == 0 || this.U == bm.t1(r5.settings.rotation, false)) && Math.abs(gyb.S0(r5.settings.intensity / 100.0f) - this.V) <= 0.001f)) {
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
            byb bybVar = gyb.I.j0;
            TLRPC.WallPaperSettings wallPaperSettings = tL_wallPaper3.settings;
            if (wallPaperSettings != null && this.Q == gyb.Y0(wallPaperSettings.background_color) && this.R == gyb.Y0(tL_wallPaper3.settings.second_background_color) && this.S == gyb.Y0(tL_wallPaper3.settings.third_background_color) && this.T == gyb.Y0(tL_wallPaper3.settings.fourth_background_color) && (this.R == 0 || this.S != 0 || this.U == bm.t1(tL_wallPaper3.settings.rotation, false) || Math.abs(gyb.S0(tL_wallPaper3.settings.intensity / 100.0f) - this.V) <= 0.001f)) {
                str2 = this.P;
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
            String str5 = this.P;
            if ((r5 instanceof d7d) && (wallPaper = r5.k) != null) {
                j = wallPaper.id;
            } else {
                j = 0;
            }
            str = str5;
            j2 = j;
            obj = r5;
            tL_wallPaper = null;
        }
        final boolean o = gyb.A0().o();
        try {
            Collections.sort(arrayList, new Comparator() {
                @Override
                public final int compare(java.lang.Object r6, java.lang.Object r7) {
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.x6d.compare(java.lang.Object, java.lang.Object):int");
                }
            });
        } catch (Exception e) {
            cg4.g(e, true);
        }
        if (gyb.e1() && TextUtils.isEmpty(gyb.e0)) {
            e7d e7dVar3 = this.F;
            e7d e7dVar4 = e7dVar3;
            if (e7dVar3 == null) {
                ?? obj4 = new Object();
                obj4.a = "t";
                obj4.b = -2;
                obj4.c = -2;
                this.F = obj4;
                e7dVar4 = obj4;
            }
            arrayList.add(0, e7dVar4);
        } else {
            this.F = null;
        }
        fyb fybVar = gyb.I;
        if (!TextUtils.isEmpty(this.P) && ("d".equals(this.P) || obj != null)) {
            if (obj == null && this.Q != 0 && "c".equals(this.P)) {
                int i8 = this.R;
                if (i8 != 0 && (i4 = this.S) != 0 && (i5 = this.T) != 0) {
                    d7dVar2 = new d7d(this.Q, i8, i4, i5, this.P);
                    this.x = d7dVar2;
                    d7dVar2.f = this.U;
                } else {
                    d7dVar2 = new d7d(this.Q, i8, this.U, this.P);
                    this.x = d7dVar2;
                }
                arrayList.add(0, d7dVar2);
            }
        } else if (!"c".equals(this.P) && (i3 = this.Q) != 0) {
            if (fybVar.j0 != null) {
                d7d d7dVar6 = new d7d(this.P, i3, this.R, this.S, this.T, this.U, this.V, this.W);
                this.x = d7dVar6;
                d7dVar6.g = tL_wallPaper;
                arrayList.add(0, d7dVar6);
            }
        } else {
            int i9 = this.Q;
            if (i9 != 0) {
                int i10 = this.R;
                if (i10 != 0 && (i2 = this.S) != 0) {
                    d7dVar = new d7d(i9, i10, i2, this.T, this.P);
                    this.x = d7dVar;
                    d7dVar.f = this.U;
                } else {
                    d7dVar = new d7d(i9, i10, this.U, this.P);
                    this.x = d7dVar;
                }
                arrayList.add(0, d7dVar);
            } else if (fybVar.j0 != null && !hashMap.containsKey(this.P)) {
                e7d e7dVar5 = new e7d(h6d.e(fybVar.j0.a), h6d.e(fybVar.j0.b), this.P);
                this.y = e7dVar5;
                if (this.F != null) {
                    i = 1;
                } else {
                    i = 0;
                }
                arrayList.add(i, e7dVar5);
            }
        }
        if (!"d".equals(this.P) && !arrayList.isEmpty()) {
            arrayList.add(1, this.E);
        } else {
            arrayList.add(0, this.E);
        }
        I0();
    }

    public final void D0() {
        if (this.simpleActionBar.M()) {
            this.f0.clear();
            this.simpleActionBar.L();
            J0();
        }
        de deVar = new de(3, null, getParentActivity());
        this.M = deVar;
        deVar.j0 = false;
        deVar.show();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.resetWallPapers(), new xv9(this, (byte) 26));
    }

    public final void E0(int i) {
        if (getParentActivity() != null && this.G.getAdapter() != this.I) {
            if (i == this.uploadImageRow) {
                this.N.C();
            } else if (i == this.b) {
                WallpapersListActivity wallpapersListActivity = new WallpapersListActivity(1);
                wallpapersListActivity.d0 = this.d0;
                presentFragment(wallpapersListActivity);
            } else if (i == this.e) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = ki6.M0(2131745745, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = ki6.M0(2131745746, null);
                alertDialog$Builder.j(ki6.M0(2131745757, null), new y6d(this));
                alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                showDialog(deVar);
                TextView textView = (TextView) deVar.d(-1);
                if (textView != null) {
                    izb.X(textView, gyb.k7, null);
                }
            }
        }
    }

    public final void F0(boolean z) {
        long j = 0;
        if (!z) {
            ArrayList arrayList = this.Y;
            int size = arrayList.size();
            long j2 = 0;
            for (int i = 0; i < size; i++) {
                Object obj = arrayList.get(i);
                if (obj instanceof TLRPC.WallPaper) {
                    long j3 = ((TLRPC.WallPaper) obj).id;
                    if (j3 >= 0) {
                        j2 = sy6.r(j2, j3);
                    }
                }
            }
            j = j2;
        }
        TL_account.getWallPapers getwallpapers = new TL_account.getWallPapers();
        getwallpapers.hash = j;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(getwallpapers, new fa1((byte) 13, this, z)), this.classGuid);
    }

    public final void G0(y32 y32Var, Object obj, int i) {
        String str;
        TLRPC.WallPaperSettings wallPaperSettings;
        Object obj2;
        d7d d7dVar = obj;
        boolean z = false;
        if (this.simpleActionBar.M()) {
            if (d7dVar instanceof d7d) {
                obj2 = ((d7d) d7dVar).k;
            } else {
                obj2 = d7dVar;
            }
            if (!(obj2 instanceof TLRPC.WallPaper)) {
                return;
            }
            TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj2;
            long j = wallPaper.id;
            LongSparseArray longSparseArray = this.f0;
            int indexOfKey = longSparseArray.indexOfKey(j);
            long j2 = wallPaper.id;
            if (indexOfKey >= 0) {
                longSparseArray.remove(j2);
            } else {
                longSparseArray.put(j2, d7dVar);
            }
            int size = longSparseArray.size();
            eva evaVar = this.simpleActionBar;
            if (size == 0) {
                evaVar.L();
            } else {
                evaVar.Y(longSparseArray.size(), true);
            }
            this.g0 = false;
            if (longSparseArray.indexOfKey(wallPaper.id) >= 0) {
                z = true;
            }
            y32Var.c(i, z, true);
            return;
        }
        boolean z2 = d7dVar instanceof TLRPC.TL_wallPaper;
        if (z2) {
            str = ((TLRPC.TL_wallPaper) d7dVar).slug;
        } else if (d7dVar instanceof d7d) {
            str = ((d7d) d7dVar).a;
        } else if (d7dVar instanceof e7d) {
            str = ((e7d) d7dVar).a;
        } else {
            str = null;
        }
        if (z2) {
            TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) d7dVar;
            if (tL_wallPaper.pattern) {
                String str2 = tL_wallPaper.slug;
                TLRPC.WallPaperSettings wallPaperSettings2 = tL_wallPaper.settings;
                d7d d7dVar2 = new d7d(str2, wallPaperSettings2.background_color, wallPaperSettings2.second_background_color, wallPaperSettings2.third_background_color, wallPaperSettings2.fourth_background_color, bm.t1(wallPaperSettings2.rotation, false), wallPaperSettings.intensity / 100.0f, tL_wallPaper.settings.motion);
                d7dVar2.g = tL_wallPaper;
                d7dVar2.k = tL_wallPaper;
                d7dVar = d7dVar2;
            }
        }
        lg2 lg2Var = new lg2(d7dVar, null, true, (byte) 4);
        if (this.r) {
            lg2Var.K1 = new y6d(this);
        }
        if (this.P.equals(str)) {
            boolean z3 = this.X;
            boolean z4 = this.W;
            float f = this.V;
            lg2Var.H1 = z3;
            lg2Var.G1 = z4;
            lg2Var.p1 = f;
        }
        lg2Var.W0 = this.d0;
        if (lg2Var.b == 1 || (lg2Var.D1 instanceof d7d)) {
            ((d7d) lg2Var.D1).getClass();
        }
        lg2Var.i1(0L);
        ?? obj3 = new Object();
        obj3.a = true;
        lg2Var.a.a = this.resourceProvider;
        obj3.c = new jxa((byte) 22);
        obj3.e = true;
        showAsSheet(lg2Var, obj3);
    }

    public final boolean H0(y32 y32Var, Object obj, int i) {
        Object obj2;
        boolean z = this.r;
        if (!z && !z) {
            if (obj instanceof d7d) {
                obj2 = ((d7d) obj).k;
            } else {
                obj2 = obj;
            }
            if (!this.simpleActionBar.M() && getParentActivity() != null && (obj2 instanceof TLRPC.WallPaper)) {
                bm.w1(getParentActivity().getCurrentFocus());
                this.f0.put(((TLRPC.WallPaper) obj2).id, obj);
                this.simpleActionBar.Y(1, false);
                this.g0 = false;
                this.simpleActionBar.f0();
                y32Var.c(i, true, true);
                return true;
            }
        }
        return false;
    }

    public final void I0() {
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
        ArrayList arrayList = this.b0;
        if (!arrayList.isEmpty()) {
            int ceil = (int) Math.ceil(arrayList.size() / this.O);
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
        f7d f7dVar = this.H;
        if (f7dVar != null) {
            this.g0 = true;
            f7dVar.f();
        }
    }

    public final void J0() {
        int childCount = this.G.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.G.getChildAt(i);
            if (childAt instanceof f6d) {
                f6d f6dVar = (f6d) childAt;
                for (int i2 = 0; i2 < 5; i2++) {
                    f6dVar.c(i2, false, true);
                }
            }
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(gyb.Y6));
        hashSet.add(Integer.valueOf(gyb.Z6));
        hashSet.add(Integer.valueOf(gyb.g6));
        hashSet.add(Integer.valueOf(gyb.C6));
        hashSet.add(Integer.valueOf(gyb.A6));
        hashSet.add(Integer.valueOf(gyb.v6));
        hashSet.add(Integer.valueOf(gyb.c6));
        hashSet.add(Integer.valueOf(gyb.u8));
        hashSet.add(Integer.valueOf(gyb.X5));
    }

    @Override
    public final View createView(Context context) {
        this.s = new Paint(1);
        Paint paint = new Paint(1);
        this.w = paint;
        paint.setStrokeWidth(bm.M(1.0f));
        this.w.setStyle(Paint.Style.STROKE);
        this.w.setColor(855638016);
        this.N = new mo2(getParentActivity(), this, new z6d(this));
        this.hasOwnBackground = true;
        this.simpleActionBar.setBackButtonImage(2131231246);
        boolean z = this.r;
        if (!z) {
            this.simpleActionBar.setTitle(ki6.M0(2131752203, null));
        } else if (z) {
            this.simpleActionBar.setTitle("Channel Wallpaper");
        } else if (z) {
            this.simpleActionBar.setTitle(ki6.M0(2131745296, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new b7d(this));
        if (!z) {
            lva a = this.simpleActionBar.D().a(0, 2131232512);
            a.N();
            a.E0 = new y20(this, (byte) 25);
            this.K = a;
            a.setSearchFieldHint(ki6.M0(2131745456, null));
            kva A = this.simpleActionBar.A();
            A.c(3, 2131232175, bm.M(54.0f), ki6.M0(2131750541, null));
            A.c(4, 2131232118, bm.M(54.0f), ki6.M0(2131751557, null));
            this.f0.clear();
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        gg9 gg9Var = new gg9(context, null);
        this.G = gg9Var;
        gg9Var.y1();
        gg9 gg9Var2 = this.G;
        int i = gyb.U6;
        izb.h(i, getResourceProvider(), gg9Var2);
        this.G.setHorizontalScrollBarEnabled(false);
        this.G.setVerticalScrollBarEnabled(false);
        this.G.setItemAnimator(null);
        this.G.setLayoutAnimation(null);
        gg9 gg9Var3 = this.G;
        ys ysVar = new ys((byte) 19, 1, false);
        this.J = ysVar;
        gg9Var3.setLayoutManager(ysVar);
        frameLayout.addView(this.G, l3f.e(-1, -1, 51));
        gg9 gg9Var4 = this.G;
        f7d f7dVar = new f7d(this, context);
        this.H = f7dVar;
        gg9Var4.setAdapter(f7dVar);
        this.I = new g7d(this, context);
        izb.H(this.G, gyb.Y7, null);
        this.G.setOnItemClickListener(new w6d(this, (byte) 0));
        this.G.setOnScrollListener(new r8b(this, (byte) 16));
        c64 c64Var = new c64(context, null);
        this.L = c64Var;
        c64Var.setVisibility(8);
        this.L.setShowAtCenter(true);
        izb.h(i, null, this.L);
        this.L.setText(ki6.M0(2131747813, null));
        this.G.setEmptyView(this.L);
        frameLayout.addView(this.L, l3f.c(-1.0f, -1));
        I0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        ArrayList arrayList;
        d7d d7dVar;
        HashMap hashMap;
        TLRPC.WallPaperSettings wallPaperSettings;
        int i3;
        boolean z2;
        TLRPC.WallPaperSettings wallPaperSettings2;
        TLRPC.WallPaperSettings wallPaperSettings3;
        boolean z3 = true;
        if (i == uv7.j4) {
            ArrayList arrayList2 = (ArrayList) objArr[0];
            this.d0.clear();
            HashMap hashMap2 = this.e0;
            hashMap2.clear();
            HashMap hashMap3 = this.Z;
            ArrayList arrayList3 = this.c0;
            boolean z4 = this.r;
            HashMap hashMap4 = this.a0;
            ArrayList arrayList4 = this.b0;
            if (!z4 && !z4) {
                arrayList4.clear();
                arrayList3.clear();
                hashMap4.clear();
                ArrayList arrayList5 = this.Y;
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
                                    this.d0.add(wallPaper);
                                    hashMap2.put(Long.valueOf(wallPaper.document.id), wallPaper);
                                }
                            } else {
                                z = z4;
                            }
                            hashMap3.put(wallPaper.slug, wallPaper);
                            if (z != z3 && ((!(z2 = wallPaper.pattern) || ((wallPaperSettings3 = wallPaper.settings) != null && wallPaperSettings3.background_color != 0)) && ((!z || z2) && (gyb.I.o() || (wallPaperSettings2 = wallPaper.settings) == null || wallPaperSettings2.intensity >= 0)))) {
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
                            d7dVar = new d7d(i5, i6, i3, wallPaperSettings4.fourth_background_color, null);
                            hashMap = hashMap2;
                        } else {
                            arrayList = arrayList2;
                            hashMap = hashMap2;
                            d7dVar = new d7d(i5, i6, wallPaperSettings4.rotation, null);
                        }
                        d7dVar.a = wallPaper.slug;
                        d7dVar.h = wallPaperSettings4.intensity / 100.0f;
                        d7dVar.f = bm.t1(wallPaperSettings4.rotation, false);
                        d7dVar.k = wallPaper;
                        if (wallPaper.id < 0) {
                            String a = d7dVar.a();
                            if (hashMap4.containsKey(a)) {
                                if (arrayList6 == null) {
                                    arrayList6 = new ArrayList();
                                }
                                arrayList6.add(wallPaper);
                            } else {
                                arrayList3.add(d7dVar);
                                hashMap4.put(a, d7dVar);
                            }
                        }
                        if (gyb.I.o() || (wallPaperSettings = wallPaper.settings) == null || wallPaperSettings.intensity >= 0) {
                            arrayList4.add(d7dVar);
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
                    cm7 messagesStorage = getMessagesStorage();
                    messagesStorage.a.b(new el7(messagesStorage, ((TLRPC.WallPaper) arrayList6.get(i7)).id, (byte) 3));
                }
            }
            this.P = gyb.H0();
            C0();
            F0(false);
        } else if (i == uv7.E4) {
            gg9 gg9Var = this.G;
            if (gg9Var != null) {
                gg9Var.m1();
            }
            eva evaVar = this.simpleActionBar;
            if (evaVar != null) {
                evaVar.x(true);
            }
        } else if (i == uv7.k4) {
            getMessagesStorage().o0();
        }
    }

    @Override
    public final gg9 getListViewForSimpleGlass() {
        return this.G;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new kzb(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.U6));
        arrayList.add(new kzb(this.L, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.W6));
        arrayList.add(new kzb(this.L, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.b6));
        arrayList.add(new kzb(this.L, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.X5));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        this.N.w(i, i2, intent);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        gg9 gg9Var = this.G;
        if (gg9Var != null) {
            gg9Var.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 11));
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        int i = uv7.j4;
        boolean z = this.r;
        if (z && !z) {
            B0(this.b0, gyb.I.o());
            if (z && this.d0.isEmpty()) {
                uv7.e().b(this, i);
                getMessagesStorage().o0();
            }
        } else {
            uv7.e().b(this, i);
            uv7.e().b(this, uv7.E4);
            uv7.e().b(this, uv7.k4);
            getMessagesStorage().o0();
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        int i = uv7.j4;
        boolean z = this.r;
        if (z && !z) {
            if (z) {
                uv7.e().n(this, i);
            }
        } else {
            g7d g7dVar = this.I;
            if (g7dVar.s != 0) {
                ConnectionsManager.getInstance(g7dVar.F.currentAccount).cancelRequest(g7dVar.s, true);
                g7dVar.s = 0;
            }
            uv7.e().n(this, i);
            uv7.e().n(this, uv7.E4);
            uv7.e().n(this, uv7.k4);
        }
        this.N.getClass();
        super.onFragmentDestroy();
    }

    @Override
    public final void onResume() {
        String str;
        super.onResume();
        oj7.e1();
        byb bybVar = gyb.I.j0;
        if (bybVar != null) {
            String str2 = bybVar.c;
            this.P = str2;
            if (str2 == null) {
                this.P = "";
            }
            this.Q = bybVar.d;
            this.R = bybVar.e;
            this.S = bybVar.f;
            this.T = bybVar.g;
            this.U = bybVar.h;
            this.V = bybVar.k;
            this.W = bybVar.j;
            this.X = bybVar.i;
        } else {
            if (gyb.e1()) {
                str = "t";
            } else {
                str = "d";
            }
            this.P = str;
            this.Q = 0;
            this.R = 0;
            this.S = 0;
            this.T = 0;
            this.U = 45;
            this.V = 1.0f;
            this.W = false;
            this.X = false;
        }
        C0();
        gg9 gg9Var = this.G;
        if (gg9Var != null) {
            gg9Var.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 11));
        }
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        this.N.b = bundle.getString("path");
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str = (String) this.N.b;
        if (str != null) {
            bundle.putString("path", str);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
