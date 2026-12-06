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
    public mhc a;
    public int addPasskeyRow;
    public final ArrayList b;

    public PasskeysActivity(ArrayList arrayList) {
        super(null);
        this.b = arrayList;
    }

    public static void f0(int i, nvb nvbVar, Context context, boolean z) {
        qy0 h = to9.h(1, nvbVar, context, false);
        LinearLayout j = to9.j(context, 1);
        j.setPadding(ul.M(16.0f), 0, ul.M(16.0f), ul.M(8.0f));
        h.N = j;
        ?? imageView = new ImageView(context);
        imageView.f(2131624117, ul.M(115.0f), ul.M(115.0f), null);
        imageView.d();
        j.addView((View) imageView, n0f.t(115, 115, 17, 0, 0, 0, 9));
        int i2 = svb.j5;
        TextView b = s8f.b(context, 18.0f, i2, true, nvbVar);
        to9.q(b, 17, null, 2131747311);
        j.addView(b, n0f.k(32.0f, 0.0f, 32.0f, 6.0f, -1, -2));
        TextView b2 = s8f.b(context, 14.0f, i2, false, nvbVar);
        to9.q(b2, 17, null, 2131747312);
        j.addView(b2, n0f.k(32.0f, 0.0f, 32.0f, 24.0f, -1, -2));
        p94 p94Var = new p94(1, nvbVar, context);
        p94Var.a(2131232040, fg6.M0(2131747318, null), fg6.M0(2131747319, null));
        j.addView(p94Var, n0f.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        p94 p94Var2 = new p94(1, nvbVar, context);
        p94Var2.a(2131231800, fg6.M0(2131747316, null), fg6.M0(2131747317, null));
        j.addView(p94Var2, n0f.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        p94 p94Var3 = new p94(1, nvbVar, context);
        p94Var3.a(2131231867, fg6.M0(2131747314, null), fg6.M0(2131747315, null));
        j.addView(p94Var3, n0f.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        g61 i3 = pvb.i(24, nvbVar, context, true);
        i3.i(fg6.M0(2131747313, null), false, true);
        i3.setOnClickListener(new xf(i3, context, i, h, (byte) 5));
        if (z) {
            j.addView(i3, n0f.k(0.0f, 16.0f, 0.0f, 8.0f, -1, 48));
        }
        h.F();
        h.show();
    }

    public final void Z(TL_account.Passkey passkey) {
        hhc hhcVar;
        this.b.add(passkey);
        mhc mhcVar = this.a;
        if (mhcVar != null && (hhcVar = mhcVar.h3) != null) {
            hhcVar.O(true);
        }
        z31 I = h41.b0(this).I(2131624116, fg6.M0(2131747323, null), fg6.a0(null, null, 2131747324, passkey.name));
        I.j = 5000;
        I.k(true);
    }

    public final void a0() {
        Activity parentActivity = getParentActivity();
        int i = this.currentAccount;
        nvb nvbVar = this.resourceProvider;
        boolean z = true;
        if (this.b.size() + 1 > getMessagesController().n4.H.f()) {
            z = false;
        }
        f0(i, nvbVar, parentActivity, z);
    }

    public final void b0(TL_account.Passkey passkey, String str) {
        if (str != null) {
            if (!"CANCELLED".equalsIgnoreCase(str)) {
                if ("EMPTY".equalsIgnoreCase(str)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = fg6.M0(2131747307, null);
                    wd wdVar = alertDialog$Builder.a;
                    wdVar.S = M0;
                    wdVar.U = fg6.M0(2131747308, null);
                    f10.u(null, 2131747506, alertDialog$Builder, null);
                    return;
                }
                h41.b0(this).f0(str, true);
            }
        } else if (passkey != null) {
            qh7.s1(this.currentAccount).w4(0L, "SETUP_PASSKEY");
            Z(passkey);
        }
    }

    public final void c0(TL_account.Passkey passkey, String str, int i) {
        this.b.remove(passkey);
        this.a.h3.O(true);
        TL_account.deletePasskey deletepasskey = new TL_account.deletePasskey();
        deletepasskey.id = str;
        ConnectionsManager.getInstance(this.currentAccount).sendRequestTyped(deletepasskey, new sc((byte) 0), new yo1(this, i, passkey, (byte) 2));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(fg6.M0(2131747326, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new mw5(this, (byte) 17));
        FrameLayout frameLayout = new FrameLayout(context);
        mhc mhcVar = new mhc(this, new y58(this, (byte) 0), new z58(this, (byte) 0), null);
        this.a = mhcVar;
        mhcVar.y1();
        this.a.setSectionsDrawBackground(true);
        mhc mhcVar2 = this.a;
        mhcVar2.h3.r = false;
        frameLayout.addView(mhcVar2, n0f.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public final void d0(yfc yfcVar, View view) {
        if (yfcVar.d == -1) {
            g68.a(getParentActivity(), this.currentAccount, new y58(this, (byte) 1));
        } else if (yfcVar.H != null) {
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
        b68 b68Var = (b68) viewParent;
        String str = b68Var.w;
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
            sy5 K = sy5.K(this, b68Var);
            K.b(2131232116, fg6.M0(2131751556, null), new l86(this, (TL_account.Passkey) arrayList.get(i2), str, i2, (byte) 18), true);
            K.Z(this.a.a1(b68Var, false));
            K.c0();
        }
    }

    @Override
    public final ce9 getListViewForSimpleGlass() {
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
