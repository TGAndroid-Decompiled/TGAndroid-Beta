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
import org.telegram.tlgen.TLMethod_account_getWallPapers;
import org.telegram.tlgen.TLMethod_account_resetWallPapers;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public class WallpapersListActivity extends org.telegram.ui.ActionBar.e implements r28 {
    public static final int[][] k0 = {new int[]{-2368069, -9722489, -2762611, -7817084}, new int[]{-7487253, -4599318, -3755537, -1320977}, new int[]{-6832405, -5117462, -3755537, -1067044}, new int[]{-7676942, -7827988, -1859606, -9986835}, new int[]{-5190165, -6311702, -4461867, -5053475}, new int[]{-2430264, -6114049, -1258497, -4594945}, new int[]{-2298990, -7347754, -9985038, -8006011}, new int[]{-1399954, -990074, -876865, -1523602}, new int[]{-15438, -1916673, -6222, -471346}, new int[]{-2891798}, new int[]{-5913125}, new int[]{-9463352}, new int[]{-2956375}, new int[]{-5974898}, new int[]{-8537234}, new int[]{-1647186}, new int[]{-2769263}, new int[]{-3431303}, new int[]{-1326919}, new int[]{-2054243}, new int[]{-3573648}, new int[]{-1328696}, new int[]{-2056777}, new int[]{-2984557}, new int[]{-2440467}, new int[]{-2906649}, new int[]{-4880430}, new int[]{-4013331}, new int[]{-5921305}, new int[]{-8421424}, new int[]{-4005139}, new int[]{-5908761}, new int[]{-8406320}, new int[]{-2702663}, new int[]{-6518654}, new int[]{-16777216}};
    public static final int[][] l0 = {new int[]{-14797481, -15394250, -14924974, -14006975}, new int[]{-14867905, -14870478, -14997181, -15460815}, new int[]{-14666695, -15720408, -14861254, -15260107}, new int[]{-14932175, -15066075, -14208965, -15000799}, new int[]{-12968902, -14411460, -13029826, -15067598}, new int[]{-13885157, -12307670, -14542561, -12899018}, new int[]{-14797481, -15196106, -14924974, -15325638}, new int[]{-15658442, -15449521, -16047308, -12897955}, new int[]{-13809610, -15258855, -13221071, -15715791}, new int[]{-14865092}, new int[]{-15656154}, new int[]{-16051170}, new int[]{-14731745}, new int[]{-15524075}, new int[]{-15853808}, new int[]{-13685209}, new int[]{-14014945}, new int[]{-15132649}, new int[]{-12374480}, new int[]{-13755362}, new int[]{-14740716}, new int[]{-12374468}, new int[]{-13755352}, new int[]{-14740709}, new int[]{-12833213}, new int[]{-14083026}, new int[]{-14872031}, new int[]{-13554109}, new int[]{-14803922}, new int[]{-15461855}, new int[]{-13680833}, new int[]{-14602960}, new int[]{-15458784}, new int[]{-14211804}, new int[]{-15132906}, new int[]{-16777216}};
    public static final int[] m0 = {-16746753, -65536, -30208, -13824, -16718798, -14702165, -9240406, -409915, -9224159, -16777216, -10725281, -1};
    public static final String[] n0 = {"Blue", "Red", "Orange", "Yellow", "Green", "Teal", "Purple", "Pink", "Brown", "Black", "Gray", "White"};
    public static final int[] o0 = {2131753630, 2131745907, 2131747333, 2131742192, 2131749145, 2131743702, 2131746140, 2131746798, 2131752822, 2131753651, 2131749146, 2131742229};
    public qid H;
    public rid I;
    public un9 J;
    public sid K;
    public tid L;
    public au M;
    public c4b N;
    public aa4 O;
    public ef P;
    public pq2 Q;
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
    public qid x;
    public rid y;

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
                arrayList.add(new qid(iArr2[0], 0, 45, "c"));
            } else {
                arrayList.add(new qid(iArr2[0], iArr2[1], iArr2[2], iArr2[3], "c"));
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
        qid qidVar;
        int i2;
        int i3;
        qid qidVar2;
        int i4;
        int i5;
        String str2;
        TLRPC.TL_wallPaper tL_wallPaper2;
        Object obj2;
        boolean z = this.r;
        if (z && !z) {
            return;
        }
        cq7.g1();
        qid qidVar3 = this.x;
        ArrayList arrayList = this.e0;
        if (qidVar3 != null) {
            arrayList.remove(qidVar3);
            this.x = null;
        }
        rid ridVar = this.y;
        if (ridVar != null) {
            arrayList.remove(ridVar);
            this.y = null;
        }
        qid qidVar4 = this.H;
        if (qidVar4 == null) {
            qid qidVar5 = new qid(-2368069, -9722489, -2762611, -7817084, "d");
            this.H = qidVar5;
            qidVar5.h = 0.34f;
        } else {
            arrayList.remove(qidVar4);
        }
        rid ridVar2 = this.I;
        if (ridVar2 != null) {
            arrayList.remove(ridVar2);
        }
        int size = arrayList.size();
        int i6 = 0;
        while (true) {
            hashMap = this.c0;
            if (i6 < size) {
                Object obj3 = arrayList.get(i6);
                if (obj3 instanceof qid) {
                    r5 = (qid) obj3;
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
                        if (r5.settings != null && TextUtils.equals(this.S, r5.slug) && this.T == d7c.a1(r5.settings.background_color) && this.U == d7c.a1(r5.settings.second_background_color) && this.V == d7c.a1(r5.settings.third_background_color) && this.W == d7c.a1(r5.settings.fourth_background_color) && ((this.U == 0 || this.X == cn.u1(r5.settings.rotation, false)) && Math.abs(d7c.U0(r5.settings.intensity / 100.0f) - this.Y) <= 0.001f)) {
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
            y6c y6cVar = d7c.I.m0;
            TLRPC.WallPaperSettings wallPaperSettings = tL_wallPaper3.settings;
            if (wallPaperSettings != null && this.T == d7c.a1(wallPaperSettings.background_color) && this.U == d7c.a1(tL_wallPaper3.settings.second_background_color) && this.V == d7c.a1(tL_wallPaper3.settings.third_background_color) && this.W == d7c.a1(tL_wallPaper3.settings.fourth_background_color) && (this.U == 0 || this.V != 0 || this.X == cn.u1(tL_wallPaper3.settings.rotation, false) || Math.abs(d7c.U0(tL_wallPaper3.settings.intensity / 100.0f) - this.Y) <= 0.001f)) {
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
            if ((r5 instanceof qid) && (wallPaper = r5.k) != null) {
                j = wallPaper.id;
            } else {
                j = 0;
            }
            str = str5;
            j2 = j;
            obj = r5;
            tL_wallPaper = null;
        }
        final boolean o = d7c.B0().o();
        try {
            Collections.sort(arrayList, new Comparator() {
                @Override
                public final int compare(java.lang.Object r6, java.lang.Object r7) {
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.kid.compare(java.lang.Object, java.lang.Object):int");
                }
            });
        } catch (Exception e) {
            rk4.g(e, true);
        }
        if (d7c.f1() && TextUtils.isEmpty(d7c.e0)) {
            rid ridVar3 = this.I;
            rid ridVar4 = ridVar3;
            if (ridVar3 == null) {
                ?? obj4 = new Object();
                obj4.a = "t";
                obj4.b = -2;
                obj4.c = -2;
                this.I = obj4;
                ridVar4 = obj4;
            }
            arrayList.add(0, ridVar4);
        } else {
            this.I = null;
        }
        c7c c7cVar = d7c.I;
        if (!TextUtils.isEmpty(this.S) && ("d".equals(this.S) || obj != null)) {
            if (obj == null && this.T != 0 && "c".equals(this.S)) {
                int i8 = this.U;
                if (i8 != 0 && (i4 = this.V) != 0 && (i5 = this.W) != 0) {
                    qidVar2 = new qid(this.T, i8, i4, i5, this.S);
                    this.x = qidVar2;
                    qidVar2.f = this.X;
                } else {
                    qidVar2 = new qid(this.T, i8, this.X, this.S);
                    this.x = qidVar2;
                }
                arrayList.add(0, qidVar2);
            }
        } else if (!"c".equals(this.S) && (i3 = this.T) != 0) {
            if (c7cVar.m0 != null) {
                qid qidVar6 = new qid(this.S, i3, this.U, this.V, this.W, this.X, this.Y, this.Z);
                this.x = qidVar6;
                qidVar6.g = tL_wallPaper;
                arrayList.add(0, qidVar6);
            }
        } else {
            int i9 = this.T;
            if (i9 != 0) {
                int i10 = this.U;
                if (i10 != 0 && (i2 = this.V) != 0) {
                    qidVar = new qid(i9, i10, i2, this.W, this.S);
                    this.x = qidVar;
                    qidVar.f = this.X;
                } else {
                    qidVar = new qid(i9, i10, this.X, this.S);
                    this.x = qidVar;
                }
                arrayList.add(0, qidVar);
            } else if (c7cVar.m0 != null && !hashMap.containsKey(this.S)) {
                rid ridVar5 = new rid(uhd.e(c7cVar.m0.a), uhd.e(c7cVar.m0.b), this.S);
                this.y = ridVar5;
                if (this.I != null) {
                    i = 1;
                } else {
                    i = 0;
                }
                arrayList.add(i, ridVar5);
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
        ef efVar = new ef(3, null, getParentActivity());
        this.P = efVar;
        efVar.m0 = false;
        efVar.show();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod_account_resetWallPapers(), new aja(this, (byte) 25));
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
                String M0 = uo6.M0(2131745667, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = uo6.M0(2131745668, null);
                alertDialog$Builder.j(uo6.M0(2131745679, null), new lid(this));
                alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                showDialog(efVar);
                TextView textView = (TextView) efVar.d(-1);
                if (textView != null) {
                    f8c.X(textView, d7c.k7, null);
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
                        j2 = i57.s(j2, j3);
                    }
                }
            }
            j = j2;
        }
        TLMethod_account_getWallPapers tLMethod_account_getWallPapers = new TLMethod_account_getWallPapers();
        tLMethod_account_getWallPapers.hash = j;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_account_getWallPapers, new tb1((byte) 13, this, z)), this.classGuid);
    }

    public final void N0(v52 v52Var, Object obj, int i) {
        String str;
        TLRPC.WallPaperSettings wallPaperSettings;
        Object obj2;
        qid qidVar = obj;
        boolean z = false;
        if (this.simpleActionBar.N()) {
            if (qidVar instanceof qid) {
                obj2 = ((qid) qidVar).k;
            } else {
                obj2 = qidVar;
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
                longSparseArray.put(j2, qidVar);
            }
            int size = longSparseArray.size();
            v3b v3bVar = this.simpleActionBar;
            if (size == 0) {
                v3bVar.M();
            } else {
                v3bVar.Z(longSparseArray.size(), true);
            }
            this.j0 = false;
            if (longSparseArray.indexOfKey(wallPaper.id) >= 0) {
                z = true;
            }
            v52Var.c(i, z, true);
            return;
        }
        boolean z2 = qidVar instanceof TLRPC.TL_wallPaper;
        if (z2) {
            str = ((TLRPC.TL_wallPaper) qidVar).slug;
        } else if (qidVar instanceof qid) {
            str = ((qid) qidVar).a;
        } else if (qidVar instanceof rid) {
            str = ((rid) qidVar).a;
        } else {
            str = null;
        }
        if (z2) {
            TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) qidVar;
            if (tL_wallPaper.pattern) {
                String str2 = tL_wallPaper.slug;
                TLRPC.WallPaperSettings wallPaperSettings2 = tL_wallPaper.settings;
                qid qidVar2 = new qid(str2, wallPaperSettings2.background_color, wallPaperSettings2.second_background_color, wallPaperSettings2.third_background_color, wallPaperSettings2.fourth_background_color, cn.u1(wallPaperSettings2.rotation, false), wallPaperSettings.intensity / 100.0f, tL_wallPaper.settings.motion);
                qidVar2.g = tL_wallPaper;
                qidVar2.k = tL_wallPaper;
                qidVar = qidVar2;
            }
        }
        pi2 pi2Var = new pi2(qidVar, null, true, (byte) 4);
        if (this.r) {
            pi2Var.N1 = new lid(this);
        }
        if (this.S.equals(str)) {
            boolean z3 = this.a0;
            boolean z4 = this.Z;
            float f = this.Y;
            pi2Var.K1 = z3;
            pi2Var.J1 = z4;
            pi2Var.s1 = f;
        }
        pi2Var.Z0 = this.g0;
        if (pi2Var.b == 1 || (pi2Var.G1 instanceof qid)) {
            ((qid) pi2Var.G1).getClass();
        }
        pi2Var.p1(0L);
        ?? obj3 = new Object();
        obj3.a = true;
        pi2Var.a.a = this.resourceProvider;
        obj3.c = new ebb((byte) 21);
        obj3.e = true;
        showAsSheet(pi2Var, obj3);
    }

    public final boolean O0(v52 v52Var, Object obj, int i) {
        Object obj2;
        boolean z = this.r;
        if (!z && !z) {
            if (obj instanceof qid) {
                obj2 = ((qid) obj).k;
            } else {
                obj2 = obj;
            }
            if (!this.simpleActionBar.N() && getParentActivity() != null && (obj2 instanceof TLRPC.WallPaper)) {
                cn.x1(getParentActivity().getCurrentFocus());
                this.i0.put(((TLRPC.WallPaper) obj2).id, obj);
                this.simpleActionBar.Z(1, false);
                this.j0 = false;
                this.simpleActionBar.g0();
                v52Var.c(i, true, true);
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
        sid sidVar = this.K;
        if (sidVar != null) {
            this.j0 = true;
            sidVar.f();
        }
    }

    public final void Q0() {
        int childCount = this.J.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.J.getChildAt(i);
            if (childAt instanceof shd) {
                shd shdVar = (shd) childAt;
                for (int i2 = 0; i2 < 5; i2++) {
                    shdVar.c(i2, false, true);
                }
            }
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(d7c.Y6));
        hashSet.add(Integer.valueOf(d7c.Z6));
        hashSet.add(Integer.valueOf(d7c.g6));
        hashSet.add(Integer.valueOf(d7c.C6));
        hashSet.add(Integer.valueOf(d7c.A6));
        hashSet.add(Integer.valueOf(d7c.v6));
        hashSet.add(Integer.valueOf(d7c.c6));
        hashSet.add(Integer.valueOf(d7c.u8));
        hashSet.add(Integer.valueOf(d7c.X5));
    }

    @Override
    public final View createView(Context context) {
        this.s = new Paint(1);
        Paint paint = new Paint(1);
        this.w = paint;
        paint.setStrokeWidth(cn.M(1.0f));
        this.w.setStyle(Paint.Style.STROKE);
        this.w.setColor(855638016);
        this.Q = new pq2(getParentActivity(), this, new mid(this));
        this.hasOwnBackground = true;
        this.simpleActionBar.setBackButtonImage(2131231249);
        boolean z = this.r;
        if (!z) {
            this.simpleActionBar.setTitle(uo6.M0(2131752168, null));
        } else if (z) {
            this.simpleActionBar.setTitle("Channel Wallpaper");
        } else if (z) {
            this.simpleActionBar.setTitle(uo6.M0(2131745218, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new oid(this));
        if (!z) {
            c4b a = this.simpleActionBar.F().a(0, 2131232517);
            a.N();
            a.H0 = new j40(this, (byte) 25);
            this.N = a;
            a.setSearchFieldHint(uo6.M0(2131745378, null));
            b4b C = this.simpleActionBar.C();
            C.c(3, 2131232180, cn.M(54.0f), uo6.M0(2131750505, null));
            C.c(4, 2131232123, cn.M(54.0f), uo6.M0(2131751521, null));
            this.i0.clear();
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        un9 un9Var = new un9(context, null);
        this.J = un9Var;
        un9Var.z1();
        un9 un9Var2 = this.J;
        int i = d7c.U6;
        f8c.h(i, getResourceProvider(), un9Var2);
        this.J.setHorizontalScrollBarEnabled(false);
        this.J.setVerticalScrollBarEnabled(false);
        this.J.setItemAnimator(null);
        this.J.setLayoutAnimation(null);
        un9 un9Var3 = this.J;
        au auVar = new au((byte) 19, 1, false);
        this.M = auVar;
        un9Var3.setLayoutManager(auVar);
        frameLayout.addView(this.J, eff.e(-1, -1, 51));
        un9 un9Var4 = this.J;
        sid sidVar = new sid(this, context);
        this.K = sidVar;
        un9Var4.setAdapter(sidVar);
        this.L = new tid(this, context);
        f8c.H(this.J, d7c.Y7, null);
        this.J.setOnItemClickListener(new xqc(this, (byte) 1));
        this.J.setOnScrollListener(new wbb(this, (byte) 19));
        aa4 aa4Var = new aa4(context, null);
        this.O = aa4Var;
        aa4Var.setVisibility(8);
        this.O.setShowAtCenter(true);
        f8c.h(i, null, this.O);
        this.O.setText(uo6.M0(2131747736, null));
        this.J.setEmptyView(this.O);
        frameLayout.addView(this.O, eff.c(-1.0f, -1));
        P0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        ArrayList arrayList;
        qid qidVar;
        HashMap hashMap;
        TLRPC.WallPaperSettings wallPaperSettings;
        int i3;
        boolean z2;
        TLRPC.WallPaperSettings wallPaperSettings2;
        TLRPC.WallPaperSettings wallPaperSettings3;
        boolean z3 = true;
        if (i == v28.n4) {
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
                            if (z != z3 && ((!(z2 = wallPaper.pattern) || ((wallPaperSettings3 = wallPaper.settings) != null && wallPaperSettings3.background_color != 0)) && ((!z || z2) && (d7c.I.o() || (wallPaperSettings2 = wallPaper.settings) == null || wallPaperSettings2.intensity >= 0)))) {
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
                            qidVar = new qid(i5, i6, i3, wallPaperSettings4.fourth_background_color, null);
                            hashMap = hashMap2;
                        } else {
                            arrayList = arrayList2;
                            hashMap = hashMap2;
                            qidVar = new qid(i5, i6, wallPaperSettings4.rotation, null);
                        }
                        qidVar.a = wallPaper.slug;
                        qidVar.h = wallPaperSettings4.intensity / 100.0f;
                        qidVar.f = cn.u1(wallPaperSettings4.rotation, false);
                        qidVar.k = wallPaper;
                        if (wallPaper.id < 0) {
                            String a = qidVar.a();
                            if (hashMap4.containsKey(a)) {
                                if (arrayList6 == null) {
                                    arrayList6 = new ArrayList();
                                }
                                arrayList6.add(wallPaper);
                            } else {
                                arrayList3.add(qidVar);
                                hashMap4.put(a, qidVar);
                            }
                        }
                        if (d7c.I.o() || (wallPaperSettings = wallPaper.settings) == null || wallPaperSettings.intensity >= 0) {
                            arrayList4.add(qidVar);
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
                    qs7 messagesStorage = getMessagesStorage();
                    messagesStorage.a.b(new tr7(messagesStorage, ((TLRPC.WallPaper) arrayList6.get(i7)).id, (byte) 3));
                }
            }
            this.S = d7c.I0();
            J0();
            M0(false);
        } else if (i == v28.I4) {
            un9 un9Var = this.J;
            if (un9Var != null) {
                un9Var.n1();
            }
            v3b v3bVar = this.simpleActionBar;
            if (v3bVar != null) {
                v3bVar.z(true);
            }
        } else if (i == v28.o4) {
            getMessagesStorage().o0();
        }
    }

    @Override
    public final un9 getListViewForSimpleGlass() {
        return this.J;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new h8c(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.U6));
        arrayList.add(new h8c(this.O, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.W6));
        arrayList.add(new h8c(this.O, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.b6));
        arrayList.add(new h8c(this.O, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.X5));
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
        un9 un9Var = this.J;
        if (un9Var != null) {
            un9Var.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 11));
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        int i = v28.n4;
        boolean z = this.r;
        if (z && !z) {
            I0(this.e0, d7c.I.o());
            if (z && this.g0.isEmpty()) {
                v28.e().b(this, i);
                getMessagesStorage().o0();
            }
        } else {
            v28.e().b(this, i);
            v28.e().b(this, v28.I4);
            v28.e().b(this, v28.o4);
            getMessagesStorage().o0();
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        int i = v28.n4;
        boolean z = this.r;
        if (z && !z) {
            if (z) {
                v28.e().n(this, i);
            }
        } else {
            tid tidVar = this.L;
            if (tidVar.s != 0) {
                ConnectionsManager.getInstance(tidVar.I.currentAccount).cancelRequest(tidVar.s, true);
                tidVar.s = 0;
            }
            v28.e().n(this, i);
            v28.e().n(this, v28.I4);
            v28.e().n(this, v28.o4);
        }
        this.Q.getClass();
        super.onFragmentDestroy();
    }

    @Override
    public final void onResume() {
        String str;
        super.onResume();
        cq7.g1();
        y6c y6cVar = d7c.I.m0;
        if (y6cVar != null) {
            String str2 = y6cVar.c;
            this.S = str2;
            if (str2 == null) {
                this.S = "";
            }
            this.T = y6cVar.d;
            this.U = y6cVar.e;
            this.V = y6cVar.f;
            this.W = y6cVar.g;
            this.X = y6cVar.h;
            this.Y = y6cVar.k;
            this.Z = y6cVar.j;
            this.a0 = y6cVar.i;
        } else {
            if (d7c.f1()) {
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
        un9 un9Var = this.J;
        if (un9Var != null) {
            un9Var.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 11));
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
