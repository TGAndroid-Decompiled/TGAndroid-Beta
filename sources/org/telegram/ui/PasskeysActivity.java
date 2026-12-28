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
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public class PasskeysActivity extends org.telegram.ui.ActionBar.e {
    public t4f a;
    public int addPasskeyRow;
    public final ArrayList b;

    public PasskeysActivity(ArrayList arrayList) {
        super(null);
        this.b = arrayList;
    }

    public static void n0(int i, wie wieVar, Context context, boolean z) {
        dz0 h = g59.h(1, wieVar, context, false);
        LinearLayout j = g59.j(context, 1);
        j.setPadding(nm.M(16.0f), 0, nm.M(16.0f), nm.M(8.0f));
        h.Q = j;
        ?? imageView = new ImageView(context);
        imageView.f(2131624134, nm.M(115.0f), nm.M(115.0f), null);
        imageView.d();
        j.addView((View) imageView, nqh.t(115, 115, 17, 0, 0, 0, 9));
        int i2 = aje.d5;
        TextView b = c0i.b(context, 18.0f, i2, true, wieVar);
        g59.p(b, 17, null, 2131747201);
        j.addView(b, nqh.k(32.0f, 0.0f, 32.0f, 6.0f, -1, -2));
        TextView b2 = c0i.b(context, 14.0f, i2, false, wieVar);
        g59.p(b2, 17, null, 2131747202);
        j.addView(b2, nqh.k(32.0f, 0.0f, 32.0f, 24.0f, -1, -2));
        xa4 xa4Var = new xa4(1, wieVar, context);
        xa4Var.a(2131232047, ki6.M0(2131747208, null), ki6.M0(2131747209, null));
        j.addView(xa4Var, nqh.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        xa4 xa4Var2 = new xa4(1, wieVar, context);
        xa4Var2.a(2131231806, ki6.M0(2131747206, null), ki6.M0(2131747207, null));
        j.addView(xa4Var2, nqh.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        xa4 xa4Var3 = new xa4(1, wieVar, context);
        xa4Var3.a(2131231873, ki6.M0(2131747204, null), ki6.M0(2131747205, null));
        j.addView(xa4Var3, nqh.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        v61 h2 = emb.h(24, wieVar, context, true);
        h2.i(ki6.M0(2131747203, null), false, true);
        h2.setOnClickListener(new ah(h2, context, i, h, (byte) 5));
        if (z) {
            j.addView(h2, nqh.k(0.0f, 16.0f, 0.0f, 8.0f, -1, 48));
        }
        h.D();
        h.show();
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(ki6.M0(2131747216, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new fz5(this, (byte) 17));
        FrameLayout frameLayout = new FrameLayout(context);
        t4f t4fVar = new t4f(this, new d88(this, (byte) 0), new e58(this, (byte) 4), null);
        this.a = t4fVar;
        t4fVar.z1();
        this.a.setSectionsDrawBackground(true);
        t4f t4fVar2 = this.a;
        t4fVar2.j3.r = false;
        frameLayout.addView(t4fVar2, nqh.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final kf9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(uhc uhcVar) {
        o4f o4fVar;
        this.b.add(uhcVar);
        t4f t4fVar = this.a;
        if (t4fVar != null && (o4fVar = t4fVar.j3) != null) {
            o4fVar.O(true);
        }
        n41 I = u41.b0(this).I(2131624133, ki6.M0(2131747213, null), ki6.a0(null, null, 2131747214, uhcVar.name));
        I.j = 5000;
        I.k(true);
    }

    public final void i0() {
        Activity parentActivity = getParentActivity();
        int i = this.currentAccount;
        wie wieVar = this.resourceProvider;
        boolean z = true;
        if (this.b.size() + 1 > getMessagesController().r4.L.f()) {
            z = false;
        }
        n0(i, wieVar, parentActivity, z);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(uhc uhcVar, String str) {
        if (str != null) {
            if (!"CANCELLED".equalsIgnoreCase(str)) {
                if ("EMPTY".equalsIgnoreCase(str)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = ki6.M0(2131747197, null);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = M0;
                    zeVar.X = ki6.M0(2131747198, null);
                    h50.v(null, 2131747396, alertDialog$Builder, null);
                    return;
                }
                u41.b0(this).f0(str, true);
            }
        } else if (uhcVar != null) {
            gj7.w1(this.currentAccount).C4(0L, "SETUP_PASSKEY");
            h0(uhcVar);
        }
    }

    public final void k0(uhc uhcVar, String str, int i) {
        this.b.remove(uhcVar);
        this.a.j3.O(true);
        ?? tLMethod = new TLMethod();
        tLMethod.id = str;
        ConnectionsManager.getInstance(this.currentAccount).sendRequestTyped(tLMethod, new lc((byte) 0), new wo1(this, i, uhcVar, (byte) 2));
    }

    public final void l0(d3f d3fVar, View view) {
        if (d3fVar.d == -1) {
            k88.a(getParentActivity(), this.currentAccount, new d88(this, (byte) 1));
        } else if (d3fVar.H != null) {
            m0(view);
        }
    }

    public final void m0(View view) {
        ArrayList arrayList;
        boolean z = view instanceof ImageView;
        ViewParent viewParent = view;
        if (z) {
            viewParent = view.getParent();
        }
        f88 f88Var = (f88) viewParent;
        String str = f88Var.w;
        int i = 0;
        while (true) {
            arrayList = this.b;
            if (i < arrayList.size()) {
                if (str.equals(((uhc) arrayList.get(i)).id)) {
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
            g16 K = g16.K(this, f88Var);
            K.b(2131232123, ki6.M0(2131751521, null), new ua6(this, (uhc) arrayList.get(i2), str, i2, (byte) 17), true);
            K.Z(this.a.c1(f88Var, false));
            K.c0();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
