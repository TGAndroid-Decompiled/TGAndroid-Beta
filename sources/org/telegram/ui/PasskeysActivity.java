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
    public l8f a;
    public int addPasskeyRow;
    public final ArrayList b;

    public PasskeysActivity(ArrayList arrayList) {
        super(null);
        this.b = arrayList;
    }

    public static void n0(int i, ule uleVar, Context context, boolean z) {
        dz0 h = y69.h(1, uleVar, context, false);
        LinearLayout j = y69.j(context, 1);
        j.setPadding(nm.M(16.0f), 0, nm.M(16.0f), nm.M(8.0f));
        h.Q = j;
        ?? imageView = new ImageView(context);
        imageView.f(2131624134, nm.M(115.0f), nm.M(115.0f), null);
        imageView.d();
        j.addView((View) imageView, euh.t(115, 115, 17, 0, 0, 0, 9));
        int i2 = yle.d5;
        TextView b = s3i.b(context, 18.0f, i2, true, uleVar);
        y69.p(b, 17, null, 2131747168);
        j.addView(b, euh.k(32.0f, 0.0f, 32.0f, 6.0f, -1, -2));
        TextView b2 = s3i.b(context, 14.0f, i2, false, uleVar);
        y69.p(b2, 17, null, 2131747169);
        j.addView(b2, euh.k(32.0f, 0.0f, 32.0f, 24.0f, -1, -2));
        ya4 ya4Var = new ya4(1, uleVar, context);
        ya4Var.a(2131232047, fj6.M0(2131747175, null), fj6.M0(2131747176, null));
        j.addView(ya4Var, euh.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        ya4 ya4Var2 = new ya4(1, uleVar, context);
        ya4Var2.a(2131231806, fj6.M0(2131747173, null), fj6.M0(2131747174, null));
        j.addView(ya4Var2, euh.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        ya4 ya4Var3 = new ya4(1, uleVar, context);
        ya4Var3.a(2131231873, fj6.M0(2131747171, null), fj6.M0(2131747172, null));
        j.addView(ya4Var3, euh.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        w61 h2 = mob.h(24, uleVar, context, true);
        h2.i(fj6.M0(2131747170, null), false, true);
        h2.setOnClickListener(new ah(h2, context, i, h, (byte) 5));
        if (z) {
            j.addView(h2, euh.k(0.0f, 16.0f, 0.0f, 8.0f, -1, 48));
        }
        h.D();
        h.show();
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(fj6.M0(2131747183, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new gz5(this, (byte) 18));
        FrameLayout frameLayout = new FrameLayout(context);
        l8f l8fVar = new l8f(this, new v98(this, (byte) 0), new c18(this, (byte) 8), null);
        this.a = l8fVar;
        l8fVar.z1();
        this.a.setSectionsDrawBackground(true);
        l8f l8fVar2 = this.a;
        l8fVar2.j3.r = false;
        frameLayout.addView(l8fVar2, euh.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final ch9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(mkc mkcVar) {
        f8f f8fVar;
        this.b.add(mkcVar);
        l8f l8fVar = this.a;
        if (l8fVar != null && (f8fVar = l8fVar.j3) != null) {
            f8fVar.O(true);
        }
        o41 I = v41.b0(this).I(2131624133, fj6.M0(2131747180, null), fj6.a0(null, null, 2131747181, mkcVar.name));
        I.j = 5000;
        I.k(true);
    }

    public final void i0() {
        Activity parentActivity = getParentActivity();
        int i = this.currentAccount;
        ule uleVar = this.resourceProvider;
        boolean z = true;
        if (this.b.size() + 1 > getMessagesController().r4.M.f()) {
            z = false;
        }
        n0(i, uleVar, parentActivity, z);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(mkc mkcVar, String str) {
        if (str != null) {
            if (!"CANCELLED".equalsIgnoreCase(str)) {
                if ("EMPTY".equalsIgnoreCase(str)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = fj6.M0(2131747164, null);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = M0;
                    zeVar.X = fj6.M0(2131747165, null);
                    h50.v(null, 2131747363, alertDialog$Builder, null);
                    return;
                }
                v41.b0(this).f0(str, true);
            }
        } else if (mkcVar != null) {
            mk7.w1(this.currentAccount).A4(0L, "SETUP_PASSKEY");
            h0(mkcVar);
        }
    }

    public final void k0(mkc mkcVar, String str, int i) {
        this.b.remove(mkcVar);
        this.a.j3.O(true);
        ?? tLMethod = new TLMethod();
        tLMethod.id = str;
        ConnectionsManager.getInstance(this.currentAccount).sendRequestTyped(tLMethod, new lc((byte) 0), new ap1(this, i, mkcVar, (byte) 2));
    }

    public final void l0(v6f v6fVar, View view) {
        if (v6fVar.d == -1) {
            ca8.a(getParentActivity(), this.currentAccount, new v98(this, (byte) 1));
        } else if (v6fVar.H != null) {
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
        x98 x98Var = (x98) viewParent;
        String str = x98Var.w;
        int i = 0;
        while (true) {
            arrayList = this.b;
            if (i < arrayList.size()) {
                if (str.equals(((mkc) arrayList.get(i)).id)) {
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
            h16 K = h16.K(this, x98Var);
            K.b(2131232123, fj6.M0(2131751521, null), new ya6(this, (mkc) arrayList.get(i2), str, i2, (byte) 17), true);
            K.Z(this.a.c1(x98Var, false));
            K.c0();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
