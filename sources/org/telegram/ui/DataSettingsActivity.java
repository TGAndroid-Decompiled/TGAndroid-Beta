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
    public m82 a;
    public boolean a0;
    public ov b;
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
                kg9 W = this.b.W(this.b.getChildAt(i2));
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
        ArrayList g1 = nm.g1();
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
        au3 downloadController = getDownloadController();
        zt3 zt3Var = downloadController.N;
        zt3 zt3Var2 = downloadController.P;
        zt3 zt3Var3 = downloadController.O;
        if (zt3Var.a(downloadController.o()) && downloadController.N.b() == downloadController.S.g && zt3Var3.a(downloadController.n()) && zt3Var3.b() == downloadController.Q.g && zt3Var2.a(downloadController.p()) && zt3Var2.b() == downloadController.R.g) {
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
        m82 m82Var = this.a;
        if (m82Var != null && !z) {
            if (i4 < 0) {
                if (i >= 0) {
                    m82Var.g(this.f);
                    this.a.i(this.resetDownloadRow);
                }
                z = true;
            } else {
                if (i < 0) {
                    m82Var.g(this.f);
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
        boolean z3 = y21.a;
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
        m82 m82Var2 = this.a;
        if (m82Var2 != null && z) {
            m82Var2.f();
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.v6));
        hashSet.add(Integer.valueOf(aje.t6));
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.F6));
        hashSet.add(Integer.valueOf(aje.C6));
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.c6));
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.p8));
        hashSet.add(Integer.valueOf(aje.m8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(ki6.M0(2131751600, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new fi2(this, (byte) 10));
        jr5 jr5Var = this.parentLayout;
        if (jr5Var != null && ((ActionBarLayout) jr5Var).X0) {
            this.simpleActionBar.setBackButtonImage(2131231250);
        }
        this.a = new m82(this, context, (byte) 4);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ov ovVar = new ov((byte) 14, context, this);
        this.b = ovVar;
        ovVar.z1();
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new tb6(1, false));
        frameLayout.addView(this.b, nqh.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setSectionsDrawBackground(true);
        this.b.setOnItemClickListener(new e92(this, context, (byte) 18));
        qe3 qe3Var = new qe3();
        qe3Var.n(350L);
        qe3Var.o(h63.h);
        qe3Var.C = false;
        qe3Var.m = false;
        this.b.setItemAnimator(qe3Var);
        return this.fragmentView;
    }

    @Override
    public final kf9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eke(this.b, 16, new Class[]{rhe.class, xfe.class, zl5.class, kx7.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.X5));
        int i = aje.G6;
        arrayList.add(new eke(this.b, 0, new Class[]{kx7.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, i));
        int i2 = aje.H6;
        arrayList.add(new eke(this.b, 0, new Class[]{kx7.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, i2));
        arrayList.add(new eke(this.b, 0, new Class[]{xfe.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, i));
        arrayList.add(new eke(this.b, 0, new Class[]{xfe.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, i2));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        au3.q(this.currentAccount).g();
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        au3.q(this.currentAccount).s(true);
        B0(true);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        s81.l0 = true;
    }

    @Override
    public final void onResume() {
        super.onResume();
        b93 b93Var = new b93(this, (byte) 1);
        nm.i3(b93Var, 100L);
        s81.l0(new wze(this, b93Var, System.currentTimeMillis(), (byte) 1));
        if (this.b != null && this.a != null) {
            for (int i = 0; i < this.b.getChildCount(); i++) {
                View childAt = this.b.getChildAt(i);
                kg9 W = this.b.W(childAt);
                if (W != null) {
                    m82 m82Var = this.a;
                    this.b.getClass();
                    m82Var.t(W, RecyclerView.U(childAt));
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
        zt3 zt3Var;
        zt3 zt3Var2;
        String str;
        SharedPreferences.Editor edit = gj7.w1(this.currentAccount).d4.edit();
        for (int i = 0; i < 3; i++) {
            int i2 = this.currentAccount;
            if (i == 0) {
                zt3Var = au3.q(i2).Q;
                zt3Var2 = au3.q(this.currentAccount).O;
                str = "mobilePreset";
            } else if (i == 1) {
                zt3Var = au3.q(i2).R;
                zt3Var2 = au3.q(this.currentAccount).P;
                str = "wifiPreset";
            } else {
                zt3Var = au3.q(i2).S;
                zt3Var2 = au3.q(this.currentAccount).N;
                str = "roamingPreset";
            }
            zt3Var.c(zt3Var2);
            zt3Var.g = zt3Var2.b();
            au3.q(this.currentAccount).T = 3;
            edit.putInt("currentMobilePreset", 3);
            au3.q(this.currentAccount).U = 3;
            edit.putInt("currentWifiPreset", 3);
            au3.q(this.currentAccount).V = 3;
            edit.putInt("currentRoamingPreset", 3);
            edit.putString(str, zt3Var.toString());
        }
        edit.commit();
        au3.q(this.currentAccount).g();
        for (int i3 = 0; i3 < 3; i3++) {
            au3.q(this.currentAccount).w(i3);
        }
        this.a.m(this.e, 4);
        B0(false);
    }

    public final void z0(android.content.Context r19, android.view.View r20, int r21, float r22) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.DataSettingsActivity.z0(android.content.Context, android.view.View, int, float):void");
    }
}
