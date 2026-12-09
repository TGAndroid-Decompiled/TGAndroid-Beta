package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
public final class xc7 extends gf9 {
    public final Context c;
    public final zc7 d;

    public xc7(zc7 zc7Var, Context context) {
        this.d = zc7Var;
        this.c = context;
    }

    @Override
    public final void A(ig9 ig9Var) {
        View view = ig9Var.a;
        if (view instanceof jp6) {
            ((jp6) view).a();
        }
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        if (ig9Var.f == 0) {
            return ((jp6) ig9Var.a).getCurrentObject() instanceof TLObject;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.d.R;
    }

    @Override
    public final int d(int i) {
        zc7 zc7Var = this.d;
        if (zc7Var.S.contains(Integer.valueOf(i))) {
            return 1;
        }
        if (i != zc7Var.I && i != zc7Var.P) {
            if (i == zc7Var.L) {
                return 3;
            }
            if (i == zc7Var.M) {
                return 4;
            }
            if (i == zc7Var.O) {
                return 5;
            }
            if (i == zc7Var.Q) {
                return 6;
            }
            if (i == zc7Var.N) {
                return 7;
            }
            return 0;
        }
        return 2;
    }

    @Override
    public final void t(defpackage.ig9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xc7.t(ig9, int):void");
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        zc7 zc7Var = this.d;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 6) {
                                if (i != 7) {
                                    view = new pg6(context, bm.M(40.0f), bm.M(120.0f));
                                }
                            } else {
                                view = new f54(context, 16);
                                view.setLayoutParams(new uf9(-1, 16));
                            }
                        } else {
                            view = new yc7(zc7Var, context);
                            view.setLayoutParams(new uf9(-1, -2));
                        }
                    }
                    if (i == 4) {
                        i2 = 1;
                    } else {
                        i2 = 2;
                    }
                    wg0 wg0Var = new wg0(zc7Var.getResourceProvider());
                    zc7Var.d0 = wg0Var;
                    view = new wc7(this, this.c, i2, wg0Var, zc7Var.getResourceProvider());
                } else {
                    zk5 zk5Var = new zk5(this.c, nwb.G6, 16, 11, false, zc7Var.getResourceProvider());
                    zk5Var.setHeight(43);
                    view = zk5Var;
                }
            } else {
                zc7Var.getResourceProvider();
                view = new ska(context, (op9) null);
            }
        } else {
            jp6 jp6Var = new jp6(this.c, 6, 2, false, zc7Var.getResourceProvider());
            jp6Var.setDividerColor(nwb.d7);
            view = jp6Var;
        }
        return new ig9(view);
    }
}
