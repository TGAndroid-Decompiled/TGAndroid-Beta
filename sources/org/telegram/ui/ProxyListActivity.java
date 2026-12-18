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
public class ProxyListActivity extends org.telegram.ui.ActionBar.e implements r18 {
    public int H;
    public final ArrayList I;
    public final ArrayList J;
    public boolean K;
    public w92 a;
    public bn9 b;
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
        hashSet.add(Integer.valueOf(j6c.v6));
        hashSet.add(Integer.valueOf(j6c.V6));
        hashSet.add(Integer.valueOf(j6c.t6));
        hashSet.add(Integer.valueOf(j6c.A6));
        hashSet.add(Integer.valueOf(j6c.F6));
        hashSet.add(Integer.valueOf(j6c.u6));
        hashSet.add(Integer.valueOf(j6c.C6));
        hashSet.add(Integer.valueOf(j6c.X6));
        hashSet.add(Integer.valueOf(j6c.c6));
        hashSet.add(Integer.valueOf(j6c.n8));
        hashSet.add(Integer.valueOf(j6c.u8));
        hashSet.add(Integer.valueOf(j6c.p8));
        hashSet.add(Integer.valueOf(j6c.m8));
        hashSet.add(Integer.valueOf(j6c.X5));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new af0(false));
        this.simpleActionBar.setTitle(on6.M0(2131746207, null));
        aw5 aw5Var = this.parentLayout;
        if (aw5Var != null && ((ActionBarLayout) aw5Var).W0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new h39(this, (byte) 5));
        this.a = new w92(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        bn9 bn9Var = new bn9(context, null);
        this.b = bn9Var;
        bn9Var.y1();
        ((pg3) this.b.getItemAnimator()).C = false;
        ((pg3) this.b.getItemAnimator()).o = i83.f;
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new ug6(1, false));
        frameLayout.addView(this.b, zdf.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new qo4(this, (byte) 28));
        this.b.setOnItemLongClickListener(new dd9(this));
        f3b z = this.simpleActionBar.z();
        z.b(1, 2131232377, null, null, cm.M(54.0f), null).setContentDescription(on6.M0(2131744370, null));
        z.b(0, 2131232122, null, null, cm.M(54.0f), null).setContentDescription(on6.M0(2131751557, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new vd8(this, context, (byte) 1));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int r9, int r10, java.lang.Object... r11) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProxyListActivity.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    @Override
    public final bn9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new o7c(this.b, 262156, new Class[]{hd9.class}, new String[]{"valueTextView"}, (Drawable[]) null, (n7c) null, j6c.m6));
        arrayList.add(new o7c(this.b, 262156, new Class[]{hd9.class}, new String[]{"valueTextView"}, (Drawable[]) null, (n7c) null, j6c.t6));
        arrayList.add(new o7c(this.b, 262156, new Class[]{hd9.class}, new String[]{"valueTextView"}, (Drawable[]) null, (n7c) null, j6c.q6));
        arrayList.add(new o7c(this.b, 262156, new Class[]{hd9.class}, new String[]{"valueTextView"}, (Drawable[]) null, (n7c) null, j6c.j7));
        arrayList.add(new o7c(this.b, 0, new Class[]{f3c.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, j6c.G6));
        arrayList.add(new o7c(this.b, 0, new Class[]{f3c.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, j6c.H6));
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
            hwa.i((gwa) obj);
        }
        this.d = false;
        v18 e = v18.e();
        int i2 = v18.F4;
        e.n(this, i2);
        v18.e().k(i2, new Object[0]);
        v18.e().b(this, i2);
        o0(true);
        w92 w92Var = this.a;
        if (w92Var != null) {
            w92Var.h(this.useProxyRow, 0);
            this.a.F();
        }
    }

    public final void n0(int i, View view) {
        boolean z;
        int i2 = this.useProxyRow;
        ArrayList arrayList = this.J;
        if (i == i2) {
            if (hwa.x1 == null) {
                if (!arrayList.isEmpty()) {
                    hwa.x1 = (gwa) arrayList.get(0);
                    if (!this.d) {
                        SharedPreferences.Editor edit = ep7.e1().edit();
                        hwa.x1.a.i(edit);
                        edit.commit();
                    }
                } else {
                    presentFragment(new od9());
                    return;
                }
            }
            this.d = !this.d;
            o0(true);
            ep7.e1();
            ((f3c) view).setChecked(this.d);
            SharedPreferences.Editor edit2 = ep7.e1().edit();
            edit2.putBoolean("proxy_enabled", this.d);
            edit2.commit();
            ConnectionsManager.setProxySettings(this.d, hwa.x1.a);
            v18 e = v18.e();
            int i3 = v18.F4;
            e.n(this, i3);
            v18.e().k(i3, new Object[0]);
            v18.e().b(this, i3);
            for (int i4 = this.n; i4 < this.r; i4++) {
                lm9 lm9Var = (lm9) this.b.N(i4);
                if (lm9Var != null) {
                    ((hd9) lm9Var.a).b();
                }
            }
        } else if (i == this.w) {
            boolean z2 = !hwa.W0;
            hwa.W0 = z2;
            ((f3c) view).setChecked(z2);
            hwa.x();
            o0(true);
        } else if (i >= this.n && i < this.r) {
            if (!this.I.isEmpty()) {
                this.a.N(i);
                return;
            }
            gwa gwaVar = (gwa) arrayList.get(i - this.n);
            this.d = true;
            SharedPreferences.Editor edit3 = ep7.e1().edit();
            gwaVar.a.i(edit3);
            edit3.putBoolean("proxy_enabled", this.d);
            edit3.commit();
            hwa.x1 = gwaVar;
            for (int i5 = this.n; i5 < this.r; i5++) {
                lm9 lm9Var2 = (lm9) this.b.N(i5);
                if (lm9Var2 != null) {
                    hd9 hd9Var = (hd9) lm9Var2.a;
                    if (hd9Var.d == gwaVar) {
                        z = true;
                    } else {
                        z = false;
                    }
                    hd9Var.setChecked(z);
                    hd9Var.b();
                }
            }
            o0(false);
            lm9 lm9Var3 = (lm9) this.b.N(this.useProxyRow);
            if (lm9Var3 != null) {
                ((f3c) lm9Var3.a).setChecked(true);
            }
            ConnectionsManager.setProxySettings(this.d, hwa.x1.a);
        } else if (i == this.proxyAddRow) {
            presentFragment(new od9());
        } else if (i == this.H) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = on6.M0(2131751538, null);
            ee eeVar = alertDialog$Builder.a;
            eeVar.X = M0;
            alertDialog$Builder.g(on6.M0(2131752564, null), null);
            eeVar.V = on6.M0(2131751468, null);
            alertDialog$Builder.j(on6.M0(2131751557, null), new dd9(this));
            showDialog(eeVar);
            TextView textView = (TextView) eeVar.d(-1);
            if (textView != null) {
                m7c.X(textView, j6c.k7, null);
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
        bw3.q(this.currentAccount).g();
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        hwa.t();
        this.c = ConnectionsManager.getInstance(this.currentAccount).getConnectionState();
        v18.e().b(this, v18.H4);
        v18.e().b(this, v18.F4);
        v18.e().b(this, v18.G4);
        v18.f(this.currentAccount).b(this, v18.V1);
        boolean z = false;
        if (ep7.e1().getBoolean("proxy_enabled", false) && !hwa.v1.isEmpty()) {
            z = true;
        }
        this.d = z;
        o0(true);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        v18.e().n(this, v18.H4);
        v18.e().n(this, v18.F4);
        v18.e().n(this, v18.G4);
        v18.f(this.currentAccount).n(this, v18.V1);
    }

    @Override
    public final void onResume() {
        super.onResume();
        w92 w92Var = this.a;
        if (w92Var != null) {
            w92Var.f();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
