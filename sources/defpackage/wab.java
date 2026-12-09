package defpackage;

import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class wab extends gf9 {
    public int c;
    public final ebb d;

    public wab(ebb ebbVar) {
        this.d = ebbVar;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        if (ig9Var.f == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        int length;
        ebb ebbVar = this.d;
        bbb[] bbbVarArr = ebbVar.h3;
        if (bbbVarArr == null) {
            length = 0;
        } else {
            length = bbbVarArr.length;
        }
        int i = length + 1;
        if (i != this.c) {
            uy8 uy8Var = ebbVar.u3;
            if (uy8Var != null) {
                uy8Var.requestLayout();
            }
            this.c = i;
        }
        return i;
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(ig9 ig9Var, int i) {
        ebb ebbVar;
        bbb[] bbbVarArr;
        boolean z = true;
        if (ig9Var.f == 1 && (bbbVarArr = (ebbVar = this.d).h3) != null) {
            int i2 = i - 1;
            bbb bbbVar = bbbVarArr[i2];
            final abb abbVar = (abb) ig9Var.a;
            if (ebbVar.v3 != i2) {
                z = false;
            }
            abbVar.getClass();
            if (!TextUtils.isEmpty(bbbVar.d)) {
                abbVar.setContentDescription(bbbVar.d);
            } else if (!TextUtils.isEmpty(bbbVar.a)) {
                abbVar.setContentDescription(bbbVar.a);
            } else {
                abbVar.setContentDescription(null);
            }
            ValueAnimator valueAnimator = abbVar.H;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                abbVar.H = null;
            }
            abbVar.setImageResource(0);
            abbVar.a();
            final boolean I1 = abbVar.I.I1();
            abbVar.x = false;
            abbVar.E = 1.0f;
            qm.g(njc.t0).b(bbbVar.c, new nm() {
                @Override
                public final void a(TLRPC.Document document) {
                    abb abbVar2 = abb.this;
                    abbVar2.setOnlyLastFrame(!I1);
                    abbVar2.g(24, 24, document);
                    abbVar2.d();
                }
            });
            bm.g3(new n7b(abbVar, (byte) 4), 60L);
            abbVar.l(z, false);
            abbVar.setAlpha(ebbVar.x3);
            abbVar.setScaleX(ebbVar.x3);
            abbVar.setScaleY(ebbVar.x3);
            abbVar.j();
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        abb abbVar;
        ebb ebbVar = this.d;
        if (i == 0) {
            uy8 uy8Var = new uy8((byte) 11, ebbVar.getContext(), this);
            ebbVar.u3 = uy8Var;
            abbVar = uy8Var;
        } else {
            abbVar = new abb(ebbVar, ebbVar.getContext());
        }
        return new ig9(abbVar);
    }

    @Override
    public final void y(ig9 ig9Var) {
        boolean z = true;
        if (ig9Var.f == 1) {
            abb abbVar = (abb) ig9Var.a;
            if (this.d.v3 != ig9Var.b() - 1) {
                z = false;
            }
            abbVar.l(z, false);
            abbVar.j();
        }
    }
}
