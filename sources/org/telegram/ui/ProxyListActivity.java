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
public class ProxyListActivity extends org.telegram.ui.ActionBar.e implements zu7 {
    public int E;
    public final ArrayList F;
    public final ArrayList G;
    public boolean H;
    public a40 a;
    public hf9 b;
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
        hashSet.add(Integer.valueOf(nwb.B6));
        hashSet.add(Integer.valueOf(nwb.b7));
        hashSet.add(Integer.valueOf(nwb.z6));
        hashSet.add(Integer.valueOf(nwb.G6));
        hashSet.add(Integer.valueOf(nwb.L6));
        hashSet.add(Integer.valueOf(nwb.A6));
        hashSet.add(Integer.valueOf(nwb.I6));
        hashSet.add(Integer.valueOf(nwb.d7));
        hashSet.add(Integer.valueOf(nwb.i6));
        hashSet.add(Integer.valueOf(nwb.t8));
        hashSet.add(Integer.valueOf(nwb.A8));
        hashSet.add(Integer.valueOf(nwb.v8));
        hashSet.add(Integer.valueOf(nwb.s8));
        hashSet.add(Integer.valueOf(nwb.d6));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new oe0(false));
        this.simpleActionBar.setTitle(kh6.M0(2131746267, null));
        jq5 jq5Var = this.parentLayout;
        if (jq5Var != null && ((ActionBarLayout) jq5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new vv8(this, (byte) 4));
        this.a = new a40(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        hf9 hf9Var = new hf9(context, null);
        this.b = hf9Var;
        hf9Var.y1();
        ((je3) this.b.getItemAnimator()).C = false;
        ((je3) this.b.getItemAnimator()).o = t63.f;
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new ra6(1, false));
        frameLayout.addView(this.b, k1f.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new lk4(this, (byte) 28));
        this.b.setOnItemLongClickListener(new o59(this));
        dua A = this.simpleActionBar.A();
        A.b(1, 2131232373, null, null, bm.M(54.0f), null).setContentDescription(kh6.M0(2131744436, null));
        A.b(0, 2131232118, null, null, bm.M(54.0f), null).setContentDescription(kh6.M0(2131751556, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new k68(this, context, (byte) 1));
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
            bna.i((ana) obj);
        }
        this.d = false;
        dv7 e = dv7.e();
        int i2 = dv7.F4;
        e.n(this, i2);
        dv7.e().k(i2, new Object[0]);
        dv7.e().b(this, i2);
        h0(true);
        a40 a40Var = this.a;
        if (a40Var != null) {
            a40Var.h(this.useProxyRow, 0);
            this.a.F();
        }
    }

    public final void g0(int i, View view) {
        boolean z;
        int i2 = this.useProxyRow;
        ArrayList arrayList = this.G;
        if (i == i2) {
            if (bna.w1 == null) {
                if (!arrayList.isEmpty()) {
                    bna.w1 = (ana) arrayList.get(0);
                    if (!this.d) {
                        SharedPreferences.Editor edit = xi7.e1().edit();
                        bna.w1.a.i(edit);
                        edit.commit();
                    }
                } else {
                    presentFragment(new z59());
                    return;
                }
            }
            this.d = !this.d;
            h0(true);
            xi7.e1();
            ((ktb) view).setChecked(this.d);
            SharedPreferences.Editor edit2 = xi7.e1().edit();
            edit2.putBoolean("proxy_enabled", this.d);
            edit2.commit();
            ConnectionsManager.setProxySettings(this.d, bna.w1.a);
            dv7 e = dv7.e();
            int i3 = dv7.F4;
            e.n(this, i3);
            dv7.e().k(i3, new Object[0]);
            dv7.e().b(this, i3);
            for (int i4 = this.n; i4 < this.r; i4++) {
                re9 re9Var = (re9) this.b.L(i4);
                if (re9Var != null) {
                    ((s59) re9Var.a).b();
                }
            }
        } else if (i == this.w) {
            boolean z2 = !bna.V0;
            bna.V0 = z2;
            ((ktb) view).setChecked(z2);
            bna.x();
            h0(true);
        } else if (i >= this.n && i < this.r) {
            if (!this.F.isEmpty()) {
                this.a.P(i);
                return;
            }
            ana anaVar = (ana) arrayList.get(i - this.n);
            this.d = true;
            SharedPreferences.Editor edit3 = xi7.e1().edit();
            anaVar.a.i(edit3);
            edit3.putBoolean("proxy_enabled", this.d);
            edit3.commit();
            bna.w1 = anaVar;
            for (int i5 = this.n; i5 < this.r; i5++) {
                re9 re9Var2 = (re9) this.b.L(i5);
                if (re9Var2 != null) {
                    s59 s59Var = (s59) re9Var2.a;
                    if (s59Var.d == anaVar) {
                        z = true;
                    } else {
                        z = false;
                    }
                    s59Var.setChecked(z);
                    s59Var.b();
                }
            }
            h0(false);
            re9 re9Var3 = (re9) this.b.L(this.useProxyRow);
            if (re9Var3 != null) {
                ((ktb) re9Var3.a).setChecked(true);
            }
            ConnectionsManager.setProxySettings(this.d, bna.w1.a);
        } else if (i == this.proxyAddRow) {
            presentFragment(new z59());
        } else if (i == this.E) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = kh6.M0(2131751537, null);
            de deVar = alertDialog$Builder.a;
            deVar.U = M0;
            alertDialog$Builder.g(kh6.M0(2131752563, null), null);
            deVar.S = kh6.M0(2131751467, null);
            alertDialog$Builder.j(kh6.M0(2131751556, null), new o59(this));
            showDialog(deVar);
            TextView textView = (TextView) deVar.d(-1);
            if (textView != null) {
                lxb.X(textView, nwb.q7, null);
            }
        }
    }

    @Override
    public final hf9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new nxb(this.b, 262156, new Class[]{s59.class}, new String[]{"valueTextView"}, (Drawable[]) null, (mxb) null, nwb.s6));
        arrayList.add(new nxb(this.b, 262156, new Class[]{s59.class}, new String[]{"valueTextView"}, (Drawable[]) null, (mxb) null, nwb.z6));
        arrayList.add(new nxb(this.b, 262156, new Class[]{s59.class}, new String[]{"valueTextView"}, (Drawable[]) null, (mxb) null, nwb.w6));
        arrayList.add(new nxb(this.b, 262156, new Class[]{s59.class}, new String[]{"valueTextView"}, (Drawable[]) null, (mxb) null, nwb.p7));
        arrayList.add(new nxb(this.b, 0, new Class[]{ktb.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, nwb.M6));
        arrayList.add(new nxb(this.b, 0, new Class[]{ktb.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, nwb.N6));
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
        ws3.q(this.currentAccount).g();
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        bna.t();
        this.c = ConnectionsManager.getInstance(this.currentAccount).getConnectionState();
        dv7.e().b(this, dv7.H4);
        dv7.e().b(this, dv7.F4);
        dv7.e().b(this, dv7.G4);
        dv7.f(this.currentAccount).b(this, dv7.V1);
        boolean z = false;
        if (xi7.e1().getBoolean("proxy_enabled", false) && !bna.u1.isEmpty()) {
            z = true;
        }
        this.d = z;
        h0(true);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        dv7.e().n(this, dv7.H4);
        dv7.e().n(this, dv7.F4);
        dv7.e().n(this, dv7.G4);
        dv7.f(this.currentAccount).n(this, dv7.V1);
    }

    @Override
    public final void onResume() {
        super.onResume();
        a40 a40Var = this.a;
        if (a40Var != null) {
            a40Var.f();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
