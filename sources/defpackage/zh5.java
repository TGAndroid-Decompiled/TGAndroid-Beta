package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.webrtc.RendererCommon;
public final class zh5 extends ViewGroup {
    public static final int c0 = 0;
    public final long H;
    public boolean I;
    public long J;
    public boolean K;
    public float L;
    public long M;
    public float N;
    public float O;
    public boolean P;
    public final float[] Q;
    public final float[] R;
    public final float[] S;
    public float T;
    public float U;
    public int V;
    public int W;
    public final String a;
    public final db1 a0;
    public oe2 b;
    public final ix0 b0;
    public final jjf c;
    public final bb1 d;
    public final TextView e;
    public final Paint f;
    public final RectF h;
    public d1c n;
    public boolean r;
    public volatile long s;
    public volatile int w;
    public volatile int x;
    public long y;

    public zh5(ix0 ix0Var, Context context, String str, oe2 oe2Var) {
        super(context);
        Context context2;
        this.b0 = ix0Var;
        Paint paint = new Paint(1);
        this.f = paint;
        this.h = new RectF();
        this.H = SystemClock.elapsedRealtime();
        this.I = false;
        this.N = 0.0f;
        this.O = 0.0f;
        this.Q = new float[4];
        this.R = new float[4];
        this.S = new float[4];
        this.a0 = new db1(this, (byte) 1);
        this.a = str;
        this.b = oe2Var;
        setBackgroundColor(-14999773);
        setOutlineProvider(new hk((byte) 4));
        setClipToOutline(true);
        if (oe2Var != null) {
            context2 = context;
            jjf jjfVar = new jjf(context2, false, false, false, false);
            this.c = jjfVar;
            RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
            ijf ijfVar = jjfVar.d;
            ijfVar.setScalingType(scalingType);
            ijfVar.setEnableHardwareScaler(true);
            jjfVar.e0 = (byte) 1;
            ijfVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new yh5(this));
            View view = jjfVar.h;
            if (view != null) {
                view.setVisibility(8);
            }
            addView(jjfVar);
        } else {
            context2 = context;
            this.c = null;
        }
        bb1 bb1Var = new bb1(context2);
        this.d = bb1Var;
        addView(bb1Var);
        TextView textView = new TextView(context2);
        this.e = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 13.0f);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(1);
        textView.setShadowLayer(nm.M(2.0f), 0.0f, 0.0f, Integer.MIN_VALUE);
        addView(textView);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(nm.M(2.0f));
        paint.setColor(aje.v0(null, aje.Zg, false));
        setWillNotDraw(false);
        b();
    }

    public final void a() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        d1c d1cVar = this.n;
        if (d1cVar != null && sharedInstance != null) {
            sharedInstance.removeExtraRemoteSink(d1cVar, this.r, this.a0);
        }
        this.n = null;
        jjf jjfVar = this.c;
        if (jjfVar != null) {
            jjfVar.d.e();
        }
    }

    public final void b() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        oe2 oe2Var = this.b;
        if (oe2Var != null && this.c != null && this.n == null && sharedInstance != null && sharedInstance.addExtraRemoteSink(oe2Var.a, oe2Var.b, this.a0)) {
            oe2 oe2Var2 = this.b;
            this.n = oe2Var2.a;
            this.r = oe2Var2.b;
        }
    }

    public final void c(boolean z) {
        oe2 oe2Var;
        int i;
        int i2;
        int i3 = this.w;
        int i4 = this.x;
        if (i3 > 0 && i4 > 0) {
            this.N = i3 / i4;
            return;
        }
        jjf jjfVar = this.c;
        if (jjfVar != null) {
            ijf ijfVar = jjfVar.d;
            if (ijfVar.c.S && (i = ijfVar.e) > 0 && (i2 = ijfVar.f) > 0) {
                this.N = i / i2;
                return;
            }
        }
        if (z && this.N <= 0.0f && (oe2Var = this.b) != null) {
            float f = oe2Var.c;
            if (f > 0.0f) {
                this.N = f;
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        long min;
        float f;
        super.dispatchDraw(canvas);
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = this.M;
        if (j == 0) {
            min = 16;
        } else {
            min = Math.min(48L, uptimeMillis - j);
        }
        this.M = uptimeMillis;
        if (this.K && this.I) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float f2 = this.L;
        float min2 = (Math.min(1.0f, ((float) min) / 150.0f) * (f - f2)) + f2;
        this.L = min2;
        if (min2 > 0.01f) {
            Paint paint = this.f;
            float strokeWidth = paint.getStrokeWidth() / 2.0f;
            RectF rectF = this.h;
            rectF.set(strokeWidth, strokeWidth, getWidth() - strokeWidth, getHeight() - strokeWidth);
            paint.setAlpha((int) (this.L * 255.0f));
            canvas.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint);
        }
        if (Math.abs(f - this.L) > 0.01f) {
            invalidate();
            return;
        }
        this.L = f;
        this.M = 0L;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        int i5 = i3 - i;
        int i6 = i4 - i2;
        int i7 = 0;
        this.d.layout(0, 0, i5, i6);
        jjf jjfVar = this.c;
        if (jjfVar != null) {
            int measuredWidth = jjfVar.getMeasuredWidth();
            int measuredHeight = jjfVar.getMeasuredHeight();
            int i8 = (i5 - measuredWidth) / 2;
            int i9 = (i6 - measuredHeight) / 2;
            jjfVar.layout(i8, i9, i8 + measuredWidth, i9 + measuredHeight);
            float max = Math.max(i5 / measuredWidth, i6 / measuredHeight);
            jjfVar.setScaleX(max);
            jjfVar.setScaleY(max);
        }
        if (i5 >= nm.M(72.0f) && i6 >= nm.M(48.0f)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            i7 = 8;
        }
        TextView textView = this.e;
        textView.setVisibility(i7);
        int M = (i6 - nm.M(6.0f)) - textView.getMeasuredHeight();
        textView.layout(nm.M(6.0f), M, textView.getMeasuredWidth() + nm.M(6.0f), textView.getMeasuredHeight() + M);
        invalidateOutline();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        this.d.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        this.e.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, size - nm.M(12.0f)), 1073741824), 0);
        jjf jjfVar = this.c;
        if (jjfVar != null) {
            int i3 = this.V;
            if (i3 > 0) {
                size = i3;
            }
            int i4 = this.W;
            if (i4 > 0) {
                size2 = i4;
            }
            if (jjfVar.getMeasuredWidth() != size || jjfVar.getMeasuredHeight() != size2 || jjfVar.isLayoutRequested()) {
                jjfVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            }
        }
    }
}
