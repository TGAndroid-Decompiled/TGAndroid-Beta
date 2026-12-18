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
public class WallpapersListActivity extends org.telegram.ui.ActionBar.e implements r18 {
    public static final int[][] k0 = {new int[]{-2368069, -9722489, -2762611, -7817084}, new int[]{-7487253, -4599318, -3755537, -1320977}, new int[]{-6832405, -5117462, -3755537, -1067044}, new int[]{-7676942, -7827988, -1859606, -9986835}, new int[]{-5190165, -6311702, -4461867, -5053475}, new int[]{-2430264, -6114049, -1258497, -4594945}, new int[]{-2298990, -7347754, -9985038, -8006011}, new int[]{-1399954, -990074, -876865, -1523602}, new int[]{-15438, -1916673, -6222, -471346}, new int[]{-2891798}, new int[]{-5913125}, new int[]{-9463352}, new int[]{-2956375}, new int[]{-5974898}, new int[]{-8537234}, new int[]{-1647186}, new int[]{-2769263}, new int[]{-3431303}, new int[]{-1326919}, new int[]{-2054243}, new int[]{-3573648}, new int[]{-1328696}, new int[]{-2056777}, new int[]{-2984557}, new int[]{-2440467}, new int[]{-2906649}, new int[]{-4880430}, new int[]{-4013331}, new int[]{-5921305}, new int[]{-8421424}, new int[]{-4005139}, new int[]{-5908761}, new int[]{-8406320}, new int[]{-2702663}, new int[]{-6518654}, new int[]{-16777216}};
    public static final int[][] l0 = {new int[]{-14797481, -15394250, -14924974, -14006975}, new int[]{-14867905, -14870478, -14997181, -15460815}, new int[]{-14666695, -15720408, -14861254, -15260107}, new int[]{-14932175, -15066075, -14208965, -15000799}, new int[]{-12968902, -14411460, -13029826, -15067598}, new int[]{-13885157, -12307670, -14542561, -12899018}, new int[]{-14797481, -15196106, -14924974, -15325638}, new int[]{-15658442, -15449521, -16047308, -12897955}, new int[]{-13809610, -15258855, -13221071, -15715791}, new int[]{-14865092}, new int[]{-15656154}, new int[]{-16051170}, new int[]{-14731745}, new int[]{-15524075}, new int[]{-15853808}, new int[]{-13685209}, new int[]{-14014945}, new int[]{-15132649}, new int[]{-12374480}, new int[]{-13755362}, new int[]{-14740716}, new int[]{-12374468}, new int[]{-13755352}, new int[]{-14740709}, new int[]{-12833213}, new int[]{-14083026}, new int[]{-14872031}, new int[]{-13554109}, new int[]{-14803922}, new int[]{-15461855}, new int[]{-13680833}, new int[]{-14602960}, new int[]{-15458784}, new int[]{-14211804}, new int[]{-15132906}, new int[]{-16777216}};
    public static final int[] m0 = {-16746753, -65536, -30208, -13824, -16718798, -14702165, -9240406, -409915, -9224159, -16777216, -10725281, -1};
    public static final String[] n0 = {"Blue", "Red", "Orange", "Yellow", "Green", "Teal", "Purple", "Pink", "Brown", "Black", "Gray", "White"};
    public static final int[] o0 = {2131753662, 2131745949, 2131747374, 2131742265, 2131749188, 2131743773, 2131746182, 2131746840, 2131752854, 2131753683, 2131749189, 2131742302};
    public lhd H;
    public mhd I;
    public bn9 J;
    public nhd K;
    public ohd L;
    public zs M;
    public g3b N;
    public v84 O;
    public ee P;
    public pp2 Q;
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
    public lhd x;
    public mhd y;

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
                arrayList.add(new lhd(iArr2[0], 0, 45, "c"));
            } else {
                arrayList.add(new lhd(iArr2[0], iArr2[1], iArr2[2], iArr2[3], "c"));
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
        lhd lhdVar;
        int i2;
        int i3;
        lhd lhdVar2;
        int i4;
        int i5;
        String str2;
        TLRPC.TL_wallPaper tL_wallPaper2;
        Object obj2;
        boolean z = this.r;
        if (z && !z) {
            return;
        }
        ep7.e1();
        lhd lhdVar3 = this.x;
        ArrayList arrayList = this.e0;
        if (lhdVar3 != null) {
            arrayList.remove(lhdVar3);
            this.x = null;
        }
        mhd mhdVar = this.y;
        if (mhdVar != null) {
            arrayList.remove(mhdVar);
            this.y = null;
        }
        lhd lhdVar4 = this.H;
        if (lhdVar4 == null) {
            lhd lhdVar5 = new lhd(-2368069, -9722489, -2762611, -7817084, "d");
            this.H = lhdVar5;
            lhdVar5.h = 0.34f;
        } else {
            arrayList.remove(lhdVar4);
        }
        mhd mhdVar2 = this.I;
        if (mhdVar2 != null) {
            arrayList.remove(mhdVar2);
        }
        int size = arrayList.size();
        int i6 = 0;
        while (true) {
            hashMap = this.c0;
            if (i6 < size) {
                Object obj3 = arrayList.get(i6);
                if (obj3 instanceof lhd) {
                    r5 = (lhd) obj3;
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
                        if (r5.settings != null && TextUtils.equals(this.S, r5.slug) && this.T == j6c.Y0(r5.settings.background_color) && this.U == j6c.Y0(r5.settings.second_background_color) && this.V == j6c.Y0(r5.settings.third_background_color) && this.W == j6c.Y0(r5.settings.fourth_background_color) && ((this.U == 0 || this.X == cm.t1(r5.settings.rotation, false)) && Math.abs(j6c.S0(r5.settings.intensity / 100.0f) - this.Y) <= 0.001f)) {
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
            e6c e6cVar = j6c.I.m0;
            TLRPC.WallPaperSettings wallPaperSettings = tL_wallPaper3.settings;
            if (wallPaperSettings != null && this.T == j6c.Y0(wallPaperSettings.background_color) && this.U == j6c.Y0(tL_wallPaper3.settings.second_background_color) && this.V == j6c.Y0(tL_wallPaper3.settings.third_background_color) && this.W == j6c.Y0(tL_wallPaper3.settings.fourth_background_color) && (this.U == 0 || this.V != 0 || this.X == cm.t1(tL_wallPaper3.settings.rotation, false) || Math.abs(j6c.S0(tL_wallPaper3.settings.intensity / 100.0f) - this.Y) <= 0.001f)) {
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
            if ((r5 instanceof lhd) && (wallPaper = r5.k) != null) {
                j = wallPaper.id;
            } else {
                j = 0;
            }
            str = str5;
            j2 = j;
            obj = r5;
            tL_wallPaper = null;
        }
        final boolean o = j6c.A0().o();
        try {
            Collections.sort(arrayList, new Comparator() {
                @Override
                public final int compare(java.lang.Object r6, java.lang.Object r7) {
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.fhd.compare(java.lang.Object, java.lang.Object):int");
                }
            });
        } catch (Exception e) {
            pj4.g(e, true);
        }
        if (j6c.e1() && TextUtils.isEmpty(j6c.e0)) {
            mhd mhdVar3 = this.I;
            mhd mhdVar4 = mhdVar3;
            if (mhdVar3 == null) {
                ?? obj4 = new Object();
                obj4.a = "t";
                obj4.b = -2;
                obj4.c = -2;
                this.I = obj4;
                mhdVar4 = obj4;
            }
            arrayList.add(0, mhdVar4);
        } else {
            this.I = null;
        }
        i6c i6cVar = j6c.I;
        if (!TextUtils.isEmpty(this.S) && ("d".equals(this.S) || obj != null)) {
            if (obj == null && this.T != 0 && "c".equals(this.S)) {
                int i8 = this.U;
                if (i8 != 0 && (i4 = this.V) != 0 && (i5 = this.W) != 0) {
                    lhdVar2 = new lhd(this.T, i8, i4, i5, this.S);
                    this.x = lhdVar2;
                    lhdVar2.f = this.X;
                } else {
                    lhdVar2 = new lhd(this.T, i8, this.X, this.S);
                    this.x = lhdVar2;
                }
                arrayList.add(0, lhdVar2);
            }
        } else if (!"c".equals(this.S) && (i3 = this.T) != 0) {
            if (i6cVar.m0 != null) {
                lhd lhdVar6 = new lhd(this.S, i3, this.U, this.V, this.W, this.X, this.Y, this.Z);
                this.x = lhdVar6;
                lhdVar6.g = tL_wallPaper;
                arrayList.add(0, lhdVar6);
            }
        } else {
            int i9 = this.T;
            if (i9 != 0) {
                int i10 = this.U;
                if (i10 != 0 && (i2 = this.V) != 0) {
                    lhdVar = new lhd(i9, i10, i2, this.W, this.S);
                    this.x = lhdVar;
                    lhdVar.f = this.X;
                } else {
                    lhdVar = new lhd(i9, i10, this.X, this.S);
                    this.x = lhdVar;
                }
                arrayList.add(0, lhdVar);
            } else if (i6cVar.m0 != null && !hashMap.containsKey(this.S)) {
                mhd mhdVar5 = new mhd(pgd.e(i6cVar.m0.a), pgd.e(i6cVar.m0.b), this.S);
                this.y = mhdVar5;
                if (this.I != null) {
                    i = 1;
                } else {
                    i = 0;
                }
                arrayList.add(i, mhdVar5);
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
        if (this.simpleActionBar.K()) {
            this.i0.clear();
            this.simpleActionBar.J();
            Q0();
        }
        ee eeVar = new ee(3, null, getParentActivity());
        this.P = eeVar;
        eeVar.m0 = false;
        eeVar.show();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.resetWallPapers(), new u2a(this, (byte) 28));
    }

    public final void L0(int i) {
        if (getParentActivity() != null && this.J.getAdapter() != this.L) {
            if (i == this.uploadImageRow) {
                this.Q.D();
            } else if (i == this.b) {
                WallpapersListActivity wallpapersListActivity = new WallpapersListActivity(1);
                wallpapersListActivity.g0 = this.g0;
                presentFragment(wallpapersListActivity);
            } else if (i == this.e) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = on6.M0(2131745709, null);
                ee eeVar = alertDialog$Builder.a;
                eeVar.V = M0;
                eeVar.X = on6.M0(2131745710, null);
                alertDialog$Builder.j(on6.M0(2131745721, null), new ghd(this));
                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                showDialog(eeVar);
                TextView textView = (TextView) eeVar.d(-1);
                if (textView != null) {
                    m7c.X(textView, j6c.k7, null);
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
                        j2 = l47.r(j2, j3);
                    }
                }
            }
            j = j2;
        }
        TL_account.getWallPapers getwallpapers = new TL_account.getWallPapers();
        getwallpapers.hash = j;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(getwallpapers, new wa1((byte) 13, this, z)), this.classGuid);
    }

    public final void N0(a52 a52Var, Object obj, int i) {
        String str;
        TLRPC.WallPaperSettings wallPaperSettings;
        Object obj2;
        lhd lhdVar = obj;
        boolean z = false;
        if (this.simpleActionBar.K()) {
            if (lhdVar instanceof lhd) {
                obj2 = ((lhd) lhdVar).k;
            } else {
                obj2 = lhdVar;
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
                longSparseArray.put(j2, lhdVar);
            }
            int size = longSparseArray.size();
            z2b z2bVar = this.simpleActionBar;
            if (size == 0) {
                z2bVar.J();
            } else {
                z2bVar.X(longSparseArray.size(), true);
            }
            this.j0 = false;
            if (longSparseArray.indexOfKey(wallPaper.id) >= 0) {
                z = true;
            }
            a52Var.c(i, z, true);
            return;
        }
        boolean z2 = lhdVar instanceof TLRPC.TL_wallPaper;
        if (z2) {
            str = ((TLRPC.TL_wallPaper) lhdVar).slug;
        } else if (lhdVar instanceof lhd) {
            str = ((lhd) lhdVar).a;
        } else if (lhdVar instanceof mhd) {
            str = ((mhd) lhdVar).a;
        } else {
            str = null;
        }
        if (z2) {
            TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) lhdVar;
            if (tL_wallPaper.pattern) {
                String str2 = tL_wallPaper.slug;
                TLRPC.WallPaperSettings wallPaperSettings2 = tL_wallPaper.settings;
                lhd lhdVar2 = new lhd(str2, wallPaperSettings2.background_color, wallPaperSettings2.second_background_color, wallPaperSettings2.third_background_color, wallPaperSettings2.fourth_background_color, cm.t1(wallPaperSettings2.rotation, false), wallPaperSettings.intensity / 100.0f, tL_wallPaper.settings.motion);
                lhdVar2.g = tL_wallPaper;
                lhdVar2.k = tL_wallPaper;
                lhdVar = lhdVar2;
            }
        }
        oh2 oh2Var = new oh2(lhdVar, null, true, (byte) 4);
        if (this.r) {
            oh2Var.N1 = new ghd(this);
        }
        if (this.S.equals(str)) {
            boolean z3 = this.a0;
            boolean z4 = this.Z;
            float f = this.Y;
            oh2Var.K1 = z3;
            oh2Var.J1 = z4;
            oh2Var.s1 = f;
        }
        oh2Var.Z0 = this.g0;
        if (oh2Var.b == 1 || (oh2Var.G1 instanceof lhd)) {
            ((lhd) oh2Var.G1).getClass();
        }
        oh2Var.p1(0L);
        ?? obj3 = new Object();
        obj3.a = true;
        oh2Var.a.a = this.resourceProvider;
        obj3.c = new f5b((byte) 22);
        obj3.e = true;
        showAsSheet(oh2Var, obj3);
    }

    public final boolean O0(a52 a52Var, Object obj, int i) {
        Object obj2;
        boolean z = this.r;
        if (!z && !z) {
            if (obj instanceof lhd) {
                obj2 = ((lhd) obj).k;
            } else {
                obj2 = obj;
            }
            if (!this.simpleActionBar.K() && getParentActivity() != null && (obj2 instanceof TLRPC.WallPaper)) {
                cm.w1(getParentActivity().getCurrentFocus());
                this.i0.put(((TLRPC.WallPaper) obj2).id, obj);
                this.simpleActionBar.X(1, false);
                this.j0 = false;
                this.simpleActionBar.e0();
                a52Var.c(i, true, true);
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
        nhd nhdVar = this.K;
        if (nhdVar != null) {
            this.j0 = true;
            nhdVar.f();
        }
    }

    public final void Q0() {
        int childCount = this.J.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.J.getChildAt(i);
            if (childAt instanceof ngd) {
                ngd ngdVar = (ngd) childAt;
                for (int i2 = 0; i2 < 5; i2++) {
                    ngdVar.c(i2, false, true);
                }
            }
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(j6c.Y6));
        hashSet.add(Integer.valueOf(j6c.Z6));
        hashSet.add(Integer.valueOf(j6c.g6));
        hashSet.add(Integer.valueOf(j6c.C6));
        hashSet.add(Integer.valueOf(j6c.A6));
        hashSet.add(Integer.valueOf(j6c.v6));
        hashSet.add(Integer.valueOf(j6c.c6));
        hashSet.add(Integer.valueOf(j6c.u8));
        hashSet.add(Integer.valueOf(j6c.X5));
    }

    @Override
    public final View createView(Context context) {
        this.s = new Paint(1);
        Paint paint = new Paint(1);
        this.w = paint;
        paint.setStrokeWidth(cm.M(1.0f));
        this.w.setStyle(Paint.Style.STROKE);
        this.w.setColor(855638016);
        this.Q = new pp2(getParentActivity(), this, new hhd(this));
        this.hasOwnBackground = true;
        this.simpleActionBar.setBackButtonImage(2131231248);
        boolean z = this.r;
        if (!z) {
            this.simpleActionBar.setTitle(on6.M0(2131752203, null));
        } else if (z) {
            this.simpleActionBar.setTitle("Channel Wallpaper");
        } else if (z) {
            this.simpleActionBar.setTitle(on6.M0(2131745260, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new jhd(this));
        if (!z) {
            g3b a = this.simpleActionBar.C().a(0, 2131232516);
            a.N();
            a.H0 = new i30(this, (byte) 25);
            this.N = a;
            a.setSearchFieldHint(on6.M0(2131745420, null));
            f3b z2 = this.simpleActionBar.z();
            z2.c(3, 2131232179, cm.M(54.0f), on6.M0(2131750541, null));
            z2.c(4, 2131232122, cm.M(54.0f), on6.M0(2131751557, null));
            this.i0.clear();
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        bn9 bn9Var = new bn9(context, null);
        this.J = bn9Var;
        bn9Var.y1();
        bn9 bn9Var2 = this.J;
        int i = j6c.U6;
        m7c.h(i, getResourceProvider(), bn9Var2);
        this.J.setHorizontalScrollBarEnabled(false);
        this.J.setVerticalScrollBarEnabled(false);
        this.J.setItemAnimator(null);
        this.J.setLayoutAnimation(null);
        bn9 bn9Var3 = this.J;
        zs zsVar = new zs((byte) 19, 1, false);
        this.M = zsVar;
        bn9Var3.setLayoutManager(zsVar);
        frameLayout.addView(this.J, zdf.e(-1, -1, 51));
        bn9 bn9Var4 = this.J;
        nhd nhdVar = new nhd(this, context);
        this.K = nhdVar;
        bn9Var4.setAdapter(nhdVar);
        this.L = new ohd(this, context);
        m7c.H(this.J, j6c.Y7, null);
        this.J.setOnItemClickListener(new ehd(this, (byte) 0));
        this.J.setOnScrollListener(new kgb(this, (byte) 17));
        v84 v84Var = new v84(context, null);
        this.O = v84Var;
        v84Var.setVisibility(8);
        this.O.setShowAtCenter(true);
        m7c.h(i, null, this.O);
        this.O.setText(on6.M0(2131747777, null));
        this.J.setEmptyView(this.O);
        frameLayout.addView(this.O, zdf.c(-1.0f, -1));
        P0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        ArrayList arrayList;
        lhd lhdVar;
        HashMap hashMap;
        TLRPC.WallPaperSettings wallPaperSettings;
        int i3;
        boolean z2;
        TLRPC.WallPaperSettings wallPaperSettings2;
        TLRPC.WallPaperSettings wallPaperSettings3;
        boolean z3 = true;
        if (i == v18.j4) {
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
                            if (z != z3 && ((!(z2 = wallPaper.pattern) || ((wallPaperSettings3 = wallPaper.settings) != null && wallPaperSettings3.background_color != 0)) && ((!z || z2) && (j6c.I.o() || (wallPaperSettings2 = wallPaper.settings) == null || wallPaperSettings2.intensity >= 0)))) {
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
                            lhdVar = new lhd(i5, i6, i3, wallPaperSettings4.fourth_background_color, null);
                            hashMap = hashMap2;
                        } else {
                            arrayList = arrayList2;
                            hashMap = hashMap2;
                            lhdVar = new lhd(i5, i6, wallPaperSettings4.rotation, null);
                        }
                        lhdVar.a = wallPaper.slug;
                        lhdVar.h = wallPaperSettings4.intensity / 100.0f;
                        lhdVar.f = cm.t1(wallPaperSettings4.rotation, false);
                        lhdVar.k = wallPaper;
                        if (wallPaper.id < 0) {
                            String a = lhdVar.a();
                            if (hashMap4.containsKey(a)) {
                                if (arrayList6 == null) {
                                    arrayList6 = new ArrayList();
                                }
                                arrayList6.add(wallPaper);
                            } else {
                                arrayList3.add(lhdVar);
                                hashMap4.put(a, lhdVar);
                            }
                        }
                        if (j6c.I.o() || (wallPaperSettings = wallPaper.settings) == null || wallPaperSettings.intensity >= 0) {
                            arrayList4.add(lhdVar);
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
                    sr7 messagesStorage = getMessagesStorage();
                    messagesStorage.a.b(new vq7(messagesStorage, ((TLRPC.WallPaper) arrayList6.get(i7)).id, (byte) 3));
                }
            }
            this.S = j6c.H0();
            J0();
            M0(false);
        } else if (i == v18.E4) {
            bn9 bn9Var = this.J;
            if (bn9Var != null) {
                bn9Var.m1();
            }
            z2b z2bVar = this.simpleActionBar;
            if (z2bVar != null) {
                z2bVar.w(true);
            }
        } else if (i == v18.k4) {
            getMessagesStorage().o0();
        }
    }

    @Override
    public final bn9 getListViewForSimpleGlass() {
        return this.J;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new o7c(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.U6));
        arrayList.add(new o7c(this.O, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.W6));
        arrayList.add(new o7c(this.O, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.b6));
        arrayList.add(new o7c(this.O, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.X5));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        this.Q.v(i, i2, intent);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        bn9 bn9Var = this.J;
        if (bn9Var != null) {
            bn9Var.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 11));
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        int i = v18.j4;
        boolean z = this.r;
        if (z && !z) {
            I0(this.e0, j6c.I.o());
            if (z && this.g0.isEmpty()) {
                v18.e().b(this, i);
                getMessagesStorage().o0();
            }
        } else {
            v18.e().b(this, i);
            v18.e().b(this, v18.E4);
            v18.e().b(this, v18.k4);
            getMessagesStorage().o0();
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        int i = v18.j4;
        boolean z = this.r;
        if (z && !z) {
            if (z) {
                v18.e().n(this, i);
            }
        } else {
            ohd ohdVar = this.L;
            if (ohdVar.s != 0) {
                ConnectionsManager.getInstance(ohdVar.I.currentAccount).cancelRequest(ohdVar.s, true);
                ohdVar.s = 0;
            }
            v18.e().n(this, i);
            v18.e().n(this, v18.E4);
            v18.e().n(this, v18.k4);
        }
        this.Q.getClass();
        super.onFragmentDestroy();
    }

    @Override
    public final void onResume() {
        String str;
        super.onResume();
        ep7.e1();
        e6c e6cVar = j6c.I.m0;
        if (e6cVar != null) {
            String str2 = e6cVar.c;
            this.S = str2;
            if (str2 == null) {
                this.S = "";
            }
            this.T = e6cVar.d;
            this.U = e6cVar.e;
            this.V = e6cVar.f;
            this.W = e6cVar.g;
            this.X = e6cVar.h;
            this.Y = e6cVar.k;
            this.Z = e6cVar.j;
            this.a0 = e6cVar.i;
        } else {
            if (j6c.e1()) {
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
        bn9 bn9Var = this.J;
        if (bn9Var != null) {
            bn9Var.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 11));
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
