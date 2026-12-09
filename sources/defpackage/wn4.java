package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.PhotoViewer;
public final class wn4 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final Runnable c;
    public final Object d;

    public wn4(Object obj, float f, Runnable runnable, byte b) {
        this.a = b;
        this.d = obj;
        this.b = f;
        this.c = runnable;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        r28 r28Var;
        u3b u3bVar;
        byte b = this.a;
        Runnable runnable = this.c;
        float f = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                zn4 zn4Var = (zn4) obj;
                zn4Var.h = f;
                zn4Var.i();
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 1:
                ke5 ke5Var = (ke5) obj;
                ke5Var.h = f;
                ke5Var.a.invalidate();
                je5 je5Var = (je5) runnable;
                if (je5Var != null) {
                    je5Var.run();
                    return;
                }
                return;
            case 2:
                t28 t28Var = (t28) obj;
                t28Var.n = f;
                t28Var.invalidate();
                if (animator == t28Var.r && (r28Var = (r28) runnable) != null) {
                    r28Var.run();
                    return;
                }
                return;
            case 3:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                photoViewer.o6 = null;
                photoViewer.e6 = 0.0f;
                photoViewer.a6 = 0.0f;
                photoViewer.f6 = 0.0f;
                float z1 = photoViewer.z1(false);
                photoViewer.d6 = z1;
                photoViewer.Z5 = z1;
                photoViewer.f0.invalidate();
                CropAreaView cropAreaView = photoViewer.D1.b.a;
                float z12 = photoViewer.z1(false);
                cropAreaView.o0 = 0.0f;
                cropAreaView.p0 = z12;
                cropAreaView.q0 = 0.0f;
                cropAreaView.r0 = 0.0f;
                cropAreaView.invalidate();
                photoViewer.D1.c.setRotated(false);
                if (Math.abs(f) > 0.0f) {
                    eg8 eg8Var = photoViewer.D1;
                    c63 c63Var = eg8Var.c;
                    if (c63Var != null) {
                        c63Var.b(0.0f);
                        c63Var.setRotated(false);
                    }
                    boolean m = eg8Var.b.m(f);
                    ImageView imageView = photoViewer.c1;
                    if (m) {
                        lxb.s(imageView, nwb.og, photoViewer.w2, PorterDuff.Mode.MULTIPLY);
                    } else {
                        imageView.setColorFilter((ColorFilter) null);
                    }
                }
                zt6 zt6Var = photoViewer.W4.c;
                if (zt6Var != null) {
                    zt6Var.b = 0.0f;
                    zt6Var.a = 0.0f;
                    zt6Var.f = 1.0f;
                    zt6Var.e = 1.0f;
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 4:
                v3b v3bVar = (v3b) obj;
                v3bVar.E = f;
                v3bVar.invalidate();
                if (animator == v3bVar.F && (u3bVar = (u3b) runnable) != null) {
                    u3bVar.run();
                    return;
                }
                return;
            default:
                gkb gkbVar = (gkb) obj;
                gkbVar.M = null;
                gkbVar.J = f;
                gkbVar.i();
                gkbVar.r.invalidate();
                gkbVar.n.invalidate();
                runnable.run();
                gkbVar.Q.e();
                dv7.e().k(102, 512);
                dv7.e().o();
                gkbVar.m();
                Runnable runnable2 = gkbVar.R;
                if (runnable2 != null) {
                    runnable2.run();
                    gkbVar.R = null;
                }
                gkbVar.r.invalidate();
                gkbVar.i0.invalidate();
                return;
        }
    }
}
