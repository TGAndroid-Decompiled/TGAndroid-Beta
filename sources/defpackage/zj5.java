package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.TimeZone;
public final class zj5 extends mgf {
    public final yjf e;
    public ArrayList f = p4h.a(new ol3(this, (byte) 19));
    public final ArrayList h = new ArrayList();
    public boolean n;
    public String r;
    public woa s;
    public r5b w;

    public zj5(ku kuVar, yjf yjfVar) {
        this.e = yjfVar;
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        View createView = super.createView(context);
        this.fragmentView = createView;
        bwe.h(ave.U6, getResourceProvider(), createView);
        this.a.z1();
        voa E = this.simpleActionBar.E();
        getResourceProvider();
        woa a = E.a(0, 2131232517);
        a.O();
        a.H0 = new wn0(this);
        this.s = a;
        a.setSearchFieldHint(rf6.M0(2131745365, null));
        this.s.setContentDescription(rf6.M0(2131745365, null));
        r5b r5bVar = new r5b(context, null, 1, null);
        this.w = r5bVar;
        if (TextUtils.isEmpty(this.r)) {
            i = 2131742227;
        } else {
            i = 2131742226;
        }
        r5bVar.d.setText(rf6.M0(i, null));
        this.w.e.setVisibility(8);
        this.w.e(false, false);
        this.w.setAnimateLayoutChange(true);
        ((FrameLayout) this.fragmentView).addView(this.w, g2i.c(-1.0f, -1));
        this.a.setEmptyView(this.w);
        this.a.l(new qo2(this, (byte) 24));
        return this.fragmentView;
    }

    @Override
    public final void e0(ArrayList arrayList, kgf kgfVar) {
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
                    u11 u11Var = (u11) this.f.get(size);
                    calendar.setTimeInMillis(u11Var.b);
                    int i4 = calendar.get(i) + (calendar.get(i2) * 100) + (calendar.get(1) * 10000);
                    if (i3 != i4) {
                        if (i3 != 0) {
                            arrayList.add(aff.E(null));
                        }
                        arrayList.add(aff.v(rf6.u(u11Var.b / 1000, false)));
                        i3 = i4;
                    }
                    String str = this.r;
                    int i5 = eb.b;
                    aff M = aff.M(eb.class);
                    M.A = 3;
                    M.r = false;
                    M.I = u11Var;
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
                u11 u11Var2 = (u11) arrayList3.get(size2);
                calendar.setTimeInMillis(u11Var2.b);
                int i7 = calendar.get(5) + (calendar.get(2) * 100) + (calendar.get(1) * 10000);
                if (i6 != i7) {
                    if (i6 != 0) {
                        arrayList.add(aff.E(null));
                    }
                    arrayList.add(aff.v(rf6.u(u11Var2.b / 1000, false)));
                    i6 = i7;
                }
                String str2 = this.r;
                int i8 = eb.b;
                aff M2 = aff.M(eb.class);
                M2.A = 3;
                M2.r = false;
                M2.I = u11Var2;
                M2.n = str2;
                arrayList.add(M2);
            }
            if (this.n) {
                arrayList.add(aff.p(32));
                arrayList.add(aff.p(32));
                arrayList.add(aff.p(32));
            }
        }
        if (!arrayList.isEmpty()) {
            arrayList.add(aff.E(null));
        }
    }

    @Override
    public final CharSequence f0() {
        return rf6.M0(2131742229, null);
    }

    @Override
    public final rb9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final void i0(aff affVar, View view) {
        if (affVar.J(eb.class)) {
            finishFragment();
            this.e.a((u11) affVar.I);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean j0(aff affVar, View view) {
        return false;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
