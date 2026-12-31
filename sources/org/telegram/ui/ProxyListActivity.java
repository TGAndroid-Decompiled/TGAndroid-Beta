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
public class ProxyListActivity extends org.telegram.ui.ActionBar.e implements ss7 {
    public int H;
    public final ArrayList I;
    public final ArrayList J;
    public boolean K;
    public st a;
    public rb9 b;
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
        this.I = new ArrayList();
        this.J = new ArrayList();
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.v6));
        hashSet.add(Integer.valueOf(ave.V6));
        hashSet.add(Integer.valueOf(ave.t6));
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.F6));
        hashSet.add(Integer.valueOf(ave.u6));
        hashSet.add(Integer.valueOf(ave.C6));
        hashSet.add(Integer.valueOf(ave.X6));
        hashSet.add(Integer.valueOf(ave.c6));
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.p8));
        hashSet.add(Integer.valueOf(ave.m8));
        hashSet.add(Integer.valueOf(ave.X5));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new ze0(false));
        this.simpleActionBar.setTitle(rf6.M0(2131746132, null));
        fo5 fo5Var = this.parentLayout;
        if (fo5Var != null && ((ActionBarLayout) fo5Var).W0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new po8(this, (byte) 9));
        this.a = new st(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        rb9 rb9Var = new rb9(context, null);
        this.b = rb9Var;
        rb9Var.z1();
        ((ad3) this.b.getItemAnimator()).C = false;
        ((ad3) this.b.getItemAnimator()).o = t43.f;
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new l86(1, false));
        frameLayout.addView(this.b, g2i.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new si4(this, (byte) 29));
        this.b.setOnItemLongClickListener(new c29(this));
        voa B = this.simpleActionBar.B();
        B.b(1, 2131232378, null, null, pm.M(54.0f), null).setContentDescription(rf6.M0(2131744264, null));
        B.b(0, 2131232123, null, null, pm.M(54.0f), null).setContentDescription(rf6.M0(2131751521, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new aa2(this, context, (byte) 4));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int r9, int r10, java.lang.Object... r11) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProxyListActivity.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    @Override
    public final rb9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new dwe(this.b, 262156, new Class[]{g29.class}, new String[]{"valueTextView"}, (Drawable[]) null, (cwe) null, ave.m6));
        arrayList.add(new dwe(this.b, 262156, new Class[]{g29.class}, new String[]{"valueTextView"}, (Drawable[]) null, (cwe) null, ave.t6));
        arrayList.add(new dwe(this.b, 262156, new Class[]{g29.class}, new String[]{"valueTextView"}, (Drawable[]) null, (cwe) null, ave.q6));
        arrayList.add(new dwe(this.b, 262156, new Class[]{g29.class}, new String[]{"valueTextView"}, (Drawable[]) null, (cwe) null, ave.j7));
        arrayList.add(new dwe(this.b, 0, new Class[]{vre.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, ave.G6));
        arrayList.add(new dwe(this.b, 0, new Class[]{vre.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, ave.H6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void m0() {
        ArrayList arrayList = this.J;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            oia.i((nia) obj);
        }
        this.d = false;
        ws7 e = ws7.e();
        int i2 = ws7.J4;
        e.n(this, i2);
        ws7.e().k(i2, new Object[0]);
        ws7.e().b(this, i2);
        o0(true);
        st stVar = this.a;
        if (stVar != null) {
            stVar.h(this.useProxyRow, 0);
            this.a.F();
        }
    }

    public final void n0(int i, View view) {
        boolean z;
        int i2 = this.useProxyRow;
        ArrayList arrayList = this.J;
        if (i == i2) {
            if (oia.x1 == null) {
                if (!arrayList.isEmpty()) {
                    oia.x1 = (nia) arrayList.get(0);
                    if (!this.d) {
                        SharedPreferences.Editor edit = gg7.g1().edit();
                        oia.x1.a.i(edit);
                        edit.commit();
                    }
                } else {
                    presentFragment(new n29());
                    return;
                }
            }
            this.d = !this.d;
            o0(true);
            gg7.g1();
            ((vre) view).setChecked(this.d);
            SharedPreferences.Editor edit2 = gg7.g1().edit();
            edit2.putBoolean("proxy_enabled", this.d);
            edit2.commit();
            ConnectionsManager.setProxySettings(this.d, oia.x1.a);
            ws7 e = ws7.e();
            int i3 = ws7.J4;
            e.n(this, i3);
            ws7.e().k(i3, new Object[0]);
            ws7.e().b(this, i3);
            for (int i4 = this.n; i4 < this.r; i4++) {
                bb9 bb9Var = (bb9) this.b.N(i4);
                if (bb9Var != null) {
                    ((g29) bb9Var.a).b();
                }
            }
        } else if (i == this.w) {
            boolean z2 = !oia.W0;
            oia.W0 = z2;
            ((vre) view).setChecked(z2);
            oia.z();
            o0(true);
        } else if (i >= this.n && i < this.r) {
            if (!this.I.isEmpty()) {
                this.a.i0(i);
                return;
            }
            nia niaVar = (nia) arrayList.get(i - this.n);
            this.d = true;
            SharedPreferences.Editor edit3 = gg7.g1().edit();
            niaVar.a.i(edit3);
            edit3.putBoolean("proxy_enabled", this.d);
            edit3.commit();
            oia.x1 = niaVar;
            for (int i5 = this.n; i5 < this.r; i5++) {
                bb9 bb9Var2 = (bb9) this.b.N(i5);
                if (bb9Var2 != null) {
                    g29 g29Var = (g29) bb9Var2.a;
                    if (g29Var.d == niaVar) {
                        z = true;
                    } else {
                        z = false;
                    }
                    g29Var.setChecked(z);
                    g29Var.b();
                }
            }
            o0(false);
            bb9 bb9Var3 = (bb9) this.b.N(this.useProxyRow);
            if (bb9Var3 != null) {
                ((vre) bb9Var3.a).setChecked(true);
            }
            ConnectionsManager.setProxySettings(this.d, oia.x1.a);
        } else if (i == this.proxyAddRow) {
            presentFragment(new n29());
        } else if (i == this.H) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = rf6.M0(2131751502, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.X = M0;
            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
            bfVar.V = rf6.M0(2131751432, null);
            alertDialog$Builder.j(rf6.M0(2131751521, null), new c29(this));
            showDialog(bfVar);
            TextView textView = (TextView) bfVar.d(-1);
            if (textView != null) {
                bwe.X(textView, ave.k7, null);
            }
        }
    }

    public final void o0(boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProxyListActivity.o0(boolean):void");
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (!this.I.isEmpty()) {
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
        ls3.q(this.currentAccount).g();
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        oia.t();
        this.c = ConnectionsManager.getInstance(this.currentAccount).getConnectionState();
        ws7.e().b(this, ws7.L4);
        ws7.e().b(this, ws7.J4);
        ws7.e().b(this, ws7.K4);
        ws7.f(this.currentAccount).b(this, ws7.V1);
        boolean z = false;
        if (gg7.g1().getBoolean("proxy_enabled", false) && !oia.v1.isEmpty()) {
            z = true;
        }
        this.d = z;
        o0(true);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ws7.e().n(this, ws7.L4);
        ws7.e().n(this, ws7.J4);
        ws7.e().n(this, ws7.K4);
        ws7.f(this.currentAccount).n(this, ws7.V1);
    }

    @Override
    public final void onResume() {
        super.onResume();
        st stVar = this.a;
        if (stVar != null) {
            stVar.f();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
