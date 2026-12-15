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
public class ProxyListActivity extends org.telegram.ui.ActionBar.e implements nv7 {
    public int E;
    public final ArrayList F;
    public final ArrayList G;
    public boolean H;
    public t82 a;
    public dg9 b;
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
        hashSet.add(Integer.valueOf(cyb.v6));
        hashSet.add(Integer.valueOf(cyb.V6));
        hashSet.add(Integer.valueOf(cyb.t6));
        hashSet.add(Integer.valueOf(cyb.A6));
        hashSet.add(Integer.valueOf(cyb.F6));
        hashSet.add(Integer.valueOf(cyb.u6));
        hashSet.add(Integer.valueOf(cyb.C6));
        hashSet.add(Integer.valueOf(cyb.X6));
        hashSet.add(Integer.valueOf(cyb.c6));
        hashSet.add(Integer.valueOf(cyb.n8));
        hashSet.add(Integer.valueOf(cyb.u8));
        hashSet.add(Integer.valueOf(cyb.p8));
        hashSet.add(Integer.valueOf(cyb.m8));
        hashSet.add(Integer.valueOf(cyb.X5));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new pe0(false));
        this.simpleActionBar.setTitle(hi6.M0(2131746243, null));
        fr5 fr5Var = this.parentLayout;
        if (fr5Var != null && ((ActionBarLayout) fr5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ow8(this, (byte) 4));
        this.a = new t82(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        dg9 dg9Var = new dg9(context, null);
        this.b = dg9Var;
        dg9Var.y1();
        ((ve3) this.b.getItemAnimator()).C = false;
        ((ve3) this.b.getItemAnimator()).o = f73.f;
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new nb6(1, false));
        frameLayout.addView(this.b, h3f.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new zk4(this, (byte) 28));
        this.b.setOnItemLongClickListener(new i69(this));
        hva A = this.simpleActionBar.A();
        A.b(1, 2131232373, null, null, bm.M(54.0f), null).setContentDescription(hi6.M0(2131744406, null));
        A.b(0, 2131232118, null, null, bm.M(54.0f), null).setContentDescription(hi6.M0(2131751557, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new d78(this, context, (byte) 1));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int r9, int r10, java.lang.Object... r11) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProxyListActivity.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void g0() {
        ArrayList arrayList = this.G;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            goa.i((foa) obj);
        }
        this.d = false;
        rv7 e = rv7.e();
        int i2 = rv7.F4;
        e.n(this, i2);
        rv7.e().k(i2, new Object[0]);
        rv7.e().b(this, i2);
        i0(true);
        t82 t82Var = this.a;
        if (t82Var != null) {
            t82Var.h(this.useProxyRow, 0);
            this.a.F();
        }
    }

    @Override
    public final dg9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new gzb(this.b, 262156, new Class[]{m69.class}, new String[]{"valueTextView"}, (Drawable[]) null, (fzb) null, cyb.m6));
        arrayList.add(new gzb(this.b, 262156, new Class[]{m69.class}, new String[]{"valueTextView"}, (Drawable[]) null, (fzb) null, cyb.t6));
        arrayList.add(new gzb(this.b, 262156, new Class[]{m69.class}, new String[]{"valueTextView"}, (Drawable[]) null, (fzb) null, cyb.q6));
        arrayList.add(new gzb(this.b, 262156, new Class[]{m69.class}, new String[]{"valueTextView"}, (Drawable[]) null, (fzb) null, cyb.j7));
        arrayList.add(new gzb(this.b, 0, new Class[]{avb.class}, new String[]{"checkBox"}, (Drawable[]) null, (fzb) null, cyb.G6));
        arrayList.add(new gzb(this.b, 0, new Class[]{avb.class}, new String[]{"checkBox"}, (Drawable[]) null, (fzb) null, cyb.H6));
        return arrayList;
    }

    public final void h0(int i, View view) {
        boolean z;
        int i2 = this.useProxyRow;
        ArrayList arrayList = this.G;
        if (i == i2) {
            if (goa.x1 == null) {
                if (!arrayList.isEmpty()) {
                    goa.x1 = (foa) arrayList.get(0);
                    if (!this.d) {
                        SharedPreferences.Editor edit = lj7.e1().edit();
                        goa.x1.a.i(edit);
                        edit.commit();
                    }
                } else {
                    presentFragment(new t69());
                    return;
                }
            }
            this.d = !this.d;
            i0(true);
            lj7.e1();
            ((avb) view).setChecked(this.d);
            SharedPreferences.Editor edit2 = lj7.e1().edit();
            edit2.putBoolean("proxy_enabled", this.d);
            edit2.commit();
            ConnectionsManager.setProxySettings(this.d, goa.x1.a);
            rv7 e = rv7.e();
            int i3 = rv7.F4;
            e.n(this, i3);
            rv7.e().k(i3, new Object[0]);
            rv7.e().b(this, i3);
            for (int i4 = this.n; i4 < this.r; i4++) {
                nf9 nf9Var = (nf9) this.b.M(i4);
                if (nf9Var != null) {
                    ((m69) nf9Var.a).b();
                }
            }
        } else if (i == this.w) {
            boolean z2 = !goa.W0;
            goa.W0 = z2;
            ((avb) view).setChecked(z2);
            goa.x();
            i0(true);
        } else if (i >= this.n && i < this.r) {
            if (!this.F.isEmpty()) {
                this.a.N(i);
                return;
            }
            foa foaVar = (foa) arrayList.get(i - this.n);
            this.d = true;
            SharedPreferences.Editor edit3 = lj7.e1().edit();
            foaVar.a.i(edit3);
            edit3.putBoolean("proxy_enabled", this.d);
            edit3.commit();
            goa.x1 = foaVar;
            for (int i5 = this.n; i5 < this.r; i5++) {
                nf9 nf9Var2 = (nf9) this.b.M(i5);
                if (nf9Var2 != null) {
                    m69 m69Var = (m69) nf9Var2.a;
                    if (m69Var.d == foaVar) {
                        z = true;
                    } else {
                        z = false;
                    }
                    m69Var.setChecked(z);
                    m69Var.b();
                }
            }
            i0(false);
            nf9 nf9Var3 = (nf9) this.b.M(this.useProxyRow);
            if (nf9Var3 != null) {
                ((avb) nf9Var3.a).setChecked(true);
            }
            ConnectionsManager.setProxySettings(this.d, goa.x1.a);
        } else if (i == this.proxyAddRow) {
            presentFragment(new t69());
        } else if (i == this.E) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = hi6.M0(2131751538, null);
            de deVar = alertDialog$Builder.a;
            deVar.U = M0;
            alertDialog$Builder.g(hi6.M0(2131752564, null), null);
            deVar.S = hi6.M0(2131751468, null);
            alertDialog$Builder.j(hi6.M0(2131751557, null), new i69(this));
            showDialog(deVar);
            TextView textView = (TextView) deVar.d(-1);
            if (textView != null) {
                ezb.X(textView, cyb.k7, null);
            }
        }
    }

    public final void i0(boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProxyListActivity.i0(boolean):void");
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
        kt3.q(this.currentAccount).g();
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        goa.t();
        this.c = ConnectionsManager.getInstance(this.currentAccount).getConnectionState();
        rv7.e().b(this, rv7.H4);
        rv7.e().b(this, rv7.F4);
        rv7.e().b(this, rv7.G4);
        rv7.f(this.currentAccount).b(this, rv7.V1);
        boolean z = false;
        if (lj7.e1().getBoolean("proxy_enabled", false) && !goa.v1.isEmpty()) {
            z = true;
        }
        this.d = z;
        i0(true);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        rv7.e().n(this, rv7.H4);
        rv7.e().n(this, rv7.F4);
        rv7.e().n(this, rv7.G4);
        rv7.f(this.currentAccount).n(this, rv7.V1);
    }

    @Override
    public final void onResume() {
        super.onResume();
        t82 t82Var = this.a;
        if (t82Var != null) {
            t82Var.f();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
