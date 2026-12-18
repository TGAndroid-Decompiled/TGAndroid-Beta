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
    public w92 a;
    public boolean a0;
    public ev b;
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
                co9 W = this.b.W(this.b.getChildAt(i2));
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
        ArrayList f1 = cm.f1();
        this.c = f1;
        if (f1.size() > 1) {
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
        bw3 downloadController = getDownloadController();
        aw3 aw3Var = downloadController.N;
        aw3 aw3Var2 = downloadController.P;
        aw3 aw3Var3 = downloadController.O;
        if (aw3Var.a(downloadController.o()) && downloadController.N.b() == downloadController.S.g && aw3Var3.a(downloadController.n()) && aw3Var3.b() == downloadController.Q.g && aw3Var2.a(downloadController.p()) && aw3Var2.b() == downloadController.R.g) {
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
        w92 w92Var = this.a;
        if (w92Var != null && !z) {
            if (i4 < 0) {
                if (i >= 0) {
                    w92Var.g(this.f);
                    this.a.i(this.resetDownloadRow);
                }
                z = true;
            } else {
                if (i < 0) {
                    w92Var.g(this.f);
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
        boolean z3 = g31.a;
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
        w92 w92Var2 = this.a;
        if (w92Var2 != null && z) {
            w92Var2.f();
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(j6c.v6));
        hashSet.add(Integer.valueOf(j6c.t6));
        hashSet.add(Integer.valueOf(j6c.A6));
        hashSet.add(Integer.valueOf(j6c.F6));
        hashSet.add(Integer.valueOf(j6c.C6));
        hashSet.add(Integer.valueOf(j6c.X6));
        hashSet.add(Integer.valueOf(j6c.c6));
        hashSet.add(Integer.valueOf(j6c.n8));
        hashSet.add(Integer.valueOf(j6c.u8));
        hashSet.add(Integer.valueOf(j6c.p8));
        hashSet.add(Integer.valueOf(j6c.m8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231248);
        this.simpleActionBar.setTitle(on6.M0(2131751636, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new xj2(this, (byte) 10));
        aw5 aw5Var = this.parentLayout;
        if (aw5Var != null && ((ActionBarLayout) aw5Var).X0) {
            this.simpleActionBar.setBackButtonImage(2131231249);
        }
        this.a = new w92(this, context, (byte) 2);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ev evVar = new ev((byte) 14, context, this);
        this.b = evVar;
        evVar.y1();
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new ug6(1, false));
        frameLayout.addView(this.b, zdf.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setSectionsDrawBackground(true);
        this.b.setOnItemClickListener(new oa2(this, context, (byte) 18));
        pg3 pg3Var = new pg3();
        pg3Var.n(350L);
        pg3Var.o(i83.h);
        pg3Var.C = false;
        pg3Var.m = false;
        this.b.setItemAnimator(pg3Var);
        return this.fragmentView;
    }

    @Override
    public final bn9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new o7c(this.b, 16, new Class[]{z4c.class, f3c.class, qq5.class, g38.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.X5));
        int i = j6c.G6;
        arrayList.add(new o7c(this.b, 0, new Class[]{g38.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, i));
        int i2 = j6c.H6;
        arrayList.add(new o7c(this.b, 0, new Class[]{g38.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, i2));
        arrayList.add(new o7c(this.b, 0, new Class[]{f3c.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c(this.b, 0, new Class[]{f3c.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, i2));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        bw3.q(this.currentAccount).g();
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        bw3.q(this.currentAccount).s(true);
        B0(true);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        c91.l0 = true;
    }

    @Override
    public final void onResume() {
        super.onResume();
        cb3 cb3Var = new cb3(this, (byte) 1);
        cm.g3(cb3Var, 100L);
        c91.k0(new pnc(this, cb3Var, System.currentTimeMillis(), (byte) 1));
        if (this.b != null && this.a != null) {
            for (int i = 0; i < this.b.getChildCount(); i++) {
                View childAt = this.b.getChildAt(i);
                co9 W = this.b.W(childAt);
                if (W != null) {
                    w92 w92Var = this.a;
                    this.b.getClass();
                    w92Var.t(W, RecyclerView.U(childAt));
                }
            }
        }
        B0(false);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void x0() {
        aw3 aw3Var;
        aw3 aw3Var2;
        String str;
        SharedPreferences.Editor edit = ep7.s1(this.currentAccount).d4.edit();
        for (int i = 0; i < 3; i++) {
            int i2 = this.currentAccount;
            if (i == 0) {
                aw3Var = bw3.q(i2).Q;
                aw3Var2 = bw3.q(this.currentAccount).O;
                str = "mobilePreset";
            } else if (i == 1) {
                aw3Var = bw3.q(i2).R;
                aw3Var2 = bw3.q(this.currentAccount).P;
                str = "wifiPreset";
            } else {
                aw3Var = bw3.q(i2).S;
                aw3Var2 = bw3.q(this.currentAccount).N;
                str = "roamingPreset";
            }
            aw3Var.c(aw3Var2);
            aw3Var.g = aw3Var2.b();
            bw3.q(this.currentAccount).T = 3;
            edit.putInt("currentMobilePreset", 3);
            bw3.q(this.currentAccount).U = 3;
            edit.putInt("currentWifiPreset", 3);
            bw3.q(this.currentAccount).V = 3;
            edit.putInt("currentRoamingPreset", 3);
            edit.putString(str, aw3Var.toString());
        }
        edit.commit();
        bw3.q(this.currentAccount).g();
        for (int i3 = 0; i3 < 3; i3++) {
            bw3.q(this.currentAccount).w(i3);
        }
        this.a.m(this.e, 4);
        B0(false);
    }

    public final void y0(android.content.Context r19, android.view.View r20, int r21, float r22) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.DataSettingsActivity.y0(android.content.Context, android.view.View, int, float):void");
    }
}
