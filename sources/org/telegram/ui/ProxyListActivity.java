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
public class ProxyListActivity extends org.telegram.ui.ActionBar.e implements tw7 {
    public int E;
    public final ArrayList F;
    public final ArrayList G;
    public boolean H;
    public o82 a;
    public bi9 b;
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
        this.F = new ArrayList();
        this.G = new ArrayList();
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(p0c.v6));
        hashSet.add(Integer.valueOf(p0c.V6));
        hashSet.add(Integer.valueOf(p0c.t6));
        hashSet.add(Integer.valueOf(p0c.A6));
        hashSet.add(Integer.valueOf(p0c.F6));
        hashSet.add(Integer.valueOf(p0c.u6));
        hashSet.add(Integer.valueOf(p0c.C6));
        hashSet.add(Integer.valueOf(p0c.X6));
        hashSet.add(Integer.valueOf(p0c.c6));
        hashSet.add(Integer.valueOf(p0c.n8));
        hashSet.add(Integer.valueOf(p0c.u8));
        hashSet.add(Integer.valueOf(p0c.p8));
        hashSet.add(Integer.valueOf(p0c.m8));
        hashSet.add(Integer.valueOf(p0c.X5));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new pe0(false));
        this.simpleActionBar.setTitle(wi6.M0(2131746193, null));
        tr5 tr5Var = this.parentLayout;
        if (tr5Var != null && ((ActionBarLayout) tr5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ey8(this, (byte) 5));
        this.a = new o82(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        bi9 bi9Var = new bi9(context, null);
        this.b = bi9Var;
        bi9Var.z1();
        ((qe3) this.b.getItemAnimator()).C = false;
        ((qe3) this.b.getItemAnimator()).o = a73.f;
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new cc6(1, false));
        frameLayout.addView(this.b, o6f.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new wk4(this, (byte) 28));
        this.b.setOnItemLongClickListener(new f89(this));
        jxa A = this.simpleActionBar.A();
        A.b(1, 2131232377, null, null, bm.M(54.0f), null).setContentDescription(wi6.M0(2131744327, null));
        A.b(0, 2131232122, null, null, bm.M(54.0f), null).setContentDescription(wi6.M0(2131751554, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new x88(this, context, (byte) 1));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int r9, int r10, java.lang.Object... r11) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProxyListActivity.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void f0() {
        ArrayList arrayList = this.G;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            hqa.i((gqa) obj);
        }
        this.d = false;
        xw7 e = xw7.e();
        int i2 = xw7.I4;
        e.n(this, i2);
        xw7.e().k(i2, new Object[0]);
        xw7.e().b(this, i2);
        h0(true);
        o82 o82Var = this.a;
        if (o82Var != null) {
            o82Var.h(this.useProxyRow, 0);
            this.a.F();
        }
    }

    public final void g0(int i, View view) {
        boolean z;
        int i2 = this.useProxyRow;
        ArrayList arrayList = this.G;
        if (i == i2) {
            if (hqa.y1 == null) {
                if (!arrayList.isEmpty()) {
                    hqa.y1 = (gqa) arrayList.get(0);
                    if (!this.d) {
                        SharedPreferences.Editor edit = pk7.e1().edit();
                        hqa.y1.a.i(edit);
                        edit.commit();
                    }
                } else {
                    presentFragment(new q89());
                    return;
                }
            }
            this.d = !this.d;
            h0(true);
            pk7.e1();
            ((kxb) view).setChecked(this.d);
            SharedPreferences.Editor edit2 = pk7.e1().edit();
            edit2.putBoolean("proxy_enabled", this.d);
            edit2.commit();
            ConnectionsManager.setProxySettings(this.d, hqa.y1.a);
            xw7 e = xw7.e();
            int i3 = xw7.I4;
            e.n(this, i3);
            xw7.e().k(i3, new Object[0]);
            xw7.e().b(this, i3);
            for (int i4 = this.n; i4 < this.r; i4++) {
                lh9 lh9Var = (lh9) this.b.N(i4);
                if (lh9Var != null) {
                    ((j89) lh9Var.a).b();
                }
            }
        } else if (i == this.w) {
            boolean z2 = !hqa.X0;
            hqa.X0 = z2;
            ((kxb) view).setChecked(z2);
            hqa.z();
            h0(true);
        } else if (i >= this.n && i < this.r) {
            if (!this.F.isEmpty()) {
                this.a.N(i);
                return;
            }
            gqa gqaVar = (gqa) arrayList.get(i - this.n);
            this.d = true;
            SharedPreferences.Editor edit3 = pk7.e1().edit();
            gqaVar.a.i(edit3);
            edit3.putBoolean("proxy_enabled", this.d);
            edit3.commit();
            hqa.y1 = gqaVar;
            for (int i5 = this.n; i5 < this.r; i5++) {
                lh9 lh9Var2 = (lh9) this.b.N(i5);
                if (lh9Var2 != null) {
                    j89 j89Var = (j89) lh9Var2.a;
                    if (j89Var.d == gqaVar) {
                        z = true;
                    } else {
                        z = false;
                    }
                    j89Var.setChecked(z);
                    j89Var.b();
                }
            }
            h0(false);
            lh9 lh9Var3 = (lh9) this.b.N(this.useProxyRow);
            if (lh9Var3 != null) {
                ((kxb) lh9Var3.a).setChecked(true);
            }
            ConnectionsManager.setProxySettings(this.d, hqa.y1.a);
        } else if (i == this.proxyAddRow) {
            presentFragment(new q89());
        } else if (i == this.E) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = wi6.M0(2131751535, null);
            de deVar = alertDialog$Builder.a;
            deVar.U = M0;
            alertDialog$Builder.g(wi6.M0(2131752564, null), null);
            deVar.S = wi6.M0(2131751465, null);
            alertDialog$Builder.j(wi6.M0(2131751554, null), new f89(this));
            showDialog(deVar);
            TextView textView = (TextView) deVar.d(-1);
            if (textView != null) {
                r1c.X(textView, p0c.k7, null);
            }
        }
    }

    @Override
    public final bi9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new t1c(this.b, 262156, new Class[]{j89.class}, new String[]{"valueTextView"}, (Drawable[]) null, (s1c) null, p0c.m6));
        arrayList.add(new t1c(this.b, 262156, new Class[]{j89.class}, new String[]{"valueTextView"}, (Drawable[]) null, (s1c) null, p0c.t6));
        arrayList.add(new t1c(this.b, 262156, new Class[]{j89.class}, new String[]{"valueTextView"}, (Drawable[]) null, (s1c) null, p0c.q6));
        arrayList.add(new t1c(this.b, 262156, new Class[]{j89.class}, new String[]{"valueTextView"}, (Drawable[]) null, (s1c) null, p0c.j7));
        arrayList.add(new t1c(this.b, 0, new Class[]{kxb.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, p0c.G6));
        arrayList.add(new t1c(this.b, 0, new Class[]{kxb.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, p0c.H6));
        return arrayList;
    }

    public final void h0(boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProxyListActivity.h0(boolean):void");
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (!this.F.isEmpty()) {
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
        ot3.q(this.currentAccount).g();
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        hqa.t();
        this.c = ConnectionsManager.getInstance(this.currentAccount).getConnectionState();
        xw7.e().b(this, xw7.K4);
        xw7.e().b(this, xw7.I4);
        xw7.e().b(this, xw7.J4);
        xw7.f(this.currentAccount).b(this, xw7.V1);
        boolean z = false;
        if (pk7.e1().getBoolean("proxy_enabled", false) && !hqa.w1.isEmpty()) {
            z = true;
        }
        this.d = z;
        h0(true);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        xw7.e().n(this, xw7.K4);
        xw7.e().n(this, xw7.I4);
        xw7.e().n(this, xw7.J4);
        xw7.f(this.currentAccount).n(this, xw7.V1);
    }

    @Override
    public final void onResume() {
        super.onResume();
        o82 o82Var = this.a;
        if (o82Var != null) {
            o82Var.f();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
