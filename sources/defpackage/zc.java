package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.os.Trace;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Iterator;
import org.telegram.ui.Components.l;
import org.telegram.ui.LaunchActivity;
public final class zc extends View {
    public final byte a;
    public Object b;
    public final Object c;
    public Object d;

    public zc(Activity activity, byte b) {
        super(activity);
        this.a = b;
        switch (b) {
            case 10:
                super(activity);
                Paint paint = new Paint(1);
                this.c = paint;
                paint.setColor(-14538189);
                he0 he0Var = new he0(this, false);
                this.b = he0Var;
                he0Var.p = nm.M(100.0f);
                he0Var.o = nm.M(30.0f);
                he0Var.x = false;
                he0Var.s = nm.M(24.0f);
                he0Var.h(nm.M(18.0f));
                he0Var.t = 0.58f;
                return;
            default:
                this.c = new fo0(320L, this, h63.h);
                this.b = activity.getResources().getDrawable(2131232521).mutate();
                this.d = activity.getResources().getDrawable(2131231514).mutate();
                return;
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 1:
                RectF rectF = (RectF) this.b;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                dha dhaVar = (dha) obj;
                aje.H1(this, ((yv1) this.d).q1, dhaVar);
                canvas.drawRoundRect(rectF, nm.M(18.0f), nm.M(18.0f), dhaVar.b(1.0f, 1));
                super.dispatchDraw(canvas);
                return;
            case 5:
                int[] iArr = (int[]) obj;
                ub ubVar = (ub) this.b;
                zf5 zf5Var = (zf5) this.d;
                Matrix matrix = zf5Var.f;
                if (zf5Var.h > 0.0f && zf5Var.d != null) {
                    matrix.reset();
                    float width = getWidth() / zf5Var.c.getWidth();
                    matrix.postScale(width, width);
                    zf5Var.e.setLocalMatrix(matrix);
                    zf5Var.d.setAlpha((int) (zf5Var.h * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), zf5Var.d);
                } else {
                    canvas2 = canvas;
                }
                if (ubVar.isAttachedToWindow() && ubVar.getAlpha() > 0.5f) {
                    ubVar.getLocationInWindow(iArr);
                } else {
                    zf5Var.dismiss();
                }
                canvas2.save();
                canvas2.translate(iArr[0] - ((1.0f - ubVar.getScaleX()) * ubVar.getMeasuredWidth()), iArr[1] - ((1.0f - ubVar.getScaleY()) * ubVar.getMeasuredHeight()));
                if (((ag5) ubVar.b).a(canvas2, ubVar.getMeasuredWidth(), zf5Var.h)) {
                    invalidate();
                }
                canvas2.restore();
                return;
            case 6:
                super.dispatchDraw(canvas);
                int M = nm.M(48.0f);
                jj5 jj5Var = (jj5) this.d;
                int i = M + ((int) jj5Var.b.f);
                Paint paint = (Paint) obj;
                paint.setColor(jj5Var.getThemedColor(aje.m8));
                RectF rectF2 = (RectF) this.b;
                rectF2.set(0.0f, 0.0f, getMeasuredWidth(), jj5.n0(jj5Var).getMeasuredHeight() + i);
                jj5Var.v0(canvas, rectF2, paint);
                return;
            case 8:
                iwe iweVar = (iwe) this.d;
                uo uoVar = iweVar.e;
                float i2 = uoVar.i();
                if (i2 > 0.0f) {
                    float V1 = nm.V1(0.6f, 1.0f, i2);
                    float max = Math.max(nm.M(16.66f), uoVar.c() + nm.M(10.0f));
                    RectF rectF3 = nm.P;
                    rectF3.set(0.0f, 0.0f, max, getHeight());
                    canvas.save();
                    canvas.scale(V1, V1, rectF3.centerX(), rectF3.centerY());
                    eo eoVar = (eo) obj;
                    eoVar.setColor(eoVar.b.a(aje.u0(iweVar.M, eoVar.a), false));
                    eoVar.setColor(ro2.f(iweVar.J, eoVar.getColor(), iwe.a(iweVar)));
                    eoVar.setAlpha((int) (eoVar.getAlpha() * i2));
                    canvas.drawRoundRect(rectF3, nm.M(8.33f), nm.M(8.33f), eoVar);
                    uoVar.p(rectF3);
                    uoVar.C = (int) (i2 * 255.0f);
                    uoVar.u(aje.u0(aje.Q8, (wie) this.b));
                    uoVar.draw(canvas);
                    canvas.restore();
                }
                super.dispatchDraw(canvas);
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 9:
                super.onAttachedToWindow();
                ViewTreeObserver viewTreeObserver = getViewTreeObserver();
                this.d = viewTreeObserver;
                viewTreeObserver.addOnDrawListener((lw4) this.b);
                return;
            case 10:
            default:
                super.onAttachedToWindow();
                return;
            case 11:
                super.onAttachedToWindow();
                if (((f79) this.b) != null) {
                    postDelayed((ehf) this.d, 200L);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        switch (this.a) {
            case 9:
                super.onDetachedFromWindow();
                ViewTreeObserver viewTreeObserver = (ViewTreeObserver) this.d;
                if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                    ((ViewTreeObserver) this.d).removeOnDrawListener((lw4) this.b);
                }
                this.d = null;
                return;
            case 10:
            default:
                super.onDetachedFromWindow();
                return;
            case 11:
                super.onDetachedFromWindow();
                ehf ehfVar = (ehf) this.d;
                removeCallbacks(ehfVar);
                ehfVar.run();
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        float f;
        byte b = this.a;
        float f2 = 1.0f;
        Object obj = this.c;
        switch (b) {
            case 0:
                RectF rectF = (RectF) this.b;
                Paint paint = (Paint) obj;
                paint.setColor(aje.q1((((((float) Math.sin(SystemClock.elapsedRealtime() / 220.0d)) * 0.5f) + 0.5f) * 0.05f) + 0.06f, aje.u0(aje.y8, ((bd) this.d).d)));
                if (ki6.a0) {
                    M = getWidth() - nm.M(16.0f);
                } else {
                    M = nm.M(16.0f);
                }
                float f3 = M;
                if (ki6.a0) {
                    f2 = -1.0f;
                }
                rectF.set(Math.min(f3, (nm.M(110.0f) * f2) + f3), nm.M(11.0f), Math.max(f3, (nm.M(110.0f) * f2) + f3), nm.M(23.0f));
                canvas.drawRoundRect(rectF, nm.M(6.0f), nm.M(6.0f), paint);
                rectF.set(Math.min(f3, (nm.M(170.0f) * f2) + f3), nm.M(32.0f), Math.max(f3, (f2 * nm.M(170.0f)) + f3), nm.M(42.0f));
                canvas.drawRoundRect(rectF, nm.M(5.0f), nm.M(5.0f), paint);
                invalidate();
                return;
            case 1:
            case 5:
            case 6:
            case 8:
            default:
                super.onDraw(canvas);
                return;
            case 2:
                int[] iArr = (int[]) this.b;
                int[] iArr2 = (int[]) obj;
                l lVar = (l) this.d;
                if (lVar.P != null && lVar.getVisibility() == 0) {
                    lVar.getLocationInWindow(iArr2);
                    getLocationInWindow(iArr);
                    lVar.P.d(canvas, iArr2[0] - iArr[0], iArr2[1] - iArr[1]);
                    return;
                }
                return;
            case 3:
                int width = getWidth();
                float M2 = nm.M(10.0f);
                float M3 = (width - M2) - nm.M(10.0f);
                float height = getHeight() - nm.M(8.0f);
                oq4 oq4Var = (oq4) this.d;
                float f4 = oq4Var.N;
                if (f4 != 0.0f) {
                    f = M2;
                    canvas.drawLine(f, height, (f4 * M3) + M2, height, (Paint) this.b);
                } else {
                    f = M2;
                }
                canvas.drawLine(f, height, (M3 * oq4Var.M) + f, height, (Paint) obj);
                return;
            case 4:
                RectF rectF2 = (RectF) this.b;
                Paint paint2 = (Paint) obj;
                if (((rpc) this.d) != null) {
                    if (paint2.getShader() == null && getWidth() > 0) {
                        rpc rpcVar = (rpc) this.d;
                        paint2.setShader(new RadialGradient(getWidth() / 2.0f, getHeight() / 2.0f, getWidth() * 0.7f, new int[]{rpcVar.center_color | (-16777216), rpcVar.edge_color | (-16777216)}, (float[]) null, Shader.TileMode.CLAMP));
                    }
                    rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                    canvas.drawRoundRect(rectF2, nm.M(6.0f), nm.M(6.0f), paint2);
                    return;
                }
                return;
            case 7:
                super.onDraw(canvas);
                float f5 = ((fo0) obj).e;
                ru3.b(canvas, (Drawable) this.b, 1.0f - f5);
                ru3.b(canvas, (Drawable) this.d, f5);
                return;
            case 9:
                Trace.beginSection("OnPostDraw");
                try {
                    Iterator it = ((wg9) obj).iterator();
                    while (it.hasNext()) {
                        ((u55) it.next()).b();
                    }
                    return;
                } finally {
                    Trace.endSection();
                }
            case 10:
                he0 he0Var = (he0) this.b;
                if (((qfe) this.d) != null) {
                    float c = he0Var.c() + nm.M(4.0f) + nm.M(7.0f) + ((qfe) this.d).c + nm.M(13.0f);
                    RectF rectF3 = nm.P;
                    rectF3.set((getWidth() - c) / 2.0f, 0.0f, (getWidth() + c) / 2.0f, getHeight());
                    float M4 = nm.M(30.0f) / 2.0f;
                    canvas.drawRoundRect(rectF3, M4, M4, (Paint) obj);
                    canvas.save();
                    canvas.translate(rectF3.left + nm.M(4.0f), 0.0f);
                    he0Var.g(canvas);
                    canvas.translate(he0Var.A + nm.M(7.0f), 0.0f);
                    ((qfe) this.d).c(0.0f, M4, 1.0f, -1, canvas);
                    canvas.restore();
                    return;
                }
                return;
            case 11:
                g79 g79Var = (g79) obj;
                g79Var.e(canvas, 0.0f, 0.0f, getWidth());
                if (g79Var.o < 1.0f || g79Var.l > 0) {
                    invalidate();
                    return;
                }
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 8:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.max(nm.M(16.66f), ((iwe) this.d).e.d + nm.M(10.0f)), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(16.66f), 1073741824));
                return;
            case 9:
            default:
                super.onMeasure(i, i2);
                return;
            case 10:
                setMeasuredDimension(View.MeasureSpec.getSize(i), nm.M(30.0f));
                return;
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 7:
                super.onSizeChanged(i, i2, i3, i4);
                float f = i / 2.0f;
                float f2 = i2 / 2.0f;
                ru3.d((Drawable) this.b, f, f2, 17);
                ru3.d((Drawable) this.d, f, f2, 17);
                return;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.a) {
            case 8:
                if (((iwe) this.d).e != drawable && !super.verifyDrawable(drawable)) {
                    return false;
                }
                return true;
            default:
                return super.verifyDrawable(drawable);
        }
    }

    public zc(bd bdVar, Context context) {
        super(context);
        this.a = (byte) 0;
        this.d = bdVar;
        this.c = new Paint(1);
        this.b = new RectF();
    }

    public zc(jj5 jj5Var, Context context) {
        super(context);
        this.a = (byte) 6;
        this.d = jj5Var;
        this.b = new RectF();
        this.c = new Paint(1);
    }

    public zc(Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 9:
                super(context);
                this.c = new wg9(0, false);
                this.b = new lw4(this, (byte) 1);
                return;
            default:
                this.c = new Paint(1);
                this.b = new RectF();
                return;
        }
    }

    public zc(oq4 oq4Var, Activity activity) {
        super(activity);
        this.a = (byte) 3;
        this.d = oq4Var;
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        paint.setColor(-1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setStrokeWidth(nm.M(2.0f));
        paint2.setColor(paint.getColor());
        paint2.setAlpha((int) (paint.getAlpha() * 0.3f));
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        paint2.setStrokeWidth(nm.M(2.0f));
    }

    public zc(iwe iweVar, Context context, wie wieVar) {
        super(context);
        this.a = (byte) 8;
        this.d = iweVar;
        this.b = wieVar;
        this.c = new eo(this, wieVar);
        iweVar.e.setCallback(this);
    }

    public zc(l lVar, Context context) {
        super(context);
        this.a = (byte) 2;
        this.d = lVar;
        this.c = new int[2];
        this.b = new int[2];
    }

    public zc(Context context, f79 f79Var) {
        super(context);
        this.a = (byte) 11;
        g79 g79Var = new g79();
        this.c = g79Var;
        this.d = new ehf(this, (byte) 15);
        if (g79Var.y != -16777216 || g79Var.z == null) {
            g79Var.y = -16777216;
            g79Var.z = new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN);
        }
        this.b = f79Var;
    }

    public zc(yv1 yv1Var, Context context) {
        super(context);
        this.a = (byte) 1;
        this.d = yv1Var;
        this.b = new RectF();
        this.c = new dha(yv1Var.Na);
    }

    public zc(zf5 zf5Var, LaunchActivity launchActivity, ub ubVar) {
        super(launchActivity);
        this.a = (byte) 5;
        this.d = zf5Var;
        this.b = ubVar;
        this.c = new int[2];
    }
}
