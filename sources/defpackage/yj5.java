package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class yj5 extends zf9 {
    public final Context c;
    public final m4a d;
    public wj5 e;
    public int f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final zj5 x;

    public yj5(zj5 zj5Var, Context context) {
        this.x = zj5Var;
        this.c = context;
        m4a m4aVar = new m4a(true);
        this.d = m4aVar;
        m4aVar.a = new xj5(this);
    }

    @Override
    public final void A(bh9 bh9Var) {
        View view = bh9Var.a;
        if (view instanceof cq6) {
            ((cq6) view).a();
        }
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        View view = bh9Var.a;
        if ((!(view instanceof cq6) || !this.x.V1.contains(Long.valueOf(((cq6) view).getUserId()))) && bh9Var.f == 0) {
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
        m4a m4aVar = this.d;
        int size = m4aVar.g.size();
        if (size != 0) {
            int i = this.f;
            this.s = i;
            this.f = size + 1 + i;
        } else {
            this.s = -1;
        }
        int size2 = m4aVar.e.size();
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
    public final void t(defpackage.bh9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yj5.t(bh9, int):void");
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        cq6 cq6Var;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    cq6Var = new View(context);
                } else {
                    ?? view = new View(context);
                    view.setLayoutParams(new ng9(-1, bm.M(56.0f)));
                    cq6Var = view;
                }
            } else {
                ?? sb5Var = new sb5(context, null);
                xyb.h(vxb.Sg, null, sb5Var);
                sb5Var.setTextColor(vxb.zh);
                cq6Var = sb5Var;
            }
        } else {
            cq6 cq6Var2 = new cq6(this.c, 2, 2, false, null);
            cq6Var2.setCustomRightImage(2131232202);
            cq6Var2.setNameColor(vxb.v0(null, vxb.Wg, false));
            int v0 = vxb.v0(null, vxb.Ug, false);
            int v02 = vxb.v0(null, vxb.Yg, false);
            cq6Var2.P = true;
            cq6Var2.I = v0;
            cq6Var2.J = v02;
            cq6Var2.setDividerColor(vxb.ch);
            cq6Var = cq6Var2;
        }
        return new bh9(cq6Var);
    }
}
