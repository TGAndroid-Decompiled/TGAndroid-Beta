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
public class ProxyListActivity extends org.telegram.ui.ActionBar.e implements nu7 {
    public int E;
    public final ArrayList F;
    public final ArrayList G;
    public boolean H;
    public t82 a;
    public ye9 b;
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
        hashSet.add(Integer.valueOf(jwb.B6));
        hashSet.add(Integer.valueOf(jwb.b7));
        hashSet.add(Integer.valueOf(jwb.z6));
        hashSet.add(Integer.valueOf(jwb.G6));
        hashSet.add(Integer.valueOf(jwb.L6));
        hashSet.add(Integer.valueOf(jwb.A6));
        hashSet.add(Integer.valueOf(jwb.I6));
        hashSet.add(Integer.valueOf(jwb.d7));
        hashSet.add(Integer.valueOf(jwb.i6));
        hashSet.add(Integer.valueOf(jwb.t8));
        hashSet.add(Integer.valueOf(jwb.A8));
        hashSet.add(Integer.valueOf(jwb.v8));
        hashSet.add(Integer.valueOf(jwb.s8));
        hashSet.add(Integer.valueOf(jwb.d6));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new oe0(false));
        this.simpleActionBar.setTitle(jh6.M0(2131746259, null));
        iq5 iq5Var = this.parentLayout;
        if (iq5Var != null && ((ActionBarLayout) iq5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new mv8(this, (byte) 4));
        this.a = new t82(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ye9 ye9Var = new ye9(context, null);
        this.b = ye9Var;
        ye9Var.y1();
        ((he3) this.b.getItemAnimator()).C = false;
        ((he3) this.b.getItemAnimator()).o = r63.f;
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new pa6(1, false));
        frameLayout.addView(this.b, b1f.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new lk4(this, (byte) 28));
        this.b.setOnItemLongClickListener(new e59(this));
        wta A = this.simpleActionBar.A();
        A.b(1, 2131232373, null, null, am.M(54.0f), null).setContentDescription(jh6.M0(2131744422, null));
        A.b(0, 2131232118, null, null, am.M(54.0f), null).setContentDescription(jh6.M0(2131751557, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new z58(this, context, (byte) 1));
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
            uma.i((tma) obj);
        }
        this.d = false;
        ru7 e = ru7.e();
        int i2 = ru7.F4;
        e.n(this, i2);
        ru7.e().k(i2, new Object[0]);
        ru7.e().b(this, i2);
        i0(true);
        t82 t82Var = this.a;
        if (t82Var != null) {
            t82Var.h(this.useProxyRow, 0);
            this.a.F();
        }
    }

    @Override
    public final ye9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jxb(this.b, 262156, new Class[]{i59.class}, new String[]{"valueTextView"}, (Drawable[]) null, (ixb) null, jwb.s6));
        arrayList.add(new jxb(this.b, 262156, new Class[]{i59.class}, new String[]{"valueTextView"}, (Drawable[]) null, (ixb) null, jwb.z6));
        arrayList.add(new jxb(this.b, 262156, new Class[]{i59.class}, new String[]{"valueTextView"}, (Drawable[]) null, (ixb) null, jwb.w6));
        arrayList.add(new jxb(this.b, 262156, new Class[]{i59.class}, new String[]{"valueTextView"}, (Drawable[]) null, (ixb) null, jwb.p7));
        arrayList.add(new jxb(this.b, 0, new Class[]{ftb.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, jwb.M6));
        arrayList.add(new jxb(this.b, 0, new Class[]{ftb.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, jwb.N6));
        return arrayList;
    }

    public final void h0(int i, View view) {
        boolean z;
        int i2 = this.useProxyRow;
        ArrayList arrayList = this.G;
        if (i == i2) {
            if (uma.w1 == null) {
                if (!arrayList.isEmpty()) {
                    uma.w1 = (tma) arrayList.get(0);
                    if (!this.d) {
                        SharedPreferences.Editor edit = li7.e1().edit();
                        uma.w1.a.i(edit);
                        edit.commit();
                    }
                } else {
                    presentFragment(new p59());
                    return;
                }
            }
            this.d = !this.d;
            i0(true);
            li7.e1();
            ((ftb) view).setChecked(this.d);
            SharedPreferences.Editor edit2 = li7.e1().edit();
            edit2.putBoolean("proxy_enabled", this.d);
            edit2.commit();
            ConnectionsManager.setProxySettings(this.d, uma.w1.a);
            ru7 e = ru7.e();
            int i3 = ru7.F4;
            e.n(this, i3);
            ru7.e().k(i3, new Object[0]);
            ru7.e().b(this, i3);
            for (int i4 = this.n; i4 < this.r; i4++) {
                ie9 ie9Var = (ie9) this.b.L(i4);
                if (ie9Var != null) {
                    ((i59) ie9Var.a).b();
                }
            }
        } else if (i == this.w) {
            boolean z2 = !uma.V0;
            uma.V0 = z2;
            ((ftb) view).setChecked(z2);
            uma.x();
            i0(true);
        } else if (i >= this.n && i < this.r) {
            if (!this.F.isEmpty()) {
                this.a.N(i);
                return;
            }
            tma tmaVar = (tma) arrayList.get(i - this.n);
            this.d = true;
            SharedPreferences.Editor edit3 = li7.e1().edit();
            tmaVar.a.i(edit3);
            edit3.putBoolean("proxy_enabled", this.d);
            edit3.commit();
            uma.w1 = tmaVar;
            for (int i5 = this.n; i5 < this.r; i5++) {
                ie9 ie9Var2 = (ie9) this.b.L(i5);
                if (ie9Var2 != null) {
                    i59 i59Var = (i59) ie9Var2.a;
                    if (i59Var.d == tmaVar) {
                        z = true;
                    } else {
                        z = false;
                    }
                    i59Var.setChecked(z);
                    i59Var.b();
                }
            }
            i0(false);
            ie9 ie9Var3 = (ie9) this.b.L(this.useProxyRow);
            if (ie9Var3 != null) {
                ((ftb) ie9Var3.a).setChecked(true);
            }
            ConnectionsManager.setProxySettings(this.d, uma.w1.a);
        } else if (i == this.proxyAddRow) {
            presentFragment(new p59());
        } else if (i == this.E) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = jh6.M0(2131751538, null);
            ce ceVar = alertDialog$Builder.a;
            ceVar.U = M0;
            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
            ceVar.S = jh6.M0(2131751468, null);
            alertDialog$Builder.j(jh6.M0(2131751557, null), new e59(this));
            showDialog(ceVar);
            TextView textView = (TextView) ceVar.d(-1);
            if (textView != null) {
                hxb.X(textView, jwb.q7, null);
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
        us3.q(this.currentAccount).g();
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        uma.t();
        this.c = ConnectionsManager.getInstance(this.currentAccount).getConnectionState();
        ru7.e().b(this, ru7.H4);
        ru7.e().b(this, ru7.F4);
        ru7.e().b(this, ru7.G4);
        ru7.f(this.currentAccount).b(this, ru7.V1);
        boolean z = false;
        if (li7.e1().getBoolean("proxy_enabled", false) && !uma.u1.isEmpty()) {
            z = true;
        }
        this.d = z;
        i0(true);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ru7.e().n(this, ru7.H4);
        ru7.e().n(this, ru7.F4);
        ru7.e().n(this, ru7.G4);
        ru7.f(this.currentAccount).n(this, ru7.V1);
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
