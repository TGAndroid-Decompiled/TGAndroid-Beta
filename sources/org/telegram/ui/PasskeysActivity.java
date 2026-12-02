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
    public qfc a;
    public int addPasskeyRow;
    public final ArrayList b;

    public PasskeysActivity(ArrayList arrayList) {
        super(null);
        this.b = arrayList;
    }

    public static void f0(int i, stb stbVar, Context context, boolean z) {
        ky0 h = dn9.h(1, stbVar, context, false);
        LinearLayout j = dn9.j(context, 1);
        j.setPadding(ol.M(16.0f), 0, ol.M(16.0f), ol.M(8.0f));
        h.N = j;
        ?? imageView = new ImageView(context);
        imageView.f(2131624116, ol.M(115.0f), ol.M(115.0f), null);
        imageView.d();
        j.addView((View) imageView, tye.t(115, 115, 17, 0, 0, 0, 9));
        int i2 = xtb.j5;
        TextView b = u6f.b(context, 18.0f, i2, true, stbVar);
        dn9.q(b, 17, null, 2131747350);
        j.addView(b, tye.k(32.0f, 0.0f, 32.0f, 6.0f, -1, -2));
        TextView b2 = u6f.b(context, 14.0f, i2, false, stbVar);
        dn9.q(b2, 17, null, 2131747351);
        j.addView(b2, tye.k(32.0f, 0.0f, 32.0f, 24.0f, -1, -2));
        l94 l94Var = new l94(1, stbVar, context);
        l94Var.a(2131232040, pf6.M0(2131747357, null), pf6.M0(2131747358, null));
        j.addView(l94Var, tye.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        l94 l94Var2 = new l94(1, stbVar, context);
        l94Var2.a(2131231800, pf6.M0(2131747355, null), pf6.M0(2131747356, null));
        j.addView(l94Var2, tye.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        l94 l94Var3 = new l94(1, stbVar, context);
        l94Var3.a(2131231867, pf6.M0(2131747353, null), pf6.M0(2131747354, null));
        j.addView(l94Var3, tye.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        a61 i3 = utb.i(24, stbVar, context, true);
        i3.i(pf6.M0(2131747352, null), false, true);
        i3.setOnClickListener(new qf(i3, context, i, h, (byte) 5));
        if (z) {
            j.addView(i3, tye.k(0.0f, 16.0f, 0.0f, 8.0f, -1, 48));
        }
        h.F();
        h.show();
    }

    public final void Z(TL_account.Passkey passkey) {
        lfc lfcVar;
        this.b.add(passkey);
        qfc qfcVar = this.a;
        if (qfcVar != null && (lfcVar = qfcVar.g3) != null) {
            lfcVar.O(true);
        }
        t31 I = b41.b0(this).I(2131624115, pf6.M0(2131747362, null), pf6.a0(null, null, 2131747363, passkey.name));
        I.j = 5000;
        I.k(true);
    }

    public final void a0() {
        Activity parentActivity = getParentActivity();
        int i = this.currentAccount;
        stb stbVar = this.resourceProvider;
        boolean z = true;
        if (this.b.size() + 1 > getMessagesController().l4.F.f()) {
            z = false;
        }
        f0(i, stbVar, parentActivity, z);
    }

    public final void b0(TL_account.Passkey passkey, String str) {
        if (str != null) {
            if (!"CANCELLED".equalsIgnoreCase(str)) {
                if ("EMPTY".equalsIgnoreCase(str)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = pf6.M0(2131747346, null);
                    pd pdVar = alertDialog$Builder.a;
                    pdVar.S = M0;
                    pdVar.U = pf6.M0(2131747347, null);
                    z00.u(null, 2131747545, alertDialog$Builder, null);
                    return;
                }
                b41.b0(this).f0(str, true);
            }
        } else if (passkey != null) {
            zg7.s1(this.currentAccount).u4(0L, "SETUP_PASSKEY");
            Z(passkey);
        }
    }

    public final void c0(TL_account.Passkey passkey, String str, int i) {
        this.b.remove(passkey);
        this.a.g3.O(true);
        TL_account.deletePasskey deletepasskey = new TL_account.deletePasskey();
        deletepasskey.id = str;
        ConnectionsManager.getInstance(this.currentAccount).sendRequestTyped(deletepasskey, new pc((byte) 0), new qo1(this, i, passkey, (byte) 2));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(pf6.M0(2131747365, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new yv5(this, (byte) 17));
        FrameLayout frameLayout = new FrameLayout(context);
        qfc qfcVar = new qfc(this, new h48(this, (byte) 0), new i48(this, (byte) 0), null);
        this.a = qfcVar;
        qfcVar.y1();
        this.a.setSectionsDrawBackground(true);
        qfc qfcVar2 = this.a;
        qfcVar2.g3.r = false;
        frameLayout.addView(qfcVar2, tye.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public final void d0(cec cecVar, View view) {
        if (cecVar.d == -1) {
            p48.a(getParentActivity(), this.currentAccount, new h48(this, (byte) 1));
        } else if (cecVar.H != null) {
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
        k48 k48Var = (k48) viewParent;
        String str = k48Var.w;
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
            cy5 K = cy5.K(this, k48Var);
            K.b(2131232116, pf6.M0(2131751555, null), new v76(this, (TL_account.Passkey) arrayList.get(i2), str, i2, (byte) 17), true);
            K.Z(this.a.Z0(k48Var, false));
            K.c0();
        }
    }

    @Override
    public final mc9 getListViewForSimpleGlass() {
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
