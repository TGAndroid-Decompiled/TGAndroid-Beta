package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
public final class w2d implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public w2d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        float f;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                x2d x2dVar = (x2d) obj;
                vh2 vh2Var = x2dVar.a;
                vh2Var.c(!vh2Var.b(), true);
                x2dVar.c.setEnabled(x2dVar.a.b());
                ViewPropertyAnimator animate = x2dVar.c.animate();
                if (x2dVar.a.b()) {
                    f = 1.0f;
                } else {
                    f = 0.5f;
                }
                animate.alpha(f).start();
                return;
            default:
                z71 z71Var = (z71) obj;
                switch (z71Var.f) {
                    case 0:
                        ((a81) z71Var.h).r.G.m(null, (o71) z71Var.getTag(), true);
                        return;
                    default:
                        ((f81) z71Var.h).n.G.m(null, (o71) z71Var.getTag(), true);
                        return;
                }
        }
    }
}
