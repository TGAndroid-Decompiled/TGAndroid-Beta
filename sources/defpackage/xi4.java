package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class xi4 extends ob9 {
    public final Context r;
    public final wi4 s = new wi4(this);
    public final aj4 w;

    public xi4(aj4 aj4Var, Context context) {
        this.w = aj4Var;
        this.r = context;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(tb9 tb9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        aj4 aj4Var = this.w;
        ArrayList arrayList = aj4Var.n;
        int i2 = 1;
        if (i >= arrayList.size()) {
            return 1;
        }
        int size = ((ArrayList) aj4Var.r.get(arrayList.get(i))).size();
        if (i == 0) {
            i2 = 0;
        }
        return size + i2;
    }

    @Override
    public final Object O(int i, int i2) {
        return null;
    }

    @Override
    public final int P(int i, int i2) {
        if (i < this.w.n.size()) {
            if (i != 0 && i2 == 0) {
                return 0;
            }
            return 1;
        }
        return 2;
    }

    @Override
    public final int R() {
        aj4 aj4Var = this.w;
        ArrayList arrayList = aj4Var.n;
        int i = 0;
        if (aj4Var.f.isEmpty() || (arrayList.isEmpty() && aj4Var.N)) {
            return 0;
        }
        int size = arrayList.size();
        if (!arrayList.isEmpty() && !aj4Var.O) {
            i = 1;
        }
        return size + i;
    }

    @Override
    public final View T(int i, View view) {
        aj4 aj4Var = this.w;
        ArrayList arrayList = aj4Var.n;
        if (view == null) {
            view = new n85(this.r, null);
            view.setBackgroundColor(ctb.w0(null, ctb.e7, false) & (-218103809));
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < arrayList.size()) {
            view.setAlpha(1.0f);
            ((n85) view).setText(ve6.e0(((a87) ((ArrayList) aj4Var.r.get((String) arrayList.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, yc9 yc9Var) {
        return true;
    }

    @Override
    public final void W(int i, int i2, yc9 yc9Var) {
        boolean z;
        aj4 aj4Var = this.w;
        ArrayList arrayList = aj4Var.n;
        int i3 = yc9Var.f;
        View view = yc9Var.a;
        if (i3 != 2) {
            ArrayList arrayList2 = (ArrayList) aj4Var.r.get((String) arrayList.get(i));
            int i4 = yc9Var.f;
            boolean z2 = false;
            if (i4 != 0) {
                if (i4 == 1) {
                    if (i != 0) {
                        i2--;
                    }
                    aka akaVar = (aka) view;
                    a87 a87Var = (a87) arrayList2.get(i2);
                    if (akaVar.getMessage() != null && akaVar.getMessage().e1() == a87Var.e1()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && aj4Var.N)) {
                        z2 = true;
                    }
                    akaVar.E = z2;
                    akaVar.e();
                    akaVar.c0 = a87Var;
                    akaVar.requestLayout();
                    akaVar.getViewTreeObserver().addOnPreDrawListener(new n42(this, akaVar, a87Var, z, (byte) 4));
                    return;
                }
                return;
            }
            ((n85) view).setText(ve6.e0(((a87) arrayList2.get(0)).k.date, false));
        }
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        n85 n85Var;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                sm4 sm4Var = new sm4(context, null);
                sm4Var.setViewType(5);
                sm4Var.setIsSingleCell(true);
                n85Var = sm4Var;
            } else {
                aka akaVar = new aka(1, null, context);
                akaVar.setDelegate(this.s);
                n85Var = akaVar;
            }
        } else {
            n85Var = new n85(context, null);
        }
        return sw6.h(n85Var, n85Var, -1, -2);
    }
}
