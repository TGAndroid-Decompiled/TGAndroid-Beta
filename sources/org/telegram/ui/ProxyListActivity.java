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
public class ProxyListActivity extends org.telegram.ui.ActionBar.e implements ap7 {
    public int E;
    public final ArrayList F;
    public final ArrayList G;
    public boolean H;
    public s20 a;
    public l99 b;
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
        hashSet.add(Integer.valueOf(pqb.B6));
        hashSet.add(Integer.valueOf(pqb.b7));
        hashSet.add(Integer.valueOf(pqb.z6));
        hashSet.add(Integer.valueOf(pqb.G6));
        hashSet.add(Integer.valueOf(pqb.L6));
        hashSet.add(Integer.valueOf(pqb.A6));
        hashSet.add(Integer.valueOf(pqb.I6));
        hashSet.add(Integer.valueOf(pqb.d7));
        hashSet.add(Integer.valueOf(pqb.i6));
        hashSet.add(Integer.valueOf(pqb.t8));
        hashSet.add(Integer.valueOf(pqb.A8));
        hashSet.add(Integer.valueOf(pqb.v8));
        hashSet.add(Integer.valueOf(pqb.s8));
        hashSet.add(Integer.valueOf(pqb.d6));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new gd0(false));
        this.simpleActionBar.setTitle(sc6.M0(2131746320, null));
        vl5 vl5Var = this.parentLayout;
        if (vl5Var != null && ((ActionBarLayout) vl5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new xp8(this, (byte) 5));
        this.a = new s20(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        l99 l99Var = new l99(context, null);
        this.b = l99Var;
        l99Var.u1();
        ((ic3) this.b.getItemAnimator()).C = false;
        ((ic3) this.b.getItemAnimator()).o = t43.f;
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new a66(1, false));
        frameLayout.addView(this.b, que.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new wh4(this, (byte) 27));
        this.b.setOnItemLongClickListener(new jz8(this));
        coa r = this.simpleActionBar.r();
        r.b(1, 2131232371, null, null, gl.M(54.0f), null).setContentDescription(sc6.M0(2131744495, null));
        r.b(0, 2131232116, null, null, gl.M(54.0f), null).setContentDescription(sc6.M0(2131751555, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new n08(this, context, (byte) 1));
        return this.fragmentView;
    }

    public final void d0() {
        ArrayList arrayList = this.G;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            kha.i((jha) obj);
        }
        this.d = false;
        ep7 e = ep7.e();
        int i2 = ep7.D4;
        e.n(this, i2);
        ep7.e().k(i2, new Object[0]);
        ep7.e().b(this, i2);
        f0(true);
        s20 s20Var = this.a;
        if (s20Var != null) {
            s20Var.h(this.useProxyRow, 0);
            this.a.F();
        }
    }

    @Override
    public final void didReceivedNotification(int r9, int r10, java.lang.Object... r11) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProxyListActivity.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e0(int i, View view) {
        boolean z;
        int i2 = this.useProxyRow;
        ArrayList arrayList = this.G;
        if (i == i2) {
            if (kha.x1 == null) {
                if (!arrayList.isEmpty()) {
                    kha.x1 = (jha) arrayList.get(0);
                    if (!this.d) {
                        SharedPreferences.Editor edit = ce7.e1().edit();
                        kha.x1.a.i(edit);
                        edit.commit();
                    }
                } else {
                    presentFragment(new vz8());
                    return;
                }
            }
            this.d = !this.d;
            f0(true);
            ce7.e1();
            ((lnb) view).setChecked(this.d);
            SharedPreferences.Editor edit2 = ce7.e1().edit();
            edit2.putBoolean("proxy_enabled", this.d);
            edit2.commit();
            ConnectionsManager.setProxySettings(this.d, kha.x1.a);
            ep7 e = ep7.e();
            int i3 = ep7.D4;
            e.n(this, i3);
            ep7.e().k(i3, new Object[0]);
            ep7.e().b(this, i3);
            for (int i4 = this.n; i4 < this.r; i4++) {
                v89 v89Var = (v89) this.b.L(i4);
                if (v89Var != null) {
                    ((nz8) v89Var.a).b();
                }
            }
        } else if (i == this.w) {
            boolean z2 = !kha.W0;
            kha.W0 = z2;
            ((lnb) view).setChecked(z2);
            kha.x();
            f0(true);
        } else if (i >= this.n && i < this.r) {
            if (!this.F.isEmpty()) {
                this.a.P(i);
                return;
            }
            jha jhaVar = (jha) arrayList.get(i - this.n);
            this.d = true;
            SharedPreferences.Editor edit3 = ce7.e1().edit();
            jhaVar.a.i(edit3);
            edit3.putBoolean("proxy_enabled", this.d);
            edit3.commit();
            kha.x1 = jhaVar;
            for (int i5 = this.n; i5 < this.r; i5++) {
                v89 v89Var2 = (v89) this.b.L(i5);
                if (v89Var2 != null) {
                    nz8 nz8Var = (nz8) v89Var2.a;
                    if (nz8Var.d == jhaVar) {
                        z = true;
                    } else {
                        z = false;
                    }
                    nz8Var.setChecked(z);
                    nz8Var.b();
                }
            }
            f0(false);
            v89 v89Var3 = (v89) this.b.L(this.useProxyRow);
            if (v89Var3 != null) {
                ((lnb) v89Var3.a).setChecked(true);
            }
            ConnectionsManager.setProxySettings(this.d, kha.x1.a);
        } else if (i == this.proxyAddRow) {
            presentFragment(new vz8());
        } else if (i == this.E) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = sc6.M0(2131751536, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.U = M0;
            alertDialog$Builder.g(sc6.M0(2131752562, null), null);
            hdVar.S = sc6.M0(2131751466, null);
            alertDialog$Builder.j(sc6.M0(2131751555, null), new jz8(this));
            showDialog(hdVar);
            TextView textView = (TextView) hdVar.c(-1);
            if (textView != null) {
                nrb.X(textView, pqb.q7, null);
            }
        }
    }

    public final void f0(boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProxyListActivity.f0(boolean):void");
    }

    @Override
    public final l99 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new prb(this.b, 262156, new Class[]{nz8.class}, new String[]{"valueTextView"}, (Drawable[]) null, (orb) null, pqb.s6));
        arrayList.add(new prb(this.b, 262156, new Class[]{nz8.class}, new String[]{"valueTextView"}, (Drawable[]) null, (orb) null, pqb.z6));
        arrayList.add(new prb(this.b, 262156, new Class[]{nz8.class}, new String[]{"valueTextView"}, (Drawable[]) null, (orb) null, pqb.w6));
        arrayList.add(new prb(this.b, 262156, new Class[]{nz8.class}, new String[]{"valueTextView"}, (Drawable[]) null, (orb) null, pqb.p7));
        arrayList.add(new prb(this.b, 0, new Class[]{lnb.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, pqb.M6));
        arrayList.add(new prb(this.b, 0, new Class[]{lnb.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, pqb.N6));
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
        vq3.q(this.currentAccount).g();
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        kha.t();
        this.c = ConnectionsManager.getInstance(this.currentAccount).getConnectionState();
        ep7.e().b(this, ep7.F4);
        ep7.e().b(this, ep7.D4);
        ep7.e().b(this, ep7.E4);
        ep7.f(this.currentAccount).b(this, ep7.T1);
        boolean z = false;
        if (ce7.e1().getBoolean("proxy_enabled", false) && !kha.v1.isEmpty()) {
            z = true;
        }
        this.d = z;
        f0(true);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ep7.e().n(this, ep7.F4);
        ep7.e().n(this, ep7.D4);
        ep7.e().n(this, ep7.E4);
        ep7.f(this.currentAccount).n(this, ep7.T1);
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
