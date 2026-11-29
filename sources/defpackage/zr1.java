package defpackage;

import android.animation.Animator;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class zr1 extends n75 {
    public boolean S;
    public final zv1 T;

    public zr1(zv1 zv1Var, boolean z) {
        super(z);
        this.T = zv1Var;
    }

    @Override
    public final boolean A1(View view) {
        if (view instanceof bd2) {
            return !((bd2) view).getMessageObject().O3();
        }
        return false;
    }

    @Override
    public final int F() {
        if (this.S) {
            return (int) this.T.Q9;
        }
        return 0;
    }

    @Override
    public final int I() {
        if (this.S) {
            return (int) this.T.Q9;
        }
        return E();
    }

    @Override
    public final int J() {
        if (this.S) {
            return (int) ((this.n - this.T.Q9) - B());
        }
        return super.J();
    }

    @Override
    public final int W0() {
        return (int) this.T.Q9;
    }

    @Override
    public final void a0(vi2 vi2Var, ua9 ua9Var) {
        wr1 wr1Var;
        iu1 iu1Var;
        int i;
        zv1 zv1Var = this.T;
        int i2 = zv1Var.xb;
        if (i2 != 0 && zv1Var.yb != Integer.MIN_VALUE && (wr1Var = zv1Var.A0) != null && (iu1Var = zv1Var.D0) != null && !iu1Var.O && !wr1Var.W1) {
            s67 s67Var = (s67) zv1Var.G6[0].get(i2);
            if (s67Var != null) {
                i = zv1Var.M6.indexOf(s67Var);
            } else {
                i = -1;
            }
            if (i >= 0) {
                this.y = zv1Var.D0.K + i;
                this.A = zv1Var.yb - zv1Var.A0.getPaddingTop();
                this.z = false;
                u66 u66Var = this.B;
                if (u66Var != null) {
                    u66Var.a = -1;
                }
            }
        }
        boolean z = f21.a;
        try {
            super.a0(vi2Var, ua9Var);
        } catch (Exception e) {
            fd4.g(e, true);
            hm.c3(new zo1(this, (byte) 7));
        }
    }

    @Override
    public final void h1(int i, int i2, boolean z) {
        if (!z) {
            i2 = (int) ((i2 - E()) + this.T.Q9);
        }
        super.h1(i, i2, z);
    }

    @Override
    public final int j(ua9 ua9Var) {
        this.S = true;
        int A0 = A0(ua9Var);
        this.S = false;
        return A0;
    }

    @Override
    public final int k(ua9 ua9Var) {
        this.S = true;
        int B0 = B0(ua9Var);
        this.S = false;
        return B0;
    }

    @Override
    public final int l(ua9 ua9Var) {
        this.S = true;
        int C0 = C0(ua9Var);
        this.S = false;
        return C0;
    }

    @Override
    public final int n0(int i, vi2 vi2Var, ua9 ua9Var) {
        int i2;
        boolean z;
        int i3;
        float f;
        int b;
        int i4;
        boolean z2 = false;
        zv1 zv1Var = this.T;
        if (i < 0) {
            float f2 = zv1Var.la;
            if (f2 != 0.0f) {
                float f3 = f2 + i;
                zv1Var.la = f3;
                if (f3 < 0.0f) {
                    i = (int) f3;
                    zv1Var.la = 0.0f;
                    zv1Var.A0.invalidate();
                } else {
                    i = 0;
                }
            }
        }
        int childCount = zv1Var.A0.getChildCount();
        int i5 = 0;
        while (true) {
            if (i5 < childCount) {
                View childAt = zv1Var.A0.getChildAt(i5);
                float f4 = zv1Var.Q9;
                zv1Var.A0.getClass();
                int S = RecyclerView.S(childAt);
                if (zv1Var.ob) {
                    b = 0;
                } else {
                    b = zv1Var.D0.b() - 1;
                }
                if (S == b) {
                    if (childAt.getTop() - i > f4) {
                        i4 = (int) (childAt.getTop() - f4);
                    } else {
                        i4 = i;
                    }
                    i2 = super.n0(i4, vi2Var, ua9Var);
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
            i2 = super.n0(i, vi2Var, ua9Var);
        }
        if (!zv1Var.vd.f) {
            SparseArray[] sparseArrayArr = zv1Var.o6;
            if (sparseArrayArr[0].size() <= 0 && sparseArrayArr[1].size() <= 0 && i > 0 && i2 == 0 && (((de2.T(zv1Var.e) && !zv1Var.e.megagroup) || (zv1Var.x4 && !nec.w(zv1Var.f))) && (i3 = zv1Var.g4) != 3 && i3 != 9 && i3 != 1 && zv1Var.A0.getScrollState() == 1)) {
                wr1 wr1Var = zv1Var.A0;
                if (!wr1Var.W1 && !wr1Var.c2 && !zv1Var.c8()) {
                    if (zv1Var.la == 0.0f && zv1Var.na != null) {
                        ArrayList arrayList = zv1Var.Rb;
                        if (arrayList != null && !arrayList.isEmpty()) {
                            zv1Var.na.g((TLRPC.Chat) zv1Var.Rb.get(0));
                        } else {
                            boolean z3 = zv1Var.x4;
                            ge2 ge2Var = zv1Var.na;
                            if (z3) {
                                ge2Var.h();
                            } else {
                                ge2Var.f();
                            }
                        }
                    }
                    Animator animator = zv1Var.oa;
                    if (animator != null) {
                        animator.removeAllListeners();
                        zv1Var.oa.cancel();
                    }
                    int i6 = (zv1Var.la > hm.L(110.0f) ? 1 : (zv1Var.la == hm.L(110.0f) ? 0 : -1));
                    float f5 = zv1Var.la;
                    if (i6 < 0) {
                        float L = f5 / hm.L(110.0f);
                        f = (L * 0.45f) + ((1.0f - L) * 0.65f);
                    } else {
                        int i7 = (f5 > hm.L(160.0f) ? 1 : (f5 == hm.L(160.0f) ? 0 : -1));
                        f = 0.05f;
                        if (i7 < 0) {
                            float L2 = (zv1Var.la - hm.L(110.0f)) / hm.L(50.0f);
                            f = (L2 * 0.05f) + ((1.0f - L2) * 0.45f);
                        }
                    }
                    float f6 = i * f;
                    zv1Var.la += f6;
                    int i8 = (int) f6;
                    h79 h79Var = h79.B;
                    if (h79Var != null) {
                        h79Var.r -= i8;
                        if (i8 != 0) {
                            h79Var.u = true;
                        }
                    }
                    zv1Var.A0.invalidate();
                }
            }
        }
        int i9 = (zv1Var.la > 0.0f ? 1 : (zv1Var.la == 0.0f ? 0 : -1));
        wr1 wr1Var2 = zv1Var.A0;
        if (i9 == 0) {
            wr1Var2.setOverScrollMode(0);
        } else {
            wr1Var2.setOverScrollMode(2);
        }
        if (zv1Var.na != null) {
            fn0 fn0Var = zv1Var.td;
            if (zv1Var.la > 0.0f && zv1Var.A0.getScrollState() == 1) {
                z2 = true;
            }
            fn0Var.a(z2, true);
        }
        return i2;
    }

    @Override
    public final void u0(RecyclerView recyclerView, ua9 ua9Var, int i) {
        this.T.Qa = false;
        x66 x66Var = new x66(recyclerView.getContext(), 0);
        x66Var.a = i;
        v0(x66Var);
    }

    @Override
    public final boolean x0() {
        return true;
    }

    @Override
    public final boolean z1(int i) {
        int i2;
        s67 s67Var;
        n67 v7;
        byte b;
        zv1 zv1Var = this.T;
        iu1 iu1Var = zv1Var.D0;
        int i3 = iu1Var.K;
        if (i >= i3 && i < iu1Var.L && (i2 = i - i3) >= 0 && i2 < iu1Var.G().size() && (v7 = zv1Var.v7((s67Var = (s67) zv1Var.D0.G().get(i2)))) != null) {
            ArrayList arrayList = v7.e;
            k67 d = v7.d(s67Var);
            if (d.a != d.b && (b = d.c) == d.d && b != 0) {
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    k67 k67Var = (k67) arrayList.get(i4);
                    if (k67Var != d) {
                        byte b2 = k67Var.c;
                        byte b3 = d.c;
                        if (b2 <= b3 && k67Var.d >= b3) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}
