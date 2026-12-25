package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
public final class zj7 extends tn9 {
    public final Context c;
    public final bk7 d;

    public zj7(bk7 bk7Var, Context context) {
        this.d = bk7Var;
        this.c = context;
    }

    @Override
    public final void A(vo9 vo9Var) {
        View view = vo9Var.a;
        if (view instanceof ww6) {
            ((ww6) view).a();
        }
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        if (vo9Var.f == 0) {
            return ((ww6) vo9Var.a).getCurrentObject() instanceof TLObject;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.d.U;
    }

    @Override
    public final int d(int i) {
        bk7 bk7Var = this.d;
        if (bk7Var.V.contains(Integer.valueOf(i))) {
            return 1;
        }
        if (i != bk7Var.L && i != bk7Var.S) {
            if (i == bk7Var.O) {
                return 3;
            }
            if (i == bk7Var.P) {
                return 4;
            }
            if (i == bk7Var.R) {
                return 5;
            }
            if (i == bk7Var.T) {
                return 6;
            }
            if (i == bk7Var.Q) {
                return 7;
            }
            return 0;
        }
        return 2;
    }

    @Override
    public final void t(defpackage.vo9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zj7.t(vo9, int):void");
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        bk7 bk7Var = this.d;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 6) {
                                if (i != 7) {
                                    view = new zn6(context, cn.M(40.0f), cn.M(120.0f));
                                }
                            } else {
                                view = new s94(context, 16);
                                view.setLayoutParams(new ho9(-1, 16));
                            }
                        } else {
                            view = new ak7(bk7Var, context);
                            view.setLayoutParams(new ho9(-1, -2));
                        }
                    }
                    if (i == 4) {
                        i2 = 1;
                    } else {
                        i2 = 2;
                    }
                    ii0 ii0Var = new ii0(bk7Var.getResourceProvider());
                    bk7Var.g0 = ii0Var;
                    view = new yj7(this, this.c, i2, ii0Var, bk7Var.getResourceProvider());
                } else {
                    tr5 tr5Var = new tr5(this.c, d7c.A6, 16, 11, false, bk7Var.getResourceProvider());
                    tr5Var.setHeight(43);
                    view = tr5Var;
                }
            } else {
                bk7Var.getResourceProvider();
                view = new qua(context, (hd9) null);
            }
        } else {
            ww6 ww6Var = new ww6(6, 2, bk7Var.getResourceProvider(), this.c, false);
            ww6Var.setDividerColor(d7c.X6);
            view = ww6Var;
        }
        return new vo9(view);
    }
}
