package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.WeakHashMap;
public final class za5 extends xb9 {
    public final byte a;
    public final Object b;

    public za5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((bb5) obj).h();
                return;
            case 1:
                ((x08) obj).f();
                return;
            case 2:
                rb9 rb9Var = (rb9) obj;
                rb9Var.R0(true);
                if (rb9Var.u2) {
                    rb9Var.u1 = -1;
                    if (rb9Var.X1 == null) {
                        rb9Var.I1.setEmpty();
                    }
                }
                rb9Var.invalidate();
                return;
            default:
                RecyclerView recyclerView = (RecyclerView) obj;
                recyclerView.n(null);
                recyclerView.y0.f = true;
                boolean z = n21.a;
                recyclerView.d.h("notifyDataSetChanged()");
                recyclerView.s0(true);
                if (!recyclerView.d.g()) {
                    recyclerView.requestLayout();
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(int i, int i2) {
        switch (this.a) {
            case 1:
                ((x08) this.b).m(i + 1, i2);
                return;
            default:
                return;
        }
    }

    @Override
    public final void c(int i, int i2, Object obj) {
        switch (this.a) {
            case 3:
                RecyclerView recyclerView = (RecyclerView) this.b;
                recyclerView.n(null);
                la laVar = recyclerView.d;
                ArrayList arrayList = (ArrayList) laVar.d;
                if (i2 >= 1) {
                    boolean z = n21.a;
                    StringBuilder p = os2.p("onItemRangeChanged(", i, ", ", i2, ", ");
                    p.append(obj);
                    p.append(")");
                    laVar.h(p.toString());
                    arrayList.add(laVar.i(obj, 4, i, i2));
                    laVar.b |= 4;
                    if (arrayList.size() == 1) {
                        g();
                        return;
                    }
                    return;
                }
                return;
            default:
                super.c(i, i2, obj);
                return;
        }
    }

    @Override
    public final void d(int i, int i2) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((bb5) obj).h();
                return;
            case 1:
                ((x08) obj).p(i + 1, i2);
                return;
            case 2:
                rb9 rb9Var = (rb9) obj;
                rb9Var.R0(true);
                View view = rb9Var.t1;
                if (view != null && view.getAlpha() == 0.0f) {
                    rb9Var.u1 = -1;
                    rb9Var.n1();
                    return;
                }
                return;
            default:
                RecyclerView recyclerView = (RecyclerView) obj;
                recyclerView.n(null);
                la laVar = recyclerView.d;
                ArrayList arrayList = (ArrayList) laVar.d;
                if (i2 >= 1) {
                    boolean z = n21.a;
                    laVar.h("onItemRangeInserted(" + i + ", " + i2 + ")");
                    arrayList.add(laVar.i(null, 1, i, i2));
                    laVar.b = laVar.b | 1;
                    if (arrayList.size() == 1) {
                        g();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void e(int i, int i2) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((bb5) obj).h();
                return;
            case 1:
                ((x08) obj).m(i + 1, i2 + 2);
                return;
            case 2:
            default:
                return;
            case 3:
                RecyclerView recyclerView = (RecyclerView) obj;
                recyclerView.n(null);
                la laVar = recyclerView.d;
                ArrayList arrayList = (ArrayList) laVar.d;
                if (i != i2) {
                    boolean z = n21.a;
                    laVar.h("onItemRangeMoved(" + i + ", " + i2 + ", 1)");
                    arrayList.add(laVar.i(null, 8, i, i2));
                    laVar.b = laVar.b | 8;
                    if (arrayList.size() == 1) {
                        g();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void f(int i, int i2) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((bb5) obj).h();
                return;
            case 1:
                ((x08) obj).q(i + 1, i2);
                return;
            case 2:
                ((rb9) obj).R0(true);
                return;
            default:
                RecyclerView recyclerView = (RecyclerView) obj;
                recyclerView.n(null);
                la laVar = recyclerView.d;
                ArrayList arrayList = (ArrayList) laVar.d;
                if (i2 >= 1) {
                    boolean z = n21.a;
                    laVar.h("onItemRangeRemoved(" + i + ", " + i2 + ")");
                    arrayList.add(laVar.i(null, 2, i, i2));
                    laVar.b = laVar.b | 2;
                    if (arrayList.size() == 1) {
                        g();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public final void g() {
        int[] iArr = RecyclerView.U0;
        RecyclerView recyclerView = (RecyclerView) this.b;
        if (recyclerView.L && recyclerView.K) {
            ub9 ub9Var = recyclerView.n;
            WeakHashMap weakHashMap = fqf.a;
            recyclerView.postOnAnimation(ub9Var);
            return;
        }
        recyclerView.requestLayout();
    }
}
