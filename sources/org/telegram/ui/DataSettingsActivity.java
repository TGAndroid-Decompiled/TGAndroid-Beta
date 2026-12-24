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
    public ta2 a;
    public boolean a0;
    public ew b;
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
                vp9 W = this.b.W(this.b.getChildAt(i2));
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
        ArrayList g1 = cn.g1();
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
        ix3 downloadController = getDownloadController();
        hx3 hx3Var = downloadController.N;
        hx3 hx3Var2 = downloadController.P;
        hx3 hx3Var3 = downloadController.O;
        if (hx3Var.a(downloadController.o()) && downloadController.N.b() == downloadController.S.g && hx3Var3.a(downloadController.n()) && hx3Var3.b() == downloadController.Q.g && hx3Var2.a(downloadController.p()) && hx3Var2.b() == downloadController.R.g) {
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
        ta2 ta2Var = this.a;
        if (ta2Var != null && !z) {
            if (i4 < 0) {
                if (i >= 0) {
                    ta2Var.g(this.f);
                    this.a.i(this.resetDownloadRow);
                }
                z = true;
            } else {
                if (i < 0) {
                    ta2Var.g(this.f);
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
        boolean z3 = g41.a;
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
        ta2 ta2Var2 = this.a;
        if (ta2Var2 != null && z) {
            ta2Var2.f();
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(l8c.v6));
        hashSet.add(Integer.valueOf(l8c.t6));
        hashSet.add(Integer.valueOf(l8c.A6));
        hashSet.add(Integer.valueOf(l8c.F6));
        hashSet.add(Integer.valueOf(l8c.C6));
        hashSet.add(Integer.valueOf(l8c.X6));
        hashSet.add(Integer.valueOf(l8c.c6));
        hashSet.add(Integer.valueOf(l8c.n8));
        hashSet.add(Integer.valueOf(l8c.u8));
        hashSet.add(Integer.valueOf(l8c.p8));
        hashSet.add(Integer.valueOf(l8c.m8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(xo6.M0(2131751600, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new bl2(this, (byte) 10));
        hx5 hx5Var = this.parentLayout;
        if (hx5Var != null && ((ActionBarLayout) hx5Var).X0) {
            this.simpleActionBar.setBackButtonImage(2131231250);
        }
        this.a = new ta2(this, context, (byte) 2);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ew ewVar = new ew((byte) 14, context, this);
        this.b = ewVar;
        ewVar.z1();
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new di6(1, false));
        frameLayout.addView(this.b, mgf.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setSectionsDrawBackground(true);
        this.b.setOnItemClickListener(new lb2(this, context, (byte) 18));
        th3 th3Var = new th3();
        th3Var.n(350L);
        th3Var.o(m93.h);
        th3Var.C = false;
        th3Var.m = false;
        this.b.setItemAnimator(th3Var);
        return this.fragmentView;
    }

    @Override
    public final uo9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new p9c(this.b, 16, new Class[]{b7c.class, g5c.class, xr5.class, u48.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.X5));
        int i = l8c.G6;
        arrayList.add(new p9c(this.b, 0, new Class[]{u48.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, i));
        int i2 = l8c.H6;
        arrayList.add(new p9c(this.b, 0, new Class[]{u48.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, i2));
        arrayList.add(new p9c(this.b, 0, new Class[]{g5c.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, i));
        arrayList.add(new p9c(this.b, 0, new Class[]{g5c.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, i2));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        ix3.q(this.currentAccount).g();
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        ix3.q(this.currentAccount).s(true);
        B0(true);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        da1.l0 = true;
    }

    @Override
    public final void onResume() {
        super.onResume();
        gc3 gc3Var = new gc3(this, (byte) 1);
        cn.h3(gc3Var, 100L);
        da1.k0(new vpc(this, gc3Var, System.currentTimeMillis(), (byte) 1));
        if (this.b != null && this.a != null) {
            for (int i = 0; i < this.b.getChildCount(); i++) {
                View childAt = this.b.getChildAt(i);
                vp9 W = this.b.W(childAt);
                if (W != null) {
                    ta2 ta2Var = this.a;
                    this.b.getClass();
                    ta2Var.t(W, RecyclerView.U(childAt));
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
        hx3 hx3Var;
        hx3 hx3Var2;
        String str;
        SharedPreferences.Editor edit = pq7.v1(this.currentAccount).d4.edit();
        for (int i = 0; i < 3; i++) {
            int i2 = this.currentAccount;
            if (i == 0) {
                hx3Var = ix3.q(i2).Q;
                hx3Var2 = ix3.q(this.currentAccount).O;
                str = "mobilePreset";
            } else if (i == 1) {
                hx3Var = ix3.q(i2).R;
                hx3Var2 = ix3.q(this.currentAccount).P;
                str = "wifiPreset";
            } else {
                hx3Var = ix3.q(i2).S;
                hx3Var2 = ix3.q(this.currentAccount).N;
                str = "roamingPreset";
            }
            hx3Var.c(hx3Var2);
            hx3Var.g = hx3Var2.b();
            ix3.q(this.currentAccount).T = 3;
            edit.putInt("currentMobilePreset", 3);
            ix3.q(this.currentAccount).U = 3;
            edit.putInt("currentWifiPreset", 3);
            ix3.q(this.currentAccount).V = 3;
            edit.putInt("currentRoamingPreset", 3);
            edit.putString(str, hx3Var.toString());
        }
        edit.commit();
        ix3.q(this.currentAccount).g();
        for (int i3 = 0; i3 < 3; i3++) {
            ix3.q(this.currentAccount).w(i3);
        }
        this.a.m(this.e, 4);
        B0(false);
    }

    public final void z0(android.content.Context r19, android.view.View r20, int r21, float r22) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.DataSettingsActivity.z0(android.content.Context, android.view.View, int, float):void");
    }
}
