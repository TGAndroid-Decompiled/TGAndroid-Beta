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
    public q30 a;
    public su b;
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
        hashSet.add(Integer.valueOf(lvb.B6));
        hashSet.add(Integer.valueOf(lvb.z6));
        hashSet.add(Integer.valueOf(lvb.G6));
        hashSet.add(Integer.valueOf(lvb.L6));
        hashSet.add(Integer.valueOf(lvb.I6));
        hashSet.add(Integer.valueOf(lvb.d7));
        hashSet.add(Integer.valueOf(lvb.i6));
        hashSet.add(Integer.valueOf(lvb.t8));
        hashSet.add(Integer.valueOf(lvb.A8));
        hashSet.add(Integer.valueOf(lvb.v8));
        hashSet.add(Integer.valueOf(lvb.s8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(ag6.M0(2131751634, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new fp2(this, (byte) 9));
        zo5 zo5Var = this.parentLayout;
        if (zo5Var != null && ((ActionBarLayout) zo5Var).U0) {
            this.simpleActionBar.setBackButtonImage(2131231247);
        }
        this.a = new q30(this, context, (byte) 3);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        su suVar = new su((byte) 14, context, this);
        this.b = suVar;
        suVar.x1();
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new g96(1, false));
        frameLayout.addView(this.b, j0f.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setSectionsDrawBackground(true);
        this.b.setOnItemClickListener(new e92(this, context, (byte) 18));
        yd3 yd3Var = new yd3();
        yd3Var.n(350L);
        yd3Var.o(j63.h);
        yd3Var.C = false;
        yd3Var.m = false;
        this.b.setItemAnimator(yd3Var);
        return this.fragmentView;
    }

    @Override
    public final td9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new lwb(this.b, 16, new Class[]{bub.class, hsb.class, pj5.class, cv7.class}, (Paint) null, (Drawable[]) null, (kwb) null, lvb.d6));
        int i = lvb.M6;
        arrayList.add(new lwb(this.b, 0, new Class[]{cv7.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, i));
        int i2 = lvb.N6;
        arrayList.add(new lwb(this.b, 0, new Class[]{cv7.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, i2));
        arrayList.add(new lwb(this.b, 0, new Class[]{hsb.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, i));
        arrayList.add(new lwb(this.b, 0, new Class[]{hsb.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, i2));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        os3.q(this.currentAccount).g();
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        os3.q(this.currentAccount).s(true);
        t0(true);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        y71.i0 = true;
    }

    @Override
    public final void onResume() {
        super.onResume();
        a93 a93Var = new a93(this, (byte) 1);
        pl.f3(a93Var, 100L);
        y71.d0(new bcc(this, a93Var, System.currentTimeMillis(), (byte) 1));
        if (this.b != null && this.a != null) {
            for (int i = 0; i < this.b.getChildCount(); i++) {
                View childAt = this.b.getChildAt(i);
                ue9 U = this.b.U(childAt);
                if (U != null) {
                    q30 q30Var = this.a;
                    this.b.getClass();
                    q30Var.t(U, RecyclerView.S(childAt));
                }
            }
        }
        t0(false);
    }

    public final void q0() {
        ns3 ns3Var;
        ns3 ns3Var2;
        String str;
        SharedPreferences.Editor edit = kh7.s1(this.currentAccount).a4.edit();
        for (int i = 0; i < 3; i++) {
            int i2 = this.currentAccount;
            if (i == 0) {
                ns3Var = os3.q(i2).N;
                ns3Var2 = os3.q(this.currentAccount).L;
                str = "mobilePreset";
            } else if (i == 1) {
                ns3Var = os3.q(i2).O;
                ns3Var2 = os3.q(this.currentAccount).M;
                str = "wifiPreset";
            } else {
                ns3Var = os3.q(i2).P;
                ns3Var2 = os3.q(this.currentAccount).K;
                str = "roamingPreset";
            }
            ns3Var.c(ns3Var2);
            ns3Var.g = ns3Var2.b();
            os3.q(this.currentAccount).Q = 3;
            edit.putInt("currentMobilePreset", 3);
            os3.q(this.currentAccount).R = 3;
            edit.putInt("currentWifiPreset", 3);
            os3.q(this.currentAccount).S = 3;
            edit.putInt("currentRoamingPreset", 3);
            edit.putString(str, ns3Var.toString());
        }
        edit.commit();
        os3.q(this.currentAccount).g();
        for (int i3 = 0; i3 < 3; i3++) {
            os3.q(this.currentAccount).w(i3);
        }
        this.a.m(this.e, 4);
        t0(false);
    }

    public final void r0(android.content.Context r19, android.view.View r20, int r21, float r22) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.DataSettingsActivity.r0(android.content.Context, android.view.View, int, float):void");
    }

    public final void s0(int i) {
        if (this.b != null && this.a != null) {
            for (int i2 = 0; i2 < this.b.getChildCount(); i2++) {
                ue9 U = this.b.U(this.b.getChildAt(i2));
                if (U != null && U.b() == i) {
                    this.a.t(U, i);
                    return;
                }
            }
        }
    }

    public final void t0(boolean z) {
        boolean z2;
        int i;
        this.s = true;
        this.U = 3;
        this.w = 2;
        this.n = -1;
        ArrayList e1 = pl.e1();
        this.c = e1;
        if (e1.size() > 1) {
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
        os3 downloadController = getDownloadController();
        ns3 ns3Var = downloadController.K;
        ns3 ns3Var2 = downloadController.M;
        ns3 ns3Var3 = downloadController.L;
        if (ns3Var.a(downloadController.o()) && downloadController.K.b() == downloadController.P.g && ns3Var3.a(downloadController.n()) && ns3Var3.b() == downloadController.N.g && ns3Var2.a(downloadController.p()) && ns3Var2.b() == downloadController.O.g) {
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
        q30 q30Var = this.a;
        if (q30Var != null && !z) {
            if (i4 < 0) {
                if (i >= 0) {
                    q30Var.g(this.f);
                    this.a.i(this.resetDownloadRow);
                }
                z = true;
            } else {
                if (i < 0) {
                    q30Var.g(this.f);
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
        boolean z3 = e21.a;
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
        q30 q30Var2 = this.a;
        if (q30Var2 != null && z) {
            q30Var2.f();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
