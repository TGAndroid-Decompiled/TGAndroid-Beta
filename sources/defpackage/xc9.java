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
public class xc9 extends TextureView {
    public boolean E;
    public wc9 a;
    public sbc b;
    public final kz7 c;
    public vc9 d;
    public final ar5 e;
    public final pfa f;
    public Bitmap h;
    public Bitmap n;
    public boolean r;
    public boolean s;
    public float w;
    public int x;
    public w01 y;

    public xc9(Context context, kz7 kz7Var, Bitmap bitmap, Bitmap bitmap2, tl0 tl0Var) {
        super(context);
        setOpaque(false);
        this.h = bitmap;
        this.n = bitmap2;
        this.c = kz7Var;
        kz7Var.f = this;
        setSurfaceTextureListener(new tc9(this, tl0Var));
        this.e = new ar5(this);
        rc9 rc9Var = new rc9(this, (byte) 0);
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
        obj.b = rc9Var;
        paint2.setColor(-13840296);
        Paint.Style style = Paint.Style.STROKE;
        paint3.setStyle(style);
        paint3.setColor(-1);
        paint3.setStrokeWidth(gl.M(1.0f));
        paint4.setColor(-16745729);
        paint5.setStyle(style);
        paint5.setColor(-1);
        paint5.setStrokeWidth(gl.M(1.0f));
        paint.setStyle(style);
        paint.setColor(-1);
        paint.setStrokeWidth(gl.M(0.8f));
        paint.setPathEffect(new DashPathEffect(new float[]{gl.M(8.0f), gl.M(8.0f)}, 0.0f));
        paint.setShadowLayer(4.0f, 0.0f, 1.5f, 1073741824);
        this.f = obj;
        kz7Var.a = new ui4(this, (byte) 29);
    }

    public final void a() {
        rc9 rc9Var = new rc9(this, (byte) 2);
        ar5 ar5Var = this.e;
        ar5Var.g = new xi8(ar5Var.a.getPainting().g.a, 0.0d, 1.0d);
        ar5Var.l = true;
        ar5Var.a(new Object(), false, rc9Var);
    }

    public final void b() {
        xc9 xc9Var;
        pfa pfaVar = this.f;
        if (pfaVar != null && (xc9Var = pfaVar.a) != null && xc9Var.getPainting() != null && pfaVar.h != null) {
            kz7 painting = xc9Var.getPainting();
            painting.f.f(new hz7(painting, (byte) 0));
            pfaVar.m.clear();
            pfaVar.n.clear();
            pfaVar.h = null;
        }
    }

    public final Bitmap c(boolean z, boolean z2) {
        if (this.y instanceof v01) {
            this.f.e();
        }
        vc9 vc9Var = this.d;
        if (vc9Var != null && vc9Var.f) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Bitmap[] bitmapArr = new Bitmap[1];
            try {
                vc9Var.postRunnable(new qz6(vc9Var, z, z2, bitmapArr, countDownLatch));
                countDownLatch.await();
            } catch (Exception e) {
                yc4.g(e, true);
            }
            return bitmapArr[0];
        }
        return null;
    }

    public final void d(Canvas canvas) {
        Canvas canvas2;
        gfa gfaVar;
        if (this.y instanceof v01) {
            pfa pfaVar = this.f;
            Paint paint = pfaVar.c;
            ArrayList arrayList = pfaVar.m;
            xc9 xc9Var = pfaVar.a;
            if (xc9Var != null && xc9Var.getPainting() != null) {
                cpa cpaVar = xc9Var.getPainting().g;
                for (int i = 0; i < arrayList.size(); i++) {
                    ofa ofaVar = (ofa) arrayList.get(i);
                    if (ofaVar.c && !ofaVar.b) {
                        pfaVar.b(canvas, cpaVar, ofaVar);
                    }
                }
                gfa gfaVar2 = pfaVar.h;
                if (gfaVar2 != null && gfaVar2.h != 0.0f) {
                    canvas.save();
                    canvas.rotate((float) (((-gfaVar.h) / 3.141592653589793d) * 180.0d), (pfaVar.h.b / cpaVar.a) * canvas.getWidth(), (pfaVar.h.c / cpaVar.b) * canvas.getHeight());
                }
                gfa gfaVar3 = pfaVar.h;
                if (gfaVar3 != null && gfaVar3.a.n() == 4) {
                    canvas2 = canvas;
                    canvas2.drawLine(canvas.getWidth() * (pfaVar.h.b / cpaVar.a), canvas.getHeight() * (pfaVar.h.c / cpaVar.b), canvas.getWidth() * (pfaVar.h.i / cpaVar.a), canvas.getHeight() * (pfaVar.h.j / cpaVar.b), paint);
                    canvas2.drawLine(canvas2.getWidth() * (pfaVar.h.d / cpaVar.a), canvas2.getHeight() * (pfaVar.h.e / cpaVar.b), canvas2.getWidth() * (pfaVar.h.i / cpaVar.a), canvas2.getHeight() * (pfaVar.h.j / cpaVar.b), paint);
                } else {
                    canvas2 = canvas;
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ofa ofaVar2 = (ofa) arrayList.get(i2);
                    if (ofaVar2.c && ofaVar2.b) {
                        pfaVar.b(canvas2, cpaVar, ofaVar2);
                    }
                }
                gfa gfaVar4 = pfaVar.h;
                if (gfaVar4 != null && gfaVar4.h != 0.0f) {
                    canvas2.restore();
                }
            }
        }
    }

    public final void e(android.view.MotionEvent r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xc9.e(android.view.MotionEvent):void");
    }

    public final void f(Runnable runnable) {
        vc9 vc9Var = this.d;
        if (vc9Var == null) {
            return;
        }
        vc9Var.postRunnable(new v19(this, runnable, (byte) 12));
    }

    public w01 getCurrentBrush() {
        return this.y;
    }

    public int getCurrentColor() {
        return this.x;
    }

    public float getCurrentWeight() {
        return this.w;
    }

    public kz7 getPainting() {
        return this.c;
    }

    public sbc getUndoStore() {
        return this.b;
    }

    public final void h() {
        this.E = true;
        if (this.d != null) {
            f(new rc9(this, (byte) 1));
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
        kz7 kz7Var = this.c;
        if (kz7Var != null) {
            f = getWidth() / kz7Var.g.a;
        } else {
            f = 1.0f;
        }
        if (f > 0.0f) {
            f2 = f;
        }
        cpa cpaVar = getPainting().g;
        matrix.preTranslate(getWidth() / 2.0f, getHeight() / 2.0f);
        matrix.preScale(f2, -f2);
        matrix.preTranslate((-cpaVar.a) / 2.0f, (-cpaVar.b) / 2.0f);
        if (this.y instanceof v01) {
            pfa pfaVar = this.f;
            pfaVar.getClass();
            Matrix matrix2 = new Matrix();
            pfaVar.o = matrix2;
            matrix.invert(matrix2);
        } else {
            ar5 ar5Var = this.e;
            ar5Var.getClass();
            Matrix matrix3 = new Matrix();
            ar5Var.t = matrix3;
            matrix.invert(matrix3);
        }
        vc9 vc9Var = this.d;
        kz7Var.y = dqe.c(dqe.b(vc9Var.n, vc9Var.r), dqe.a(matrix));
    }

    public void setBrush(w01 w01Var) {
        boolean z = this.y instanceof v01;
        pfa pfaVar = this.f;
        if (z) {
            pfaVar.e();
        }
        this.y = w01Var;
        i();
        this.c.q(this.y);
        w01 w01Var2 = this.y;
        if (w01Var2 instanceof v01) {
            int n = ((v01) w01Var2).n();
            ArrayList arrayList = pfaVar.n;
            ArrayList arrayList2 = pfaVar.m;
            xc9 xc9Var = pfaVar.a;
            if (xc9Var != null && xc9Var.getPainting() != null) {
                arrayList2.clear();
                arrayList.clear();
                pfaVar.h = new gfa(v01.o(n));
                cpa cpaVar = xc9Var.getPainting().g;
                gfa gfaVar = pfaVar.h;
                float f = cpaVar.a;
                gfaVar.b = f / 2.0f;
                float f2 = cpaVar.b;
                gfaVar.c = f2 / 2.0f;
                float min = Math.min(f, f2) / 5.0f;
                gfaVar.e = min;
                gfaVar.d = min;
                pfaVar.h.f = xc9Var.getCurrentWeight();
                pfaVar.h.g = gl.M(32.0f);
                pfaVar.h.l = y88.e(pdc.t0).k;
                if (pfaVar.h.a.n() == 4) {
                    gfa gfaVar2 = pfaVar.h;
                    float f3 = cpaVar.a / 2.0f;
                    gfaVar2.d = f3;
                    gfaVar2.b = f3;
                    gfaVar2.i = f3 + 1.0f;
                    float f4 = cpaVar.b;
                    float f5 = f4 / 3.0f;
                    float f6 = 1.0f * f5;
                    gfaVar2.c = f6;
                    float f7 = f4 / 2.0f;
                    gfaVar2.j = f7;
                    gfaVar2.e = f5 * 2.0f;
                    gfaVar2.k = Math.abs(f6 - f7);
                    lfa lfaVar = new lfa(pfaVar, (byte) 0);
                    arrayList2.add(lfaVar);
                    mfa mfaVar = new mfa(pfaVar, lfaVar, (byte) 0);
                    arrayList2.add(mfaVar);
                    arrayList.add(mfaVar);
                    mfa mfaVar2 = new mfa(pfaVar, lfaVar, (byte) 1);
                    arrayList2.add(mfaVar2);
                    arrayList.add(mfaVar2);
                }
                if (pfaVar.h.a.n() == 0) {
                    arrayList2.add(new lfa(pfaVar, (byte) 1));
                }
                if (pfaVar.h.a.n() == 2) {
                    arrayList2.add(new lfa(pfaVar, (byte) 2));
                }
                if (pfaVar.h.a.n() == 1 || pfaVar.h.a.n() == 3) {
                    arrayList2.add(new nfa(pfaVar, pfaVar.h, false, false));
                    arrayList2.add(new nfa(pfaVar, pfaVar.h, true, false));
                    arrayList2.add(new nfa(pfaVar, pfaVar.h, false, true));
                    arrayList2.add(new nfa(pfaVar, pfaVar.h, true, true));
                    arrayList2.add(new lfa(pfaVar, (byte) 3, false));
                }
                if (pfaVar.h.a.n() == 3) {
                    gfa gfaVar3 = pfaVar.h;
                    gfaVar3.i = (gfaVar3.d * 0.8f) + gfaVar3.b;
                    gfaVar3.j = (gfaVar3.e * 1.2f) + gfaVar3.c + gfaVar3.f;
                    lfa lfaVar2 = new lfa(pfaVar, (byte) 4);
                    arrayList2.add(lfaVar2);
                    lfaVar2.b = false;
                    arrayList.add(lfaVar2);
                }
                pfaVar.l = new lfa(pfaVar, (byte) 5, false);
                if (pfaVar.h.a.n() != 4) {
                    pfaVar.l.c = false;
                }
                lfa lfaVar3 = pfaVar.l;
                lfaVar3.b = false;
                arrayList.add(lfaVar3);
                arrayList2.add(pfaVar.l);
                xc9Var.getPainting().k(pfaVar.h);
            }
        }
    }

    public void setBrushSize(float f) {
        float f2 = this.c.g.a;
        this.w = b00.x(f2, 0.043945312f, f, 0.00390625f * f2);
        if (this.y instanceof v01) {
            pfa pfaVar = this.f;
            xc9 xc9Var = pfaVar.a;
            gfa gfaVar = pfaVar.h;
            if (gfaVar != null && gfaVar.f != xc9Var.getCurrentWeight()) {
                pfaVar.h.f = xc9Var.getCurrentWeight();
                xc9Var.getPainting().k(pfaVar.h);
            }
        }
    }

    public void setColor(int i) {
        this.x = i;
        if (this.y instanceof v01) {
            pfa pfaVar = this.f;
            if (pfaVar.h != null) {
                pfaVar.a.getPainting().k(pfaVar.h);
            }
        }
    }

    public void setDelegate(wc9 wc9Var) {
        this.a = wc9Var;
    }

    public void setUndoStore(sbc sbcVar) {
        this.b = sbcVar;
    }

    public void g(w01 w01Var) {
    }

    public void setQueue(ep3 ep3Var) {
    }
}
