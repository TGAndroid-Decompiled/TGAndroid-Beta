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
    public wjc a;
    public int addPasskeyRow;
    public final ArrayList b;

    public PasskeysActivity(ArrayList arrayList) {
        super(null);
        this.b = arrayList;
    }

    public static void g0(int i, yxb yxbVar, Context context, boolean z) {
        vy0 g = ps9.g(1, yxbVar, context, false);
        LinearLayout i2 = ps9.i(context, 1);
        i2.setPadding(bm.M(16.0f), 0, bm.M(16.0f), bm.M(8.0f));
        g.N = i2;
        ?? imageView = new ImageView(context);
        imageView.f(2131624117, bm.M(115.0f), bm.M(115.0f), null);
        imageView.d();
        i2.addView((View) imageView, h3f.t(115, 115, 17, 0, 0, 0, 9));
        int i3 = cyb.d5;
        TextView b = kbf.b(context, 18.0f, i3, true, yxbVar);
        ps9.p(b, 17, null, 2131747278);
        i2.addView(b, h3f.k(32.0f, 0.0f, 32.0f, 6.0f, -1, -2));
        TextView b2 = kbf.b(context, 14.0f, i3, false, yxbVar);
        ps9.p(b2, 17, null, 2131747279);
        i2.addView(b2, h3f.k(32.0f, 0.0f, 32.0f, 24.0f, -1, -2));
        ia4 ia4Var = new ia4(1, yxbVar, context);
        ia4Var.a(2131232042, hi6.M0(2131747285, null), hi6.M0(2131747286, null));
        i2.addView(ia4Var, h3f.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        ia4 ia4Var2 = new ia4(1, yxbVar, context);
        ia4Var2.a(2131231801, hi6.M0(2131747283, null), hi6.M0(2131747284, null));
        i2.addView(ia4Var2, h3f.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        ia4 ia4Var3 = new ia4(1, yxbVar, context);
        ia4Var3.a(2131231868, hi6.M0(2131747281, null), hi6.M0(2131747282, null));
        i2.addView(ia4Var3, h3f.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        o61 i4 = j4c.i(24, yxbVar, context, true);
        i4.i(hi6.M0(2131747280, null), false, true);
        i4.setOnClickListener(new dg(i4, context, i, g, (byte) 5));
        if (z) {
            i2.addView(i4, h3f.k(0.0f, 16.0f, 0.0f, 8.0f, -1, 48));
        }
        g.G();
        g.show();
    }

    public final void a0(TL_account.Passkey passkey) {
        rjc rjcVar;
        this.b.add(passkey);
        wjc wjcVar = this.a;
        if (wjcVar != null && (rjcVar = wjcVar.h3) != null) {
            rjcVar.O(true);
        }
        e41 I = m41.b0(this).I(2131624116, hi6.M0(2131747290, null), hi6.a0(null, null, 2131747291, passkey.name));
        I.j = 5000;
        I.k(true);
    }

    public final void b0() {
        Activity parentActivity = getParentActivity();
        int i = this.currentAccount;
        yxb yxbVar = this.resourceProvider;
        boolean z = true;
        if (this.b.size() + 1 > getMessagesController().n4.H.f()) {
            z = false;
        }
        g0(i, yxbVar, parentActivity, z);
    }

    public final void c0(TL_account.Passkey passkey, String str) {
        if (str != null) {
            if (!"CANCELLED".equalsIgnoreCase(str)) {
                if ("EMPTY".equalsIgnoreCase(str)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = hi6.M0(2131747274, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    deVar.U = hi6.M0(2131747275, null);
                    o40.v(null, 2131747473, alertDialog$Builder, null);
                    return;
                }
                m41.b0(this).f0(str, true);
            }
        } else if (passkey != null) {
            lj7.s1(this.currentAccount).w4(0L, "SETUP_PASSKEY");
            a0(passkey);
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(hi6.M0(2131747293, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ny5(this, (byte) 17));
        FrameLayout frameLayout = new FrameLayout(context);
        wjc wjcVar = new wjc(this, new w78(this, (byte) 0), new x78(this, (byte) 0), null);
        this.a = wjcVar;
        wjcVar.y1();
        this.a.setSectionsDrawBackground(true);
        wjc wjcVar2 = this.a;
        wjcVar2.h3.r = false;
        frameLayout.addView(wjcVar2, h3f.c(-1.0f, -1));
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

    public final void e0(gic gicVar, View view) {
        if (gicVar.d == -1) {
            e88.a(getParentActivity(), this.currentAccount, new w78(this, (byte) 1));
        } else if (gicVar.H != null) {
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
        z78 z78Var = (z78) viewParent;
        String str = z78Var.w;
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
            s06 K = s06.K(this, z78Var);
            K.b(2131232118, hi6.M0(2131751557, null), new na6(this, (TL_account.Passkey) arrayList.get(i2), str, i2, (byte) 19), true);
            K.Z(this.a.b1(z78Var, false));
            K.c0();
        }
    }

    @Override
    public final dg9 getListViewForSimpleGlass() {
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
