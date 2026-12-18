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
    public qsc a;
    public int addPasskeyRow;
    public final ArrayList b;

    public PasskeysActivity(ArrayList arrayList) {
        super(null);
        this.b = arrayList;
    }

    public static void m0(int i, f6c f6cVar, Context context, boolean z) {
        jz0 i2 = le9.i(1, f6cVar, context, false);
        LinearLayout k = le9.k(context, 1);
        k.setPadding(cm.M(16.0f), 0, cm.M(16.0f), cm.M(8.0f));
        i2.Q = k;
        ?? imageView = new ImageView(context);
        imageView.f(2131624133, cm.M(115.0f), cm.M(115.0f), null);
        imageView.d();
        k.addView((View) imageView, zdf.t(115, 115, 17, 0, 0, 0, 9));
        int i3 = j6c.d5;
        TextView b = ymf.b(context, 18.0f, i3, true, f6cVar);
        le9.q(b, 17, null, 2131747242);
        k.addView(b, zdf.k(32.0f, 0.0f, 32.0f, 6.0f, -1, -2));
        TextView b2 = ymf.b(context, 14.0f, i3, false, f6cVar);
        le9.q(b2, 17, null, 2131747243);
        k.addView(b2, zdf.k(32.0f, 0.0f, 32.0f, 24.0f, -1, -2));
        od4 od4Var = new od4(1, f6cVar, context);
        od4Var.a(2131232046, on6.M0(2131747249, null), on6.M0(2131747250, null));
        k.addView(od4Var, zdf.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        od4 od4Var2 = new od4(1, f6cVar, context);
        od4Var2.a(2131231805, on6.M0(2131747247, null), on6.M0(2131747248, null));
        k.addView(od4Var2, zdf.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        od4 od4Var3 = new od4(1, f6cVar, context);
        od4Var3.a(2131231872, on6.M0(2131747245, null), on6.M0(2131747246, null));
        k.addView(od4Var3, zdf.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        f71 f = cyb.f(24, f6cVar, context, true);
        f.i(on6.M0(2131747244, null), false, true);
        f.setOnClickListener(new eg(f, context, i, i2, (byte) 5));
        if (z) {
            k.addView(f, zdf.k(0.0f, 16.0f, 0.0f, 8.0f, -1, 48));
        }
        i2.D();
        i2.show();
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231248);
        this.simpleActionBar.setTitle(on6.M0(2131747257, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new t36(this, (byte) 18));
        FrameLayout frameLayout = new FrameLayout(context);
        qsc qscVar = new qsc(this, new pe8(this, (byte) 0), new td8(this, (byte) 2), null);
        this.a = qscVar;
        qscVar.y1();
        this.a.setSectionsDrawBackground(true);
        qsc qscVar2 = this.a;
        qscVar2.k3.r = false;
        frameLayout.addView(qscVar2, zdf.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public final void g0(TL_account.Passkey passkey) {
        ksc kscVar;
        this.b.add(passkey);
        qsc qscVar = this.a;
        if (qscVar != null && (kscVar = qscVar.k3) != null) {
            kscVar.O(true);
        }
        w41 I = d51.b0(this).I(2131624132, on6.M0(2131747254, null), on6.a0(null, null, 2131747255, passkey.name));
        I.j = 5000;
        I.k(true);
    }

    @Override
    public final bn9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0() {
        Activity parentActivity = getParentActivity();
        int i = this.currentAccount;
        f6c f6cVar = this.resourceProvider;
        boolean z = true;
        if (this.b.size() + 1 > getMessagesController().q4.I.f()) {
            z = false;
        }
        m0(i, f6cVar, parentActivity, z);
    }

    public final void i0(TL_account.Passkey passkey, String str) {
        if (str != null) {
            if (!"CANCELLED".equalsIgnoreCase(str)) {
                if ("EMPTY".equalsIgnoreCase(str)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = on6.M0(2131747238, null);
                    ee eeVar = alertDialog$Builder.a;
                    eeVar.V = M0;
                    eeVar.X = on6.M0(2131747239, null);
                    y40.v(null, 2131747437, alertDialog$Builder, null);
                    return;
                }
                d51.b0(this).f0(str, true);
            }
        } else if (passkey != null) {
            ep7.s1(this.currentAccount).w4(0L, "SETUP_PASSKEY");
            g0(passkey);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(TL_account.Passkey passkey, String str, int i) {
        this.b.remove(passkey);
        this.a.k3.O(true);
        TL_account.deletePasskey deletepasskey = new TL_account.deletePasskey();
        deletepasskey.id = str;
        ConnectionsManager.getInstance(this.currentAccount).sendRequestTyped(deletepasskey, new tc((byte) 0), new pp1(this, i, passkey, (byte) 2));
    }

    public final void k0(zqc zqcVar, View view) {
        if (zqcVar.d == -1) {
            we8.a(getParentActivity(), this.currentAccount, new pe8(this, (byte) 1));
        } else if (zqcVar.H != null) {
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
        re8 re8Var = (re8) viewParent;
        String str = re8Var.w;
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
            y56 K = y56.K(this, re8Var);
            K.b(2131232122, on6.M0(2131751557, null), new uf6(this, (TL_account.Passkey) arrayList.get(i2), str, i2, (byte) 19), true);
            K.Z(this.a.b1(re8Var, false));
            K.c0();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
