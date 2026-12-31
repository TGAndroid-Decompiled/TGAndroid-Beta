package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public abstract class yy4 extends qb9 {
    public final wue c;
    public boolean d;
    public e e;
    public bqd f;
    public String h;
    public jy0 n;

    public yy4(wue wueVar) {
        this.c = wueVar;
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        return false;
    }

    public abstract void E();

    public abstract void F(TLObject tLObject);

    @Override
    public final int d(int i) {
        if (i != 0) {
            if (i == 1) {
                return 1;
            }
            if (i == 2) {
                return 2;
            }
            if (i == 3) {
                return 3;
            }
            if (i == 4) {
                return 4;
            }
            return 5;
        }
        return 0;
    }

    @Override
    public final void t(defpackage.rc9 r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yy4.t(rc9, int):void");
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        View y86Var;
        Context context = viewGroup.getContext();
        wue wueVar = this.c;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            y86Var = new wi5(context, wueVar);
                        } else {
                            y86Var = new View(context);
                        }
                    } else {
                        y86Var = new p8(context, wueVar);
                        y86Var.setPadding(0, 0, 0, pm.M(14.0f));
                    }
                } else {
                    y86Var = new gse(context, wueVar);
                }
            } else {
                y86Var = new ope(context, wueVar);
            }
        } else {
            y86Var = new y86(context, wueVar);
        }
        return zo6.j(y86Var, y86Var, -1, -2);
    }
}
