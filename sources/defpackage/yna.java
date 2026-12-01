package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public class yna extends bb9 {
    public final Context c;
    public boolean d;
    public as2 e;
    public final eoa f;

    public yna(eoa eoaVar, Context context) {
        this.f = eoaVar;
        this.c = context;
    }

    @Override
    public boolean D(yc9 yc9Var) {
        return false;
    }

    @Override
    public final boolean E(tb9 tb9Var) {
        int i;
        eoa eoaVar = this.f;
        if (!eoaVar.q0()) {
            if (this != eoaVar.K && eoaVar.x1(this) == -1) {
                i = eoaVar.t1;
            } else {
                i = eoaVar.p1[0];
            }
            int ceil = (int) Math.ceil(e() / i);
            if (tb9Var.getChildCount() != 0 && tb9Var.getChildAt(0).getMeasuredHeight() * ceil > tb9Var.getMeasuredHeight()) {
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
                if (i <= ((ena) arrayList.get(i2)).b) {
                    return ((ena) arrayList.get(i2)).a;
                }
            }
            return ((ena) m00.g(1, arrayList)).a;
        }
        return "";
    }

    @Override
    public final void G(tb9 tb9Var, float f, int[] iArr) {
        int i;
        int measuredHeight = tb9Var.getChildAt(0).getMeasuredHeight();
        eoa eoaVar = this.f;
        if (eoaVar.y1(this) == -1 && this != eoaVar.L) {
            int x1 = eoaVar.x1(this);
            int[] iArr2 = eoaVar.p1;
            if (x1 != -1) {
                i = iArr2[1];
            } else {
                i = iArr2[0];
            }
        } else {
            i = eoaVar.t1;
        }
        int ceil = (int) (Math.ceil(e() / i) * measuredHeight);
        int measuredHeight2 = tb9Var.getMeasuredHeight() - tb9Var.getPaddingTop();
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
    public final float H(tb9 tb9Var) {
        int i;
        eoa eoaVar = this.f;
        if (this != eoaVar.L && eoaVar.y1(this) == -1) {
            int x1 = eoaVar.x1(this);
            int[] iArr = eoaVar.p1;
            if (x1 != -1) {
                i = iArr[1];
            } else {
                i = iArr[0];
            }
        } else {
            i = eoaVar.t1;
        }
        int ceil = (int) Math.ceil(e() / i);
        if (tb9Var.getChildCount() != 0) {
            int measuredHeight = tb9Var.getChildAt(0).getMeasuredHeight();
            View childAt = tb9Var.getChildAt(0);
            int S = RecyclerView.S(childAt);
            if (S < 0) {
                return 0.0f;
            }
            return (((S / i) * measuredHeight) - (childAt.getTop() - tb9Var.getPaddingTop())) / ((ceil * measuredHeight) - (tb9Var.getMeasuredHeight() - tb9Var.getPaddingTop()));
        }
        return 0.0f;
    }

    @Override
    public void I() {
        this.f.n1(0, true);
    }

    @Override
    public final void J(tb9 tb9Var) {
        if (this.d) {
            this.d = false;
            int i = 0;
            for (int i2 = 0; i2 < tb9Var.getChildCount(); i2++) {
                View childAt = tb9Var.getChildAt(i2);
                if (childAt instanceof ioa) {
                    i = ((ioa) childAt).getMessageId();
                }
                if (i != 0) {
                    break;
                }
            }
            if (i == 0) {
                this.f.L(0, tb9Var, true);
            }
        }
    }

    @Override
    public final void K() {
        this.d = true;
        zma P = this.f.P(0);
        if (P != null) {
            eoa.m1(P, null, false);
        }
    }

    public int L(int i) {
        return this.f.w1[0].m + i;
    }

    @Override
    public int b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yna.b():int");
    }

    @Override
    public int d(int i) {
        tna[] tnaVarArr = this.f.w1;
        if (!this.d && tnaVarArr[0].c().size() == 0) {
            tna tnaVar = tnaVarArr[0];
            if (!tnaVar.g && tnaVar.l) {
                return 2;
            }
        }
        tnaVarArr[0].getClass();
        tnaVarArr[0].c().size();
        tnaVarArr[0].getClass();
        return 0;
    }

    @Override
    public int e() {
        return this.f.w1[0].e();
    }

    @Override
    public void t(yc9 yc9Var, int i) {
        int i2;
        boolean z;
        char c;
        eoa eoaVar = this.f;
        int[] iArr = eoaVar.p1;
        tna[] tnaVarArr = eoaVar.w1;
        if (yc9Var.f == 0) {
            ArrayList c2 = tnaVarArr[0].c();
            int d = i - tnaVarArr[0].d();
            View view = yc9Var.a;
            if (view instanceof ioa) {
                ioa ioaVar = (ioa) view;
                int messageId = ioaVar.getMessageId();
                boolean z2 = true;
                if (this == eoaVar.K) {
                    i2 = iArr[0];
                } else if (eoaVar.x1(this) != -1) {
                    i2 = iArr[1];
                } else {
                    i2 = eoaVar.t1;
                }
                if (d >= 0 && d < c2.size()) {
                    a87 a87Var = (a87) c2.get(d);
                    if (a87Var.e1() == messageId) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (eoaVar.F1) {
                        SparseArray[] sparseArrayArr = eoaVar.c1;
                        if (a87.B0(a87Var.k) == eoaVar.m1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(a87Var.e1()) < 0) {
                            z2 = false;
                        }
                        ioaVar.i(z2, z);
                    } else {
                        ioaVar.i(false, z);
                    }
                    ioaVar.k(i2, a87Var, false);
                    return;
                }
                ioaVar.k(i2, null, false);
                ioaVar.i(false, false);
            }
        }
    }

    @Override
    public yc9 x(ViewGroup viewGroup, int i) {
        eoa eoaVar = this.f;
        ysb ysbVar = eoaVar.I1;
        Context context = this.c;
        if (i != 0 && i != 19) {
            bi G = eoa.G(0, eoaVar.m1, ysbVar, context);
            G.setLayoutParams(new kc9(-1, -1));
            return new yc9(G);
        }
        if (this.e == null) {
            this.e = new as2(viewGroup.getContext(), ysbVar);
        }
        ioa ioaVar = new ioa(context, this.e, eoaVar.y1.getCurrentAccount());
        if (i == 19) {
            ioaVar.x0 = true;
        }
        ioaVar.setGradientView(eoaVar.E);
        if (eoaVar.x1(this) != -1) {
            ioaVar.e0 = true;
        }
        ioaVar.setLayoutParams(new kc9(-1, -2));
        return new yc9(ioaVar);
    }
}
