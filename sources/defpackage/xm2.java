package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class xm2 extends ie9 {
    public final byte c;
    public final Context d;
    public final Object e;
    public final KeyEvent.Callback f;

    public xm2(KeyEvent.Callback callback, Context context, Object obj, byte b) {
        this.c = b;
        this.f = callback;
        this.d = context;
        this.e = obj;
    }

    @Override
    public final int b() {
        switch (this.c) {
            case 0:
                return vm2.a().size();
            default:
                return ((kb7) this.f).N.size();
        }
    }

    @Override
    public final void t(ef9 ef9Var, int i) {
        byte b = this.c;
        boolean z = true;
        KeyEvent.Callback callback = this.f;
        int i2 = 0;
        switch (b) {
            case 0:
                ym2 ym2Var = (ym2) ef9Var.a;
                vm2 vm2Var = (vm2) vm2.a().get(i);
                if (i != ym2Var.s) {
                    z = false;
                }
                ym2Var.setDrawable(new wm2(vm2Var, false));
                ym2Var.b(vm2Var.equals(((zm2) callback).b), z);
                ym2Var.s = i;
                return;
            default:
                kb7 kb7Var = (kb7) callback;
                ArrayList arrayList = kb7Var.N;
                k97 k97Var = (k97) arrayList.get((b() - 1) - i);
                qd2 qd2Var = (qd2) ef9Var.a;
                f97 j = kb7Var.j(k97Var);
                if (j == null) {
                    z = false;
                }
                qd2Var.setInvalidatesParent(z);
                qd2Var.w3(k97Var, j, false, false, false, false);
                if (!kb7Var.P.i() && arrayList.size() >= 10) {
                    i2 = arrayList.size() % 10;
                }
                if (i == i2 && !k97Var.o5()) {
                    kb7Var.Q = qd2Var;
                    Point point = ul.q;
                    qd2Var.y3(point.x, point.y);
                    kb7Var.R = k97Var.f1();
                    return;
                }
                return;
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                i1c i1cVar = new i1c((Activity) context);
                i1cVar.setLayoutParams(new qe9(ul.M(46.0f), ul.M(56.0f)));
                i1cVar.setBackground(svb.f0(553648127, 1, -1));
                return new ef9(i1cVar);
            default:
                kb7 kb7Var = (kb7) this.f;
                jb7 jb7Var = new jb7(kb7Var, context, kb7Var.c, (nvb) this.e);
                jb7Var.setDelegate(new zj5((byte) 22));
                return new ef9(jb7Var);
        }
    }

    @Override
    public final void y(ef9 ef9Var) {
        switch (this.c) {
            case 0:
                ym2 ym2Var = (ym2) ef9Var.a;
                ((un4) this.e).a(ym2Var);
                int i = ym2Var.s;
                if (i >= 0 && i < vm2.a().size()) {
                    vm2 vm2Var = (vm2) vm2.a().get(ym2Var.s);
                    ym2Var.setDrawable(new wm2(vm2Var, false));
                    ym2Var.b(vm2Var.equals(((zm2) this.f).b), false);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void z(ef9 ef9Var) {
        switch (this.c) {
            case 0:
                ((un4) this.e).d.remove((ym2) ef9Var.a);
                return;
            default:
                return;
        }
    }
}
