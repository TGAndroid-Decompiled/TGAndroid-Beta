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
    public fhc a;
    public int addPasskeyRow;
    public final ArrayList b;

    public PasskeysActivity(ArrayList arrayList) {
        super(null);
        this.b = arrayList;
    }

    public static void f0(int i, hvb hvbVar, Context context, boolean z) {
        ly0 h = io9.h(1, hvbVar, context, false);
        LinearLayout i2 = io9.i(context, 1);
        i2.setPadding(pl.M(16.0f), 0, pl.M(16.0f), pl.M(8.0f));
        h.N = i2;
        ?? imageView = new ImageView(context);
        imageView.f(2131624116, pl.M(115.0f), pl.M(115.0f), null);
        imageView.d();
        i2.addView((View) imageView, j0f.t(115, 115, 17, 0, 0, 0, 9));
        int i3 = lvb.j5;
        TextView b = n8f.b(context, 18.0f, i3, true, hvbVar);
        io9.p(b, 17, null, 2131747310);
        i2.addView(b, j0f.k(32.0f, 0.0f, 32.0f, 6.0f, -1, -2));
        TextView b2 = n8f.b(context, 14.0f, i3, false, hvbVar);
        io9.p(b2, 17, null, 2131747311);
        i2.addView(b2, j0f.k(32.0f, 0.0f, 32.0f, 24.0f, -1, -2));
        l94 l94Var = new l94(1, hvbVar, context);
        l94Var.a(2131232040, ag6.M0(2131747317, null), ag6.M0(2131747318, null));
        i2.addView(l94Var, j0f.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        l94 l94Var2 = new l94(1, hvbVar, context);
        l94Var2.a(2131231800, ag6.M0(2131747315, null), ag6.M0(2131747316, null));
        i2.addView(l94Var2, j0f.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        l94 l94Var3 = new l94(1, hvbVar, context);
        l94Var3.a(2131231867, ag6.M0(2131747313, null), ag6.M0(2131747314, null));
        i2.addView(l94Var3, j0f.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        b61 i4 = wub.i(24, hvbVar, context, true);
        i4.i(ag6.M0(2131747312, null), false, true);
        i4.setOnClickListener(new rf(i4, context, i, h, (byte) 5));
        if (z) {
            i2.addView(i4, j0f.k(0.0f, 16.0f, 0.0f, 8.0f, -1, 48));
        }
        h.F();
        h.show();
    }

    public final void Z(TL_account.Passkey passkey) {
        ahc ahcVar;
        this.b.add(passkey);
        fhc fhcVar = this.a;
        if (fhcVar != null && (ahcVar = fhcVar.g3) != null) {
            ahcVar.O(true);
        }
        u31 I = c41.b0(this).I(2131624115, ag6.M0(2131747322, null), ag6.a0(null, null, 2131747323, passkey.name));
        I.j = 5000;
        I.k(true);
    }

    public final void a0() {
        Activity parentActivity = getParentActivity();
        int i = this.currentAccount;
        hvb hvbVar = this.resourceProvider;
        boolean z = true;
        if (this.b.size() + 1 > getMessagesController().n4.H.f()) {
            z = false;
        }
        f0(i, hvbVar, parentActivity, z);
    }

    public final void b0(TL_account.Passkey passkey, String str) {
        if (str != null) {
            if (!"CANCELLED".equalsIgnoreCase(str)) {
                if ("EMPTY".equalsIgnoreCase(str)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = ag6.M0(2131747306, null);
                    qd qdVar = alertDialog$Builder.a;
                    qdVar.S = M0;
                    qdVar.U = ag6.M0(2131747307, null);
                    a10.u(null, 2131747505, alertDialog$Builder, null);
                    return;
                }
                c41.b0(this).f0(str, true);
            }
        } else if (passkey != null) {
            kh7.s1(this.currentAccount).w4(0L, "SETUP_PASSKEY");
            Z(passkey);
        }
    }

    public final void c0(TL_account.Passkey passkey, String str, int i) {
        this.b.remove(passkey);
        this.a.g3.O(true);
        TL_account.deletePasskey deletepasskey = new TL_account.deletePasskey();
        deletepasskey.id = str;
        ConnectionsManager.getInstance(this.currentAccount).sendRequestTyped(deletepasskey, new qc((byte) 0), new so1(this, i, passkey, (byte) 2));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(ag6.M0(2131747325, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new hw5(this, (byte) 17));
        FrameLayout frameLayout = new FrameLayout(context);
        fhc fhcVar = new fhc(this, new q58(this, (byte) 0), new r58(this, (byte) 0), null);
        this.a = fhcVar;
        fhcVar.x1();
        this.a.setSectionsDrawBackground(true);
        fhc fhcVar2 = this.a;
        fhcVar2.g3.r = false;
        frameLayout.addView(fhcVar2, j0f.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public final void d0(rfc rfcVar, View view) {
        if (rfcVar.d == -1) {
            z58.a(getParentActivity(), this.currentAccount, new q58(this, (byte) 1));
        } else if (rfcVar.H != null) {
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
        u58 u58Var = (u58) viewParent;
        String str = u58Var.w;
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
            ny5 K = ny5.K(this, u58Var);
            K.b(2131232116, ag6.M0(2131751555, null), new g86(this, (TL_account.Passkey) arrayList.get(i2), str, i2, (byte) 17), true);
            K.Z(this.a.Z0(u58Var, false));
            K.c0();
        }
    }

    @Override
    public final td9 getListViewForSimpleGlass() {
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
