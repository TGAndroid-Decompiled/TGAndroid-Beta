package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class zj4 extends od9 {
    public final Context r;
    public final byte s;
    public final ek4 w;

    public zj4(ek4 ek4Var, Context context, int i) {
        this.w = ek4Var;
        this.r = context;
        this.s = i;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(td9 td9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        ek4 ek4Var = this.w;
        ArrayList arrayList = ek4Var.n;
        int i2 = 1;
        if (i >= arrayList.size()) {
            return 1;
        }
        int size = ((ArrayList) ek4Var.r.get(arrayList.get(i))).size();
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
        ek4 ek4Var = this.w;
        ArrayList arrayList = ek4Var.n;
        int i = 0;
        if (arrayList.isEmpty()) {
            return 0;
        }
        int size = arrayList.size();
        if (!arrayList.isEmpty() && !ek4Var.O) {
            i = 1;
        }
        return size + i;
    }

    @Override
    public final View T(int i, View view) {
        ek4 ek4Var = this.w;
        ArrayList arrayList = ek4Var.n;
        if (view == null) {
            view = new q95(this.r, null);
            view.setBackgroundColor(lvb.w0(null, lvb.e7, false) & (-218103809));
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < arrayList.size()) {
            view.setAlpha(1.0f);
            q95 q95Var = (q95) view;
            q95Var.setText(ag6.e0(((e97) ((ArrayList) ek4Var.r.get((String) arrayList.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, ue9 ue9Var) {
        if (i != 0 && i2 == 0) {
            return false;
        }
        return true;
    }

    @Override
    public final void W(int i, int i2, ue9 ue9Var) {
        boolean z;
        boolean z2;
        ek4 ek4Var = this.w;
        ArrayList arrayList = ek4Var.n;
        int i3 = ue9Var.f;
        View view = ue9Var.a;
        if (i3 != 2) {
            ArrayList arrayList2 = (ArrayList) ek4Var.r.get((String) arrayList.get(i));
            int i4 = ue9Var.f;
            boolean z3 = false;
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 == 3) {
                        if (i != 0) {
                            i2--;
                        }
                        qla qlaVar = (qla) view;
                        e97 e97Var = (e97) arrayList2.get(i2);
                        if (qlaVar.getMessage() != null && qlaVar.getMessage().f1() == e97Var.f1()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && ek4Var.N)) {
                            z3 = true;
                        }
                        qlaVar.f(e97Var, z3);
                        qlaVar.getViewTreeObserver().addOnPreDrawListener(new a52(this, qlaVar, e97Var, z2, (byte) 3));
                        return;
                    }
                    return;
                }
                if (i != 0) {
                    i2--;
                }
                vla vlaVar = (vla) view;
                e97 e97Var2 = (e97) arrayList2.get(i2);
                if (vlaVar.getMessage() != null && vlaVar.getMessage().f1() == e97Var2.f1()) {
                    z = false;
                    z3 = true;
                } else {
                    z = false;
                }
                if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && ek4Var.N)) {
                    z = true;
                }
                vlaVar.c(e97Var2, z);
                vlaVar.getViewTreeObserver().addOnPreDrawListener(new a52(this, vlaVar, e97Var2, z3, (byte) 2));
                return;
            }
            ((q95) view).setText(ag6.e0(((e97) arrayList2.get(0)).k.date, false));
        }
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        FrameLayout q95Var;
        FrameLayout frameLayout;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    frameLayout = new yj4(this, context);
                } else {
                    vn4 vn4Var = new vn4(context, null);
                    byte b = this.s;
                    if (b != 2 && b != 4) {
                        vn4Var.setViewType(3);
                    } else {
                        vn4Var.setViewType(4);
                    }
                    vn4Var.setIsSingleCell(true);
                    frameLayout = vn4Var;
                }
                return wx6.h(frameLayout, frameLayout, -1, -2);
            }
            q95Var = new vla(2, null, context);
        } else {
            q95Var = new q95(context, null);
        }
        frameLayout = q95Var;
        return wx6.h(frameLayout, frameLayout, -1, -2);
    }
}
