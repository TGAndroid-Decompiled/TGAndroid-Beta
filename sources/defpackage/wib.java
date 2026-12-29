package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import j$.util.Objects;
public class wib extends View {
    public final boolean H;
    public boolean I;
    public long J;
    private final Path K;
    public final vib L;
    public final sn a;
    public final mdc b;
    public final Paint c;
    public final Paint d;
    public LinearGradient e;
    public LinearGradient f;
    public final Matrix h;
    public final qw9 n;
    public final m61 r;
    public final boolean s;
    public final boolean w;
    public final boolean x;
    public final boolean y;

    public wib(Context context, FrameLayout frameLayout, mdc mdcVar) {
        super(context);
        boolean z;
        boolean z2;
        boolean z3 = true;
        this.c = new Paint(1);
        Paint paint = new Paint(1);
        this.d = paint;
        this.h = new Matrix();
        qw9 d0 = yle.d0(1174405119, 2, -1);
        this.n = d0;
        this.r = new m61(this);
        this.s = false;
        this.w = false;
        this.I = false;
        this.K = new Path();
        this.L = new vib(this, (byte) 1);
        this.b = mdcVar;
        boolean z4 = mdcVar instanceof tdc;
        if (!z4 && !(mdcVar instanceof ydc) && !(mdcVar instanceof xdc)) {
            z = false;
        } else {
            z = true;
        }
        this.s = z;
        if (!z4 && !(mdcVar instanceof ydc)) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.w = z2;
        if (!z4 && !(mdcVar instanceof ydc) && (mdcVar.coordinates.flags & 1) == 0) {
            z3 = false;
        }
        this.x = z3;
        this.H = z3;
        this.y = z3;
        this.a = new sn(frameLayout, 0L, 120L, new LinearInterpolator());
        paint.setStyle(Paint.Style.STROKE);
        d0.setCallback(this);
    }

    public final void b(Canvas canvas) {
        if (!this.H) {
            return;
        }
        float innerRadius = getInnerRadius();
        RectF rectF = nm.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        this.K.rewind();
        this.K.addRoundRect(rectF, innerRadius, innerRadius, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.K);
        int width = getWidth();
        int height = getHeight();
        qw9 qw9Var = this.n;
        qw9Var.setBounds(0, 0, width, height);
        qw9Var.draw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        qw9 qw9Var = this.n;
        m61 m61Var = this.r;
        if (action == 0) {
            if (getParent() instanceof View) {
                View view = (View) getParent();
                Objects.requireNonNull(view);
                m61Var.f = new de(view, (byte) 5);
            }
            m61Var.c(true);
            qw9Var.setHotspot(motionEvent.getX(), motionEvent.getY());
            qw9Var.setState(new int[]{16842919, 16842910});
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            m61Var.c(false);
            qw9Var.setState(new int[0]);
        }
        super.dispatchTouchEvent(motionEvent);
        return true;
    }

    public float getInnerRadius() {
        mdc mdcVar;
        ndc ndcVar;
        if ((getParent() instanceof View) && (mdcVar = this.b) != null && (ndcVar = mdcVar.coordinates) != null) {
            if ((ndcVar.flags & 1) != 0) {
                return (float) (((ndcVar.radius / 100.0d) * getWidth()) / getScaleX());
            }
            return getMeasuredHeight() * 0.2f;
        }
        return getMeasuredHeight() * 0.2f;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float innerRadius = getInnerRadius();
        b(canvas);
        if (this.w && this.I && this.e != null) {
            float measuredWidth = getMeasuredWidth() * 0.7f;
            float currentTimeMillis = ((float) (System.currentTimeMillis() - this.J)) / 600.0f;
            float measuredWidth2 = ((getMeasuredWidth() + measuredWidth) * currentTimeMillis) - measuredWidth;
            if (currentTimeMillis >= 1.0f) {
                this.I = false;
                return;
            }
            Matrix matrix = this.h;
            matrix.reset();
            matrix.postScale(measuredWidth / 40.0f, 1.0f);
            matrix.postTranslate(measuredWidth2, 0.0f);
            this.e.setLocalMatrix(matrix);
            LinearGradient linearGradient = this.e;
            Paint paint = this.c;
            paint.setShader(linearGradient);
            RectF rectF = nm.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas.drawRoundRect(rectF, innerRadius, innerRadius, paint);
            this.f.setLocalMatrix(matrix);
            LinearGradient linearGradient2 = this.f;
            Paint paint2 = this.d;
            paint2.setShader(linearGradient2);
            float O = nm.O(1.5f);
            paint2.setStrokeWidth(O);
            float f = O / 2.0f;
            rectF.inset(f, f);
            float f2 = innerRadius - f;
            canvas.drawRoundRect(rectF, f2, f2, paint2);
            invalidate();
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.n && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    public void a(Canvas canvas) {
    }
}
