package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class xqa extends pe9 {
    public final Context c;
    public final byte d;
    public boolean e;
    public final kra f;

    public xqa(kra kraVar, Context context, int i) {
        this.f = kraVar;
        this.c = context;
        this.d = i;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        return true;
    }

    @Override
    public final String F(int i) {
        ArrayList arrayList = this.f.w1[this.d].e;
        if (!arrayList.isEmpty()) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (i <= ((kqa) arrayList.get(i2)).b) {
                    return ((kqa) arrayList.get(i2)).a;
                }
            }
            return ((kqa) k10.g(1, arrayList)).a;
        }
        return "";
    }

    @Override
    public final void G(hf9 hf9Var, float f, int[] iArr) {
        int measuredHeight = hf9Var.getChildAt(0).getMeasuredHeight();
        float e = f * ((e() * measuredHeight) - (hf9Var.getMeasuredHeight() - hf9Var.getPaddingTop()));
        iArr[0] = (int) (e / measuredHeight);
        iArr[1] = ((int) e) % measuredHeight;
    }

    @Override
    public final void J(hf9 hf9Var) {
        if (this.e) {
            this.e = false;
            int i = 0;
            for (int i2 = 0; i2 < hf9Var.getChildCount() && (i = kra.S(hf9Var.getChildAt(i2))) == 0; i2++) {
            }
            if (i == 0) {
                this.f.N(this.d, hf9Var, true);
            }
        }
    }

    @Override
    public final void K() {
        this.e = true;
        eqa R = this.f.R(this.d);
        if (R != null) {
            kra.q1(R, null, false);
        }
    }

    @Override
    public final int b() {
        int i;
        int i2;
        zqa[] zqaVarArr = this.f.w1;
        byte b = this.d;
        zqa zqaVar = zqaVarArr[b];
        if (zqaVar.o) {
            return zqaVar.e();
        }
        if (zqaVar.a.size() == 0 && !zqaVarArr[b].g) {
            return 1;
        }
        if (zqaVarArr[b].a.size() == 0) {
            zqa zqaVar2 = zqaVarArr[b];
            boolean[] zArr = zqaVar2.i;
            if ((!zArr[0] || !zArr[1]) && zqaVar2.l) {
                return 0;
            }
        }
        if (zqaVarArr[b].e() == 0) {
            int size = zqaVarArr[b].c().size() + zqaVarArr[b].d();
            if (size != 0) {
                zqa zqaVar3 = zqaVarArr[b];
                boolean[] zArr2 = zqaVar3.i;
                if (!zArr2[0] || !zArr2[1]) {
                    boolean z = zqaVar3.r;
                    if (z) {
                        i = zqaVar3.u;
                    } else {
                        i = zqaVar3.n;
                    }
                    if (i != 0) {
                        if (z) {
                            i2 = zqaVar3.u;
                        } else {
                            i2 = zqaVar3.n;
                        }
                        return i2 + size;
                    }
                    return size + 1;
                }
                return size;
            }
            return size;
        }
        return Math.max(zqaVarArr[b].e(), zqaVarArr[b].c().size() + zqaVarArr[b].d());
    }

    @Override
    public final int d(int i) {
        zqa[] zqaVarArr = this.f.w1;
        byte b = this.d;
        if (zqaVarArr[b].c.size() == 0 && !zqaVarArr[b].g) {
            return 9;
        }
        zqa zqaVar = zqaVarArr[b];
        int i2 = zqaVar.m;
        if (i >= i2 && i < zqaVar.a.size() + i2) {
            if (b != 2 && b != 4) {
                return 7;
            }
            return 10;
        }
        return 8;
    }

    @Override
    public final int e() {
        return this.f.w1[this.d].e();
    }

    @Override
    public final void t(ig9 ig9Var, int i) {
        boolean z;
        char c;
        boolean z2;
        char c2;
        kra kraVar = this.f;
        long j = kraVar.m1;
        SparseArray[] sparseArrayArr = kraVar.c1;
        zqa zqaVar = kraVar.w1[this.d];
        ArrayList arrayList = zqaVar.a;
        int i2 = ig9Var.f;
        View view = ig9Var.a;
        boolean z3 = false;
        if (i2 != 7) {
            if (i2 == 10 && (view instanceof yma)) {
                yma ymaVar = (yma) view;
                pa7 pa7Var = (pa7) arrayList.get(i - zqaVar.m);
                if (i != arrayList.size() - 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ymaVar.f(pa7Var, z2);
                if (kraVar.F1) {
                    if (pa7.B0(pa7Var.k) == j) {
                        c2 = 0;
                    } else {
                        c2 = 1;
                    }
                    if (sparseArrayArr[c2].indexOfKey(pa7Var.f1()) >= 0) {
                        z3 = true;
                    }
                    ymaVar.e(z3, !kraVar.e1);
                    return;
                }
                ymaVar.e(false, !kraVar.e1);
            }
        } else if (!(view instanceof dna)) {
        } else {
            dna dnaVar = (dna) view;
            pa7 pa7Var2 = (pa7) arrayList.get(i - zqaVar.m);
            if (i != arrayList.size() - 1) {
                z = true;
            } else {
                z = false;
            }
            dnaVar.c(pa7Var2, z);
            if (kraVar.F1) {
                if (pa7.B0(pa7Var2.k) == j) {
                    c = 0;
                } else {
                    c = 1;
                }
                if (sparseArrayArr[c].indexOfKey(pa7Var2.f1()) >= 0) {
                    z3 = true;
                }
                dnaVar.b(z3, !kraVar.e1);
                return;
            }
            dnaVar.b(false, !kraVar.e1);
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        View view;
        View ek4Var;
        kra kraVar = this.f;
        bo4 bo4Var = kraVar.E;
        ArrayList arrayList = kraVar.J0;
        iwb iwbVar = kraVar.I1;
        Context context = this.c;
        if (i != 7) {
            byte b = this.d;
            if (i != 8) {
                if (i != 9) {
                    if (b == 4 && !arrayList.isEmpty()) {
                        View view2 = (View) arrayList.get(0);
                        arrayList.remove(0);
                        ViewGroup viewGroup2 = (ViewGroup) view2.getParent();
                        ek4Var = view2;
                        if (viewGroup2 != null) {
                            viewGroup2.removeView(view2);
                            ek4Var = view2;
                        }
                    } else {
                        ek4Var = new ek4(this, context, iwbVar, (byte) 2);
                    }
                    yma ymaVar = (yma) ek4Var;
                    ymaVar.setGlobalGradientView(bo4Var);
                    view = ek4Var;
                    if (b == 4) {
                        kraVar.K0.add(ymaVar);
                        view = ek4Var;
                    }
                } else {
                    wi H = kra.H(b, kraVar.m1, iwbVar, context);
                    H.setLayoutParams(new uf9(-1, -1));
                    return new ig9(H);
                }
            } else {
                bo4 bo4Var2 = new bo4(context, iwbVar);
                if (b == 2) {
                    bo4Var2.setViewType(4);
                } else {
                    bo4Var2.setViewType(3);
                }
                bo4Var2.x = false;
                bo4Var2.setIsSingleCell(true);
                bo4Var2.setGlobalGradientView(bo4Var);
                view = bo4Var2;
            }
        } else {
            dna dnaVar = new dna(0, iwbVar, context);
            dnaVar.setGlobalGradientView(bo4Var);
            view = dnaVar;
        }
        return j07.h(view, view, -1, -2);
    }
}
