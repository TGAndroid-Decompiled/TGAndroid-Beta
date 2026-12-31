package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import java.util.Locale;
public final class yd8 extends View {
    public int a;
    public boolean b;
    public boolean c;
    public float d;
    public final pa9 e;
    public final Paint f;
    public final Paint h;
    public final Paint n;
    public final TextPaint r;
    private Path s;
    public xd8 w;
    public final dx4 x;

    public yd8(Context context, dx4 dx4Var) {
        super(context);
        this.a = 0;
        this.c = true;
        this.e = new Object();
        Paint paint = new Paint(1);
        this.f = paint;
        Paint paint2 = new Paint(1);
        this.h = paint2;
        Paint paint3 = new Paint(1);
        this.n = paint3;
        TextPaint textPaint = new TextPaint(1);
        this.r = textPaint;
        this.s = new Path();
        setWillNotDraw(false);
        this.x = dx4Var;
        paint.setColor(-1711276033);
        paint.setStrokeWidth(pm.M(1.0f));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint2.setColor(-1711276033);
        paint2.setStrokeWidth(pm.M(2.0f));
        paint2.setStyle(style);
        paint3.setColor(-1);
        paint3.setStrokeWidth(pm.M(2.0f));
        paint3.setStyle(style);
        textPaint.setColor(-4210753);
        textPaint.setTextSize(pm.M(13.0f));
    }

    public final void a(int i, MotionEvent motionEvent) {
        de8 de8Var;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (i != 1) {
            if (i != 2) {
                if ((i == 3 || i == 4 || i == 5) && this.a != 0) {
                    this.a = 0;
                    return;
                }
                return;
            }
            float min = Math.min(2.0f, (this.d - y) / 8.0f);
            dx4 dx4Var = this.x;
            int i2 = dx4Var.a;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            de8Var = null;
                        } else {
                            de8Var = (de8) dx4Var.e;
                        }
                    } else {
                        de8Var = (de8) dx4Var.d;
                    }
                } else {
                    de8Var = (de8) dx4Var.c;
                }
            } else {
                de8Var = (de8) dx4Var.b;
            }
            int i3 = this.a;
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        if (i3 != 4) {
                            if (i3 == 5) {
                                de8Var.e = loa.y(de8Var.e, min, 100.0f, 0.0f);
                            }
                        } else {
                            de8Var.d = loa.y(de8Var.d, min, 100.0f, 0.0f);
                        }
                    } else {
                        de8Var.c = loa.y(de8Var.c, min, 100.0f, 0.0f);
                    }
                } else {
                    de8Var.b = loa.y(de8Var.b, min, 100.0f, 0.0f);
                }
            } else {
                de8Var.a = loa.y(de8Var.a, min, 100.0f, 0.0f);
            }
            invalidate();
            xd8 xd8Var = this.w;
            if (xd8Var != null) {
                ge8 ge8Var = ((zd8) xd8Var).a;
                ge8Var.g();
                ci4 ci4Var = ge8Var.p0;
                if (ci4Var != null) {
                    ci4Var.b(false, false, false);
                }
            }
            this.d = y;
        } else if (this.a != 0) {
        } else {
            pa9 pa9Var = this.e;
            this.a = (int) Math.floor(vp1.x(x, pa9Var.a, pa9Var.c / 5.0f, 1.0f));
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        de8 de8Var;
        String format;
        pa9 pa9Var = this.e;
        float f2 = pa9Var.c / 5.0f;
        int i = 0;
        int i2 = 0;
        while (true) {
            f = pa9Var.a;
            if (i2 >= 4) {
                break;
            }
            float f3 = f + f2 + (i2 * f2);
            float f4 = pa9Var.b;
            canvas.drawLine(f3, f4, f3, f4 + pa9Var.d, this.f);
            i2++;
        }
        float f5 = pa9Var.b;
        canvas.drawLine(f, f5 + pa9Var.d, f + pa9Var.c, f5, this.h);
        dx4 dx4Var = this.x;
        int i3 = dx4Var.a;
        int i4 = 3;
        Paint paint = this.n;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        de8Var = null;
                    } else {
                        paint.setColor(-13404165);
                        de8Var = (de8) dx4Var.e;
                    }
                } else {
                    paint.setColor(-15667555);
                    de8Var = (de8) dx4Var.d;
                }
            } else {
                paint.setColor(-1229492);
                de8Var = (de8) dx4Var.c;
            }
        } else {
            paint.setColor(-1);
            de8Var = (de8) dx4Var.b;
        }
        int i5 = 0;
        while (i5 < 5) {
            if (i5 != 0) {
                if (i5 != 1) {
                    if (i5 != 2) {
                        if (i5 != i4) {
                            if (i5 != 4) {
                                format = "";
                            } else {
                                format = String.format(Locale.US, "%.2f", Float.valueOf(de8Var.e / 100.0f));
                            }
                        } else {
                            format = String.format(Locale.US, "%.2f", Float.valueOf(de8Var.d / 100.0f));
                        }
                    } else {
                        format = String.format(Locale.US, "%.2f", Float.valueOf(de8Var.c / 100.0f));
                    }
                } else {
                    format = String.format(Locale.US, "%.2f", Float.valueOf(de8Var.b / 100.0f));
                }
            } else {
                format = String.format(Locale.US, "%.2f", Float.valueOf(de8Var.a / 100.0f));
            }
            TextPaint textPaint = this.r;
            canvas.drawText(format, (i5 * f2) + vp1.x(f2, textPaint.measureText(format), 2.0f, pa9Var.a), (pa9Var.b + pa9Var.d) - pm.M(4.0f), textPaint);
            i5++;
            i4 = 3;
        }
        float[] a = de8Var.a();
        invalidate();
        this.s.reset();
        while (true) {
            int length = a.length / 2;
            Path path = this.s;
            if (i < length) {
                float f6 = pa9Var.a;
                int i6 = i << 1;
                if (i == 0) {
                    path.moveTo((a[i6] * pa9Var.c) + f6, ((1.0f - a[i6 + 1]) * pa9Var.d) + pa9Var.b);
                } else {
                    path.lineTo((a[i6] * pa9Var.c) + f6, ((1.0f - a[i6 + 1]) * pa9Var.d) + pa9Var.b);
                }
                i++;
            } else {
                canvas.drawPath(path, paint);
                return;
            }
        }
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd8.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setDelegate(xd8 xd8Var) {
        this.w = xd8Var;
    }
}
