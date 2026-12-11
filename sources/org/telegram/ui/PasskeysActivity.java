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
    public whc a;
    public int addPasskeyRow;
    public final ArrayList b;

    public PasskeysActivity(ArrayList arrayList) {
        super(null);
        this.b = arrayList;
    }

    public static void g0(int i, ewb ewbVar, Context context, boolean z) {
        vy0 h = gp9.h(1, ewbVar, context, false);
        LinearLayout j = gp9.j(context, 1);
        j.setPadding(am.M(16.0f), 0, am.M(16.0f), am.M(8.0f));
        h.N = j;
        ?? imageView = new ImageView(context);
        imageView.f(2131624117, am.M(115.0f), am.M(115.0f), null);
        imageView.d();
        j.addView((View) imageView, b1f.t(115, 115, 17, 0, 0, 0, 9));
        int i2 = jwb.j5;
        TextView b = e9f.b(context, 18.0f, i2, true, ewbVar);
        gp9.q(b, 17, null, 2131747294);
        j.addView(b, b1f.k(32.0f, 0.0f, 32.0f, 6.0f, -1, -2));
        TextView b2 = e9f.b(context, 14.0f, i2, false, ewbVar);
        gp9.q(b2, 17, null, 2131747295);
        j.addView(b2, b1f.k(32.0f, 0.0f, 32.0f, 24.0f, -1, -2));
        s94 s94Var = new s94(1, ewbVar, context);
        s94Var.a(2131232042, jh6.M0(2131747301, null), jh6.M0(2131747302, null));
        j.addView(s94Var, b1f.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        s94 s94Var2 = new s94(1, ewbVar, context);
        s94Var2.a(2131231801, jh6.M0(2131747299, null), jh6.M0(2131747300, null));
        j.addView(s94Var2, b1f.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        s94 s94Var3 = new s94(1, ewbVar, context);
        s94Var3.a(2131231868, jh6.M0(2131747297, null), jh6.M0(2131747298, null));
        j.addView(s94Var3, b1f.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        l61 i3 = gwb.i(24, ewbVar, context, true);
        i3.i(jh6.M0(2131747296, null), false, true);
        i3.setOnClickListener(new cg(i3, context, i, h, (byte) 5));
        if (z) {
            j.addView(i3, b1f.k(0.0f, 16.0f, 0.0f, 8.0f, -1, 48));
        }
        h.F();
        h.show();
    }

    public final void a0(TL_account.Passkey passkey) {
        rhc rhcVar;
        this.b.add(passkey);
        whc whcVar = this.a;
        if (whcVar != null && (rhcVar = whcVar.h3) != null) {
            rhcVar.O(true);
        }
        e41 I = m41.b0(this).I(2131624116, jh6.M0(2131747306, null), jh6.a0(null, null, 2131747307, passkey.name));
        I.j = 5000;
        I.k(true);
    }

    public final void b0() {
        Activity parentActivity = getParentActivity();
        int i = this.currentAccount;
        ewb ewbVar = this.resourceProvider;
        boolean z = true;
        if (this.b.size() + 1 > getMessagesController().n4.H.f()) {
            z = false;
        }
        g0(i, ewbVar, parentActivity, z);
    }

    public final void c0(TL_account.Passkey passkey, String str) {
        if (str != null) {
            if (!"CANCELLED".equalsIgnoreCase(str)) {
                if ("EMPTY".equalsIgnoreCase(str)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = jh6.M0(2131747290, null);
                    ce ceVar = alertDialog$Builder.a;
                    ceVar.S = M0;
                    ceVar.U = jh6.M0(2131747291, null);
                    j10.u(null, 2131747489, alertDialog$Builder, null);
                    return;
                }
                m41.b0(this).f0(str, true);
            }
        } else if (passkey != null) {
            li7.s1(this.currentAccount).w4(0L, "SETUP_PASSKEY");
            a0(passkey);
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(jh6.M0(2131747309, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new px5(this, (byte) 17));
        FrameLayout frameLayout = new FrameLayout(context);
        whc whcVar = new whc(this, new t68(this, (byte) 0), new e68(this, (byte) 1), null);
        this.a = whcVar;
        whcVar.y1();
        this.a.setSectionsDrawBackground(true);
        whc whcVar2 = this.a;
        whcVar2.h3.r = false;
        frameLayout.addView(whcVar2, b1f.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public final void d0(TL_account.Passkey passkey, String str, int i) {
        this.b.remove(passkey);
        this.a.h3.O(true);
        TL_account.deletePasskey deletepasskey = new TL_account.deletePasskey();
        deletepasskey.id = str;
        ConnectionsManager.getInstance(this.currentAccount).sendRequestTyped(deletepasskey, new sc((byte) 0), new ap1(this, i, passkey, (byte) 2));
    }

    public final void e0(ggc ggcVar, View view) {
        if (ggcVar.d == -1) {
            a78.a(getParentActivity(), this.currentAccount, new t68(this, (byte) 1));
        } else if (ggcVar.H != null) {
            f0(view);
        }
    }

    public final void f0(View view) {
        ArrayList arrayList;
        boolean z = view instanceof ImageView;
        ViewParent viewParent = view;
        if (z) {
            viewParent = view.getParent();
        }
        v68 v68Var = (v68) viewParent;
        String str = v68Var.w;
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
            uz5 K = uz5.K(this, v68Var);
            K.b(2131232118, jh6.M0(2131751557, null), new p96(this, (TL_account.Passkey) arrayList.get(i2), str, i2, (byte) 19), true);
            K.Z(this.a.a1(v68Var, false));
            K.c0();
        }
    }

    @Override
    public final ye9 getListViewForSimpleGlass() {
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
