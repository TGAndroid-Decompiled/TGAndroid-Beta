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
public class ProxyListActivity extends org.telegram.ui.ActionBar.e implements ax7 {
    public int H;
    public final ArrayList I;
    public final ArrayList J;
    public boolean K;
    public n82 a;
    public ch9 b;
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
        hashSet.add(Integer.valueOf(yle.v6));
        hashSet.add(Integer.valueOf(yle.V6));
        hashSet.add(Integer.valueOf(yle.t6));
        hashSet.add(Integer.valueOf(yle.A6));
        hashSet.add(Integer.valueOf(yle.F6));
        hashSet.add(Integer.valueOf(yle.u6));
        hashSet.add(Integer.valueOf(yle.C6));
        hashSet.add(Integer.valueOf(yle.X6));
        hashSet.add(Integer.valueOf(yle.c6));
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.p8));
        hashSet.add(Integer.valueOf(yle.m8));
        hashSet.add(Integer.valueOf(yle.X5));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new ff0(false));
        this.simpleActionBar.setTitle(fj6.M0(2131746132, null));
        lr5 lr5Var = this.parentLayout;
        if (lr5Var != null && ((ActionBarLayout) lr5Var).W0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new sv8(this, (byte) 7));
        this.a = new n82(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ch9 ch9Var = new ch9(context, null);
        this.b = ch9Var;
        ch9Var.z1();
        ((re3) this.b.getItemAnimator()).C = false;
        ((re3) this.b.getItemAnimator()).o = i63.f;
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new xb6(1, false));
        frameLayout.addView(this.b, euh.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new el4(this, (byte) 29));
        this.b.setOnItemLongClickListener(new k79(this));
        mva B = this.simpleActionBar.B();
        B.b(1, 2131232378, null, null, nm.M(54.0f), null).setContentDescription(fj6.M0(2131744266, null));
        B.b(0, 2131232123, null, null, nm.M(54.0f), null).setContentDescription(fj6.M0(2131751521, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new hb2(this, context, (byte) 3));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int r9, int r10, java.lang.Object... r11) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProxyListActivity.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    @Override
    public final ch9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cne(this.b, 262156, new Class[]{p79.class}, new String[]{"valueTextView"}, (Drawable[]) null, (bne) null, yle.m6));
        arrayList.add(new cne(this.b, 262156, new Class[]{p79.class}, new String[]{"valueTextView"}, (Drawable[]) null, (bne) null, yle.t6));
        arrayList.add(new cne(this.b, 262156, new Class[]{p79.class}, new String[]{"valueTextView"}, (Drawable[]) null, (bne) null, yle.q6));
        arrayList.add(new cne(this.b, 262156, new Class[]{p79.class}, new String[]{"valueTextView"}, (Drawable[]) null, (bne) null, yle.j7));
        arrayList.add(new cne(this.b, 0, new Class[]{tie.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, yle.G6));
        arrayList.add(new cne(this.b, 0, new Class[]{tie.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, yle.H6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void n0() {
        ArrayList arrayList = this.J;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            apa.i((zoa) obj);
        }
        this.d = false;
        ex7 e = ex7.e();
        int i2 = ex7.J4;
        e.n(this, i2);
        ex7.e().k(i2, new Object[0]);
        ex7.e().b(this, i2);
        p0(true);
        n82 n82Var = this.a;
        if (n82Var != null) {
            n82Var.h(this.useProxyRow, 0);
            this.a.F();
        }
    }

    public final void o0(int i, View view) {
        boolean z;
        int i2 = this.useProxyRow;
        ArrayList arrayList = this.J;
        if (i == i2) {
            if (apa.x1 == null) {
                if (!arrayList.isEmpty()) {
                    apa.x1 = (zoa) arrayList.get(0);
                    if (!this.d) {
                        SharedPreferences.Editor edit = mk7.g1().edit();
                        apa.x1.a.i(edit);
                        edit.commit();
                    }
                } else {
                    presentFragment(new w79());
                    return;
                }
            }
            this.d = !this.d;
            p0(true);
            mk7.g1();
            ((tie) view).setChecked(this.d);
            SharedPreferences.Editor edit2 = mk7.g1().edit();
            edit2.putBoolean("proxy_enabled", this.d);
            edit2.commit();
            ConnectionsManager.setProxySettings(this.d, apa.x1.a);
            ex7 e = ex7.e();
            int i3 = ex7.J4;
            e.n(this, i3);
            ex7.e().k(i3, new Object[0]);
            ex7.e().b(this, i3);
            for (int i4 = this.n; i4 < this.r; i4++) {
                mg9 mg9Var = (mg9) this.b.N(i4);
                if (mg9Var != null) {
                    ((p79) mg9Var.a).b();
                }
            }
        } else if (i == this.w) {
            boolean z2 = !apa.W0;
            apa.W0 = z2;
            ((tie) view).setChecked(z2);
            apa.z();
            p0(true);
        } else if (i >= this.n && i < this.r) {
            if (!this.I.isEmpty()) {
                this.a.b0(i);
                return;
            }
            zoa zoaVar = (zoa) arrayList.get(i - this.n);
            this.d = true;
            SharedPreferences.Editor edit3 = mk7.g1().edit();
            zoaVar.a.i(edit3);
            edit3.putBoolean("proxy_enabled", this.d);
            edit3.commit();
            apa.x1 = zoaVar;
            for (int i5 = this.n; i5 < this.r; i5++) {
                mg9 mg9Var2 = (mg9) this.b.N(i5);
                if (mg9Var2 != null) {
                    p79 p79Var = (p79) mg9Var2.a;
                    if (p79Var.d == zoaVar) {
                        z = true;
                    } else {
                        z = false;
                    }
                    p79Var.setChecked(z);
                    p79Var.b();
                }
            }
            p0(false);
            mg9 mg9Var3 = (mg9) this.b.N(this.useProxyRow);
            if (mg9Var3 != null) {
                ((tie) mg9Var3.a).setChecked(true);
            }
            ConnectionsManager.setProxySettings(this.d, apa.x1.a);
        } else if (i == this.proxyAddRow) {
            presentFragment(new w79());
        } else if (i == this.H) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = fj6.M0(2131751502, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.X = M0;
            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
            zeVar.V = fj6.M0(2131751432, null);
            alertDialog$Builder.j(fj6.M0(2131751521, null), new k79(this));
            showDialog(zeVar);
            TextView textView = (TextView) zeVar.d(-1);
            if (textView != null) {
                ane.X(textView, yle.k7, null);
            }
        }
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
        bu3.q(this.currentAccount).g();
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        apa.t();
        this.c = ConnectionsManager.getInstance(this.currentAccount).getConnectionState();
        ex7.e().b(this, ex7.L4);
        ex7.e().b(this, ex7.J4);
        ex7.e().b(this, ex7.K4);
        ex7.f(this.currentAccount).b(this, ex7.V1);
        boolean z = false;
        if (mk7.g1().getBoolean("proxy_enabled", false) && !apa.v1.isEmpty()) {
            z = true;
        }
        this.d = z;
        p0(true);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ex7.e().n(this, ex7.L4);
        ex7.e().n(this, ex7.J4);
        ex7.e().n(this, ex7.K4);
        ex7.f(this.currentAccount).n(this, ex7.V1);
    }

    @Override
    public final void onResume() {
        super.onResume();
        n82 n82Var = this.a;
        if (n82Var != null) {
            n82Var.f();
        }
    }

    public final void p0(boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProxyListActivity.p0(boolean):void");
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
