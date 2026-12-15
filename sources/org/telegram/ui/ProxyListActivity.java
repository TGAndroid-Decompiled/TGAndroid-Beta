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
public class ProxyListActivity extends org.telegram.ui.ActionBar.e implements ov7 {
    public int E;
    public final ArrayList F;
    public final ArrayList G;
    public boolean H;
    public t82 a;
    public eg9 b;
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
        hashSet.add(Integer.valueOf(eyb.v6));
        hashSet.add(Integer.valueOf(eyb.V6));
        hashSet.add(Integer.valueOf(eyb.t6));
        hashSet.add(Integer.valueOf(eyb.A6));
        hashSet.add(Integer.valueOf(eyb.F6));
        hashSet.add(Integer.valueOf(eyb.u6));
        hashSet.add(Integer.valueOf(eyb.C6));
        hashSet.add(Integer.valueOf(eyb.X6));
        hashSet.add(Integer.valueOf(eyb.c6));
        hashSet.add(Integer.valueOf(eyb.n8));
        hashSet.add(Integer.valueOf(eyb.u8));
        hashSet.add(Integer.valueOf(eyb.p8));
        hashSet.add(Integer.valueOf(eyb.m8));
        hashSet.add(Integer.valueOf(eyb.X5));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new pe0(false));
        this.simpleActionBar.setTitle(ii6.M0(2131746243, null));
        gr5 gr5Var = this.parentLayout;
        if (gr5Var != null && ((ActionBarLayout) gr5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new pw8(this, (byte) 4));
        this.a = new t82(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        eg9 eg9Var = new eg9(context, null);
        this.b = eg9Var;
        eg9Var.y1();
        ((ve3) this.b.getItemAnimator()).C = false;
        ((ve3) this.b.getItemAnimator()).o = f73.f;
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new ob6(1, false));
        frameLayout.addView(this.b, j3f.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new al4(this, (byte) 28));
        this.b.setOnItemLongClickListener(new j69(this));
        iva A = this.simpleActionBar.A();
        A.b(1, 2131232373, null, null, bm.M(54.0f), null).setContentDescription(ii6.M0(2131744406, null));
        A.b(0, 2131232118, null, null, bm.M(54.0f), null).setContentDescription(ii6.M0(2131751557, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new e78(this, context, (byte) 1));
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
            hoa.i((goa) obj);
        }
        this.d = false;
        sv7 e = sv7.e();
        int i2 = sv7.F4;
        e.n(this, i2);
        sv7.e().k(i2, new Object[0]);
        sv7.e().b(this, i2);
        i0(true);
        t82 t82Var = this.a;
        if (t82Var != null) {
            t82Var.h(this.useProxyRow, 0);
            this.a.F();
        }
    }

    @Override
    public final eg9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new izb(this.b, 262156, new Class[]{n69.class}, new String[]{"valueTextView"}, (Drawable[]) null, (hzb) null, eyb.m6));
        arrayList.add(new izb(this.b, 262156, new Class[]{n69.class}, new String[]{"valueTextView"}, (Drawable[]) null, (hzb) null, eyb.t6));
        arrayList.add(new izb(this.b, 262156, new Class[]{n69.class}, new String[]{"valueTextView"}, (Drawable[]) null, (hzb) null, eyb.q6));
        arrayList.add(new izb(this.b, 262156, new Class[]{n69.class}, new String[]{"valueTextView"}, (Drawable[]) null, (hzb) null, eyb.j7));
        arrayList.add(new izb(this.b, 0, new Class[]{cvb.class}, new String[]{"checkBox"}, (Drawable[]) null, (hzb) null, eyb.G6));
        arrayList.add(new izb(this.b, 0, new Class[]{cvb.class}, new String[]{"checkBox"}, (Drawable[]) null, (hzb) null, eyb.H6));
        return arrayList;
    }

    public final void h0(int i, View view) {
        boolean z;
        int i2 = this.useProxyRow;
        ArrayList arrayList = this.G;
        if (i == i2) {
            if (hoa.x1 == null) {
                if (!arrayList.isEmpty()) {
                    hoa.x1 = (goa) arrayList.get(0);
                    if (!this.d) {
                        SharedPreferences.Editor edit = mj7.e1().edit();
                        hoa.x1.a.i(edit);
                        edit.commit();
                    }
                } else {
                    presentFragment(new u69());
                    return;
                }
            }
            this.d = !this.d;
            i0(true);
            mj7.e1();
            ((cvb) view).setChecked(this.d);
            SharedPreferences.Editor edit2 = mj7.e1().edit();
            edit2.putBoolean("proxy_enabled", this.d);
            edit2.commit();
            ConnectionsManager.setProxySettings(this.d, hoa.x1.a);
            sv7 e = sv7.e();
            int i3 = sv7.F4;
            e.n(this, i3);
            sv7.e().k(i3, new Object[0]);
            sv7.e().b(this, i3);
            for (int i4 = this.n; i4 < this.r; i4++) {
                of9 of9Var = (of9) this.b.M(i4);
                if (of9Var != null) {
                    ((n69) of9Var.a).b();
                }
            }
        } else if (i == this.w) {
            boolean z2 = !hoa.W0;
            hoa.W0 = z2;
            ((cvb) view).setChecked(z2);
            hoa.x();
            i0(true);
        } else if (i >= this.n && i < this.r) {
            if (!this.F.isEmpty()) {
                this.a.N(i);
                return;
            }
            goa goaVar = (goa) arrayList.get(i - this.n);
            this.d = true;
            SharedPreferences.Editor edit3 = mj7.e1().edit();
            goaVar.a.i(edit3);
            edit3.putBoolean("proxy_enabled", this.d);
            edit3.commit();
            hoa.x1 = goaVar;
            for (int i5 = this.n; i5 < this.r; i5++) {
                of9 of9Var2 = (of9) this.b.M(i5);
                if (of9Var2 != null) {
                    n69 n69Var = (n69) of9Var2.a;
                    if (n69Var.d == goaVar) {
                        z = true;
                    } else {
                        z = false;
                    }
                    n69Var.setChecked(z);
                    n69Var.b();
                }
            }
            i0(false);
            of9 of9Var3 = (of9) this.b.M(this.useProxyRow);
            if (of9Var3 != null) {
                ((cvb) of9Var3.a).setChecked(true);
            }
            ConnectionsManager.setProxySettings(this.d, hoa.x1.a);
        } else if (i == this.proxyAddRow) {
            presentFragment(new u69());
        } else if (i == this.E) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = ii6.M0(2131751538, null);
            de deVar = alertDialog$Builder.a;
            deVar.U = M0;
            alertDialog$Builder.g(ii6.M0(2131752564, null), null);
            deVar.S = ii6.M0(2131751468, null);
            alertDialog$Builder.j(ii6.M0(2131751557, null), new j69(this));
            showDialog(deVar);
            TextView textView = (TextView) deVar.d(-1);
            if (textView != null) {
                gzb.X(textView, eyb.k7, null);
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
        lt3.q(this.currentAccount).g();
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        hoa.t();
        this.c = ConnectionsManager.getInstance(this.currentAccount).getConnectionState();
        sv7.e().b(this, sv7.H4);
        sv7.e().b(this, sv7.F4);
        sv7.e().b(this, sv7.G4);
        sv7.f(this.currentAccount).b(this, sv7.V1);
        boolean z = false;
        if (mj7.e1().getBoolean("proxy_enabled", false) && !hoa.v1.isEmpty()) {
            z = true;
        }
        this.d = z;
        i0(true);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        sv7.e().n(this, sv7.H4);
        sv7.e().n(this, sv7.F4);
        sv7.e().n(this, sv7.G4);
        sv7.f(this.currentAccount).n(this, sv7.V1);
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
