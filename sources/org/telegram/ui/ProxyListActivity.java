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
public class ProxyListActivity extends org.telegram.ui.ActionBar.e implements zr7 {
    public int E;
    public final ArrayList F;
    public final ArrayList G;
    public boolean H;
    public p30 a;
    public lc9 b;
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
        hashSet.add(Integer.valueOf(wtb.B6));
        hashSet.add(Integer.valueOf(wtb.b7));
        hashSet.add(Integer.valueOf(wtb.z6));
        hashSet.add(Integer.valueOf(wtb.G6));
        hashSet.add(Integer.valueOf(wtb.L6));
        hashSet.add(Integer.valueOf(wtb.A6));
        hashSet.add(Integer.valueOf(wtb.I6));
        hashSet.add(Integer.valueOf(wtb.d7));
        hashSet.add(Integer.valueOf(wtb.i6));
        hashSet.add(Integer.valueOf(wtb.t8));
        hashSet.add(Integer.valueOf(wtb.A8));
        hashSet.add(Integer.valueOf(wtb.v8));
        hashSet.add(Integer.valueOf(wtb.s8));
        hashSet.add(Integer.valueOf(wtb.d6));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new de0(false));
        this.simpleActionBar.setTitle(of6.M0(2131746315, null));
        qo5 qo5Var = this.parentLayout;
        if (qo5Var != null && ((ActionBarLayout) qo5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new at8(this, (byte) 4));
        this.a = new p30(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        lc9 lc9Var = new lc9(context, null);
        this.b = lc9Var;
        lc9Var.y1();
        ((yd3) this.b.getItemAnimator()).C = false;
        ((yd3) this.b.getItemAnimator()).o = j63.f;
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new u86(1, false));
        frameLayout.addView(this.b, sye.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new uj4(this, (byte) 27));
        this.b.setOnItemLongClickListener(new m29(this));
        gra z = this.simpleActionBar.z();
        z.b(1, 2131232371, null, null, ol.M(54.0f), null).setContentDescription(of6.M0(2131744489, null));
        z.b(0, 2131232116, null, null, ol.M(54.0f), null).setContentDescription(of6.M0(2131751555, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new n38(this, context, (byte) 1));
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
            lka.i((kka) obj);
        }
        this.d = false;
        ds7 e = ds7.e();
        int i2 = ds7.D4;
        e.n(this, i2);
        ds7.e().k(i2, new Object[0]);
        ds7.e().b(this, i2);
        h0(true);
        p30 p30Var = this.a;
        if (p30Var != null) {
            p30Var.h(this.useProxyRow, 0);
            this.a.F();
        }
    }

    public final void g0(int i, View view) {
        boolean z;
        int i2 = this.useProxyRow;
        ArrayList arrayList = this.G;
        if (i == i2) {
            if (lka.w1 == null) {
                if (!arrayList.isEmpty()) {
                    lka.w1 = (kka) arrayList.get(0);
                    if (!this.d) {
                        SharedPreferences.Editor edit = yg7.e1().edit();
                        lka.w1.a.i(edit);
                        edit.commit();
                    }
                } else {
                    presentFragment(new y29());
                    return;
                }
            }
            this.d = !this.d;
            h0(true);
            yg7.e1();
            ((tqb) view).setChecked(this.d);
            SharedPreferences.Editor edit2 = yg7.e1().edit();
            edit2.putBoolean("proxy_enabled", this.d);
            edit2.commit();
            ConnectionsManager.setProxySettings(this.d, lka.w1.a);
            ds7 e = ds7.e();
            int i3 = ds7.D4;
            e.n(this, i3);
            ds7.e().k(i3, new Object[0]);
            ds7.e().b(this, i3);
            for (int i4 = this.n; i4 < this.r; i4++) {
                vb9 vb9Var = (vb9) this.b.L(i4);
                if (vb9Var != null) {
                    ((q29) vb9Var.a).b();
                }
            }
        } else if (i == this.w) {
            boolean z2 = !lka.V0;
            lka.V0 = z2;
            ((tqb) view).setChecked(z2);
            lka.x();
            h0(true);
        } else if (i >= this.n && i < this.r) {
            if (!this.F.isEmpty()) {
                this.a.P(i);
                return;
            }
            kka kkaVar = (kka) arrayList.get(i - this.n);
            this.d = true;
            SharedPreferences.Editor edit3 = yg7.e1().edit();
            kkaVar.a.i(edit3);
            edit3.putBoolean("proxy_enabled", this.d);
            edit3.commit();
            lka.w1 = kkaVar;
            for (int i5 = this.n; i5 < this.r; i5++) {
                vb9 vb9Var2 = (vb9) this.b.L(i5);
                if (vb9Var2 != null) {
                    q29 q29Var = (q29) vb9Var2.a;
                    if (q29Var.d == kkaVar) {
                        z = true;
                    } else {
                        z = false;
                    }
                    q29Var.setChecked(z);
                    q29Var.b();
                }
            }
            h0(false);
            vb9 vb9Var3 = (vb9) this.b.L(this.useProxyRow);
            if (vb9Var3 != null) {
                ((tqb) vb9Var3.a).setChecked(true);
            }
            ConnectionsManager.setProxySettings(this.d, lka.w1.a);
        } else if (i == this.proxyAddRow) {
            presentFragment(new y29());
        } else if (i == this.E) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = of6.M0(2131751536, null);
            pd pdVar = alertDialog$Builder.a;
            pdVar.U = M0;
            alertDialog$Builder.g(of6.M0(2131752562, null), null);
            pdVar.S = of6.M0(2131751466, null);
            alertDialog$Builder.j(of6.M0(2131751555, null), new m29(this));
            showDialog(pdVar);
            TextView textView = (TextView) pdVar.c(-1);
            if (textView != null) {
                uub.X(textView, wtb.q7, null);
            }
        }
    }

    @Override
    public final lc9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new wub(this.b, 262156, new Class[]{q29.class}, new String[]{"valueTextView"}, (Drawable[]) null, (vub) null, wtb.s6));
        arrayList.add(new wub(this.b, 262156, new Class[]{q29.class}, new String[]{"valueTextView"}, (Drawable[]) null, (vub) null, wtb.z6));
        arrayList.add(new wub(this.b, 262156, new Class[]{q29.class}, new String[]{"valueTextView"}, (Drawable[]) null, (vub) null, wtb.w6));
        arrayList.add(new wub(this.b, 262156, new Class[]{q29.class}, new String[]{"valueTextView"}, (Drawable[]) null, (vub) null, wtb.p7));
        arrayList.add(new wub(this.b, 0, new Class[]{tqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.M6));
        arrayList.add(new wub(this.b, 0, new Class[]{tqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.N6));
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
        ms3.q(this.currentAccount).g();
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        lka.t();
        this.c = ConnectionsManager.getInstance(this.currentAccount).getConnectionState();
        ds7.e().b(this, ds7.F4);
        ds7.e().b(this, ds7.D4);
        ds7.e().b(this, ds7.E4);
        ds7.f(this.currentAccount).b(this, ds7.T1);
        boolean z = false;
        if (yg7.e1().getBoolean("proxy_enabled", false) && !lka.u1.isEmpty()) {
            z = true;
        }
        this.d = z;
        h0(true);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ds7.e().n(this, ds7.F4);
        ds7.e().n(this, ds7.D4);
        ds7.e().n(this, ds7.E4);
        ds7.f(this.currentAccount).n(this, ds7.T1);
    }

    @Override
    public final void onResume() {
        super.onResume();
        p30 p30Var = this.a;
        if (p30Var != null) {
            p30Var.f();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
