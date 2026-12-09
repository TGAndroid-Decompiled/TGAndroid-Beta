package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class yqa extends cf9 {
    public final Context r;
    public final kra s;

    public yqa(kra kraVar, Context context) {
        this.s = kraVar;
        this.r = context;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(hf9 hf9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        zqa[] zqaVarArr = this.s.w1;
        int i2 = 1;
        if ((zqaVarArr[3].c.size() == 0 && !zqaVarArr[3].g) || i >= zqaVarArr[3].c.size()) {
            return 1;
        }
        zqa zqaVar = zqaVarArr[3];
        int size = ((ArrayList) zqaVar.d.get(zqaVar.c.get(i))).size();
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
        zqa[] zqaVarArr = this.s.w1;
        if (zqaVarArr[3].c.size() == 0 && !zqaVarArr[3].g) {
            return 5;
        }
        if (i < zqaVarArr[3].c.size()) {
            if (i != 0 && i2 == 0) {
                return 3;
            }
            return 4;
        }
        return 6;
    }

    @Override
    public final int R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yqa.R():int");
    }

    @Override
    public final View T(int i, View view) {
        kra kraVar = this.s;
        zqa[] zqaVarArr = kraVar.w1;
        if (view == null) {
            view = new bb5(28, kraVar.I1, this.r);
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < zqaVarArr[3].c.size()) {
            view.setAlpha(1.0f);
            ((bb5) view).setText(kh6.e0(((pa7) ((ArrayList) zqaVarArr[3].d.get((String) zqaVarArr[3].c.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, ig9 ig9Var) {
        zqa[] zqaVarArr = this.s.w1;
        if (zqaVarArr[3].c.size() != 0 || zqaVarArr[3].g) {
            if (i != 0 && i2 == 0) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void W(int i, int i2, ig9 ig9Var) {
        boolean z;
        char c;
        kra kraVar = this.s;
        zqa[] zqaVarArr = kraVar.w1;
        int i3 = ig9Var.f;
        View view = ig9Var.a;
        if (i3 != 6 && i3 != 5) {
            ArrayList arrayList = (ArrayList) zqaVarArr[3].d.get((String) zqaVarArr[3].c.get(i));
            int i4 = ig9Var.f;
            boolean z2 = false;
            if (i4 != 3) {
                if (i4 == 4) {
                    if (i != 0) {
                        i2--;
                    }
                    if ((view instanceof gna) && i2 >= 0 && i2 < arrayList.size()) {
                        gna gnaVar = (gna) view;
                        pa7 pa7Var = (pa7) arrayList.get(i2);
                        if (i2 == arrayList.size() - 1 && (i != zqaVarArr[3].c.size() - 1 || !zqaVarArr[3].g)) {
                            z = false;
                        } else {
                            z = true;
                        }
                        gnaVar.E = z;
                        gnaVar.e();
                        gnaVar.c0 = pa7Var;
                        gnaVar.requestLayout();
                        if (kraVar.F1) {
                            SparseArray[] sparseArrayArr = kraVar.c1;
                            if (pa7.B0(pa7Var.k) == kraVar.m1) {
                                c = 0;
                            } else {
                                c = 1;
                            }
                            if (sparseArrayArr[c].indexOfKey(pa7Var.f1()) >= 0) {
                                z2 = true;
                            }
                            gnaVar.f(z2, !kraVar.e1);
                            return;
                        }
                        gnaVar.f(false, !kraVar.e1);
                        return;
                    }
                    return;
                }
                return;
            }
            pa7 pa7Var2 = (pa7) arrayList.get(0);
            if (view instanceof bb5) {
                ((bb5) view).setText(kh6.e0(pa7Var2.k.date, false));
            }
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        bb5 bb5Var;
        kra kraVar = this.s;
        iwb iwbVar = kraVar.I1;
        Context context = this.r;
        if (i != 3) {
            if (i != 4) {
                if (i != 5) {
                    bo4 bo4Var = new bo4(context, iwbVar);
                    bo4Var.setIsSingleCell(true);
                    bo4Var.x = false;
                    bo4Var.setViewType(5);
                    bb5Var = bo4Var;
                } else {
                    wi H = kra.H(3, kraVar.m1, iwbVar, context);
                    H.setLayoutParams(new uf9(-1, -1));
                    return new ig9(H);
                }
            } else {
                gna gnaVar = new gna(0, iwbVar, context);
                gnaVar.setDelegate(kraVar.Y1);
                bb5Var = gnaVar;
            }
        } else {
            bb5Var = new bb5(28, iwbVar, context);
        }
        return j07.h(bb5Var, bb5Var, -1, -2);
    }
}
