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
public class zf9 extends TextureView {
    public boolean E;
    public yf9 a;
    public bfc b;
    public final m28 c;
    public xf9 d;
    public final vt5 e;
    public final qia f;
    public Bitmap h;
    public Bitmap n;
    public boolean r;
    public boolean s;
    public float w;
    public int x;
    public t11 y;

    public zf9(Context context, m28 m28Var, Bitmap bitmap, Bitmap bitmap2, qm0 qm0Var) {
        super(context);
        setOpaque(false);
        this.h = bitmap;
        this.n = bitmap2;
        this.c = m28Var;
        m28Var.f = this;
        setSurfaceTextureListener(new vf9(this, qm0Var));
        this.e = new vt5(this);
        tf9 tf9Var = new tf9(this, (byte) 0);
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
        obj.b = tf9Var;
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
        m28Var.a = new yt8(this, (byte) 6);
    }

    public final void a() {
        tf9 tf9Var = new tf9(this, (byte) 2);
        vt5 vt5Var = this.e;
        vt5Var.g = new bm8(vt5Var.a.getPainting().g.a, 0.0d, 1.0d);
        vt5Var.l = true;
        vt5Var.a(new Object(), false, tf9Var);
    }

    public final void b() {
        zf9 zf9Var;
        qia qiaVar = this.f;
        if (qiaVar != null && (zf9Var = qiaVar.a) != null && zf9Var.getPainting() != null && qiaVar.h != null) {
            m28 painting = zf9Var.getPainting();
            painting.f.f(new j28(painting, (byte) 0));
            qiaVar.m.clear();
            qiaVar.n.clear();
            qiaVar.h = null;
        }
    }

    public final Bitmap c(boolean z, boolean z2) {
        if (this.y instanceof s11) {
            this.f.e();
        }
        xf9 xf9Var = this.d;
        if (xf9Var != null && xf9Var.f) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Bitmap[] bitmapArr = new Bitmap[1];
            try {
                xf9Var.postRunnable(new j27(xf9Var, z, z2, bitmapArr, countDownLatch));
                countDownLatch.await();
            } catch (Exception e) {
                ve4.g(e, true);
            }
            return bitmapArr[0];
        }
        return null;
    }

    public final void d(Canvas canvas) {
        Canvas canvas2;
        hia hiaVar;
        if (this.y instanceof s11) {
            qia qiaVar = this.f;
            Paint paint = qiaVar.c;
            ArrayList arrayList = qiaVar.m;
            zf9 zf9Var = qiaVar.a;
            if (zf9Var != null && zf9Var.getPainting() != null) {
                gsa gsaVar = zf9Var.getPainting().g;
                for (int i = 0; i < arrayList.size(); i++) {
                    pia piaVar = (pia) arrayList.get(i);
                    if (piaVar.c && !piaVar.b) {
                        qiaVar.b(canvas, gsaVar, piaVar);
                    }
                }
                hia hiaVar2 = qiaVar.h;
                if (hiaVar2 != null && hiaVar2.h != 0.0f) {
                    canvas.save();
                    canvas.rotate((float) (((-hiaVar.h) / 3.141592653589793d) * 180.0d), (qiaVar.h.b / gsaVar.a) * canvas.getWidth(), (qiaVar.h.c / gsaVar.b) * canvas.getHeight());
                }
                hia hiaVar3 = qiaVar.h;
                if (hiaVar3 != null && hiaVar3.a.n() == 4) {
                    canvas2 = canvas;
                    canvas2.drawLine(canvas.getWidth() * (qiaVar.h.b / gsaVar.a), canvas.getHeight() * (qiaVar.h.c / gsaVar.b), canvas.getWidth() * (qiaVar.h.i / gsaVar.a), canvas.getHeight() * (qiaVar.h.j / gsaVar.b), paint);
                    canvas2.drawLine(canvas2.getWidth() * (qiaVar.h.d / gsaVar.a), canvas2.getHeight() * (qiaVar.h.e / gsaVar.b), canvas2.getWidth() * (qiaVar.h.i / gsaVar.a), canvas2.getHeight() * (qiaVar.h.j / gsaVar.b), paint);
                } else {
                    canvas2 = canvas;
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    pia piaVar2 = (pia) arrayList.get(i2);
                    if (piaVar2.c && piaVar2.b) {
                        qiaVar.b(canvas2, gsaVar, piaVar2);
                    }
                }
                hia hiaVar4 = qiaVar.h;
                if (hiaVar4 != null && hiaVar4.h != 0.0f) {
                    canvas2.restore();
                }
            }
        }
    }

    public final void e(android.view.MotionEvent r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zf9.e(android.view.MotionEvent):void");
    }

    public final void f(Runnable runnable) {
        xf9 xf9Var = this.d;
        if (xf9Var == null) {
            return;
        }
        xf9Var.postRunnable(new s49(this, runnable, (byte) 14));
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

    public m28 getPainting() {
        return this.c;
    }

    public bfc getUndoStore() {
        return this.b;
    }

    public final void h() {
        this.E = true;
        if (this.d != null) {
            f(new tf9(this, (byte) 1));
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
        m28 m28Var = this.c;
        if (m28Var != null) {
            f = getWidth() / m28Var.g.a;
        } else {
            f = 1.0f;
        }
        if (f > 0.0f) {
            f2 = f;
        }
        gsa gsaVar = getPainting().g;
        matrix.preTranslate(getWidth() / 2.0f, getHeight() / 2.0f);
        matrix.preScale(f2, -f2);
        matrix.preTranslate((-gsaVar.a) / 2.0f, (-gsaVar.b) / 2.0f);
        if (this.y instanceof s11) {
            qia qiaVar = this.f;
            qiaVar.getClass();
            Matrix matrix2 = new Matrix();
            qiaVar.o = matrix2;
            matrix.invert(matrix2);
        } else {
            vt5 vt5Var = this.e;
            vt5Var.getClass();
            Matrix matrix3 = new Matrix();
            vt5Var.t = matrix3;
            matrix.invert(matrix3);
        }
        xf9 xf9Var = this.d;
        m28Var.y = fue.c(fue.b(xf9Var.n, xf9Var.r), fue.a(matrix));
    }

    public void setBrush(t11 t11Var) {
        boolean z = this.y instanceof s11;
        qia qiaVar = this.f;
        if (z) {
            qiaVar.e();
        }
        this.y = t11Var;
        i();
        this.c.q(this.y);
        t11 t11Var2 = this.y;
        if (t11Var2 instanceof s11) {
            int n = ((s11) t11Var2).n();
            ArrayList arrayList = qiaVar.n;
            ArrayList arrayList2 = qiaVar.m;
            zf9 zf9Var = qiaVar.a;
            if (zf9Var != null && zf9Var.getPainting() != null) {
                arrayList2.clear();
                arrayList.clear();
                qiaVar.h = new hia(s11.o(n));
                gsa gsaVar = zf9Var.getPainting().g;
                hia hiaVar = qiaVar.h;
                float f = gsaVar.a;
                hiaVar.b = f / 2.0f;
                float f2 = gsaVar.b;
                hiaVar.c = f2 / 2.0f;
                float min = Math.min(f, f2) / 5.0f;
                hiaVar.e = min;
                hiaVar.d = min;
                qiaVar.h.f = zf9Var.getCurrentWeight();
                qiaVar.h.g = ol.M(32.0f);
                qiaVar.h.l = ac8.e(ygc.t0).k;
                if (qiaVar.h.a.n() == 4) {
                    hia hiaVar2 = qiaVar.h;
                    float f3 = gsaVar.a / 2.0f;
                    hiaVar2.d = f3;
                    hiaVar2.b = f3;
                    hiaVar2.i = f3 + 1.0f;
                    float f4 = gsaVar.b;
                    float f5 = f4 / 3.0f;
                    float f6 = 1.0f * f5;
                    hiaVar2.c = f6;
                    float f7 = f4 / 2.0f;
                    hiaVar2.j = f7;
                    hiaVar2.e = f5 * 2.0f;
                    hiaVar2.k = Math.abs(f6 - f7);
                    mia miaVar = new mia(qiaVar, (byte) 0);
                    arrayList2.add(miaVar);
                    nia niaVar = new nia(qiaVar, miaVar, (byte) 0);
                    arrayList2.add(niaVar);
                    arrayList.add(niaVar);
                    nia niaVar2 = new nia(qiaVar, miaVar, (byte) 1);
                    arrayList2.add(niaVar2);
                    arrayList.add(niaVar2);
                }
                if (qiaVar.h.a.n() == 0) {
                    arrayList2.add(new mia(qiaVar, (byte) 1));
                }
                if (qiaVar.h.a.n() == 2) {
                    arrayList2.add(new mia(qiaVar, (byte) 2));
                }
                if (qiaVar.h.a.n() == 1 || qiaVar.h.a.n() == 3) {
                    arrayList2.add(new oia(qiaVar, qiaVar.h, false, false));
                    arrayList2.add(new oia(qiaVar, qiaVar.h, true, false));
                    arrayList2.add(new oia(qiaVar, qiaVar.h, false, true));
                    arrayList2.add(new oia(qiaVar, qiaVar.h, true, true));
                    arrayList2.add(new mia(qiaVar, (byte) 3, false));
                }
                if (qiaVar.h.a.n() == 3) {
                    hia hiaVar3 = qiaVar.h;
                    hiaVar3.i = (hiaVar3.d * 0.8f) + hiaVar3.b;
                    hiaVar3.j = (hiaVar3.e * 1.2f) + hiaVar3.c + hiaVar3.f;
                    mia miaVar2 = new mia(qiaVar, (byte) 4);
                    arrayList2.add(miaVar2);
                    miaVar2.b = false;
                    arrayList.add(miaVar2);
                }
                qiaVar.l = new mia(qiaVar, (byte) 5, false);
                if (qiaVar.h.a.n() != 4) {
                    qiaVar.l.c = false;
                }
                mia miaVar3 = qiaVar.l;
                miaVar3.b = false;
                arrayList.add(miaVar3);
                arrayList2.add(qiaVar.l);
                zf9Var.getPainting().k(qiaVar.h);
            }
        }
    }

    public void setBrushSize(float f) {
        float f2 = this.c.g.a;
        this.w = z00.x(f2, 0.043945312f, f, 0.00390625f * f2);
        if (this.y instanceof s11) {
            qia qiaVar = this.f;
            zf9 zf9Var = qiaVar.a;
            hia hiaVar = qiaVar.h;
            if (hiaVar != null && hiaVar.f != zf9Var.getCurrentWeight()) {
                qiaVar.h.f = zf9Var.getCurrentWeight();
                zf9Var.getPainting().k(qiaVar.h);
            }
        }
    }

    public void setColor(int i) {
        this.x = i;
        if (this.y instanceof s11) {
            qia qiaVar = this.f;
            if (qiaVar.h != null) {
                qiaVar.a.getPainting().k(qiaVar.h);
            }
        }
    }

    public void setDelegate(yf9 yf9Var) {
        this.a = yf9Var;
    }

    public void setUndoStore(bfc bfcVar) {
        this.b = bfcVar;
    }

    public void g(t11 t11Var) {
    }

    public void setQueue(vq3 vq3Var) {
    }
}
