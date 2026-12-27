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
public class zr9 extends TextureView {
    public boolean H;
    public yr9 a;
    public lde b;
    public final ce8 c;
    public xr9 d;
    public final h26 e;
    public final tva f;
    public Bitmap h;
    public Bitmap n;
    public boolean r;
    public boolean s;
    public float w;
    public int x;
    public p31 y;

    public zr9(Context context, ce8 ce8Var, Bitmap bitmap, Bitmap bitmap2, po0 po0Var) {
        super(context);
        setOpaque(false);
        this.h = bitmap;
        this.n = bitmap2;
        this.c = ce8Var;
        ce8Var.f = this;
        setSurfaceTextureListener(new vr9(this, po0Var));
        this.e = new h26(this);
        tr9 tr9Var = new tr9(this, (byte) 0);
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
        obj.b = tr9Var;
        paint2.setColor(-13840296);
        Paint.Style style = Paint.Style.STROKE;
        paint3.setStyle(style);
        paint3.setColor(-1);
        paint3.setStrokeWidth(an.M(1.0f));
        paint4.setColor(-16745729);
        paint5.setStyle(style);
        paint5.setColor(-1);
        paint5.setStrokeWidth(an.M(1.0f));
        paint.setStyle(style);
        paint.setColor(-1);
        paint.setStrokeWidth(an.M(0.8f));
        paint.setPathEffect(new DashPathEffect(new float[]{an.M(8.0f), an.M(8.0f)}, 0.0f));
        paint.setShadowLayer(4.0f, 0.0f, 1.5f, 1073741824);
        this.f = obj;
        ce8Var.a = new c89(this, (byte) 5);
    }

    public final void a() {
        tr9 tr9Var = new tr9(this, (byte) 2);
        h26 h26Var = this.e;
        h26Var.g = new rx8(h26Var.a.getPainting().g.a, 0.0d, 1.0d);
        h26Var.l = true;
        h26Var.a(new Object(), false, tr9Var);
    }

    public final void b() {
        zr9 zr9Var;
        tva tvaVar = this.f;
        if (tvaVar != null && (zr9Var = tvaVar.a) != null && zr9Var.getPainting() != null && tvaVar.h != null) {
            ce8 painting = zr9Var.getPainting();
            painting.f.f(new zd8(painting, (byte) 0));
            tvaVar.m.clear();
            tvaVar.n.clear();
            tvaVar.h = null;
        }
    }

    public final Bitmap c(boolean z, boolean z2) {
        if (this.y instanceof o31) {
            this.f.e();
        }
        xr9 xr9Var = this.d;
        if (xr9Var != null && xr9Var.f) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Bitmap[] bitmapArr = new Bitmap[1];
            try {
                xr9Var.postRunnable(new ob7(xr9Var, z, z2, bitmapArr, countDownLatch));
                countDownLatch.await();
            } catch (Exception e) {
                mk4.g(e, true);
            }
            return bitmapArr[0];
        }
        return null;
    }

    public final void d(Canvas canvas) {
        Canvas canvas2;
        kva kvaVar;
        if (this.y instanceof o31) {
            tva tvaVar = this.f;
            Paint paint = tvaVar.c;
            ArrayList arrayList = tvaVar.m;
            zr9 zr9Var = tvaVar.a;
            if (zr9Var != null && zr9Var.getPainting() != null) {
                v5b v5bVar = zr9Var.getPainting().g;
                for (int i = 0; i < arrayList.size(); i++) {
                    sva svaVar = (sva) arrayList.get(i);
                    if (svaVar.c && !svaVar.b) {
                        tvaVar.b(canvas, v5bVar, svaVar);
                    }
                }
                kva kvaVar2 = tvaVar.h;
                if (kvaVar2 != null && kvaVar2.h != 0.0f) {
                    canvas.save();
                    canvas.rotate((float) (((-kvaVar.h) / 3.141592653589793d) * 180.0d), (tvaVar.h.b / v5bVar.a) * canvas.getWidth(), (tvaVar.h.c / v5bVar.b) * canvas.getHeight());
                }
                kva kvaVar3 = tvaVar.h;
                if (kvaVar3 != null && kvaVar3.a.n() == 4) {
                    canvas2 = canvas;
                    canvas2.drawLine(canvas.getWidth() * (tvaVar.h.b / v5bVar.a), canvas.getHeight() * (tvaVar.h.c / v5bVar.b), canvas.getWidth() * (tvaVar.h.i / v5bVar.a), canvas.getHeight() * (tvaVar.h.j / v5bVar.b), paint);
                    canvas2.drawLine(canvas2.getWidth() * (tvaVar.h.d / v5bVar.a), canvas2.getHeight() * (tvaVar.h.e / v5bVar.b), canvas2.getWidth() * (tvaVar.h.i / v5bVar.a), canvas2.getHeight() * (tvaVar.h.j / v5bVar.b), paint);
                } else {
                    canvas2 = canvas;
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    sva svaVar2 = (sva) arrayList.get(i2);
                    if (svaVar2.c && svaVar2.b) {
                        tvaVar.b(canvas2, v5bVar, svaVar2);
                    }
                }
                kva kvaVar4 = tvaVar.h;
                if (kvaVar4 != null && kvaVar4.h != 0.0f) {
                    canvas2.restore();
                }
            }
        }
    }

    public final void e(android.view.MotionEvent r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zr9.e(android.view.MotionEvent):void");
    }

    public final void f(Runnable runnable) {
        xr9 xr9Var = this.d;
        if (xr9Var == null) {
            return;
        }
        xr9Var.postRunnable(new wg9(this, runnable, (byte) 15));
    }

    public p31 getCurrentBrush() {
        return this.y;
    }

    public int getCurrentColor() {
        return this.x;
    }

    public float getCurrentWeight() {
        return this.w;
    }

    public ce8 getPainting() {
        return this.c;
    }

    public lde getUndoStore() {
        return this.b;
    }

    public final void h() {
        this.H = true;
        if (this.d != null) {
            f(new tr9(this, (byte) 1));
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
        ce8 ce8Var = this.c;
        if (ce8Var != null) {
            f = getWidth() / ce8Var.g.a;
        } else {
            f = 1.0f;
        }
        if (f > 0.0f) {
            f2 = f;
        }
        v5b v5bVar = getPainting().g;
        matrix.preTranslate(getWidth() / 2.0f, getHeight() / 2.0f);
        matrix.preScale(f2, -f2);
        matrix.preTranslate((-v5bVar.a) / 2.0f, (-v5bVar.b) / 2.0f);
        if (this.y instanceof o31) {
            tva tvaVar = this.f;
            tvaVar.getClass();
            Matrix matrix2 = new Matrix();
            tvaVar.o = matrix2;
            matrix.invert(matrix2);
        } else {
            h26 h26Var = this.e;
            h26Var.getClass();
            Matrix matrix3 = new Matrix();
            h26Var.t = matrix3;
            matrix.invert(matrix3);
        }
        xr9 xr9Var = this.d;
        ce8Var.y = lvg.c(lvg.b(xr9Var.n, xr9Var.r), lvg.a(matrix));
    }

    public void setBrush(p31 p31Var) {
        boolean z = this.y instanceof o31;
        tva tvaVar = this.f;
        if (z) {
            tvaVar.e();
        }
        this.y = p31Var;
        i();
        this.c.q(this.y);
        p31 p31Var2 = this.y;
        if (p31Var2 instanceof o31) {
            int n = ((o31) p31Var2).n();
            ArrayList arrayList = tvaVar.n;
            ArrayList arrayList2 = tvaVar.m;
            zr9 zr9Var = tvaVar.a;
            if (zr9Var != null && zr9Var.getPainting() != null) {
                arrayList2.clear();
                arrayList.clear();
                tvaVar.h = new kva(o31.o(n));
                v5b v5bVar = zr9Var.getPainting().g;
                kva kvaVar = tvaVar.h;
                float f = v5bVar.a;
                kvaVar.b = f / 2.0f;
                float f2 = v5bVar.b;
                kvaVar.c = f2 / 2.0f;
                float min = Math.min(f, f2) / 5.0f;
                kvaVar.e = min;
                kvaVar.d = min;
                tvaVar.h.f = zr9Var.getCurrentWeight();
                tvaVar.h.g = an.M(32.0f);
                tvaVar.h.l = rn8.e(mfe.w0).k;
                if (tvaVar.h.a.n() == 4) {
                    kva kvaVar2 = tvaVar.h;
                    float f3 = v5bVar.a / 2.0f;
                    kvaVar2.d = f3;
                    kvaVar2.b = f3;
                    kvaVar2.i = f3 + 1.0f;
                    float f4 = v5bVar.b;
                    float f5 = f4 / 3.0f;
                    float f6 = 1.0f * f5;
                    kvaVar2.c = f6;
                    float f7 = f4 / 2.0f;
                    kvaVar2.j = f7;
                    kvaVar2.e = f5 * 2.0f;
                    kvaVar2.k = Math.abs(f6 - f7);
                    pva pvaVar = new pva(tvaVar, (byte) 0);
                    arrayList2.add(pvaVar);
                    qva qvaVar = new qva(tvaVar, pvaVar, (byte) 0);
                    arrayList2.add(qvaVar);
                    arrayList.add(qvaVar);
                    qva qvaVar2 = new qva(tvaVar, pvaVar, (byte) 1);
                    arrayList2.add(qvaVar2);
                    arrayList.add(qvaVar2);
                }
                if (tvaVar.h.a.n() == 0) {
                    arrayList2.add(new pva(tvaVar, (byte) 1));
                }
                if (tvaVar.h.a.n() == 2) {
                    arrayList2.add(new pva(tvaVar, (byte) 2));
                }
                if (tvaVar.h.a.n() == 1 || tvaVar.h.a.n() == 3) {
                    arrayList2.add(new rva(tvaVar, tvaVar.h, false, false));
                    arrayList2.add(new rva(tvaVar, tvaVar.h, true, false));
                    arrayList2.add(new rva(tvaVar, tvaVar.h, false, true));
                    arrayList2.add(new rva(tvaVar, tvaVar.h, true, true));
                    arrayList2.add(new pva(tvaVar, (byte) 3, false));
                }
                if (tvaVar.h.a.n() == 3) {
                    kva kvaVar3 = tvaVar.h;
                    kvaVar3.i = (kvaVar3.d * 0.8f) + kvaVar3.b;
                    kvaVar3.j = (kvaVar3.e * 1.2f) + kvaVar3.c + kvaVar3.f;
                    pva pvaVar2 = new pva(tvaVar, (byte) 4);
                    arrayList2.add(pvaVar2);
                    pvaVar2.b = false;
                    arrayList.add(pvaVar2);
                }
                tvaVar.l = new pva(tvaVar, (byte) 5, false);
                if (tvaVar.h.a.n() != 4) {
                    tvaVar.l.c = false;
                }
                pva pvaVar3 = tvaVar.l;
                pvaVar3.b = false;
                arrayList.add(pvaVar3);
                arrayList2.add(tvaVar.l);
                zr9Var.getPainting().k(tvaVar.h);
            }
        }
    }

    public void setBrushSize(float f) {
        float f2 = this.c.g.a;
        this.w = w50.y(f2, 0.043945312f, f, 0.00390625f * f2);
        if (this.y instanceof o31) {
            tva tvaVar = this.f;
            zr9 zr9Var = tvaVar.a;
            kva kvaVar = tvaVar.h;
            if (kvaVar != null && kvaVar.f != zr9Var.getCurrentWeight()) {
                tvaVar.h.f = zr9Var.getCurrentWeight();
                zr9Var.getPainting().k(tvaVar.h);
            }
        }
    }

    public void setColor(int i) {
        this.x = i;
        if (this.y instanceof o31) {
            tva tvaVar = this.f;
            if (tvaVar.h != null) {
                tvaVar.a.getPainting().k(tvaVar.h);
            }
        }
    }

    public void setDelegate(yr9 yr9Var) {
        this.a = yr9Var;
    }

    public void setUndoStore(lde ldeVar) {
        this.b = ldeVar;
    }

    public void g(p31 p31Var) {
    }

    public void setQueue(kv3 kv3Var) {
    }
}
