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
    public o82 a;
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
        hashSet.add(Integer.valueOf(p0c.v6));
        hashSet.add(Integer.valueOf(p0c.t6));
        hashSet.add(Integer.valueOf(p0c.A6));
        hashSet.add(Integer.valueOf(p0c.F6));
        hashSet.add(Integer.valueOf(p0c.C6));
        hashSet.add(Integer.valueOf(p0c.X6));
        hashSet.add(Integer.valueOf(p0c.c6));
        hashSet.add(Integer.valueOf(p0c.n8));
        hashSet.add(Integer.valueOf(p0c.u8));
        hashSet.add(Integer.valueOf(p0c.p8));
        hashSet.add(Integer.valueOf(p0c.m8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231248);
        this.simpleActionBar.setTitle(wi6.M0(2131751633, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ui2(this, (byte) 10));
        tr5 tr5Var = this.parentLayout;
        if (tr5Var != null && ((ActionBarLayout) tr5Var).U0) {
            this.simpleActionBar.setBackButtonImage(2131231249);
        }
        this.a = new o82(this, context, (byte) 2);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        cv cvVar = new cv((byte) 14, context, this);
        this.b = cvVar;
        cvVar.z1();
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new cc6(1, false));
        frameLayout.addView(this.b, n6f.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setSectionsDrawBackground(true);
        this.b.setOnItemClickListener(new g92(this, context, (byte) 18));
        qe3 qe3Var = new qe3();
        qe3Var.n(350L);
        qe3Var.o(a73.h);
        qe3Var.C = false;
        qe3Var.m = false;
        this.b.setItemAnimator(qe3Var);
        return this.fragmentView;
    }

    @Override
    public final bi9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new t1c(this.b, 16, new Class[]{fzb.class, kxb.class, jm5.class, iy7.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.X5));
        int i = p0c.G6;
        arrayList.add(new t1c(this.b, 0, new Class[]{iy7.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, i));
        int i2 = p0c.H6;
        arrayList.add(new t1c(this.b, 0, new Class[]{iy7.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, i2));
        arrayList.add(new t1c(this.b, 0, new Class[]{kxb.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, i));
        arrayList.add(new t1c(this.b, 0, new Class[]{kxb.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, i2));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        ot3.q(this.currentAccount).g();
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        ot3.q(this.currentAccount).s(true);
        u0(true);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        i81.i0 = true;
    }

    @Override
    public final void onResume() {
        super.onResume();
        r93 r93Var = new r93(this, (byte) 1);
        bm.h3(r93Var, 100L);
        i81.d0(new ohc(this, r93Var, System.currentTimeMillis(), (byte) 1));
        if (this.b != null && this.a != null) {
            for (int i = 0; i < this.b.getChildCount(); i++) {
                View childAt = this.b.getChildAt(i);
                cj9 W = this.b.W(childAt);
                if (W != null) {
                    o82 o82Var = this.a;
                    this.b.getClass();
                    o82Var.t(W, RecyclerView.U(childAt));
                }
            }
        }
        u0(false);
    }

    public final void r0() {
        nt3 nt3Var;
        nt3 nt3Var2;
        String str;
        SharedPreferences.Editor edit = pk7.u1(this.currentAccount).a4.edit();
        for (int i = 0; i < 3; i++) {
            int i2 = this.currentAccount;
            if (i == 0) {
                nt3Var = ot3.q(i2).N;
                nt3Var2 = ot3.q(this.currentAccount).L;
                str = "mobilePreset";
            } else if (i == 1) {
                nt3Var = ot3.q(i2).O;
                nt3Var2 = ot3.q(this.currentAccount).M;
                str = "wifiPreset";
            } else {
                nt3Var = ot3.q(i2).P;
                nt3Var2 = ot3.q(this.currentAccount).K;
                str = "roamingPreset";
            }
            nt3Var.c(nt3Var2);
            nt3Var.g = nt3Var2.b();
            ot3.q(this.currentAccount).Q = 3;
            edit.putInt("currentMobilePreset", 3);
            ot3.q(this.currentAccount).R = 3;
            edit.putInt("currentWifiPreset", 3);
            ot3.q(this.currentAccount).S = 3;
            edit.putInt("currentRoamingPreset", 3);
            edit.putString(str, nt3Var.toString());
        }
        edit.commit();
        ot3.q(this.currentAccount).g();
        for (int i3 = 0; i3 < 3; i3++) {
            ot3.q(this.currentAccount).w(i3);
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
                cj9 W = this.b.W(this.b.getChildAt(i2));
                if (W != null && W.b() == i) {
                    this.a.t(W, i);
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
        ArrayList g1 = bm.g1();
        this.c = g1;
        if (g1.size() > 1) {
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
        ot3 downloadController = getDownloadController();
        nt3 nt3Var = downloadController.K;
        nt3 nt3Var2 = downloadController.M;
        nt3 nt3Var3 = downloadController.L;
        if (nt3Var.a(downloadController.o()) && downloadController.K.b() == downloadController.P.g && nt3Var3.a(downloadController.n()) && nt3Var3.b() == downloadController.N.g && nt3Var2.a(downloadController.p()) && nt3Var2.b() == downloadController.O.g) {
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
        o82 o82Var = this.a;
        if (o82Var != null && !z) {
            if (i4 < 0) {
                if (i >= 0) {
                    o82Var.g(this.f);
                    this.a.i(this.resetDownloadRow);
                }
                z = true;
            } else {
                if (i < 0) {
                    o82Var.g(this.f);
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
        boolean z3 = l21.a;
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
        o82 o82Var2 = this.a;
        if (o82Var2 != null && z) {
            o82Var2.f();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
