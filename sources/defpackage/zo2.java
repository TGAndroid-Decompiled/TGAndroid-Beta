package defpackage;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.camera.CameraView;
public abstract class zo2 extends FrameLayout implements x56 {
    public final vo2 A0;
    public final int H;
    public final LinearGradient I;
    public final Matrix J;
    public final tn0 K;
    public final vo2 L;
    public final hn M;
    public final hn[] N;
    public final hn O;
    public final float[] P;
    public final float[] Q;
    public Object R;
    public Object S;
    public final RectF T;
    private final Path U;
    public Drawable V;
    public boolean W;
    public final FrameLayout a;
    public Runnable a0;
    public final y93 b;
    public boolean b0;
    public final oe9 c;
    public float c0;
    public CameraView d;
    public float d0;
    public Object e;
    public float e0;
    public po2 f;
    public float f0;
    public float g0;
    public final ArrayList h;
    public float h0;
    public boolean i0;
    public boolean j0;
    public yo2 k0;
    public yo2 l0;
    public vo2 m0;
    public final ArrayList n;
    public yo2 n0;
    public boolean o0;
    public Runnable p0;
    public Runnable q0;
    public yo2 r;
    public boolean r0;
    public yo2 s;
    public long s0;
    public boolean t0;
    public boolean u0;
    public fbc v0;
    public final Paint w;
    public f29 w0;
    private final Path x;
    public boolean x0;
    public final float[] y;
    public long y0;
    public boolean z0;

    public zo2(Activity activity, tn0 tn0Var, FrameLayout frameLayout, y93 y93Var) {
        super(activity);
        this.c = new oe9(new vo2(this, (byte) 1));
        this.f = new po2(".");
        ArrayList arrayList = new ArrayList();
        this.h = arrayList;
        this.n = new ArrayList();
        Paint paint = new Paint(1);
        this.w = paint;
        this.x = new Path();
        this.y = new float[8];
        this.L = new vo2(this, (byte) 2);
        i83 i83Var = i83.h;
        this.M = new hn(this, 0L, 320L, i83Var);
        this.N = new hn[]{new hn(this, 0L, 320L, i83Var), new hn(this, 0L, 320L, i83Var), new hn(this, 0L, 320L, i83Var), new hn(this, 0L, 320L, i83Var), new hn(this, 0L, 320L, i83Var)};
        this.O = new hn(this, 0L, 320L, i83Var);
        this.P = new float[5];
        this.Q = new float[5];
        this.T = new RectF();
        this.U = new Path();
        this.W = true;
        this.u0 = true;
        this.x0 = true;
        this.A0 = new vo2(this, (byte) 3);
        this.K = tn0Var;
        this.a = frameLayout;
        this.b = y93Var;
        setBackgroundColor(-14737633);
        yo2 yo2Var = new yo2(this);
        yo2Var.b((oo2) this.f.e.get(0), false);
        yo2Var.m = true;
        if (this.o0) {
            yo2Var.c.H();
        }
        arrayList.add(yo2Var);
        this.r = yo2Var;
        this.s = null;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        paint.setStrokeWidth(cm.M(8.0f));
        int M = cm.M(300.0f);
        this.H = M;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, M, 0.0f, new int[]{0, -1, -1, 0}, new float[]{0.0f, 0.2f, 0.8f, 1.0f}, Shader.TileMode.CLAMP);
        this.I = linearGradient;
        this.J = new Matrix();
        paint.setShader(linearGradient);
        setWillNotDraw(false);
    }

    public static void c(Canvas canvas, Drawable drawable, RectF rectF, float f) {
        if (drawable == null) {
            return;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        float max = Math.max(rectF.width() / intrinsicWidth, rectF.height() / intrinsicHeight);
        canvas.save();
        canvas.translate(rectF.centerX(), rectF.centerY());
        canvas.clipRect((-rectF.width()) / 2.0f, (-rectF.height()) / 2.0f, rectF.width() / 2.0f, rectF.height() / 2.0f);
        canvas.scale(max, max);
        canvas.translate((-intrinsicWidth) / 2.0f, (-intrinsicHeight) / 2.0f);
        drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        drawable.draw(canvas);
        if (f > 0.0f) {
            canvas.drawColor(j6c.p1(drawable.getAlpha() * f, -16777216));
        }
        canvas.restore();
    }

    public final boolean a() {
        if (this.k0 == null) {
            return false;
        }
        this.k0 = null;
        this.i0 = false;
        invalidate();
        vo2 vo2Var = this.m0;
        if (vo2Var != null) {
            cm.r(vo2Var);
            this.m0 = null;
            return true;
        }
        return true;
    }

    public final void b() {
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((yo2) obj).a(null);
        }
        q();
    }

    @Override
    public final void d(RectF rectF) {
        yo2 yo2Var = this.n0;
        if (yo2Var != null) {
            oo2 oo2Var = yo2Var.h;
            po2 po2Var = oo2Var.a;
            int i = oo2Var.b;
            int i2 = oo2Var.c;
            float f = po2Var.c;
            float e = this.N[i2].e(false, po2Var.d[i2]);
            rectF.set((getMeasuredWidth() / e) * i, (getMeasuredHeight() / f) * i2, (getMeasuredWidth() / e) * (i + 1), (getMeasuredHeight() / f) * (i2 + 1));
            return;
        }
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        RecordingCanvas recordingCanvas;
        double d;
        float[] fArr;
        float[] fArr2;
        float f;
        ArrayList arrayList;
        float f2;
        float f3;
        RectF rectF;
        float f4;
        tn0 tn0Var;
        float f5;
        float f6;
        float f7;
        float f8;
        yo2 yo2Var;
        float f9;
        int i;
        if (this.R != null && Build.VERSION.SDK_INT >= 29 && canvas.isHardwareAccelerated()) {
            RenderNode f10 = pn0.f(this.R);
            f10.setPosition(0, 0, getWidth(), getHeight());
            recordingCanvas = f10.beginRecording();
        } else {
            recordingCanvas = canvas;
        }
        super.dispatchDraw(recordingCanvas);
        boolean i2 = i();
        hn hnVar = this.M;
        hn[] hnVarArr = this.N;
        float f11 = 0.0f;
        if (!i2 && !this.j0 && !this.i0) {
            float f12 = hnVar.c;
            po2 po2Var = this.f;
            if (f12 == po2Var.c && hnVarArr[0].c == po2Var.d[0]) {
                oe9 oe9Var = this.c;
                if (!oe9Var.b && oe9Var.d.c <= 0.0f) {
                    setCameraNeedsBlur(false);
                    h(canvas);
                    return;
                }
            }
        }
        if (this.r0) {
            setCameraNeedsBlur(false);
        }
        recordingCanvas.drawColor(-14737633);
        float d2 = this.O.d(this.i0);
        float e = hnVar.e(false, this.f.c);
        int i3 = 0;
        while (true) {
            d = e;
            int i4 = (i3 > Math.ceil(d) ? 1 : (i3 == Math.ceil(d) ? 0 : -1));
            fArr = this.Q;
            fArr2 = this.P;
            if (i4 >= 0) {
                break;
            }
            fArr2[i3] = getMeasuredWidth();
            fArr[i3] = 0.0f;
            i3++;
        }
        int i5 = this.f.c;
        while (true) {
            f = 1.0f;
            if (i5 >= hnVarArr.length) {
                break;
            }
            hnVarArr[i5].e(false, 1.0f);
            i5++;
        }
        int i6 = 0;
        boolean z = false;
        float f13 = 0.0f;
        while (true) {
            arrayList = this.h;
            f2 = f;
            int size = arrayList.size();
            f3 = f11;
            rectF = this.T;
            if (i6 >= size) {
                break;
            }
            yo2 yo2Var2 = (yo2) arrayList.get(i6);
            oo2 oo2Var = yo2Var2.h;
            int i7 = oo2Var.c;
            float f14 = d2;
            int i8 = oo2Var.b;
            float f15 = e;
            hn[] hnVarArr2 = hnVarArr;
            float e2 = hnVarArr[i7].e(false, oo2Var.a.d[i7]);
            if (!this.j0 && !this.i0) {
                i = i7;
                rectF.set((getMeasuredWidth() / e2) * i8, (getMeasuredHeight() / f15) * i7, (getMeasuredWidth() / e2) * (i8 + 1), (getMeasuredHeight() / f15) * (i + 1));
            } else {
                i = i7;
                cm.Y1(yo2Var2.l, yo2Var2.j, yo2Var2.k, rectF);
            }
            fArr2[i] = Math.min(fArr2[i], rectF.left);
            fArr[i] = Math.max(fArr[i], rectF.right);
            f13 = Math.max(f13, rectF.bottom);
            if (f14 <= f3 || yo2Var2 != this.l0) {
                if (this.r0 && yo2Var2.d != null) {
                    z = true;
                }
                e(recordingCanvas, rectF, yo2Var2);
            }
            i6++;
            f = f2;
            f11 = f3;
            d2 = f14;
            e = f15;
            hnVarArr = hnVarArr2;
        }
        float f16 = d2;
        float f17 = e;
        hn[] hnVarArr3 = hnVarArr;
        int i9 = 0;
        while (true) {
            ArrayList arrayList2 = this.n;
            if (i9 >= arrayList2.size()) {
                break;
            }
            yo2 yo2Var3 = (yo2) arrayList2.get(i9);
            oo2 oo2Var2 = yo2Var3.h;
            int i10 = oo2Var2.c;
            int i11 = oo2Var2.b;
            hn hnVar2 = hnVarArr3[i10];
            int[] iArr = this.f.d;
            int i12 = i9;
            if (i10 >= iArr.length) {
                f9 = f2;
            } else {
                f9 = iArr[i10];
            }
            float e3 = hnVar2.e(false, f9);
            rectF.set((getMeasuredWidth() / e3) * i11, (getMeasuredHeight() / f17) * i10, (getMeasuredWidth() / e3) * (i11 + 1), (i10 + 1) * (getMeasuredHeight() / f17));
            fArr2[i10] = Math.min(fArr2[i10], rectF.left);
            fArr[i10] = Math.max(fArr[i10], rectF.right);
            f13 = Math.max(f13, rectF.bottom);
            if (this.r0 && yo2Var3.d != null) {
                z = true;
            }
            e(recordingCanvas, rectF, yo2Var3);
            i9 = i12 + 1;
        }
        if (!this.i0) {
            int i13 = 0;
            while (i13 < Math.ceil(d)) {
                if (fArr2[i13] >= f3) {
                    rectF.set(f3, (getMeasuredHeight() / f17) * i13, fArr2[i13], (getMeasuredHeight() / f17) * (i13 + 1));
                    e(recordingCanvas, rectF, null);
                }
                if (fArr[i13] < getMeasuredWidth()) {
                    rectF.set(fArr[i13], (getMeasuredHeight() / f17) * i13, getMeasuredWidth(), (getMeasuredHeight() / f17) * (i13 + 1));
                    e(recordingCanvas, rectF, null);
                }
                i13++;
                f3 = 0.0f;
            }
            if (f13 < getMeasuredHeight()) {
                f4 = 0.0f;
                rectF.set(0.0f, f13, getMeasuredWidth(), getMeasuredHeight());
                e(recordingCanvas, rectF, null);
            } else {
                f4 = 0.0f;
            }
        } else {
            f4 = f3;
        }
        if (f16 > f4 && (yo2Var = this.l0) != null) {
            oo2 oo2Var3 = yo2Var.h;
            int i14 = oo2Var3.c;
            int i15 = oo2Var3.b;
            float e4 = hnVarArr3[i14].e(false, this.f.d[i14]);
            if (this.i0) {
                cm.Y1(yo2Var.l, yo2Var.j, yo2Var.k, rectF);
            } else {
                rectF.set((getMeasuredWidth() / e4) * i15, (getMeasuredHeight() / f17) * i14, (getMeasuredWidth() / e4) * (i15 + 1), (getMeasuredHeight() / f17) * (i14 + 1));
            }
            recordingCanvas.save();
            recordingCanvas.translate(cm.U1(this.e0, this.g0, yo2Var.l) * f16, cm.U1(this.f0, this.h0, yo2Var.l) * f16);
            e(recordingCanvas, rectF, yo2Var);
            recordingCanvas.restore();
        }
        for (int i16 = 0; i16 < arrayList.size(); i16++) {
            yo2 yo2Var4 = (yo2) arrayList.get(i16);
            oo2 oo2Var4 = yo2Var4.h;
            float e5 = yo2Var4.b.e(false, 0.0f);
            if (e5 > 0.0f) {
                int i17 = oo2Var4.c;
                int i18 = oo2Var4.c;
                int i19 = oo2Var4.b;
                float e6 = hnVarArr3[i17].e(false, oo2Var4.a.d[i17]);
                if (!this.j0 && !this.i0) {
                    rectF.set((getMeasuredWidth() / e6) * i19, (getMeasuredHeight() / f17) * i18, (getMeasuredWidth() / e6) * (i19 + 1), (getMeasuredHeight() / f17) * (i18 + 1));
                } else {
                    cm.Y1(yo2Var4.l, yo2Var4.j, yo2Var4.k, rectF);
                }
                RectF rectF2 = cm.P;
                rectF2.set(rectF);
                rectF2.inset(cm.M(4.0f), cm.M(4.0f));
                Matrix matrix = this.J;
                matrix.reset();
                float f18 = rectF.left;
                int i20 = this.H;
                matrix.postTranslate(cm.U1(((float) Math.sqrt((i20 * i20) << 1)) * (-1.4f), (float) Math.sqrt((rectF.height() * rectF.height()) + (rectF.width() * rectF.width())), f2 - e5) + f18, 0.0f);
                matrix.postRotate(-25.0f);
                this.I.setLocalMatrix(matrix);
                Paint paint = this.w;
                paint.setAlpha(255);
                this.x.rewind();
                oo2 oo2Var5 = yo2Var4.h;
                if (oo2Var5.b == 0 && oo2Var5.c == 0) {
                    f5 = cm.M(8.0f);
                } else {
                    f5 = 0.0f;
                }
                float[] fArr3 = this.y;
                fArr3[1] = f5;
                fArr3[0] = f5;
                oo2 oo2Var6 = yo2Var4.h;
                if (oo2Var6.b == oo2Var6.a.b - 1 && oo2Var6.c == 0) {
                    f6 = cm.M(8.0f);
                } else {
                    f6 = 0.0f;
                }
                fArr3[2] = f6;
                fArr3[1] = f6;
                oo2 oo2Var7 = yo2Var4.h;
                int i21 = oo2Var7.b;
                po2 po2Var2 = oo2Var7.a;
                if (i21 == po2Var2.b - 1 && oo2Var7.c == po2Var2.c - 1) {
                    f7 = cm.M(8.0f);
                } else {
                    f7 = 0.0f;
                }
                fArr3[4] = f7;
                fArr3[3] = f7;
                oo2 oo2Var8 = yo2Var4.h;
                if (oo2Var8.b == 0 && oo2Var8.c == oo2Var8.a.c - 1) {
                    f8 = cm.M(8.0f);
                } else {
                    f8 = 0.0f;
                }
                fArr3[6] = f8;
                fArr3[5] = f8;
                this.x.addRoundRect(rectF2, fArr3, Path.Direction.CW);
                recordingCanvas.drawPath(this.x, paint);
            }
        }
        if (z && (tn0Var = this.K) != null) {
            tn0Var.d();
        }
        h(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zo2.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.d && cm.n0) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(android.graphics.Canvas r8, android.graphics.RectF r9, defpackage.yo2 r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zo2.e(android.graphics.Canvas, android.graphics.RectF, yo2):void");
    }

    @Override
    public final void f(Canvas canvas, float f) {
        yo2 yo2Var = this.n0;
        if (yo2Var != null) {
            oo2 oo2Var = yo2Var.h;
            po2 po2Var = oo2Var.a;
            int i = oo2Var.b;
            int i2 = oo2Var.c;
            float f2 = po2Var.c;
            float e = this.N[i2].e(false, po2Var.d[i2]);
            float measuredWidth = (getMeasuredWidth() / e) * i;
            float measuredHeight = (getMeasuredHeight() / f2) * i2;
            float measuredWidth2 = (getMeasuredWidth() / e) * (i + 1);
            float measuredHeight2 = (getMeasuredHeight() / f2) * (i2 + 1);
            RectF rectF = this.T;
            rectF.set(measuredWidth, measuredHeight, measuredWidth2, measuredHeight2);
            e(canvas, rectF, this.n0);
        }
    }

    public final void g(float f, Canvas canvas, RectF rectF, View view) {
        oe9 oe9Var;
        TextureView textureView;
        Bitmap bitmap;
        if (view != null) {
            float max = Math.max(rectF.width() / view.getWidth(), rectF.height() / view.getHeight());
            canvas.save();
            canvas.translate(rectF.centerX(), rectF.centerY());
            canvas.clipRect((-rectF.width()) / 2.0f, (-rectF.height()) / 2.0f, rectF.width() / 2.0f, rectF.height() / 2.0f);
            canvas.scale(max, max);
            canvas.translate((-view.getWidth()) / 2.0f, (-view.getHeight()) / 2.0f);
            if (cm.n0) {
                if (view instanceof TextureView) {
                    textureView = (TextureView) view;
                } else if (view instanceof CameraView) {
                    textureView = ((CameraView) view).getTextureView();
                } else {
                    textureView = null;
                }
                if (textureView != null && (bitmap = textureView.getBitmap()) != null) {
                    canvas.scale(view.getWidth() / bitmap.getWidth(), view.getHeight() / bitmap.getHeight());
                    canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                }
            } else {
                view.draw(canvas);
            }
            if (f > 0.0f) {
                canvas.drawColor(j6c.p1(view.getAlpha() * f, -16777216));
            }
            canvas.restore();
            if (view == this.d && (oe9Var = this.c) != null) {
                oe9Var.a(canvas, rectF);
            }
        }
    }

    public Object getBlurRenderNode() {
        Shader.TileMode tileMode;
        if (this.R == null && Build.VERSION.SDK_INT >= 31) {
            this.R = new RenderNode("CameraViewRenderNode");
            RenderNode renderNode = new RenderNode("CameraViewRenderNodeBlur");
            this.S = renderNode;
            tileMode = Shader.TileMode.DECAL;
            renderNode.setRenderEffect(RenderEffect.createBlurEffect(cm.M(32.0f), cm.M(32.0f), tileMode));
        }
        return this.S;
    }

    public ArrayList<aqb> getContent() {
        ArrayList<aqb> arrayList = new ArrayList<>();
        ArrayList arrayList2 = this.h;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            aqb aqbVar = ((yo2) obj).n;
            if (aqbVar != null) {
                arrayList.add(aqbVar);
            }
        }
        return arrayList;
    }

    public yo2 getCurrent() {
        return this.r;
    }

    public long getDuration() {
        yo2 mainPart;
        aqb aqbVar;
        if (!this.r0 || (mainPart = getMainPart()) == null || (aqbVar = mainPart.n) == null) {
            return 1L;
        }
        return Math.max(Math.min((aqbVar.W - aqbVar.V) * ((float) aqbVar.h0), 59500L), 1L);
    }

    public int getFilledCount() {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i < arrayList.size()) {
                if (((yo2) arrayList.get(i)).n != null) {
                    i2++;
                }
                i++;
            } else {
                return i2;
            }
        }
    }

    public float getFilledProgress() {
        return getFilledCount() / getTotalCount();
    }

    public po2 getLayout() {
        return this.f;
    }

    public yo2 getMainPart() {
        yo2 yo2Var = null;
        if (!this.r0) {
            return null;
        }
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int i = 0;
        long j = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            yo2 yo2Var2 = (yo2) obj;
            aqb aqbVar = yo2Var2.n;
            if (aqbVar != null && aqbVar.K) {
                long j2 = aqbVar.h0;
                xo2 xo2Var = yo2Var2.d;
                if (xo2Var != null && xo2Var.getDuration() > 0) {
                    j2 = yo2Var2.d.getDuration();
                }
                if (j2 > j) {
                    yo2Var = yo2Var2;
                    j = j2;
                }
            }
        }
        return yo2Var;
    }

    public yo2 getNext() {
        return this.s;
    }

    public ArrayList<Integer> getOrder() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.h;
            if (i < arrayList2.size()) {
                i = ny6.e(((yo2) arrayList2.get(i)).a, i, 1, arrayList);
            } else {
                return arrayList;
            }
        }
    }

    public long getPosition() {
        if (!this.r0) {
            return 0L;
        }
        if (!this.u0) {
            return this.y0;
        }
        long currentTimeMillis = System.currentTimeMillis();
        long j = currentTimeMillis - this.s0;
        if (j > getDuration()) {
            this.s0 = currentTimeMillis - (j % getDuration());
        }
        return j;
    }

    public long getPositionWithOffset() {
        long j = 0;
        if (!this.r0) {
            return 0L;
        }
        getPosition();
        yo2 mainPart = getMainPart();
        if (mainPart != null) {
            aqb aqbVar = mainPart.n;
            j = aqbVar.X + (aqbVar.V * ((float) aqbVar.h0));
        }
        return getPosition() + j;
    }

    public int getTotalCount() {
        return this.h.size();
    }

    public final void h(Canvas canvas) {
        if (this.R != null && Build.VERSION.SDK_INT >= 29 && canvas.isHardwareAccelerated()) {
            RenderNode f = pn0.f(this.R);
            f.endRecording();
            canvas.drawRenderNode(f);
            Object obj = this.S;
            if (obj != null) {
                RenderNode f2 = pn0.f(obj);
                f2.setPosition(0, 0, getWidth(), getHeight());
                f2.beginRecording().drawRenderNode(f);
                f2.endRecording();
            }
        }
    }

    public final boolean i() {
        if (this.f.e.size() > 1) {
            return true;
        }
        return false;
    }

    public final void j(RectF rectF, oo2 oo2Var) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (measuredWidth <= 0 || measuredHeight <= 0) {
            Point point = cm.q;
            measuredWidth = point.x;
            measuredHeight = point.y;
        }
        po2 po2Var = oo2Var.a;
        int[] iArr = po2Var.d;
        int i = oo2Var.c;
        float f = measuredWidth / iArr[i];
        int i2 = oo2Var.b;
        float f2 = measuredHeight / po2Var.c;
        rectF.set(i2 * f, i * f2, f * (i2 + 1), f2 * (i + 1));
    }

    public final void k(RectF rectF, oo2 oo2Var) {
        boolean z;
        boolean z2;
        boolean z3;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (measuredWidth <= 0 || measuredHeight <= 0) {
            Point point = cm.q;
            int i = point.x;
            measuredHeight = point.y;
            measuredWidth = i;
        }
        j(rectF, oo2Var);
        float f = rectF.left;
        boolean z4 = false;
        if (f <= 0.0f) {
            z = true;
        } else {
            z = false;
        }
        float f2 = rectF.top;
        if (f2 <= 0.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        float f3 = measuredWidth;
        if (rectF.right >= f3) {
            z3 = true;
        } else {
            z3 = false;
        }
        float f4 = measuredHeight;
        if (rectF.bottom >= f4) {
            z4 = true;
        }
        if (z && z3 && !z2 && !z4) {
            rectF.offset(0.0f, f4 - f2);
        } else if (z2 && z4 && !z && !z3) {
            rectF.offset(0.0f, f3 - f);
        } else {
            if (z3 && !z) {
                rectF.offset(rectF.width(), 0.0f);
            }
            if (z4 && !z2) {
                rectF.offset(0.0f, rectF.height());
            }
        }
    }

    public final boolean l(aqb aqbVar) {
        if (aqbVar.K) {
            ArrayList arrayList = this.h;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                aqb aqbVar2 = ((yo2) obj).n;
                if (aqbVar2 != null && aqbVar2.K && aqbVar2.P > 0.0f) {
                    aqbVar.P = 0.0f;
                    break;
                }
            }
        }
        yo2 yo2Var = this.r;
        if (yo2Var != null) {
            yo2Var.a(aqbVar);
        }
        q();
        requestLayout();
        if (this.r != null) {
            return false;
        }
        return true;
    }

    public final void m(long j, boolean z) {
        if (this.r0) {
            long k = Utilities.k(j, getDuration(), 0L);
            if (!this.u0) {
                this.y0 = k;
            }
            this.s0 = System.currentTimeMillis() - k;
            this.t0 = z;
            if (this.r0) {
                vo2 vo2Var = this.A0;
                cm.r(vo2Var);
                vo2Var.run();
            }
        }
    }

    public final void n(aqb aqbVar) {
        if (aqbVar != null && aqbVar.T != null) {
            o(aqbVar.S);
            int i = 0;
            while (true) {
                ArrayList arrayList = this.h;
                if (i < arrayList.size()) {
                    ((yo2) arrayList.get(i)).a((aqb) aqbVar.T.get(i));
                    i++;
                } else {
                    return;
                }
            }
        } else {
            b();
        }
    }

    public final void o(po2 po2Var) {
        oo2 oo2Var;
        yo2 yo2Var;
        if (po2Var == null) {
            po2Var = new po2(".");
        }
        ArrayList arrayList = po2Var.e;
        this.f = po2Var;
        vo2 vo2Var = this.L;
        cm.r(vo2Var);
        int i = 0;
        while (true) {
            int size = arrayList.size();
            ArrayList arrayList2 = this.h;
            if (i < Math.max(size, arrayList2.size())) {
                if (i < arrayList.size()) {
                    oo2Var = (oo2) arrayList.get(i);
                } else {
                    oo2Var = null;
                }
                if (i < arrayList2.size()) {
                    yo2Var = (yo2) arrayList2.get(i);
                } else {
                    yo2Var = null;
                }
                if (yo2Var == null && oo2Var != null) {
                    yo2 yo2Var2 = new yo2(this);
                    if (this.o0) {
                        yo2Var2.c.H();
                    }
                    yo2Var2.b(oo2Var, true);
                    arrayList2.add(yo2Var2);
                } else if (oo2Var != null) {
                    yo2Var.b(oo2Var, true);
                } else if (yo2Var != null) {
                    this.n.add(yo2Var);
                    arrayList2.remove(yo2Var);
                    yo2Var.b(null, true);
                    i--;
                }
                i++;
            } else {
                q();
                invalidate();
                cm.g3(vo2Var, 360L);
                return;
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i < arrayList.size()) {
                ((yo2) arrayList.get(i)).c.H();
                i++;
            } else {
                this.o0 = true;
                return;
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i < arrayList.size()) {
                ((yo2) arrayList.get(i)).c.J();
                i++;
            } else {
                this.o0 = false;
                cm.r(this.A0);
                return;
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        yo2 yo2Var;
        aqb aqbVar;
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt == this.d) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            } else {
                int i6 = 0;
                while (true) {
                    ArrayList arrayList = this.h;
                    if (i6 < arrayList.size()) {
                        if (childAt == ((yo2) arrayList.get(i6)).e) {
                            yo2Var = (yo2) arrayList.get(i6);
                            break;
                        }
                        i6++;
                    } else {
                        yo2Var = null;
                        break;
                    }
                }
                if (yo2Var != null && (aqbVar = yo2Var.n) != null && (i3 = aqbVar.k0) > 0 && (i4 = aqbVar.l0) > 0) {
                    if (aqbVar.Q % 90 == 1) {
                        i4 = i3;
                        i3 = i4;
                    }
                    float f = i3;
                    float f2 = i4;
                    float min = Math.min(1.0f, Math.max(f / size, f2 / size2));
                    childAt.measure(View.MeasureSpec.makeMeasureSpec((int) (f * min), 1073741824), View.MeasureSpec.makeMeasureSpec((int) (f2 * min), 1073741824));
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                }
            }
        }
    }

    public final void p() {
        boolean z;
        CameraView cameraView = this.d;
        boolean z2 = false;
        if (cameraView != null && this.b0) {
            z = true;
        } else {
            z = false;
        }
        if (this.e != null) {
            z2 = true;
        }
        if (z == z2) {
            return;
        }
        if (z) {
            this.e = cameraView.getBlurRenderNode();
        } else {
            this.e = null;
        }
    }

    public final void q() {
        ArrayList arrayList;
        boolean z;
        this.r = null;
        this.s = null;
        int i = 0;
        while (true) {
            arrayList = this.h;
            if (i >= arrayList.size()) {
                break;
            }
            yo2 yo2Var = (yo2) arrayList.get(i);
            if (yo2Var.n == null) {
                if (this.r == null) {
                    this.r = yo2Var;
                } else {
                    this.s = yo2Var;
                    break;
                }
            }
            i++;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            yo2 yo2Var2 = (yo2) arrayList.get(i2);
            if (yo2Var2 == this.r) {
                z = true;
            } else {
                z = false;
            }
            yo2Var2.m = z;
        }
    }

    public void setCameraNeedsBlur(boolean z) {
        if (this.b0 == z) {
            return;
        }
        this.b0 = z;
        p();
    }

    public void setCameraThumb(Drawable drawable) {
        this.V = drawable;
        invalidate();
    }

    public void setCameraThumbVisible(boolean z) {
        this.W = z;
        invalidate();
    }

    public void setCameraView(CameraView cameraView) {
        CameraView cameraView2 = this.d;
        if (cameraView2 != cameraView && cameraView2 != null) {
            cameraView2.unlistenDraw(new vo2(this, (byte) 1));
            cm.E2(this.d);
            this.d = null;
            p();
        }
        this.d = cameraView;
        if (cameraView != null) {
            addView(cameraView, zdf.e(-1, -1, 119));
        }
        CameraView cameraView3 = this.d;
        if (cameraView3 != null) {
            cameraView3.unlistenDraw(new vo2(this, (byte) 1));
        }
        this.d = cameraView;
        if (cameraView != null) {
            cameraView.listenDraw(new vo2(this, (byte) 1));
        }
        p();
        invalidate();
    }

    public void setCancelGestures(Runnable runnable) {
        this.p0 = runnable;
    }

    public void setMuted(boolean z) {
        if (this.z0 == z) {
            return;
        }
        this.z0 = z;
    }

    public void setOnCameraThumbClick(Runnable runnable) {
        this.a0 = runnable;
    }

    public void setPlaying(boolean z) {
        boolean z2 = this.x0;
        this.x0 = true;
        if (this.u0 != z) {
            this.u0 = z;
            if (!z) {
                this.y0 = getPosition();
            } else if (z2) {
                m(this.y0, false);
            } else {
                this.t0 = false;
            }
            if (this.r0) {
                vo2 vo2Var = this.A0;
                cm.r(vo2Var);
                vo2Var.run();
            }
        }
    }

    public void setPreview(boolean z) {
        if (this.r0 != z) {
            this.r0 = z;
            ArrayList arrayList = this.h;
            int i = 0;
            if (z) {
                tn0 tn0Var = this.K;
                if (tn0Var != null) {
                    tn0Var.d();
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((yo2) arrayList.get(i2)).a = i2;
                }
            }
            this.t0 = false;
            this.y0 = 0L;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                yo2 yo2Var = (yo2) obj;
                xo2 xo2Var = yo2Var.d;
                if (xo2Var != null) {
                    xo2Var.setAudioEnabled(z, true);
                    if (z && !this.u0) {
                        yo2Var.d.pause();
                    } else {
                        yo2Var.d.play();
                    }
                }
            }
            vo2 vo2Var = this.A0;
            cm.r(vo2Var);
            if (z) {
                this.s0 = System.currentTimeMillis();
                cm.g3(vo2Var, 1000.0f / cm.r);
            }
        }
    }

    public void setPreviewView(f29 f29Var) {
        this.w0 = f29Var;
    }

    public void setResetState(Runnable runnable) {
        this.q0 = runnable;
    }

    @Override
    public void setScrimHidden(boolean z) {
        nk4.b(this, z);
    }

    public void setTimelineView(fbc fbcVar) {
        this.v0 = fbcVar;
    }
}
