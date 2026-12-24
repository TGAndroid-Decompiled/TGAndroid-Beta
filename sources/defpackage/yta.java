package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class yta extends wh9 {
    public final Context r;
    public final kua s;

    public yta(kua kuaVar, Context context) {
        this.s = kuaVar;
        this.r = context;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(bi9 bi9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        zta[] ztaVarArr = this.s.f1;
        int i2 = 1;
        if ((ztaVarArr[3].c.size() == 0 && !ztaVarArr[3].g) || i >= ztaVarArr[3].c.size()) {
            return 1;
        }
        zta ztaVar = ztaVarArr[3];
        int size = ((ArrayList) ztaVar.d.get(ztaVar.c.get(i))).size();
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
        zta[] ztaVarArr = this.s.f1;
        if (ztaVarArr[3].c.size() == 0 && !ztaVarArr[3].g) {
            return 5;
        }
        if (i < ztaVarArr[3].c.size()) {
            if (i != 0 && i2 == 0) {
                return 3;
            }
            return 4;
        }
        return 6;
    }

    @Override
    public final int R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yta.R():int");
    }

    @Override
    public final View T(int i, View view) {
        kua kuaVar = this.s;
        zta[] ztaVarArr = kuaVar.f1;
        if (view == null) {
            view = new ec5(28, kuaVar.r1, this.r);
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < ztaVarArr[3].c.size()) {
            view.setAlpha(1.0f);
            ((ec5) view).setText(wi6.e0(((fc7) ((ArrayList) ztaVarArr[3].d.get((String) ztaVarArr[3].c.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, cj9 cj9Var) {
        zta[] ztaVarArr = this.s.f1;
        if (ztaVarArr[3].c.size() != 0 || ztaVarArr[3].g) {
            if (i != 0 && i2 == 0) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void W(int i, int i2, cj9 cj9Var) {
        boolean z;
        char c;
        kua kuaVar = this.s;
        zta[] ztaVarArr = kuaVar.f1;
        int i3 = cj9Var.f;
        View view = cj9Var.a;
        if (i3 != 6 && i3 != 5) {
            ArrayList arrayList = (ArrayList) ztaVarArr[3].d.get((String) ztaVarArr[3].c.get(i));
            int i4 = cj9Var.f;
            boolean z2 = false;
            if (i4 != 3) {
                if (i4 == 4) {
                    if (i != 0) {
                        i2--;
                    }
                    if ((view instanceof mqa) && i2 >= 0 && i2 < arrayList.size()) {
                        mqa mqaVar = (mqa) view;
                        fc7 fc7Var = (fc7) arrayList.get(i2);
                        if (i2 == arrayList.size() - 1 && (i != ztaVarArr[3].c.size() - 1 || !ztaVarArr[3].g)) {
                            z = false;
                        } else {
                            z = true;
                        }
                        mqaVar.E = z;
                        mqaVar.e();
                        mqaVar.c0 = fc7Var;
                        mqaVar.requestLayout();
                        if (kuaVar.o1) {
                            SparseArray[] sparseArrayArr = kuaVar.P0;
                            if (fc7.E0(fc7Var.k) == kuaVar.Z0) {
                                c = 0;
                            } else {
                                c = 1;
                            }
                            if (sparseArrayArr[c].indexOfKey(fc7Var.i1()) >= 0) {
                                z2 = true;
                            }
                            mqaVar.f(z2, !kuaVar.R0);
                            return;
                        }
                        mqaVar.f(false, !kuaVar.R0);
                        return;
                    }
                    return;
                }
                return;
            }
            fc7 fc7Var2 = (fc7) arrayList.get(0);
            if (view instanceof ec5) {
                ((ec5) view).setText(wi6.e0(fc7Var2.k.date, false));
            }
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        ec5 ec5Var;
        kua kuaVar = this.s;
        k0c k0cVar = kuaVar.r1;
        Context context = this.r;
        if (i != 3) {
            if (i != 4) {
                if (i != 5) {
                    po4 po4Var = new po4(context, k0cVar);
                    po4Var.setIsSingleCell(true);
                    po4Var.x = false;
                    po4Var.setViewType(5);
                    ec5Var = po4Var;
                } else {
                    wi G = kua.G(3, kuaVar.Z0, k0cVar, context);
                    G.setLayoutParams(new oi9(-1, -1));
                    return new cj9(G);
                }
            } else {
                mqa mqaVar = new mqa(0, k0cVar, context);
                mqaVar.setDelegate(kuaVar.G1);
                ec5Var = mqaVar;
            }
        } else {
            ec5Var = new ec5(28, k0cVar, context);
        }
        return j47.h(ec5Var, ec5Var, -1, -2);
    }
}
