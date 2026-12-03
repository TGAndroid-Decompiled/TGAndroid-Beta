package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
public final class za7 extends kc9 {
    public final Context c;
    public final bb7 d;

    public za7(bb7 bb7Var, Context context) {
        this.d = bb7Var;
        this.c = context;
    }

    @Override
    public final void A(od9 od9Var) {
        View view = od9Var.a;
        if (view instanceof kn6) {
            ((kn6) view).a();
        }
    }

    @Override
    public final boolean D(od9 od9Var) {
        if (od9Var.f == 0) {
            return ((kn6) od9Var.a).getCurrentObject() instanceof TLObject;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.d.R;
    }

    @Override
    public final int d(int i) {
        bb7 bb7Var = this.d;
        if (bb7Var.S.contains(Integer.valueOf(i))) {
            return 1;
        }
        if (i != bb7Var.I && i != bb7Var.P) {
            if (i == bb7Var.L) {
                return 3;
            }
            if (i == bb7Var.M) {
                return 4;
            }
            if (i == bb7Var.O) {
                return 5;
            }
            if (i == bb7Var.Q) {
                return 6;
            }
            if (i == bb7Var.N) {
                return 7;
            }
            return 0;
        }
        return 2;
    }

    @Override
    public final void t(defpackage.od9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.za7.t(od9, int):void");
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        bb7 bb7Var = this.d;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 6) {
                                if (i != 7) {
                                    view = new te6(context, ol.M(40.0f), ol.M(120.0f));
                                }
                            } else {
                                view = new w44(context, 16);
                                view.setLayoutParams(new ad9(-1, 16));
                            }
                        } else {
                            view = new ab7(bb7Var, context);
                            view.setLayoutParams(new ad9(-1, -2));
                        }
                    }
                    if (i == 4) {
                        i2 = 1;
                    } else {
                        i2 = 2;
                    }
                    lg0 lg0Var = new lg0(bb7Var.getResourceProvider());
                    bb7Var.d0 = lg0Var;
                    view = new ya7(this, this.c, i2, lg0Var, bb7Var.getResourceProvider());
                } else {
                    fj5 fj5Var = new fj5(this.c, wtb.G6, 16, 11, false, bb7Var.getResourceProvider());
                    fj5Var.setHeight(43);
                    view = fj5Var;
                }
            } else {
                bb7Var.getResourceProvider();
                view = new eia(context, (cn9) null);
            }
        } else {
            kn6 kn6Var = new kn6(this.c, 6, 2, false, bb7Var.getResourceProvider());
            kn6Var.setDividerColor(wtb.d7);
            view = kn6Var;
        }
        return new od9(view);
    }
}
