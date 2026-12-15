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
public class ProxyListActivity extends org.telegram.ui.ActionBar.e implements kv7 {
    public int E;
    public final ArrayList F;
    public final ArrayList G;
    public boolean H;
    public t82 a;
    public ag9 b;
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
        hashSet.add(Integer.valueOf(vxb.v6));
        hashSet.add(Integer.valueOf(vxb.V6));
        hashSet.add(Integer.valueOf(vxb.t6));
        hashSet.add(Integer.valueOf(vxb.A6));
        hashSet.add(Integer.valueOf(vxb.F6));
        hashSet.add(Integer.valueOf(vxb.u6));
        hashSet.add(Integer.valueOf(vxb.C6));
        hashSet.add(Integer.valueOf(vxb.X6));
        hashSet.add(Integer.valueOf(vxb.c6));
        hashSet.add(Integer.valueOf(vxb.n8));
        hashSet.add(Integer.valueOf(vxb.u8));
        hashSet.add(Integer.valueOf(vxb.p8));
        hashSet.add(Integer.valueOf(vxb.m8));
        hashSet.add(Integer.valueOf(vxb.X5));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new pe0(false));
        this.simpleActionBar.setTitle(fi6.M0(2131746243, null));
        dr5 dr5Var = this.parentLayout;
        if (dr5Var != null && ((ActionBarLayout) dr5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new lw8(this, (byte) 4));
        this.a = new t82(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ag9 ag9Var = new ag9(context, null);
        this.b = ag9Var;
        ag9Var.y1();
        ((ve3) this.b.getItemAnimator()).C = false;
        ((ve3) this.b.getItemAnimator()).o = f73.f;
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new lb6(1, false));
        frameLayout.addView(this.b, x2f.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new xk4(this, (byte) 28));
        this.b.setOnItemLongClickListener(new f69(this));
        eva A = this.simpleActionBar.A();
        A.b(1, 2131232373, null, null, bm.M(54.0f), null).setContentDescription(fi6.M0(2131744406, null));
        A.b(0, 2131232118, null, null, bm.M(54.0f), null).setContentDescription(fi6.M0(2131751557, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new a78(this, context, (byte) 1));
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
            doa.i((coa) obj);
        }
        this.d = false;
        ov7 e = ov7.e();
        int i2 = ov7.F4;
        e.n(this, i2);
        ov7.e().k(i2, new Object[0]);
        ov7.e().b(this, i2);
        i0(true);
        t82 t82Var = this.a;
        if (t82Var != null) {
            t82Var.h(this.useProxyRow, 0);
            this.a.F();
        }
    }

    @Override
    public final ag9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new zyb(this.b, 262156, new Class[]{j69.class}, new String[]{"valueTextView"}, (Drawable[]) null, (yyb) null, vxb.m6));
        arrayList.add(new zyb(this.b, 262156, new Class[]{j69.class}, new String[]{"valueTextView"}, (Drawable[]) null, (yyb) null, vxb.t6));
        arrayList.add(new zyb(this.b, 262156, new Class[]{j69.class}, new String[]{"valueTextView"}, (Drawable[]) null, (yyb) null, vxb.q6));
        arrayList.add(new zyb(this.b, 262156, new Class[]{j69.class}, new String[]{"valueTextView"}, (Drawable[]) null, (yyb) null, vxb.j7));
        arrayList.add(new zyb(this.b, 0, new Class[]{tub.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, vxb.G6));
        arrayList.add(new zyb(this.b, 0, new Class[]{tub.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, vxb.H6));
        return arrayList;
    }

    public final void h0(int i, View view) {
        boolean z;
        int i2 = this.useProxyRow;
        ArrayList arrayList = this.G;
        if (i == i2) {
            if (doa.x1 == null) {
                if (!arrayList.isEmpty()) {
                    doa.x1 = (coa) arrayList.get(0);
                    if (!this.d) {
                        SharedPreferences.Editor edit = ij7.e1().edit();
                        doa.x1.a.i(edit);
                        edit.commit();
                    }
                } else {
                    presentFragment(new q69());
                    return;
                }
            }
            this.d = !this.d;
            i0(true);
            ij7.e1();
            ((tub) view).setChecked(this.d);
            SharedPreferences.Editor edit2 = ij7.e1().edit();
            edit2.putBoolean("proxy_enabled", this.d);
            edit2.commit();
            ConnectionsManager.setProxySettings(this.d, doa.x1.a);
            ov7 e = ov7.e();
            int i3 = ov7.F4;
            e.n(this, i3);
            ov7.e().k(i3, new Object[0]);
            ov7.e().b(this, i3);
            for (int i4 = this.n; i4 < this.r; i4++) {
                kf9 kf9Var = (kf9) this.b.M(i4);
                if (kf9Var != null) {
                    ((j69) kf9Var.a).b();
                }
            }
        } else if (i == this.w) {
            boolean z2 = !doa.W0;
            doa.W0 = z2;
            ((tub) view).setChecked(z2);
            doa.x();
            i0(true);
        } else if (i >= this.n && i < this.r) {
            if (!this.F.isEmpty()) {
                this.a.N(i);
                return;
            }
            coa coaVar = (coa) arrayList.get(i - this.n);
            this.d = true;
            SharedPreferences.Editor edit3 = ij7.e1().edit();
            coaVar.a.i(edit3);
            edit3.putBoolean("proxy_enabled", this.d);
            edit3.commit();
            doa.x1 = coaVar;
            for (int i5 = this.n; i5 < this.r; i5++) {
                kf9 kf9Var2 = (kf9) this.b.M(i5);
                if (kf9Var2 != null) {
                    j69 j69Var = (j69) kf9Var2.a;
                    if (j69Var.d == coaVar) {
                        z = true;
                    } else {
                        z = false;
                    }
                    j69Var.setChecked(z);
                    j69Var.b();
                }
            }
            i0(false);
            kf9 kf9Var3 = (kf9) this.b.M(this.useProxyRow);
            if (kf9Var3 != null) {
                ((tub) kf9Var3.a).setChecked(true);
            }
            ConnectionsManager.setProxySettings(this.d, doa.x1.a);
        } else if (i == this.proxyAddRow) {
            presentFragment(new q69());
        } else if (i == this.E) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = fi6.M0(2131751538, null);
            de deVar = alertDialog$Builder.a;
            deVar.U = M0;
            alertDialog$Builder.g(fi6.M0(2131752564, null), null);
            deVar.S = fi6.M0(2131751468, null);
            alertDialog$Builder.j(fi6.M0(2131751557, null), new f69(this));
            showDialog(deVar);
            TextView textView = (TextView) deVar.d(-1);
            if (textView != null) {
                xyb.X(textView, vxb.k7, null);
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
        it3.q(this.currentAccount).g();
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        doa.t();
        this.c = ConnectionsManager.getInstance(this.currentAccount).getConnectionState();
        ov7.e().b(this, ov7.H4);
        ov7.e().b(this, ov7.F4);
        ov7.e().b(this, ov7.G4);
        ov7.f(this.currentAccount).b(this, ov7.V1);
        boolean z = false;
        if (ij7.e1().getBoolean("proxy_enabled", false) && !doa.v1.isEmpty()) {
            z = true;
        }
        this.d = z;
        i0(true);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ov7.e().n(this, ov7.H4);
        ov7.e().n(this, ov7.F4);
        ov7.e().n(this, ov7.G4);
        ov7.f(this.currentAccount).n(this, ov7.V1);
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
