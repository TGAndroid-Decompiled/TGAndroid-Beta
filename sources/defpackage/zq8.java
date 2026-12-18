package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.ContextThemeWrapper;
import android.widget.FrameLayout;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.z;
public final class zq8 extends yd1 {
    private final Path w1;
    public final PhotoViewer x1;

    public zq8(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper, z zVar, l4b l4bVar, FrameLayout frameLayout, f6c f6cVar, tn0 tn0Var, hp8 hp8Var) {
        super(contextThemeWrapper, zVar, l4bVar, frameLayout, f6cVar, tn0Var, hp8Var);
        this.x1 = photoViewer;
        this.w1 = new Path();
    }

    @Override
    public final void A() {
        Drawable[] drawableArr = PhotoViewer.i9;
        this.x1.v2();
    }

    @Override
    public final void B() {
        z();
        yq8 yq8Var = this.x1.Y1;
        if (yq8Var != null) {
            yq8Var.z();
        }
    }

    @Override
    public final boolean G() {
        ps8 ps8Var = this.x1.d;
        if (ps8Var != null && ps8Var.l()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean e() {
        PhotoViewer photoViewer = this.x1;
        w41 w41Var = photoViewer.w7;
        if (w41Var != null && w41.x == w41Var) {
            return false;
        }
        return photoViewer.c2(photoViewer.i0);
    }

    @Override
    public final boolean g() {
        return true;
    }

    @Override
    public final void h(xn0 xn0Var, Canvas canvas, RectF rectF, float f, boolean z, float f2, float f3, boolean z2) {
        int i;
        int i2;
        canvas.save();
        this.w1.rewind();
        this.w1.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.clipPath(this.w1);
        PhotoViewer photoViewer = this.x1;
        if (z2) {
            canvas.translate(((-getX()) - photoViewer.c2.getX()) + f2, ((-getY()) - photoViewer.c2.getY()) + f3);
        } else {
            canvas.translate(f2, f3);
        }
        if (z) {
            i = -8882056;
        } else {
            i = -14277082;
        }
        int p1 = j6c.p1(1.0f, i);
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
        int p12 = j6c.p1(1.0f, i2);
        boolean z4 = !z;
        if (!z && z2) {
            z3 = true;
        }
        photoViewer.P(canvas, xn0Var, p1, p12, false, z4, z3);
        canvas.restore();
    }

    @Override
    public final void invalidate() {
        byte b;
        if (hwa.Y && ((b = this.x1.p4) == 1 || b == 2 || b == 3)) {
            return;
        }
        super.invalidate();
    }

    @Override
    public final boolean l(float f, float f2) {
        if (!this.s0 && this.x1.w4 != 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void w() {
        boolean z = true;
        this.Q.setReversed(true);
        this.Q.getAdapter().c = false;
        this.Q.getAdapter().d = false;
        this.Q.getAdapter().e = false;
        PhotoViewer photoViewer = this.x1;
        zw1 zw1Var = photoViewer.n4;
        qd1 qd1Var = this.Q;
        if (zw1Var != null) {
            qd1Var.getAdapter().q0 = false;
            this.Q.getAdapter().V(photoViewer.n4.v8);
            pd7 adapter = this.Q.getAdapter();
            if (photoViewer.n4.e == null) {
                z = false;
            }
            adapter.i0 = z;
        } else {
            qd1Var.getAdapter().q0 = true;
            this.Q.getAdapter().V(null);
            this.Q.getAdapter().i0 = false;
        }
        this.Q.getAdapter().j0 = false;
        this.Q.setLayoutParams(zdf.e(-1, -1, 51));
    }

    @Override
    public final void x(int r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zq8.x(int):void");
    }

    @Override
    public final void y() {
        qd1 qd1Var = this.Q;
        if (qd1Var != null) {
            qd1Var.setTranslationY(getEditTextHeight());
        }
    }
}
