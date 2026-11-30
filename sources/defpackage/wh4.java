package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class wh4 extends ma9 {
    public final Context r;
    public final byte s;
    public final ci4 w;

    public wh4(ci4 ci4Var, Context context, int i) {
        this.w = ci4Var;
        this.r = context;
        this.s = i;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(ra9 ra9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        ci4 ci4Var = this.w;
        ArrayList arrayList = ci4Var.n;
        int i2 = 1;
        if (i >= arrayList.size()) {
            return 1;
        }
        int size = ((ArrayList) ci4Var.r.get(arrayList.get(i))).size();
        if (i == 0) {
            i2 = 0;
        }
        return size + i2;
    }

    @Override
    public final int P(int i, int i2) {
        if (i >= this.w.n.size()) {
            return 2;
        }
        if (i != 0 && i2 == 0) {
            return 0;
        }
        byte b = this.s;
        if (b != 2 && b != 4) {
            return 1;
        }
        return 3;
    }

    @Override
    public final int R() {
        ci4 ci4Var = this.w;
        ArrayList arrayList = ci4Var.n;
        int i = 0;
        if (arrayList.isEmpty()) {
            return 0;
        }
        int size = arrayList.size();
        if (!arrayList.isEmpty() && !ci4Var.O) {
            i = 1;
        }
        return size + i;
    }

    @Override
    public final View T(int i, View view) {
        ci4 ci4Var = this.w;
        ArrayList arrayList = ci4Var.n;
        if (view == null) {
            view = new p75(this.r, null);
            view.setBackgroundColor(xrb.w0(null, xrb.e7, false) & (-218103809));
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < arrayList.size()) {
            view.setAlpha(1.0f);
            p75 p75Var = (p75) view;
            p75Var.setText(xd6.e0(((a77) ((ArrayList) ci4Var.r.get((String) arrayList.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, ub9 ub9Var) {
        if (i != 0 && i2 == 0) {
            return false;
        }
        return true;
    }

    @Override
    public final void W(int i, int i2, ub9 ub9Var) {
        boolean z;
        boolean z2;
        ci4 ci4Var = this.w;
        ArrayList arrayList = ci4Var.n;
        int i3 = ub9Var.f;
        View view = ub9Var.a;
        if (i3 != 2) {
            ArrayList arrayList2 = (ArrayList) ci4Var.r.get((String) arrayList.get(i));
            int i4 = ub9Var.f;
            boolean z3 = false;
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 == 3) {
                        if (i != 0) {
                            i2--;
                        }
                        oia oiaVar = (oia) view;
                        a77 a77Var = (a77) arrayList2.get(i2);
                        if (oiaVar.getMessage() != null && oiaVar.getMessage().e1() == a77Var.e1()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && ci4Var.N)) {
                            z3 = true;
                        }
                        oiaVar.f(a77Var, z3);
                        oiaVar.getViewTreeObserver().addOnPreDrawListener(new x32(this, oiaVar, a77Var, z2, (byte) 3));
                        return;
                    }
                    return;
                }
                if (i != 0) {
                    i2--;
                }
                sia siaVar = (sia) view;
                a77 a77Var2 = (a77) arrayList2.get(i2);
                if (siaVar.getMessage() != null && siaVar.getMessage().e1() == a77Var2.e1()) {
                    z = false;
                    z3 = true;
                } else {
                    z = false;
                }
                if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && ci4Var.N)) {
                    z = true;
                }
                siaVar.c(a77Var2, z);
                siaVar.getViewTreeObserver().addOnPreDrawListener(new x32(this, siaVar, a77Var2, z3, (byte) 2));
                return;
            }
            ((p75) view).setText(xd6.e0(((a77) arrayList2.get(0)).k.date, false));
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        FrameLayout p75Var;
        FrameLayout frameLayout;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    frameLayout = new vh4(this, context);
                } else {
                    ul4 ul4Var = new ul4(context, null);
                    byte b = this.s;
                    if (b != 2 && b != 4) {
                        ul4Var.setViewType(3);
                    } else {
                        ul4Var.setViewType(4);
                    }
                    ul4Var.setIsSingleCell(true);
                    frameLayout = ul4Var;
                }
                return uv6.h(frameLayout, frameLayout, -1, -2);
            }
            p75Var = new sia(2, null, context);
        } else {
            p75Var = new p75(context, null);
        }
        frameLayout = p75Var;
        return uv6.h(frameLayout, frameLayout, -1, -2);
    }
}
