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
import org.telegram.tlgen.TLMethod_account_deletePasskey;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public class PasskeysActivity extends org.telegram.ui.ActionBar.e {
    public ptc a;
    public int addPasskeyRow;
    public final ArrayList b;

    public PasskeysActivity(ArrayList arrayList) {
        super(null);
        this.b = arrayList;
    }

    public static void m0(int i, z6c z6cVar, Context context, boolean z) {
        h01 h = hd9.h(1, z6cVar, context, false);
        LinearLayout j = hd9.j(context, 1);
        j.setPadding(cn.M(16.0f), 0, cn.M(16.0f), cn.M(8.0f));
        h.Q = j;
        ?? imageView = new ImageView(context);
        imageView.f(2131624134, cn.M(115.0f), cn.M(115.0f), null);
        imageView.d();
        j.addView((View) imageView, eff.t(115, 115, 17, 0, 0, 0, 9));
        int i2 = d7c.d5;
        TextView b = eof.b(context, 18.0f, i2, true, z6cVar);
        hd9.p(b, 17, null, 2131747201);
        j.addView(b, eff.k(32.0f, 0.0f, 32.0f, 6.0f, -1, -2));
        TextView b2 = eof.b(context, 14.0f, i2, false, z6cVar);
        hd9.p(b2, 17, null, 2131747202);
        j.addView(b2, eff.k(32.0f, 0.0f, 32.0f, 24.0f, -1, -2));
        re4 re4Var = new re4(1, z6cVar, context);
        re4Var.a(2131232047, uo6.M0(2131747208, null), uo6.M0(2131747209, null));
        j.addView(re4Var, eff.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        re4 re4Var2 = new re4(1, z6cVar, context);
        re4Var2.a(2131231806, uo6.M0(2131747206, null), uo6.M0(2131747207, null));
        j.addView(re4Var2, eff.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        re4 re4Var3 = new re4(1, z6cVar, context);
        re4Var3.a(2131231873, uo6.M0(2131747204, null), uo6.M0(2131747205, null));
        j.addView(re4Var3, eff.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        d81 g = bxb.g(24, z6cVar, context, true);
        g.i(uo6.M0(2131747203, null), false, true);
        g.setOnClickListener(new eh(g, context, i, h, (byte) 5));
        if (z) {
            j.addView(g, eff.k(0.0f, 16.0f, 0.0f, 8.0f, -1, 48));
        }
        h.E();
        h.show();
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(uo6.M0(2131747216, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new y46(this, (byte) 17));
        FrameLayout frameLayout = new FrameLayout(context);
        ptc ptcVar = new ptc(this, new df8(this, (byte) 0), new dc8(this, (byte) 4), null);
        this.a = ptcVar;
        ptcVar.z1();
        this.a.setSectionsDrawBackground(true);
        ptc ptcVar2 = this.a;
        ptcVar2.j3.r = false;
        frameLayout.addView(ptcVar2, eff.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public final void g0(TL_account.Passkey passkey) {
        jtc jtcVar;
        this.b.add(passkey);
        ptc ptcVar = this.a;
        if (ptcVar != null && (jtcVar = ptcVar.j3) != null) {
            jtcVar.O(true);
        }
        u51 I = b61.b0(this).I(2131624133, uo6.M0(2131747213, null), uo6.a0(null, null, 2131747214, passkey.name));
        I.j = 5000;
        I.k(true);
    }

    @Override
    public final un9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0() {
        Activity parentActivity = getParentActivity();
        int i = this.currentAccount;
        z6c z6cVar = this.resourceProvider;
        boolean z = true;
        if (this.b.size() + 1 > getMessagesController().r4.M.f()) {
            z = false;
        }
        m0(i, z6cVar, parentActivity, z);
    }

    public final void i0(TL_account.Passkey passkey, String str) {
        if (str != null) {
            if (!"CANCELLED".equalsIgnoreCase(str)) {
                if ("EMPTY".equalsIgnoreCase(str)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = uo6.M0(2131747197, null);
                    ef efVar = alertDialog$Builder.a;
                    efVar.V = M0;
                    efVar.X = uo6.M0(2131747198, null);
                    y50.v(null, 2131747396, alertDialog$Builder, null);
                    return;
                }
                b61.b0(this).f0(str, true);
            }
        } else if (passkey != null) {
            cq7.w1(this.currentAccount).B4(0L, "SETUP_PASSKEY");
            g0(passkey);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(TL_account.Passkey passkey, String str, int i) {
        this.b.remove(passkey);
        this.a.j3.O(true);
        TLMethod_account_deletePasskey tLMethod_account_deletePasskey = new TLMethod_account_deletePasskey();
        tLMethod_account_deletePasskey.id = str;
        ConnectionsManager.getInstance(this.currentAccount).sendRequestTyped(tLMethod_account_deletePasskey, new oc((byte) 0), new lq1(this, i, passkey, (byte) 2));
    }

    public final void k0(yrc yrcVar, View view) {
        if (yrcVar.d == -1) {
            kf8.a(getParentActivity(), this.currentAccount, new df8(this, (byte) 1));
        } else if (yrcVar.H != null) {
            l0(view);
        }
    }

    public final void l0(View view) {
        ArrayList arrayList;
        boolean z = view instanceof ImageView;
        ViewParent viewParent = view;
        if (z) {
            viewParent = view.getParent();
        }
        ff8 ff8Var = (ff8) viewParent;
        String str = ff8Var.w;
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
            d76 K = d76.K(this, ff8Var);
            K.b(2131232123, uo6.M0(2131751521, null), new bh6(this, (TL_account.Passkey) arrayList.get(i2), str, i2, (byte) 17), true);
            K.Z(this.a.c1(ff8Var, false));
            K.c0();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
