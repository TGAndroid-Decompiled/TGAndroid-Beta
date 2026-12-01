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
public class ProxyListActivity extends org.telegram.ui.ActionBar.e implements gr7 {
    public int E;
    public final ArrayList F;
    public final ArrayList G;
    public boolean H;
    public c30 a;
    public qb9 b;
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
        hashSet.add(Integer.valueOf(zsb.B6));
        hashSet.add(Integer.valueOf(zsb.b7));
        hashSet.add(Integer.valueOf(zsb.z6));
        hashSet.add(Integer.valueOf(zsb.G6));
        hashSet.add(Integer.valueOf(zsb.L6));
        hashSet.add(Integer.valueOf(zsb.A6));
        hashSet.add(Integer.valueOf(zsb.I6));
        hashSet.add(Integer.valueOf(zsb.d7));
        hashSet.add(Integer.valueOf(zsb.i6));
        hashSet.add(Integer.valueOf(zsb.t8));
        hashSet.add(Integer.valueOf(zsb.A8));
        hashSet.add(Integer.valueOf(zsb.v8));
        hashSet.add(Integer.valueOf(zsb.s8));
        hashSet.add(Integer.valueOf(zsb.d6));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new qd0(false));
        this.simpleActionBar.setTitle(ue6.M0(2131746320, null));
        wn5 wn5Var = this.parentLayout;
        if (wn5Var != null && ((ActionBarLayout) wn5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new is8(this, (byte) 4));
        this.a = new c30(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        qb9 qb9Var = new qb9(context, null);
        this.b = qb9Var;
        qb9Var.x1();
        ((fd3) this.b.getItemAnimator()).C = false;
        ((fd3) this.b.getItemAnimator()).o = q53.f;
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new a86(1, false));
        frameLayout.addView(this.b, rxe.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new aj4(this, (byte) 27));
        this.b.setOnItemLongClickListener(new s19(this));
        nqa A = this.simpleActionBar.A();
        A.b(1, 2131232371, null, null, gl.M(54.0f), null).setContentDescription(ue6.M0(2131744495, null));
        A.b(0, 2131232116, null, null, gl.M(54.0f), null).setContentDescription(ue6.M0(2131751555, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u28(this, context, (byte) 1));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int r9, int r10, java.lang.Object... r11) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProxyListActivity.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e0() {
        ArrayList arrayList = this.G;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            sja.i((rja) obj);
        }
        this.d = false;
        kr7 e = kr7.e();
        int i2 = kr7.D4;
        e.n(this, i2);
        kr7.e().k(i2, new Object[0]);
        kr7.e().b(this, i2);
        g0(true);
        c30 c30Var = this.a;
        if (c30Var != null) {
            c30Var.h(this.useProxyRow, 0);
            this.a.F();
        }
    }

    public final void f0(int i, View view) {
        boolean z;
        int i2 = this.useProxyRow;
        ArrayList arrayList = this.G;
        if (i == i2) {
            if (sja.x1 == null) {
                if (!arrayList.isEmpty()) {
                    sja.x1 = (rja) arrayList.get(0);
                    if (!this.d) {
                        SharedPreferences.Editor edit = fg7.e1().edit();
                        sja.x1.a.i(edit);
                        edit.commit();
                    }
                } else {
                    presentFragment(new e29());
                    return;
                }
            }
            this.d = !this.d;
            g0(true);
            fg7.e1();
            ((wpb) view).setChecked(this.d);
            SharedPreferences.Editor edit2 = fg7.e1().edit();
            edit2.putBoolean("proxy_enabled", this.d);
            edit2.commit();
            ConnectionsManager.setProxySettings(this.d, sja.x1.a);
            kr7 e = kr7.e();
            int i3 = kr7.D4;
            e.n(this, i3);
            kr7.e().k(i3, new Object[0]);
            kr7.e().b(this, i3);
            for (int i4 = this.n; i4 < this.r; i4++) {
                ab9 ab9Var = (ab9) this.b.L(i4);
                if (ab9Var != null) {
                    ((w19) ab9Var.a).b();
                }
            }
        } else if (i == this.w) {
            boolean z2 = !sja.W0;
            sja.W0 = z2;
            ((wpb) view).setChecked(z2);
            sja.x();
            g0(true);
        } else if (i >= this.n && i < this.r) {
            if (!this.F.isEmpty()) {
                this.a.P(i);
                return;
            }
            rja rjaVar = (rja) arrayList.get(i - this.n);
            this.d = true;
            SharedPreferences.Editor edit3 = fg7.e1().edit();
            rjaVar.a.i(edit3);
            edit3.putBoolean("proxy_enabled", this.d);
            edit3.commit();
            sja.x1 = rjaVar;
            for (int i5 = this.n; i5 < this.r; i5++) {
                ab9 ab9Var2 = (ab9) this.b.L(i5);
                if (ab9Var2 != null) {
                    w19 w19Var = (w19) ab9Var2.a;
                    if (w19Var.d == rjaVar) {
                        z = true;
                    } else {
                        z = false;
                    }
                    w19Var.setChecked(z);
                    w19Var.b();
                }
            }
            g0(false);
            ab9 ab9Var3 = (ab9) this.b.L(this.useProxyRow);
            if (ab9Var3 != null) {
                ((wpb) ab9Var3.a).setChecked(true);
            }
            ConnectionsManager.setProxySettings(this.d, sja.x1.a);
        } else if (i == this.proxyAddRow) {
            presentFragment(new e29());
        } else if (i == this.E) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = ue6.M0(2131751536, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.U = M0;
            alertDialog$Builder.g(ue6.M0(2131752562, null), null);
            hdVar.S = ue6.M0(2131751466, null);
            alertDialog$Builder.j(ue6.M0(2131751555, null), new s19(this));
            showDialog(hdVar);
            TextView textView = (TextView) hdVar.c(-1);
            if (textView != null) {
                xtb.X(textView, zsb.q7, null);
            }
        }
    }

    public final void g0(boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProxyListActivity.g0(boolean):void");
    }

    @Override
    public final qb9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ztb(this.b, 262156, new Class[]{w19.class}, new String[]{"valueTextView"}, (Drawable[]) null, (ytb) null, zsb.s6));
        arrayList.add(new ztb(this.b, 262156, new Class[]{w19.class}, new String[]{"valueTextView"}, (Drawable[]) null, (ytb) null, zsb.z6));
        arrayList.add(new ztb(this.b, 262156, new Class[]{w19.class}, new String[]{"valueTextView"}, (Drawable[]) null, (ytb) null, zsb.w6));
        arrayList.add(new ztb(this.b, 262156, new Class[]{w19.class}, new String[]{"valueTextView"}, (Drawable[]) null, (ytb) null, zsb.p7));
        arrayList.add(new ztb(this.b, 0, new Class[]{wpb.class}, new String[]{"checkBox"}, (Drawable[]) null, (ytb) null, zsb.M6));
        arrayList.add(new ztb(this.b, 0, new Class[]{wpb.class}, new String[]{"checkBox"}, (Drawable[]) null, (ytb) null, zsb.N6));
        return arrayList;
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
        sja.t();
        this.c = ConnectionsManager.getInstance(this.currentAccount).getConnectionState();
        kr7.e().b(this, kr7.F4);
        kr7.e().b(this, kr7.D4);
        kr7.e().b(this, kr7.E4);
        kr7.f(this.currentAccount).b(this, kr7.T1);
        boolean z = false;
        if (fg7.e1().getBoolean("proxy_enabled", false) && !sja.v1.isEmpty()) {
            z = true;
        }
        this.d = z;
        g0(true);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        kr7.e().n(this, kr7.F4);
        kr7.e().n(this, kr7.D4);
        kr7.e().n(this, kr7.E4);
        kr7.f(this.currentAccount).n(this, kr7.T1);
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
