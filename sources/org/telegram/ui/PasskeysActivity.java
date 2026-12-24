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
    public pmc a;
    public int addPasskeyRow;
    public final ArrayList b;

    public PasskeysActivity(ArrayList arrayList) {
        super(null);
        this.b = arrayList;
    }

    public static void f0(int i, k0c k0cVar, Context context, boolean z) {
        ry0 g = nu9.g(1, k0cVar, context, false);
        LinearLayout i2 = nu9.i(context, 1);
        i2.setPadding(bm.M(16.0f), 0, bm.M(16.0f), bm.M(8.0f));
        g.N = i2;
        ?? imageView = new ImageView(context);
        imageView.f(2131624118, bm.M(115.0f), bm.M(115.0f), null);
        imageView.d();
        i2.addView((View) imageView, o6f.t(115, 115, 17, 0, 0, 0, 9));
        int i3 = p0c.d5;
        TextView b = tef.b(context, 18.0f, i3, true, k0cVar);
        nu9.q(b, 17, null, 2131747229);
        i2.addView(b, o6f.k(32.0f, 0.0f, 32.0f, 6.0f, -1, -2));
        TextView b2 = tef.b(context, 14.0f, i3, false, k0cVar);
        nu9.q(b2, 17, null, 2131747230);
        i2.addView(b2, o6f.k(32.0f, 0.0f, 32.0f, 24.0f, -1, -2));
        ga4 ga4Var = new ga4(1, k0cVar, context);
        ga4Var.a(2131232046, wi6.M0(2131747236, null), wi6.M0(2131747237, null));
        i2.addView(ga4Var, o6f.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        ga4 ga4Var2 = new ga4(1, k0cVar, context);
        ga4Var2.a(2131231805, wi6.M0(2131747234, null), wi6.M0(2131747235, null));
        i2.addView(ga4Var2, o6f.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        ga4 ga4Var3 = new ga4(1, k0cVar, context);
        ga4Var3.a(2131231872, wi6.M0(2131747232, null), wi6.M0(2131747233, null));
        i2.addView(ga4Var3, o6f.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        l61 i4 = m0c.i(24, k0cVar, context, true);
        i4.i(wi6.M0(2131747231, null), false, true);
        i4.setOnClickListener(new dg(i4, context, i, g, (byte) 5));
        if (z) {
            i2.addView(i4, o6f.k(0.0f, 16.0f, 0.0f, 8.0f, -1, 48));
        }
        g.F();
        g.show();
    }

    public final void Z(TL_account.Passkey passkey) {
        jmc jmcVar;
        this.b.add(passkey);
        pmc pmcVar = this.a;
        if (pmcVar != null && (jmcVar = pmcVar.g3) != null) {
            jmcVar.O(true);
        }
        b41 I = j41.b0(this).I(2131624117, wi6.M0(2131747241, null), wi6.a0(null, null, 2131747242, passkey.name));
        I.j = 5000;
        I.k(true);
    }

    public final void a0() {
        Activity parentActivity = getParentActivity();
        int i = this.currentAccount;
        k0c k0cVar = this.resourceProvider;
        boolean z = true;
        if (this.b.size() + 1 > getMessagesController().n4.M.f()) {
            z = false;
        }
        f0(i, k0cVar, parentActivity, z);
    }

    public final void b0(TL_account.Passkey passkey, String str) {
        if (str != null) {
            if (!"CANCELLED".equalsIgnoreCase(str)) {
                if ("EMPTY".equalsIgnoreCase(str)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = wi6.M0(2131747225, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    deVar.U = wi6.M0(2131747226, null);
                    o40.v(null, 2131747424, alertDialog$Builder, null);
                    return;
                }
                j41.b0(this).f0(str, true);
            }
        } else if (passkey != null) {
            pk7.u1(this.currentAccount).y4(0L, "SETUP_PASSKEY");
            Z(passkey);
        }
    }

    public final void c0(TL_account.Passkey passkey, String str, int i) {
        this.b.remove(passkey);
        this.a.g3.O(true);
        TLMethod_account_deletePasskey tLMethod_account_deletePasskey = new TLMethod_account_deletePasskey();
        tLMethod_account_deletePasskey.id = str;
        ConnectionsManager.getInstance(this.currentAccount).sendRequestTyped(tLMethod_account_deletePasskey, new tc((byte) 0), new vo1(this, i, passkey, (byte) 2));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231248);
        this.simpleActionBar.setTitle(wi6.M0(2131747244, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new bz5(this, (byte) 18));
        FrameLayout frameLayout = new FrameLayout(context);
        pmc pmcVar = new pmc(this, new q98(this, (byte) 0), new e78(this, (byte) 3), null);
        this.a = pmcVar;
        pmcVar.z1();
        this.a.setSectionsDrawBackground(true);
        pmc pmcVar2 = this.a;
        pmcVar2.g3.r = false;
        frameLayout.addView(pmcVar2, o6f.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public final void d0(ykc ykcVar, View view) {
        if (ykcVar.d == -1) {
            x98.a(getParentActivity(), this.currentAccount, new q98(this, (byte) 1));
        } else if (ykcVar.H != null) {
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
        s98 s98Var = (s98) viewParent;
        String str = s98Var.w;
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
            g16 K = g16.K(this, s98Var);
            K.b(2131232122, wi6.M0(2131751554, null), new cb6(this, (TL_account.Passkey) arrayList.get(i2), str, i2, (byte) 17), true);
            K.Z(this.a.c1(s98Var, false));
            K.c0();
        }
    }

    @Override
    public final bi9 getListViewForSimpleGlass() {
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
