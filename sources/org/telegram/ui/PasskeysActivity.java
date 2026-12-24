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
    public yuc a;
    public int addPasskeyRow;
    public final ArrayList b;

    public PasskeysActivity(ArrayList arrayList) {
        super(null);
        this.b = arrayList;
    }

    public static void m0(int i, h8c h8cVar, Context context, boolean z) {
        i01 h = dg9.h(1, h8cVar, context, false);
        LinearLayout j = dg9.j(context, 1);
        j.setPadding(cn.M(16.0f), 0, cn.M(16.0f), cn.M(8.0f));
        h.Q = j;
        ?? imageView = new ImageView(context);
        imageView.f(2131624134, cn.M(115.0f), cn.M(115.0f), null);
        imageView.d();
        j.addView((View) imageView, mgf.t(115, 115, 17, 0, 0, 0, 9));
        int i2 = l8c.d5;
        TextView b = lpf.b(context, 18.0f, i2, true, h8cVar);
        dg9.q(b, 17, null, 2131747198);
        j.addView(b, mgf.k(32.0f, 0.0f, 32.0f, 6.0f, -1, -2));
        TextView b2 = lpf.b(context, 14.0f, i2, false, h8cVar);
        dg9.q(b2, 17, null, 2131747199);
        j.addView(b2, mgf.k(32.0f, 0.0f, 32.0f, 24.0f, -1, -2));
        te4 te4Var = new te4(1, h8cVar, context);
        te4Var.a(2131232047, xo6.M0(2131747205, null), xo6.M0(2131747206, null));
        j.addView(te4Var, mgf.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        te4 te4Var2 = new te4(1, h8cVar, context);
        te4Var2.a(2131231806, xo6.M0(2131747203, null), xo6.M0(2131747204, null));
        j.addView(te4Var2, mgf.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        te4 te4Var3 = new te4(1, h8cVar, context);
        te4Var3.a(2131231873, xo6.M0(2131747201, null), xo6.M0(2131747202, null));
        j.addView(te4Var3, mgf.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        f81 g = xyb.g(24, h8cVar, context, true);
        g.i(xo6.M0(2131747200, null), false, true);
        g.setOnClickListener(new eh(g, context, i, h, (byte) 5));
        if (z) {
            j.addView(g, mgf.k(0.0f, 16.0f, 0.0f, 8.0f, -1, 48));
        }
        h.E();
        h.show();
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(xo6.M0(2131747213, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new b56(this, (byte) 18));
        FrameLayout frameLayout = new FrameLayout(context);
        yuc yucVar = new yuc(this, new dg8(this, (byte) 0), new xc8(this, (byte) 5), null);
        this.a = yucVar;
        yucVar.z1();
        this.a.setSectionsDrawBackground(true);
        yuc yucVar2 = this.a;
        yucVar2.j3.r = false;
        frameLayout.addView(yucVar2, mgf.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public final void g0(TL_account.Passkey passkey) {
        suc sucVar;
        this.b.add(passkey);
        yuc yucVar = this.a;
        if (yucVar != null && (sucVar = yucVar.j3) != null) {
            sucVar.O(true);
        }
        w51 I = d61.b0(this).I(2131624133, xo6.M0(2131747210, null), xo6.a0(null, null, 2131747211, passkey.name));
        I.j = 5000;
        I.k(true);
    }

    @Override
    public final uo9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0() {
        Activity parentActivity = getParentActivity();
        int i = this.currentAccount;
        h8c h8cVar = this.resourceProvider;
        boolean z = true;
        if (this.b.size() + 1 > getMessagesController().r4.M.f()) {
            z = false;
        }
        m0(i, h8cVar, parentActivity, z);
    }

    public final void i0(TL_account.Passkey passkey, String str) {
        if (str != null) {
            if (!"CANCELLED".equalsIgnoreCase(str)) {
                if ("EMPTY".equalsIgnoreCase(str)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = xo6.M0(2131747194, null);
                    ef efVar = alertDialog$Builder.a;
                    efVar.V = M0;
                    efVar.X = xo6.M0(2131747195, null);
                    y50.v(null, 2131747393, alertDialog$Builder, null);
                    return;
                }
                d61.b0(this).f0(str, true);
            }
        } else if (passkey != null) {
            pq7.v1(this.currentAccount).A4(0L, "SETUP_PASSKEY");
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
        ConnectionsManager.getInstance(this.currentAccount).sendRequestTyped(tLMethod_account_deletePasskey, new oc((byte) 0), new nq1(this, i, passkey, (byte) 2));
    }

    public final void k0(htc htcVar, View view) {
        if (htcVar.d == -1) {
            kg8.a(getParentActivity(), this.currentAccount, new dg8(this, (byte) 1));
        } else if (htcVar.H != null) {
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
        fg8 fg8Var = (fg8) viewParent;
        String str = fg8Var.w;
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
            g76 K = g76.K(this, fg8Var);
            K.b(2131232123, xo6.M0(2131751521, null), new dh6(this, (TL_account.Passkey) arrayList.get(i2), str, i2, (byte) 17), true);
            K.Z(this.a.c1(fg8Var, false));
            K.c0();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
