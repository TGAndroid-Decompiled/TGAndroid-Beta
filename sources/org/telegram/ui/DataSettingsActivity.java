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
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public final int M;
    public final int N;
    public final int O;
    public final int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public int V;
    public int W;
    public int X;
    public boolean Y;
    public boolean Z;
    public ma2 a;
    public boolean a0;
    public cw b;
    public long b0;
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
        this.M = -1;
        this.N = -1;
        this.O = -1;
        this.P = -1;
    }

    public final void A0(int i) {
        if (this.b != null && this.a != null) {
            for (int i2 = 0; i2 < this.b.getChildCount(); i2++) {
                pp9 W = this.b.W(this.b.getChildAt(i2));
                if (W != null && W.b() == i) {
                    this.a.t(W, i);
                    return;
                }
            }
        }
    }

    public final void B0(boolean z) {
        boolean z2;
        int i;
        this.s = true;
        this.X = 3;
        this.w = 2;
        this.n = -1;
        ArrayList g1 = an.g1();
        this.c = g1;
        if (g1.size() > 1) {
            int i2 = this.X;
            this.X = i2 + 1;
            this.n = i2;
        }
        int i3 = this.X;
        this.x = i3;
        this.d = i3 + 1;
        this.e = i3 + 2;
        this.h = i3 + 3;
        this.X = i3 + 5;
        this.f = i3 + 4;
        cx3 downloadController = getDownloadController();
        bx3 bx3Var = downloadController.N;
        bx3 bx3Var2 = downloadController.P;
        bx3 bx3Var3 = downloadController.O;
        if (bx3Var.a(downloadController.o()) && downloadController.N.b() == downloadController.S.g && bx3Var3.a(downloadController.n()) && bx3Var3.b() == downloadController.Q.g && bx3Var2.a(downloadController.p()) && bx3Var2.b() == downloadController.R.g) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i4 = this.resetDownloadRow;
        if (z2) {
            i = -1;
        } else {
            i = this.X;
            this.X = i + 1;
        }
        this.resetDownloadRow = i;
        ma2 ma2Var = this.a;
        if (ma2Var != null && !z) {
            if (i4 < 0) {
                if (i >= 0) {
                    ma2Var.g(this.f);
                    this.a.i(this.resetDownloadRow);
                }
                z = true;
            } else {
                if (i < 0) {
                    ma2Var.g(this.f);
                    this.a.s(i4);
                }
                z = true;
            }
        }
        int i5 = this.X;
        this.r = i5;
        this.V = i5 + 1;
        this.saveToGalleryPeerRow = i5 + 2;
        this.saveToGalleryGroupsRow = i5 + 3;
        this.saveToGalleryChannelsRow = i5 + 4;
        this.W = i5 + 5;
        this.y = i5 + 6;
        int i6 = i5 + 8;
        this.X = i6;
        this.H = i5 + 7;
        boolean z3 = a41.a;
        this.K = i6;
        this.J = i5 + 9;
        this.L = i5 + 10;
        this.I = -1;
        this.Q = i5 + 11;
        this.useLessDataForCallsRow = i5 + 12;
        this.R = i5 + 13;
        this.S = i5 + 14;
        this.proxyRow = i5 + 15;
        this.T = i5 + 16;
        this.clearDraftsRow = i5 + 17;
        this.X = i5 + 19;
        this.U = i5 + 18;
        ma2 ma2Var2 = this.a;
        if (ma2Var2 != null && z) {
            ma2Var2.f();
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ord.v6));
        hashSet.add(Integer.valueOf(ord.t6));
        hashSet.add(Integer.valueOf(ord.A6));
        hashSet.add(Integer.valueOf(ord.F6));
        hashSet.add(Integer.valueOf(ord.C6));
        hashSet.add(Integer.valueOf(ord.X6));
        hashSet.add(Integer.valueOf(ord.c6));
        hashSet.add(Integer.valueOf(ord.n8));
        hashSet.add(Integer.valueOf(ord.u8));
        hashSet.add(Integer.valueOf(ord.p8));
        hashSet.add(Integer.valueOf(ord.m8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(qo6.M0(2131751600, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new sk2(this, (byte) 10));
        yw5 yw5Var = this.parentLayout;
        if (yw5Var != null && ((ActionBarLayout) yw5Var).X0) {
            this.simpleActionBar.setBackButtonImage(2131231250);
        }
        this.a = new ma2(this, context, (byte) 2);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        cw cwVar = new cw((byte) 14, context, this);
        this.b = cwVar;
        cwVar.z1();
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new xh6(1, false));
        frameLayout.addView(this.b, tzg.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setSectionsDrawBackground(true);
        this.b.setOnItemClickListener(new eb2(this, context, (byte) 18));
        lh3 lh3Var = new lh3();
        lh3Var.n(350L);
        lh3Var.o(d93.h);
        lh3Var.C = false;
        lh3Var.m = false;
        this.b.setItemAnimator(lh3Var);
        return this.fragmentView;
    }

    @Override
    public final oo9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ssd(this.b, 16, new Class[]{fqd.class, lod.class, or5.class, p48.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.X5));
        int i = ord.G6;
        arrayList.add(new ssd(this.b, 0, new Class[]{p48.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, i));
        int i2 = ord.H6;
        arrayList.add(new ssd(this.b, 0, new Class[]{p48.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, i2));
        arrayList.add(new ssd(this.b, 0, new Class[]{lod.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, i));
        arrayList.add(new ssd(this.b, 0, new Class[]{lod.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, i2));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        cx3.q(this.currentAccount).g();
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        cx3.q(this.currentAccount).s(true);
        B0(true);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        x91.l0 = true;
    }

    @Override
    public final void onResume() {
        super.onResume();
        yb3 yb3Var = new yb3(this, (byte) 1);
        an.i3(yb3Var, 100L);
        x91.l0(new z8e(this, yb3Var, System.currentTimeMillis(), (byte) 1));
        if (this.b != null && this.a != null) {
            for (int i = 0; i < this.b.getChildCount(); i++) {
                View childAt = this.b.getChildAt(i);
                pp9 W = this.b.W(childAt);
                if (W != null) {
                    ma2 ma2Var = this.a;
                    this.b.getClass();
                    ma2Var.t(W, RecyclerView.U(childAt));
                }
            }
        }
        B0(false);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void y0() {
        bx3 bx3Var;
        bx3 bx3Var2;
        String str;
        SharedPreferences.Editor edit = kq7.w1(this.currentAccount).d4.edit();
        for (int i = 0; i < 3; i++) {
            int i2 = this.currentAccount;
            if (i == 0) {
                bx3Var = cx3.q(i2).Q;
                bx3Var2 = cx3.q(this.currentAccount).O;
                str = "mobilePreset";
            } else if (i == 1) {
                bx3Var = cx3.q(i2).R;
                bx3Var2 = cx3.q(this.currentAccount).P;
                str = "wifiPreset";
            } else {
                bx3Var = cx3.q(i2).S;
                bx3Var2 = cx3.q(this.currentAccount).N;
                str = "roamingPreset";
            }
            bx3Var.c(bx3Var2);
            bx3Var.g = bx3Var2.b();
            cx3.q(this.currentAccount).T = 3;
            edit.putInt("currentMobilePreset", 3);
            cx3.q(this.currentAccount).U = 3;
            edit.putInt("currentWifiPreset", 3);
            cx3.q(this.currentAccount).V = 3;
            edit.putInt("currentRoamingPreset", 3);
            edit.putString(str, bx3Var.toString());
        }
        edit.commit();
        cx3.q(this.currentAccount).g();
        for (int i3 = 0; i3 < 3; i3++) {
            cx3.q(this.currentAccount).w(i3);
        }
        this.a.m(this.e, 4);
        B0(false);
    }

    public final void z0(android.content.Context r19, android.view.View r20, int r21, float r22) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.DataSettingsActivity.z0(android.content.Context, android.view.View, int, float):void");
    }
}
