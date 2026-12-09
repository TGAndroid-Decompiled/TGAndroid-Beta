package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
public final class wb8 {
    public boolean f;
    public boolean g;
    public boolean h;
    private Path i;
    public Paint j;
    public Drawable k;
    public final e61 l;
    public boolean m;
    public final gn n;
    public int o;
    public final xb8 r;
    public final Paint a = new Paint(1);
    public final Paint b = new Paint(1);
    public final Paint c = new Paint(1);
    private final Path d = new Path();
    private final Path e = new Path();
    public final RectF p = new RectF();
    public final RectF q = new RectF();

    public wb8(xb8 xb8Var) {
        this.r = xb8Var;
        this.l = new e61(xb8Var);
        this.n = new gn(xb8Var, 0L, 320L, t63.h);
    }

    public final void a(Canvas canvas) {
        xb8 xb8Var = this.r;
        Paint paint = xb8Var.b;
        canvas.save();
        float a = this.l.a(0.05f);
        RectF rectF = this.p;
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        canvas.save();
        this.d.rewind();
        this.d.addCircle(rectF.centerX(), rectF.centerY(), Math.min(rectF.height() / 2.0f, rectF.width() / 2.0f), Path.Direction.CW);
        canvas.clipPath(this.d);
        canvas.drawPaint(this.a);
        if (this.f) {
            this.e.rewind();
            this.e.moveTo(rectF.right, rectF.top);
            this.e.lineTo(rectF.right, rectF.bottom);
            this.e.lineTo(rectF.left, rectF.bottom);
            this.e.close();
            canvas.drawPath(this.e, this.b);
        }
        canvas.restore();
        if (this.g) {
            canvas.save();
            RectF rectF2 = bm.P;
            float width = (rectF.width() * 0.315f) / 2.0f;
            rectF2.set(rectF.centerX() - width, rectF.centerY() - width, rectF.centerX() + width, rectF.centerY() + width);
            canvas.rotate(45.0f, rectF.centerX(), rectF.centerY());
            canvas.drawRoundRect(rectF2, bm.M(2.33f), bm.M(2.33f), this.c);
            canvas.restore();
        }
        float d = this.n.d(this.m);
        if (d > 0.0f) {
            paint.setStrokeWidth(bm.O(2.0f));
            paint.setColor(nwb.w0(nwb.d6, xb8Var.a));
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), (bm.U1(0.5f, -2.0f, d) * paint.getStrokeWidth()) + Math.min(rectF.height() / 2.0f, rectF.width() / 2.0f), paint);
        }
        if (this.h) {
            if (xb8Var.e) {
                if (this.k == null) {
                    Drawable drawable = xb8Var.getContext().getResources().getDrawable(2131232253);
                    this.k = drawable;
                    drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                }
                this.k.setBounds((int) op9.x(this.k.getIntrinsicWidth(), 2.0f, 1.2f, rectF.centerX()), (int) op9.x(this.k.getIntrinsicHeight(), 2.0f, 1.2f, rectF.centerY()), (int) k10.B(this.k.getIntrinsicWidth(), 2.0f, 1.2f, rectF.centerX()), (int) k10.B(this.k.getIntrinsicHeight(), 2.0f, 1.2f, rectF.centerY()));
                this.k.draw(canvas);
            } else {
                if (this.i == null) {
                    this.i = new Path();
                }
                if (this.j == null) {
                    Paint paint2 = new Paint(1);
                    this.j = paint2;
                    paint2.setColor(-1);
                    this.j.setStyle(Paint.Style.STROKE);
                    this.j.setStrokeCap(Paint.Cap.ROUND);
                }
                this.j.setStrokeWidth(bm.M(2.0f));
                this.i.rewind();
                float X1 = bm.X1(d, bm.M(5.0f), bm.M(4.0f));
                this.i.moveTo(rectF.centerX() - X1, rectF.centerY() - X1);
                this.i.lineTo(rectF.centerX() + X1, rectF.centerY() + X1);
                this.i.moveTo(rectF.centerX() + X1, rectF.centerY() - X1);
                this.i.lineTo(rectF.centerX() - X1, rectF.centerY() + X1);
                canvas.drawPath(this.i, this.j);
            }
        }
        canvas.restore();
    }

    public final void b(ni7 ni7Var) {
        boolean b;
        int e;
        int[] iArr;
        boolean z;
        xb8 xb8Var = this.r;
        iwb iwbVar = xb8Var.a;
        if (ni7Var == null) {
            return;
        }
        int[] iArr2 = ni7Var.g;
        int[] iArr3 = ni7Var.h;
        if (iwbVar == null) {
            b = nwb.I.o();
        } else {
            b = iwbVar.b();
        }
        byte b2 = xb8Var.c;
        Paint paint = this.b;
        Paint paint2 = this.a;
        boolean z2 = true;
        if (b2 == 1) {
            if (b && ni7Var.g() != ni7Var.f() && ni7Var.i() == ni7Var.f()) {
                paint2.setColor(ni7Var.e(1, iwbVar));
                paint.setColor(ni7Var.e(0, iwbVar));
            } else {
                paint2.setColor(ni7Var.e(0, iwbVar));
                paint.setColor(ni7Var.e(1, iwbVar));
            }
            this.c.setColor(ni7Var.e(2, iwbVar));
            int h = ni7Var.h(b);
            if (b) {
                iArr = iArr3;
            } else {
                iArr = iArr2;
            }
            if (h != iArr[0]) {
                z = true;
            } else {
                z = false;
            }
            this.f = z;
            int j = ni7Var.j(b);
            if (b) {
                iArr2 = iArr3;
            }
            if (j == iArr2[0]) {
                z2 = false;
            }
            this.g = z2;
            return;
        }
        paint2.setColor(ni7Var.e(0, iwbVar));
        if (ni7Var.o(b)) {
            e = ni7Var.e(1, iwbVar);
        } else {
            e = ni7Var.e(0, iwbVar);
        }
        paint.setColor(e);
        this.f = ni7Var.o(b);
        this.g = false;
    }
}
