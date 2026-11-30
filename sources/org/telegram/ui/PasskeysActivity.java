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
    public odc a;
    public int addPasskeyRow;
    public final ArrayList b;

    public PasskeysActivity(ArrayList arrayList) {
        super(null);
        this.b = arrayList;
    }

    public static void e0(int i, trb trbVar, Context context, boolean z) {
        nx0 h = jl9.h(1, trbVar, context, false);
        LinearLayout i2 = jl9.i(context, 1);
        i2.setPadding(hl.M(16.0f), 0, hl.M(16.0f), hl.M(8.0f));
        h.O = i2;
        ?? imageView = new ImageView(context);
        imageView.f(2131624116, hl.M(115.0f), hl.M(115.0f), null);
        imageView.d();
        i2.addView((View) imageView, rwe.t(115, 115, 17, 0, 0, 0, 9));
        int i3 = xrb.j5;
        TextView b = r4f.b(context, 18.0f, i3, true, trbVar);
        jl9.p(b, 17, null, 2131747355);
        i2.addView(b, rwe.k(32.0f, 0.0f, 32.0f, 6.0f, -1, -2));
        TextView b2 = r4f.b(context, 14.0f, i3, false, trbVar);
        jl9.p(b2, 17, null, 2131747356);
        i2.addView(b2, rwe.k(32.0f, 0.0f, 32.0f, 24.0f, -1, -2));
        v74 v74Var = new v74(1, trbVar, context);
        v74Var.a(2131232040, xd6.M0(2131747362, null), xd6.M0(2131747363, null));
        i2.addView(v74Var, rwe.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        v74 v74Var2 = new v74(1, trbVar, context);
        v74Var2.a(2131231800, xd6.M0(2131747360, null), xd6.M0(2131747361, null));
        i2.addView(v74Var2, rwe.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        v74 v74Var3 = new v74(1, trbVar, context);
        v74Var3.a(2131231867, xd6.M0(2131747358, null), xd6.M0(2131747359, null));
        i2.addView(v74Var3, rwe.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        d51 i4 = irb.i(24, trbVar, context, true);
        i4.i(xd6.M0(2131747357, null), false, true);
        i4.setOnClickListener(new jf(i4, context, i, h, (byte) 5));
        if (z) {
            i2.addView(i4, rwe.k(0.0f, 16.0f, 0.0f, 8.0f, -1, 48));
        }
        h.J();
        h.show();
    }

    public final void Y(TL_account.Passkey passkey) {
        jdc jdcVar;
        this.b.add(passkey);
        odc odcVar = this.a;
        if (odcVar != null && (jdcVar = odcVar.g3) != null) {
            jdcVar.O(true);
        }
        w21 I = e31.b0(this).I(2131624115, xd6.M0(2131747367, null), xd6.a0(null, null, 2131747368, passkey.name));
        I.j = 5000;
        I.k(true);
    }

    public final void Z() {
        Activity parentActivity = getParentActivity();
        int i = this.currentAccount;
        trb trbVar = this.resourceProvider;
        boolean z = true;
        if (this.b.size() + 1 > getMessagesController().l4.F.f()) {
            z = false;
        }
        e0(i, trbVar, parentActivity, z);
    }

    public final void a0(TL_account.Passkey passkey, String str) {
        if (str != null) {
            if (!"CANCELLED".equalsIgnoreCase(str)) {
                if ("EMPTY".equalsIgnoreCase(str)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = xd6.M0(2131747351, null);
                    id idVar = alertDialog$Builder.a;
                    idVar.S = M0;
                    idVar.U = xd6.M0(2131747352, null);
                    b00.u(null, 2131747550, alertDialog$Builder, null);
                    return;
                }
                e31.b0(this).f0(str, true);
            }
        } else if (passkey != null) {
            ef7.s1(this.currentAccount).v4(0L, "SETUP_PASSKEY");
            Y(passkey);
        }
    }

    public final void b0(TL_account.Passkey passkey, String str, int i) {
        this.b.remove(passkey);
        this.a.g3.O(true);
        TL_account.deletePasskey deletepasskey = new TL_account.deletePasskey();
        deletepasskey.id = str;
        ConnectionsManager.getInstance(this.currentAccount).sendRequestTyped(deletepasskey, new ic((byte) 0), new rn1(this, i, passkey, (byte) 2));
    }

    public final void c0(acc accVar, View view) {
        if (accVar.d == -1) {
            v28.a(getParentActivity(), this.currentAccount, new n28(this, (byte) 1));
        } else if (accVar.H != null) {
            d0(view);
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(xd6.M0(2131747370, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new co5(this, (byte) 18));
        FrameLayout frameLayout = new FrameLayout(context);
        odc odcVar = new odc(this, new n28(this, (byte) 0), new o28(this, (byte) 0), null);
        this.a = odcVar;
        odcVar.u1();
        this.a.setSectionsDrawBackground(true);
        odc odcVar2 = this.a;
        odcVar2.g3.r = false;
        frameLayout.addView(odcVar2, rwe.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public final void d0(View view) {
        ArrayList arrayList;
        boolean z = view instanceof ImageView;
        ViewParent viewParent = view;
        if (z) {
            viewParent = view.getParent();
        }
        q28 q28Var = (q28) viewParent;
        String str = q28Var.w;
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
            jw5 K = jw5.K(this, q28Var);
            K.b(2131232116, xd6.M0(2131751555, null), new d66(this, (TL_account.Passkey) arrayList.get(i2), str, i2, (byte) 16), true);
            K.Z(this.a.Y0(q28Var, false));
            K.c0();
        }
    }

    @Override
    public final ra9 getListViewForSimpleGlass() {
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
