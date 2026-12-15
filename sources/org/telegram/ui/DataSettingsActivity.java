package org.telegram.ui;

import android.app.Dialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.ActionBarLayout;
public class DataSettingsActivity extends org.telegram.ui.ActionBar.e {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public final int J;
    public final int K;
    public final int L;
    public final int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public boolean V;
    public boolean W;
    public boolean X;
    public long Y;
    public t82 a;
    public cv b;
    public ArrayList c;
    private int clearDraftsRow;
    public int d;
    public int e;
    public int f;
    public int h;
    public int n;
    private int proxyRow;
    public int r;
    private int resetDownloadRow;
    public boolean s;
    private int saveToGalleryChannelsRow;
    private int saveToGalleryGroupsRow;
    private int saveToGalleryPeerRow;
    private int useLessDataForCallsRow;
    public int w;
    public int x;
    public int y;

    public DataSettingsActivity() {
        super(null);
        this.resetDownloadRow = -1;
        this.J = -1;
        this.K = -1;
        this.L = -1;
        this.M = -1;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(vxb.v6));
        hashSet.add(Integer.valueOf(vxb.t6));
        hashSet.add(Integer.valueOf(vxb.A6));
        hashSet.add(Integer.valueOf(vxb.F6));
        hashSet.add(Integer.valueOf(vxb.C6));
        hashSet.add(Integer.valueOf(vxb.X6));
        hashSet.add(Integer.valueOf(vxb.c6));
        hashSet.add(Integer.valueOf(vxb.n8));
        hashSet.add(Integer.valueOf(vxb.u8));
        hashSet.add(Integer.valueOf(vxb.p8));
        hashSet.add(Integer.valueOf(vxb.m8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(fi6.M0(2131751636, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ui2(this, (byte) 10));
        dr5 dr5Var = this.parentLayout;
        if (dr5Var != null && ((ActionBarLayout) dr5Var).U0) {
            this.simpleActionBar.setBackButtonImage(2131231247);
        }
        this.a = new t82(this, context, (byte) 2);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        cv cvVar = new cv((byte) 15, context, this);
        this.b = cvVar;
        cvVar.y1();
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new lb6(1, false));
        frameLayout.addView(this.b, x2f.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setSectionsDrawBackground(true);
        this.b.setOnItemClickListener(new l92(this, context, (byte) 18));
        ve3 ve3Var = new ve3();
        ve3Var.n(350L);
        ve3Var.o(f73.h);
        ve3Var.C = false;
        ve3Var.m = false;
        this.b.setItemAnimator(ve3Var);
        return this.fragmentView;
    }

    @Override
    public final ag9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new zyb(this.b, 16, new Class[]{nwb.class, tub.class, tl5.class, zw7.class}, (Paint) null, (Drawable[]) null, (yyb) null, vxb.X5));
        int i = vxb.G6;
        arrayList.add(new zyb(this.b, 0, new Class[]{zw7.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, i));
        int i2 = vxb.H6;
        arrayList.add(new zyb(this.b, 0, new Class[]{zw7.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, i2));
        arrayList.add(new zyb(this.b, 0, new Class[]{tub.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, i));
        arrayList.add(new zyb(this.b, 0, new Class[]{tub.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, i2));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        it3.q(this.currentAccount).g();
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        it3.q(this.currentAccount).s(true);
        u0(true);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        l81.i0 = true;
    }

    @Override
    public final void onResume() {
        super.onResume();
        w93 w93Var = new w93(this, (byte) 1);
        bm.g3(w93Var, 100L);
        l81.e0(new oec(this, w93Var, System.currentTimeMillis(), (byte) 1));
        if (this.b != null && this.a != null) {
            for (int i = 0; i < this.b.getChildCount(); i++) {
                View childAt = this.b.getChildAt(i);
                bh9 V = this.b.V(childAt);
                if (V != null) {
                    t82 t82Var = this.a;
                    this.b.getClass();
                    t82Var.t(V, RecyclerView.T(childAt));
                }
            }
        }
        u0(false);
    }

    public final void r0() {
        ht3 ht3Var;
        ht3 ht3Var2;
        String str;
        SharedPreferences.Editor edit = ij7.s1(this.currentAccount).a4.edit();
        for (int i = 0; i < 3; i++) {
            int i2 = this.currentAccount;
            if (i == 0) {
                ht3Var = it3.q(i2).N;
                ht3Var2 = it3.q(this.currentAccount).L;
                str = "mobilePreset";
            } else if (i == 1) {
                ht3Var = it3.q(i2).O;
                ht3Var2 = it3.q(this.currentAccount).M;
                str = "wifiPreset";
            } else {
                ht3Var = it3.q(i2).P;
                ht3Var2 = it3.q(this.currentAccount).K;
                str = "roamingPreset";
            }
            ht3Var.c(ht3Var2);
            ht3Var.g = ht3Var2.b();
            it3.q(this.currentAccount).Q = 3;
            edit.putInt("currentMobilePreset", 3);
            it3.q(this.currentAccount).R = 3;
            edit.putInt("currentWifiPreset", 3);
            it3.q(this.currentAccount).S = 3;
            edit.putInt("currentRoamingPreset", 3);
            edit.putString(str, ht3Var.toString());
        }
        edit.commit();
        it3.q(this.currentAccount).g();
        for (int i3 = 0; i3 < 3; i3++) {
            it3.q(this.currentAccount).w(i3);
        }
        this.a.m(this.e, 4);
        u0(false);
    }

    public final void s0(android.content.Context r19, android.view.View r20, int r21, float r22) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.DataSettingsActivity.s0(android.content.Context, android.view.View, int, float):void");
    }

    public final void t0(int i) {
        if (this.b != null && this.a != null) {
            for (int i2 = 0; i2 < this.b.getChildCount(); i2++) {
                bh9 V = this.b.V(this.b.getChildAt(i2));
                if (V != null && V.b() == i) {
                    this.a.t(V, i);
                    return;
                }
            }
        }
    }

    public final void u0(boolean z) {
        boolean z2;
        int i;
        this.s = true;
        this.U = 3;
        this.w = 2;
        this.n = -1;
        ArrayList f1 = bm.f1();
        this.c = f1;
        if (f1.size() > 1) {
            int i2 = this.U;
            this.U = i2 + 1;
            this.n = i2;
        }
        int i3 = this.U;
        this.x = i3;
        this.d = i3 + 1;
        this.e = i3 + 2;
        this.h = i3 + 3;
        this.U = i3 + 5;
        this.f = i3 + 4;
        it3 downloadController = getDownloadController();
        ht3 ht3Var = downloadController.K;
        ht3 ht3Var2 = downloadController.M;
        ht3 ht3Var3 = downloadController.L;
        if (ht3Var.a(downloadController.o()) && downloadController.K.b() == downloadController.P.g && ht3Var3.a(downloadController.n()) && ht3Var3.b() == downloadController.N.g && ht3Var2.a(downloadController.p()) && ht3Var2.b() == downloadController.O.g) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i4 = this.resetDownloadRow;
        if (z2) {
            i = -1;
        } else {
            i = this.U;
            this.U = i + 1;
        }
        this.resetDownloadRow = i;
        t82 t82Var = this.a;
        if (t82Var != null && !z) {
            if (i4 < 0) {
                if (i >= 0) {
                    t82Var.g(this.f);
                    this.a.i(this.resetDownloadRow);
                }
                z = true;
            } else {
                if (i < 0) {
                    t82Var.g(this.f);
                    this.a.s(i4);
                }
                z = true;
            }
        }
        int i5 = this.U;
        this.r = i5;
        this.S = i5 + 1;
        this.saveToGalleryPeerRow = i5 + 2;
        this.saveToGalleryGroupsRow = i5 + 3;
        this.saveToGalleryChannelsRow = i5 + 4;
        this.T = i5 + 5;
        this.y = i5 + 6;
        int i6 = i5 + 8;
        this.U = i6;
        this.E = i5 + 7;
        boolean z3 = o21.a;
        this.H = i6;
        this.G = i5 + 9;
        this.I = i5 + 10;
        this.F = -1;
        this.N = i5 + 11;
        this.useLessDataForCallsRow = i5 + 12;
        this.O = i5 + 13;
        this.P = i5 + 14;
        this.proxyRow = i5 + 15;
        this.Q = i5 + 16;
        this.clearDraftsRow = i5 + 17;
        this.U = i5 + 19;
        this.R = i5 + 18;
        t82 t82Var2 = this.a;
        if (t82Var2 != null && z) {
            t82Var2.f();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
