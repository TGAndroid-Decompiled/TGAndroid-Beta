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
public final class zxb extends e implements jr7 {
    public tec a;
    public LinearLayout b;
    public a65 c;
    public boolean d;
    public String e;
    public String f;
    public boolean h;
    public String n;

    public final void Y(ArrayList arrayList, oec oecVar) {
        boolean z;
        boolean z2;
        if (this.d && !TextUtils.isEmpty(this.e)) {
            z = true;
        } else {
            z = false;
        }
        ayb b = ayb.b(this.currentAccount);
        ArrayList arrayList2 = b.d;
        if (!z) {
            oecVar.V();
            String M0 = ve6.M0(2131743765, null);
            fdc fdcVar = new fdc(9);
            fdcVar.d = -1;
            fdcVar.m = M0;
            fdcVar.M(this.h);
            arrayList.add(fdcVar);
            oecVar.U();
            arrayList.add(fdc.D(ve6.a0(null, null, 2131743764, b.d(this.n, true))));
        }
        oecVar.V();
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
            CharSequence e = ayb.e(tL_timezone, false);
            if (z) {
                String replace = gl.J3(tL_timezone.name).toLowerCase().replace("/", " ");
                String lowerCase = gl.J3(this.e).toLowerCase();
                if (mm9.s(" ", lowerCase, replace) || replace.startsWith(lowerCase)) {
                    e = gl.v1(e, this.e, this.resourceProvider);
                } else {
                    i++;
                }
            }
            String f = ayb.f(tL_timezone);
            fdc fdcVar2 = new fdc(10);
            fdcVar2.d = i;
            fdcVar2.m = e;
            fdcVar2.o = f;
            fdcVar2.M(TextUtils.equals(tL_timezone.id, this.n));
            if (this.h && !z) {
                z2 = false;
            } else {
                z2 = true;
            }
            fdcVar2.g = z2;
            arrayList.add(fdcVar2);
            z3 = false;
            i++;
        }
        oecVar.U();
        if (z3) {
            arrayList.add(fdc.m(this.b));
        } else {
            arrayList.add(fdc.D(null));
        }
    }

    public final void Z(fdc fdcVar, View view) {
        if (fdcVar.d == -1) {
            boolean z = this.h;
            this.h = !z;
            if (!z) {
                String str = this.f;
                this.n = str;
                a65 a65Var = this.c;
                if (a65Var != null) {
                    a65Var.a(str);
                }
            }
            ((zpb) view).setChecked(this.h);
            this.a.g3.O(true);
        } else if (view.isEnabled()) {
            ayb b = ayb.b(this.currentAccount);
            ArrayList arrayList = b.d;
            int i = fdcVar.d;
            if (i >= 0) {
                b.g();
                if (i < arrayList.size()) {
                    b.g();
                    this.h = false;
                    String str2 = ((TLRPC.TL_timezone) arrayList.get(fdcVar.d)).id;
                    this.n = str2;
                    a65 a65Var2 = this.c;
                    if (a65Var2 != null) {
                        a65Var2.a(str2);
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
        this.simpleActionBar.setTitle(ve6.M0(2131743761, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ls8(this, (byte) 20));
        rqa a = this.simpleActionBar.F().a(1, 2131232505);
        a.N();
        a.E0 = new b20(this, (byte) 23);
        a.setSearchFieldHint(ve6.M0(2131745556, null));
        FrameLayout frameLayout = new FrameLayout(context);
        tec tecVar = new tec(this, new g9b(this, (byte) 7), new yxb(this, (byte) 0), null);
        this.a = tecVar;
        tecVar.x1();
        this.a.setSectionsDrawBackground(true);
        frameLayout.addView(this.a, uxe.c(-1.0f, -1));
        this.a.setOnScrollListener(new w5b(this, (byte) 4));
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        this.b.setMinimumHeight(gl.M(500.0f));
        ne0 ne0Var = new ne0(context);
        ne0Var.getImageReceiver().A1 = false;
        ov6.d0(this.currentAccount).f2(ne0Var, "RestrictedEmoji", "🌖", "130_130");
        this.b.addView(ne0Var, uxe.t(130, 130, 49, 0, 42, 0, 12));
        TextView textView = new TextView(context);
        textView.setText(ve6.M0(2131743762, null));
        aub.X(textView, ctb.y6, this.resourceProvider);
        textView.setTextSize(1, 15.0f);
        this.b.addView(textView, uxe.t(-2, -2, 49, 0, 0, 0, 0));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        tec tecVar;
        oec oecVar;
        if (i == nr7.s3 && (tecVar = this.a) != null && (oecVar = tecVar.g3) != null) {
            oecVar.O(true);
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
    public final boolean onFragmentCreate() {
        String c = ayb.b(this.currentAccount).c();
        this.f = c;
        this.h = TextUtils.equals(c, this.n);
        getNotificationCenter().b(this, nr7.s3);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, nr7.s3);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
