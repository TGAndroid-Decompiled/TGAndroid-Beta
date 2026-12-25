package defpackage;

import android.animation.Animator;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class wt1 extends xh5 {
    public boolean S;
    public final wx1 T;

    public wt1(wx1 wx1Var, boolean z) {
        super(z);
        this.T = wx1Var;
    }

    @Override
    public final boolean A1(View view) {
        if (view instanceof dg2) {
            return !((dg2) view).getMessageObject().a4();
        }
        return false;
    }

    @Override
    public final int F() {
        if (this.S) {
            return (int) this.T.X9;
        }
        return 0;
    }

    @Override
    public final int I() {
        if (this.S) {
            return (int) this.T.X9;
        }
        return E();
    }

    @Override
    public final int J() {
        if (this.S) {
            return (int) ((this.n - this.T.X9) - B());
        }
        return super.J();
    }

    @Override
    public final int W0() {
        return (int) this.T.X9;
    }

    @Override
    public final void a0(cm2 cm2Var, so9 so9Var) {
        tt1 tt1Var;
        ew1 ew1Var;
        int i;
        wx1 wx1Var = this.T;
        int i2 = wx1Var.Mb;
        if (i2 != 0 && wx1Var.Nb != Integer.MIN_VALUE && (tt1Var = wx1Var.E0) != null && (ew1Var = wx1Var.H0) != null && !ew1Var.R && !tt1Var.Z1) {
            qh7 qh7Var = (qh7) wx1Var.K6[0].get(i2);
            if (qh7Var != null) {
                i = wx1Var.Q6.indexOf(qh7Var);
            } else {
                i = -1;
            }
            if (i >= 0) {
                this.y = wx1Var.H0.N + i;
                this.A = wx1Var.Nb - wx1Var.E0.getPaddingTop();
                this.z = false;
                ai6 ai6Var = this.B;
                if (ai6Var != null) {
                    ai6Var.a = -1;
                }
            }
        }
        boolean z = e41.a;
        try {
            super.a0(cm2Var, so9Var);
        } catch (Exception e) {
            rk4.g(e, true);
            cn.g3(new xq1(this, (byte) 8));
        }
    }

    @Override
    public final void h1(int i, int i2, boolean z) {
        if (!z) {
            i2 = (int) ((i2 - E()) + this.T.X9);
        }
        super.h1(i, i2, z);
    }

    @Override
    public final int j(so9 so9Var) {
        this.S = true;
        int A0 = A0(so9Var);
        this.S = false;
        return A0;
    }

    @Override
    public final int k(so9 so9Var) {
        this.S = true;
        int B0 = B0(so9Var);
        this.S = false;
        return B0;
    }

    @Override
    public final int l(so9 so9Var) {
        this.S = true;
        int C0 = C0(so9Var);
        this.S = false;
        return C0;
    }

    @Override
    public final int n0(int i, cm2 cm2Var, so9 so9Var) {
        int i2;
        boolean z;
        int i3;
        float f;
        int b;
        int i4;
        boolean z2 = false;
        wx1 wx1Var = this.T;
        if (i < 0) {
            float f2 = wx1Var.va;
            if (f2 != 0.0f) {
                float f3 = f2 + i;
                wx1Var.va = f3;
                if (f3 < 0.0f) {
                    i = (int) f3;
                    wx1Var.va = 0.0f;
                    wx1Var.E0.invalidate();
                } else {
                    i = 0;
                }
            }
        }
        int childCount = wx1Var.E0.getChildCount();
        int i5 = 0;
        while (true) {
            if (i5 < childCount) {
                View childAt = wx1Var.E0.getChildAt(i5);
                float f4 = wx1Var.X9;
                wx1Var.E0.getClass();
                int U = RecyclerView.U(childAt);
                if (wx1Var.yb) {
                    b = 0;
                } else {
                    b = wx1Var.H0.b() - 1;
                }
                if (U == b) {
                    if (childAt.getTop() - i > f4) {
                        i4 = (int) (childAt.getTop() - f4);
                    } else {
                        i4 = i;
                    }
                    i2 = super.n0(i4, cm2Var, so9Var);
                    z = true;
                } else {
                    i5++;
                }
            } else {
                i2 = 0;
                z = false;
                break;
            }
        }
        if (!z) {
            i2 = super.n0(i, cm2Var, so9Var);
        }
        if (!wx1Var.Md.f) {
            SparseArray[] sparseArrayArr = wx1Var.s6;
            if (sparseArrayArr[0].size() <= 0 && sparseArrayArr[1].size() <= 0 && i > 0 && i2 == 0 && (((fh2.T(wx1Var.e) && !wx1Var.e.megagroup) || (wx1Var.B4 && !lvc.w(wx1Var.f))) && (i3 = wx1Var.k4) != 3 && i3 != 9 && i3 != 1 && wx1Var.E0.getScrollState() == 1)) {
                tt1 tt1Var = wx1Var.E0;
                if (!tt1Var.Z1 && !tt1Var.f2 && !wx1Var.j8()) {
                    if (wx1Var.va == 0.0f && wx1Var.xa != null) {
                        ArrayList arrayList = wx1Var.ic;
                        if (arrayList != null && !arrayList.isEmpty()) {
                            wx1Var.xa.g((TLRPC.Chat) wx1Var.ic.get(0));
                        } else {
                            boolean z3 = wx1Var.B4;
                            lh2 lh2Var = wx1Var.xa;
                            if (z3) {
                                lh2Var.h();
                            } else {
                                lh2Var.f();
                            }
                        }
                    }
                    Animator animator = wx1Var.ya;
                    if (animator != null) {
                        animator.removeAllListeners();
                        wx1Var.ya.cancel();
                    }
                    int i6 = (wx1Var.va > cn.M(110.0f) ? 1 : (wx1Var.va == cn.M(110.0f) ? 0 : -1));
                    float f5 = wx1Var.va;
                    if (i6 < 0) {
                        float M = f5 / cn.M(110.0f);
                        f = (M * 0.45f) + ((1.0f - M) * 0.65f);
                    } else {
                        int i7 = (f5 > cn.M(160.0f) ? 1 : (f5 == cn.M(160.0f) ? 0 : -1));
                        f = 0.05f;
                        if (i7 < 0) {
                            float M2 = (wx1Var.va - cn.M(110.0f)) / cn.M(50.0f);
                            f = (M2 * 0.05f) + ((1.0f - M2) * 0.45f);
                        }
                    }
                    float f6 = i * f;
                    wx1Var.va += f6;
                    int i8 = (int) f6;
                    ll9 ll9Var = ll9.B;
                    if (ll9Var != null) {
                        ll9Var.r -= i8;
                        if (i8 != 0) {
                            ll9Var.u = true;
                        }
                    }
                    wx1Var.E0.invalidate();
                }
            }
        }
        int i9 = (wx1Var.va > 0.0f ? 1 : (wx1Var.va == 0.0f ? 0 : -1));
        tt1 tt1Var2 = wx1Var.E0;
        if (i9 == 0) {
            tt1Var2.setOverScrollMode(0);
        } else {
            tt1Var2.setOverScrollMode(2);
        }
        if (wx1Var.xa != null) {
            ep0 ep0Var = wx1Var.Kd;
            if (wx1Var.va > 0.0f && wx1Var.E0.getScrollState() == 1) {
                z2 = true;
            }
            ep0Var.a(z2, true);
        }
        return i2;
    }

    @Override
    public final void u0(RecyclerView recyclerView, so9 so9Var, int i) {
        this.T.ab = false;
        di6 di6Var = new di6(recyclerView.getContext(), 0);
        di6Var.a = i;
        v0(di6Var);
    }

    @Override
    public final boolean x0() {
        return true;
    }

    @Override
    public final boolean z1(int i) {
        int i2;
        qh7 qh7Var;
        lh7 A7;
        byte b;
        wx1 wx1Var = this.T;
        ew1 ew1Var = wx1Var.H0;
        int i3 = ew1Var.N;
        if (i >= i3 && i < ew1Var.O && (i2 = i - i3) >= 0 && i2 < ew1Var.G().size() && (A7 = wx1Var.A7((qh7Var = (qh7) wx1Var.H0.G().get(i2)))) != null) {
            ArrayList arrayList = A7.e;
            ih7 e = A7.e(qh7Var);
            if (e.a != e.b && (b = e.c) == e.d && b != 0) {
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    ih7 ih7Var = (ih7) arrayList.get(i4);
                    if (ih7Var != e) {
                        byte b2 = ih7Var.c;
                        byte b3 = e.c;
                        if (b2 <= b3 && ih7Var.d >= b3) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}
