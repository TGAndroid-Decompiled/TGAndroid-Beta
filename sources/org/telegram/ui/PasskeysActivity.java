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
    public akc a;
    public int addPasskeyRow;
    public final ArrayList b;

    public PasskeysActivity(ArrayList arrayList) {
        super(null);
        this.b = arrayList;
    }

    public static void g0(int i, cyb cybVar, Context context, boolean z) {
        vy0 g = ss9.g(1, cybVar, context, false);
        LinearLayout i2 = ss9.i(context, 1);
        i2.setPadding(bm.M(16.0f), 0, bm.M(16.0f), bm.M(8.0f));
        g.N = i2;
        ?? imageView = new ImageView(context);
        imageView.f(2131624117, bm.M(115.0f), bm.M(115.0f), null);
        imageView.d();
        i2.addView((View) imageView, l3f.t(115, 115, 17, 0, 0, 0, 9));
        int i3 = gyb.d5;
        TextView b = obf.b(context, 18.0f, i3, true, cybVar);
        ss9.p(b, 17, null, 2131747278);
        i2.addView(b, l3f.k(32.0f, 0.0f, 32.0f, 6.0f, -1, -2));
        TextView b2 = obf.b(context, 14.0f, i3, false, cybVar);
        ss9.p(b2, 17, null, 2131747279);
        i2.addView(b2, l3f.k(32.0f, 0.0f, 32.0f, 24.0f, -1, -2));
        ja4 ja4Var = new ja4(1, cybVar, context);
        ja4Var.a(2131232042, ki6.M0(2131747285, null), ki6.M0(2131747286, null));
        i2.addView(ja4Var, l3f.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        ja4 ja4Var2 = new ja4(1, cybVar, context);
        ja4Var2.a(2131231801, ki6.M0(2131747283, null), ki6.M0(2131747284, null));
        i2.addView(ja4Var2, l3f.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        ja4 ja4Var3 = new ja4(1, cybVar, context);
        ja4Var3.a(2131231868, ki6.M0(2131747281, null), ki6.M0(2131747282, null));
        i2.addView(ja4Var3, l3f.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        o61 i4 = n4c.i(24, cybVar, context, true);
        i4.i(ki6.M0(2131747280, null), false, true);
        i4.setOnClickListener(new dg(i4, context, i, g, (byte) 5));
        if (z) {
            i2.addView(i4, l3f.k(0.0f, 16.0f, 0.0f, 8.0f, -1, 48));
        }
        g.G();
        g.show();
    }

    public final void a0(TL_account.Passkey passkey) {
        vjc vjcVar;
        this.b.add(passkey);
        akc akcVar = this.a;
        if (akcVar != null && (vjcVar = akcVar.h3) != null) {
            vjcVar.O(true);
        }
        e41 I = m41.b0(this).I(2131624116, ki6.M0(2131747290, null), ki6.a0(null, null, 2131747291, passkey.name));
        I.j = 5000;
        I.k(true);
    }

    public final void b0() {
        Activity parentActivity = getParentActivity();
        int i = this.currentAccount;
        cyb cybVar = this.resourceProvider;
        boolean z = true;
        if (this.b.size() + 1 > getMessagesController().n4.H.f()) {
            z = false;
        }
        g0(i, cybVar, parentActivity, z);
    }

    public final void c0(TL_account.Passkey passkey, String str) {
        if (str != null) {
            if (!"CANCELLED".equalsIgnoreCase(str)) {
                if ("EMPTY".equalsIgnoreCase(str)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = ki6.M0(2131747274, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    deVar.U = ki6.M0(2131747275, null);
                    o40.v(null, 2131747473, alertDialog$Builder, null);
                    return;
                }
                m41.b0(this).f0(str, true);
            }
        } else if (passkey != null) {
            oj7.s1(this.currentAccount).w4(0L, "SETUP_PASSKEY");
            a0(passkey);
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(ki6.M0(2131747293, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new qy5(this, (byte) 17));
        FrameLayout frameLayout = new FrameLayout(context);
        akc akcVar = new akc(this, new z78(this, (byte) 0), new a88(this, (byte) 0), null);
        this.a = akcVar;
        akcVar.y1();
        this.a.setSectionsDrawBackground(true);
        akc akcVar2 = this.a;
        akcVar2.h3.r = false;
        frameLayout.addView(akcVar2, l3f.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public final void d0(TL_account.Passkey passkey, String str, int i) {
        this.b.remove(passkey);
        this.a.h3.O(true);
        TL_account.deletePasskey deletepasskey = new TL_account.deletePasskey();
        deletepasskey.id = str;
        ConnectionsManager.getInstance(this.currentAccount).sendRequestTyped(deletepasskey, new tc((byte) 0), new yo1(this, i, passkey, (byte) 2));
    }

    public final void e0(kic kicVar, View view) {
        if (kicVar.d == -1) {
            h88.a(getParentActivity(), this.currentAccount, new z78(this, (byte) 1));
        } else if (kicVar.H != null) {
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
        c88 c88Var = (c88) viewParent;
        String str = c88Var.w;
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
            v06 K = v06.K(this, c88Var);
            K.b(2131232118, ki6.M0(2131751557, null), new qa6(this, (TL_account.Passkey) arrayList.get(i2), str, i2, (byte) 19), true);
            K.Z(this.a.b1(c88Var, false));
            K.c0();
        }
    }

    @Override
    public final gg9 getListViewForSimpleGlass() {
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
