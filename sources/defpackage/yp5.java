package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class yp5 extends tn9 {
    public final Context c;
    public final wca d;
    public wp5 e;
    public int f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final zp5 x;

    public yp5(zp5 zp5Var, Context context) {
        this.x = zp5Var;
        this.c = context;
        wca wcaVar = new wca(true);
        this.d = wcaVar;
        wcaVar.a = new xp5(this);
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
        View view = vo9Var.a;
        if ((!(view instanceof ww6) || !this.x.Y1.contains(Long.valueOf(((ww6) view).getUserId()))) && vo9Var.f == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.f;
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return 2;
        }
        if (i == this.r) {
            return 3;
        }
        if (i != this.w && i != this.s) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void f() {
        this.f = 1;
        wca wcaVar = this.d;
        int size = wcaVar.g.size();
        if (size != 0) {
            int i = this.f;
            this.s = i;
            this.f = size + 1 + i;
        } else {
            this.s = -1;
        }
        int size2 = wcaVar.e.size();
        if (size2 != 0) {
            int i2 = this.f;
            this.w = i2;
            this.f = size2 + 1 + i2;
        } else {
            this.w = -1;
        }
        int i3 = this.f;
        this.f = i3 + 1;
        this.r = i3;
        super.f();
    }

    @Override
    public final void t(defpackage.vo9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yp5.t(vo9, int):void");
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        ww6 ww6Var;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    ww6Var = new View(context);
                } else {
                    ?? view = new View(context);
                    view.setLayoutParams(new ho9(-1, cn.M(56.0f)));
                    ww6Var = view;
                }
            } else {
                ?? rh5Var = new rh5(context, null);
                f8c.h(d7c.Sg, null, rh5Var);
                rh5Var.setTextColor(d7c.zh);
                ww6Var = rh5Var;
            }
        } else {
            ww6 ww6Var2 = new ww6(2, 2, null, this.c, false);
            ww6Var2.setCustomRightImage(2131232207);
            ww6Var2.setNameColor(d7c.v0(null, d7c.Wg, false));
            int v0 = d7c.v0(null, d7c.Ug, false);
            int v02 = d7c.v0(null, d7c.Yg, false);
            ww6Var2.S = true;
            ww6Var2.L = v0;
            ww6Var2.M = v02;
            ww6Var2.setDividerColor(d7c.ch);
            ww6Var = ww6Var2;
        }
        return new vo9(ww6Var);
    }
}
