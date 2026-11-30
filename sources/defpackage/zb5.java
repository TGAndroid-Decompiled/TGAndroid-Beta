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
import org.telegram.tgnet.TLRPC;
import org.webrtc.RendererCommon;
public final class zb5 extends ViewGroup {
    public static final int W = 0;
    public final long E;
    public boolean F;
    public long G;
    public boolean H;
    public float I;
    public long J;
    public float K;
    public float L;
    public boolean M;
    public final float[] N;
    public final float[] O;
    public final float[] P;
    public float Q;
    public float R;
    public int S;
    public int T;
    public final p91 U;
    public final ac5 V;
    public final String a;
    public ed2 b;
    public final apc c;
    public final n91 d;
    public final TextView e;
    public final Paint f;
    public final RectF h;
    public TLRPC.GroupCallParticipant n;
    public boolean r;
    public volatile long s;
    public volatile int w;
    public volatile int x;
    public long y;

    public zb5(ac5 ac5Var, Context context, String str, ed2 ed2Var) {
        super(context);
        Context context2;
        this.V = ac5Var;
        Paint paint = new Paint(1);
        this.f = paint;
        this.h = new RectF();
        this.E = SystemClock.elapsedRealtime();
        this.F = false;
        this.K = 0.0f;
        this.L = 0.0f;
        this.N = new float[4];
        this.O = new float[4];
        this.P = new float[4];
        this.U = new p91(this, (byte) 1);
        this.a = str;
        this.b = ed2Var;
        setBackgroundColor(-14999773);
        setOutlineProvider(new xi((byte) 4));
        setClipToOutline(true);
        if (ed2Var != null) {
            context2 = context;
            apc apcVar = new apc(context2, false, false, false, false);
            this.c = apcVar;
            RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
            zoc zocVar = apcVar.d;
            zocVar.setScalingType(scalingType);
            zocVar.setEnableHardwareScaler(true);
            apcVar.b0 = (byte) 1;
            zocVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new yb5(this));
            View view = apcVar.h;
            if (view != null) {
                view.setVisibility(8);
            }
            addView(apcVar);
        } else {
            context2 = context;
            this.c = null;
        }
        n91 n91Var = new n91(context2);
        this.d = n91Var;
        addView(n91Var);
        TextView textView = new TextView(context2);
        this.e = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 13.0f);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(1);
        textView.setShadowLayer(gl.M(2.0f), 0.0f, 0.0f, Integer.MIN_VALUE);
        addView(textView);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(gl.M(2.0f));
        paint.setColor(pqb.w0(null, pqb.hh, false));
        setWillNotDraw(false);
        b();
    }

    public final void a() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        TLRPC.GroupCallParticipant groupCallParticipant = this.n;
        if (groupCallParticipant != null && sharedInstance != null) {
            sharedInstance.removeExtraRemoteSink(groupCallParticipant, this.r, this.U);
        }
        this.n = null;
        apc apcVar = this.c;
        if (apcVar != null) {
            apcVar.d.e();
        }
    }

    public final void b() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        ed2 ed2Var = this.b;
        if (ed2Var != null && this.c != null && this.n == null && sharedInstance != null && sharedInstance.addExtraRemoteSink(ed2Var.a, ed2Var.b, this.U)) {
            ed2 ed2Var2 = this.b;
            this.n = ed2Var2.a;
            this.r = ed2Var2.b;
        }
    }

    public final void c(boolean z) {
        ed2 ed2Var;
        int i;
        int i2;
        int i3 = this.w;
        int i4 = this.x;
        if (i3 > 0 && i4 > 0) {
            this.K = i3 / i4;
            return;
        }
        apc apcVar = this.c;
        if (apcVar != null) {
            zoc zocVar = apcVar.d;
            if (zocVar.c.P && (i = zocVar.e) > 0 && (i2 = zocVar.f) > 0) {
                this.K = i / i2;
                return;
            }
        }
        if (z && this.K <= 0.0f && (ed2Var = this.b) != null) {
            float f = ed2Var.c;
            if (f > 0.0f) {
                this.K = f;
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        long min;
        float f;
        super.dispatchDraw(canvas);
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = this.J;
        if (j == 0) {
            min = 16;
        } else {
            min = Math.min(48L, uptimeMillis - j);
        }
        this.J = uptimeMillis;
        if (this.H && this.F) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float f2 = this.I;
        float min2 = (Math.min(1.0f, ((float) min) / 150.0f) * (f - f2)) + f2;
        this.I = min2;
        if (min2 > 0.01f) {
            Paint paint = this.f;
            float strokeWidth = paint.getStrokeWidth() / 2.0f;
            RectF rectF = this.h;
            rectF.set(strokeWidth, strokeWidth, getWidth() - strokeWidth, getHeight() - strokeWidth);
            paint.setAlpha((int) (this.I * 255.0f));
            canvas.drawRoundRect(rectF, gl.M(4.0f), gl.M(4.0f), paint);
        }
        if (Math.abs(f - this.I) > 0.01f) {
            invalidate();
            return;
        }
        this.I = f;
        this.J = 0L;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        int i5 = i3 - i;
        int i6 = i4 - i2;
        int i7 = 0;
        this.d.layout(0, 0, i5, i6);
        apc apcVar = this.c;
        if (apcVar != null) {
            int measuredWidth = apcVar.getMeasuredWidth();
            int measuredHeight = apcVar.getMeasuredHeight();
            int i8 = (i5 - measuredWidth) / 2;
            int i9 = (i6 - measuredHeight) / 2;
            apcVar.layout(i8, i9, i8 + measuredWidth, i9 + measuredHeight);
            float max = Math.max(i5 / measuredWidth, i6 / measuredHeight);
            apcVar.setScaleX(max);
            apcVar.setScaleY(max);
        }
        if (i5 >= gl.M(72.0f) && i6 >= gl.M(48.0f)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            i7 = 8;
        }
        TextView textView = this.e;
        textView.setVisibility(i7);
        int M = (i6 - gl.M(6.0f)) - textView.getMeasuredHeight();
        textView.layout(gl.M(6.0f), M, textView.getMeasuredWidth() + gl.M(6.0f), textView.getMeasuredHeight() + M);
        invalidateOutline();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        this.d.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        this.e.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, size - gl.M(12.0f)), 1073741824), 0);
        apc apcVar = this.c;
        if (apcVar != null) {
            int i3 = this.S;
            if (i3 > 0) {
                size = i3;
            }
            int i4 = this.T;
            if (i4 > 0) {
                size2 = i4;
            }
            if (apcVar.getMeasuredWidth() != size || apcVar.getMeasuredHeight() != size2 || apcVar.isLayoutRequested()) {
                apcVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            }
        }
    }
}
