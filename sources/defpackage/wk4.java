package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class wk4 extends bg9 {
    public final Context r;
    public final vk4 s = new vk4(this);
    public final zk4 w;

    public wk4(zk4 zk4Var, Context context) {
        this.w = zk4Var;
        this.r = context;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(gg9 gg9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        zk4 zk4Var = this.w;
        ArrayList arrayList = zk4Var.n;
        int i2 = 1;
        if (i >= arrayList.size()) {
            return 1;
        }
        int size = ((ArrayList) zk4Var.r.get(arrayList.get(i))).size();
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
        zk4 zk4Var = this.w;
        ArrayList arrayList = zk4Var.n;
        int i = 0;
        if (zk4Var.f.isEmpty() || (arrayList.isEmpty() && zk4Var.N)) {
            return 0;
        }
        int size = arrayList.size();
        if (!arrayList.isEmpty() && !zk4Var.O) {
            i = 1;
        }
        return size + i;
    }

    @Override
    public final View T(int i, View view) {
        zk4 zk4Var = this.w;
        ArrayList arrayList = zk4Var.n;
        if (view == null) {
            view = new yb5(this.r, null);
            view.setBackgroundColor(gyb.v0(null, gyb.Y6, false) & (-218103809));
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < arrayList.size()) {
            view.setAlpha(1.0f);
            ((yb5) view).setText(ki6.e0(((db7) ((ArrayList) zk4Var.r.get((String) arrayList.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, hh9 hh9Var) {
        return true;
    }

    @Override
    public final void W(int i, int i2, hh9 hh9Var) {
        boolean z;
        zk4 zk4Var = this.w;
        ArrayList arrayList = zk4Var.n;
        int i3 = hh9Var.f;
        View view = hh9Var.a;
        if (i3 != 2) {
            ArrayList arrayList2 = (ArrayList) zk4Var.r.get((String) arrayList.get(i));
            int i4 = hh9Var.f;
            boolean z2 = false;
            if (i4 != 0) {
                if (i4 == 1) {
                    if (i != 0) {
                        i2--;
                    }
                    ooa ooaVar = (ooa) view;
                    db7 db7Var = (db7) arrayList2.get(i2);
                    if (ooaVar.getMessage() != null && ooaVar.getMessage().f1() == db7Var.f1()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && zk4Var.N)) {
                        z2 = true;
                    }
                    ooaVar.E = z2;
                    ooaVar.e();
                    ooaVar.c0 = db7Var;
                    ooaVar.requestLayout();
                    ooaVar.getViewTreeObserver().addOnPreDrawListener(new f52(this, ooaVar, db7Var, z, (byte) 4));
                    return;
                }
                return;
            }
            ((yb5) view).setText(ki6.e0(((db7) arrayList2.get(0)).k.date, false));
        }
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        yb5 yb5Var;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                ro4 ro4Var = new ro4(context, null);
                ro4Var.setViewType(5);
                ro4Var.setIsSingleCell(true);
                yb5Var = ro4Var;
            } else {
                ooa ooaVar = new ooa(1, null, context);
                ooaVar.setDelegate(this.s);
                yb5Var = ooaVar;
            }
        } else {
            yb5Var = new yb5(context, null);
        }
        return g37.h(yb5Var, yb5Var, -1, -2);
    }
}
