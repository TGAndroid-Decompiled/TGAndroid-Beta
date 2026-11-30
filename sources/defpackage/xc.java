package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
public final class xc implements View.OnAttachStateChangeListener {
    public final byte a;
    public Object b;

    public xc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        int i = 0;
        switch (this.a) {
            case 0:
                ((yx) this.b).c(null);
                return;
            case 1:
                ((nx8) this.b).b(view);
                return;
            case 2:
                ((gc0) this.b).b.I();
                return;
            case 3:
                tl0 tl0Var = (tl0) this.b;
                ArrayList arrayList = tl0Var.c;
                arrayList.clear();
                for (View view2 = tl0Var.b; view2 != null; view2 = (View) view2.getParent()) {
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
                ((bq2) this.b).a();
                return;
            case 7:
                lq7.e().b((yv2) this.b, 263);
                return;
            case 8:
                ((nc7) this.b).run();
                return;
            case 9:
                ((hz4) this.b).l.a();
                return;
            case 10:
                ((up5) this.b).b.I();
                return;
            case 11:
                ((dy7) this.b).f.I();
                return;
            case 12:
                ul ulVar = ((h78) this.b).i;
                if (ulVar != null) {
                    ulVar.a();
                    return;
                }
                return;
            case 13:
                qe9 qe9Var = (qe9) this.b;
                ul ulVar2 = qe9Var.t;
                if (ulVar2 != null) {
                    ulVar2.a();
                }
                ul ulVar3 = qe9Var.u;
                if (ulVar3 != null) {
                    ulVar3.a();
                    return;
                }
                return;
            case 14:
                kg9 kg9Var = (kg9) this.b;
                ig9 ig9Var = kg9Var.b0;
                if (ig9Var != null) {
                    ig9Var.b(kg9Var.c);
                    return;
                }
                return;
            case 15:
                qg9 qg9Var = (qg9) this.b;
                og9 og9Var = qg9Var.b0;
                if (og9Var != null) {
                    og9Var.b(qg9Var.c);
                    return;
                }
                return;
            case 16:
                tg9 tg9Var = (tg9) this.b;
                rg9 rg9Var = tg9Var.b0;
                if (rg9Var != null) {
                    rg9Var.b(tg9Var.c);
                    return;
                }
                return;
            case 17:
                return;
            case 18:
                hfa hfaVar = (hfa) this.b;
                hfaVar.h.a();
                hfaVar.n.a();
                return;
            case 19:
                return;
            case 20:
                ArrayList arrayList2 = ((eya) this.b).e;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    cya cyaVar = (cya) obj;
                    if (cyaVar.c) {
                        cyaVar.d.I();
                    }
                }
                return;
            default:
                er9 er9Var = (er9) this.b;
                xmc xmcVar = (xmc) er9Var.c;
                ViewTreeObserver viewTreeObserver = ((View) er9Var.b).getViewTreeObserver();
                ViewTreeObserver viewTreeObserver2 = (ViewTreeObserver) er9Var.d;
                if (viewTreeObserver2 != viewTreeObserver) {
                    if (viewTreeObserver2 != null) {
                        if (viewTreeObserver2.isAlive()) {
                            ((ViewTreeObserver) er9Var.d).removeOnPreDrawListener(xmcVar);
                        }
                        er9Var.d = null;
                    }
                    er9Var.d = viewTreeObserver;
                    if (viewTreeObserver.isAlive()) {
                        viewTreeObserver.addOnPreDrawListener(xmcVar);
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
                ((yx) this.b).b(null);
                return;
            case 1:
                ((nx8) this.b).o(view);
                return;
            case 2:
                ((gc0) this.b).b.K();
                return;
            case 3:
                ((tl0) this.b).c.clear();
                return;
            case 4:
                w21 w21Var = (w21) this.b;
                w21Var.e.removeOnAttachStateChangeListener(this);
                w21Var.c(0L, false);
                return;
            case 5:
                hd1 hd1Var = (hd1) this.b;
                ViewTreeObserver viewTreeObserver = hd1Var.O;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        hd1Var.O = view.getViewTreeObserver();
                    }
                    hd1Var.O.removeGlobalOnLayoutListener(hd1Var.r);
                }
                view.removeOnAttachStateChangeListener(this);
                return;
            case 6:
                ((bq2) this.b).b();
                return;
            case 7:
                lq7.e().n((yv2) this.b, 263);
                return;
            case 8:
                return;
            case 9:
                ((hz4) this.b).l.b();
                return;
            case 10:
                ((up5) this.b).b.K();
                return;
            case 11:
                ((dy7) this.b).f.K();
                return;
            case 12:
                ul ulVar = ((h78) this.b).i;
                if (ulVar != null) {
                    ulVar.b();
                    return;
                }
                return;
            case 13:
                qe9 qe9Var = (qe9) this.b;
                ul ulVar2 = qe9Var.t;
                if (ulVar2 != null) {
                    ulVar2.b();
                }
                ul ulVar3 = qe9Var.u;
                if (ulVar3 != null) {
                    ulVar3.a();
                    return;
                }
                return;
            case 14:
                kg9 kg9Var = (kg9) this.b;
                ig9 ig9Var = kg9Var.b0;
                if (ig9Var != null) {
                    ig9Var.o(kg9Var.c);
                    return;
                }
                return;
            case 15:
                qg9 qg9Var = (qg9) this.b;
                og9 og9Var = qg9Var.b0;
                if (og9Var != null) {
                    og9Var.o(qg9Var.c);
                    return;
                }
                return;
            case 16:
                tg9 tg9Var = (tg9) this.b;
                rg9 rg9Var = tg9Var.b0;
                if (rg9Var != null) {
                    rg9Var.o(tg9Var.c);
                    return;
                }
                return;
            case 17:
                view.removeCallbacks((Runnable) ((k2a) this.b).a.remove(view));
                view.removeOnAttachStateChangeListener(this);
                return;
            case 18:
                hfa hfaVar = (hfa) this.b;
                hfaVar.h.b();
                hfaVar.n.b();
                return;
            case 19:
                pua puaVar = (pua) this.b;
                ViewTreeObserver viewTreeObserver2 = puaVar.F;
                if (viewTreeObserver2 != null) {
                    if (!viewTreeObserver2.isAlive()) {
                        puaVar.F = view.getViewTreeObserver();
                    }
                    puaVar.F.removeGlobalOnLayoutListener(puaVar.r);
                }
                view.removeOnAttachStateChangeListener(this);
                return;
            case 20:
                ArrayList arrayList = ((eya) this.b).e;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((cya) obj).a();
                }
                return;
            default:
                er9 er9Var = (er9) this.b;
                ViewTreeObserver viewTreeObserver3 = (ViewTreeObserver) er9Var.d;
                if (viewTreeObserver3 != null) {
                    if (viewTreeObserver3.isAlive()) {
                        ((ViewTreeObserver) er9Var.d).removeOnPreDrawListener((xmc) er9Var.c);
                    }
                    er9Var.d = null;
                    return;
                }
                return;
        }
    }

    public xc() {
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
