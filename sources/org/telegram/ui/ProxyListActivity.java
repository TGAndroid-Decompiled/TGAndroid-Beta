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
public class ProxyListActivity extends org.telegram.ui.ActionBar.e implements f38 {
    public int H;
    public final ArrayList I;
    public final ArrayList J;
    public boolean K;
    public ta2 a;
    public uo9 b;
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
        hashSet.add(Integer.valueOf(l8c.v6));
        hashSet.add(Integer.valueOf(l8c.V6));
        hashSet.add(Integer.valueOf(l8c.t6));
        hashSet.add(Integer.valueOf(l8c.A6));
        hashSet.add(Integer.valueOf(l8c.F6));
        hashSet.add(Integer.valueOf(l8c.u6));
        hashSet.add(Integer.valueOf(l8c.C6));
        hashSet.add(Integer.valueOf(l8c.X6));
        hashSet.add(Integer.valueOf(l8c.c6));
        hashSet.add(Integer.valueOf(l8c.n8));
        hashSet.add(Integer.valueOf(l8c.u8));
        hashSet.add(Integer.valueOf(l8c.p8));
        hashSet.add(Integer.valueOf(l8c.m8));
        hashSet.add(Integer.valueOf(l8c.X5));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new ag0(false));
        this.simpleActionBar.setTitle(xo6.M0(2131746162, null));
        hx5 hx5Var = this.parentLayout;
        if (hx5Var != null && ((ActionBarLayout) hx5Var).W0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new v49(this, (byte) 5));
        this.a = new ta2(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        uo9 uo9Var = new uo9(context, null);
        this.b = uo9Var;
        uo9Var.z1();
        ((th3) this.b.getItemAnimator()).C = false;
        ((th3) this.b.getItemAnimator()).o = m93.f;
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new di6(1, false));
        frameLayout.addView(this.b, mgf.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new ep4(this, (byte) 29));
        this.b.setOnItemLongClickListener(new ve9(this));
        b5b B = this.simpleActionBar.B();
        B.b(1, 2131232378, null, null, cn.M(54.0f), null).setContentDescription(xo6.M0(2131744296, null));
        B.b(0, 2131232123, null, null, cn.M(54.0f), null).setContentDescription(xo6.M0(2131751521, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new jf8(this, context, (byte) 1));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int r9, int r10, java.lang.Object... r11) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProxyListActivity.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    @Override
    public final uo9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new p9c(this.b, 262156, new Class[]{ze9.class}, new String[]{"valueTextView"}, (Drawable[]) null, (o9c) null, l8c.m6));
        arrayList.add(new p9c(this.b, 262156, new Class[]{ze9.class}, new String[]{"valueTextView"}, (Drawable[]) null, (o9c) null, l8c.t6));
        arrayList.add(new p9c(this.b, 262156, new Class[]{ze9.class}, new String[]{"valueTextView"}, (Drawable[]) null, (o9c) null, l8c.q6));
        arrayList.add(new p9c(this.b, 262156, new Class[]{ze9.class}, new String[]{"valueTextView"}, (Drawable[]) null, (o9c) null, l8c.j7));
        arrayList.add(new p9c(this.b, 0, new Class[]{g5c.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, l8c.G6));
        arrayList.add(new p9c(this.b, 0, new Class[]{g5c.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, l8c.H6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void m0() {
        ArrayList arrayList = this.J;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            yxa.i((xxa) obj);
        }
        this.d = false;
        j38 e = j38.e();
        int i2 = j38.J4;
        e.n(this, i2);
        j38.e().k(i2, new Object[0]);
        j38.e().b(this, i2);
        o0(true);
        ta2 ta2Var = this.a;
        if (ta2Var != null) {
            ta2Var.h(this.useProxyRow, 0);
            this.a.F();
        }
    }

    public final void n0(int i, View view) {
        boolean z;
        int i2 = this.useProxyRow;
        ArrayList arrayList = this.J;
        if (i == i2) {
            if (yxa.x1 == null) {
                if (!arrayList.isEmpty()) {
                    yxa.x1 = (xxa) arrayList.get(0);
                    if (!this.d) {
                        SharedPreferences.Editor edit = pq7.f1().edit();
                        yxa.x1.a.i(edit);
                        edit.commit();
                    }
                } else {
                    presentFragment(new gf9());
                    return;
                }
            }
            this.d = !this.d;
            o0(true);
            pq7.f1();
            ((g5c) view).setChecked(this.d);
            SharedPreferences.Editor edit2 = pq7.f1().edit();
            edit2.putBoolean("proxy_enabled", this.d);
            edit2.commit();
            ConnectionsManager.setProxySettings(this.d, yxa.x1.a);
            j38 e = j38.e();
            int i3 = j38.J4;
            e.n(this, i3);
            j38.e().k(i3, new Object[0]);
            j38.e().b(this, i3);
            for (int i4 = this.n; i4 < this.r; i4++) {
                eo9 eo9Var = (eo9) this.b.N(i4);
                if (eo9Var != null) {
                    ((ze9) eo9Var.a).b();
                }
            }
        } else if (i == this.w) {
            boolean z2 = !yxa.W0;
            yxa.W0 = z2;
            ((g5c) view).setChecked(z2);
            yxa.z();
            o0(true);
        } else if (i >= this.n && i < this.r) {
            if (!this.I.isEmpty()) {
                this.a.N(i);
                return;
            }
            xxa xxaVar = (xxa) arrayList.get(i - this.n);
            this.d = true;
            SharedPreferences.Editor edit3 = pq7.f1().edit();
            xxaVar.a.i(edit3);
            edit3.putBoolean("proxy_enabled", this.d);
            edit3.commit();
            yxa.x1 = xxaVar;
            for (int i5 = this.n; i5 < this.r; i5++) {
                eo9 eo9Var2 = (eo9) this.b.N(i5);
                if (eo9Var2 != null) {
                    ze9 ze9Var = (ze9) eo9Var2.a;
                    if (ze9Var.d == xxaVar) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ze9Var.setChecked(z);
                    ze9Var.b();
                }
            }
            o0(false);
            eo9 eo9Var3 = (eo9) this.b.N(this.useProxyRow);
            if (eo9Var3 != null) {
                ((g5c) eo9Var3.a).setChecked(true);
            }
            ConnectionsManager.setProxySettings(this.d, yxa.x1.a);
        } else if (i == this.proxyAddRow) {
            presentFragment(new gf9());
        } else if (i == this.H) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = xo6.M0(2131751502, null);
            ef efVar = alertDialog$Builder.a;
            efVar.X = M0;
            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
            efVar.V = xo6.M0(2131751432, null);
            alertDialog$Builder.j(xo6.M0(2131751521, null), new ve9(this));
            showDialog(efVar);
            TextView textView = (TextView) efVar.d(-1);
            if (textView != null) {
                n9c.X(textView, l8c.k7, null);
            }
        }
    }

    public final void o0(boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProxyListActivity.o0(boolean):void");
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
        ix3.q(this.currentAccount).g();
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        yxa.t();
        this.c = ConnectionsManager.getInstance(this.currentAccount).getConnectionState();
        j38.e().b(this, j38.L4);
        j38.e().b(this, j38.J4);
        j38.e().b(this, j38.K4);
        j38.f(this.currentAccount).b(this, j38.V1);
        boolean z = false;
        if (pq7.f1().getBoolean("proxy_enabled", false) && !yxa.v1.isEmpty()) {
            z = true;
        }
        this.d = z;
        o0(true);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        j38.e().n(this, j38.L4);
        j38.e().n(this, j38.J4);
        j38.e().n(this, j38.K4);
        j38.f(this.currentAccount).n(this, j38.V1);
    }

    @Override
    public final void onResume() {
        super.onResume();
        ta2 ta2Var = this.a;
        if (ta2Var != null) {
            ta2Var.f();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
