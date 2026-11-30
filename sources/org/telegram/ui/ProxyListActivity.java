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
public class ProxyListActivity extends org.telegram.ui.ActionBar.e implements hq7 {
    public int E;
    public final ArrayList F;
    public final ArrayList G;
    public boolean H;
    public s20 a;
    public ra9 b;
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
        hashSet.add(Integer.valueOf(xrb.B6));
        hashSet.add(Integer.valueOf(xrb.b7));
        hashSet.add(Integer.valueOf(xrb.z6));
        hashSet.add(Integer.valueOf(xrb.G6));
        hashSet.add(Integer.valueOf(xrb.L6));
        hashSet.add(Integer.valueOf(xrb.A6));
        hashSet.add(Integer.valueOf(xrb.I6));
        hashSet.add(Integer.valueOf(xrb.d7));
        hashSet.add(Integer.valueOf(xrb.i6));
        hashSet.add(Integer.valueOf(xrb.t8));
        hashSet.add(Integer.valueOf(xrb.A8));
        hashSet.add(Integer.valueOf(xrb.v8));
        hashSet.add(Integer.valueOf(xrb.s8));
        hashSet.add(Integer.valueOf(xrb.d6));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new gd0(false));
        this.simpleActionBar.setTitle(xd6.M0(2131746320, null));
        zm5 zm5Var = this.parentLayout;
        if (zm5Var != null && ((ActionBarLayout) zm5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new fr8(this, (byte) 5));
        this.a = new s20(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ra9 ra9Var = new ra9(context, null);
        this.b = ra9Var;
        ra9Var.u1();
        ((lc3) this.b.getItemAnimator()).C = false;
        ((lc3) this.b.getItemAnimator()).o = v43.f;
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new e76(1, false));
        frameLayout.addView(this.b, rwe.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new di4(this, (byte) 27));
        this.b.setOnItemLongClickListener(new s09(this));
        jpa r = this.simpleActionBar.r();
        r.b(1, 2131232371, null, null, hl.M(54.0f), null).setContentDescription(xd6.M0(2131744495, null));
        r.b(0, 2131232116, null, null, hl.M(54.0f), null).setContentDescription(xd6.M0(2131751555, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u18(this, context, (byte) 1));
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
            qia.i((pia) obj);
        }
        this.d = false;
        lq7 e = lq7.e();
        int i2 = lq7.D4;
        e.n(this, i2);
        lq7.e().k(i2, new Object[0]);
        lq7.e().b(this, i2);
        g0(true);
        s20 s20Var = this.a;
        if (s20Var != null) {
            s20Var.h(this.useProxyRow, 0);
            this.a.F();
        }
    }

    public final void f0(int i, View view) {
        boolean z;
        int i2 = this.useProxyRow;
        ArrayList arrayList = this.G;
        if (i == i2) {
            if (qia.x1 == null) {
                if (!arrayList.isEmpty()) {
                    qia.x1 = (pia) arrayList.get(0);
                    if (!this.d) {
                        SharedPreferences.Editor edit = ef7.e1().edit();
                        qia.x1.a.i(edit);
                        edit.commit();
                    }
                } else {
                    presentFragment(new e19());
                    return;
                }
            }
            this.d = !this.d;
            g0(true);
            ef7.e1();
            ((tob) view).setChecked(this.d);
            SharedPreferences.Editor edit2 = ef7.e1().edit();
            edit2.putBoolean("proxy_enabled", this.d);
            edit2.commit();
            ConnectionsManager.setProxySettings(this.d, qia.x1.a);
            lq7 e = lq7.e();
            int i3 = lq7.D4;
            e.n(this, i3);
            lq7.e().k(i3, new Object[0]);
            lq7.e().b(this, i3);
            for (int i4 = this.n; i4 < this.r; i4++) {
                ba9 ba9Var = (ba9) this.b.L(i4);
                if (ba9Var != null) {
                    ((w09) ba9Var.a).b();
                }
            }
        } else if (i == this.w) {
            boolean z2 = !qia.W0;
            qia.W0 = z2;
            ((tob) view).setChecked(z2);
            qia.x();
            g0(true);
        } else if (i >= this.n && i < this.r) {
            if (!this.F.isEmpty()) {
                this.a.P(i);
                return;
            }
            pia piaVar = (pia) arrayList.get(i - this.n);
            this.d = true;
            SharedPreferences.Editor edit3 = ef7.e1().edit();
            piaVar.a.i(edit3);
            edit3.putBoolean("proxy_enabled", this.d);
            edit3.commit();
            qia.x1 = piaVar;
            for (int i5 = this.n; i5 < this.r; i5++) {
                ba9 ba9Var2 = (ba9) this.b.L(i5);
                if (ba9Var2 != null) {
                    w09 w09Var = (w09) ba9Var2.a;
                    if (w09Var.d == piaVar) {
                        z = true;
                    } else {
                        z = false;
                    }
                    w09Var.setChecked(z);
                    w09Var.b();
                }
            }
            g0(false);
            ba9 ba9Var3 = (ba9) this.b.L(this.useProxyRow);
            if (ba9Var3 != null) {
                ((tob) ba9Var3.a).setChecked(true);
            }
            ConnectionsManager.setProxySettings(this.d, qia.x1.a);
        } else if (i == this.proxyAddRow) {
            presentFragment(new e19());
        } else if (i == this.E) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = xd6.M0(2131751536, null);
            id idVar = alertDialog$Builder.a;
            idVar.U = M0;
            alertDialog$Builder.g(xd6.M0(2131752562, null), null);
            idVar.S = xd6.M0(2131751466, null);
            alertDialog$Builder.j(xd6.M0(2131751555, null), new s09(this));
            showDialog(idVar);
            TextView textView = (TextView) idVar.c(-1);
            if (textView != null) {
                vsb.X(textView, xrb.q7, null);
            }
        }
    }

    public final void g0(boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProxyListActivity.g0(boolean):void");
    }

    @Override
    public final ra9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new xsb(this.b, 262156, new Class[]{w09.class}, new String[]{"valueTextView"}, (Drawable[]) null, (wsb) null, xrb.s6));
        arrayList.add(new xsb(this.b, 262156, new Class[]{w09.class}, new String[]{"valueTextView"}, (Drawable[]) null, (wsb) null, xrb.z6));
        arrayList.add(new xsb(this.b, 262156, new Class[]{w09.class}, new String[]{"valueTextView"}, (Drawable[]) null, (wsb) null, xrb.w6));
        arrayList.add(new xsb(this.b, 262156, new Class[]{w09.class}, new String[]{"valueTextView"}, (Drawable[]) null, (wsb) null, xrb.p7));
        arrayList.add(new xsb(this.b, 0, new Class[]{tob.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, xrb.M6));
        arrayList.add(new xsb(this.b, 0, new Class[]{tob.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, xrb.N6));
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
        yq3.q(this.currentAccount).g();
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        qia.t();
        this.c = ConnectionsManager.getInstance(this.currentAccount).getConnectionState();
        lq7.e().b(this, lq7.F4);
        lq7.e().b(this, lq7.D4);
        lq7.e().b(this, lq7.E4);
        lq7.f(this.currentAccount).b(this, lq7.T1);
        boolean z = false;
        if (ef7.e1().getBoolean("proxy_enabled", false) && !qia.v1.isEmpty()) {
            z = true;
        }
        this.d = z;
        g0(true);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        lq7.e().n(this, lq7.F4);
        lq7.e().n(this, lq7.D4);
        lq7.e().n(this, lq7.E4);
        lq7.f(this.currentAccount).n(this, lq7.T1);
    }

    @Override
    public final void onResume() {
        super.onResume();
        s20 s20Var = this.a;
        if (s20Var != null) {
            s20Var.f();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
