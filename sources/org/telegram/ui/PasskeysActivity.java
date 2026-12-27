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
    public cee a;
    public int addPasskeyRow;
    public final ArrayList b;

    public PasskeysActivity(ArrayList arrayList) {
        super(null);
        this.b = arrayList;
    }

    public static void n0(int i, krd krdVar, Context context, boolean z) {
        d01 h = de9.h(1, krdVar, context, false);
        LinearLayout j = de9.j(context, 1);
        j.setPadding(an.M(16.0f), 0, an.M(16.0f), an.M(8.0f));
        h.Q = j;
        ?? imageView = new ImageView(context);
        imageView.f(2131624134, an.M(115.0f), an.M(115.0f), null);
        imageView.d();
        j.addView((View) imageView, tzg.t(115, 115, 17, 0, 0, 0, 9));
        int i2 = ord.d5;
        TextView b = c9h.b(context, 18.0f, i2, true, krdVar);
        de9.p(b, 17, null, 2131747201);
        j.addView(b, tzg.k(32.0f, 0.0f, 32.0f, 6.0f, -1, -2));
        TextView b2 = c9h.b(context, 14.0f, i2, false, krdVar);
        de9.p(b2, 17, null, 2131747202);
        j.addView(b2, tzg.k(32.0f, 0.0f, 32.0f, 24.0f, -1, -2));
        me4 me4Var = new me4(1, krdVar, context);
        me4Var.a(2131232047, qo6.M0(2131747208, null), qo6.M0(2131747209, null));
        j.addView(me4Var, tzg.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        me4 me4Var2 = new me4(1, krdVar, context);
        me4Var2.a(2131231806, qo6.M0(2131747206, null), qo6.M0(2131747207, null));
        j.addView(me4Var2, tzg.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        me4 me4Var3 = new me4(1, krdVar, context);
        me4Var3.a(2131231873, qo6.M0(2131747204, null), qo6.M0(2131747205, null));
        j.addView(me4Var3, tzg.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        z71 g = ayb.g(24, krdVar, context, true);
        g.i(qo6.M0(2131747203, null), false, true);
        g.setOnClickListener(new dh(g, context, i, h, (byte) 5));
        if (z) {
            j.addView(g, tzg.k(0.0f, 16.0f, 0.0f, 8.0f, -1, 48));
        }
        h.D();
        h.show();
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(qo6.M0(2131747216, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new t46(this, (byte) 18));
        FrameLayout frameLayout = new FrameLayout(context);
        cee ceeVar = new cee(this, new yf8(this, (byte) 0), new ha8(this, (byte) 6), null);
        this.a = ceeVar;
        ceeVar.z1();
        this.a.setSectionsDrawBackground(true);
        cee ceeVar2 = this.a;
        ceeVar2.j3.r = false;
        frameLayout.addView(ceeVar2, tzg.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final oo9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(m6c m6cVar) {
        wde wdeVar;
        this.b.add(m6cVar);
        cee ceeVar = this.a;
        if (ceeVar != null && (wdeVar = ceeVar.j3) != null) {
            wdeVar.O(true);
        }
        q51 I = x51.b0(this).I(2131624133, qo6.M0(2131747213, null), qo6.a0(null, null, 2131747214, m6cVar.name));
        I.j = 5000;
        I.k(true);
    }

    public final void i0() {
        Activity parentActivity = getParentActivity();
        int i = this.currentAccount;
        krd krdVar = this.resourceProvider;
        boolean z = true;
        if (this.b.size() + 1 > getMessagesController().r4.M.f()) {
            z = false;
        }
        n0(i, krdVar, parentActivity, z);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(m6c m6cVar, String str) {
        if (str != null) {
            if (!"CANCELLED".equalsIgnoreCase(str)) {
                if ("EMPTY".equalsIgnoreCase(str)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = qo6.M0(2131747197, null);
                    df dfVar = alertDialog$Builder.a;
                    dfVar.V = M0;
                    dfVar.X = qo6.M0(2131747198, null);
                    w50.v(null, 2131747396, alertDialog$Builder, null);
                    return;
                }
                x51.b0(this).f0(str, true);
            }
        } else if (m6cVar != null) {
            kq7.w1(this.currentAccount).C4(0L, "SETUP_PASSKEY");
            h0(m6cVar);
        }
    }

    public final void k0(m6c m6cVar, String str, int i) {
        this.b.remove(m6cVar);
        this.a.j3.O(true);
        ?? tLMethod = new TLMethod();
        tLMethod.id = str;
        ConnectionsManager.getInstance(this.currentAccount).sendRequestTyped(tLMethod, new oc((byte) 0), new hq1(this, i, m6cVar, (byte) 2));
    }

    public final void l0(lce lceVar, View view) {
        if (lceVar.d == -1) {
            fg8.a(getParentActivity(), this.currentAccount, new yf8(this, (byte) 1));
        } else if (lceVar.H != null) {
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
        ag8 ag8Var = (ag8) viewParent;
        String str = ag8Var.w;
        int i = 0;
        while (true) {
            arrayList = this.b;
            if (i < arrayList.size()) {
                if (str.equals(((m6c) arrayList.get(i)).id)) {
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
            y66 K = y66.K(this, ag8Var);
            K.b(2131232123, qo6.M0(2131751521, null), new wg6(this, (m6c) arrayList.get(i2), str, i2, (byte) 17), true);
            K.Z(this.a.c1(ag8Var, false));
            K.c0();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
