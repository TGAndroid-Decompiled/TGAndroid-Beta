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
    public scc a;
    public int addPasskeyRow;
    public final ArrayList b;

    public PasskeysActivity(ArrayList arrayList) {
        super(null);
        this.b = arrayList;
    }

    public static void f0(int i, wqb wqbVar, Context context, boolean z) {
        my0 h = mk9.h(1, wqbVar, context, false);
        LinearLayout j = mk9.j(context, 1);
        j.setPadding(hm.L(16.0f), 0, hm.L(16.0f), hm.L(8.0f));
        h.O = j;
        ?? imageView = new ImageView(context);
        imageView.f(2131624114, hm.L(115.0f), hm.L(115.0f), null);
        imageView.d();
        j.addView((View) imageView, dve.t(115, 115, 17, 0, 0, 0, 9));
        int i2 = brb.j5;
        TextView b = k3f.b(context, 18.0f, i2, true, wqbVar);
        mk9.q(b, 17, null, 2131747331);
        j.addView(b, dve.k(32.0f, 0.0f, 32.0f, 6.0f, -1, -2));
        TextView b2 = k3f.b(context, 14.0f, i2, false, wqbVar);
        mk9.q(b2, 17, null, 2131747332);
        j.addView(b2, dve.k(32.0f, 0.0f, 32.0f, 24.0f, -1, -2));
        n84 n84Var = new n84(1, wqbVar, context);
        n84Var.a(2131232038, nd6.M0(2131747338, null), nd6.M0(2131747339, null));
        j.addView(n84Var, dve.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        n84 n84Var2 = new n84(1, wqbVar, context);
        n84Var2.a(2131231798, nd6.M0(2131747336, null), nd6.M0(2131747337, null));
        j.addView(n84Var2, dve.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        n84 n84Var3 = new n84(1, wqbVar, context);
        n84Var3.a(2131231865, nd6.M0(2131747334, null), nd6.M0(2131747335, null));
        j.addView(n84Var3, dve.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        c61 i3 = yqb.i(24, wqbVar, context, true);
        i3.i(nd6.M0(2131747333, null), false, true);
        i3.setOnClickListener(new jg(i3, context, i, h, (byte) 5));
        if (z) {
            j.addView(i3, dve.k(0.0f, 16.0f, 0.0f, 8.0f, -1, 48));
        }
        h.J();
        h.show();
    }

    public final void Z(TL_account.Passkey passkey) {
        ncc nccVar;
        this.b.add(passkey);
        scc sccVar = this.a;
        if (sccVar != null && (nccVar = sccVar.g3) != null) {
            nccVar.O(true);
        }
        v31 I = d41.b0(this).I(2131624113, nd6.M0(2131747343, null), nd6.a0(null, null, 2131747344, passkey.name));
        I.j = 5000;
        I.k(true);
    }

    public final void a0() {
        Activity parentActivity = getParentActivity();
        int i = this.currentAccount;
        wqb wqbVar = this.resourceProvider;
        boolean z = true;
        if (this.b.size() + 1 > getMessagesController().m4.F.f()) {
            z = false;
        }
        f0(i, wqbVar, parentActivity, z);
    }

    public final void b0(TL_account.Passkey passkey, String str) {
        if (str != null) {
            if (!"CANCELLED".equalsIgnoreCase(str)) {
                if ("EMPTY".equalsIgnoreCase(str)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = nd6.M0(2131747327, null);
                    ie ieVar = alertDialog$Builder.a;
                    ieVar.S = M0;
                    ieVar.U = nd6.M0(2131747328, null);
                    b10.u(null, 2131747526, alertDialog$Builder, null);
                    return;
                }
                d41.b0(this).f0(str, true);
            }
        } else if (passkey != null) {
            ye7.t1(this.currentAccount).w4(0L, "SETUP_PASSKEY");
            Z(passkey);
        }
    }

    public final void c0(TL_account.Passkey passkey, String str, int i) {
        this.b.remove(passkey);
        this.a.g3.O(true);
        TL_account.deletePasskey deletepasskey = new TL_account.deletePasskey();
        deletepasskey.id = str;
        ConnectionsManager.getInstance(this.currentAccount).sendRequestTyped(deletepasskey, new lc((byte) 0), new po1(this, i, passkey, (byte) 2));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231244);
        this.simpleActionBar.setTitle(nd6.M0(2131747346, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new tn5(this, (byte) 18));
        FrameLayout frameLayout = new FrameLayout(context);
        scc sccVar = new scc(this, new r18(this, (byte) 0), new ez7(this, (byte) 3), null);
        this.a = sccVar;
        sccVar.t1();
        this.a.setSectionsDrawBackground(true);
        scc sccVar2 = this.a;
        sccVar2.g3.r = false;
        frameLayout.addView(sccVar2, dve.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public final void d0(ebc ebcVar, View view) {
        if (ebcVar.d == -1) {
            y18.a(getParentActivity(), this.currentAccount, new r18(this, (byte) 1));
        } else if (ebcVar.H != null) {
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
        t18 t18Var = (t18) viewParent;
        String str = t18Var.w;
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
            bw5 I = bw5.I(this, t18Var);
            I.b(2131232114, nd6.M0(2131751531, null), new v56(this, (TL_account.Passkey) arrayList.get(i2), str, i2, (byte) 17), true);
            I.X(this.a.X0(t18Var, false));
            I.a0();
        }
    }

    @Override
    public final u99 getListViewForSimpleGlass() {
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
