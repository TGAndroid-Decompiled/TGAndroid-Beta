package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class wxb extends e implements gr7 {
    public qec a;
    public LinearLayout b;
    public z55 c;
    public boolean d;
    public String e;
    public String f;
    public boolean h;
    public String n;

    public final void Y(ArrayList arrayList, lec lecVar) {
        boolean z;
        boolean z2;
        if (this.d && !TextUtils.isEmpty(this.e)) {
            z = true;
        } else {
            z = false;
        }
        xxb b = xxb.b(this.currentAccount);
        ArrayList arrayList2 = b.d;
        if (!z) {
            lecVar.V();
            String M0 = ue6.M0(2131743765, null);
            cdc cdcVar = new cdc(9);
            cdcVar.d = -1;
            cdcVar.m = M0;
            cdcVar.L(this.h);
            arrayList.add(cdcVar);
            lecVar.U();
            arrayList.add(cdc.C(ue6.a0(null, null, 2131743764, b.d(this.n, true))));
        }
        lecVar.V();
        if (!z) {
            pp1.o(2131743763, null, arrayList);
        }
        boolean z3 = true;
        int i = 0;
        while (true) {
            b.g();
            if (i >= arrayList2.size()) {
                break;
            }
            b.g();
            TLRPC.TL_timezone tL_timezone = (TLRPC.TL_timezone) arrayList2.get(i);
            CharSequence e = xxb.e(tL_timezone, false);
            if (z) {
                String replace = gl.J3(tL_timezone.name).toLowerCase().replace("/", " ");
                String lowerCase = gl.J3(this.e).toLowerCase();
                if (jm9.s(" ", lowerCase, replace) || replace.startsWith(lowerCase)) {
                    e = gl.v1(e, this.e, this.resourceProvider);
                } else {
                    i++;
                }
            }
            String f = xxb.f(tL_timezone);
            cdc cdcVar2 = new cdc(10);
            cdcVar2.d = i;
            cdcVar2.m = e;
            cdcVar2.o = f;
            cdcVar2.L(TextUtils.equals(tL_timezone.id, this.n));
            if (this.h && !z) {
                z2 = false;
            } else {
                z2 = true;
            }
            cdcVar2.g = z2;
            arrayList.add(cdcVar2);
            z3 = false;
            i++;
        }
        lecVar.U();
        if (z3) {
            arrayList.add(cdc.m(this.b));
        } else {
            arrayList.add(cdc.C(null));
        }
    }

    public final void Z(cdc cdcVar, View view) {
        if (cdcVar.d == -1) {
            boolean z = this.h;
            this.h = !z;
            if (!z) {
                String str = this.f;
                this.n = str;
                z55 z55Var = this.c;
                if (z55Var != null) {
                    z55Var.a(str);
                }
            }
            ((wpb) view).setChecked(this.h);
            this.a.g3.O(true);
        } else if (view.isEnabled()) {
            xxb b = xxb.b(this.currentAccount);
            ArrayList arrayList = b.d;
            int i = cdcVar.d;
            if (i >= 0) {
                b.g();
                if (i < arrayList.size()) {
                    b.g();
                    this.h = false;
                    String str2 = ((TLRPC.TL_timezone) arrayList.get(cdcVar.d)).id;
                    this.n = str2;
                    z55 z55Var2 = this.c;
                    if (z55Var2 != null) {
                        z55Var2.a(str2);
                    }
                    if (this.d) {
                        this.simpleActionBar.x(true);
                    }
                    this.a.g3.O(true);
                }
            }
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(ue6.M0(2131743761, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new is8(this, (byte) 20));
        oqa a = this.simpleActionBar.F().a(1, 2131232505);
        a.N();
        a.E0 = new b20(this, (byte) 23);
        a.setSearchFieldHint(ue6.M0(2131745556, null));
        FrameLayout frameLayout = new FrameLayout(context);
        qec qecVar = new qec(this, new d9b(this, (byte) 7), new vxb(this, (byte) 0), null);
        this.a = qecVar;
        qecVar.x1();
        this.a.setSectionsDrawBackground(true);
        frameLayout.addView(this.a, rxe.c(-1.0f, -1));
        this.a.setOnScrollListener(new t5b(this, (byte) 4));
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        this.b.setMinimumHeight(gl.M(500.0f));
        ne0 ne0Var = new ne0(context);
        ne0Var.getImageReceiver().A1 = false;
        nv6.d0(this.currentAccount).f2(ne0Var, "RestrictedEmoji", "🌖", "130_130");
        this.b.addView(ne0Var, rxe.t(130, 130, 49, 0, 42, 0, 12));
        TextView textView = new TextView(context);
        textView.setText(ue6.M0(2131743762, null));
        xtb.X(textView, zsb.y6, this.resourceProvider);
        textView.setTextSize(1, 15.0f);
        this.b.addView(textView, rxe.t(-2, -2, 49, 0, 0, 0, 0));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        qec qecVar;
        lec lecVar;
        if (i == kr7.s3 && (qecVar = this.a) != null && (lecVar = qecVar.g3) != null) {
            lecVar.O(true);
        }
    }

    @Override
    public final qb9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        String c = xxb.b(this.currentAccount).c();
        this.f = c;
        this.h = TextUtils.equals(c, this.n);
        getNotificationCenter().b(this, kr7.s3);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, kr7.s3);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
