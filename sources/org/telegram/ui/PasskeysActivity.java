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
    public vec a;
    public int addPasskeyRow;
    public final ArrayList b;

    public PasskeysActivity(ArrayList arrayList) {
        super(null);
        this.b = arrayList;
    }

    public static void f0(int i, atb atbVar, Context context, boolean z) {
        yx0 h = nm9.h(1, atbVar, context, false);
        LinearLayout i2 = nm9.i(context, 1);
        i2.setPadding(gl.M(16.0f), 0, gl.M(16.0f), gl.M(8.0f));
        h.N = i2;
        ?? imageView = new ImageView(context);
        imageView.f(2131624116, gl.M(115.0f), gl.M(115.0f), null);
        imageView.d();
        i2.addView((View) imageView, vxe.t(115, 115, 17, 0, 0, 0, 9));
        int i3 = etb.j5;
        TextView b = v5f.b(context, 18.0f, i3, true, atbVar);
        nm9.p(b, 17, null, 2131747353);
        i2.addView(b, vxe.k(32.0f, 0.0f, 32.0f, 6.0f, -1, -2));
        TextView b2 = v5f.b(context, 14.0f, i3, false, atbVar);
        nm9.p(b2, 17, null, 2131747354);
        i2.addView(b2, vxe.k(32.0f, 0.0f, 32.0f, 24.0f, -1, -2));
        q84 q84Var = new q84(1, atbVar, context);
        q84Var.a(2131232040, ue6.M0(2131747360, null), ue6.M0(2131747361, null));
        i2.addView(q84Var, vxe.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        q84 q84Var2 = new q84(1, atbVar, context);
        q84Var2.a(2131231800, ue6.M0(2131747358, null), ue6.M0(2131747359, null));
        i2.addView(q84Var2, vxe.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        q84 q84Var3 = new q84(1, atbVar, context);
        q84Var3.a(2131231867, ue6.M0(2131747356, null), ue6.M0(2131747357, null));
        i2.addView(q84Var3, vxe.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        o51 i4 = psb.i(24, atbVar, context, true);
        i4.i(ue6.M0(2131747355, null), false, true);
        i4.setOnClickListener(new hf(i4, context, i, h, (byte) 5));
        if (z) {
            i2.addView(i4, vxe.k(0.0f, 16.0f, 0.0f, 8.0f, -1, 48));
        }
        h.G();
        h.show();
    }

    public final void Z(TL_account.Passkey passkey) {
        qec qecVar;
        this.b.add(passkey);
        vec vecVar = this.a;
        if (vecVar != null && (qecVar = vecVar.g3) != null) {
            qecVar.O(true);
        }
        h31 I = p31.b0(this).I(2131624115, ue6.M0(2131747365, null), ue6.a0(null, null, 2131747366, passkey.name));
        I.j = 5000;
        I.k(true);
    }

    public final void a0() {
        Activity parentActivity = getParentActivity();
        int i = this.currentAccount;
        atb atbVar = this.resourceProvider;
        boolean z = true;
        if (this.b.size() + 1 > getMessagesController().l4.F.f()) {
            z = false;
        }
        f0(i, atbVar, parentActivity, z);
    }

    public final void b0(TL_account.Passkey passkey, String str) {
        if (str != null) {
            if (!"CANCELLED".equalsIgnoreCase(str)) {
                if ("EMPTY".equalsIgnoreCase(str)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = ue6.M0(2131747349, null);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.S = M0;
                    hdVar.U = ue6.M0(2131747350, null);
                    m00.u(null, 2131747548, alertDialog$Builder, null);
                    return;
                }
                p31.b0(this).f0(str, true);
            }
        } else if (passkey != null) {
            fg7.s1(this.currentAccount).v4(0L, "SETUP_PASSKEY");
            Z(passkey);
        }
    }

    public final void c0(TL_account.Passkey passkey, String str, int i) {
        this.b.remove(passkey);
        this.a.g3.O(true);
        TL_account.deletePasskey deletepasskey = new TL_account.deletePasskey();
        deletepasskey.id = str;
        ConnectionsManager.getInstance(this.currentAccount).sendRequestTyped(deletepasskey, new hc((byte) 0), new do1(this, i, passkey, (byte) 2));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(ue6.M0(2131747368, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new dv5(this, (byte) 17));
        FrameLayout frameLayout = new FrameLayout(context);
        vec vecVar = new vec(this, new r38(this, (byte) 0), new s38(this, (byte) 0), null);
        this.a = vecVar;
        vecVar.x1();
        this.a.setSectionsDrawBackground(true);
        vec vecVar2 = this.a;
        vecVar2.g3.r = false;
        frameLayout.addView(vecVar2, vxe.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public final void d0(hdc hdcVar, View view) {
        if (hdcVar.d == -1) {
            z38.a(getParentActivity(), this.currentAccount, new r38(this, (byte) 1));
        } else if (hdcVar.H != null) {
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
        u38 u38Var = (u38) viewParent;
        String str = u38Var.w;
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
            hx5 K = hx5.K(this, u38Var);
            K.b(2131232116, ue6.M0(2131751555, null), new a76(this, (TL_account.Passkey) arrayList.get(i2), str, i2, (byte) 17), true);
            K.Z(this.a.Z0(u38Var, false));
            K.c0();
        }
    }

    @Override
    public final ub9 getListViewForSimpleGlass() {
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
