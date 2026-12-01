package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public class wna extends ya9 {
    public final Context c;
    public boolean d;
    public as2 e;
    public final coa f;

    public wna(coa coaVar, Context context) {
        this.f = coaVar;
        this.c = context;
    }

    @Override
    public boolean D(vc9 vc9Var) {
        return false;
    }

    @Override
    public final boolean E(qb9 qb9Var) {
        int i;
        coa coaVar = this.f;
        if (!coaVar.q0()) {
            if (this != coaVar.K && coaVar.x1(this) == -1) {
                i = coaVar.t1;
            } else {
                i = coaVar.p1[0];
            }
            int ceil = (int) Math.ceil(e() / i);
            if (qb9Var.getChildCount() != 0 && qb9Var.getChildAt(0).getMeasuredHeight() * ceil > qb9Var.getMeasuredHeight()) {
                return true;
            }
        }
        return false;
    }

    @Override
    public String F(int i) {
        ArrayList arrayList = this.f.w1[0].e;
        if (!arrayList.isEmpty()) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (i <= ((bna) arrayList.get(i2)).b) {
                    return ((bna) arrayList.get(i2)).a;
                }
            }
            return ((bna) m00.g(1, arrayList)).a;
        }
        return "";
    }

    @Override
    public final void G(qb9 qb9Var, float f, int[] iArr) {
        int i;
        int measuredHeight = qb9Var.getChildAt(0).getMeasuredHeight();
        coa coaVar = this.f;
        if (coaVar.y1(this) == -1 && this != coaVar.L) {
            int x1 = coaVar.x1(this);
            int[] iArr2 = coaVar.p1;
            if (x1 != -1) {
                i = iArr2[1];
            } else {
                i = iArr2[0];
            }
        } else {
            i = coaVar.t1;
        }
        int ceil = (int) (Math.ceil(e() / i) * measuredHeight);
        int measuredHeight2 = qb9Var.getMeasuredHeight() - qb9Var.getPaddingTop();
        if (measuredHeight == 0) {
            iArr[1] = 0;
            iArr[0] = 0;
            return;
        }
        float f2 = f * (ceil - measuredHeight2);
        iArr[0] = ((int) (f2 / measuredHeight)) * i;
        iArr[1] = ((int) f2) % measuredHeight;
    }

    @Override
    public final float H(qb9 qb9Var) {
        int i;
        coa coaVar = this.f;
        if (this != coaVar.L && coaVar.y1(this) == -1) {
            int x1 = coaVar.x1(this);
            int[] iArr = coaVar.p1;
            if (x1 != -1) {
                i = iArr[1];
            } else {
                i = iArr[0];
            }
        } else {
            i = coaVar.t1;
        }
        int ceil = (int) Math.ceil(e() / i);
        if (qb9Var.getChildCount() != 0) {
            int measuredHeight = qb9Var.getChildAt(0).getMeasuredHeight();
            View childAt = qb9Var.getChildAt(0);
            int S = RecyclerView.S(childAt);
            if (S < 0) {
                return 0.0f;
            }
            return (((S / i) * measuredHeight) - (childAt.getTop() - qb9Var.getPaddingTop())) / ((ceil * measuredHeight) - (qb9Var.getMeasuredHeight() - qb9Var.getPaddingTop()));
        }
        return 0.0f;
    }

    @Override
    public void I() {
        this.f.n1(0, true);
    }

    @Override
    public final void J(qb9 qb9Var) {
        if (this.d) {
            this.d = false;
            int i = 0;
            for (int i2 = 0; i2 < qb9Var.getChildCount(); i2++) {
                View childAt = qb9Var.getChildAt(i2);
                if (childAt instanceof foa) {
                    i = ((foa) childAt).getMessageId();
                }
                if (i != 0) {
                    break;
                }
            }
            if (i == 0) {
                this.f.L(0, qb9Var, true);
            }
        }
    }

    @Override
    public final void K() {
        this.d = true;
        wma P = this.f.P(0);
        if (P != null) {
            coa.m1(P, null, false);
        }
    }

    @Override
    public int b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wna.b():int");
    }

    @Override
    public int d(int i) {
        rna[] rnaVarArr = this.f.w1;
        if (!this.d && rnaVarArr[0].c().size() == 0) {
            rna rnaVar = rnaVarArr[0];
            if (!rnaVar.g && rnaVar.l) {
                return 2;
            }
        }
        rnaVarArr[0].getClass();
        rnaVarArr[0].c().size();
        rnaVarArr[0].getClass();
        return 0;
    }

    @Override
    public int e() {
        return this.f.w1[0].e();
    }

    @Override
    public void t(vc9 vc9Var, int i) {
        int i2;
        boolean z;
        char c;
        coa coaVar = this.f;
        int[] iArr = coaVar.p1;
        rna[] rnaVarArr = coaVar.w1;
        if (vc9Var.f == 0) {
            ArrayList c2 = rnaVarArr[0].c();
            int d = i - rnaVarArr[0].d();
            View view = vc9Var.a;
            if (view instanceof foa) {
                foa foaVar = (foa) view;
                int messageId = foaVar.getMessageId();
                boolean z2 = true;
                if (this == coaVar.K) {
                    i2 = iArr[0];
                } else if (coaVar.x1(this) != -1) {
                    i2 = iArr[1];
                } else {
                    i2 = coaVar.t1;
                }
                if (d >= 0 && d < c2.size()) {
                    z77 z77Var = (z77) c2.get(d);
                    if (z77Var.e1() == messageId) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (coaVar.F1) {
                        SparseArray[] sparseArrayArr = coaVar.c1;
                        if (z77.B0(z77Var.k) == coaVar.m1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(z77Var.e1()) < 0) {
                            z2 = false;
                        }
                        foaVar.i(z2, z);
                    } else {
                        foaVar.i(false, z);
                    }
                    foaVar.k(i2, z77Var, false);
                    return;
                }
                foaVar.k(i2, null, false);
                foaVar.i(false, false);
            }
        }
    }

    @Override
    public vc9 x(ViewGroup viewGroup, int i) {
        coa coaVar = this.f;
        vsb vsbVar = coaVar.I1;
        Context context = this.c;
        if (i != 0 && i != 19) {
            bi G = coa.G(0, coaVar.m1, vsbVar, context);
            G.setLayoutParams(new hc9(-1, -1));
            return new vc9(G);
        }
        if (this.e == null) {
            this.e = new as2(viewGroup.getContext(), vsbVar);
        }
        foa foaVar = new foa(context, this.e, coaVar.y1.getCurrentAccount());
        if (i == 19) {
            foaVar.x0 = true;
        }
        foaVar.setGradientView(coaVar.E);
        if (coaVar.x1(this) != -1) {
            foaVar.e0 = true;
        }
        foaVar.setLayoutParams(new hc9(-1, -2));
        return new vc9(foaVar);
    }
}
