package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import org.telegram.messenger.Utilities;
public final class y24 extends FrameLayout {
    public final byte a = 1;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;
    public Object f;
    public Object h;
    public final Object n;
    public final Object r;
    public Object s;
    public final Object w;

    public y24(kxa kxaVar, Activity activity, krd krdVar) {
        super(activity);
        this.w = kxaVar;
        LinearLayout linearLayout = new LinearLayout(activity);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(ord.Y(ord.u0(ord.c6, krdVar), 20, 20, 6, 6));
        m6h.b(linearLayout, 0.02f, 1.2f);
        addView(linearLayout, tzg.d(-1, -1.0f, 119, 4.0f, 4.0f, 4.0f, 4.0f));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        qsd.s(imageView, ord.ef, krdVar, PorterDuff.Mode.MULTIPLY);
        linearLayout.addView(imageView, tzg.r(40, 38, 51));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.h = frameLayout;
        linearLayout.addView(frameLayout, tzg.t(-2, -1, 115, 6, 0, 0, 0));
        this.n = new vg0[3];
        for (int i = 2; i >= 0; i--) {
            ((vg0[]) this.n)[i] = new vg0(activity);
            ((vg0[]) this.n)[i].setRoundRadius(an.M(6.0f));
            ((vg0[]) this.n)[i].setVisibility(8);
            int i2 = 32 - (i << 2);
            ((FrameLayout) this.h).addView(((vg0[]) this.n)[i], tzg.d(i2, i2, 19, i * 12, 0.0f, 0.0f, 0.0f));
        }
        vg0 vg0Var = new vg0(activity);
        this.r = vg0Var;
        vg0Var.setRoundRadius(an.M(4.0f));
        vg0Var.setVisibility(8);
        ((LinearLayout) this.b).addView(vg0Var, tzg.t(34, 34, 19, 6, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        ((LinearLayout) this.b).addView(frameLayout2, tzg.p(0, -1, 1.0f, 119));
        i5b i5bVar = new i5b(activity);
        this.d = i5bVar;
        i5bVar.setTextSize(14);
        i5bVar.setTypeface(an.o());
        qsd.W(i5bVar, ord.gf, krdVar);
        frameLayout2.addView(i5bVar, tzg.d(-1, 18.0f, 51, 8.0f, 2.0f, 8.0f, 0.0f));
        i5b i5bVar2 = new i5b(activity);
        this.e = i5bVar2;
        i5bVar2.setTextSize(14);
        int i3 = ord.Gl;
        qsd.W(i5bVar2, i3, krdVar);
        frameLayout2.addView(i5bVar2, tzg.d(-1, 18.0f, 51, 8.0f, 20.0f, 8.0f, 0.0f));
        i5b i5bVar3 = new i5b(activity);
        this.f = i5bVar3;
        i5bVar3.setTextSize(14);
        qsd.W(i5bVar3, i3, krdVar);
        i5bVar3.setAlpha(0.0f);
        frameLayout2.addView(i5bVar3, tzg.d(-1, 18.0f, 51, 8.0f, 20.0f, 8.0f, 0.0f));
        ImageView imageView2 = new ImageView(activity);
        this.s = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(2131231509);
        qsd.s(imageView2, ord.Fl, krdVar, PorterDuff.Mode.MULTIPLY);
        imageView2.setBackground(ord.d0(ord.u0(ord.c6, krdVar), 1, an.M(18.0f)));
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new nta(this, (byte) 1));
        ((LinearLayout) this.b).addView(imageView2, tzg.t(36, 36, 21, 0, 0, 4, 0));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        boolean z;
        switch (this.a) {
            case 0:
                RectF rectF = (RectF) this.r;
                Paint paint = (Paint) this.d;
                Paint paint2 = (Paint) this.b;
                int i = ord.b5;
                y34 y34Var = (y34) this.w;
                zt1 zt1Var = y34Var.o1;
                paint2.setColor(ord.u0(i, y34Var.K0));
                if (((Bitmap) this.e) == null) {
                    f = 1.0f;
                } else {
                    f = 0.85f;
                }
                paint2.setAlpha((int) (f * 255.0f));
                View[] viewPages = zt1Var.getViewPages();
                y34Var.w1 = 0.0f;
                for (View view : viewPages) {
                    if (view instanceof i34) {
                        i34 i34Var = (i34) view;
                        y34Var.w1 = (Utilities.i(1.0f - Math.abs(i34Var.getTranslationX() / i34Var.getMeasuredWidth()), 1.0f, 0.0f) * i34Var.b()) + y34Var.w1;
                        if (i34Var.getVisibility() == 0) {
                            i34Var.c();
                        }
                    }
                }
                go goVar = (go) this.n;
                if (y34Var.w1 <= 0.0f) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                boolean z2 = false;
                float f3 = goVar.f(false, f2);
                float paddingTop = (y34Var.w1 + zt1Var.getPaddingTop()) - an.Y1(f3, an.M(8.0f), zt1Var.getPaddingTop());
                RectF rectF2 = an.P;
                rectF2.set(y34Var.v0, paddingTop, getWidth() - y34Var.v0, an.M(8.0f) + getHeight());
                if (((Bitmap) this.e) != null) {
                    ((Matrix) this.h).reset();
                    ((Matrix) this.h).postScale(16.0f, 16.0f);
                    ((Matrix) this.h).postTranslate(0.0f, -getY());
                    ((BitmapShader) this.f).setLocalMatrix((Matrix) this.h);
                    canvas.drawRoundRect(rectF2, an.M(14.0f), an.M(14.0f), (Paint) this.c);
                }
                if (rectF2.top < an.m) {
                    z = true;
                } else {
                    z = false;
                }
                Boolean bool = (Boolean) this.s;
                if (bool == null || bool.booleanValue() != z) {
                    this.s = Boolean.valueOf(z);
                    Window window = y34Var.getWindow();
                    if (z && an.B(paint2.getColor()) >= 0.721f) {
                        z2 = true;
                    }
                    an.s3(window, z2);
                }
                float f4 = 1.0f - f3;
                canvas.drawRoundRect(rectF2, an.M(14.0f) * f4, an.M(14.0f) * f4, paint2);
                rectF.set((getWidth() - an.M(36.0f)) / 2.0f, an.M(9.66f) + paddingTop, (an.M(36.0f) + getWidth()) / 2.0f, paddingTop + an.M(13.66f));
                paint.setColor(1367573379);
                paint.setAlpha((int) (f4 * 81.0f));
                canvas.drawRoundRect(rectF, an.M(4.0f), an.M(4.0f), paint);
                canvas.save();
                canvas.clipRect(rectF2);
                super.dispatchDraw(canvas);
                canvas.restore();
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                if (motionEvent.getAction() == 0) {
                    float y = motionEvent.getY();
                    y34 y34Var = (y34) this.w;
                    if (y < y34Var.w1) {
                        y34Var.dismiss();
                        return true;
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        switch (this.a) {
            case 0:
                super.onDetachedFromWindow();
                Bitmap bitmap = (Bitmap) this.e;
                if (bitmap != null) {
                    bitmap.recycle();
                }
                ((Paint) this.c).setShader(null);
                return;
            default:
                super.onDetachedFromWindow();
                return;
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                y34 y34Var = (y34) this.w;
                if (((Bitmap) this.e) == null) {
                    krd krdVar = y34Var.K0;
                    if (krdVar == null) {
                        if (!ord.I.o()) {
                            return;
                        }
                    } else if (!krdVar.a()) {
                        return;
                    }
                    if (y34Var.v1 != null && pxa.o() > 0 && !il6.f()) {
                        Point point = an.q;
                        Bitmap createBitmap = Bitmap.createBitmap(point.x / 16, point.y / 16, Bitmap.Config.ARGB_8888);
                        ((kvb) y34Var.v1.b).R(16.0f, createBitmap);
                        Utilities.stackBlurBitmap(createBitmap, 8);
                        this.e = createBitmap;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        BitmapShader bitmapShader = new BitmapShader((Bitmap) this.e, tileMode, tileMode);
                        this.f = bitmapShader;
                        ((Paint) this.c).setShader(bitmapShader);
                        Matrix matrix = (Matrix) this.h;
                        if (matrix == null) {
                            matrix = new Matrix();
                            this.h = matrix;
                        }
                        matrix.postScale(16.0f, 16.0f);
                        ((BitmapShader) this.f).setLocalMatrix((Matrix) this.h);
                        invalidate();
                        return;
                    }
                    return;
                }
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                float min = Math.min(size2 * 0.45f, (an.M(350.0f) / 0.55f) * 0.45f);
                y34 y34Var = (y34) this.w;
                y34Var.q1 = min;
                zt1 zt1Var = y34Var.o1;
                zt1Var.setPadding(0, an.m, 0, 0);
                zt1Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                x34 x34Var = y34Var.p1;
                if (x34Var != null) {
                    x34Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), 0);
                }
                setMeasuredDimension(size, size2);
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void setTranslationY(float f) {
        switch (this.a) {
            case 0:
                super.setTranslationY(f);
                invalidate();
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public y24(y34 y34Var, Context context) {
        super(context);
        this.w = y34Var;
        this.b = new Paint(1);
        this.c = new Paint(3);
        this.d = new Paint(1);
        this.n = new go(this, 0L, 250L, d93.h);
        this.r = new RectF();
    }
}
