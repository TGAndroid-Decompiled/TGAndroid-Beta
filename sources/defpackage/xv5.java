package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class xv5 extends pb9 {
    public final cw5 c;

    public xv5(cw5 cw5Var) {
        this.c = cw5Var;
    }

    @Override
    public final boolean D(vc9 vc9Var) {
        int b = vc9Var.b();
        cw5 cw5Var = this.c;
        if (b == cw5Var.n1) {
            if (cw5Var.h1.admin_id != yfc.h(cw5Var.a).n) {
                return true;
            }
            return false;
        } else if (b < cw5Var.s1 || b >= cw5Var.t1) {
            if (b >= cw5Var.E1 && b < cw5Var.F1) {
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
        cw5 cw5Var = this.c;
        if (i != cw5Var.m1 && i != cw5Var.D1 && i != cw5Var.r1 && i != cw5Var.k1) {
            if (i != cw5Var.n1) {
                if (i < cw5Var.E1 || i >= cw5Var.F1) {
                    if (i < cw5Var.s1 || i >= cw5Var.t1) {
                        if (i != cw5Var.o1 && i != cw5Var.p1) {
                            if (i == cw5Var.x1) {
                                return 3;
                            }
                            if (i == cw5Var.y1) {
                                return 4;
                            }
                            if (i == cw5Var.z1) {
                                return 5;
                            }
                            if (i != 0 && i != cw5Var.A1 && i != cw5Var.B1) {
                                if (i == cw5Var.q1) {
                                    return 7;
                                }
                                if (i == cw5Var.C1) {
                                    return 8;
                                }
                                if (i == cw5Var.l1) {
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
    public final void t(defpackage.vc9 r24, int r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xv5.t(vc9, int):void");
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        rm4 rm4Var;
        sv5 sv5Var;
        Context context = viewGroup.getContext();
        cw5 cw5Var = this.c;
        switch (i) {
            case 1:
                sv5Var = new aw5(context);
                break;
            case 2:
                int i2 = zsb.a7;
                View lhaVar = new lha(context, zsb.w0(null, i2, false), 0);
                xtb.h(i2, null, lhaVar);
                sv5Var = lhaVar;
                break;
            case 3:
                sv5 sv5Var2 = new sv5(this, context, cw5Var.K1, cw5Var, cw5Var.X1);
                sv5Var2.setDelegate(new wv5(this));
                sv5Var2.setLayoutParams(new hc9(-1, -2));
                sv5Var = sv5Var2;
                break;
            case 4:
                sv5Var = new bw5(cw5Var, context);
                break;
            case 5:
                rm4 rm4Var2 = new rm4(context, null);
                rm4Var2.setIsSingleCell(true);
                rm4Var2.setViewType(10);
                rm4Var2.x = false;
                rm4Var2.setPaddingLeft(gl.M(10.0f));
                rm4Var = rm4Var2;
                sv5Var = rm4Var;
                break;
            case 6:
                rm4Var = new u72(context, (byte) 10);
                sv5Var = rm4Var;
                break;
            case 7:
                sv5Var = new lha(context, (jm9) null);
                break;
            case 8:
                ?? frameLayout = new FrameLayout(context);
                TextView textView = new TextView(context);
                frameLayout.a = textView;
                textView.setTextSize(1, 14.0f);
                xtb.X(textView, zsb.y6, null);
                textView.setGravity(1);
                frameLayout.addView(textView, rxe.d(-1, -2.0f, 16, 60.0f, 0.0f, 60.0f, 0.0f));
                sv5Var = frameLayout;
                break;
            case 9:
                sv5Var = new zv5(cw5Var, context);
                break;
            default:
                sv5Var = new m85(context, cw5Var.H0);
                break;
        }
        return rw6.h(sv5Var, sv5Var, -1, -2);
    }
}
