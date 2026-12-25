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
public class ProxyListActivity extends org.telegram.ui.ActionBar.e implements r28 {
    public int H;
    public final ArrayList I;
    public final ArrayList J;
    public boolean K;
    public ra2 a;
    public un9 b;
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
        hashSet.add(Integer.valueOf(d7c.v6));
        hashSet.add(Integer.valueOf(d7c.V6));
        hashSet.add(Integer.valueOf(d7c.t6));
        hashSet.add(Integer.valueOf(d7c.A6));
        hashSet.add(Integer.valueOf(d7c.F6));
        hashSet.add(Integer.valueOf(d7c.u6));
        hashSet.add(Integer.valueOf(d7c.C6));
        hashSet.add(Integer.valueOf(d7c.X6));
        hashSet.add(Integer.valueOf(d7c.c6));
        hashSet.add(Integer.valueOf(d7c.n8));
        hashSet.add(Integer.valueOf(d7c.u8));
        hashSet.add(Integer.valueOf(d7c.p8));
        hashSet.add(Integer.valueOf(d7c.m8));
        hashSet.add(Integer.valueOf(d7c.X5));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new ag0(false));
        this.simpleActionBar.setTitle(uo6.M0(2131746165, null));
        dx5 dx5Var = this.parentLayout;
        if (dx5Var != null && ((ActionBarLayout) dx5Var).W0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new y39(this, (byte) 4));
        this.a = new ra2(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        un9 un9Var = new un9(context, null);
        this.b = un9Var;
        un9Var.z1();
        ((rh3) this.b.getItemAnimator()).C = false;
        ((rh3) this.b.getItemAnimator()).o = k93.f;
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new bi6(1, false));
        frameLayout.addView(this.b, eff.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new cp4(this, (byte) 29));
        this.b.setOnItemLongClickListener(new wd9(this));
        b4b C = this.simpleActionBar.C();
        C.b(1, 2131232378, null, null, cn.M(54.0f), null).setContentDescription(uo6.M0(2131744299, null));
        C.b(0, 2131232123, null, null, cn.M(54.0f), null).setContentDescription(uo6.M0(2131751521, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new je8(this, context, (byte) 1));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int r9, int r10, java.lang.Object... r11) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProxyListActivity.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    @Override
    public final un9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new h8c(this.b, 262156, new Class[]{ae9.class}, new String[]{"valueTextView"}, (Drawable[]) null, (g8c) null, d7c.m6));
        arrayList.add(new h8c(this.b, 262156, new Class[]{ae9.class}, new String[]{"valueTextView"}, (Drawable[]) null, (g8c) null, d7c.t6));
        arrayList.add(new h8c(this.b, 262156, new Class[]{ae9.class}, new String[]{"valueTextView"}, (Drawable[]) null, (g8c) null, d7c.q6));
        arrayList.add(new h8c(this.b, 262156, new Class[]{ae9.class}, new String[]{"valueTextView"}, (Drawable[]) null, (g8c) null, d7c.j7));
        arrayList.add(new h8c(this.b, 0, new Class[]{a4c.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, d7c.G6));
        arrayList.add(new h8c(this.b, 0, new Class[]{a4c.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, d7c.H6));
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
            xwa.i((wwa) obj);
        }
        this.d = false;
        v28 e = v28.e();
        int i2 = v28.J4;
        e.n(this, i2);
        v28.e().k(i2, new Object[0]);
        v28.e().b(this, i2);
        o0(true);
        ra2 ra2Var = this.a;
        if (ra2Var != null) {
            ra2Var.h(this.useProxyRow, 0);
            this.a.F();
        }
    }

    public final void n0(int i, View view) {
        boolean z;
        int i2 = this.useProxyRow;
        ArrayList arrayList = this.J;
        if (i == i2) {
            if (xwa.x1 == null) {
                if (!arrayList.isEmpty()) {
                    xwa.x1 = (wwa) arrayList.get(0);
                    if (!this.d) {
                        SharedPreferences.Editor edit = cq7.g1().edit();
                        xwa.x1.a.i(edit);
                        edit.commit();
                    }
                } else {
                    presentFragment(new he9());
                    return;
                }
            }
            this.d = !this.d;
            o0(true);
            cq7.g1();
            ((a4c) view).setChecked(this.d);
            SharedPreferences.Editor edit2 = cq7.g1().edit();
            edit2.putBoolean("proxy_enabled", this.d);
            edit2.commit();
            ConnectionsManager.setProxySettings(this.d, xwa.x1.a);
            v28 e = v28.e();
            int i3 = v28.J4;
            e.n(this, i3);
            v28.e().k(i3, new Object[0]);
            v28.e().b(this, i3);
            for (int i4 = this.n; i4 < this.r; i4++) {
                en9 en9Var = (en9) this.b.N(i4);
                if (en9Var != null) {
                    ((ae9) en9Var.a).b();
                }
            }
        } else if (i == this.w) {
            boolean z2 = !xwa.W0;
            xwa.W0 = z2;
            ((a4c) view).setChecked(z2);
            xwa.z();
            o0(true);
        } else if (i >= this.n && i < this.r) {
            if (!this.I.isEmpty()) {
                this.a.N(i);
                return;
            }
            wwa wwaVar = (wwa) arrayList.get(i - this.n);
            this.d = true;
            SharedPreferences.Editor edit3 = cq7.g1().edit();
            wwaVar.a.i(edit3);
            edit3.putBoolean("proxy_enabled", this.d);
            edit3.commit();
            xwa.x1 = wwaVar;
            for (int i5 = this.n; i5 < this.r; i5++) {
                en9 en9Var2 = (en9) this.b.N(i5);
                if (en9Var2 != null) {
                    ae9 ae9Var = (ae9) en9Var2.a;
                    if (ae9Var.d == wwaVar) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ae9Var.setChecked(z);
                    ae9Var.b();
                }
            }
            o0(false);
            en9 en9Var3 = (en9) this.b.N(this.useProxyRow);
            if (en9Var3 != null) {
                ((a4c) en9Var3.a).setChecked(true);
            }
            ConnectionsManager.setProxySettings(this.d, xwa.x1.a);
        } else if (i == this.proxyAddRow) {
            presentFragment(new he9());
        } else if (i == this.H) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = uo6.M0(2131751502, null);
            ef efVar = alertDialog$Builder.a;
            efVar.X = M0;
            alertDialog$Builder.g(uo6.M0(2131752532, null), null);
            efVar.V = uo6.M0(2131751432, null);
            alertDialog$Builder.j(uo6.M0(2131751521, null), new wd9(this));
            showDialog(efVar);
            TextView textView = (TextView) efVar.d(-1);
            if (textView != null) {
                f8c.X(textView, d7c.k7, null);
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
        gx3.q(this.currentAccount).g();
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        xwa.t();
        this.c = ConnectionsManager.getInstance(this.currentAccount).getConnectionState();
        v28.e().b(this, v28.L4);
        v28.e().b(this, v28.J4);
        v28.e().b(this, v28.K4);
        v28.f(this.currentAccount).b(this, v28.V1);
        boolean z = false;
        if (cq7.g1().getBoolean("proxy_enabled", false) && !xwa.v1.isEmpty()) {
            z = true;
        }
        this.d = z;
        o0(true);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        v28.e().n(this, v28.L4);
        v28.e().n(this, v28.J4);
        v28.e().n(this, v28.K4);
        v28.f(this.currentAccount).n(this, v28.V1);
    }

    @Override
    public final void onResume() {
        super.onResume();
        ra2 ra2Var = this.a;
        if (ra2Var != null) {
            ra2Var.f();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
