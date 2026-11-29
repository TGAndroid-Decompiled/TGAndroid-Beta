package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
public final class xd implements View.OnAttachStateChangeListener {
    public final byte a;
    public Object b;

    public xd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        int i = 0;
        switch (this.a) {
            case 0:
                ((zy) this.b).c(null);
                return;
            case 1:
                ((ow8) this.b).b(view);
                return;
            case 2:
                ((gd0) this.b).b.I();
                return;
            case 3:
                tm0 tm0Var = (tm0) this.b;
                ArrayList arrayList = tm0Var.c;
                arrayList.clear();
                for (View view2 = tm0Var.b; view2 != null; view2 = (View) view2.getParent()) {
                    arrayList.add(0, view2);
                    if (!(view2.getParent() instanceof View)) {
                        return;
                    }
                }
                return;
            case 4:
            case 5:
                return;
            case 6:
                ((xq2) this.b).a();
                return;
            case 7:
                op7.e().b((tw2) this.b, 263);
                return;
            case 8:
                ((ic7) this.b).run();
                return;
            case 9:
                ((iz4) this.b).l.a();
                return;
            case 10:
                ((mp5) this.b).b.I();
                return;
            case 11:
                ((hx7) this.b).f.I();
                return;
            case 12:
                um umVar = ((j68) this.b).i;
                if (umVar != null) {
                    umVar.a();
                    return;
                }
                return;
            case 13:
                td9 td9Var = (td9) this.b;
                um umVar2 = td9Var.t;
                if (umVar2 != null) {
                    umVar2.a();
                }
                um umVar3 = td9Var.u;
                if (umVar3 != null) {
                    umVar3.a();
                    return;
                }
                return;
            case 14:
                nf9 nf9Var = (nf9) this.b;
                lf9 lf9Var = nf9Var.b0;
                if (lf9Var != null) {
                    lf9Var.b(nf9Var.c);
                    return;
                }
                return;
            case 15:
                tf9 tf9Var = (tf9) this.b;
                rf9 rf9Var = tf9Var.b0;
                if (rf9Var != null) {
                    rf9Var.b(tf9Var.c);
                    return;
                }
                return;
            case 16:
                wf9 wf9Var = (wf9) this.b;
                uf9 uf9Var = wf9Var.b0;
                if (uf9Var != null) {
                    uf9Var.b(wf9Var.c);
                    return;
                }
                return;
            case 17:
                return;
            case 18:
                hea heaVar = (hea) this.b;
                heaVar.h.a();
                heaVar.n.a();
                return;
            case 19:
                return;
            case 20:
                ArrayList arrayList2 = ((exa) this.b).e;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    cxa cxaVar = (cxa) obj;
                    if (cxaVar.c) {
                        cxaVar.d.I();
                    }
                }
                return;
            default:
                gq9 gq9Var = (gq9) this.b;
                amc amcVar = (amc) gq9Var.c;
                ViewTreeObserver viewTreeObserver = ((View) gq9Var.b).getViewTreeObserver();
                ViewTreeObserver viewTreeObserver2 = (ViewTreeObserver) gq9Var.d;
                if (viewTreeObserver2 != viewTreeObserver) {
                    if (viewTreeObserver2 != null) {
                        if (viewTreeObserver2.isAlive()) {
                            ((ViewTreeObserver) gq9Var.d).removeOnPreDrawListener(amcVar);
                        }
                        gq9Var.d = null;
                    }
                    gq9Var.d = viewTreeObserver;
                    if (viewTreeObserver.isAlive()) {
                        viewTreeObserver.addOnPreDrawListener(amcVar);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        int i = 0;
        switch (this.a) {
            case 0:
                ((zy) this.b).b(null);
                return;
            case 1:
                ((ow8) this.b).o(view);
                return;
            case 2:
                ((gd0) this.b).b.K();
                return;
            case 3:
                ((tm0) this.b).c.clear();
                return;
            case 4:
                v31 v31Var = (v31) this.b;
                v31Var.e.removeOnAttachStateChangeListener(this);
                v31Var.c(0L, false);
                return;
            case 5:
                ge1 ge1Var = (ge1) this.b;
                ViewTreeObserver viewTreeObserver = ge1Var.O;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        ge1Var.O = view.getViewTreeObserver();
                    }
                    ge1Var.O.removeGlobalOnLayoutListener(ge1Var.r);
                }
                view.removeOnAttachStateChangeListener(this);
                return;
            case 6:
                ((xq2) this.b).b();
                return;
            case 7:
                op7.e().n((tw2) this.b, 263);
                return;
            case 8:
                return;
            case 9:
                ((iz4) this.b).l.b();
                return;
            case 10:
                ((mp5) this.b).b.K();
                return;
            case 11:
                ((hx7) this.b).f.K();
                return;
            case 12:
                um umVar = ((j68) this.b).i;
                if (umVar != null) {
                    umVar.b();
                    return;
                }
                return;
            case 13:
                td9 td9Var = (td9) this.b;
                um umVar2 = td9Var.t;
                if (umVar2 != null) {
                    umVar2.b();
                }
                um umVar3 = td9Var.u;
                if (umVar3 != null) {
                    umVar3.a();
                    return;
                }
                return;
            case 14:
                nf9 nf9Var = (nf9) this.b;
                lf9 lf9Var = nf9Var.b0;
                if (lf9Var != null) {
                    lf9Var.o(nf9Var.c);
                    return;
                }
                return;
            case 15:
                tf9 tf9Var = (tf9) this.b;
                rf9 rf9Var = tf9Var.b0;
                if (rf9Var != null) {
                    rf9Var.o(tf9Var.c);
                    return;
                }
                return;
            case 16:
                wf9 wf9Var = (wf9) this.b;
                uf9 uf9Var = wf9Var.b0;
                if (uf9Var != null) {
                    uf9Var.o(wf9Var.c);
                    return;
                }
                return;
            case 17:
                view.removeCallbacks((Runnable) ((l1a) this.b).a.remove(view));
                view.removeOnAttachStateChangeListener(this);
                return;
            case 18:
                hea heaVar = (hea) this.b;
                heaVar.h.b();
                heaVar.n.b();
                return;
            case 19:
                qta qtaVar = (qta) this.b;
                ViewTreeObserver viewTreeObserver2 = qtaVar.F;
                if (viewTreeObserver2 != null) {
                    if (!viewTreeObserver2.isAlive()) {
                        qtaVar.F = view.getViewTreeObserver();
                    }
                    qtaVar.F.removeGlobalOnLayoutListener(qtaVar.r);
                }
                view.removeOnAttachStateChangeListener(this);
                return;
            case 20:
                ArrayList arrayList = ((exa) this.b).e;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((cxa) obj).a();
                }
                return;
            default:
                gq9 gq9Var = (gq9) this.b;
                ViewTreeObserver viewTreeObserver3 = (ViewTreeObserver) gq9Var.d;
                if (viewTreeObserver3 != null) {
                    if (viewTreeObserver3.isAlive()) {
                        ((ViewTreeObserver) gq9Var.d).removeOnPreDrawListener((amc) gq9Var.c);
                    }
                    gq9Var.d = null;
                    return;
                }
                return;
        }
    }

    public xd() {
        this.a = (byte) 7;
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }

    private final void c(View view) {
    }

    private final void d(View view) {
    }

    private final void e(View view) {
    }
}
