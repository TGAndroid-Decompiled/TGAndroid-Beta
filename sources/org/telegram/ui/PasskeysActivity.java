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
    public tec a;
    public int addPasskeyRow;
    public final ArrayList b;

    public PasskeysActivity(ArrayList arrayList) {
        super(null);
        this.b = arrayList;
    }

    public static void e0(int i, ysb ysbVar, Context context, boolean z) {
        yx0 h = mm9.h(1, ysbVar, context, false);
        LinearLayout i2 = mm9.i(context, 1);
        i2.setPadding(gl.M(16.0f), 0, gl.M(16.0f), gl.M(8.0f));
        h.N = i2;
        ?? imageView = new ImageView(context);
        imageView.f(2131624116, gl.M(115.0f), gl.M(115.0f), null);
        imageView.d();
        i2.addView((View) imageView, uxe.t(115, 115, 17, 0, 0, 0, 9));
        int i3 = ctb.j5;
        TextView b = u5f.b(context, 18.0f, i3, true, ysbVar);
        mm9.p(b, 17, null, 2131747355);
        i2.addView(b, uxe.k(32.0f, 0.0f, 32.0f, 6.0f, -1, -2));
        TextView b2 = u5f.b(context, 14.0f, i3, false, ysbVar);
        mm9.p(b2, 17, null, 2131747356);
        i2.addView(b2, uxe.k(32.0f, 0.0f, 32.0f, 24.0f, -1, -2));
        r84 r84Var = new r84(1, ysbVar, context);
        r84Var.a(2131232040, ve6.M0(2131747362, null), ve6.M0(2131747363, null));
        i2.addView(r84Var, uxe.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        r84 r84Var2 = new r84(1, ysbVar, context);
        r84Var2.a(2131231800, ve6.M0(2131747360, null), ve6.M0(2131747361, null));
        i2.addView(r84Var2, uxe.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        r84 r84Var3 = new r84(1, ysbVar, context);
        r84Var3.a(2131231867, ve6.M0(2131747358, null), ve6.M0(2131747359, null));
        i2.addView(r84Var3, uxe.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        o51 i4 = nsb.i(24, ysbVar, context, true);
        i4.i(ve6.M0(2131747357, null), false, true);
        i4.setOnClickListener(new hf(i4, context, i, h, (byte) 5));
        if (z) {
            i2.addView(i4, uxe.k(0.0f, 16.0f, 0.0f, 8.0f, -1, 48));
        }
        h.G();
        h.show();
    }

    public final void Y(TL_account.Passkey passkey) {
        oec oecVar;
        this.b.add(passkey);
        tec tecVar = this.a;
        if (tecVar != null && (oecVar = tecVar.g3) != null) {
            oecVar.O(true);
        }
        h31 I = p31.b0(this).I(2131624115, ve6.M0(2131747367, null), ve6.a0(null, null, 2131747368, passkey.name));
        I.j = 5000;
        I.k(true);
    }

    public final void Z() {
        Activity parentActivity = getParentActivity();
        int i = this.currentAccount;
        ysb ysbVar = this.resourceProvider;
        boolean z = true;
        if (this.b.size() + 1 > getMessagesController().l4.F.f()) {
            z = false;
        }
        e0(i, ysbVar, parentActivity, z);
    }

    public final void a0(TL_account.Passkey passkey, String str) {
        if (str != null) {
            if (!"CANCELLED".equalsIgnoreCase(str)) {
                if ("EMPTY".equalsIgnoreCase(str)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = ve6.M0(2131747351, null);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.S = M0;
                    hdVar.U = ve6.M0(2131747352, null);
                    m00.u(null, 2131747550, alertDialog$Builder, null);
                    return;
                }
                p31.b0(this).f0(str, true);
            }
        } else if (passkey != null) {
            fg7.s1(this.currentAccount).v4(0L, "SETUP_PASSKEY");
            Y(passkey);
        }
    }

    public final void b0(TL_account.Passkey passkey, String str, int i) {
        this.b.remove(passkey);
        this.a.g3.O(true);
        TL_account.deletePasskey deletepasskey = new TL_account.deletePasskey();
        deletepasskey.id = str;
        ConnectionsManager.getInstance(this.currentAccount).sendRequestTyped(deletepasskey, new hc((byte) 0), new do1(this, i, passkey, (byte) 2));
    }

    public final void c0(fdc fdcVar, View view) {
        if (fdcVar.d == -1) {
            y38.a(getParentActivity(), this.currentAccount, new r38(this, (byte) 1));
        } else if (fdcVar.H != null) {
            d0(view);
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(ve6.M0(2131747370, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ev5(this, (byte) 17));
        FrameLayout frameLayout = new FrameLayout(context);
        tec tecVar = new tec(this, new r38(this, (byte) 0), new d38(this, (byte) 1), null);
        this.a = tecVar;
        tecVar.x1();
        this.a.setSectionsDrawBackground(true);
        tec tecVar2 = this.a;
        tecVar2.g3.r = false;
        frameLayout.addView(tecVar2, uxe.c(-1.0f, -1));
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
        t38 t38Var = (t38) viewParent;
        String str = t38Var.w;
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
            ix5 K = ix5.K(this, t38Var);
            K.b(2131232116, ve6.M0(2131751555, null), new b76(this, (TL_account.Passkey) arrayList.get(i2), str, i2, (byte) 16), true);
            K.Z(this.a.Z0(t38Var, false));
            K.c0();
        }
    }

    @Override
    public final tb9 getListViewForSimpleGlass() {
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
