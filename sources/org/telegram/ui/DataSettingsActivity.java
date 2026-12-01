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
    public c30 a;
    public eu b;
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
        hashSet.add(Integer.valueOf(etb.B6));
        hashSet.add(Integer.valueOf(etb.z6));
        hashSet.add(Integer.valueOf(etb.G6));
        hashSet.add(Integer.valueOf(etb.L6));
        hashSet.add(Integer.valueOf(etb.I6));
        hashSet.add(Integer.valueOf(etb.d7));
        hashSet.add(Integer.valueOf(etb.i6));
        hashSet.add(Integer.valueOf(etb.t8));
        hashSet.add(Integer.valueOf(etb.A8));
        hashSet.add(Integer.valueOf(etb.v8));
        hashSet.add(Integer.valueOf(etb.s8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(ue6.M0(2131751634, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ro2(this, (byte) 9));
        wn5 wn5Var = this.parentLayout;
        if (wn5Var != null && ((ActionBarLayout) wn5Var).U0) {
            this.simpleActionBar.setBackButtonImage(2131231247);
        }
        this.a = new c30(this, context, (byte) 3);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        eu euVar = new eu((byte) 14, context, this);
        this.b = euVar;
        euVar.x1();
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new a86(1, false));
        frameLayout.addView(this.b, vxe.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setSectionsDrawBackground(true);
        this.b.setOnItemClickListener(new r82(this, context, (byte) 18));
        fd3 fd3Var = new fd3();
        fd3Var.n(350L);
        fd3Var.o(q53.h);
        fd3Var.C = false;
        fd3Var.m = false;
        this.b.setItemAnimator(fd3Var);
        return this.fragmentView;
    }

    @Override
    public final ub9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eub(this.b, 16, new Class[]{vrb.class, bqb.class, li5.class, at7.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.d6));
        int i = etb.M6;
        arrayList.add(new eub(this.b, 0, new Class[]{at7.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, i));
        int i2 = etb.N6;
        arrayList.add(new eub(this.b, 0, new Class[]{at7.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, i2));
        arrayList.add(new eub(this.b, 0, new Class[]{bqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, i));
        arrayList.add(new eub(this.b, 0, new Class[]{bqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, i2));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        sr3.q(this.currentAccount).g();
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        sr3.q(this.currentAccount).s(true);
        t0(true);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        l71.i0 = true;
    }

    @Override
    public final void onResume() {
        super.onResume();
        h83 h83Var = new h83(this, (byte) 1);
        gl.e3(h83Var, 100L);
        l71.d0(new v9c(this, h83Var, System.currentTimeMillis(), (byte) 1));
        if (this.b != null && this.a != null) {
            for (int i = 0; i < this.b.getChildCount(); i++) {
                View childAt = this.b.getChildAt(i);
                zc9 U = this.b.U(childAt);
                if (U != null) {
                    c30 c30Var = this.a;
                    this.b.getClass();
                    c30Var.t(U, RecyclerView.S(childAt));
                }
            }
        }
        t0(false);
    }

    public final void q0() {
        rr3 rr3Var;
        rr3 rr3Var2;
        String str;
        SharedPreferences.Editor edit = fg7.s1(this.currentAccount).Y3.edit();
        for (int i = 0; i < 3; i++) {
            int i2 = this.currentAccount;
            if (i == 0) {
                rr3Var = sr3.q(i2).N;
                rr3Var2 = sr3.q(this.currentAccount).L;
                str = "mobilePreset";
            } else if (i == 1) {
                rr3Var = sr3.q(i2).O;
                rr3Var2 = sr3.q(this.currentAccount).M;
                str = "wifiPreset";
            } else {
                rr3Var = sr3.q(i2).P;
                rr3Var2 = sr3.q(this.currentAccount).K;
                str = "roamingPreset";
            }
            rr3Var.c(rr3Var2);
            rr3Var.g = rr3Var2.b();
            sr3.q(this.currentAccount).Q = 3;
            edit.putInt("currentMobilePreset", 3);
            sr3.q(this.currentAccount).R = 3;
            edit.putInt("currentWifiPreset", 3);
            sr3.q(this.currentAccount).S = 3;
            edit.putInt("currentRoamingPreset", 3);
            edit.putString(str, rr3Var.toString());
        }
        edit.commit();
        sr3.q(this.currentAccount).g();
        for (int i3 = 0; i3 < 3; i3++) {
            sr3.q(this.currentAccount).w(i3);
        }
        this.a.l(this.e, 4);
        t0(false);
    }

    public final void r0(android.content.Context r19, android.view.View r20, int r21, float r22) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.DataSettingsActivity.r0(android.content.Context, android.view.View, int, float):void");
    }

    public final void s0(int i) {
        if (this.b != null && this.a != null) {
            for (int i2 = 0; i2 < this.b.getChildCount(); i2++) {
                zc9 U = this.b.U(this.b.getChildAt(i2));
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
        ArrayList d1 = gl.d1();
        this.c = d1;
        if (d1.size() > 1) {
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
        sr3 downloadController = getDownloadController();
        rr3 rr3Var = downloadController.K;
        rr3 rr3Var2 = downloadController.M;
        rr3 rr3Var3 = downloadController.L;
        if (rr3Var.a(downloadController.o()) && downloadController.K.b() == downloadController.P.g && rr3Var3.a(downloadController.n()) && rr3Var3.b() == downloadController.N.g && rr3Var2.a(downloadController.p()) && rr3Var2.b() == downloadController.O.g) {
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
        c30 c30Var = this.a;
        if (c30Var != null && !z) {
            if (i4 < 0) {
                if (i >= 0) {
                    c30Var.g(this.f);
                    this.a.i(this.resetDownloadRow);
                }
                z = true;
            } else {
                if (i < 0) {
                    c30Var.g(this.f);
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
        boolean z3 = r11.a;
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
        c30 c30Var2 = this.a;
        if (c30Var2 != null && z) {
            c30Var2.f();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
