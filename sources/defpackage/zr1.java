package defpackage;

import android.animation.Animator;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class zr1 extends m95 {
    public boolean S;
    public final bw1 T;

    public zr1(bw1 bw1Var, boolean z) {
        super(z);
        this.T = bw1Var;
    }

    @Override
    public final boolean A1(View view) {
        if (view instanceof ld2) {
            return !((ld2) view).getMessageObject().O3();
        }
        return false;
    }

    @Override
    public final int F() {
        if (this.S) {
            return (int) this.T.R9;
        }
        return 0;
    }

    @Override
    public final int I() {
        if (this.S) {
            return (int) this.T.R9;
        }
        return E();
    }

    @Override
    public final int J() {
        if (this.S) {
            return (int) ((this.n - this.T.R9) - B());
        }
        return super.J();
    }

    @Override
    public final int W0() {
        return (int) this.T.R9;
    }

    @Override
    public final void a0(dj2 dj2Var, ld9 ld9Var) {
        wr1 wr1Var;
        ku1 ku1Var;
        int i;
        bw1 bw1Var = this.T;
        int i2 = bw1Var.yb;
        if (i2 != 0 && bw1Var.zb != Integer.MIN_VALUE && (wr1Var = bw1Var.A0) != null && (ku1Var = bw1Var.D0) != null && !ku1Var.O && !wr1Var.W1) {
            s87 s87Var = (s87) bw1Var.G6[0].get(i2);
            if (s87Var != null) {
                i = bw1Var.M6.indexOf(s87Var);
            } else {
                i = -1;
            }
            if (i >= 0) {
                this.y = bw1Var.D0.K + i;
                this.A = bw1Var.zb - bw1Var.A0.getPaddingTop();
                this.z = false;
                t86 t86Var = this.B;
                if (t86Var != null) {
                    t86Var.a = -1;
                }
            }
        }
        boolean z = d21.a;
        try {
            super.a0(dj2Var, ld9Var);
        } catch (Exception e) {
            ue4.g(e, true);
            ol.d3(new ap1(this, (byte) 7));
        }
    }

    @Override
    public final void h1(int i, int i2, boolean z) {
        if (!z) {
            i2 = (int) ((i2 - E()) + this.T.R9);
        }
        super.h1(i, i2, z);
    }

    @Override
    public final int j(ld9 ld9Var) {
        this.S = true;
        int A0 = A0(ld9Var);
        this.S = false;
        return A0;
    }

    @Override
    public final int k(ld9 ld9Var) {
        this.S = true;
        int B0 = B0(ld9Var);
        this.S = false;
        return B0;
    }

    @Override
    public final int l(ld9 ld9Var) {
        this.S = true;
        int C0 = C0(ld9Var);
        this.S = false;
        return C0;
    }

    @Override
    public final int n0(int i, dj2 dj2Var, ld9 ld9Var) {
        int i2;
        boolean z;
        int i3;
        float f;
        int b;
        int i4;
        boolean z2 = false;
        bw1 bw1Var = this.T;
        if (i < 0) {
            float f2 = bw1Var.ma;
            if (f2 != 0.0f) {
                float f3 = f2 + i;
                bw1Var.ma = f3;
                if (f3 < 0.0f) {
                    i = (int) f3;
                    bw1Var.ma = 0.0f;
                    bw1Var.A0.invalidate();
                } else {
                    i = 0;
                }
            }
        }
        int childCount = bw1Var.A0.getChildCount();
        int i5 = 0;
        while (true) {
            if (i5 < childCount) {
                View childAt = bw1Var.A0.getChildAt(i5);
                float f4 = bw1Var.R9;
                bw1Var.A0.getClass();
                int S = RecyclerView.S(childAt);
                if (bw1Var.pb) {
                    b = 0;
                } else {
                    b = bw1Var.D0.b() - 1;
                }
                if (S == b) {
                    if (childAt.getTop() - i > f4) {
                        i4 = (int) (childAt.getTop() - f4);
                    } else {
                        i4 = i;
                    }
                    i2 = super.n0(i4, dj2Var, ld9Var);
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
            i2 = super.n0(i, dj2Var, ld9Var);
        }
        if (!bw1Var.wd.f) {
            SparseArray[] sparseArrayArr = bw1Var.o6;
            if (sparseArrayArr[0].size() <= 0 && sparseArrayArr[1].size() <= 0 && i > 0 && i2 == 0 && (((ne2.T(bw1Var.e) && !bw1Var.e.megagroup) || (bw1Var.x4 && !lhc.w(bw1Var.f))) && (i3 = bw1Var.g4) != 3 && i3 != 9 && i3 != 1 && bw1Var.A0.getScrollState() == 1)) {
                wr1 wr1Var = bw1Var.A0;
                if (!wr1Var.W1 && !wr1Var.c2 && !bw1Var.b8()) {
                    if (bw1Var.ma == 0.0f && bw1Var.oa != null) {
                        ArrayList arrayList = bw1Var.Ub;
                        if (arrayList != null && !arrayList.isEmpty()) {
                            bw1Var.oa.g((TLRPC.Chat) bw1Var.Ub.get(0));
                        } else {
                            boolean z3 = bw1Var.x4;
                            qe2 qe2Var = bw1Var.oa;
                            if (z3) {
                                qe2Var.h();
                            } else {
                                qe2Var.f();
                            }
                        }
                    }
                    Animator animator = bw1Var.pa;
                    if (animator != null) {
                        animator.removeAllListeners();
                        bw1Var.pa.cancel();
                    }
                    int i6 = (bw1Var.ma > ol.M(110.0f) ? 1 : (bw1Var.ma == ol.M(110.0f) ? 0 : -1));
                    float f5 = bw1Var.ma;
                    if (i6 < 0) {
                        float M = f5 / ol.M(110.0f);
                        f = (M * 0.45f) + ((1.0f - M) * 0.65f);
                    } else {
                        int i7 = (f5 > ol.M(160.0f) ? 1 : (f5 == ol.M(160.0f) ? 0 : -1));
                        f = 0.05f;
                        if (i7 < 0) {
                            float M2 = (bw1Var.ma - ol.M(110.0f)) / ol.M(50.0f);
                            f = (M2 * 0.05f) + ((1.0f - M2) * 0.45f);
                        }
                    }
                    float f6 = i * f;
                    bw1Var.ma += f6;
                    int i8 = (int) f6;
                    aa9 aa9Var = aa9.B;
                    if (aa9Var != null) {
                        aa9Var.r -= i8;
                        if (i8 != 0) {
                            aa9Var.u = true;
                        }
                    }
                    bw1Var.A0.invalidate();
                }
            }
        }
        int i9 = (bw1Var.ma > 0.0f ? 1 : (bw1Var.ma == 0.0f ? 0 : -1));
        wr1 wr1Var2 = bw1Var.A0;
        if (i9 == 0) {
            wr1Var2.setOverScrollMode(0);
        } else {
            wr1Var2.setOverScrollMode(2);
        }
        if (bw1Var.oa != null) {
            cn0 cn0Var = bw1Var.ud;
            if (bw1Var.ma > 0.0f && bw1Var.A0.getScrollState() == 1) {
                z2 = true;
            }
            cn0Var.a(z2, true);
        }
        return i2;
    }

    @Override
    public final void u0(RecyclerView recyclerView, ld9 ld9Var, int i) {
        this.T.Ra = false;
        w86 w86Var = new w86(recyclerView.getContext(), 0);
        w86Var.a = i;
        v0(w86Var);
    }

    @Override
    public final boolean x0() {
        return true;
    }

    @Override
    public final boolean z1(int i) {
        int i2;
        s87 s87Var;
        n87 u7;
        byte b;
        bw1 bw1Var = this.T;
        ku1 ku1Var = bw1Var.D0;
        int i3 = ku1Var.K;
        if (i >= i3 && i < ku1Var.L && (i2 = i - i3) >= 0 && i2 < ku1Var.G().size() && (u7 = bw1Var.u7((s87Var = (s87) bw1Var.D0.G().get(i2)))) != null) {
            ArrayList arrayList = u7.e;
            k87 d = u7.d(s87Var);
            if (d.a != d.b && (b = d.c) == d.d && b != 0) {
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    k87 k87Var = (k87) arrayList.get(i4);
                    if (k87Var != d) {
                        byte b2 = k87Var.c;
                        byte b3 = d.c;
                        if (b2 <= b3 && k87Var.d >= b3) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}
