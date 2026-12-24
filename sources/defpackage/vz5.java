package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class vz5 extends ai9 {
    public final a06 c;

    public vz5(a06 a06Var) {
        this.c = a06Var;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        int b = cj9Var.b();
        a06 a06Var = this.c;
        if (b == a06Var.n1) {
            if (a06Var.h1.admin_id != znc.h(a06Var.a).n) {
                return true;
            }
            return false;
        } else if (b < a06Var.s1 || b >= a06Var.t1) {
            if (b >= a06Var.E1 && b < a06Var.F1) {
                return true;
            }
            return false;
        } else {
            return true;
        }
    }

    @Override
    public final int b() {
        return this.c.I1;
    }

    @Override
    public final int d(int i) {
        a06 a06Var = this.c;
        if (i != a06Var.m1 && i != a06Var.D1 && i != a06Var.r1 && i != a06Var.k1) {
            if (i != a06Var.n1) {
                if (i < a06Var.E1 || i >= a06Var.F1) {
                    if (i < a06Var.s1 || i >= a06Var.t1) {
                        if (i != a06Var.o1 && i != a06Var.p1) {
                            if (i == a06Var.x1) {
                                return 3;
                            }
                            if (i == a06Var.y1) {
                                return 4;
                            }
                            if (i == a06Var.z1) {
                                return 5;
                            }
                            if (i != 0 && i != a06Var.A1 && i != a06Var.B1) {
                                if (i == a06Var.q1) {
                                    return 7;
                                }
                                if (i == a06Var.C1) {
                                    return 8;
                                }
                                if (i == a06Var.l1) {
                                    return 9;
                                }
                                return 0;
                            }
                            return 6;
                        }
                        return 2;
                    }
                    return 1;
                }
                return 1;
            }
            return 1;
        }
        return 0;
    }

    @Override
    public final void t(defpackage.cj9 r24, int r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vz5.t(cj9, int):void");
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        po4 po4Var;
        qz5 qz5Var;
        Context context = viewGroup.getContext();
        a06 a06Var = this.c;
        switch (i) {
            case 1:
                qz5Var = new yz5(context);
                break;
            case 2:
                int i2 = p0c.U6;
                View aoaVar = new aoa(context, p0c.v0(null, i2, false), 0);
                r1c.h(i2, null, aoaVar);
                qz5Var = aoaVar;
                break;
            case 3:
                qz5 qz5Var2 = new qz5(this, context, a06Var.K1, a06Var, a06Var.X1);
                qz5Var2.setDelegate(new uz5(this));
                qz5Var2.setLayoutParams(new oi9(-1, -2));
                qz5Var = qz5Var2;
                break;
            case 4:
                qz5Var = new zz5(a06Var, context);
                break;
            case 5:
                po4 po4Var2 = new po4(context, null);
                po4Var2.setIsSingleCell(true);
                po4Var2.setViewType(10);
                po4Var2.x = false;
                po4Var2.setPaddingLeft(bm.M(10.0f));
                po4Var = po4Var2;
                qz5Var = po4Var;
                break;
            case 6:
                po4Var = new i82(context, (byte) 10);
                qz5Var = po4Var;
                break;
            case 7:
                qz5Var = new aoa(context, (nu9) null);
                break;
            case 8:
                ?? frameLayout = new FrameLayout(context);
                TextView textView = new TextView(context);
                frameLayout.a = textView;
                textView.setTextSize(1, 14.0f);
                r1c.X(textView, p0c.s6, null);
                textView.setGravity(1);
                frameLayout.addView(textView, o6f.d(-1, -2.0f, 16, 60.0f, 0.0f, 60.0f, 0.0f));
                qz5Var = frameLayout;
                break;
            case 9:
                qz5Var = new xz5(a06Var, context);
                break;
            default:
                qz5Var = new ec5(context, a06Var.H0);
                break;
        }
        return j47.h(qz5Var, qz5Var, -1, -2);
    }
}
