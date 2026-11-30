package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class wt5 extends k99 {
    public final bu5 c;

    public wt5(bu5 bu5Var) {
        this.c = bu5Var;
    }

    @Override
    public final boolean D(na9 na9Var) {
        int b = na9Var.b();
        bu5 bu5Var = this.c;
        if (b == bu5Var.r1) {
            if (bu5Var.l1.admin_id != pdc.h(bu5Var.a).n) {
                return true;
            }
            return false;
        } else if (b < bu5Var.w1 || b >= bu5Var.x1) {
            if (b >= bu5Var.I1 && b < bu5Var.J1) {
                return true;
            }
            return false;
        } else {
            return true;
        }
    }

    @Override
    public final int b() {
        return this.c.M1;
    }

    @Override
    public final int d(int i) {
        bu5 bu5Var = this.c;
        if (i != bu5Var.q1 && i != bu5Var.H1 && i != bu5Var.v1 && i != bu5Var.o1) {
            if (i != bu5Var.r1) {
                if (i < bu5Var.I1 || i >= bu5Var.J1) {
                    if (i < bu5Var.w1 || i >= bu5Var.x1) {
                        if (i != bu5Var.s1 && i != bu5Var.t1) {
                            if (i == bu5Var.B1) {
                                return 3;
                            }
                            if (i == bu5Var.C1) {
                                return 4;
                            }
                            if (i == bu5Var.D1) {
                                return 5;
                            }
                            if (i != 0 && i != bu5Var.E1 && i != bu5Var.F1) {
                                if (i == bu5Var.u1) {
                                    return 7;
                                }
                                if (i == bu5Var.G1) {
                                    return 8;
                                }
                                if (i == bu5Var.p1) {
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
    public final void t(defpackage.na9 r24, int r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wt5.t(na9, int):void");
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        pl4 pl4Var;
        st5 st5Var;
        Context context = viewGroup.getContext();
        bu5 bu5Var = this.c;
        switch (i) {
            case 1:
                st5Var = new zt5(context);
                break;
            case 2:
                int i2 = pqb.a7;
                View efaVar = new efa(context, pqb.w0(null, i2, false), 0);
                nrb.h(i2, null, efaVar);
                st5Var = efaVar;
                break;
            case 3:
                st5 st5Var2 = new st5(this, context, bu5Var.O1, bu5Var, bu5Var.b2);
                st5Var2.setDelegate(new vt5(this));
                st5Var2.setLayoutParams(new z99(-1, -2));
                st5Var = st5Var2;
                break;
            case 4:
                st5Var = new au5(bu5Var, context);
                break;
            case 5:
                pl4 pl4Var2 = new pl4(context, null);
                pl4Var2.setIsSingleCell(true);
                pl4Var2.setViewType(10);
                pl4Var2.x = false;
                pl4Var2.setPaddingLeft(gl.M(10.0f));
                pl4Var = pl4Var2;
                st5Var = pl4Var;
                break;
            case 6:
                pl4Var = new z62(context, (byte) 10);
                st5Var = pl4Var;
                break;
            case 7:
                st5Var = new efa(context, (ck9) null);
                break;
            case 8:
                ?? frameLayout = new FrameLayout(context);
                TextView textView = new TextView(context);
                frameLayout.a = textView;
                textView.setTextSize(1, 14.0f);
                nrb.X(textView, pqb.y6, null);
                textView.setGravity(1);
                frameLayout.addView(textView, que.d(-1, -2.0f, 16, 60.0f, 0.0f, 60.0f, 0.0f));
                st5Var = frameLayout;
                break;
            case 9:
                st5Var = new yt5(bu5Var, context);
                break;
            default:
                st5Var = new m65(context, bu5Var.J0);
                break;
        }
        return uv6.h(st5Var, st5Var, -1, -2);
    }
}
