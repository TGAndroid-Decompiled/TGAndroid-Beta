package org.telegram.ui;

import android.app.Dialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public class ProxyListActivity extends org.telegram.ui.ActionBar.e implements a38 {
    public int H;
    public final ArrayList I;
    public final ArrayList J;
    public boolean K;
    public ma2 a;
    public oo9 b;
    public int c;
    public boolean d;
    public int e;
    public int f;
    public int h;
    public int n;
    private int proxyAddRow;
    public int r;
    public int s;
    private int useProxyRow;
    public int w;
    public int x;
    public int y;

    public ProxyListActivity() {
        super(null);
        this.I = new ArrayList();
        this.J = new ArrayList();
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ord.v6));
        hashSet.add(Integer.valueOf(ord.V6));
        hashSet.add(Integer.valueOf(ord.t6));
        hashSet.add(Integer.valueOf(ord.A6));
        hashSet.add(Integer.valueOf(ord.F6));
        hashSet.add(Integer.valueOf(ord.u6));
        hashSet.add(Integer.valueOf(ord.C6));
        hashSet.add(Integer.valueOf(ord.X6));
        hashSet.add(Integer.valueOf(ord.c6));
        hashSet.add(Integer.valueOf(ord.n8));
        hashSet.add(Integer.valueOf(ord.u8));
        hashSet.add(Integer.valueOf(ord.p8));
        hashSet.add(Integer.valueOf(ord.m8));
        hashSet.add(Integer.valueOf(ord.X5));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new yf0(false));
        this.simpleActionBar.setTitle(qo6.M0(2131746165, null));
        yw5 yw5Var = this.parentLayout;
        if (yw5Var != null && ((ActionBarLayout) yw5Var).W0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new q49(this, (byte) 5));
        this.a = new ma2(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        oo9 oo9Var = new oo9(context, null);
        this.b = oo9Var;
        oo9Var.z1();
        ((lh3) this.b.getItemAnimator()).C = false;
        ((lh3) this.b.getItemAnimator()).o = d93.f;
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new xh6(1, false));
        frameLayout.addView(this.b, tzg.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new uo4(this, (byte) 29));
        this.b.setOnItemLongClickListener(new se9(this));
        t4b B = this.simpleActionBar.B();
        B.b(1, 2131232378, null, null, an.M(54.0f), null).setContentDescription(qo6.M0(2131744299, null));
        B.b(0, 2131232123, null, null, an.M(54.0f), null).setContentDescription(qo6.M0(2131751521, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ef8(this, context, (byte) 1));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int r9, int r10, java.lang.Object... r11) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProxyListActivity.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    @Override
    public final oo9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ssd(this.b, 262156, new Class[]{we9.class}, new String[]{"valueTextView"}, (Drawable[]) null, (rsd) null, ord.m6));
        arrayList.add(new ssd(this.b, 262156, new Class[]{we9.class}, new String[]{"valueTextView"}, (Drawable[]) null, (rsd) null, ord.t6));
        arrayList.add(new ssd(this.b, 262156, new Class[]{we9.class}, new String[]{"valueTextView"}, (Drawable[]) null, (rsd) null, ord.q6));
        arrayList.add(new ssd(this.b, 262156, new Class[]{we9.class}, new String[]{"valueTextView"}, (Drawable[]) null, (rsd) null, ord.j7));
        arrayList.add(new ssd(this.b, 0, new Class[]{lod.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, ord.G6));
        arrayList.add(new ssd(this.b, 0, new Class[]{lod.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, ord.H6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void n0() {
        ArrayList arrayList = this.J;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            pxa.i((oxa) obj);
        }
        this.d = false;
        e38 e = e38.e();
        int i2 = e38.J4;
        e.n(this, i2);
        e38.e().k(i2, new Object[0]);
        e38.e().b(this, i2);
        p0(true);
        ma2 ma2Var = this.a;
        if (ma2Var != null) {
            ma2Var.h(this.useProxyRow, 0);
            this.a.F();
        }
    }

    public final void o0(int i, View view) {
        boolean z;
        int i2 = this.useProxyRow;
        ArrayList arrayList = this.J;
        if (i == i2) {
            if (pxa.x1 == null) {
                if (!arrayList.isEmpty()) {
                    pxa.x1 = (oxa) arrayList.get(0);
                    if (!this.d) {
                        SharedPreferences.Editor edit = kq7.g1().edit();
                        pxa.x1.a.i(edit);
                        edit.commit();
                    }
                } else {
                    presentFragment(new df9());
                    return;
                }
            }
            this.d = !this.d;
            p0(true);
            kq7.g1();
            ((lod) view).setChecked(this.d);
            SharedPreferences.Editor edit2 = kq7.g1().edit();
            edit2.putBoolean("proxy_enabled", this.d);
            edit2.commit();
            ConnectionsManager.setProxySettings(this.d, pxa.x1.a);
            e38 e = e38.e();
            int i3 = e38.J4;
            e.n(this, i3);
            e38.e().k(i3, new Object[0]);
            e38.e().b(this, i3);
            for (int i4 = this.n; i4 < this.r; i4++) {
                yn9 yn9Var = (yn9) this.b.N(i4);
                if (yn9Var != null) {
                    ((we9) yn9Var.a).b();
                }
            }
        } else if (i == this.w) {
            boolean z2 = !pxa.W0;
            pxa.W0 = z2;
            ((lod) view).setChecked(z2);
            pxa.z();
            p0(true);
        } else if (i >= this.n && i < this.r) {
            if (!this.I.isEmpty()) {
                this.a.N(i);
                return;
            }
            oxa oxaVar = (oxa) arrayList.get(i - this.n);
            this.d = true;
            SharedPreferences.Editor edit3 = kq7.g1().edit();
            oxaVar.a.i(edit3);
            edit3.putBoolean("proxy_enabled", this.d);
            edit3.commit();
            pxa.x1 = oxaVar;
            for (int i5 = this.n; i5 < this.r; i5++) {
                yn9 yn9Var2 = (yn9) this.b.N(i5);
                if (yn9Var2 != null) {
                    we9 we9Var = (we9) yn9Var2.a;
                    if (we9Var.d == oxaVar) {
                        z = true;
                    } else {
                        z = false;
                    }
                    we9Var.setChecked(z);
                    we9Var.b();
                }
            }
            p0(false);
            yn9 yn9Var3 = (yn9) this.b.N(this.useProxyRow);
            if (yn9Var3 != null) {
                ((lod) yn9Var3.a).setChecked(true);
            }
            ConnectionsManager.setProxySettings(this.d, pxa.x1.a);
        } else if (i == this.proxyAddRow) {
            presentFragment(new df9());
        } else if (i == this.H) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = qo6.M0(2131751502, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.X = M0;
            alertDialog$Builder.g(qo6.M0(2131752532, null), null);
            dfVar.V = qo6.M0(2131751432, null);
            alertDialog$Builder.j(qo6.M0(2131751521, null), new se9(this));
            showDialog(dfVar);
            TextView textView = (TextView) dfVar.d(-1);
            if (textView != null) {
                qsd.X(textView, ord.k7, null);
            }
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (!this.I.isEmpty()) {
            if (z) {
                this.a.F();
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        cx3.q(this.currentAccount).g();
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        pxa.t();
        this.c = ConnectionsManager.getInstance(this.currentAccount).getConnectionState();
        e38.e().b(this, e38.L4);
        e38.e().b(this, e38.J4);
        e38.e().b(this, e38.K4);
        e38.f(this.currentAccount).b(this, e38.V1);
        boolean z = false;
        if (kq7.g1().getBoolean("proxy_enabled", false) && !pxa.v1.isEmpty()) {
            z = true;
        }
        this.d = z;
        p0(true);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        e38.e().n(this, e38.L4);
        e38.e().n(this, e38.J4);
        e38.e().n(this, e38.K4);
        e38.f(this.currentAccount).n(this, e38.V1);
    }

    @Override
    public final void onResume() {
        super.onResume();
        ma2 ma2Var = this.a;
        if (ma2Var != null) {
            ma2Var.f();
        }
    }

    public final void p0(boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProxyListActivity.p0(boolean):void");
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
