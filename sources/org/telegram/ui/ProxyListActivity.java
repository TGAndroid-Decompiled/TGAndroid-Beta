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
public class ProxyListActivity extends org.telegram.ui.ActionBar.e implements ut7 {
    public int E;
    public final ArrayList F;
    public final ArrayList G;
    public boolean H;
    public v30 a;
    public ce9 b;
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
        hashSet.add(Integer.valueOf(svb.B6));
        hashSet.add(Integer.valueOf(svb.b7));
        hashSet.add(Integer.valueOf(svb.z6));
        hashSet.add(Integer.valueOf(svb.G6));
        hashSet.add(Integer.valueOf(svb.L6));
        hashSet.add(Integer.valueOf(svb.A6));
        hashSet.add(Integer.valueOf(svb.I6));
        hashSet.add(Integer.valueOf(svb.d7));
        hashSet.add(Integer.valueOf(svb.i6));
        hashSet.add(Integer.valueOf(svb.t8));
        hashSet.add(Integer.valueOf(svb.A8));
        hashSet.add(Integer.valueOf(svb.v8));
        hashSet.add(Integer.valueOf(svb.s8));
        hashSet.add(Integer.valueOf(svb.d6));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new je0(false));
        this.simpleActionBar.setTitle(fg6.M0(2131746276, null));
        fp5 fp5Var = this.parentLayout;
        if (fp5Var != null && ((ActionBarLayout) fp5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new qu8(this, (byte) 4));
        this.a = new v30(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ce9 ce9Var = new ce9(context, null);
        this.b = ce9Var;
        ce9Var.y1();
        ((ee3) this.b.getItemAnimator()).C = false;
        ((ee3) this.b.getItemAnimator()).o = n63.f;
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new l96(1, false));
        frameLayout.addView(this.b, n0f.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new hk4(this, (byte) 27));
        this.b.setOnItemLongClickListener(new e49(this));
        gta A = this.simpleActionBar.A();
        A.b(1, 2131232371, null, null, ul.M(54.0f), null).setContentDescription(fg6.M0(2131744445, null));
        A.b(0, 2131232116, null, null, ul.M(54.0f), null).setContentDescription(fg6.M0(2131751556, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new d58(this, context, (byte) 1));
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
            fma.i((ema) obj);
        }
        this.d = false;
        yt7 e = yt7.e();
        int i2 = yt7.F4;
        e.n(this, i2);
        yt7.e().k(i2, new Object[0]);
        yt7.e().b(this, i2);
        h0(true);
        v30 v30Var = this.a;
        if (v30Var != null) {
            v30Var.h(this.useProxyRow, 0);
            this.a.F();
        }
    }

    public final void g0(int i, View view) {
        boolean z;
        int i2 = this.useProxyRow;
        ArrayList arrayList = this.G;
        if (i == i2) {
            if (fma.w1 == null) {
                if (!arrayList.isEmpty()) {
                    fma.w1 = (ema) arrayList.get(0);
                    if (!this.d) {
                        SharedPreferences.Editor edit = qh7.e1().edit();
                        fma.w1.a.i(edit);
                        edit.commit();
                    }
                } else {
                    presentFragment(new q49());
                    return;
                }
            }
            this.d = !this.d;
            h0(true);
            qh7.e1();
            ((osb) view).setChecked(this.d);
            SharedPreferences.Editor edit2 = qh7.e1().edit();
            edit2.putBoolean("proxy_enabled", this.d);
            edit2.commit();
            ConnectionsManager.setProxySettings(this.d, fma.w1.a);
            yt7 e = yt7.e();
            int i3 = yt7.F4;
            e.n(this, i3);
            yt7.e().k(i3, new Object[0]);
            yt7.e().b(this, i3);
            for (int i4 = this.n; i4 < this.r; i4++) {
                md9 md9Var = (md9) this.b.L(i4);
                if (md9Var != null) {
                    ((i49) md9Var.a).b();
                }
            }
        } else if (i == this.w) {
            boolean z2 = !fma.V0;
            fma.V0 = z2;
            ((osb) view).setChecked(z2);
            fma.x();
            h0(true);
        } else if (i >= this.n && i < this.r) {
            if (!this.F.isEmpty()) {
                this.a.P(i);
                return;
            }
            ema emaVar = (ema) arrayList.get(i - this.n);
            this.d = true;
            SharedPreferences.Editor edit3 = qh7.e1().edit();
            emaVar.a.i(edit3);
            edit3.putBoolean("proxy_enabled", this.d);
            edit3.commit();
            fma.w1 = emaVar;
            for (int i5 = this.n; i5 < this.r; i5++) {
                md9 md9Var2 = (md9) this.b.L(i5);
                if (md9Var2 != null) {
                    i49 i49Var = (i49) md9Var2.a;
                    if (i49Var.d == emaVar) {
                        z = true;
                    } else {
                        z = false;
                    }
                    i49Var.setChecked(z);
                    i49Var.b();
                }
            }
            h0(false);
            md9 md9Var3 = (md9) this.b.L(this.useProxyRow);
            if (md9Var3 != null) {
                ((osb) md9Var3.a).setChecked(true);
            }
            ConnectionsManager.setProxySettings(this.d, fma.w1.a);
        } else if (i == this.proxyAddRow) {
            presentFragment(new q49());
        } else if (i == this.E) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = fg6.M0(2131751537, null);
            wd wdVar = alertDialog$Builder.a;
            wdVar.U = M0;
            alertDialog$Builder.g(fg6.M0(2131752563, null), null);
            wdVar.S = fg6.M0(2131751467, null);
            alertDialog$Builder.j(fg6.M0(2131751556, null), new e49(this));
            showDialog(wdVar);
            TextView textView = (TextView) wdVar.f(-1);
            if (textView != null) {
                qwb.X(textView, svb.q7, null);
            }
        }
    }

    @Override
    public final ce9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new swb(this.b, 262156, new Class[]{i49.class}, new String[]{"valueTextView"}, (Drawable[]) null, (rwb) null, svb.s6));
        arrayList.add(new swb(this.b, 262156, new Class[]{i49.class}, new String[]{"valueTextView"}, (Drawable[]) null, (rwb) null, svb.z6));
        arrayList.add(new swb(this.b, 262156, new Class[]{i49.class}, new String[]{"valueTextView"}, (Drawable[]) null, (rwb) null, svb.w6));
        arrayList.add(new swb(this.b, 262156, new Class[]{i49.class}, new String[]{"valueTextView"}, (Drawable[]) null, (rwb) null, svb.p7));
        arrayList.add(new swb(this.b, 0, new Class[]{osb.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, svb.M6));
        arrayList.add(new swb(this.b, 0, new Class[]{osb.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, svb.N6));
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
        ss3.q(this.currentAccount).g();
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        fma.t();
        this.c = ConnectionsManager.getInstance(this.currentAccount).getConnectionState();
        yt7.e().b(this, yt7.H4);
        yt7.e().b(this, yt7.F4);
        yt7.e().b(this, yt7.G4);
        yt7.f(this.currentAccount).b(this, yt7.V1);
        boolean z = false;
        if (qh7.e1().getBoolean("proxy_enabled", false) && !fma.u1.isEmpty()) {
            z = true;
        }
        this.d = z;
        h0(true);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        yt7.e().n(this, yt7.H4);
        yt7.e().n(this, yt7.F4);
        yt7.e().n(this, yt7.G4);
        yt7.f(this.currentAccount).n(this, yt7.V1);
    }

    @Override
    public final void onResume() {
        super.onResume();
        v30 v30Var = this.a;
        if (v30Var != null) {
            v30Var.f();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
