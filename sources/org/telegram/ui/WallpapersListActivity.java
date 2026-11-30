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
public class WallpapersListActivity extends org.telegram.ui.ActionBar.e implements ap7 {
    public static final int[][] h0 = {new int[]{-2368069, -9722489, -2762611, -7817084}, new int[]{-7487253, -4599318, -3755537, -1320977}, new int[]{-6832405, -5117462, -3755537, -1067044}, new int[]{-7676942, -7827988, -1859606, -9986835}, new int[]{-5190165, -6311702, -4461867, -5053475}, new int[]{-2430264, -6114049, -1258497, -4594945}, new int[]{-2298990, -7347754, -9985038, -8006011}, new int[]{-1399954, -990074, -876865, -1523602}, new int[]{-15438, -1916673, -6222, -471346}, new int[]{-2891798}, new int[]{-5913125}, new int[]{-9463352}, new int[]{-2956375}, new int[]{-5974898}, new int[]{-8537234}, new int[]{-1647186}, new int[]{-2769263}, new int[]{-3431303}, new int[]{-1326919}, new int[]{-2054243}, new int[]{-3573648}, new int[]{-1328696}, new int[]{-2056777}, new int[]{-2984557}, new int[]{-2440467}, new int[]{-2906649}, new int[]{-4880430}, new int[]{-4013331}, new int[]{-5921305}, new int[]{-8421424}, new int[]{-4005139}, new int[]{-5908761}, new int[]{-8406320}, new int[]{-2702663}, new int[]{-6518654}, new int[]{-16777216}};
    public static final int[][] i0 = {new int[]{-14797481, -15394250, -14924974, -14006975}, new int[]{-14867905, -14870478, -14997181, -15460815}, new int[]{-14666695, -15720408, -14861254, -15260107}, new int[]{-14932175, -15066075, -14208965, -15000799}, new int[]{-12968902, -14411460, -13029826, -15067598}, new int[]{-13885157, -12307670, -14542561, -12899018}, new int[]{-14797481, -15196106, -14924974, -15325638}, new int[]{-15658442, -15449521, -16047308, -12897955}, new int[]{-13809610, -15258855, -13221071, -15715791}, new int[]{-14865092}, new int[]{-15656154}, new int[]{-16051170}, new int[]{-14731745}, new int[]{-15524075}, new int[]{-15853808}, new int[]{-13685209}, new int[]{-14014945}, new int[]{-15132649}, new int[]{-12374480}, new int[]{-13755362}, new int[]{-14740716}, new int[]{-12374468}, new int[]{-13755352}, new int[]{-14740709}, new int[]{-12833213}, new int[]{-14083026}, new int[]{-14872031}, new int[]{-13554109}, new int[]{-14803922}, new int[]{-15461855}, new int[]{-13680833}, new int[]{-14602960}, new int[]{-15458784}, new int[]{-14211804}, new int[]{-15132906}, new int[]{-16777216}};
    public static final int[] j0 = {-16746753, -65536, -30208, -13824, -16718798, -14702165, -9240406, -409915, -9224159, -16777216, -10725281, -1};
    public static final String[] k0 = {"Blue", "Red", "Orange", "Yellow", "Green", "Teal", "Purple", "Pink", "Brown", "Black", "Gray", "White"};
    public static final int[] l0 = {2131753661, 2131746062, 2131747487, 2131742469, 2131749249, 2131743898, 2131746295, 2131746953, 2131752852, 2131753682, 2131749250, 2131742506};
    public uyc E;
    public vyc F;
    public l99 G;
    public wyc H;
    public yyc I;
    public zr J;
    public doa K;
    public k34 L;
    public hd M;
    public jm2 N;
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
    public uyc x;
    public vyc y;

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

    public static void z0(ArrayList arrayList, boolean z) {
        int[][] iArr;
        if (z) {
            iArr = i0;
        } else {
            iArr = h0;
        }
        for (int[] iArr2 : iArr) {
            if (iArr2.length == 1) {
                arrayList.add(new uyc(iArr2[0], 0, 45, "c"));
            } else {
                arrayList.add(new uyc(iArr2[0], iArr2[1], iArr2[2], iArr2[3], "c"));
            }
        }
    }

    public final void A0() {
        HashMap hashMap;
        ?? r5;
        long j;
        final String str;
        final long j2;
        Object obj;
        TLRPC.TL_wallPaper tL_wallPaper;
        TLRPC.WallPaper wallPaper;
        int i;
        uyc uycVar;
        int i2;
        int i3;
        uyc uycVar2;
        int i4;
        int i5;
        String str2;
        TLRPC.TL_wallPaper tL_wallPaper2;
        Object obj2;
        boolean z = this.r;
        if (z && !z) {
            return;
        }
        ce7.e1();
        uyc uycVar3 = this.x;
        ArrayList arrayList = this.b0;
        if (uycVar3 != null) {
            arrayList.remove(uycVar3);
            this.x = null;
        }
        vyc vycVar = this.y;
        if (vycVar != null) {
            arrayList.remove(vycVar);
            this.y = null;
        }
        uyc uycVar4 = this.E;
        if (uycVar4 == null) {
            uyc uycVar5 = new uyc(-2368069, -9722489, -2762611, -7817084, "d");
            this.E = uycVar5;
            uycVar5.h = 0.34f;
        } else {
            arrayList.remove(uycVar4);
        }
        vyc vycVar2 = this.F;
        if (vycVar2 != null) {
            arrayList.remove(vycVar2);
        }
        int size = arrayList.size();
        int i6 = 0;
        while (true) {
            hashMap = this.Z;
            if (i6 < size) {
                Object obj3 = arrayList.get(i6);
                if (obj3 instanceof uyc) {
                    r5 = (uyc) obj3;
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
                        if (r5.settings != null && TextUtils.equals(this.P, r5.slug) && this.Q == pqb.Y0(r5.settings.background_color) && this.R == pqb.Y0(r5.settings.second_background_color) && this.S == pqb.Y0(r5.settings.third_background_color) && this.T == pqb.Y0(r5.settings.fourth_background_color) && ((this.R == 0 || this.U == gl.r1(r5.settings.rotation, false)) && Math.abs(pqb.S0(r5.settings.intensity / 100.0f) - this.V) <= 0.001f)) {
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
            jqb jqbVar = pqb.I.j0;
            TLRPC.WallPaperSettings wallPaperSettings = tL_wallPaper3.settings;
            if (wallPaperSettings != null && this.Q == pqb.Y0(wallPaperSettings.background_color) && this.R == pqb.Y0(tL_wallPaper3.settings.second_background_color) && this.S == pqb.Y0(tL_wallPaper3.settings.third_background_color) && this.T == pqb.Y0(tL_wallPaper3.settings.fourth_background_color) && (this.R == 0 || this.S != 0 || this.U == gl.r1(tL_wallPaper3.settings.rotation, false) || Math.abs(pqb.S0(tL_wallPaper3.settings.intensity / 100.0f) - this.V) <= 0.001f)) {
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
            if ((r5 instanceof uyc) && (wallPaper = r5.k) != null) {
                j = wallPaper.id;
            } else {
                j = 0;
            }
            str = str5;
            j2 = j;
            obj = r5;
            tL_wallPaper = null;
        }
        final boolean o = pqb.B0().o();
        try {
            Collections.sort(arrayList, new Comparator() {
                @Override
                public final int compare(java.lang.Object r6, java.lang.Object r7) {
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.myc.compare(java.lang.Object, java.lang.Object):int");
                }
            });
        } catch (Exception e) {
            yc4.g(e, true);
        }
        if (pqb.e1() && TextUtils.isEmpty(pqb.g0)) {
            vyc vycVar3 = this.F;
            vyc vycVar4 = vycVar3;
            if (vycVar3 == null) {
                ?? obj4 = new Object();
                obj4.a = "t";
                obj4.b = -2;
                obj4.c = -2;
                this.F = obj4;
                vycVar4 = obj4;
            }
            arrayList.add(0, vycVar4);
        } else {
            this.F = null;
        }
        oqb oqbVar = pqb.I;
        if (!TextUtils.isEmpty(this.P) && ("d".equals(this.P) || obj != null)) {
            if (obj == null && this.Q != 0 && "c".equals(this.P)) {
                int i8 = this.R;
                if (i8 != 0 && (i4 = this.S) != 0 && (i5 = this.T) != 0) {
                    uycVar2 = new uyc(this.Q, i8, i4, i5, this.P);
                    this.x = uycVar2;
                    uycVar2.f = this.U;
                } else {
                    uycVar2 = new uyc(this.Q, i8, this.U, this.P);
                    this.x = uycVar2;
                }
                arrayList.add(0, uycVar2);
            }
        } else if (!"c".equals(this.P) && (i3 = this.Q) != 0) {
            if (oqbVar.j0 != null) {
                uyc uycVar6 = new uyc(this.P, i3, this.R, this.S, this.T, this.U, this.V, this.W);
                this.x = uycVar6;
                uycVar6.g = tL_wallPaper;
                arrayList.add(0, uycVar6);
            }
        } else {
            int i9 = this.Q;
            if (i9 != 0) {
                int i10 = this.R;
                if (i10 != 0 && (i2 = this.S) != 0) {
                    uycVar = new uyc(i9, i10, i2, this.T, this.P);
                    this.x = uycVar;
                    uycVar.f = this.U;
                } else {
                    uycVar = new uyc(i9, i10, this.U, this.P);
                    this.x = uycVar;
                }
                arrayList.add(0, uycVar);
            } else if (oqbVar.j0 != null && !hashMap.containsKey(this.P)) {
                vyc vycVar5 = new vyc(byc.e(oqbVar.j0.a), byc.e(oqbVar.j0.b), this.P);
                this.y = vycVar5;
                if (this.F != null) {
                    i = 1;
                } else {
                    i = 0;
                }
                arrayList.add(i, vycVar5);
            }
        }
        if (!"d".equals(this.P) && !arrayList.isEmpty()) {
            arrayList.add(1, this.E);
        } else {
            arrayList.add(0, this.E);
        }
        G0();
    }

    public final void B0() {
        if (this.simpleActionBar.z()) {
            this.f0.clear();
            this.simpleActionBar.y();
            H0();
        }
        hd hdVar = new hd(3, null, getParentActivity());
        this.M = hdVar;
        hdVar.j0 = false;
        hdVar.show();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.resetWallPapers(), new is9(this, (byte) 25));
    }

    public final void C0(int i) {
        if (getParentActivity() != null && this.G.getAdapter() != this.I) {
            if (i == this.uploadImageRow) {
                this.N.C();
            } else if (i == this.b) {
                WallpapersListActivity wallpapersListActivity = new WallpapersListActivity(1);
                wallpapersListActivity.d0 = this.d0;
                presentFragment(wallpapersListActivity);
            } else if (i == this.e) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = sc6.M0(2131745825, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = sc6.M0(2131745826, null);
                alertDialog$Builder.j(sc6.M0(2131745837, null), new oyc(this));
                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                showDialog(hdVar);
                TextView textView = (TextView) hdVar.c(-1);
                if (textView != null) {
                    nrb.X(textView, pqb.q7, null);
                }
            }
        }
    }

    public final void D0(boolean z) {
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
                        j2 = ot6.r(j2, j3);
                    }
                }
            }
            j = j2;
        }
        TL_account.getWallPapers getwallpapers = new TL_account.getWallPapers();
        getwallpapers.hash = j;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(getwallpapers, new s81((byte) 13, this, z)), this.classGuid);
    }

    public final void E0(q22 q22Var, Object obj, int i) {
        String str;
        TLRPC.WallPaperSettings wallPaperSettings;
        Object obj2;
        uyc uycVar = obj;
        boolean z = false;
        if (this.simpleActionBar.z()) {
            if (uycVar instanceof uyc) {
                obj2 = ((uyc) uycVar).k;
            } else {
                obj2 = uycVar;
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
                longSparseArray.put(j2, uycVar);
            }
            int size = longSparseArray.size();
            vna vnaVar = this.simpleActionBar;
            if (size == 0) {
                vnaVar.y();
            } else {
                vnaVar.H(longSparseArray.size(), true);
            }
            this.g0 = false;
            if (longSparseArray.indexOfKey(wallPaper.id) >= 0) {
                z = true;
            }
            q22Var.c(i, z, true);
            return;
        }
        boolean z2 = uycVar instanceof TLRPC.TL_wallPaper;
        if (z2) {
            str = ((TLRPC.TL_wallPaper) uycVar).slug;
        } else if (uycVar instanceof uyc) {
            str = ((uyc) uycVar).a;
        } else if (uycVar instanceof vyc) {
            str = ((vyc) uycVar).a;
        } else {
            str = null;
        }
        if (z2) {
            TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) uycVar;
            if (tL_wallPaper.pattern) {
                String str2 = tL_wallPaper.slug;
                TLRPC.WallPaperSettings wallPaperSettings2 = tL_wallPaper.settings;
                uyc uycVar2 = new uyc(str2, wallPaperSettings2.background_color, wallPaperSettings2.second_background_color, wallPaperSettings2.third_background_color, wallPaperSettings2.fourth_background_color, gl.r1(wallPaperSettings2.rotation, false), wallPaperSettings.intensity / 100.0f, tL_wallPaper.settings.motion);
                uycVar2.g = tL_wallPaper;
                uycVar2.k = tL_wallPaper;
                uycVar = uycVar2;
            }
        }
        ne2 ne2Var = new ne2(uycVar, null, true, (byte) 4);
        if (this.r) {
            ne2Var.K1 = new oyc(this);
        }
        if (this.P.equals(str)) {
            boolean z3 = this.X;
            boolean z4 = this.W;
            float f = this.V;
            ne2Var.H1 = z3;
            ne2Var.G1 = z4;
            ne2Var.p1 = f;
        }
        ne2Var.W0 = this.d0;
        if (ne2Var.b == 1 || (ne2Var.D1 instanceof uyc)) {
            ((uyc) ne2Var.D1).getClass();
        }
        ne2Var.g1(0L);
        ?? obj3 = new Object();
        obj3.a = true;
        ne2Var.a.a = this.resourceProvider;
        obj3.c = new bva((byte) 19);
        obj3.e = true;
        showAsSheet(ne2Var, obj3);
    }

    public final boolean F0(q22 q22Var, Object obj, int i) {
        Object obj2;
        boolean z = this.r;
        if (!z && !z) {
            if (obj instanceof uyc) {
                obj2 = ((uyc) obj).k;
            } else {
                obj2 = obj;
            }
            if (!this.simpleActionBar.z() && getParentActivity() != null && (obj2 instanceof TLRPC.WallPaper)) {
                gl.u1(getParentActivity().getCurrentFocus());
                this.f0.put(((TLRPC.WallPaper) obj2).id, obj);
                this.simpleActionBar.H(1, false);
                this.g0 = false;
                this.simpleActionBar.L();
                q22Var.c(i, true, true);
                return true;
            }
        }
        return false;
    }

    public final void G0() {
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
        wyc wycVar = this.H;
        if (wycVar != null) {
            this.g0 = true;
            wycVar.f();
        }
    }

    public final void H0() {
        int childCount = this.G.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.G.getChildAt(i);
            if (childAt instanceof zxc) {
                zxc zxcVar = (zxc) childAt;
                for (int i2 = 0; i2 < 5; i2++) {
                    zxcVar.c(i2, false, true);
                }
            }
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(pqb.e7));
        hashSet.add(Integer.valueOf(pqb.f7));
        hashSet.add(Integer.valueOf(pqb.m6));
        hashSet.add(Integer.valueOf(pqb.I6));
        hashSet.add(Integer.valueOf(pqb.G6));
        hashSet.add(Integer.valueOf(pqb.B6));
        hashSet.add(Integer.valueOf(pqb.i6));
        hashSet.add(Integer.valueOf(pqb.A8));
        hashSet.add(Integer.valueOf(pqb.d6));
    }

    @Override
    public final View createView(Context context) {
        this.s = new Paint(1);
        Paint paint = new Paint(1);
        this.w = paint;
        paint.setStrokeWidth(gl.M(1.0f));
        this.w.setStyle(Paint.Style.STROKE);
        this.w.setColor(855638016);
        this.N = new jm2(getParentActivity(), this, new pyc(this));
        this.hasOwnBackground = true;
        this.simpleActionBar.setBackButtonImage(2131231246);
        boolean z = this.r;
        if (!z) {
            this.simpleActionBar.setTitle(sc6.M0(2131752201, null));
        } else if (z) {
            this.simpleActionBar.setTitle("Channel Wallpaper");
        } else if (z) {
            this.simpleActionBar.setTitle(sc6.M0(2131745382, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new syc(this));
        if (!z) {
            doa a = this.simpleActionBar.v().a(0, 2131232505);
            a.N();
            a.C0 = new q10(this, (byte) 25);
            this.K = a;
            a.setSearchFieldHint(sc6.M0(2131745536, null));
            coa r = this.simpleActionBar.r();
            r.c(3, 2131232173, gl.M(54.0f), sc6.M0(2131750539, null));
            r.c(4, 2131232116, gl.M(54.0f), sc6.M0(2131751555, null));
            this.f0.clear();
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        l99 l99Var = new l99(context, null);
        this.G = l99Var;
        l99Var.u1();
        l99 l99Var2 = this.G;
        int i = pqb.a7;
        nrb.h(i, getResourceProvider(), l99Var2);
        this.G.setHorizontalScrollBarEnabled(false);
        this.G.setVerticalScrollBarEnabled(false);
        this.G.setItemAnimator(null);
        this.G.setLayoutAnimation(null);
        l99 l99Var3 = this.G;
        zr zrVar = new zr((byte) 19, 1, false);
        this.J = zrVar;
        l99Var3.setLayoutManager(zrVar);
        frameLayout.addView(this.G, que.e(-1, -1, 51));
        l99 l99Var4 = this.G;
        wyc wycVar = new wyc(this, context);
        this.H = wycVar;
        l99Var4.setAdapter(wycVar);
        this.I = new yyc(this, context);
        nrb.H(this.G, pqb.e8, null);
        this.G.setOnItemClickListener(new b69(this, (byte) 29));
        this.G.setOnScrollListener(new v6b(this, (byte) 13));
        k34 k34Var = new k34(context, null);
        this.L = k34Var;
        k34Var.setVisibility(8);
        this.L.setShowAtCenter(true);
        nrb.h(i, null, this.L);
        this.L.setText(sc6.M0(2131747890, null));
        this.G.setEmptyView(this.L);
        frameLayout.addView(this.L, que.c(-1.0f, -1));
        G0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        ArrayList arrayList;
        uyc uycVar;
        HashMap hashMap;
        TLRPC.WallPaperSettings wallPaperSettings;
        int i3;
        boolean z2;
        TLRPC.WallPaperSettings wallPaperSettings2;
        TLRPC.WallPaperSettings wallPaperSettings3;
        boolean z3 = true;
        if (i == ep7.h4) {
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
                            if (z != z3 && ((!(z2 = wallPaper.pattern) || ((wallPaperSettings3 = wallPaper.settings) != null && wallPaperSettings3.background_color != 0)) && ((!z || z2) && (pqb.I.o() || (wallPaperSettings2 = wallPaper.settings) == null || wallPaperSettings2.intensity >= 0)))) {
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
                            uycVar = new uyc(i5, i6, i3, wallPaperSettings4.fourth_background_color, null);
                            hashMap = hashMap2;
                        } else {
                            arrayList = arrayList2;
                            hashMap = hashMap2;
                            uycVar = new uyc(i5, i6, wallPaperSettings4.rotation, null);
                        }
                        uycVar.a = wallPaper.slug;
                        uycVar.h = wallPaperSettings4.intensity / 100.0f;
                        uycVar.f = gl.r1(wallPaperSettings4.rotation, false);
                        uycVar.k = wallPaper;
                        if (wallPaper.id < 0) {
                            String a = uycVar.a();
                            if (hashMap4.containsKey(a)) {
                                if (arrayList6 == null) {
                                    arrayList6 = new ArrayList();
                                }
                                arrayList6.add(wallPaper);
                            } else {
                                arrayList3.add(uycVar);
                                hashMap4.put(a, uycVar);
                            }
                        }
                        if (pqb.I.o() || (wallPaperSettings = wallPaper.settings) == null || wallPaperSettings.intensity >= 0) {
                            arrayList4.add(uycVar);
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
                    rg7 messagesStorage = getMessagesStorage();
                    messagesStorage.a.c(new tf7(messagesStorage, ((TLRPC.WallPaper) arrayList6.get(i7)).id, (byte) 3));
                }
            }
            this.P = pqb.I0();
            A0();
            D0(false);
        } else if (i == ep7.C4) {
            l99 l99Var = this.G;
            if (l99Var != null) {
                l99Var.k1();
            }
            vna vnaVar = this.simpleActionBar;
            if (vnaVar != null) {
                vnaVar.o(true);
            }
        } else if (i == ep7.i4) {
            getMessagesStorage().o0();
        }
    }

    @Override
    public final l99 getListViewForSimpleGlass() {
        return this.G;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new prb(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.a7));
        arrayList.add(new prb(this.L, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.c7));
        arrayList.add(new prb(this.L, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.h6));
        arrayList.add(new prb(this.L, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.d6));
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
        l99 l99Var = this.G;
        if (l99Var != null) {
            l99Var.getViewTreeObserver().addOnPreDrawListener(new fb(this, (byte) 12));
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        int i = ep7.h4;
        boolean z = this.r;
        if (z && !z) {
            z0(this.b0, pqb.I.o());
            if (z && this.d0.isEmpty()) {
                ep7.e().b(this, i);
                getMessagesStorage().o0();
            }
        } else {
            ep7.e().b(this, i);
            ep7.e().b(this, ep7.C4);
            ep7.e().b(this, ep7.i4);
            getMessagesStorage().o0();
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        int i = ep7.h4;
        boolean z = this.r;
        if (z && !z) {
            if (z) {
                ep7.e().n(this, i);
            }
        } else {
            yyc yycVar = this.I;
            if (yycVar.s != 0) {
                ConnectionsManager.getInstance(yycVar.F.currentAccount).cancelRequest(yycVar.s, true);
                yycVar.s = 0;
            }
            ep7.e().n(this, i);
            ep7.e().n(this, ep7.C4);
            ep7.e().n(this, ep7.i4);
        }
        this.N.getClass();
        super.onFragmentDestroy();
    }

    @Override
    public final void onResume() {
        String str;
        super.onResume();
        ce7.e1();
        jqb jqbVar = pqb.I.j0;
        if (jqbVar != null) {
            String str2 = jqbVar.c;
            this.P = str2;
            if (str2 == null) {
                this.P = "";
            }
            this.Q = jqbVar.d;
            this.R = jqbVar.e;
            this.S = jqbVar.f;
            this.T = jqbVar.g;
            this.U = jqbVar.h;
            this.V = jqbVar.k;
            this.W = jqbVar.j;
            this.X = jqbVar.i;
        } else {
            if (pqb.e1()) {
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
        A0();
        l99 l99Var = this.G;
        if (l99Var != null) {
            l99Var.getViewTreeObserver().addOnPreDrawListener(new fb(this, (byte) 12));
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
