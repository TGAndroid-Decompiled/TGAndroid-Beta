package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
public final class wc implements View.OnAttachStateChangeListener {
    public final byte a;
    public Object b;

    public wc() {
        this.a = (byte) 8;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        int i = 0;
        switch (this.a) {
            case 0:
                ((ly) this.b).c(null);
                return;
            case 1:
                ((ny8) this.b).b(view);
                return;
            case 2:
                ((qc0) this.b).b.I();
                return;
            case 3:
                em0 em0Var = (em0) this.b;
                ArrayList arrayList = em0Var.c;
                arrayList.clear();
                for (View view2 = em0Var.b; view2 != null; view2 = (View) view2.getParent()) {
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
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                j22 j22Var = (j22) this.b;
                viewTreeObserver.addOnPreDrawListener(j22Var.a4);
                j22Var.S0(true);
                return;
            case 7:
                ((uq2) this.b).a();
                return;
            case 8:
                kr7.e().b((rw2) this.b, 263);
                return;
            case 9:
                ((od7) this.b).run();
                return;
            case 10:
                ((d05) this.b).l.a();
                return;
            case 11:
                ((qq5) this.b).b.I();
                return;
            case 12:
                ((ez7) this.b).f.I();
                return;
            case 13:
                tl tlVar = ((h88) this.b).i;
                if (tlVar != null) {
                    tlVar.a();
                    return;
                }
                return;
            case 14:
                qf9 qf9Var = (qf9) this.b;
                tl tlVar2 = qf9Var.t;
                if (tlVar2 != null) {
                    tlVar2.a();
                }
                tl tlVar3 = qf9Var.u;
                if (tlVar3 != null) {
                    tlVar3.a();
                    return;
                }
                return;
            case 15:
                lh9 lh9Var = (lh9) this.b;
                jh9 jh9Var = lh9Var.b0;
                if (jh9Var != null) {
                    jh9Var.b(lh9Var.c);
                    return;
                }
                return;
            case 16:
                rh9 rh9Var = (rh9) this.b;
                ph9 ph9Var = rh9Var.b0;
                if (ph9Var != null) {
                    ph9Var.b(rh9Var.c);
                    return;
                }
                return;
            case 17:
                uh9 uh9Var = (uh9) this.b;
                sh9 sh9Var = uh9Var.b0;
                if (sh9Var != null) {
                    sh9Var.b(uh9Var.c);
                    return;
                }
                return;
            case 18:
                return;
            case 19:
                iga igaVar = (iga) this.b;
                igaVar.h.a();
                igaVar.n.a();
                return;
            case 20:
                return;
            case 21:
                ArrayList arrayList2 = ((fza) this.b).e;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    dza dzaVar = (dza) obj;
                    if (dzaVar.c) {
                        dzaVar.d.I();
                    }
                }
                return;
            default:
                ds9 ds9Var = (ds9) this.b;
                xnc xncVar = (xnc) ds9Var.c;
                ViewTreeObserver viewTreeObserver2 = ((View) ds9Var.b).getViewTreeObserver();
                ViewTreeObserver viewTreeObserver3 = (ViewTreeObserver) ds9Var.d;
                if (viewTreeObserver3 != viewTreeObserver2) {
                    if (viewTreeObserver3 != null) {
                        if (viewTreeObserver3.isAlive()) {
                            ((ViewTreeObserver) ds9Var.d).removeOnPreDrawListener(xncVar);
                        }
                        ds9Var.d = null;
                    }
                    ds9Var.d = viewTreeObserver2;
                    if (viewTreeObserver2.isAlive()) {
                        viewTreeObserver2.addOnPreDrawListener(xncVar);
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
                ((ly) this.b).b(null);
                return;
            case 1:
                ((ny8) this.b).o(view);
                return;
            case 2:
                ((qc0) this.b).b.K();
                return;
            case 3:
                ((em0) this.b).c.clear();
                return;
            case 4:
                h31 h31Var = (h31) this.b;
                h31Var.e.removeOnAttachStateChangeListener(this);
                h31Var.c(0L, false);
                return;
            case 5:
                td1 td1Var = (td1) this.b;
                ViewTreeObserver viewTreeObserver = td1Var.O;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        td1Var.O = view.getViewTreeObserver();
                    }
                    td1Var.O.removeGlobalOnLayoutListener(td1Var.r);
                }
                view.removeOnAttachStateChangeListener(this);
                return;
            case 6:
                ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
                j22 j22Var = (j22) this.b;
                viewTreeObserver2.removeOnPreDrawListener(j22Var.a4);
                j22Var.S0(false);
                return;
            case 7:
                ((uq2) this.b).b();
                return;
            case 8:
                kr7.e().n((rw2) this.b, 263);
                return;
            case 9:
                return;
            case 10:
                ((d05) this.b).l.b();
                return;
            case 11:
                ((qq5) this.b).b.K();
                return;
            case 12:
                ((ez7) this.b).f.K();
                return;
            case 13:
                tl tlVar = ((h88) this.b).i;
                if (tlVar != null) {
                    tlVar.b();
                    return;
                }
                return;
            case 14:
                qf9 qf9Var = (qf9) this.b;
                tl tlVar2 = qf9Var.t;
                if (tlVar2 != null) {
                    tlVar2.b();
                }
                tl tlVar3 = qf9Var.u;
                if (tlVar3 != null) {
                    tlVar3.a();
                    return;
                }
                return;
            case 15:
                lh9 lh9Var = (lh9) this.b;
                jh9 jh9Var = lh9Var.b0;
                if (jh9Var != null) {
                    jh9Var.o(lh9Var.c);
                    return;
                }
                return;
            case 16:
                rh9 rh9Var = (rh9) this.b;
                ph9 ph9Var = rh9Var.b0;
                if (ph9Var != null) {
                    ph9Var.o(rh9Var.c);
                    return;
                }
                return;
            case 17:
                uh9 uh9Var = (uh9) this.b;
                sh9 sh9Var = uh9Var.b0;
                if (sh9Var != null) {
                    sh9Var.o(uh9Var.c);
                    return;
                }
                return;
            case 18:
                view.removeCallbacks((Runnable) ((j3a) this.b).a.remove(view));
                view.removeOnAttachStateChangeListener(this);
                return;
            case 19:
                iga igaVar = (iga) this.b;
                igaVar.h.b();
                igaVar.n.b();
                return;
            case 20:
                qva qvaVar = (qva) this.b;
                ViewTreeObserver viewTreeObserver3 = qvaVar.F;
                if (viewTreeObserver3 != null) {
                    if (!viewTreeObserver3.isAlive()) {
                        qvaVar.F = view.getViewTreeObserver();
                    }
                    qvaVar.F.removeGlobalOnLayoutListener(qvaVar.r);
                }
                view.removeOnAttachStateChangeListener(this);
                return;
            case 21:
                ArrayList arrayList = ((fza) this.b).e;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((dza) obj).a();
                }
                return;
            default:
                ds9 ds9Var = (ds9) this.b;
                ViewTreeObserver viewTreeObserver4 = (ViewTreeObserver) ds9Var.d;
                if (viewTreeObserver4 != null) {
                    if (viewTreeObserver4.isAlive()) {
                        ((ViewTreeObserver) ds9Var.d).removeOnPreDrawListener((xnc) ds9Var.c);
                    }
                    ds9Var.d = null;
                    return;
                }
                return;
        }
    }

    public wc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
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
