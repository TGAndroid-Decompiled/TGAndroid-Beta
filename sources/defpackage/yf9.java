package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.view.TextureView;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
public class yf9 extends TextureView {
    public boolean E;
    public xf9 a;
    public afc b;
    public final l28 c;
    public wf9 d;
    public final ut5 e;
    public final pia f;
    public Bitmap h;
    public Bitmap n;
    public boolean r;
    public boolean s;
    public float w;
    public int x;
    public t11 y;

    public yf9(Context context, l28 l28Var, Bitmap bitmap, Bitmap bitmap2, qm0 qm0Var) {
        super(context);
        setOpaque(false);
        this.h = bitmap;
        this.n = bitmap2;
        this.c = l28Var;
        l28Var.f = this;
        setSurfaceTextureListener(new uf9(this, qm0Var));
        this.e = new ut5(this);
        sf9 sf9Var = new sf9(this, (byte) 0);
        ?? obj = new Object();
        Paint paint = new Paint(1);
        obj.c = paint;
        Paint paint2 = new Paint(1);
        obj.d = paint2;
        Paint paint3 = new Paint(1);
        obj.e = paint3;
        Paint paint4 = new Paint(1);
        obj.f = paint4;
        Paint paint5 = new Paint(1);
        obj.g = paint5;
        obj.m = new ArrayList();
        obj.n = new ArrayList();
        obj.p = new float[2];
        obj.a = this;
        obj.b = sf9Var;
        paint2.setColor(-13840296);
        Paint.Style style = Paint.Style.STROKE;
        paint3.setStyle(style);
        paint3.setColor(-1);
        paint3.setStrokeWidth(ol.M(1.0f));
        paint4.setColor(-16745729);
        paint5.setStyle(style);
        paint5.setColor(-1);
        paint5.setStrokeWidth(ol.M(1.0f));
        paint.setStyle(style);
        paint.setColor(-1);
        paint.setStrokeWidth(ol.M(0.8f));
        paint.setPathEffect(new DashPathEffect(new float[]{ol.M(8.0f), ol.M(8.0f)}, 0.0f));
        paint.setShadowLayer(4.0f, 0.0f, 1.5f, 1073741824);
        this.f = obj;
        l28Var.a = new xt8(this, (byte) 6);
    }

    public final void a() {
        sf9 sf9Var = new sf9(this, (byte) 2);
        ut5 ut5Var = this.e;
        ut5Var.g = new am8(ut5Var.a.getPainting().g.a, 0.0d, 1.0d);
        ut5Var.l = true;
        ut5Var.a(new Object(), false, sf9Var);
    }

    public final void b() {
        yf9 yf9Var;
        pia piaVar = this.f;
        if (piaVar != null && (yf9Var = piaVar.a) != null && yf9Var.getPainting() != null && piaVar.h != null) {
            l28 painting = yf9Var.getPainting();
            painting.f.f(new i28(painting, (byte) 0));
            piaVar.m.clear();
            piaVar.n.clear();
            piaVar.h = null;
        }
    }

    public final Bitmap c(boolean z, boolean z2) {
        if (this.y instanceof s11) {
            this.f.e();
        }
        wf9 wf9Var = this.d;
        if (wf9Var != null && wf9Var.f) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Bitmap[] bitmapArr = new Bitmap[1];
            try {
                wf9Var.postRunnable(new i27(wf9Var, z, z2, bitmapArr, countDownLatch));
                countDownLatch.await();
            } catch (Exception e) {
                ue4.g(e, true);
            }
            return bitmapArr[0];
        }
        return null;
    }

    public final void d(Canvas canvas) {
        Canvas canvas2;
        gia giaVar;
        if (this.y instanceof s11) {
            pia piaVar = this.f;
            Paint paint = piaVar.c;
            ArrayList arrayList = piaVar.m;
            yf9 yf9Var = piaVar.a;
            if (yf9Var != null && yf9Var.getPainting() != null) {
                fsa fsaVar = yf9Var.getPainting().g;
                for (int i = 0; i < arrayList.size(); i++) {
                    oia oiaVar = (oia) arrayList.get(i);
                    if (oiaVar.c && !oiaVar.b) {
                        piaVar.b(canvas, fsaVar, oiaVar);
                    }
                }
                gia giaVar2 = piaVar.h;
                if (giaVar2 != null && giaVar2.h != 0.0f) {
                    canvas.save();
                    canvas.rotate((float) (((-giaVar.h) / 3.141592653589793d) * 180.0d), (piaVar.h.b / fsaVar.a) * canvas.getWidth(), (piaVar.h.c / fsaVar.b) * canvas.getHeight());
                }
                gia giaVar3 = piaVar.h;
                if (giaVar3 != null && giaVar3.a.n() == 4) {
                    canvas2 = canvas;
                    canvas2.drawLine(canvas.getWidth() * (piaVar.h.b / fsaVar.a), canvas.getHeight() * (piaVar.h.c / fsaVar.b), canvas.getWidth() * (piaVar.h.i / fsaVar.a), canvas.getHeight() * (piaVar.h.j / fsaVar.b), paint);
                    canvas2.drawLine(canvas2.getWidth() * (piaVar.h.d / fsaVar.a), canvas2.getHeight() * (piaVar.h.e / fsaVar.b), canvas2.getWidth() * (piaVar.h.i / fsaVar.a), canvas2.getHeight() * (piaVar.h.j / fsaVar.b), paint);
                } else {
                    canvas2 = canvas;
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    oia oiaVar2 = (oia) arrayList.get(i2);
                    if (oiaVar2.c && oiaVar2.b) {
                        piaVar.b(canvas2, fsaVar, oiaVar2);
                    }
                }
                gia giaVar4 = piaVar.h;
                if (giaVar4 != null && giaVar4.h != 0.0f) {
                    canvas2.restore();
                }
            }
        }
    }

    public final void e(android.view.MotionEvent r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yf9.e(android.view.MotionEvent):void");
    }

    public final void f(Runnable runnable) {
        wf9 wf9Var = this.d;
        if (wf9Var == null) {
            return;
        }
        wf9Var.postRunnable(new r49(this, runnable, (byte) 14));
    }

    public t11 getCurrentBrush() {
        return this.y;
    }

    public int getCurrentColor() {
        return this.x;
    }

    public float getCurrentWeight() {
        return this.w;
    }

    public l28 getPainting() {
        return this.c;
    }

    public afc getUndoStore() {
        return this.b;
    }

    public final void h() {
        this.E = true;
        if (this.d != null) {
            f(new sf9(this, (byte) 1));
        }
        setVisibility(8);
    }

    public final void i() {
        float f;
        if (this.d == null) {
            return;
        }
        Matrix matrix = new Matrix();
        float f2 = 1.0f;
        l28 l28Var = this.c;
        if (l28Var != null) {
            f = getWidth() / l28Var.g.a;
        } else {
            f = 1.0f;
        }
        if (f > 0.0f) {
            f2 = f;
        }
        fsa fsaVar = getPainting().g;
        matrix.preTranslate(getWidth() / 2.0f, getHeight() / 2.0f);
        matrix.preScale(f2, -f2);
        matrix.preTranslate((-fsaVar.a) / 2.0f, (-fsaVar.b) / 2.0f);
        if (this.y instanceof s11) {
            pia piaVar = this.f;
            piaVar.getClass();
            Matrix matrix2 = new Matrix();
            piaVar.o = matrix2;
            matrix.invert(matrix2);
        } else {
            ut5 ut5Var = this.e;
            ut5Var.getClass();
            Matrix matrix3 = new Matrix();
            ut5Var.t = matrix3;
            matrix.invert(matrix3);
        }
        wf9 wf9Var = this.d;
        l28Var.y = eue.c(eue.b(wf9Var.n, wf9Var.r), eue.a(matrix));
    }

    public void setBrush(t11 t11Var) {
        boolean z = this.y instanceof s11;
        pia piaVar = this.f;
        if (z) {
            piaVar.e();
        }
        this.y = t11Var;
        i();
        this.c.q(this.y);
        t11 t11Var2 = this.y;
        if (t11Var2 instanceof s11) {
            int n = ((s11) t11Var2).n();
            ArrayList arrayList = piaVar.n;
            ArrayList arrayList2 = piaVar.m;
            yf9 yf9Var = piaVar.a;
            if (yf9Var != null && yf9Var.getPainting() != null) {
                arrayList2.clear();
                arrayList.clear();
                piaVar.h = new gia(s11.o(n));
                fsa fsaVar = yf9Var.getPainting().g;
                gia giaVar = piaVar.h;
                float f = fsaVar.a;
                giaVar.b = f / 2.0f;
                float f2 = fsaVar.b;
                giaVar.c = f2 / 2.0f;
                float min = Math.min(f, f2) / 5.0f;
                giaVar.e = min;
                giaVar.d = min;
                piaVar.h.f = yf9Var.getCurrentWeight();
                piaVar.h.g = ol.M(32.0f);
                piaVar.h.l = zb8.e(xgc.t0).k;
                if (piaVar.h.a.n() == 4) {
                    gia giaVar2 = piaVar.h;
                    float f3 = fsaVar.a / 2.0f;
                    giaVar2.d = f3;
                    giaVar2.b = f3;
                    giaVar2.i = f3 + 1.0f;
                    float f4 = fsaVar.b;
                    float f5 = f4 / 3.0f;
                    float f6 = 1.0f * f5;
                    giaVar2.c = f6;
                    float f7 = f4 / 2.0f;
                    giaVar2.j = f7;
                    giaVar2.e = f5 * 2.0f;
                    giaVar2.k = Math.abs(f6 - f7);
                    lia liaVar = new lia(piaVar, (byte) 0);
                    arrayList2.add(liaVar);
                    mia miaVar = new mia(piaVar, liaVar, (byte) 0);
                    arrayList2.add(miaVar);
                    arrayList.add(miaVar);
                    mia miaVar2 = new mia(piaVar, liaVar, (byte) 1);
                    arrayList2.add(miaVar2);
                    arrayList.add(miaVar2);
                }
                if (piaVar.h.a.n() == 0) {
                    arrayList2.add(new lia(piaVar, (byte) 1));
                }
                if (piaVar.h.a.n() == 2) {
                    arrayList2.add(new lia(piaVar, (byte) 2));
                }
                if (piaVar.h.a.n() == 1 || piaVar.h.a.n() == 3) {
                    arrayList2.add(new nia(piaVar, piaVar.h, false, false));
                    arrayList2.add(new nia(piaVar, piaVar.h, true, false));
                    arrayList2.add(new nia(piaVar, piaVar.h, false, true));
                    arrayList2.add(new nia(piaVar, piaVar.h, true, true));
                    arrayList2.add(new lia(piaVar, (byte) 3, false));
                }
                if (piaVar.h.a.n() == 3) {
                    gia giaVar3 = piaVar.h;
                    giaVar3.i = (giaVar3.d * 0.8f) + giaVar3.b;
                    giaVar3.j = (giaVar3.e * 1.2f) + giaVar3.c + giaVar3.f;
                    lia liaVar2 = new lia(piaVar, (byte) 4);
                    arrayList2.add(liaVar2);
                    liaVar2.b = false;
                    arrayList.add(liaVar2);
                }
                piaVar.l = new lia(piaVar, (byte) 5, false);
                if (piaVar.h.a.n() != 4) {
                    piaVar.l.c = false;
                }
                lia liaVar3 = piaVar.l;
                liaVar3.b = false;
                arrayList.add(liaVar3);
                arrayList2.add(piaVar.l);
                yf9Var.getPainting().k(piaVar.h);
            }
        }
    }

    public void setBrushSize(float f) {
        float f2 = this.c.g.a;
        this.w = z00.x(f2, 0.043945312f, f, 0.00390625f * f2);
        if (this.y instanceof s11) {
            pia piaVar = this.f;
            yf9 yf9Var = piaVar.a;
            gia giaVar = piaVar.h;
            if (giaVar != null && giaVar.f != yf9Var.getCurrentWeight()) {
                piaVar.h.f = yf9Var.getCurrentWeight();
                yf9Var.getPainting().k(piaVar.h);
            }
        }
    }

    public void setColor(int i) {
        this.x = i;
        if (this.y instanceof s11) {
            pia piaVar = this.f;
            if (piaVar.h != null) {
                piaVar.a.getPainting().k(piaVar.h);
            }
        }
    }

    public void setDelegate(xf9 xf9Var) {
        this.a = xf9Var;
    }

    public void setUndoStore(afc afcVar) {
        this.b = afcVar;
    }

    public void g(t11 t11Var) {
    }

    public void setQueue(vq3 vq3Var) {
    }
}
