package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class xta extends jh9 {
    public final Context c;
    public final byte d;
    public boolean e;
    public final kua f;

    public xta(kua kuaVar, Context context, int i) {
        this.f = kuaVar;
        this.c = context;
        this.d = i;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        return true;
    }

    @Override
    public final String F(int i) {
        ArrayList arrayList = this.f.f1[this.d].e;
        if (!arrayList.isEmpty()) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (i <= ((kta) arrayList.get(i2)).b) {
                    return ((kta) arrayList.get(i2)).a;
                }
            }
            return ((kta) o40.h(1, arrayList)).a;
        }
        return "";
    }

    @Override
    public final void G(bi9 bi9Var, float f, int[] iArr) {
        int measuredHeight = bi9Var.getChildAt(0).getMeasuredHeight();
        float e = f * ((e() * measuredHeight) - (bi9Var.getMeasuredHeight() - bi9Var.getPaddingTop()));
        iArr[0] = (int) (e / measuredHeight);
        iArr[1] = ((int) e) % measuredHeight;
    }

    @Override
    public final void J(bi9 bi9Var) {
        if (this.e) {
            this.e = false;
            int i = 0;
            for (int i2 = 0; i2 < bi9Var.getChildCount() && (i = kua.R(bi9Var.getChildAt(i2))) == 0; i2++) {
            }
            if (i == 0) {
                this.f.N(this.d, bi9Var, true);
            }
        }
    }

    @Override
    public final void K() {
        this.e = true;
        gta Q = this.f.Q(this.d);
        if (Q != null) {
            kua.s1(Q, null, false);
        }
    }

    @Override
    public final int b() {
        zta[] ztaVarArr = this.f.f1;
        byte b = this.d;
        zta ztaVar = ztaVarArr[b];
        if (ztaVar.o) {
            return ztaVar.c();
        }
        if (ztaVar.a.size() == 0 && !ztaVarArr[b].g) {
            return 1;
        }
        if (ztaVarArr[b].a.size() == 0) {
            zta ztaVar2 = ztaVarArr[b];
            boolean[] zArr = ztaVar2.i;
            if ((!zArr[0] || !zArr[1]) && ztaVar2.l) {
                return 0;
            }
        }
        if (ztaVarArr[b].c() == 0) {
            zta ztaVar3 = ztaVarArr[b];
            int size = ztaVar3.a.size() + ztaVar3.m;
            if (size != 0) {
                zta ztaVar4 = ztaVarArr[b];
                boolean[] zArr2 = ztaVar4.i;
                if (!zArr2[0] || !zArr2[1]) {
                    int i = ztaVar4.n;
                    if (i != 0) {
                        return size + i;
                    }
                    return size + 1;
                }
                return size;
            }
            return size;
        }
        int c = ztaVarArr[b].c();
        zta ztaVar5 = ztaVarArr[b];
        return Math.max(c, ztaVar5.a.size() + ztaVar5.m);
    }

    @Override
    public final int d(int i) {
        zta[] ztaVarArr = this.f.f1;
        byte b = this.d;
        if (ztaVarArr[b].c.size() == 0 && !ztaVarArr[b].g) {
            return 9;
        }
        zta ztaVar = ztaVarArr[b];
        int i2 = ztaVar.m;
        if (i >= i2 && i < ztaVar.a.size() + i2) {
            if (b != 2 && b != 4) {
                return 7;
            }
            return 10;
        }
        return 8;
    }

    @Override
    public final int e() {
        return this.f.f1[this.d].c();
    }

    @Override
    public final void t(cj9 cj9Var, int i) {
        boolean z;
        char c;
        boolean z2;
        char c2;
        kua kuaVar = this.f;
        long j = kuaVar.Z0;
        SparseArray[] sparseArrayArr = kuaVar.P0;
        zta ztaVar = kuaVar.f1[this.d];
        ArrayList arrayList = ztaVar.a;
        int i2 = cj9Var.f;
        View view = cj9Var.a;
        boolean z3 = false;
        if (i2 != 7) {
            if (i2 == 10 && (view instanceof fqa)) {
                fqa fqaVar = (fqa) view;
                fc7 fc7Var = (fc7) arrayList.get(i - ztaVar.m);
                if (i != arrayList.size() - 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                fqaVar.f(fc7Var, z2);
                if (kuaVar.o1) {
                    if (fc7.E0(fc7Var.k) == j) {
                        c2 = 0;
                    } else {
                        c2 = 1;
                    }
                    if (sparseArrayArr[c2].indexOfKey(fc7Var.i1()) >= 0) {
                        z3 = true;
                    }
                    fqaVar.e(z3, !kuaVar.R0);
                    return;
                }
                fqaVar.e(false, !kuaVar.R0);
            }
        } else if (!(view instanceof jqa)) {
        } else {
            jqa jqaVar = (jqa) view;
            fc7 fc7Var2 = (fc7) arrayList.get(i - ztaVar.m);
            if (i != arrayList.size() - 1) {
                z = true;
            } else {
                z = false;
            }
            jqaVar.c(fc7Var2, z);
            if (kuaVar.o1) {
                if (fc7.E0(fc7Var2.k) == j) {
                    c = 0;
                } else {
                    c = 1;
                }
                if (sparseArrayArr[c].indexOfKey(fc7Var2.i1()) >= 0) {
                    z3 = true;
                }
                jqaVar.b(z3, !kuaVar.R0);
                return;
            }
            jqaVar.b(false, !kuaVar.R0);
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        View view;
        View pk4Var;
        kua kuaVar = this.f;
        po4 po4Var = kuaVar.b;
        ArrayList arrayList = kuaVar.u0;
        k0c k0cVar = kuaVar.r1;
        Context context = this.c;
        if (i != 7) {
            byte b = this.d;
            if (i != 8) {
                if (i != 9) {
                    if (b == 4 && !arrayList.isEmpty()) {
                        View view2 = (View) arrayList.get(0);
                        arrayList.remove(0);
                        ViewGroup viewGroup2 = (ViewGroup) view2.getParent();
                        pk4Var = view2;
                        if (viewGroup2 != null) {
                            viewGroup2.removeView(view2);
                            pk4Var = view2;
                        }
                    } else {
                        pk4Var = new pk4(this, context, k0cVar, (byte) 2);
                    }
                    fqa fqaVar = (fqa) pk4Var;
                    fqaVar.setGlobalGradientView(po4Var);
                    view = pk4Var;
                    if (b == 4) {
                        kuaVar.v0.add(fqaVar);
                        view = pk4Var;
                    }
                } else {
                    wi G = kua.G(b, kuaVar.Z0, k0cVar, context);
                    G.setLayoutParams(new oi9(-1, -1));
                    return new cj9(G);
                }
            } else {
                po4 po4Var2 = new po4(context, k0cVar);
                if (b == 2) {
                    po4Var2.setViewType(4);
                } else {
                    po4Var2.setViewType(3);
                }
                po4Var2.x = false;
                po4Var2.setIsSingleCell(true);
                po4Var2.setGlobalGradientView(po4Var);
                view = po4Var2;
            }
        } else {
            jqa jqaVar = new jqa(0, k0cVar, context);
            jqaVar.setGlobalGradientView(po4Var);
            view = jqaVar;
        }
        return j47.h(view, view, -1, -2);
    }
}
