package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class wj8 extends o74 {
    public final owa A0;
    public final int B0;
    public boolean C0;
    public final sn D0;
    public final tx5 E0;
    public final Bitmap F0;
    public boolean G0;
    public boolean H0;
    public final Rect I0;
    public final Rect J0;
    public final Paint K0;
    private Path L0;
    public tv6 M0;
    public final TLObject v0;
    public final String w0;
    public final int x0;
    public boolean y0;
    public final sn z0;

    public wj8(Context context, PointF pointF, owa owaVar, String str, int i) {
        super(context, pointF);
        this.x0 = -1;
        this.y0 = false;
        this.C0 = false;
        new Paint(3);
        this.I0 = new Rect();
        this.J0 = new Rect();
        this.K0 = new Paint(3);
        setRotation(0.0f);
        setScale(1.0f);
        this.w0 = str;
        this.A0 = owaVar;
        tx5 tx5Var = new tx5(this, context);
        this.E0 = tx5Var;
        addView(tx5Var, euh.c(-1.0f, -1));
        i63 i63Var = i63.h;
        this.z0 = new sn(tx5Var, 0L, 500L, i63Var);
        this.D0 = new sn(tx5Var, 0L, 350L, i63Var);
        this.B0 = i;
        Bitmap q = fib.q(new ld3(str, (byte) 5), 1920, 1920, 0, false);
        this.F0 = q;
        if (q != null) {
            s(q);
        }
        k();
    }

    private String getImageFilter() {
        Point point = nm.q;
        int round = Math.round((Math.min(point.x, point.y) * 0.8f) / nm.p);
        return sh4.o(round, round, "_");
    }

    @Override
    public final n74 a() {
        return new vj8(this, getContext());
    }

    public int getAnchor() {
        return this.x0;
    }

    public owa getBaseSize() {
        return this.A0;
    }

    public int getContentHeight() {
        Bitmap bitmap = this.F0;
        if (bitmap == null) {
            return 1;
        }
        return bitmap.getHeight();
    }

    public int getContentWidth() {
        Bitmap bitmap = this.F0;
        if (bitmap == null) {
            return 1;
        }
        return bitmap.getWidth();
    }

    public int getOrientation() {
        return this.B0;
    }

    public Bitmap getSegmentedOutBitmap() {
        return null;
    }

    @Override
    public ag9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float scale = getScale();
        float M = (nm.M(64.0f) / scaleX) + (scale * getMeasuredWidth());
        float M2 = (nm.M(64.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float scale2 = getScale() * getMeasuredWidth();
        getMeasuredHeight();
        getScale();
        nm.M(64.0f);
        float u = y69.u(M, 2.0f, getPositionX(), scaleX);
        return new ag9(u, y69.u(M2, 2.0f, getPositionY(), scaleX), ((((nm.M(64.0f) / scaleX) + scale2) * scaleX) + u) - u, M2 * scaleX);
    }

    @Override
    public final void k() {
        owa owaVar = this.A0;
        float f = owaVar.a / 2.0f;
        float f2 = owaVar.b / 2.0f;
        tv6 tv6Var = this.M0;
        if (tv6Var != null) {
            f *= tv6Var.e;
            f2 *= tv6Var.f;
        }
        setX(getPositionX() - f);
        setY(getPositionY() - f2);
        m();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        owa owaVar = this.A0;
        float f = owaVar.a;
        float f2 = owaVar.b;
        tv6 tv6Var = this.M0;
        if (tv6Var != null) {
            f *= tv6Var.e;
            f2 *= tv6Var.f;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) f, 1073741824), View.MeasureSpec.makeMeasureSpec((int) f2, 1073741824));
    }

    public final String q(int i) {
        TLObject tLObject = this.v0;
        if (tLObject instanceof TLRPC.Photo) {
            TLRPC.PhotoSize y = pg4.y(((TLRPC.Photo) tLObject).sizes, 1000, false, null, false);
            try {
                pg4.I(i);
                return pg4.M(y, null, true, true).getAbsolutePath();
            } catch (Exception unused) {
            }
        }
        return this.w0;
    }

    public final void r(boolean z) {
        boolean z2 = !this.y0;
        this.y0 = z2;
        if (!z) {
            this.z0.g(z2, true);
        }
        tx5 tx5Var = this.E0;
        if (tx5Var != null) {
            tx5Var.invalidate();
        }
    }

    public final void s(Bitmap bitmap) {
        if (!this.H0 && !this.G0 && bitmap != null && Build.VERSION.SDK_INT >= 24) {
            l20 l20Var = new l20();
            l20Var.a = true;
            ktg a = q2i.a(new rob(l20Var));
            this.G0 = true;
            a.d(bx5.a(this.B0, bitmap)).addOnSuccessListener(new c18(this, (byte) 13)).addOnFailureListener(new ve8(this, bitmap, (byte) 7));
        }
    }

    public final void t(boolean z) {
        boolean z2 = !this.C0;
        this.C0 = z2;
        if (!z) {
            this.D0.g(z2, true);
        }
        tx5 tx5Var = this.E0;
        if (tx5Var != null) {
            tx5Var.invalidate();
        }
    }

    public wj8(Context context, PointF pointF, owa owaVar, TLObject tLObject) {
        super(context, pointF);
        this.x0 = -1;
        this.y0 = false;
        this.C0 = false;
        new Paint(3);
        this.I0 = new Rect();
        this.J0 = new Rect();
        this.K0 = new Paint(3);
        setRotation(0.0f);
        setScale(1.0f);
        this.v0 = tLObject;
        this.A0 = owaVar;
        tx5 tx5Var = new tx5(this, context);
        this.E0 = tx5Var;
        addView(tx5Var, euh.c(-1.0f, -1));
        i63 i63Var = i63.h;
        this.z0 = new sn(tx5Var, 0L, 500L, i63Var);
        this.D0 = new sn(tx5Var, 0L, 350L, i63Var);
        k();
    }
}
