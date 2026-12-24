package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.webrtc.RendererCommon;
public final class ym5 extends FrameLayout implements do5 {
    public ImageView A0;
    public boolean B0;
    public final Rect C0;
    public xn7 D0;
    public int E0;
    public int F0;
    public int G0;
    public final Paint H;
    public ValueAnimator H0;
    public boolean I;
    public int I0;
    public final fh2 J;
    public int J0;
    public final yl5 K;
    public ValueAnimator K0;
    public boolean L;
    public boolean L0;
    public float M;
    public final FrameLayout N;
    public final int O;
    public final p5b P;
    public int Q;
    public final a01 R;
    public boolean S;
    public boolean T;
    public boolean U;
    public float V;
    public final Paint W;
    public final um5 a;
    public final yj9 a0;
    public boolean b;
    public final ImageView b0;
    public fm5 c;
    public boolean c0;
    public dm5 d;
    public float d0;
    public fm5 e;
    public final xm5 e0;
    public boolean f;
    public ValueAnimator f0;
    public boolean g0;
    public boolean h;
    public float h0;
    public float i0;
    public float j0;
    public float k0;
    public float l0;
    public boolean m0;
    public boolean n;
    public float n0;
    public final ImageReceiver o0;
    public final ArrayList p0;
    public eo5 q0;
    public boolean r;
    public boolean r0;
    public boolean s;
    public float s0;
    public Bitmap t0;
    public Paint u0;
    public boolean v0;
    public boolean w;
    public float w0;
    public gh2 x;
    public final e93 x0;
    public final zn5 y;
    public final Drawable y0;
    public float z0;

    public ym5(zn5 zn5Var, fh2 fh2Var, yl5 yl5Var) {
        super(zn5Var.getContext());
        this.H = new Paint(1);
        Paint paint = new Paint(1);
        this.W = paint;
        this.d0 = 1.0f;
        this.o0 = new ImageReceiver(null);
        this.p0 = new ArrayList();
        this.C0 = new Rect();
        this.J = fh2Var;
        int i = yl5Var.a;
        this.O = i;
        e93 e93Var = new e93(zn5Var.getContext(), 2131230930);
        this.x0 = e93Var;
        e93Var.a(true, false);
        e93Var.i = -cn.M(4.0f);
        e93Var.j = cn.M(6.0f);
        e93Var.k = cn.M(6.0f);
        e93Var.invalidateSelf();
        float O = cn.O(3.4f);
        e93Var.c.setStrokeWidth(O);
        e93Var.d.setStrokeWidth(O * 1.47f);
        this.y0 = zn5Var.getContext().getResources().getDrawable(2131232710).mutate();
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTypeface(cn.o());
        textPaint.setTextSize(cn.M(13.0f));
        textPaint.setColor(-1);
        TextPaint textPaint2 = new TextPaint(1);
        textPaint2.setTypeface(cn.o());
        textPaint2.setTextSize(cn.M(15.0f));
        textPaint2.setColor(-1);
        String M0 = xo6.M0(2131742666, null);
        String M02 = xo6.M0(2131742663, null);
        int M = cn.M(400.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        StaticLayout staticLayout = new StaticLayout(M02, textPaint, M, alignment, 1.0f, 0.0f, false);
        StaticLayout staticLayout2 = new StaticLayout(xo6.a0("VoipVideoNotAvailable", null, 2131742668, xo6.G(pq7.v1(i).r4.b1.f(), "Participants", new Object[0])), textPaint, cn.M(400.0f), alignment, 1.0f, 0.0f, false);
        String M03 = xo6.M0(2131742664, null);
        um5 um5Var = new um5(this, zn5Var.getContext(), fh2Var, zn5Var, textPaint, staticLayout2, textPaint2, M03, textPaint2.measureText(M03), staticLayout, yl5Var, M0, textPaint.measureText(M0));
        this.a = um5Var;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        p9d p9dVar = um5Var.d;
        p9dVar.setScalingType(scalingType);
        this.y = zn5Var;
        this.K = yl5Var;
        p9dVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new vm5(this));
        TextureView textureView = um5Var.e;
        if (textureView != null) {
            p9dVar.setBackgroundRenderer(textureView);
            if (!p9dVar.c.S) {
                textureView.setAlpha(0.0f);
            }
        }
        setClipChildren(false);
        p9dVar.setAlpha(0.0f);
        addView(um5Var);
        xm5 xm5Var = new xm5(this, getContext());
        this.e0 = xm5Var;
        addView(xm5Var);
        p5b p5bVar = new p5b(zn5Var.getContext());
        this.P = p5bVar;
        p5bVar.setTextSize(13);
        p5bVar.setTextColor(or2.p(-1, 229));
        p5bVar.setTypeface(cn.o());
        p5bVar.setFullTextMaxLines(1);
        p5bVar.setBuildFullLayout(true);
        FrameLayout frameLayout = new FrameLayout(zn5Var.getContext());
        this.N = frameLayout;
        frameLayout.addView(p5bVar, mgf.d(-1, -2.0f, 19, 32.0f, 0.0f, 8.0f, 0.0f));
        addView(frameLayout, mgf.c(32.0f, -1));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(cn.M(2.0f));
        paint.setColor(l8c.v0(null, l8c.Zg, false));
        frameLayout.setClipChildren(false);
        ?? imageView = new ImageView(zn5Var.getContext());
        this.a0 = imageView;
        addView((View) imageView, mgf.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        ImageView imageView2 = new ImageView(zn5Var.getContext());
        this.b0 = imageView2;
        addView(imageView2, mgf.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        imageView2.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
        imageView2.setImageDrawable(zn5Var.getContext().getDrawable(2131232845));
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        int M2 = cn.M(19.0f);
        int p = or2.p(-1, 100);
        l4a h0 = l8c.h0(M2, M2, M2, M2, 0, p, p);
        a01 a01Var = new a01((byte) 4, zn5Var.getContext(), this);
        this.R = a01Var;
        a01Var.setText(xo6.M0(2131742662, null));
        a01Var.setTextSize(1, 15.0f);
        a01Var.setTypeface(cn.o());
        a01Var.setPadding(cn.M(21.0f), 0, cn.M(21.0f), 0);
        a01Var.setTextColor(-1);
        a01Var.setBackground(h0);
        a01Var.setGravity(17);
        a01Var.setOnClickListener(new e95(this, (byte) 2));
        addView(a01Var, mgf.e(-2, 38, 51));
    }

    public static ym5 c(ArrayList arrayList, tj5 tj5Var, fm5 fm5Var, dm5 dm5Var, fm5 fm5Var2, gh2 gh2Var, fh2 fh2Var, yl5 yl5Var) {
        ym5 ym5Var;
        int i = 0;
        while (true) {
            if (i < arrayList.size()) {
                if (gh2Var.equals(((ym5) arrayList.get(i)).x)) {
                    ym5Var = (ym5) arrayList.get(i);
                    break;
                }
                i++;
            } else {
                ym5Var = null;
                break;
            }
        }
        if (ym5Var == null) {
            ym5Var = new ym5(tj5Var, fh2Var, yl5Var);
        }
        if (fm5Var != null) {
            ym5Var.setPrimaryView(fm5Var);
        }
        if (dm5Var != null) {
            ym5Var.setSecondaryView(dm5Var);
        }
        if (fm5Var2 != null) {
            ym5Var.setTabletGridView(fm5Var2);
        }
        return ym5Var;
    }

    @Override
    public final void a() {
        invalidate();
        k(true);
        xm5 xm5Var = this.e0;
        if (xm5Var.getVisibility() == 0) {
            xm5Var.a(true);
        }
    }

    public final void b(boolean z) {
        this.S = true;
        this.w = false;
        this.y.e(this);
        if (z) {
            if (this.x.a.self) {
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().setLocalSink(null, this.x.b);
                }
            } else if (VoIPService.getSharedInstance() != null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                gh2 gh2Var = this.x;
                sharedInstance.removeRemoteSink(gh2Var.a, gh2Var.b);
            }
        }
        f();
        ValueAnimator valueAnimator = this.f0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f0.cancel();
        }
        this.a.d.e();
    }

    public final void d() {
        String str;
        int f;
        int f2;
        if (this.t0 == null) {
            HashMap hashMap = this.J.h;
            gh2 gh2Var = this.x;
            boolean z = gh2Var.b;
            TLRPC.GroupCallParticipant groupCallParticipant = gh2Var.a;
            if (z) {
                str = groupCallParticipant.presentationEndpoint;
            } else {
                str = groupCallParticipant.videoEndpoint;
            }
            Bitmap bitmap = (Bitmap) hashMap.get(str);
            this.t0 = bitmap;
            this.a.setThumb(bitmap);
            if (this.t0 == null) {
                long F1 = fi7.F1(this.x.a.peer);
                gh2 gh2Var2 = this.x;
                boolean z2 = gh2Var2.a.self;
                ImageReceiver imageReceiver = this.o0;
                if (z2 && gh2Var2.b) {
                    imageReceiver.f0(new dv7(false, -14602694, -13935795, -14395293, -14203560));
                    return;
                }
                int i = (F1 > 0L ? 1 : (F1 == 0L ? 0 : -1));
                int i2 = this.O;
                if (i > 0) {
                    TLRPC.User a2 = pq7.v1(i2).a2(Long.valueOf(F1));
                    xz5 l = xz5.l(i2, 1, a2);
                    if (a2 != null) {
                        f2 = le0.c(a2.id);
                    } else {
                        f2 = or2.f(0.2f, -16777216, -1);
                    }
                    imageReceiver.c0(l, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{or2.f(0.2f, f2, -16777216), or2.f(0.4f, f2, -16777216)}), null, a2, 0);
                    return;
                }
                TLRPC.Chat N0 = pq7.v1(i2).N0(Long.valueOf(-F1));
                xz5 a = xz5.a(1, N0);
                if (N0 != null) {
                    f = le0.c(N0.id);
                } else {
                    f = or2.f(0.2f, -16777216, -1);
                }
                imageReceiver.c0(a, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{or2.f(0.2f, f, -16777216), or2.f(0.4f, f, -16777216)}), null, N0, 0);
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float M;
        boolean z = this.w;
        zn5 zn5Var = this.y;
        um5 um5Var = this.a;
        if (z) {
            float y = (um5Var.getY() + um5Var.getMeasuredHeight()) - um5Var.R;
            FrameLayout frameLayout = this.N;
            float measuredHeight = (y - frameLayout.getMeasuredHeight()) + this.s0;
            boolean z2 = this.h;
            yj9 yj9Var = this.a0;
            if (!z2 && !this.f) {
                if (!this.b && !this.r) {
                    if (this.d != null) {
                        frameLayout.setAlpha(1.0f - zn5Var.c);
                        yj9Var.setAlpha(1.0f - zn5Var.c);
                    } else {
                        frameLayout.setAlpha(1.0f);
                        yj9Var.setAlpha(1.0f);
                    }
                } else {
                    if (!yl5.t5 && !yl5.u5) {
                        measuredHeight = dg9.d(1.0f, zn5Var.d0, cn.M(90.0f) * zn5Var.c, measuredHeight);
                    }
                    frameLayout.setAlpha(1.0f);
                    yj9Var.setAlpha(1.0f);
                }
            } else {
                frameLayout.setAlpha(1.0f - zn5Var.n);
                yj9Var.setAlpha(1.0f - zn5Var.n);
            }
            boolean z3 = this.b;
            p5b p5bVar = this.P;
            if (!z3 && !this.r) {
                p5bVar.setFullAlpha(0.0f);
            } else {
                p5bVar.setFullAlpha(zn5Var.c);
            }
            yj9Var.setTranslationX(frameLayout.getX());
            yj9Var.setTranslationY(measuredHeight - cn.M(2.0f));
            ImageView imageView = this.b0;
            if (imageView.getVisibility() == 0) {
                imageView.setTranslationX((um5Var.getMeasuredWidth() - (um5Var.S * 2.0f)) - cn.M(32.0f));
                imageView.setTranslationY(measuredHeight - cn.M(2.0f));
                imageView.setAlpha(Math.min(1.0f - zn5Var.c, 1.0f - zn5Var.n));
            }
            frameLayout.setTranslationY(measuredHeight);
            if (this.B0) {
                M = 0.0f;
            } else {
                M = cn.M(6.0f) * zn5Var.c;
            }
            frameLayout.setTranslationX(M);
        }
        super.dispatchDraw(canvas);
        if (this.w) {
            eo5 eo5Var = this.q0;
            if (eo5Var != null) {
                boolean z4 = eo5Var.e;
                float f = this.V;
                if (z4) {
                    if (f != 1.0f) {
                        float f2 = f + 0.053333335f;
                        this.V = f2;
                        if (f2 > 1.0f) {
                            this.V = 1.0f;
                        } else {
                            invalidate();
                        }
                    }
                } else if (f != 0.0f) {
                    float f3 = f - 0.053333335f;
                    this.V = f3;
                    if (f3 < 0.0f) {
                        this.V = 0.0f;
                    } else {
                        invalidate();
                    }
                }
            }
            float f4 = this.V;
            float f5 = (1.0f - zn5Var.n) * (1.0f - zn5Var.c) * f4;
            if (f4 > 0.0f) {
                int i = (int) (f5 * 255.0f);
                Paint paint = this.W;
                paint.setAlpha(i);
                float max = (Math.max(0.0f, 1.0f - (Math.abs(this.s0) / cn.M(300.0f))) * 0.1f) + 0.9f;
                canvas.save();
                RectF rectF = cn.P;
                rectF.set(um5Var.getX() + um5Var.S, um5Var.getY() + um5Var.R, (um5Var.getX() + um5Var.getMeasuredWidth()) - um5Var.S, (um5Var.getY() + um5Var.getMeasuredHeight()) - um5Var.R);
                canvas.scale(max, max, rectF.centerX(), rectF.centerY());
                canvas.translate(0.0f, this.s0);
                float f6 = um5Var.b;
                canvas.drawRoundRect(rectF, f6, f6, paint);
                canvas.restore();
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.r0 && (view == this.a || view == this.e0)) {
            float max = (Math.max(0.0f, 1.0f - (Math.abs(this.s0) / cn.M(300.0f))) * 0.1f) + 0.9f;
            canvas.save();
            canvas.scale(max, max, (view.getMeasuredWidth() / 2.0f) + view.getX(), (view.getMeasuredHeight() / 2.0f) + view.getY());
            canvas.translate(0.0f, this.s0);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e() {
        this.a.d.e();
        eo5 eo5Var = this.q0;
        if (eo5Var != null) {
            this.K.k4.add(eo5Var);
            this.q0.b();
            eo5 eo5Var2 = this.q0;
            eo5Var2.c = null;
            eo5Var2.c(false);
        }
        this.q0 = null;
    }

    public final void f() {
        if (this.x != null && this.a.d.getMeasuredHeight() != 0 && this.a.d.getMeasuredWidth() != 0) {
            g75 g75Var = new g75(this, (byte) 10);
            m7c m7cVar = this.a.d.c;
            synchronized (m7cVar.c) {
                try {
                    c1 c1Var = m7cVar.d;
                    if (c1Var != null) {
                        c1Var.post(new fxc(m7cVar, g75Var, (byte) 27));
                    }
                } catch (Exception e) {
                    tk4.g(e, true);
                }
            }
        }
    }

    public final void g(boolean z, boolean z2) {
        boolean z3;
        if (this.n != z) {
            this.n = z;
            if ((this.c != null || this.e != null) && z2) {
                z3 = true;
            } else {
                z3 = false;
            }
            j(z3);
        }
    }

    public String getName() {
        long F1 = fi7.F1(this.x.a.peer);
        boolean D = km3.D(F1);
        int i = hwc.w0;
        if (D) {
            return uwc.r(pq7.v1(k5.a(i).a).a2(Long.valueOf(F1)));
        }
        return pq7.v1(k5.a(i).a).N0(Long.valueOf(-F1)).title;
    }

    public fm5 getPrimaryView() {
        return this.c;
    }

    public final void h(boolean z, boolean z2) {
        if (this.b != z) {
            this.b = z;
            this.U = true;
            j(z2);
        }
    }

    public final void i(float f, float f2, float f3, float f4, float f5, boolean z) {
        if (this.h0 == f && this.i0 == f2 && this.j0 == f3 && this.k0 == f4 && this.l0 == f5) {
            return;
        }
        this.m0 = z;
        this.h0 = f;
        this.i0 = f2;
        this.j0 = f3;
        this.k0 = f4;
        this.l0 = f5;
        this.a.invalidate();
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        if (!this.T) {
            this.a.invalidate();
        }
        fm5 fm5Var = this.c;
        if (fm5Var != null) {
            fm5Var.invalidate();
            yl5 yl5Var = this.K;
            if (yl5Var.L4 == this.c) {
                yl5Var.b.invalidate();
            }
        }
        dm5 dm5Var = this.d;
        if (dm5Var != null) {
            dm5Var.invalidate();
            if (this.d.getParent() != null) {
                ((View) this.d.getParent()).invalidate();
            }
        }
        if (getParent() != null) {
            ((View) getParent()).invalidate();
        }
    }

    public final void j(boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ym5.j(boolean):void");
    }

    public final void k(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ym5.k(boolean):void");
    }

    public final void l(int i) {
        int measuredWidth = this.y.getMeasuredWidth() - cn.M(6.0f);
        if ((this.I0 != i && i > 0) || (this.J0 != measuredWidth && measuredWidth > 0)) {
            if (i != 0) {
                this.I0 = i;
            }
            if (measuredWidth != 0) {
                this.J0 = measuredWidth;
            }
            this.P.h(measuredWidth - i, 0);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.o0.H();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.o0.J();
    }

    @Override
    public final void onMeasure(int r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ym5.onMeasure(int, int):void");
    }

    public void setAmplitude(double r2) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ym5.setAmplitude(double):void");
    }

    public void setPrimaryView(fm5 fm5Var) {
        if (this.c != fm5Var) {
            this.c = fm5Var;
            this.U = true;
            j(true);
        }
    }

    public void setSecondaryView(dm5 dm5Var) {
        if (this.d != dm5Var) {
            this.d = dm5Var;
            this.U = true;
            j(true);
        }
    }

    public void setTabletGridView(fm5 fm5Var) {
        if (this.e != fm5Var) {
            this.e = fm5Var;
            j(true);
        }
    }

    @Override
    public void setVisibility(int i) {
        super.setVisibility(i);
    }
}
