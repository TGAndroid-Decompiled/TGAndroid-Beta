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
public class ProxyListActivity extends org.telegram.ui.ActionBar.e implements jr7 {
    public int E;
    public final ArrayList F;
    public final ArrayList G;
    public boolean H;
    public c30 a;
    public tb9 b;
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
        hashSet.add(Integer.valueOf(ctb.B6));
        hashSet.add(Integer.valueOf(ctb.b7));
        hashSet.add(Integer.valueOf(ctb.z6));
        hashSet.add(Integer.valueOf(ctb.G6));
        hashSet.add(Integer.valueOf(ctb.L6));
        hashSet.add(Integer.valueOf(ctb.A6));
        hashSet.add(Integer.valueOf(ctb.I6));
        hashSet.add(Integer.valueOf(ctb.d7));
        hashSet.add(Integer.valueOf(ctb.i6));
        hashSet.add(Integer.valueOf(ctb.t8));
        hashSet.add(Integer.valueOf(ctb.A8));
        hashSet.add(Integer.valueOf(ctb.v8));
        hashSet.add(Integer.valueOf(ctb.s8));
        hashSet.add(Integer.valueOf(ctb.d6));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new qd0(false));
        this.simpleActionBar.setTitle(ve6.M0(2131746320, null));
        xn5 xn5Var = this.parentLayout;
        if (xn5Var != null && ((ActionBarLayout) xn5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ls8(this, (byte) 4));
        this.a = new c30(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        tb9 tb9Var = new tb9(context, null);
        this.b = tb9Var;
        tb9Var.x1();
        ((fd3) this.b.getItemAnimator()).C = false;
        ((fd3) this.b.getItemAnimator()).o = q53.f;
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new b86(1, false));
        frameLayout.addView(this.b, uxe.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new bj4(this, (byte) 27));
        this.b.setOnItemLongClickListener(new v19(this));
        qqa A = this.simpleActionBar.A();
        A.b(1, 2131232371, null, null, gl.M(54.0f), null).setContentDescription(ve6.M0(2131744495, null));
        A.b(0, 2131232116, null, null, gl.M(54.0f), null).setContentDescription(ve6.M0(2131751555, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new x28(this, context, (byte) 1));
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
            vja.i((uja) obj);
        }
        this.d = false;
        nr7 e = nr7.e();
        int i2 = nr7.D4;
        e.n(this, i2);
        nr7.e().k(i2, new Object[0]);
        nr7.e().b(this, i2);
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
            if (vja.x1 == null) {
                if (!arrayList.isEmpty()) {
                    vja.x1 = (uja) arrayList.get(0);
                    if (!this.d) {
                        SharedPreferences.Editor edit = fg7.e1().edit();
                        vja.x1.a.i(edit);
                        edit.commit();
                    }
                } else {
                    presentFragment(new h29());
                    return;
                }
            }
            this.d = !this.d;
            g0(true);
            fg7.e1();
            ((zpb) view).setChecked(this.d);
            SharedPreferences.Editor edit2 = fg7.e1().edit();
            edit2.putBoolean("proxy_enabled", this.d);
            edit2.commit();
            ConnectionsManager.setProxySettings(this.d, vja.x1.a);
            nr7 e = nr7.e();
            int i3 = nr7.D4;
            e.n(this, i3);
            nr7.e().k(i3, new Object[0]);
            nr7.e().b(this, i3);
            for (int i4 = this.n; i4 < this.r; i4++) {
                db9 db9Var = (db9) this.b.L(i4);
                if (db9Var != null) {
                    ((z19) db9Var.a).b();
                }
            }
        } else if (i == this.w) {
            boolean z2 = !vja.W0;
            vja.W0 = z2;
            ((zpb) view).setChecked(z2);
            vja.x();
            g0(true);
        } else if (i >= this.n && i < this.r) {
            if (!this.F.isEmpty()) {
                this.a.P(i);
                return;
            }
            uja ujaVar = (uja) arrayList.get(i - this.n);
            this.d = true;
            SharedPreferences.Editor edit3 = fg7.e1().edit();
            ujaVar.a.i(edit3);
            edit3.putBoolean("proxy_enabled", this.d);
            edit3.commit();
            vja.x1 = ujaVar;
            for (int i5 = this.n; i5 < this.r; i5++) {
                db9 db9Var2 = (db9) this.b.L(i5);
                if (db9Var2 != null) {
                    z19 z19Var = (z19) db9Var2.a;
                    if (z19Var.d == ujaVar) {
                        z = true;
                    } else {
                        z = false;
                    }
                    z19Var.setChecked(z);
                    z19Var.b();
                }
            }
            g0(false);
            db9 db9Var3 = (db9) this.b.L(this.useProxyRow);
            if (db9Var3 != null) {
                ((zpb) db9Var3.a).setChecked(true);
            }
            ConnectionsManager.setProxySettings(this.d, vja.x1.a);
        } else if (i == this.proxyAddRow) {
            presentFragment(new h29());
        } else if (i == this.E) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = ve6.M0(2131751536, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.U = M0;
            alertDialog$Builder.g(ve6.M0(2131752562, null), null);
            hdVar.S = ve6.M0(2131751466, null);
            alertDialog$Builder.j(ve6.M0(2131751555, null), new v19(this));
            showDialog(hdVar);
            TextView textView = (TextView) hdVar.c(-1);
            if (textView != null) {
                aub.X(textView, ctb.q7, null);
            }
        }
    }

    public final void g0(boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProxyListActivity.g0(boolean):void");
    }

    @Override
    public final tb9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cub(this.b, 262156, new Class[]{z19.class}, new String[]{"valueTextView"}, (Drawable[]) null, (bub) null, ctb.s6));
        arrayList.add(new cub(this.b, 262156, new Class[]{z19.class}, new String[]{"valueTextView"}, (Drawable[]) null, (bub) null, ctb.z6));
        arrayList.add(new cub(this.b, 262156, new Class[]{z19.class}, new String[]{"valueTextView"}, (Drawable[]) null, (bub) null, ctb.w6));
        arrayList.add(new cub(this.b, 262156, new Class[]{z19.class}, new String[]{"valueTextView"}, (Drawable[]) null, (bub) null, ctb.p7));
        arrayList.add(new cub(this.b, 0, new Class[]{zpb.class}, new String[]{"checkBox"}, (Drawable[]) null, (bub) null, ctb.M6));
        arrayList.add(new cub(this.b, 0, new Class[]{zpb.class}, new String[]{"checkBox"}, (Drawable[]) null, (bub) null, ctb.N6));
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
        tr3.q(this.currentAccount).g();
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        vja.t();
        this.c = ConnectionsManager.getInstance(this.currentAccount).getConnectionState();
        nr7.e().b(this, nr7.F4);
        nr7.e().b(this, nr7.D4);
        nr7.e().b(this, nr7.E4);
        nr7.f(this.currentAccount).b(this, nr7.T1);
        boolean z = false;
        if (fg7.e1().getBoolean("proxy_enabled", false) && !vja.v1.isEmpty()) {
            z = true;
        }
        this.d = z;
        g0(true);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        nr7.e().n(this, nr7.F4);
        nr7.e().n(this, nr7.D4);
        nr7.e().n(this, nr7.E4);
        nr7.f(this.currentAccount).n(this, nr7.T1);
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
