package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
public final class wc implements View.OnAttachStateChangeListener {
    public final byte a;
    public Object b;

    public wc(Object obj, byte b) {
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
                ((ew8) this.b).b(view);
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
                ((aq2) this.b).a();
                return;
            case 7:
                ep7.e().b((wv2) this.b, 263);
                return;
            case 8:
                ((lb7) this.b).run();
                return;
            case 9:
                ((my4) this.b).l.a();
                return;
            case 10:
                ((qo5) this.b).b.I();
                return;
            case 11:
                ((ww7) this.b).f.I();
                return;
            case 12:
                tl tlVar = ((a68) this.b).i;
                if (tlVar != null) {
                    tlVar.a();
                    return;
                }
                return;
            case 13:
                id9 id9Var = (id9) this.b;
                tl tlVar2 = id9Var.t;
                if (tlVar2 != null) {
                    tlVar2.a();
                }
                tl tlVar3 = id9Var.u;
                if (tlVar3 != null) {
                    tlVar3.a();
                    return;
                }
                return;
            case 14:
                df9 df9Var = (df9) this.b;
                bf9 bf9Var = df9Var.b0;
                if (bf9Var != null) {
                    bf9Var.b(df9Var.c);
                    return;
                }
                return;
            case 15:
                jf9 jf9Var = (jf9) this.b;
                hf9 hf9Var = jf9Var.b0;
                if (hf9Var != null) {
                    hf9Var.b(jf9Var.c);
                    return;
                }
                return;
            case 16:
                mf9 mf9Var = (mf9) this.b;
                kf9 kf9Var = mf9Var.b0;
                if (kf9Var != null) {
                    kf9Var.b(mf9Var.c);
                    return;
                }
                return;
            case 17:
                return;
            case 18:
                bea beaVar = (bea) this.b;
                beaVar.h.a();
                beaVar.n.a();
                return;
            case 19:
                return;
            case 20:
                ArrayList arrayList2 = ((wwa) this.b).e;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    uwa uwaVar = (uwa) obj;
                    if (uwaVar.c) {
                        uwaVar.d.I();
                    }
                }
                return;
            default:
                uq9 uq9Var = (uq9) this.b;
                plc plcVar = (plc) uq9Var.c;
                ViewTreeObserver viewTreeObserver = ((View) uq9Var.b).getViewTreeObserver();
                ViewTreeObserver viewTreeObserver2 = (ViewTreeObserver) uq9Var.d;
                if (viewTreeObserver2 != viewTreeObserver) {
                    if (viewTreeObserver2 != null) {
                        if (viewTreeObserver2.isAlive()) {
                            ((ViewTreeObserver) uq9Var.d).removeOnPreDrawListener(plcVar);
                        }
                        uq9Var.d = null;
                    }
                    uq9Var.d = viewTreeObserver;
                    if (viewTreeObserver.isAlive()) {
                        viewTreeObserver.addOnPreDrawListener(plcVar);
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
                ((ew8) this.b).o(view);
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
                ((aq2) this.b).b();
                return;
            case 7:
                ep7.e().n((wv2) this.b, 263);
                return;
            case 8:
                return;
            case 9:
                ((my4) this.b).l.b();
                return;
            case 10:
                ((qo5) this.b).b.K();
                return;
            case 11:
                ((ww7) this.b).f.K();
                return;
            case 12:
                tl tlVar = ((a68) this.b).i;
                if (tlVar != null) {
                    tlVar.b();
                    return;
                }
                return;
            case 13:
                id9 id9Var = (id9) this.b;
                tl tlVar2 = id9Var.t;
                if (tlVar2 != null) {
                    tlVar2.b();
                }
                tl tlVar3 = id9Var.u;
                if (tlVar3 != null) {
                    tlVar3.a();
                    return;
                }
                return;
            case 14:
                df9 df9Var = (df9) this.b;
                bf9 bf9Var = df9Var.b0;
                if (bf9Var != null) {
                    bf9Var.o(df9Var.c);
                    return;
                }
                return;
            case 15:
                jf9 jf9Var = (jf9) this.b;
                hf9 hf9Var = jf9Var.b0;
                if (hf9Var != null) {
                    hf9Var.o(jf9Var.c);
                    return;
                }
                return;
            case 16:
                mf9 mf9Var = (mf9) this.b;
                kf9 kf9Var = mf9Var.b0;
                if (kf9Var != null) {
                    kf9Var.o(mf9Var.c);
                    return;
                }
                return;
            case 17:
                view.removeCallbacks((Runnable) ((d1a) this.b).a.remove(view));
                view.removeOnAttachStateChangeListener(this);
                return;
            case 18:
                bea beaVar = (bea) this.b;
                beaVar.h.b();
                beaVar.n.b();
                return;
            case 19:
                hta htaVar = (hta) this.b;
                ViewTreeObserver viewTreeObserver2 = htaVar.F;
                if (viewTreeObserver2 != null) {
                    if (!viewTreeObserver2.isAlive()) {
                        htaVar.F = view.getViewTreeObserver();
                    }
                    htaVar.F.removeGlobalOnLayoutListener(htaVar.r);
                }
                view.removeOnAttachStateChangeListener(this);
                return;
            case 20:
                ArrayList arrayList = ((wwa) this.b).e;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((uwa) obj).a();
                }
                return;
            default:
                uq9 uq9Var = (uq9) this.b;
                ViewTreeObserver viewTreeObserver3 = (ViewTreeObserver) uq9Var.d;
                if (viewTreeObserver3 != null) {
                    if (viewTreeObserver3.isAlive()) {
                        ((ViewTreeObserver) uq9Var.d).removeOnPreDrawListener((plc) uq9Var.c);
                    }
                    uq9Var.d = null;
                    return;
                }
                return;
        }
    }

    public wc() {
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
