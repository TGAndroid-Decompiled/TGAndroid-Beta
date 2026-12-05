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
public class ProxyListActivity extends org.telegram.ui.ActionBar.e implements nt7 {
    public int E;
    public final ArrayList F;
    public final ArrayList G;
    public boolean H;
    public q30 a;
    public td9 b;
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
        hashSet.add(Integer.valueOf(lvb.B6));
        hashSet.add(Integer.valueOf(lvb.b7));
        hashSet.add(Integer.valueOf(lvb.z6));
        hashSet.add(Integer.valueOf(lvb.G6));
        hashSet.add(Integer.valueOf(lvb.L6));
        hashSet.add(Integer.valueOf(lvb.A6));
        hashSet.add(Integer.valueOf(lvb.I6));
        hashSet.add(Integer.valueOf(lvb.d7));
        hashSet.add(Integer.valueOf(lvb.i6));
        hashSet.add(Integer.valueOf(lvb.t8));
        hashSet.add(Integer.valueOf(lvb.A8));
        hashSet.add(Integer.valueOf(lvb.v8));
        hashSet.add(Integer.valueOf(lvb.s8));
        hashSet.add(Integer.valueOf(lvb.d6));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new ee0(false));
        this.simpleActionBar.setTitle(ag6.M0(2131746275, null));
        zo5 zo5Var = this.parentLayout;
        if (zo5Var != null && ((ActionBarLayout) zo5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ku8(this, (byte) 4));
        this.a = new q30(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        td9 td9Var = new td9(context, null);
        this.b = td9Var;
        td9Var.x1();
        ((yd3) this.b.getItemAnimator()).C = false;
        ((yd3) this.b.getItemAnimator()).o = j63.f;
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new g96(1, false));
        frameLayout.addView(this.b, j0f.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new fk4(this, (byte) 27));
        this.b.setOnItemLongClickListener(new v39(this));
        tsa z = this.simpleActionBar.z();
        z.b(1, 2131232371, null, null, pl.M(54.0f), null).setContentDescription(ag6.M0(2131744444, null));
        z.b(0, 2131232116, null, null, pl.M(54.0f), null).setContentDescription(ag6.M0(2131751555, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new w48(this, context, (byte) 1));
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
            tla.i((sla) obj);
        }
        this.d = false;
        rt7 e = rt7.e();
        int i2 = rt7.F4;
        e.n(this, i2);
        rt7.e().k(i2, new Object[0]);
        rt7.e().b(this, i2);
        h0(true);
        q30 q30Var = this.a;
        if (q30Var != null) {
            q30Var.h(this.useProxyRow, 0);
            this.a.F();
        }
    }

    public final void g0(int i, View view) {
        boolean z;
        int i2 = this.useProxyRow;
        ArrayList arrayList = this.G;
        if (i == i2) {
            if (tla.w1 == null) {
                if (!arrayList.isEmpty()) {
                    tla.w1 = (sla) arrayList.get(0);
                    if (!this.d) {
                        SharedPreferences.Editor edit = kh7.e1().edit();
                        tla.w1.a.i(edit);
                        edit.commit();
                    }
                } else {
                    presentFragment(new h49());
                    return;
                }
            }
            this.d = !this.d;
            h0(true);
            kh7.e1();
            ((hsb) view).setChecked(this.d);
            SharedPreferences.Editor edit2 = kh7.e1().edit();
            edit2.putBoolean("proxy_enabled", this.d);
            edit2.commit();
            ConnectionsManager.setProxySettings(this.d, tla.w1.a);
            rt7 e = rt7.e();
            int i3 = rt7.F4;
            e.n(this, i3);
            rt7.e().k(i3, new Object[0]);
            rt7.e().b(this, i3);
            for (int i4 = this.n; i4 < this.r; i4++) {
                dd9 dd9Var = (dd9) this.b.L(i4);
                if (dd9Var != null) {
                    ((z39) dd9Var.a).b();
                }
            }
        } else if (i == this.w) {
            boolean z2 = !tla.V0;
            tla.V0 = z2;
            ((hsb) view).setChecked(z2);
            tla.x();
            h0(true);
        } else if (i >= this.n && i < this.r) {
            if (!this.F.isEmpty()) {
                this.a.P(i);
                return;
            }
            sla slaVar = (sla) arrayList.get(i - this.n);
            this.d = true;
            SharedPreferences.Editor edit3 = kh7.e1().edit();
            slaVar.a.i(edit3);
            edit3.putBoolean("proxy_enabled", this.d);
            edit3.commit();
            tla.w1 = slaVar;
            for (int i5 = this.n; i5 < this.r; i5++) {
                dd9 dd9Var2 = (dd9) this.b.L(i5);
                if (dd9Var2 != null) {
                    z39 z39Var = (z39) dd9Var2.a;
                    if (z39Var.d == slaVar) {
                        z = true;
                    } else {
                        z = false;
                    }
                    z39Var.setChecked(z);
                    z39Var.b();
                }
            }
            h0(false);
            dd9 dd9Var3 = (dd9) this.b.L(this.useProxyRow);
            if (dd9Var3 != null) {
                ((hsb) dd9Var3.a).setChecked(true);
            }
            ConnectionsManager.setProxySettings(this.d, tla.w1.a);
        } else if (i == this.proxyAddRow) {
            presentFragment(new h49());
        } else if (i == this.E) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = ag6.M0(2131751536, null);
            qd qdVar = alertDialog$Builder.a;
            qdVar.U = M0;
            alertDialog$Builder.g(ag6.M0(2131752562, null), null);
            qdVar.S = ag6.M0(2131751466, null);
            alertDialog$Builder.j(ag6.M0(2131751555, null), new v39(this));
            showDialog(qdVar);
            TextView textView = (TextView) qdVar.c(-1);
            if (textView != null) {
                jwb.X(textView, lvb.q7, null);
            }
        }
    }

    @Override
    public final td9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new lwb(this.b, 262156, new Class[]{z39.class}, new String[]{"valueTextView"}, (Drawable[]) null, (kwb) null, lvb.s6));
        arrayList.add(new lwb(this.b, 262156, new Class[]{z39.class}, new String[]{"valueTextView"}, (Drawable[]) null, (kwb) null, lvb.z6));
        arrayList.add(new lwb(this.b, 262156, new Class[]{z39.class}, new String[]{"valueTextView"}, (Drawable[]) null, (kwb) null, lvb.w6));
        arrayList.add(new lwb(this.b, 262156, new Class[]{z39.class}, new String[]{"valueTextView"}, (Drawable[]) null, (kwb) null, lvb.p7));
        arrayList.add(new lwb(this.b, 0, new Class[]{hsb.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, lvb.M6));
        arrayList.add(new lwb(this.b, 0, new Class[]{hsb.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, lvb.N6));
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
        os3.q(this.currentAccount).g();
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        tla.t();
        this.c = ConnectionsManager.getInstance(this.currentAccount).getConnectionState();
        rt7.e().b(this, rt7.H4);
        rt7.e().b(this, rt7.F4);
        rt7.e().b(this, rt7.G4);
        rt7.f(this.currentAccount).b(this, rt7.V1);
        boolean z = false;
        if (kh7.e1().getBoolean("proxy_enabled", false) && !tla.u1.isEmpty()) {
            z = true;
        }
        this.d = z;
        h0(true);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        rt7.e().n(this, rt7.H4);
        rt7.e().n(this, rt7.F4);
        rt7.e().n(this, rt7.G4);
        rt7.f(this.currentAccount).n(this, rt7.V1);
    }

    @Override
    public final void onResume() {
        super.onResume();
        q30 q30Var = this.a;
        if (q30Var != null) {
            q30Var.f();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
