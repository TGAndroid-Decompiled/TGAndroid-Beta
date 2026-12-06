package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashSet;
import java.util.TimeZone;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.NumberTextView;
public final class xk5 extends jhc {
    public final mkc e;
    public boolean n;
    public String r;
    public NumberTextView s;
    public t7 x;
    public pab y;
    public ArrayList f = s2e.a(new cm3(this, (byte) 18));
    public final ArrayList h = new ArrayList();
    public final HashSet w = new HashSet();

    public xk5(qt qtVar, mkc mkcVar) {
        this.e = mkcVar;
    }

    @Override
    public final void Z(ArrayList arrayList, hhc hhcVar) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeZone(TimeZone.getDefault());
        int i = 5;
        int i2 = 2;
        if (TextUtils.isEmpty(this.r)) {
            ArrayList arrayList2 = this.f;
            if (arrayList2 != null) {
                int i3 = 0;
                for (int size = arrayList2.size() - 1; size >= 0; size--) {
                    r11 r11Var = (r11) this.f.get(size);
                    calendar.setTimeInMillis(r11Var.b);
                    int i4 = calendar.get(5) + (calendar.get(2) * 100) + (calendar.get(1) * 10000);
                    if (i3 != i4) {
                        arrayList.add(yfc.s(fg6.u(r11Var.b / 1000, false)));
                        i3 = i4;
                    }
                    String str = this.r;
                    int i5 = db.b;
                    yfc L = yfc.L(db.class);
                    L.A = 3;
                    L.r = false;
                    L.I = r11Var;
                    L.n = str;
                    arrayList.add(L);
                }
            }
        } else {
            ArrayList arrayList3 = this.h;
            int size2 = arrayList3.size() - 1;
            int i6 = 0;
            while (size2 >= 0) {
                r11 r11Var2 = (r11) arrayList3.get(size2);
                calendar.setTimeInMillis(r11Var2.b);
                int i7 = calendar.get(i) + (calendar.get(i2) * 100) + (calendar.get(1) * 10000);
                if (i6 != i7) {
                    arrayList.add(yfc.s(fg6.u(r11Var2.b / 1000, false)));
                    i6 = i7;
                }
                String str2 = this.r;
                int i8 = db.b;
                yfc L2 = yfc.L(db.class);
                L2.A = 3;
                L2.r = false;
                L2.I = r11Var2;
                L2.n = str2;
                arrayList.add(L2);
                size2--;
                i = 5;
                i2 = 2;
            }
            if (this.n) {
                arrayList.add(yfc.p(32));
                arrayList.add(yfc.p(32));
                arrayList.add(yfc.p(32));
            }
        }
        if (!arrayList.isEmpty()) {
            arrayList.add(yfc.D(null));
        }
    }

    @Override
    public final CharSequence a0() {
        return fg6.M0(2131742420, null);
    }

    @Override
    public final void b0(yfc yfcVar, View view) {
        if (yfcVar.I(db.class) && !this.actionBar.C()) {
            finishFragment();
            this.e.a((r11) yfcVar.I);
        }
    }

    @Override
    public final boolean c0(yfc yfcVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        int i;
        this.fragmentView = super.createView(context);
        a aVar = this.actionBar;
        int i2 = svb.d6;
        qwb.h(i2, getResourceProvider(), aVar);
        this.actionBar.setActionModeColor(svb.x0(null, i2, false));
        this.actionBar.setBackButtonImage(2131231246);
        a aVar2 = this.actionBar;
        int i3 = svb.G6;
        qwb.l(aVar2, 5, i3, getResourceProvider());
        qwb.l(this.actionBar, 3, svb.z8, getResourceProvider());
        qwb.l(this.actionBar, 1, i3, getResourceProvider());
        qwb.b(this.actionBar, i3, getResourceProvider(), true);
        this.actionBar.setCastShadows(true);
        this.actionBar.setActionBarMenuOnItemClick(new jp2(this, (byte) 28));
        s6 u = this.actionBar.u(null);
        NumberTextView numberTextView = new NumberTextView(u.getContext());
        this.s = numberTextView;
        numberTextView.setTextSize(18);
        this.s.setTypeface(ul.o());
        this.s.setTextColor(getThemedColor(svb.y8));
        this.s.setOnTouchListener(new i12((byte) 11));
        u.addView(this.s, n0f.m(1.0f, 0, -1, 65, 0, 0));
        t7 b = this.actionBar.x().b(0, 2131232510, getResourceProvider());
        b.N();
        b.I = new fn0(this);
        this.x = b;
        b.setSearchFieldHint(fg6.M0(2131745509, null));
        this.x.setContentDescription(fg6.M0(2131745509, null));
        EditTextBoldCursor searchField = this.x.getSearchField();
        qwb.X(searchField, i3, getResourceProvider());
        qwb.D(searchField, svb.Hj, getResourceProvider());
        qwb.v(searchField, i3, getResourceProvider());
        pab pabVar = new pab(context, null, 1, null);
        this.y = pabVar;
        if (TextUtils.isEmpty(this.r)) {
            i = 2131742418;
        } else {
            i = 2131742417;
        }
        pabVar.d.setText(fg6.M0(i, null));
        this.y.e.setVisibility(8);
        this.y.e(false, false);
        this.y.setAnimateLayoutChange(true);
        ((FrameLayout) this.fragmentView).addView(this.y, n0f.c(-1.0f, -1));
        this.a.setEmptyView(this.y);
        this.a.j(new lq2(this, (byte) 21));
        return this.fragmentView;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (ul.B(getThemedColor(svb.d6)) > 0.721f) {
            return true;
        }
        return false;
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.setActionModeColor(svb.x0(null, svb.d6, false));
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
        try {
            NumberTextView numberTextView = this.s;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(svb.y8));
            }
            t7 t7Var = this.x;
            if (t7Var != null && t7Var.getSearchField() != null) {
                this.x.getSearchField().setCursorColor(getThemedColor(svb.G6));
            }
        } catch (Exception e2) {
            if4.g(e2, true);
        }
    }
}
