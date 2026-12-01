package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public class zna extends cb9 {
    public final Context c;
    public boolean d;
    public as2 e;
    public final foa f;

    public zna(foa foaVar, Context context) {
        this.f = foaVar;
        this.c = context;
    }

    @Override
    public boolean D(zc9 zc9Var) {
        return false;
    }

    @Override
    public final boolean E(ub9 ub9Var) {
        int i;
        foa foaVar = this.f;
        if (!foaVar.q0()) {
            if (this != foaVar.K && foaVar.x1(this) == -1) {
                i = foaVar.t1;
            } else {
                i = foaVar.p1[0];
            }
            int ceil = (int) Math.ceil(e() / i);
            if (ub9Var.getChildCount() != 0 && ub9Var.getChildAt(0).getMeasuredHeight() * ceil > ub9Var.getMeasuredHeight()) {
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
    public final void G(ub9 ub9Var, float f, int[] iArr) {
        int i;
        int measuredHeight = ub9Var.getChildAt(0).getMeasuredHeight();
        foa foaVar = this.f;
        if (foaVar.y1(this) == -1 && this != foaVar.L) {
            int x1 = foaVar.x1(this);
            int[] iArr2 = foaVar.p1;
            if (x1 != -1) {
                i = iArr2[1];
            } else {
                i = iArr2[0];
            }
        } else {
            i = foaVar.t1;
        }
        int ceil = (int) (Math.ceil(e() / i) * measuredHeight);
        int measuredHeight2 = ub9Var.getMeasuredHeight() - ub9Var.getPaddingTop();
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
    public final float H(ub9 ub9Var) {
        int i;
        foa foaVar = this.f;
        if (this != foaVar.L && foaVar.y1(this) == -1) {
            int x1 = foaVar.x1(this);
            int[] iArr = foaVar.p1;
            if (x1 != -1) {
                i = iArr[1];
            } else {
                i = iArr[0];
            }
        } else {
            i = foaVar.t1;
        }
        int ceil = (int) Math.ceil(e() / i);
        if (ub9Var.getChildCount() != 0) {
            int measuredHeight = ub9Var.getChildAt(0).getMeasuredHeight();
            View childAt = ub9Var.getChildAt(0);
            int S = RecyclerView.S(childAt);
            if (S < 0) {
                return 0.0f;
            }
            return (((S / i) * measuredHeight) - (childAt.getTop() - ub9Var.getPaddingTop())) / ((ceil * measuredHeight) - (ub9Var.getMeasuredHeight() - ub9Var.getPaddingTop()));
        }
        return 0.0f;
    }

    @Override
    public void I() {
        this.f.n1(0, true);
    }

    @Override
    public final void J(ub9 ub9Var) {
        if (this.d) {
            this.d = false;
            int i = 0;
            for (int i2 = 0; i2 < ub9Var.getChildCount(); i2++) {
                View childAt = ub9Var.getChildAt(i2);
                if (childAt instanceof joa) {
                    i = ((joa) childAt).getMessageId();
                }
                if (i != 0) {
                    break;
                }
            }
            if (i == 0) {
                this.f.L(0, ub9Var, true);
            }
        }
    }

    @Override
    public final void K() {
        this.d = true;
        zma P = this.f.P(0);
        if (P != null) {
            foa.m1(P, null, false);
        }
    }

    public int L(int i) {
        return this.f.w1[0].m + i;
    }

    @Override
    public int b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zna.b():int");
    }

    @Override
    public int d(int i) {
        una[] unaVarArr = this.f.w1;
        if (!this.d && unaVarArr[0].c().size() == 0) {
            una unaVar = unaVarArr[0];
            if (!unaVar.g && unaVar.l) {
                return 2;
            }
        }
        unaVarArr[0].getClass();
        unaVarArr[0].c().size();
        unaVarArr[0].getClass();
        return 0;
    }

    @Override
    public int e() {
        return this.f.w1[0].e();
    }

    @Override
    public void t(zc9 zc9Var, int i) {
        int i2;
        boolean z;
        char c;
        foa foaVar = this.f;
        int[] iArr = foaVar.p1;
        una[] unaVarArr = foaVar.w1;
        if (zc9Var.f == 0) {
            ArrayList c2 = unaVarArr[0].c();
            int d = i - unaVarArr[0].d();
            View view = zc9Var.a;
            if (view instanceof joa) {
                joa joaVar = (joa) view;
                int messageId = joaVar.getMessageId();
                boolean z2 = true;
                if (this == foaVar.K) {
                    i2 = iArr[0];
                } else if (foaVar.x1(this) != -1) {
                    i2 = iArr[1];
                } else {
                    i2 = foaVar.t1;
                }
                if (d >= 0 && d < c2.size()) {
                    z77 z77Var = (z77) c2.get(d);
                    if (z77Var.e1() == messageId) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (foaVar.F1) {
                        SparseArray[] sparseArrayArr = foaVar.c1;
                        if (z77.B0(z77Var.k) == foaVar.m1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(z77Var.e1()) < 0) {
                            z2 = false;
                        }
                        joaVar.i(z2, z);
                    } else {
                        joaVar.i(false, z);
                    }
                    joaVar.k(i2, z77Var, false);
                    return;
                }
                joaVar.k(i2, null, false);
                joaVar.i(false, false);
            }
        }
    }

    @Override
    public zc9 x(ViewGroup viewGroup, int i) {
        foa foaVar = this.f;
        atb atbVar = foaVar.I1;
        Context context = this.c;
        if (i != 0 && i != 19) {
            bi G = foa.G(0, foaVar.m1, atbVar, context);
            G.setLayoutParams(new lc9(-1, -1));
            return new zc9(G);
        }
        if (this.e == null) {
            this.e = new as2(viewGroup.getContext(), atbVar);
        }
        joa joaVar = new joa(context, this.e, foaVar.y1.getCurrentAccount());
        if (i == 19) {
            joaVar.x0 = true;
        }
        joaVar.setGradientView(foaVar.E);
        if (foaVar.x1(this) != -1) {
            joaVar.e0 = true;
        }
        joaVar.setLayoutParams(new lc9(-1, -2));
        return new zc9(joaVar);
    }
}
