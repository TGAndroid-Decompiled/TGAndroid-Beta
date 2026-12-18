package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextPaint;
import android.view.View;
import j$.util.Comparator$CC;
import java.io.File;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.AnimatedFileDrawableStream;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public abstract class w0d extends View implements r18 {
    public String H;
    public int I;
    public final TextPaint J;
    public BitmapShader K;
    public final RectF L;
    public final Paint M;
    public final Paint N;
    public final RectF O;
    public final Matrix P;
    public final op8 Q;
    public yr8 R;
    public double S;
    public boolean T;
    public final ImageReceiver U;
    public int V;
    public int W;
    public boolean a;
    public int a0;
    public gn b;
    public int b0;
    public long c;
    private final Path c0;
    public Uri d;
    public long d0;
    public Runnable e;
    public long e0;
    public u0d f;
    public int f0;
    public int g0;
    public float h;
    public ArrayList h0;
    public TLRPC.Document i0;
    public String j0;
    public int k0;
    public int n;
    public int r;
    public boolean s;
    public Bitmap w;
    public Bitmap x;
    public final Drawable y;

    public w0d(Context context, op8 op8Var) {
        super(context);
        this.n = -1;
        TextPaint textPaint = new TextPaint(1);
        this.J = textPaint;
        this.L = new RectF();
        this.M = new Paint(2);
        this.N = new Paint(2);
        this.O = new RectF();
        this.P = new Matrix();
        this.c0 = new Path();
        this.k0 = -1;
        setVisibility(4);
        this.y = context.getResources().getDrawable(2131232837);
        textPaint.setTextSize(cm.M(13.0f));
        textPaint.setColor(-1);
        this.Q = op8Var;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.U = imageReceiver;
        imageReceiver.o0(this);
        imageReceiver.k1 = new t6c(this, (byte) 18);
    }

    public final void a() {
        if (this.e != null) {
            Utilities.e.a(this.e);
            this.e = null;
        }
        if (this.f != null) {
            Utilities.e.a(this.f);
            this.f = null;
        }
        gn gnVar = this.b;
        if (gnVar != null) {
            AnimatedFileDrawableStream animatedFileDrawableStream = gnVar.w0;
            if (animatedFileDrawableStream != null) {
                animatedFileDrawableStream.b(true);
            }
            if (gnVar.h0 != null) {
                gnVar.h0.h();
            }
        }
        Utilities.e.b(new noc(this, (byte) 20));
        setVisibility(4);
        this.x = null;
        this.K = null;
        invalidate();
        this.n = -1;
        this.d = null;
        this.s = false;
        this.a = false;
        if (this.d0 != 0) {
            this.d0 = 0L;
            this.j0 = null;
            this.i0 = null;
            this.h0 = null;
            b(-1);
        }
    }

    public final void b(int i) {
        int i2 = this.k0;
        if (i2 == i) {
            return;
        }
        int i3 = v18.b2;
        int i4 = v18.a2;
        if (i == -1) {
            v18.f(i2).n(this, i4);
            v18.f(this.k0).n(this, i3);
        } else {
            v18.f(i).b(this, i4);
            v18.f(i).b(this, i3);
        }
        this.k0 = i;
    }

    public final void c(defpackage.ug7 r12, defpackage.b0d r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w0d.c(ug7, b0d):void");
    }

    public final void d(File file) {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
            ArrayList arrayList = new ArrayList();
            long j = 0;
            int i = 0;
            int i2 = 0;
            while (true) {
                String readLine = randomAccessFile.readLine();
                if (readLine != null) {
                    if (readLine.startsWith("file=mtproto:")) {
                        j = Long.parseLong(readLine.substring(13));
                    } else if (readLine.startsWith("frame_width=")) {
                        i = Integer.parseInt(readLine.substring(12));
                    } else if (readLine.startsWith("frame_height=")) {
                        i2 = Integer.parseInt(readLine.substring(13));
                    } else {
                        String[] split = readLine.split(",");
                        if (split.length == 3) {
                            arrayList.add(new v0d(Integer.parseInt(split[1]), Integer.parseInt(split[2]), Double.parseDouble(split[0])));
                        }
                    }
                } else {
                    Collections.sort(arrayList, Comparator$CC.comparingDouble(new x38((byte) 6)));
                    this.e0 = j;
                    this.f0 = i;
                    this.g0 = i2;
                    this.h0 = arrayList;
                    return;
                }
            }
        } catch (Exception e) {
            pj4.g(e, true);
            this.h0 = null;
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.a2) {
            if (((String) objArr[0]).equals(this.j0)) {
                kj4.H(i2);
                File K = kj4.K(this.i0);
                if (K != null && K.exists()) {
                    d(K);
                }
                this.j0 = null;
                this.i0 = null;
                b(-1);
            }
        } else if (i == v18.b2 && ((String) objArr[0]).equals(this.j0)) {
            this.j0 = null;
            this.i0 = null;
            b(-1);
        }
    }

    public final void e(defpackage.ug7 r18, final float r19, int r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w0d.e(ug7, float, int):void");
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.U.H();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.U.J();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Bitmap bitmap = this.w;
        if (bitmap != null) {
            bitmap.recycle();
            this.w = null;
        }
        boolean z = this.T;
        TextPaint textPaint = this.J;
        Drawable drawable = this.y;
        if (z) {
            canvas.save();
            this.c0.rewind();
            RectF rectF = cm.P;
            rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            this.c0.addRoundRect(rectF, cm.M(6.0f), cm.M(6.0f), Path.Direction.CW);
            canvas.clipPath(this.c0);
            canvas.scale(getWidth() / this.a0, getHeight() / this.b0);
            canvas.translate(-this.V, -this.W);
            ImageReceiver imageReceiver = this.U;
            imageReceiver.h0(0.0f, 0.0f, imageReceiver.p(), imageReceiver.n());
            imageReceiver.g(canvas);
            canvas.restore();
            drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            drawable.draw(canvas);
            canvas.drawText(this.H, (getMeasuredWidth() - this.I) / 2.0f, getMeasuredHeight() - cm.M(9.0f), textPaint);
        } else if (this.x != null && this.K != null) {
            Matrix matrix = this.P;
            matrix.reset();
            float measuredWidth = getMeasuredWidth() / this.x.getWidth();
            matrix.preScale(measuredWidth, measuredWidth);
            this.K.setLocalMatrix(matrix);
            RectF rectF2 = this.O;
            rectF2.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            canvas.drawRoundRect(rectF2, cm.M(6.0f), cm.M(6.0f), this.N);
            drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            drawable.draw(canvas);
            canvas.drawText(this.H, (getMeasuredWidth() - this.I) / 2.0f, getMeasuredHeight() - cm.M(9.0f), textPaint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setPivotY(getMeasuredHeight());
    }
}
