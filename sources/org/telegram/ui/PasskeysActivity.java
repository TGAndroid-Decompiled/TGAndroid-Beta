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
        ly0 g = ep9.g(1, stbVar, context, false);
        LinearLayout i2 = ep9.i(context, 1);
        i2.setPadding(pl.M(16.0f), 0, pl.M(16.0f), pl.M(8.0f));
        g.N = i2;
        ?? imageView = new ImageView(context);
        imageView.f(2131624116, pl.M(115.0f), pl.M(115.0f), null);
        imageView.d();
        i2.addView((View) imageView, sye.t(115, 115, 17, 0, 0, 0, 9));
        int i3 = wtb.j5;
        TextView b = t6f.b(context, 18.0f, i3, true, stbVar);
        ep9.p(b, 17, null, 2131747350);
        i2.addView(b, sye.k(32.0f, 0.0f, 32.0f, 6.0f, -1, -2));
        TextView b2 = t6f.b(context, 14.0f, i3, false, stbVar);
        ep9.p(b2, 17, null, 2131747351);
        i2.addView(b2, sye.k(32.0f, 0.0f, 32.0f, 24.0f, -1, -2));
        m94 m94Var = new m94(1, stbVar, context);
        m94Var.a(2131232040, qf6.M0(2131747357, null), qf6.M0(2131747358, null));
        i2.addView(m94Var, sye.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        m94 m94Var2 = new m94(1, stbVar, context);
        m94Var2.a(2131231800, qf6.M0(2131747355, null), qf6.M0(2131747356, null));
        i2.addView(m94Var2, sye.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        m94 m94Var3 = new m94(1, stbVar, context);
        m94Var3.a(2131231867, qf6.M0(2131747353, null), qf6.M0(2131747354, null));
        i2.addView(m94Var3, sye.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        b61 i4 = zzb.i(24, stbVar, context, true);
        i4.i(qf6.M0(2131747352, null), false, true);
        i4.setOnClickListener(new rf(i4, context, i, g, (byte) 5));
        if (z) {
            i2.addView(i4, sye.k(0.0f, 16.0f, 0.0f, 8.0f, -1, 48));
        }
        g.F();
        g.show();
    }

    public final void Z(TL_account.Passkey passkey) {
        lfc lfcVar;
        this.b.add(passkey);
        qfc qfcVar = this.a;
        if (qfcVar != null && (lfcVar = qfcVar.g3) != null) {
            lfcVar.O(true);
        }
        u31 I = c41.b0(this).I(2131624115, qf6.M0(2131747362, null), qf6.a0(null, null, 2131747363, passkey.name));
        I.j = 5000;
        I.k(true);
    }

    public final void a0() {
        Activity parentActivity = getParentActivity();
        int i = this.currentAccount;
        stb stbVar = this.resourceProvider;
        boolean z = true;
        if (this.b.size() + 1 > getMessagesController().n4.G.f()) {
            z = false;
        }
        f0(i, stbVar, parentActivity, z);
    }

    public final void b0(TL_account.Passkey passkey, String str) {
        if (str != null) {
            if (!"CANCELLED".equalsIgnoreCase(str)) {
                if ("EMPTY".equalsIgnoreCase(str)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = qf6.M0(2131747346, null);
                    qd qdVar = alertDialog$Builder.a;
                    qdVar.S = M0;
                    qdVar.U = qf6.M0(2131747347, null);
                    a10.u(null, 2131747545, alertDialog$Builder, null);
                    return;
                }
                c41.b0(this).f0(str, true);
            }
        } else if (passkey != null) {
            ah7.s1(this.currentAccount).w4(0L, "SETUP_PASSKEY");
            Z(passkey);
        }
    }

    public final void c0(TL_account.Passkey passkey, String str, int i) {
        this.b.remove(passkey);
        this.a.g3.O(true);
        TL_account.deletePasskey deletepasskey = new TL_account.deletePasskey();
        deletepasskey.id = str;
        ConnectionsManager.getInstance(this.currentAccount).sendRequestTyped(deletepasskey, new qc((byte) 0), new oo1(this, i, passkey, (byte) 2));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(qf6.M0(2131747365, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new zv5(this, (byte) 17));
        FrameLayout frameLayout = new FrameLayout(context);
        qfc qfcVar = new qfc(this, new h48(this, (byte) 0), new i48(this, (byte) 0), null);
        this.a = qfcVar;
        qfcVar.y1();
        this.a.setSectionsDrawBackground(true);
        qfc qfcVar2 = this.a;
        qfcVar2.g3.r = false;
        frameLayout.addView(qfcVar2, sye.c(-1.0f, -1));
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
            dy5 K = dy5.K(this, k48Var);
            K.b(2131232116, qf6.M0(2131751555, null), new w76(this, (TL_account.Passkey) arrayList.get(i2), str, i2, (byte) 17), true);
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
