package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
public final class y87 extends t99 {
    public final Context c;
    public final a97 d;

    public y87(a97 a97Var, Context context) {
        this.d = a97Var;
        this.c = context;
    }

    @Override
    public final void A(xa9 xa9Var) {
        View view = xa9Var.a;
        if (view instanceof ll6) {
            ((ll6) view).a();
        }
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        if (xa9Var.f == 0) {
            return ((ll6) xa9Var.a).getCurrentObject() instanceof TLObject;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.d.R;
    }

    @Override
    public final int d(int i) {
        a97 a97Var = this.d;
        if (a97Var.S.contains(Integer.valueOf(i))) {
            return 1;
        }
        if (i != a97Var.I && i != a97Var.P) {
            if (i == a97Var.L) {
                return 3;
            }
            if (i == a97Var.M) {
                return 4;
            }
            if (i == a97Var.O) {
                return 5;
            }
            if (i == a97Var.Q) {
                return 6;
            }
            if (i == a97Var.N) {
                return 7;
            }
            return 0;
        }
        return 2;
    }

    @Override
    public final void t(defpackage.xa9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y87.t(xa9, int):void");
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        a97 a97Var = this.d;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 6) {
                                if (i != 7) {
                                    view = new tc6(context, hm.L(40.0f), hm.L(120.0f));
                                }
                            } else {
                                view = new y34(context, 16);
                                view.setLayoutParams(new ja9(-1, 16));
                            }
                        } else {
                            view = new z87(a97Var, context);
                            view.setLayoutParams(new ja9(-1, -2));
                        }
                    }
                    if (i == 4) {
                        i2 = 1;
                    } else {
                        i2 = 2;
                    }
                    og0 og0Var = new og0(a97Var.getResourceProvider());
                    a97Var.d0 = og0Var;
                    view = new x87(this, this.c, i2, og0Var, a97Var.getResourceProvider());
                } else {
                    fh5 fh5Var = new fh5(this.c, brb.G6, 16, 11, false, a97Var.getResourceProvider());
                    fh5Var.setHeight(43);
                    view = fh5Var;
                }
            } else {
                a97Var.getResourceProvider();
                view = new kfa(context, (mk9) null);
            }
        } else {
            ll6 ll6Var = new ll6(this.c, 6, 2, false, a97Var.getResourceProvider());
            ll6Var.setDividerColor(brb.d7);
            view = ll6Var;
        }
        return new xa9(view);
    }
}
