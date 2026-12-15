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
public class ProxyListActivity extends org.telegram.ui.ActionBar.e implements qv7 {
    public int E;
    public final ArrayList F;
    public final ArrayList G;
    public boolean H;
    public t82 a;
    public gg9 b;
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
        hashSet.add(Integer.valueOf(gyb.v6));
        hashSet.add(Integer.valueOf(gyb.V6));
        hashSet.add(Integer.valueOf(gyb.t6));
        hashSet.add(Integer.valueOf(gyb.A6));
        hashSet.add(Integer.valueOf(gyb.F6));
        hashSet.add(Integer.valueOf(gyb.u6));
        hashSet.add(Integer.valueOf(gyb.C6));
        hashSet.add(Integer.valueOf(gyb.X6));
        hashSet.add(Integer.valueOf(gyb.c6));
        hashSet.add(Integer.valueOf(gyb.n8));
        hashSet.add(Integer.valueOf(gyb.u8));
        hashSet.add(Integer.valueOf(gyb.p8));
        hashSet.add(Integer.valueOf(gyb.m8));
        hashSet.add(Integer.valueOf(gyb.X5));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new pe0(false));
        this.simpleActionBar.setTitle(ki6.M0(2131746243, null));
        ir5 ir5Var = this.parentLayout;
        if (ir5Var != null && ((ActionBarLayout) ir5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new rw8(this, (byte) 4));
        this.a = new t82(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        gg9 gg9Var = new gg9(context, null);
        this.b = gg9Var;
        gg9Var.y1();
        ((ve3) this.b.getItemAnimator()).C = false;
        ((ve3) this.b.getItemAnimator()).o = f73.f;
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new qb6(1, false));
        frameLayout.addView(this.b, l3f.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new al4(this, (byte) 28));
        this.b.setOnItemLongClickListener(new l69(this));
        kva A = this.simpleActionBar.A();
        A.b(1, 2131232373, null, null, bm.M(54.0f), null).setContentDescription(ki6.M0(2131744406, null));
        A.b(0, 2131232118, null, null, bm.M(54.0f), null).setContentDescription(ki6.M0(2131751557, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new g78(this, context, (byte) 1));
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
            joa.i((ioa) obj);
        }
        this.d = false;
        uv7 e = uv7.e();
        int i2 = uv7.F4;
        e.n(this, i2);
        uv7.e().k(i2, new Object[0]);
        uv7.e().b(this, i2);
        i0(true);
        t82 t82Var = this.a;
        if (t82Var != null) {
            t82Var.h(this.useProxyRow, 0);
            this.a.F();
        }
    }

    @Override
    public final gg9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new kzb(this.b, 262156, new Class[]{p69.class}, new String[]{"valueTextView"}, (Drawable[]) null, (jzb) null, gyb.m6));
        arrayList.add(new kzb(this.b, 262156, new Class[]{p69.class}, new String[]{"valueTextView"}, (Drawable[]) null, (jzb) null, gyb.t6));
        arrayList.add(new kzb(this.b, 262156, new Class[]{p69.class}, new String[]{"valueTextView"}, (Drawable[]) null, (jzb) null, gyb.q6));
        arrayList.add(new kzb(this.b, 262156, new Class[]{p69.class}, new String[]{"valueTextView"}, (Drawable[]) null, (jzb) null, gyb.j7));
        arrayList.add(new kzb(this.b, 0, new Class[]{evb.class}, new String[]{"checkBox"}, (Drawable[]) null, (jzb) null, gyb.G6));
        arrayList.add(new kzb(this.b, 0, new Class[]{evb.class}, new String[]{"checkBox"}, (Drawable[]) null, (jzb) null, gyb.H6));
        return arrayList;
    }

    public final void h0(int i, View view) {
        boolean z;
        int i2 = this.useProxyRow;
        ArrayList arrayList = this.G;
        if (i == i2) {
            if (joa.x1 == null) {
                if (!arrayList.isEmpty()) {
                    joa.x1 = (ioa) arrayList.get(0);
                    if (!this.d) {
                        SharedPreferences.Editor edit = oj7.e1().edit();
                        joa.x1.a.i(edit);
                        edit.commit();
                    }
                } else {
                    presentFragment(new w69());
                    return;
                }
            }
            this.d = !this.d;
            i0(true);
            oj7.e1();
            ((evb) view).setChecked(this.d);
            SharedPreferences.Editor edit2 = oj7.e1().edit();
            edit2.putBoolean("proxy_enabled", this.d);
            edit2.commit();
            ConnectionsManager.setProxySettings(this.d, joa.x1.a);
            uv7 e = uv7.e();
            int i3 = uv7.F4;
            e.n(this, i3);
            uv7.e().k(i3, new Object[0]);
            uv7.e().b(this, i3);
            for (int i4 = this.n; i4 < this.r; i4++) {
                qf9 qf9Var = (qf9) this.b.M(i4);
                if (qf9Var != null) {
                    ((p69) qf9Var.a).b();
                }
            }
        } else if (i == this.w) {
            boolean z2 = !joa.W0;
            joa.W0 = z2;
            ((evb) view).setChecked(z2);
            joa.x();
            i0(true);
        } else if (i >= this.n && i < this.r) {
            if (!this.F.isEmpty()) {
                this.a.N(i);
                return;
            }
            ioa ioaVar = (ioa) arrayList.get(i - this.n);
            this.d = true;
            SharedPreferences.Editor edit3 = oj7.e1().edit();
            ioaVar.a.i(edit3);
            edit3.putBoolean("proxy_enabled", this.d);
            edit3.commit();
            joa.x1 = ioaVar;
            for (int i5 = this.n; i5 < this.r; i5++) {
                qf9 qf9Var2 = (qf9) this.b.M(i5);
                if (qf9Var2 != null) {
                    p69 p69Var = (p69) qf9Var2.a;
                    if (p69Var.d == ioaVar) {
                        z = true;
                    } else {
                        z = false;
                    }
                    p69Var.setChecked(z);
                    p69Var.b();
                }
            }
            i0(false);
            qf9 qf9Var3 = (qf9) this.b.M(this.useProxyRow);
            if (qf9Var3 != null) {
                ((evb) qf9Var3.a).setChecked(true);
            }
            ConnectionsManager.setProxySettings(this.d, joa.x1.a);
        } else if (i == this.proxyAddRow) {
            presentFragment(new w69());
        } else if (i == this.E) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = ki6.M0(2131751538, null);
            de deVar = alertDialog$Builder.a;
            deVar.U = M0;
            alertDialog$Builder.g(ki6.M0(2131752564, null), null);
            deVar.S = ki6.M0(2131751468, null);
            alertDialog$Builder.j(ki6.M0(2131751557, null), new l69(this));
            showDialog(deVar);
            TextView textView = (TextView) deVar.d(-1);
            if (textView != null) {
                izb.X(textView, gyb.k7, null);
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
        joa.t();
        this.c = ConnectionsManager.getInstance(this.currentAccount).getConnectionState();
        uv7.e().b(this, uv7.H4);
        uv7.e().b(this, uv7.F4);
        uv7.e().b(this, uv7.G4);
        uv7.f(this.currentAccount).b(this, uv7.V1);
        boolean z = false;
        if (oj7.e1().getBoolean("proxy_enabled", false) && !joa.v1.isEmpty()) {
            z = true;
        }
        this.d = z;
        i0(true);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        uv7.e().n(this, uv7.H4);
        uv7.e().n(this, uv7.F4);
        uv7.e().n(this, uv7.G4);
        uv7.f(this.currentAccount).n(this, uv7.V1);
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
