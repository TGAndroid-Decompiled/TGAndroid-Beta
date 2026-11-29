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
public class ProxyListActivity extends org.telegram.ui.ActionBar.e implements kp7 {
    public int E;
    public final ArrayList F;
    public final ArrayList G;
    public boolean H;
    public s30 a;
    public u99 b;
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
        hashSet.add(Integer.valueOf(brb.B6));
        hashSet.add(Integer.valueOf(brb.b7));
        hashSet.add(Integer.valueOf(brb.z6));
        hashSet.add(Integer.valueOf(brb.G6));
        hashSet.add(Integer.valueOf(brb.L6));
        hashSet.add(Integer.valueOf(brb.A6));
        hashSet.add(Integer.valueOf(brb.I6));
        hashSet.add(Integer.valueOf(brb.d7));
        hashSet.add(Integer.valueOf(brb.i6));
        hashSet.add(Integer.valueOf(brb.t8));
        hashSet.add(Integer.valueOf(brb.A8));
        hashSet.add(Integer.valueOf(brb.v8));
        hashSet.add(Integer.valueOf(brb.s8));
        hashSet.add(Integer.valueOf(brb.d6));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new ge0(false));
        this.simpleActionBar.setTitle(nd6.M0(2131746296, null));
        qm5 qm5Var = this.parentLayout;
        if (qm5Var != null && ((ActionBarLayout) qm5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new eq8(this, (byte) 5));
        this.a = new s30(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        u99 u99Var = new u99(context, null);
        this.b = u99Var;
        u99Var.t1();
        ((hd3) this.b.getItemAnimator()).C = false;
        ((hd3) this.b.getItemAnimator()).o = r53.f;
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new v66(1, false));
        frameLayout.addView(this.b, dve.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new mh4(this, (byte) 28));
        this.b.setOnItemLongClickListener(new sz8(this));
        loa s = this.simpleActionBar.s();
        s.b(1, 2131232369, null, null, hm.L(54.0f), null).setContentDescription(nd6.M0(2131744471, null));
        s.b(0, 2131232114, null, null, hm.L(54.0f), null).setContentDescription(nd6.M0(2131751531, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new y08(this, context, (byte) 1));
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
            rha.i((qha) obj);
        }
        this.d = false;
        op7 e = op7.e();
        int i2 = op7.D4;
        e.n(this, i2);
        op7.e().k(i2, new Object[0]);
        op7.e().b(this, i2);
        h0(true);
        s30 s30Var = this.a;
        if (s30Var != null) {
            s30Var.h(this.useProxyRow, 0);
            this.a.F();
        }
    }

    public final void g0(int i, View view) {
        boolean z;
        int i2 = this.useProxyRow;
        ArrayList arrayList = this.G;
        if (i == i2) {
            if (rha.x1 == null) {
                if (!arrayList.isEmpty()) {
                    rha.x1 = (qha) arrayList.get(0);
                    if (!this.d) {
                        SharedPreferences.Editor edit = ye7.f1().edit();
                        rha.x1.a.i(edit);
                        edit.commit();
                    }
                } else {
                    presentFragment(new d09());
                    return;
                }
            }
            this.d = !this.d;
            h0(true);
            ye7.f1();
            ((xnb) view).setChecked(this.d);
            SharedPreferences.Editor edit2 = ye7.f1().edit();
            edit2.putBoolean("proxy_enabled", this.d);
            edit2.commit();
            ConnectionsManager.setProxySettings(this.d, rha.x1.a);
            op7 e = op7.e();
            int i3 = op7.D4;
            e.n(this, i3);
            op7.e().k(i3, new Object[0]);
            op7.e().b(this, i3);
            for (int i4 = this.n; i4 < this.r; i4++) {
                e99 e99Var = (e99) this.b.L(i4);
                if (e99Var != null) {
                    ((wz8) e99Var.a).b();
                }
            }
        } else if (i == this.w) {
            boolean z2 = !rha.W0;
            rha.W0 = z2;
            ((xnb) view).setChecked(z2);
            rha.x();
            h0(true);
        } else if (i >= this.n && i < this.r) {
            if (!this.F.isEmpty()) {
                this.a.P(i);
                return;
            }
            qha qhaVar = (qha) arrayList.get(i - this.n);
            this.d = true;
            SharedPreferences.Editor edit3 = ye7.f1().edit();
            qhaVar.a.i(edit3);
            edit3.putBoolean("proxy_enabled", this.d);
            edit3.commit();
            rha.x1 = qhaVar;
            for (int i5 = this.n; i5 < this.r; i5++) {
                e99 e99Var2 = (e99) this.b.L(i5);
                if (e99Var2 != null) {
                    wz8 wz8Var = (wz8) e99Var2.a;
                    if (wz8Var.d == qhaVar) {
                        z = true;
                    } else {
                        z = false;
                    }
                    wz8Var.setChecked(z);
                    wz8Var.b();
                }
            }
            h0(false);
            e99 e99Var3 = (e99) this.b.L(this.useProxyRow);
            if (e99Var3 != null) {
                ((xnb) e99Var3.a).setChecked(true);
            }
            ConnectionsManager.setProxySettings(this.d, rha.x1.a);
        } else if (i == this.proxyAddRow) {
            presentFragment(new d09());
        } else if (i == this.E) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = nd6.M0(2131751512, null);
            ie ieVar = alertDialog$Builder.a;
            ieVar.U = M0;
            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
            ieVar.S = nd6.M0(2131751442, null);
            alertDialog$Builder.j(nd6.M0(2131751531, null), new sz8(this));
            showDialog(ieVar);
            TextView textView = (TextView) ieVar.c(-1);
            if (textView != null) {
                asb.X(textView, brb.q7, null);
            }
        }
    }

    @Override
    public final u99 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new csb(this.b, 262156, new Class[]{wz8.class}, new String[]{"valueTextView"}, (Drawable[]) null, (bsb) null, brb.s6));
        arrayList.add(new csb(this.b, 262156, new Class[]{wz8.class}, new String[]{"valueTextView"}, (Drawable[]) null, (bsb) null, brb.z6));
        arrayList.add(new csb(this.b, 262156, new Class[]{wz8.class}, new String[]{"valueTextView"}, (Drawable[]) null, (bsb) null, brb.w6));
        arrayList.add(new csb(this.b, 262156, new Class[]{wz8.class}, new String[]{"valueTextView"}, (Drawable[]) null, (bsb) null, brb.p7));
        arrayList.add(new csb(this.b, 0, new Class[]{xnb.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, brb.M6));
        arrayList.add(new csb(this.b, 0, new Class[]{xnb.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, brb.N6));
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
        sr3.q(this.currentAccount).g();
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        rha.t();
        this.c = ConnectionsManager.getInstance(this.currentAccount).getConnectionState();
        op7.e().b(this, op7.F4);
        op7.e().b(this, op7.D4);
        op7.e().b(this, op7.E4);
        op7.f(this.currentAccount).b(this, op7.T1);
        boolean z = false;
        if (ye7.f1().getBoolean("proxy_enabled", false) && !rha.v1.isEmpty()) {
            z = true;
        }
        this.d = z;
        h0(true);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        op7.e().n(this, op7.F4);
        op7.e().n(this, op7.D4);
        op7.e().n(this, op7.E4);
        op7.f(this.currentAccount).n(this, op7.T1);
    }

    @Override
    public final void onResume() {
        super.onResume();
        s30 s30Var = this.a;
        if (s30Var != null) {
            s30Var.f();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
