package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class wi4 extends lb9 {
    public final Context r;
    public final vi4 s = new vi4(this);
    public final zi4 w;

    public wi4(zi4 zi4Var, Context context) {
        this.w = zi4Var;
        this.r = context;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(qb9 qb9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        zi4 zi4Var = this.w;
        ArrayList arrayList = zi4Var.n;
        int i2 = 1;
        if (i >= arrayList.size()) {
            return 1;
        }
        int size = ((ArrayList) zi4Var.r.get(arrayList.get(i))).size();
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
        zi4 zi4Var = this.w;
        ArrayList arrayList = zi4Var.n;
        int i = 0;
        if (zi4Var.f.isEmpty() || (arrayList.isEmpty() && zi4Var.N)) {
            return 0;
        }
        int size = arrayList.size();
        if (!arrayList.isEmpty() && !zi4Var.O) {
            i = 1;
        }
        return size + i;
    }

    @Override
    public final View T(int i, View view) {
        zi4 zi4Var = this.w;
        ArrayList arrayList = zi4Var.n;
        if (view == null) {
            view = new m85(this.r, null);
            view.setBackgroundColor(zsb.w0(null, zsb.e7, false) & (-218103809));
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < arrayList.size()) {
            view.setAlpha(1.0f);
            ((m85) view).setText(ue6.e0(((z77) ((ArrayList) zi4Var.r.get((String) arrayList.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, vc9 vc9Var) {
        return true;
    }

    @Override
    public final void W(int i, int i2, vc9 vc9Var) {
        boolean z;
        zi4 zi4Var = this.w;
        ArrayList arrayList = zi4Var.n;
        int i3 = vc9Var.f;
        View view = vc9Var.a;
        if (i3 != 2) {
            ArrayList arrayList2 = (ArrayList) zi4Var.r.get((String) arrayList.get(i));
            int i4 = vc9Var.f;
            boolean z2 = false;
            if (i4 != 0) {
                if (i4 == 1) {
                    if (i != 0) {
                        i2--;
                    }
                    xja xjaVar = (xja) view;
                    z77 z77Var = (z77) arrayList2.get(i2);
                    if (xjaVar.getMessage() != null && xjaVar.getMessage().e1() == z77Var.e1()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && zi4Var.N)) {
                        z2 = true;
                    }
                    xjaVar.E = z2;
                    xjaVar.e();
                    xjaVar.c0 = z77Var;
                    xjaVar.requestLayout();
                    xjaVar.getViewTreeObserver().addOnPreDrawListener(new n42(this, xjaVar, z77Var, z, (byte) 4));
                    return;
                }
                return;
            }
            ((m85) view).setText(ue6.e0(((z77) arrayList2.get(0)).k.date, false));
        }
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        m85 m85Var;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                rm4 rm4Var = new rm4(context, null);
                rm4Var.setViewType(5);
                rm4Var.setIsSingleCell(true);
                m85Var = rm4Var;
            } else {
                xja xjaVar = new xja(1, null, context);
                xjaVar.setDelegate(this.s);
                m85Var = xjaVar;
            }
        } else {
            m85Var = new m85(context, null);
        }
        return rw6.h(m85Var, m85Var, -1, -2);
    }
}
