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
public class ProxyListActivity extends org.telegram.ui.ActionBar.e implements kr7 {
    public int E;
    public final ArrayList F;
    public final ArrayList G;
    public boolean H;
    public c30 a;
    public ub9 b;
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
        hashSet.add(Integer.valueOf(etb.B6));
        hashSet.add(Integer.valueOf(etb.b7));
        hashSet.add(Integer.valueOf(etb.z6));
        hashSet.add(Integer.valueOf(etb.G6));
        hashSet.add(Integer.valueOf(etb.L6));
        hashSet.add(Integer.valueOf(etb.A6));
        hashSet.add(Integer.valueOf(etb.I6));
        hashSet.add(Integer.valueOf(etb.d7));
        hashSet.add(Integer.valueOf(etb.i6));
        hashSet.add(Integer.valueOf(etb.t8));
        hashSet.add(Integer.valueOf(etb.A8));
        hashSet.add(Integer.valueOf(etb.v8));
        hashSet.add(Integer.valueOf(etb.s8));
        hashSet.add(Integer.valueOf(etb.d6));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new qd0(false));
        this.simpleActionBar.setTitle(ue6.M0(2131746318, null));
        wn5 wn5Var = this.parentLayout;
        if (wn5Var != null && ((ActionBarLayout) wn5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ms8(this, (byte) 4));
        this.a = new c30(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ub9 ub9Var = new ub9(context, null);
        this.b = ub9Var;
        ub9Var.x1();
        ((fd3) this.b.getItemAnimator()).C = false;
        ((fd3) this.b.getItemAnimator()).o = q53.f;
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new a86(1, false));
        frameLayout.addView(this.b, vxe.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new aj4(this, (byte) 27));
        this.b.setOnItemLongClickListener(new w19(this));
        rqa A = this.simpleActionBar.A();
        A.b(1, 2131232371, null, null, gl.M(54.0f), null).setContentDescription(ue6.M0(2131744493, null));
        A.b(0, 2131232116, null, null, gl.M(54.0f), null).setContentDescription(ue6.M0(2131751555, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new y28(this, context, (byte) 1));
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
            wja.i((vja) obj);
        }
        this.d = false;
        or7 e = or7.e();
        int i2 = or7.D4;
        e.n(this, i2);
        or7.e().k(i2, new Object[0]);
        or7.e().b(this, i2);
        h0(true);
        c30 c30Var = this.a;
        if (c30Var != null) {
            c30Var.h(this.useProxyRow, 0);
            this.a.F();
        }
    }

    public final void g0(int i, View view) {
        boolean z;
        int i2 = this.useProxyRow;
        ArrayList arrayList = this.G;
        if (i == i2) {
            if (wja.x1 == null) {
                if (!arrayList.isEmpty()) {
                    wja.x1 = (vja) arrayList.get(0);
                    if (!this.d) {
                        SharedPreferences.Editor edit = fg7.e1().edit();
                        wja.x1.a.i(edit);
                        edit.commit();
                    }
                } else {
                    presentFragment(new i29());
                    return;
                }
            }
            this.d = !this.d;
            h0(true);
            fg7.e1();
            ((bqb) view).setChecked(this.d);
            SharedPreferences.Editor edit2 = fg7.e1().edit();
            edit2.putBoolean("proxy_enabled", this.d);
            edit2.commit();
            ConnectionsManager.setProxySettings(this.d, wja.x1.a);
            or7 e = or7.e();
            int i3 = or7.D4;
            e.n(this, i3);
            or7.e().k(i3, new Object[0]);
            or7.e().b(this, i3);
            for (int i4 = this.n; i4 < this.r; i4++) {
                eb9 eb9Var = (eb9) this.b.L(i4);
                if (eb9Var != null) {
                    ((a29) eb9Var.a).b();
                }
            }
        } else if (i == this.w) {
            boolean z2 = !wja.W0;
            wja.W0 = z2;
            ((bqb) view).setChecked(z2);
            wja.x();
            h0(true);
        } else if (i >= this.n && i < this.r) {
            if (!this.F.isEmpty()) {
                this.a.P(i);
                return;
            }
            vja vjaVar = (vja) arrayList.get(i - this.n);
            this.d = true;
            SharedPreferences.Editor edit3 = fg7.e1().edit();
            vjaVar.a.i(edit3);
            edit3.putBoolean("proxy_enabled", this.d);
            edit3.commit();
            wja.x1 = vjaVar;
            for (int i5 = this.n; i5 < this.r; i5++) {
                eb9 eb9Var2 = (eb9) this.b.L(i5);
                if (eb9Var2 != null) {
                    a29 a29Var = (a29) eb9Var2.a;
                    if (a29Var.d == vjaVar) {
                        z = true;
                    } else {
                        z = false;
                    }
                    a29Var.setChecked(z);
                    a29Var.b();
                }
            }
            h0(false);
            eb9 eb9Var3 = (eb9) this.b.L(this.useProxyRow);
            if (eb9Var3 != null) {
                ((bqb) eb9Var3.a).setChecked(true);
            }
            ConnectionsManager.setProxySettings(this.d, wja.x1.a);
        } else if (i == this.proxyAddRow) {
            presentFragment(new i29());
        } else if (i == this.E) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = ue6.M0(2131751536, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.U = M0;
            alertDialog$Builder.g(ue6.M0(2131752562, null), null);
            hdVar.S = ue6.M0(2131751466, null);
            alertDialog$Builder.j(ue6.M0(2131751555, null), new w19(this));
            showDialog(hdVar);
            TextView textView = (TextView) hdVar.c(-1);
            if (textView != null) {
                cub.X(textView, etb.q7, null);
            }
        }
    }

    @Override
    public final ub9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eub(this.b, 262156, new Class[]{a29.class}, new String[]{"valueTextView"}, (Drawable[]) null, (dub) null, etb.s6));
        arrayList.add(new eub(this.b, 262156, new Class[]{a29.class}, new String[]{"valueTextView"}, (Drawable[]) null, (dub) null, etb.z6));
        arrayList.add(new eub(this.b, 262156, new Class[]{a29.class}, new String[]{"valueTextView"}, (Drawable[]) null, (dub) null, etb.w6));
        arrayList.add(new eub(this.b, 262156, new Class[]{a29.class}, new String[]{"valueTextView"}, (Drawable[]) null, (dub) null, etb.p7));
        arrayList.add(new eub(this.b, 0, new Class[]{bqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, etb.M6));
        arrayList.add(new eub(this.b, 0, new Class[]{bqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, etb.N6));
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
        sr3.q(this.currentAccount).g();
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        wja.t();
        this.c = ConnectionsManager.getInstance(this.currentAccount).getConnectionState();
        or7.e().b(this, or7.F4);
        or7.e().b(this, or7.D4);
        or7.e().b(this, or7.E4);
        or7.f(this.currentAccount).b(this, or7.T1);
        boolean z = false;
        if (fg7.e1().getBoolean("proxy_enabled", false) && !wja.v1.isEmpty()) {
            z = true;
        }
        this.d = z;
        h0(true);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        or7.e().n(this, or7.F4);
        or7.e().n(this, or7.D4);
        or7.e().n(this, or7.E4);
        or7.f(this.currentAccount).n(this, or7.T1);
    }

    @Override
    public final void onResume() {
        super.onResume();
        c30 c30Var = this.a;
        if (c30Var != null) {
            c30Var.f();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
