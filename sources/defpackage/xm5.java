package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.TimeZone;
public final class xm5 extends tjc {
    public final xmc e;
    public ArrayList f = g5e.a(new bi3(this, (byte) 20));
    public final ArrayList h = new ArrayList();
    public boolean n;
    public String r;
    public iva s;
    public wcb w;

    public xm5(xt xtVar, xmc xmcVar) {
        this.e = xmcVar;
    }

    @Override
    public final void a0(ArrayList arrayList, rjc rjcVar) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeZone(TimeZone.getDefault());
        int i = 5;
        int i2 = 2;
        if (TextUtils.isEmpty(this.r)) {
            ArrayList arrayList2 = this.f;
            if (arrayList2 != null) {
                int size = arrayList2.size() - 1;
                int i3 = 0;
                while (size >= 0) {
                    w11 w11Var = (w11) this.f.get(size);
                    calendar.setTimeInMillis(w11Var.b);
                    int i4 = calendar.get(i) + (calendar.get(i2) * 100) + (calendar.get(1) * 10000);
                    if (i3 != i4) {
                        if (i3 != 0) {
                            arrayList.add(gic.E(null));
                        }
                        arrayList.add(gic.v(hi6.u(w11Var.b / 1000, false)));
                        i3 = i4;
                    }
                    String str = this.r;
                    int i5 = eb.b;
                    gic M = gic.M(eb.class);
                    M.A = 3;
                    M.r = false;
                    M.I = w11Var;
                    M.n = str;
                    arrayList.add(M);
                    size--;
                    i = 5;
                    i2 = 2;
                }
            }
        } else {
            ArrayList arrayList3 = this.h;
            int i6 = 0;
            for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
                w11 w11Var2 = (w11) arrayList3.get(size2);
                calendar.setTimeInMillis(w11Var2.b);
                int i7 = calendar.get(5) + (calendar.get(2) * 100) + (calendar.get(1) * 10000);
                if (i6 != i7) {
                    if (i6 != 0) {
                        arrayList.add(gic.E(null));
                    }
                    arrayList.add(gic.v(hi6.u(w11Var2.b / 1000, false)));
                    i6 = i7;
                }
                String str2 = this.r;
                int i8 = eb.b;
                gic M2 = gic.M(eb.class);
                M2.A = 3;
                M2.r = false;
                M2.I = w11Var2;
                M2.n = str2;
                arrayList.add(M2);
            }
            if (this.n) {
                arrayList.add(gic.p(32));
                arrayList.add(gic.p(32));
                arrayList.add(gic.p(32));
            }
        }
        if (!arrayList.isEmpty()) {
            arrayList.add(gic.E(null));
        }
    }

    @Override
    public final CharSequence b0() {
        return hi6.M0(2131742377, null);
    }

    @Override
    public final void c0(gic gicVar, View view) {
        if (gicVar.J(eb.class)) {
            finishFragment();
            this.e.a((w11) gicVar.I);
        }
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        View createView = super.createView(context);
        this.fragmentView = createView;
        ezb.h(cyb.U6, getResourceProvider(), createView);
        this.a.y1();
        hva D = this.simpleActionBar.D();
        getResourceProvider();
        iva a = D.a(0, 2131232512);
        a.N();
        a.E0 = new ln0(this);
        this.s = a;
        a.setSearchFieldHint(hi6.M0(2131745476, null));
        this.s.setContentDescription(hi6.M0(2131745476, null));
        wcb wcbVar = new wcb(context, null, 1, null);
        this.w = wcbVar;
        if (TextUtils.isEmpty(this.r)) {
            i = 2131742375;
        } else {
            i = 2131742374;
        }
        wcbVar.d.setText(hi6.M0(i, null));
        this.w.e.setVisibility(8);
        this.w.e(false, false);
        this.w.setAnimateLayoutChange(true);
        ((FrameLayout) this.fragmentView).addView(this.w, h3f.c(-1.0f, -1));
        this.a.setEmptyView(this.w);
        this.a.k(new br2(this, (byte) 22));
        return this.fragmentView;
    }

    @Override
    public final boolean d0(gic gicVar, View view) {
        return false;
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
