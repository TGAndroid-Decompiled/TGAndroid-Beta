package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.ContextThemeWrapper;
import android.widget.FrameLayout;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.z;
public final class zl8 extends ed1 {
    private final Path t1;
    public final PhotoViewer u1;

    public zl8(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper, z zVar, oya oyaVar, FrameLayout frameLayout, k0c k0cVar, an0 an0Var, gk8 gk8Var) {
        super(contextThemeWrapper, zVar, oyaVar, frameLayout, k0cVar, an0Var, gk8Var);
        this.u1 = photoViewer;
        this.t1 = new Path();
    }

    @Override
    public final void A() {
        Drawable[] drawableArr = PhotoViewer.f9;
        this.u1.w2();
    }

    @Override
    public final void B() {
        z();
        yl8 yl8Var = this.u1.V1;
        if (yl8Var != null) {
            yl8Var.z();
        }
    }

    @Override
    public final boolean G() {
        qn8 qn8Var = this.u1.d;
        if (qn8Var != null && qn8Var.l()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean e() {
        PhotoViewer photoViewer = this.u1;
        b41 b41Var = photoViewer.t7;
        if (b41Var != null && b41.x == b41Var) {
            return false;
        }
        return photoViewer.d2(photoViewer.f0);
    }

    @Override
    public final boolean g() {
        return true;
    }

    @Override
    public final void h(en0 en0Var, Canvas canvas, RectF rectF, float f, boolean z, float f2, float f3, boolean z2) {
        int i;
        int i2;
        canvas.save();
        this.t1.rewind();
        this.t1.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.clipPath(this.t1);
        PhotoViewer photoViewer = this.u1;
        if (z2) {
            canvas.translate(((-getX()) - photoViewer.Z1.getX()) + f2, ((-getY()) - photoViewer.Z1.getY()) + f3);
        } else {
            canvas.translate(f2, f3);
        }
        if (z) {
            i = -8882056;
        } else {
            i = -14277082;
        }
        int p1 = p0c.p1(1.0f, i);
        boolean z3 = false;
        if (z2) {
            if (z) {
                i2 = 0;
            } else {
                i2 = 855638016;
            }
        } else {
            i2 = 1140850688;
        }
        int p12 = p0c.p1(1.0f, i2);
        boolean z4 = !z;
        if (!z && z2) {
            z3 = true;
        }
        photoViewer.Q(canvas, en0Var, p1, p12, false, z4, z3);
        canvas.restore();
    }

    @Override
    public final void invalidate() {
        byte b;
        if (hqa.X && ((b = this.u1.m4) == 1 || b == 2 || b == 3)) {
            return;
        }
        super.invalidate();
    }

    @Override
    public final boolean l(float f, float f2) {
        if (!this.p0 && this.u1.t4 != 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void w() {
        boolean z = true;
        this.N.setReversed(true);
        this.N.getAdapter().c = false;
        this.N.getAdapter().d = false;
        this.N.getAdapter().e = false;
        PhotoViewer photoViewer = this.u1;
        zv1 zv1Var = photoViewer.k4;
        wc1 wc1Var = this.N;
        if (zv1Var != null) {
            wc1Var.getAdapter().n0 = false;
            this.N.getAdapter().V(photoViewer.k4.u8);
            b97 adapter = this.N.getAdapter();
            if (photoViewer.k4.e == null) {
                z = false;
            }
            adapter.f0 = z;
        } else {
            wc1Var.getAdapter().n0 = true;
            this.N.getAdapter().V(null);
            this.N.getAdapter().f0 = false;
        }
        this.N.getAdapter().g0 = false;
        this.N.setLayoutParams(n6f.e(-1, -1, 51));
    }

    @Override
    public final void x(int r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zl8.x(int):void");
    }

    @Override
    public final void y() {
        wc1 wc1Var = this.N;
        if (wc1Var != null) {
            wc1Var.setTranslationY(getEditTextHeight());
        }
    }
}
