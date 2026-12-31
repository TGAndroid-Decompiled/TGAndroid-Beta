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
    public st a;
    public boolean a0;
    public pv b;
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

    public final void A0(boolean z) {
        boolean z2;
        int i;
        this.s = true;
        this.X = 3;
        this.w = 2;
        this.n = -1;
        ArrayList g1 = pm.g1();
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
        ls3 downloadController = getDownloadController();
        ks3 ks3Var = downloadController.N;
        ks3 ks3Var2 = downloadController.P;
        ks3 ks3Var3 = downloadController.O;
        if (ks3Var.a(downloadController.o()) && downloadController.N.b() == downloadController.S.g && ks3Var3.a(downloadController.n()) && ks3Var3.b() == downloadController.Q.g && ks3Var2.a(downloadController.p()) && ks3Var2.b() == downloadController.R.g) {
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
        st stVar = this.a;
        if (stVar != null && !z) {
            if (i4 < 0) {
                if (i >= 0) {
                    stVar.g(this.f);
                    this.a.i(this.resetDownloadRow);
                }
                z = true;
            } else {
                if (i < 0) {
                    stVar.g(this.f);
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
        boolean z3 = n21.a;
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
        st stVar2 = this.a;
        if (stVar2 != null && z) {
            stVar2.f();
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.v6));
        hashSet.add(Integer.valueOf(ave.t6));
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.F6));
        hashSet.add(Integer.valueOf(ave.C6));
        hashSet.add(Integer.valueOf(ave.X6));
        hashSet.add(Integer.valueOf(ave.c6));
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.p8));
        hashSet.add(Integer.valueOf(ave.m8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(rf6.M0(2131751600, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new tg2(this, (byte) 10));
        fo5 fo5Var = this.parentLayout;
        if (fo5Var != null && ((ActionBarLayout) fo5Var).X0) {
            this.simpleActionBar.setBackButtonImage(2131231250);
        }
        this.a = new st((byte) 5, context, this);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        pv pvVar = new pv((byte) 14, context, this);
        this.b = pvVar;
        pvVar.z1();
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new l86(1, false));
        frameLayout.addView(this.b, g2i.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setSectionsDrawBackground(true);
        this.b.setOnItemClickListener(new y72(this, context, (byte) 18));
        ad3 ad3Var = new ad3();
        ad3Var.n(350L);
        ad3Var.o(t43.h);
        ad3Var.C = false;
        ad3Var.m = false;
        this.b.setItemAnimator(ad3Var);
        return this.fragmentView;
    }

    @Override
    public final rb9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new dwe(this.b, 16, new Class[]{pte.class, vre.class, xi5.class, iu7.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.X5));
        int i = ave.G6;
        arrayList.add(new dwe(this.b, 0, new Class[]{iu7.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, i));
        int i2 = ave.H6;
        arrayList.add(new dwe(this.b, 0, new Class[]{iu7.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, i2));
        arrayList.add(new dwe(this.b, 0, new Class[]{vre.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, i));
        arrayList.add(new dwe(this.b, 0, new Class[]{vre.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, i2));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        ls3.q(this.currentAccount).g();
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        ls3.q(this.currentAccount).s(true);
        A0(true);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        h81.l0 = true;
    }

    @Override
    public final void onResume() {
        super.onResume();
        n73 n73Var = new n73(this, (byte) 1);
        pm.i3(n73Var, 100L);
        h81.k0(new qbf(this, n73Var, System.currentTimeMillis(), (byte) 1));
        if (this.b != null && this.a != null) {
            for (int i = 0; i < this.b.getChildCount(); i++) {
                View childAt = this.b.getChildAt(i);
                rc9 W = this.b.W(childAt);
                if (W != null) {
                    st stVar = this.a;
                    this.b.getClass();
                    stVar.t(W, RecyclerView.U(childAt));
                }
            }
        }
        A0(false);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void x0() {
        ks3 ks3Var;
        ks3 ks3Var2;
        String str;
        SharedPreferences.Editor edit = gg7.w1(this.currentAccount).d4.edit();
        for (int i = 0; i < 3; i++) {
            int i2 = this.currentAccount;
            if (i == 0) {
                ks3Var = ls3.q(i2).Q;
                ks3Var2 = ls3.q(this.currentAccount).O;
                str = "mobilePreset";
            } else if (i == 1) {
                ks3Var = ls3.q(i2).R;
                ks3Var2 = ls3.q(this.currentAccount).P;
                str = "wifiPreset";
            } else {
                ks3Var = ls3.q(i2).S;
                ks3Var2 = ls3.q(this.currentAccount).N;
                str = "roamingPreset";
            }
            ks3Var.c(ks3Var2);
            ks3Var.g = ks3Var2.b();
            ls3.q(this.currentAccount).T = 3;
            edit.putInt("currentMobilePreset", 3);
            ls3.q(this.currentAccount).U = 3;
            edit.putInt("currentWifiPreset", 3);
            ls3.q(this.currentAccount).V = 3;
            edit.putInt("currentRoamingPreset", 3);
            edit.putString(str, ks3Var.toString());
        }
        edit.commit();
        ls3.q(this.currentAccount).g();
        for (int i3 = 0; i3 < 3; i3++) {
            ls3.q(this.currentAccount).w(i3);
        }
        this.a.m(this.e, 4);
        A0(false);
    }

    public final void y0(android.content.Context r19, android.view.View r20, int r21, float r22) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.DataSettingsActivity.y0(android.content.Context, android.view.View, int, float):void");
    }

    public final void z0(int i) {
        if (this.b != null && this.a != null) {
            for (int i2 = 0; i2 < this.b.getChildCount(); i2++) {
                rc9 W = this.b.W(this.b.getChildAt(i2));
                if (W != null && W.b() == i) {
                    this.a.t(W, i);
                    return;
                }
            }
        }
    }
}
