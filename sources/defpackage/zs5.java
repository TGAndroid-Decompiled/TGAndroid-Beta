package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.TimeZone;
public final class zs5 extends uuc {
    public final kyc e;
    public ArrayList f = sie.a(new lq3(this, (byte) 19));
    public final ArrayList h = new ArrayList();
    public boolean n;
    public String r;
    public c5b s;
    public omb w;

    public zs5(zu zuVar, kyc kycVar) {
        this.e = kycVar;
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        View createView = super.createView(context);
        this.fragmentView = createView;
        n9c.h(l8c.U6, getResourceProvider(), createView);
        this.a.z1();
        b5b E = this.simpleActionBar.E();
        getResourceProvider();
        c5b a = E.a(0, 2131232517);
        a.N();
        a.H0 = new cp0(this);
        this.s = a;
        a.setSearchFieldHint(xo6.M0(2131745395, null));
        this.s.setContentDescription(xo6.M0(2131745395, null));
        omb ombVar = new omb(context, null, 1, null);
        this.w = ombVar;
        if (TextUtils.isEmpty(this.r)) {
            i = 2131742261;
        } else {
            i = 2131742260;
        }
        ombVar.d.setText(xo6.M0(i, null));
        this.w.e.setVisibility(8);
        this.w.e(false, false);
        this.w.setAnimateLayoutChange(true);
        ((FrameLayout) this.fragmentView).addView(this.w, mgf.c(-1.0f, -1));
        this.a.setEmptyView(this.w);
        this.a.l(new bt2(this, (byte) 23));
        return this.fragmentView;
    }

    @Override
    public final void g0(ArrayList arrayList, suc sucVar) {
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
                    n31 n31Var = (n31) this.f.get(size);
                    calendar.setTimeInMillis(n31Var.b);
                    int i4 = calendar.get(i) + (calendar.get(i2) * 100) + (calendar.get(1) * 10000);
                    if (i3 != i4) {
                        if (i3 != 0) {
                            arrayList.add(htc.E(null));
                        }
                        arrayList.add(htc.v(xo6.u(n31Var.b / 1000, false)));
                        i3 = i4;
                    }
                    String str = this.r;
                    int i5 = eb.b;
                    htc M = htc.M(eb.class);
                    M.A = 3;
                    M.r = false;
                    M.I = n31Var;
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
                n31 n31Var2 = (n31) arrayList3.get(size2);
                calendar.setTimeInMillis(n31Var2.b);
                int i7 = calendar.get(5) + (calendar.get(2) * 100) + (calendar.get(1) * 10000);
                if (i6 != i7) {
                    if (i6 != 0) {
                        arrayList.add(htc.E(null));
                    }
                    arrayList.add(htc.v(xo6.u(n31Var2.b / 1000, false)));
                    i6 = i7;
                }
                String str2 = this.r;
                int i8 = eb.b;
                htc M2 = htc.M(eb.class);
                M2.A = 3;
                M2.r = false;
                M2.I = n31Var2;
                M2.n = str2;
                arrayList.add(M2);
            }
            if (this.n) {
                arrayList.add(htc.p(32));
                arrayList.add(htc.p(32));
                arrayList.add(htc.p(32));
            }
        }
        if (!arrayList.isEmpty()) {
            arrayList.add(htc.E(null));
        }
    }

    @Override
    public final uo9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final CharSequence h0() {
        return xo6.M0(2131742263, null);
    }

    @Override
    public final void i0(htc htcVar, View view) {
        if (htcVar.J(eb.class)) {
            finishFragment();
            this.e.a((n31) htcVar.I);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean j0(htc htcVar, View view) {
        return false;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
