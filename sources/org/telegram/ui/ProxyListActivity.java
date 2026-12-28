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
public class ProxyListActivity extends org.telegram.ui.ActionBar.e implements uv7 {
    public int H;
    public final ArrayList I;
    public final ArrayList J;
    public boolean K;
    public m82 a;
    public kf9 b;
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
        hashSet.add(Integer.valueOf(aje.v6));
        hashSet.add(Integer.valueOf(aje.V6));
        hashSet.add(Integer.valueOf(aje.t6));
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.F6));
        hashSet.add(Integer.valueOf(aje.u6));
        hashSet.add(Integer.valueOf(aje.C6));
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.c6));
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.p8));
        hashSet.add(Integer.valueOf(aje.m8));
        hashSet.add(Integer.valueOf(aje.X5));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new ff0(false));
        this.simpleActionBar.setTitle(ki6.M0(2131746165, null));
        jr5 jr5Var = this.parentLayout;
        if (jr5Var != null && ((ActionBarLayout) jr5Var).W0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new uv8(this, (byte) 6));
        this.a = new m82(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        kf9 kf9Var = new kf9(context, null);
        this.b = kf9Var;
        kf9Var.z1();
        ((qe3) this.b.getItemAnimator()).C = false;
        ((qe3) this.b.getItemAnimator()).o = h63.f;
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new tb6(1, false));
        frameLayout.addView(this.b, nqh.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new dl4(this, (byte) 29));
        this.b.setOnItemLongClickListener(new s59(this));
        sta B = this.simpleActionBar.B();
        B.b(1, 2131232378, null, null, nm.M(54.0f), null).setContentDescription(ki6.M0(2131744299, null));
        B.b(0, 2131232123, null, null, nm.M(54.0f), null).setContentDescription(ki6.M0(2131751521, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new gb2(this, context, (byte) 3));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int r9, int r10, java.lang.Object... r11) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProxyListActivity.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    @Override
    public final kf9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eke(this.b, 262156, new Class[]{w59.class}, new String[]{"valueTextView"}, (Drawable[]) null, (dke) null, aje.m6));
        arrayList.add(new eke(this.b, 262156, new Class[]{w59.class}, new String[]{"valueTextView"}, (Drawable[]) null, (dke) null, aje.t6));
        arrayList.add(new eke(this.b, 262156, new Class[]{w59.class}, new String[]{"valueTextView"}, (Drawable[]) null, (dke) null, aje.q6));
        arrayList.add(new eke(this.b, 262156, new Class[]{w59.class}, new String[]{"valueTextView"}, (Drawable[]) null, (dke) null, aje.j7));
        arrayList.add(new eke(this.b, 0, new Class[]{xfe.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, aje.G6));
        arrayList.add(new eke(this.b, 0, new Class[]{xfe.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, aje.H6));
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
            fna.i((ena) obj);
        }
        this.d = false;
        yv7 e = yv7.e();
        int i2 = yv7.J4;
        e.n(this, i2);
        yv7.e().k(i2, new Object[0]);
        yv7.e().b(this, i2);
        p0(true);
        m82 m82Var = this.a;
        if (m82Var != null) {
            m82Var.h(this.useProxyRow, 0);
            this.a.F();
        }
    }

    public final void o0(int i, View view) {
        boolean z;
        int i2 = this.useProxyRow;
        ArrayList arrayList = this.J;
        if (i == i2) {
            if (fna.x1 == null) {
                if (!arrayList.isEmpty()) {
                    fna.x1 = (ena) arrayList.get(0);
                    if (!this.d) {
                        SharedPreferences.Editor edit = gj7.g1().edit();
                        fna.x1.a.i(edit);
                        edit.commit();
                    }
                } else {
                    presentFragment(new d69());
                    return;
                }
            }
            this.d = !this.d;
            p0(true);
            gj7.g1();
            ((xfe) view).setChecked(this.d);
            SharedPreferences.Editor edit2 = gj7.g1().edit();
            edit2.putBoolean("proxy_enabled", this.d);
            edit2.commit();
            ConnectionsManager.setProxySettings(this.d, fna.x1.a);
            yv7 e = yv7.e();
            int i3 = yv7.J4;
            e.n(this, i3);
            yv7.e().k(i3, new Object[0]);
            yv7.e().b(this, i3);
            for (int i4 = this.n; i4 < this.r; i4++) {
                ue9 ue9Var = (ue9) this.b.N(i4);
                if (ue9Var != null) {
                    ((w59) ue9Var.a).b();
                }
            }
        } else if (i == this.w) {
            boolean z2 = !fna.W0;
            fna.W0 = z2;
            ((xfe) view).setChecked(z2);
            fna.z();
            p0(true);
        } else if (i >= this.n && i < this.r) {
            if (!this.I.isEmpty()) {
                this.a.b0(i);
                return;
            }
            ena enaVar = (ena) arrayList.get(i - this.n);
            this.d = true;
            SharedPreferences.Editor edit3 = gj7.g1().edit();
            enaVar.a.i(edit3);
            edit3.putBoolean("proxy_enabled", this.d);
            edit3.commit();
            fna.x1 = enaVar;
            for (int i5 = this.n; i5 < this.r; i5++) {
                ue9 ue9Var2 = (ue9) this.b.N(i5);
                if (ue9Var2 != null) {
                    w59 w59Var = (w59) ue9Var2.a;
                    if (w59Var.d == enaVar) {
                        z = true;
                    } else {
                        z = false;
                    }
                    w59Var.setChecked(z);
                    w59Var.b();
                }
            }
            p0(false);
            ue9 ue9Var3 = (ue9) this.b.N(this.useProxyRow);
            if (ue9Var3 != null) {
                ((xfe) ue9Var3.a).setChecked(true);
            }
            ConnectionsManager.setProxySettings(this.d, fna.x1.a);
        } else if (i == this.proxyAddRow) {
            presentFragment(new d69());
        } else if (i == this.H) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = ki6.M0(2131751502, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.X = M0;
            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
            zeVar.V = ki6.M0(2131751432, null);
            alertDialog$Builder.j(ki6.M0(2131751521, null), new s59(this));
            showDialog(zeVar);
            TextView textView = (TextView) zeVar.d(-1);
            if (textView != null) {
                cke.X(textView, aje.k7, null);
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
        au3.q(this.currentAccount).g();
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        fna.t();
        this.c = ConnectionsManager.getInstance(this.currentAccount).getConnectionState();
        yv7.e().b(this, yv7.L4);
        yv7.e().b(this, yv7.J4);
        yv7.e().b(this, yv7.K4);
        yv7.f(this.currentAccount).b(this, yv7.V1);
        boolean z = false;
        if (gj7.g1().getBoolean("proxy_enabled", false) && !fna.v1.isEmpty()) {
            z = true;
        }
        this.d = z;
        p0(true);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        yv7.e().n(this, yv7.L4);
        yv7.e().n(this, yv7.J4);
        yv7.e().n(this, yv7.K4);
        yv7.f(this.currentAccount).n(this, yv7.V1);
    }

    @Override
    public final void onResume() {
        super.onResume();
        m82 m82Var = this.a;
        if (m82Var != null) {
            m82Var.f();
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
