package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import java.util.ArrayList;
public abstract class ym7 extends FrameLayout {
    public final RectF E;
    public final Paint F;
    public final RectF G;
    public final RectF H;
    private final Path I;
    public boolean J;
    public final lm K;
    public upb L;
    private final Path M;
    public boolean N;
    public final im0 a;
    public final va b;
    public ArrayList c;
    public ArrayList d;
    public ArrayList e;
    public int f;
    public final ja7 h;
    public final h51 n;
    public final RectF r;
    public final RectF s;
    public final Paint w;
    public upb x;
    private final Path y;

    public ym7(Activity activity, d73 d73Var, em0 em0Var) {
        super(activity);
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new ArrayList();
        final rfb rfbVar = (rfb) this;
        this.h = new ja7(rfbVar, (byte) 5);
        this.n = new h51(this);
        this.r = new RectF();
        this.s = new RectF();
        Paint paint = new Paint(1);
        this.w = paint;
        Path path = new Path();
        this.y = path;
        this.E = new RectF();
        this.F = new Paint(1);
        this.G = new RectF();
        this.H = new RectF();
        this.I = new Path();
        this.K = new lm(this, 0L, 320L, q53.h);
        this.M = new Path();
        this.N = true;
        path.rewind();
        path.moveTo(-gl.M(4.33f), -gl.M(4.33f));
        path.lineTo(gl.M(4.33f), gl.M(4.33f));
        path.moveTo(-gl.M(4.33f), gl.M(4.33f));
        path.lineTo(gl.M(4.33f), -gl.M(4.33f));
        this.a = new im0(em0Var, this, 0, !rfbVar.P.s0.c());
        setPadding(gl.M(12.0f), gl.M(12.0f), gl.M(12.0f), gl.M(44.0f));
        va vaVar = new va(rfbVar, activity, dgc.t0, (tm7) new ohc() {
            @Override
            public final void a(Object obj, Object obj2) {
                boolean z;
                byte b = r2;
                int i = 0;
                rfb rfbVar2 = rfbVar;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        qec qecVar = (qec) obj2;
                        qecVar.M();
                        int i2 = 0;
                        for (int i3 = 0; i3 < rfbVar2.d.size(); i3++) {
                            Integer num = (Integer) rfbVar2.d.get(i3);
                            int intValue = num.intValue();
                            int i4 = wm7.b;
                            hdc L = hdc.L(wm7.class);
                            L.d = intValue;
                            L.H = (ddb) rfbVar2.c.get(intValue);
                            L.A = i2;
                            if (rfbVar2.f == intValue) {
                                z = true;
                            } else {
                                z = false;
                            }
                            L.M(z);
                            L.f = rfbVar2.e.contains(num);
                            L.E = new w0(rfbVar2, intValue, (byte) 12);
                            arrayList.add(L);
                            if (rfbVar2.e.contains(num)) {
                                i2++;
                            }
                        }
                        qecVar.L();
                        return;
                    default:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        rfbVar2.d.clear();
                        int size = arrayList2.size();
                        while (i < size) {
                            Object obj3 = arrayList2.get(i);
                            i++;
                            rfbVar2.d.add(Integer.valueOf(((hdc) obj3).d));
                        }
                        gl.e0(rfbVar2.b, new vl7(rfbVar2, (byte) 1));
                        return;
                }
            }
        }, new gp6(rfbVar, (byte) 15), d73Var);
        this.b = vaVar;
        vaVar.g3.r = false;
        vaVar.setClipToPadding(false);
        vaVar.setClipChildren(false);
        vaVar.setPadding(gl.M(2.0f), 0, gl.M(2.0f), 0);
        addView(vaVar, vxe.e(-2, 120, 85));
        vaVar.F1(true);
        vaVar.K1(new ohc() {
            @Override
            public final void a(Object obj, Object obj2) {
                boolean z;
                byte b = r2;
                int i = 0;
                rfb rfbVar2 = rfbVar;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        qec qecVar = (qec) obj2;
                        qecVar.M();
                        int i2 = 0;
                        for (int i3 = 0; i3 < rfbVar2.d.size(); i3++) {
                            Integer num = (Integer) rfbVar2.d.get(i3);
                            int intValue = num.intValue();
                            int i4 = wm7.b;
                            hdc L = hdc.L(wm7.class);
                            L.d = intValue;
                            L.H = (ddb) rfbVar2.c.get(intValue);
                            L.A = i2;
                            if (rfbVar2.f == intValue) {
                                z = true;
                            } else {
                                z = false;
                            }
                            L.M(z);
                            L.f = rfbVar2.e.contains(num);
                            L.E = new w0(rfbVar2, intValue, (byte) 12);
                            arrayList.add(L);
                            if (rfbVar2.e.contains(num)) {
                                i2++;
                            }
                        }
                        qecVar.L();
                        return;
                    default:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        rfbVar2.d.clear();
                        int size = arrayList2.size();
                        while (i < size) {
                            Object obj3 = arrayList2.get(i);
                            i++;
                            rfbVar2.d.add(Integer.valueOf(((hdc) obj3).d));
                        }
                        gl.e0(rfbVar2.b, new vl7(rfbVar2, (byte) 1));
                        return;
                }
            }
        }, true);
        d(false, false);
        setWillNotDraw(false);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setColor(-1);
    }

    public abstract void a(im0 im0Var, Canvas canvas, RectF rectF, float f);

    public final void b(Canvas canvas, RectF rectF, float f, float f2) {
        int i = (f2 > 1.0f ? 1 : (f2 == 1.0f ? 0 : -1));
        if (i < 0) {
            canvas.saveLayerAlpha(rectF, (int) (255.0f * f2), 31);
        }
        boolean c = ((rfb) this).P.s0.c();
        Paint paint = this.F;
        im0 im0Var = this.a;
        if (c) {
            a(im0Var, canvas, rectF, f);
            paint.setAlpha(38);
            canvas.drawRoundRect(rectF, f, f, paint);
        } else {
            Paint[] d = im0Var.d();
            if (d[1] == null) {
                paint.setAlpha(128);
                canvas.drawRoundRect(rectF, f, f, paint);
            } else {
                Paint paint2 = d[0];
                if (paint2 != null) {
                    canvas.drawRoundRect(rectF, f, f, paint2);
                }
                Paint paint3 = d[1];
                if (paint3 != null) {
                    canvas.drawRoundRect(rectF, f, f, paint3);
                }
                paint.setAlpha((int) (f2 * 51.0f));
                canvas.drawRoundRect(rectF, f, f, paint);
            }
        }
        if (i < 0) {
            canvas.restore();
        }
    }

    public final int c(int i) {
        if (!this.d.contains(Integer.valueOf(i))) {
            return -1;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < Math.min(i, this.c.size()); i3++) {
            if (this.d.contains(Integer.valueOf(i3))) {
                i2++;
            }
        }
        return i2;
    }

    public final void d(boolean z, boolean z2) {
        int i;
        float f;
        float f2;
        if (this.N != z) {
            this.N = z;
            va vaVar = this.b;
            vaVar.animate().cancel();
            float f3 = 0.0f;
            float f4 = 0.65f;
            if (z2) {
                vaVar.setVisibility(0);
                ViewPropertyAnimator animate = vaVar.animate();
                if (z) {
                    f3 = 1.0f;
                }
                ViewPropertyAnimator alpha = animate.alpha(f3);
                if (z) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.65f;
                }
                ViewPropertyAnimator scaleX = alpha.scaleX(f2);
                if (z) {
                    f4 = 1.0f;
                }
                zo8.t(scaleX.scaleY(f4).setListener(new eh4((byte) 16, this, z)).setUpdateListener(new ch4(this, (byte) 29)), q53.h, 360L);
            } else {
                if (z) {
                    i = 0;
                } else {
                    i = 8;
                }
                vaVar.setVisibility(i);
                if (z) {
                    f3 = 1.0f;
                }
                vaVar.setAlpha(f3);
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.65f;
                }
                vaVar.setScaleX(f);
                if (z) {
                    f4 = 1.0f;
                }
                vaVar.setScaleY(f4);
                invalidate();
            }
            if (z && this.J) {
                this.J = false;
                invalidate();
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float a = this.n.a(0.1f);
        canvas.save();
        RectF rectF = this.r;
        rectF.set(getWidth() - gl.M(42.0f), getHeight() - gl.M(34.0f), getWidth() - gl.M(12.0f), getHeight() - gl.M(4.0f));
        RectF rectF2 = this.s;
        rectF2.set(rectF);
        rectF2.inset(-gl.M(8.0f), -gl.M(8.0f));
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        b(canvas, rectF, rectF.width() / 2.0f, 1.0f);
        Paint paint = this.w;
        paint.setStrokeWidth(gl.M(2.0f));
        paint.setAlpha(255);
        canvas.drawCircle(rectF.centerX(), rectF.centerY(), (rectF.width() / 2.0f) - gl.M(0.9f), paint);
        upb upbVar = this.x;
        va vaVar = this.b;
        if (upbVar != null) {
            upbVar.c(rectF.centerX() - (this.x.c / 2.0f), rectF.centerY() - gl.M(0.6f), 1.0f - vaVar.getAlpha(), -1, canvas);
        }
        if (vaVar.getAlpha() > 0.0f) {
            canvas.save();
            canvas.translate(rectF.centerX(), rectF.centerY());
            paint.setAlpha((int) (vaVar.getAlpha() * 255.0f));
            canvas.drawPath(this.y, paint);
            canvas.restore();
        }
        canvas.restore();
        if (this.L != null) {
            float d = this.K.d(this.J);
            if (d > 0.0f) {
                float S1 = gl.S1(0.6f, 1.0f, d);
                float j = this.L.j() + gl.M(11.0f) + gl.M(11.0f);
                float M = gl.M(32.0f);
                float f = rectF.right;
                float M2 = rectF.top - gl.M(9.66f);
                RectF rectF3 = this.G;
                rectF3.set(rectF.right - j, (rectF.top - gl.M(9.66f)) - M, f, M2);
                rectF3.set(rectF3.right - (rectF3.width() * S1), rectF3.bottom - (rectF3.height() * S1), rectF3.right, rectF3.bottom);
                rectF3.offset(0.0f, (1.0f - d) * gl.M(4.0f));
                this.I.rewind();
                float M3 = gl.M(8.0f);
                float f2 = rectF3.left;
                float f3 = rectF3.top;
                RectF rectF4 = this.H;
                rectF4.set(f2, f3, f2 + M3, f3 + M3);
                this.I.arcTo(rectF4, 180.0f, 90.0f, false);
                float f4 = rectF3.right;
                float f5 = rectF3.top;
                rectF4.set(f4 - M3, f5, f4, f5 + M3);
                this.I.arcTo(rectF4, 270.0f, 90.0f, false);
                float f6 = rectF3.right;
                float f7 = rectF3.bottom;
                rectF4.set(f6 - M3, f7 - M3, f6, f7);
                this.I.arcTo(rectF4, 0.0f, 90.0f, false);
                this.I.lineTo(rectF3.right - gl.M(8.0f), rectF3.bottom);
                this.I.lineTo(rectF3.right - gl.M(14.5f), rectF3.bottom + gl.M(5.66f));
                this.I.lineTo(rectF3.right - gl.M(21.0f), rectF3.bottom);
                float f8 = rectF3.left;
                float f9 = rectF3.bottom;
                rectF4.set(f8, f9 - M3, f8 + M3, f9);
                this.I.arcTo(rectF4, 90.0f, 90.0f, false);
                this.I.close();
                rectF3.bottom += gl.M(5.66f);
                canvas.save();
                canvas.clipPath(this.I);
                b(canvas, rectF3, M3, d);
                canvas.restore();
                canvas.save();
                canvas.scale(S1, S1, rectF3.right, rectF3.bottom);
                this.L.c((rectF.right - j) + gl.M(11.0f), (rectF.top - gl.M(9.66f)) - (M / 2.0f), d, -1, canvas);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        va vaVar = this.b;
        if (view == vaVar) {
            float x = vaVar.getX();
            float y = vaVar.getY();
            float x2 = vaVar.getX() + vaVar.getWidth();
            float y2 = vaVar.getY() + vaVar.getHeight();
            RectF rectF = this.E;
            rectF.set(x, y, x2, y2);
            gl.f3(rectF, vaVar.getScaleX(), vaVar.getPivotX() + vaVar.getX(), vaVar.getPivotY() + vaVar.getY());
            b(canvas, rectF, gl.M(10.0f), vaVar.getAlpha());
            this.M.rewind();
            this.M.addRoundRect(rectF, gl.M(10.0f), gl.M(10.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.M);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        va vaVar = this.b;
        vaVar.setPivotX(vaVar.getWidth() - gl.M(15.0f));
        vaVar.setPivotY(vaVar.getHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(176.0f), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean contains = this.r.contains(motionEvent.getX(), motionEvent.getY());
        int action = motionEvent.getAction();
        h51 h51Var = this.n;
        if (action == 0) {
            h51Var.c(contains);
            if (this.N && !contains) {
                if (!this.E.contains(motionEvent.getX(), motionEvent.getY())) {
                    d(false, true);
                    return true;
                }
            }
        } else if (motionEvent.getAction() == 2) {
            if (!contains) {
                h51Var.c(false);
            }
        } else if (motionEvent.getAction() == 1) {
            if (h51Var.i) {
                d(!this.N, true);
            }
            h51Var.c(false);
        } else if (motionEvent.getAction() == 3) {
            h51Var.c(false);
        }
        if (!h51Var.i && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    public void setSelected(int i) {
        if (this.f == i) {
            return;
        }
        this.f = i;
        gl.e0(this.b, new uq0(this, i, (byte) 2));
    }
}
