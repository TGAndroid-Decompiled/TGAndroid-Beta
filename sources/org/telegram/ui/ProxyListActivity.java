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
public class ProxyListActivity extends org.telegram.ui.ActionBar.e implements as7 {
    public int E;
    public final ArrayList F;
    public final ArrayList G;
    public boolean H;
    public q30 a;
    public mc9 b;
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
        this.simpleActionBar.setBackButtonDrawable(new ee0(false));
        this.simpleActionBar.setTitle(qf6.M0(2131746315, null));
        so5 so5Var = this.parentLayout;
        if (so5Var != null && ((ActionBarLayout) so5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new bt8(this, (byte) 4));
        this.a = new q30(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        mc9 mc9Var = new mc9(context, null);
        this.b = mc9Var;
        mc9Var.y1();
        ((zd3) this.b.getItemAnimator()).C = false;
        ((zd3) this.b.getItemAnimator()).o = k63.f;
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new w86(1, false));
        frameLayout.addView(this.b, sye.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new vj4(this, (byte) 27));
        this.b.setOnItemLongClickListener(new n29(this));
        hra z = this.simpleActionBar.z();
        z.b(1, 2131232371, null, null, pl.M(54.0f), null).setContentDescription(qf6.M0(2131744487, null));
        z.b(0, 2131232116, null, null, pl.M(54.0f), null).setContentDescription(qf6.M0(2131751555, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new o38(this, context, (byte) 1));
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
            mka.i((lka) obj);
        }
        this.d = false;
        es7 e = es7.e();
        int i2 = es7.D4;
        e.n(this, i2);
        es7.e().k(i2, new Object[0]);
        es7.e().b(this, i2);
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
            if (mka.w1 == null) {
                if (!arrayList.isEmpty()) {
                    mka.w1 = (lka) arrayList.get(0);
                    if (!this.d) {
                        SharedPreferences.Editor edit = ah7.e1().edit();
                        mka.w1.a.i(edit);
                        edit.commit();
                    }
                } else {
                    presentFragment(new z29());
                    return;
                }
            }
            this.d = !this.d;
            h0(true);
            ah7.e1();
            ((uqb) view).setChecked(this.d);
            SharedPreferences.Editor edit2 = ah7.e1().edit();
            edit2.putBoolean("proxy_enabled", this.d);
            edit2.commit();
            ConnectionsManager.setProxySettings(this.d, mka.w1.a);
            es7 e = es7.e();
            int i3 = es7.D4;
            e.n(this, i3);
            es7.e().k(i3, new Object[0]);
            es7.e().b(this, i3);
            for (int i4 = this.n; i4 < this.r; i4++) {
                wb9 wb9Var = (wb9) this.b.L(i4);
                if (wb9Var != null) {
                    ((r29) wb9Var.a).b();
                }
            }
        } else if (i == this.w) {
            boolean z2 = !mka.V0;
            mka.V0 = z2;
            ((uqb) view).setChecked(z2);
            mka.x();
            h0(true);
        } else if (i >= this.n && i < this.r) {
            if (!this.F.isEmpty()) {
                this.a.P(i);
                return;
            }
            lka lkaVar = (lka) arrayList.get(i - this.n);
            this.d = true;
            SharedPreferences.Editor edit3 = ah7.e1().edit();
            lkaVar.a.i(edit3);
            edit3.putBoolean("proxy_enabled", this.d);
            edit3.commit();
            mka.w1 = lkaVar;
            for (int i5 = this.n; i5 < this.r; i5++) {
                wb9 wb9Var2 = (wb9) this.b.L(i5);
                if (wb9Var2 != null) {
                    r29 r29Var = (r29) wb9Var2.a;
                    if (r29Var.d == lkaVar) {
                        z = true;
                    } else {
                        z = false;
                    }
                    r29Var.setChecked(z);
                    r29Var.b();
                }
            }
            h0(false);
            wb9 wb9Var3 = (wb9) this.b.L(this.useProxyRow);
            if (wb9Var3 != null) {
                ((uqb) wb9Var3.a).setChecked(true);
            }
            ConnectionsManager.setProxySettings(this.d, mka.w1.a);
        } else if (i == this.proxyAddRow) {
            presentFragment(new z29());
        } else if (i == this.E) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = qf6.M0(2131751536, null);
            qd qdVar = alertDialog$Builder.a;
            qdVar.U = M0;
            alertDialog$Builder.g(qf6.M0(2131752562, null), null);
            qdVar.S = qf6.M0(2131751466, null);
            alertDialog$Builder.j(qf6.M0(2131751555, null), new n29(this));
            showDialog(qdVar);
            TextView textView = (TextView) qdVar.c(-1);
            if (textView != null) {
                uub.X(textView, wtb.q7, null);
            }
        }
    }

    @Override
    public final mc9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new wub(this.b, 262156, new Class[]{r29.class}, new String[]{"valueTextView"}, (Drawable[]) null, (vub) null, wtb.s6));
        arrayList.add(new wub(this.b, 262156, new Class[]{r29.class}, new String[]{"valueTextView"}, (Drawable[]) null, (vub) null, wtb.z6));
        arrayList.add(new wub(this.b, 262156, new Class[]{r29.class}, new String[]{"valueTextView"}, (Drawable[]) null, (vub) null, wtb.w6));
        arrayList.add(new wub(this.b, 262156, new Class[]{r29.class}, new String[]{"valueTextView"}, (Drawable[]) null, (vub) null, wtb.p7));
        arrayList.add(new wub(this.b, 0, new Class[]{uqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.M6));
        arrayList.add(new wub(this.b, 0, new Class[]{uqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.N6));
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
        ns3.q(this.currentAccount).g();
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        mka.t();
        this.c = ConnectionsManager.getInstance(this.currentAccount).getConnectionState();
        es7.e().b(this, es7.F4);
        es7.e().b(this, es7.D4);
        es7.e().b(this, es7.E4);
        es7.f(this.currentAccount).b(this, es7.T1);
        boolean z = false;
        if (ah7.e1().getBoolean("proxy_enabled", false) && !mka.u1.isEmpty()) {
            z = true;
        }
        this.d = z;
        h0(true);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        es7.e().n(this, es7.F4);
        es7.e().n(this, es7.D4);
        es7.e().n(this, es7.E4);
        es7.f(this.currentAccount).n(this, es7.T1);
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
