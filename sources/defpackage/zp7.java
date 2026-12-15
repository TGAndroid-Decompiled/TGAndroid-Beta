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
public abstract class zp7 extends FrameLayout {
    public final RectF E;
    public final Paint F;
    public final RectF G;
    public final RectF H;
    private final Path I;
    public boolean J;
    public final gn K;
    public vub L;
    private final Path M;
    public boolean N;
    public final gn0 a;
    public final za b;
    public ArrayList c;
    public ArrayList d;
    public ArrayList e;
    public int f;
    public final da7 h;
    public final e61 n;
    public final RectF r;
    public final RectF s;
    public final Paint w;
    public vub x;
    private final Path y;

    public zp7(Activity activity, s83 s83Var, cn0 cn0Var) {
        super(activity);
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new ArrayList();
        final tkb tkbVar = (tkb) this;
        this.h = new da7(tkbVar, (byte) 8);
        this.n = new e61(this);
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
        this.K = new gn(this, 0L, 320L, f73.h);
        this.M = new Path();
        this.N = true;
        path.rewind();
        path.moveTo(-bm.M(4.33f), -bm.M(4.33f));
        path.lineTo(bm.M(4.33f), bm.M(4.33f));
        path.moveTo(-bm.M(4.33f), bm.M(4.33f));
        path.lineTo(bm.M(4.33f), -bm.M(4.33f));
        this.a = new gn0(cn0Var, this, 0, !tkbVar.P.s0.c());
        setPadding(bm.M(12.0f), bm.M(12.0f), bm.M(12.0f), bm.M(44.0f));
        za zaVar = new za(tkbVar, activity, glc.t0, (up7) new smc() {
            @Override
            public final void a(Object obj, Object obj2) {
                boolean z;
                byte b = r2;
                int i = 0;
                tkb tkbVar2 = tkbVar;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        tjc tjcVar = (tjc) obj2;
                        tjcVar.M();
                        int i2 = 0;
                        for (int i3 = 0; i3 < tkbVar2.d.size(); i3++) {
                            Integer num = (Integer) tkbVar2.d.get(i3);
                            int intValue = num.intValue();
                            int i4 = xp7.b;
                            iic M = iic.M(xp7.class);
                            M.d = intValue;
                            M.H = (gib) tkbVar2.c.get(intValue);
                            M.A = i2;
                            if (tkbVar2.f == intValue) {
                                z = true;
                            } else {
                                z = false;
                            }
                            M.N(z);
                            M.f = tkbVar2.e.contains(num);
                            M.E = new w0(tkbVar2, intValue, (byte) 13);
                            arrayList.add(M);
                            if (tkbVar2.e.contains(num)) {
                                i2++;
                            }
                        }
                        tjcVar.L();
                        return;
                    default:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        tkbVar2.d.clear();
                        int size = arrayList2.size();
                        while (i < size) {
                            Object obj3 = arrayList2.get(i);
                            i++;
                            tkbVar2.d.add(Integer.valueOf(((iic) obj3).d));
                        }
                        bm.e0(tkbVar2.b, new mb7(tkbVar2, (byte) 3));
                        return;
                }
            }
        }, new us6(tkbVar, (byte) 15), s83Var);
        this.b = zaVar;
        zaVar.h3.r = false;
        zaVar.setClipToPadding(false);
        zaVar.setClipChildren(false);
        zaVar.setPadding(bm.M(2.0f), 0, bm.M(2.0f), 0);
        addView(zaVar, j3f.e(-2, 120, 85));
        zaVar.G1(true);
        zaVar.L1(new smc() {
            @Override
            public final void a(Object obj, Object obj2) {
                boolean z;
                byte b = r2;
                int i = 0;
                tkb tkbVar2 = tkbVar;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        tjc tjcVar = (tjc) obj2;
                        tjcVar.M();
                        int i2 = 0;
                        for (int i3 = 0; i3 < tkbVar2.d.size(); i3++) {
                            Integer num = (Integer) tkbVar2.d.get(i3);
                            int intValue = num.intValue();
                            int i4 = xp7.b;
                            iic M = iic.M(xp7.class);
                            M.d = intValue;
                            M.H = (gib) tkbVar2.c.get(intValue);
                            M.A = i2;
                            if (tkbVar2.f == intValue) {
                                z = true;
                            } else {
                                z = false;
                            }
                            M.N(z);
                            M.f = tkbVar2.e.contains(num);
                            M.E = new w0(tkbVar2, intValue, (byte) 13);
                            arrayList.add(M);
                            if (tkbVar2.e.contains(num)) {
                                i2++;
                            }
                        }
                        tjcVar.L();
                        return;
                    default:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        tkbVar2.d.clear();
                        int size = arrayList2.size();
                        while (i < size) {
                            Object obj3 = arrayList2.get(i);
                            i++;
                            tkbVar2.d.add(Integer.valueOf(((iic) obj3).d));
                        }
                        bm.e0(tkbVar2.b, new mb7(tkbVar2, (byte) 3));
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

    public abstract void a(gn0 gn0Var, Canvas canvas, RectF rectF, float f);

    public final void b(Canvas canvas, RectF rectF, float f, float f2) {
        int i = (f2 > 1.0f ? 1 : (f2 == 1.0f ? 0 : -1));
        if (i < 0) {
            canvas.saveLayerAlpha(rectF, (int) (255.0f * f2), 31);
        }
        boolean c = ((tkb) this).P.s0.c();
        Paint paint = this.F;
        gn0 gn0Var = this.a;
        if (c) {
            a(gn0Var, canvas, rectF, f);
            paint.setAlpha(38);
            canvas.drawRoundRect(rectF, f, f, paint);
        } else {
            Paint[] d = gn0Var.d();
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
            za zaVar = this.b;
            zaVar.animate().cancel();
            float f3 = 0.0f;
            float f4 = 0.65f;
            if (z2) {
                zaVar.setVisibility(0);
                ViewPropertyAnimator animate = zaVar.animate();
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
                dt8.u(scaleX.scaleY(f4).setListener(new gj4((byte) 16, this, z)).setUpdateListener(new tf6(this, (byte) 6)), f73.h, 360L);
            } else {
                if (z) {
                    i = 0;
                } else {
                    i = 8;
                }
                zaVar.setVisibility(i);
                if (z) {
                    f3 = 1.0f;
                }
                zaVar.setAlpha(f3);
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.65f;
                }
                zaVar.setScaleX(f);
                if (z) {
                    f4 = 1.0f;
                }
                zaVar.setScaleY(f4);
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
        rectF.set(getWidth() - bm.M(42.0f), getHeight() - bm.M(34.0f), getWidth() - bm.M(12.0f), getHeight() - bm.M(4.0f));
        RectF rectF2 = this.s;
        rectF2.set(rectF);
        rectF2.inset(-bm.M(8.0f), -bm.M(8.0f));
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        b(canvas, rectF, rectF.width() / 2.0f, 1.0f);
        Paint paint = this.w;
        paint.setStrokeWidth(bm.M(2.0f));
        paint.setAlpha(255);
        canvas.drawCircle(rectF.centerX(), rectF.centerY(), (rectF.width() / 2.0f) - bm.M(0.9f), paint);
        vub vubVar = this.x;
        za zaVar = this.b;
        if (vubVar != null) {
            vubVar.c(rectF.centerX() - (this.x.c / 2.0f), rectF.centerY() - bm.M(0.6f), 1.0f - zaVar.getAlpha(), -1, canvas);
        }
        if (zaVar.getAlpha() > 0.0f) {
            canvas.save();
            canvas.translate(rectF.centerX(), rectF.centerY());
            paint.setAlpha((int) (zaVar.getAlpha() * 255.0f));
            canvas.drawPath(this.y, paint);
            canvas.restore();
        }
        canvas.restore();
        if (this.L != null) {
            float d = this.K.d(this.J);
            if (d > 0.0f) {
                float U1 = bm.U1(0.6f, 1.0f, d);
                float j = this.L.j() + bm.M(11.0f) + bm.M(11.0f);
                float M = bm.M(32.0f);
                float f = rectF.right;
                float M2 = rectF.top - bm.M(9.66f);
                RectF rectF3 = this.G;
                rectF3.set(rectF.right - j, (rectF.top - bm.M(9.66f)) - M, f, M2);
                rectF3.set(rectF3.right - (rectF3.width() * U1), rectF3.bottom - (rectF3.height() * U1), rectF3.right, rectF3.bottom);
                rectF3.offset(0.0f, (1.0f - d) * bm.M(4.0f));
                this.I.rewind();
                float M3 = bm.M(8.0f);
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
                this.I.lineTo(rectF3.right - bm.M(8.0f), rectF3.bottom);
                this.I.lineTo(rectF3.right - bm.M(14.5f), rectF3.bottom + bm.M(5.66f));
                this.I.lineTo(rectF3.right - bm.M(21.0f), rectF3.bottom);
                float f8 = rectF3.left;
                float f9 = rectF3.bottom;
                rectF4.set(f8, f9 - M3, f8 + M3, f9);
                this.I.arcTo(rectF4, 90.0f, 90.0f, false);
                this.I.close();
                rectF3.bottom += bm.M(5.66f);
                canvas.save();
                canvas.clipPath(this.I);
                b(canvas, rectF3, M3, d);
                canvas.restore();
                canvas.save();
                canvas.scale(U1, U1, rectF3.right, rectF3.bottom);
                this.L.c((rectF.right - j) + bm.M(11.0f), (rectF.top - bm.M(9.66f)) - (M / 2.0f), d, -1, canvas);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        za zaVar = this.b;
        if (view == zaVar) {
            float x = zaVar.getX();
            float y = zaVar.getY();
            float x2 = zaVar.getX() + zaVar.getWidth();
            float y2 = zaVar.getY() + zaVar.getHeight();
            RectF rectF = this.E;
            rectF.set(x, y, x2, y2);
            bm.h3(rectF, zaVar.getScaleX(), zaVar.getPivotX() + zaVar.getX(), zaVar.getPivotY() + zaVar.getY());
            b(canvas, rectF, bm.M(10.0f), zaVar.getAlpha());
            this.M.rewind();
            this.M.addRoundRect(rectF, bm.M(10.0f), bm.M(10.0f), Path.Direction.CW);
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
        za zaVar = this.b;
        zaVar.setPivotX(zaVar.getWidth() - bm.M(15.0f));
        zaVar.setPivotY(zaVar.getHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(176.0f), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean contains = this.r.contains(motionEvent.getX(), motionEvent.getY());
        int action = motionEvent.getAction();
        e61 e61Var = this.n;
        if (action == 0) {
            e61Var.c(contains);
            if (this.N && !contains) {
                if (!this.E.contains(motionEvent.getX(), motionEvent.getY())) {
                    d(false, true);
                    return true;
                }
            }
        } else if (motionEvent.getAction() == 2) {
            if (!contains) {
                e61Var.c(false);
            }
        } else if (motionEvent.getAction() == 1) {
            if (e61Var.i) {
                d(!this.N, true);
            }
            e61Var.c(false);
        } else if (motionEvent.getAction() == 3) {
            e61Var.c(false);
        }
        if (!e61Var.i && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    public void setSelected(int i) {
        if (this.f == i) {
            return;
        }
        this.f = i;
        bm.e0(this.b, new sr0(this, i, (byte) 2));
    }
}
