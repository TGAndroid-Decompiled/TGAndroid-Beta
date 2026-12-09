package org.telegram.ui;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public class PasskeysActivity extends org.telegram.ui.ActionBar.e {
    public gic a;
    public int addPasskeyRow;
    public final ArrayList b;

    public PasskeysActivity(ArrayList arrayList) {
        super(null);
        this.b = arrayList;
    }

    public static void f0(int i, iwb iwbVar, Context context, boolean z) {
        vy0 h = op9.h(1, iwbVar, context, false);
        LinearLayout j = op9.j(context, 1);
        j.setPadding(bm.M(16.0f), 0, bm.M(16.0f), bm.M(8.0f));
        h.N = j;
        ?? imageView = new ImageView(context);
        imageView.f(2131624117, bm.M(115.0f), bm.M(115.0f), null);
        imageView.d();
        j.addView((View) imageView, k1f.t(115, 115, 17, 0, 0, 0, 9));
        int i2 = nwb.j5;
        TextView b = n9f.b(context, 18.0f, i2, true, iwbVar);
        op9.q(b, 17, null, 2131747302);
        j.addView(b, k1f.k(32.0f, 0.0f, 32.0f, 6.0f, -1, -2));
        TextView b2 = n9f.b(context, 14.0f, i2, false, iwbVar);
        op9.q(b2, 17, null, 2131747303);
        j.addView(b2, k1f.k(32.0f, 0.0f, 32.0f, 24.0f, -1, -2));
        t94 t94Var = new t94(1, iwbVar, context);
        t94Var.a(2131232042, kh6.M0(2131747309, null), kh6.M0(2131747310, null));
        j.addView(t94Var, k1f.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        t94 t94Var2 = new t94(1, iwbVar, context);
        t94Var2.a(2131231801, kh6.M0(2131747307, null), kh6.M0(2131747308, null));
        j.addView(t94Var2, k1f.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        t94 t94Var3 = new t94(1, iwbVar, context);
        t94Var3.a(2131231868, kh6.M0(2131747305, null), kh6.M0(2131747306, null));
        j.addView(t94Var3, k1f.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        l61 i3 = kwb.i(24, iwbVar, context, true);
        i3.i(kh6.M0(2131747304, null), false, true);
        i3.setOnClickListener(new dg(i3, context, i, h, (byte) 5));
        if (z) {
            j.addView(i3, k1f.k(0.0f, 16.0f, 0.0f, 8.0f, -1, 48));
        }
        h.G();
        h.show();
    }

    public final void Z(TL_account.Passkey passkey) {
        bic bicVar;
        this.b.add(passkey);
        gic gicVar = this.a;
        if (gicVar != null && (bicVar = gicVar.h3) != null) {
            bicVar.O(true);
        }
        e41 I = m41.b0(this).I(2131624116, kh6.M0(2131747314, null), kh6.a0(null, null, 2131747315, passkey.name));
        I.j = 5000;
        I.k(true);
    }

    public final void a0() {
        Activity parentActivity = getParentActivity();
        int i = this.currentAccount;
        iwb iwbVar = this.resourceProvider;
        boolean z = true;
        if (this.b.size() + 1 > getMessagesController().n4.H.f()) {
            z = false;
        }
        f0(i, iwbVar, parentActivity, z);
    }

    public final void b0(TL_account.Passkey passkey, String str) {
        if (str != null) {
            if (!"CANCELLED".equalsIgnoreCase(str)) {
                if ("EMPTY".equalsIgnoreCase(str)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = kh6.M0(2131747298, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    deVar.U = kh6.M0(2131747299, null);
                    k10.u(null, 2131747497, alertDialog$Builder, null);
                    return;
                }
                m41.b0(this).f0(str, true);
            }
        } else if (passkey != null) {
            xi7.s1(this.currentAccount).w4(0L, "SETUP_PASSKEY");
            Z(passkey);
        }
    }

    public final void c0(TL_account.Passkey passkey, String str, int i) {
        this.b.remove(passkey);
        this.a.h3.O(true);
        TL_account.deletePasskey deletepasskey = new TL_account.deletePasskey();
        deletepasskey.id = str;
        ConnectionsManager.getInstance(this.currentAccount).sendRequestTyped(deletepasskey, new tc((byte) 0), new dp1(this, i, passkey, (byte) 2));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(kh6.M0(2131747317, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new rx5(this, (byte) 17));
        FrameLayout frameLayout = new FrameLayout(context);
        gic gicVar = new gic(this, new e78(this, (byte) 0), new p68(this, (byte) 1), null);
        this.a = gicVar;
        gicVar.y1();
        this.a.setSectionsDrawBackground(true);
        gic gicVar2 = this.a;
        gicVar2.h3.r = false;
        frameLayout.addView(gicVar2, k1f.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public final void d0(sgc sgcVar, View view) {
        if (sgcVar.d == -1) {
            l78.a(getParentActivity(), this.currentAccount, new e78(this, (byte) 1));
        } else if (sgcVar.H != null) {
            e0(view);
        }
    }

    public final void e0(View view) {
        ArrayList arrayList;
        boolean z = view instanceof ImageView;
        ViewParent viewParent = view;
        if (z) {
            viewParent = view.getParent();
        }
        g78 g78Var = (g78) viewParent;
        String str = g78Var.w;
        int i = 0;
        while (true) {
            arrayList = this.b;
            if (i < arrayList.size()) {
                if (str.equals(((TL_account.Passkey) arrayList.get(i)).id)) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        int i2 = i;
        if (i2 >= 0 && i2 < arrayList.size()) {
            wz5 K = wz5.K(this, g78Var);
            K.b(2131232118, kh6.M0(2131751556, null), new r96(this, (TL_account.Passkey) arrayList.get(i2), str, i2, (byte) 19), true);
            K.Z(this.a.a1(g78Var, false));
            K.c0();
        }
    }

    @Override
    public final hf9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
