package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public class yqa extends ge9 {
    public final Context c;
    public boolean d;
    public ws2 e;
    public final era f;

    public yqa(era eraVar, Context context) {
        this.f = eraVar;
        this.c = context;
    }

    @Override
    public boolean D(zf9 zf9Var) {
        return false;
    }

    @Override
    public final boolean E(ye9 ye9Var) {
        int i;
        era eraVar = this.f;
        if (!eraVar.u0()) {
            if (this != eraVar.K && eraVar.C1(this) == -1) {
                i = eraVar.t1;
            } else {
                i = eraVar.p1[0];
            }
            int ceil = (int) Math.ceil(e() / i);
            if (ye9Var.getChildCount() != 0 && ye9Var.getChildAt(0).getMeasuredHeight() * ceil > ye9Var.getMeasuredHeight()) {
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
                if (i <= ((eqa) arrayList.get(i2)).b) {
                    return ((eqa) arrayList.get(i2)).a;
                }
            }
            return ((eqa) j10.g(1, arrayList)).a;
        }
        return "";
    }

    @Override
    public final void G(ye9 ye9Var, float f, int[] iArr) {
        int i;
        int measuredHeight = ye9Var.getChildAt(0).getMeasuredHeight();
        era eraVar = this.f;
        if (eraVar.D1(this) == -1 && this != eraVar.L) {
            int C1 = eraVar.C1(this);
            int[] iArr2 = eraVar.p1;
            if (C1 != -1) {
                i = iArr2[1];
            } else {
                i = iArr2[0];
            }
        } else {
            i = eraVar.t1;
        }
        int ceil = (int) (Math.ceil(e() / i) * measuredHeight);
        int measuredHeight2 = ye9Var.getMeasuredHeight() - ye9Var.getPaddingTop();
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
    public final float H(ye9 ye9Var) {
        int i;
        era eraVar = this.f;
        if (this != eraVar.L && eraVar.D1(this) == -1) {
            int C1 = eraVar.C1(this);
            int[] iArr = eraVar.p1;
            if (C1 != -1) {
                i = iArr[1];
            } else {
                i = iArr[0];
            }
        } else {
            i = eraVar.t1;
        }
        int ceil = (int) Math.ceil(e() / i);
        if (ye9Var.getChildCount() != 0) {
            int measuredHeight = ye9Var.getChildAt(0).getMeasuredHeight();
            View childAt = ye9Var.getChildAt(0);
            int S = RecyclerView.S(childAt);
            if (S < 0) {
                return 0.0f;
            }
            return (((S / i) * measuredHeight) - (childAt.getTop() - ye9Var.getPaddingTop())) / ((ceil * measuredHeight) - (ye9Var.getMeasuredHeight() - ye9Var.getPaddingTop()));
        }
        return 0.0f;
    }

    @Override
    public void I() {
        this.f.r1(0, true);
    }

    @Override
    public final void J(ye9 ye9Var) {
        if (this.d) {
            this.d = false;
            int i = 0;
            for (int i2 = 0; i2 < ye9Var.getChildCount(); i2++) {
                View childAt = ye9Var.getChildAt(i2);
                if (childAt instanceof hra) {
                    i = ((hra) childAt).getMessageId();
                }
                if (i != 0) {
                    break;
                }
            }
            if (i == 0) {
                this.f.N(0, ye9Var, true);
            }
        }
    }

    @Override
    public final void K() {
        this.d = true;
        ypa R = this.f.R(0);
        if (R != null) {
            era.q1(R, null, false);
        }
    }

    public int L(int i) {
        return this.f.w1[0].m + i;
    }

    @Override
    public int b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yqa.b():int");
    }

    @Override
    public int d(int i) {
        tqa[] tqaVarArr = this.f.w1;
        if (!this.d && tqaVarArr[0].c().size() == 0) {
            tqa tqaVar = tqaVarArr[0];
            if (!tqaVar.g && tqaVar.l) {
                return 2;
            }
        }
        tqaVarArr[0].getClass();
        tqaVarArr[0].c().size();
        tqaVarArr[0].getClass();
        return 0;
    }

    @Override
    public int e() {
        return this.f.w1[0].e();
    }

    @Override
    public void t(zf9 zf9Var, int i) {
        int i2;
        boolean z;
        char c;
        era eraVar = this.f;
        int[] iArr = eraVar.p1;
        tqa[] tqaVarArr = eraVar.w1;
        if (zf9Var.f == 0) {
            ArrayList c2 = tqaVarArr[0].c();
            int d = i - tqaVarArr[0].d();
            View view = zf9Var.a;
            if (view instanceof hra) {
                hra hraVar = (hra) view;
                int messageId = hraVar.getMessageId();
                boolean z2 = true;
                if (this == eraVar.K) {
                    i2 = iArr[0];
                } else if (eraVar.C1(this) != -1) {
                    i2 = iArr[1];
                } else {
                    i2 = eraVar.t1;
                }
                if (d >= 0 && d < c2.size()) {
                    ca7 ca7Var = (ca7) c2.get(d);
                    if (ca7Var.f1() == messageId) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (eraVar.F1) {
                        SparseArray[] sparseArrayArr = eraVar.c1;
                        if (ca7.B0(ca7Var.k) == eraVar.m1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(ca7Var.f1()) < 0) {
                            z2 = false;
                        }
                        hraVar.i(z2, z);
                    } else {
                        hraVar.i(false, z);
                    }
                    hraVar.k(i2, ca7Var, false);
                    return;
                }
                hraVar.k(i2, null, false);
                hraVar.i(false, false);
            }
        }
    }

    @Override
    public zf9 x(ViewGroup viewGroup, int i) {
        era eraVar = this.f;
        ewb ewbVar = eraVar.I1;
        Context context = this.c;
        if (i != 0 && i != 19) {
            vi H = era.H(0, eraVar.m1, ewbVar, context);
            H.setLayoutParams(new lf9(-1, -1));
            return new zf9(H);
        }
        if (this.e == null) {
            this.e = new ws2(viewGroup.getContext(), ewbVar);
        }
        hra hraVar = new hra(context, this.e, eraVar.y1.getCurrentAccount());
        if (i == 19) {
            hraVar.x0 = true;
        }
        hraVar.setGradientView(eraVar.E);
        if (eraVar.C1(this) != -1) {
            hraVar.e0 = true;
        }
        hraVar.setLayoutParams(new lf9(-1, -2));
        return new zf9(hraVar);
    }
}
