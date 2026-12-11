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
public final class yf5 extends FrameLayout implements dh5 {
    public pf7 A0;
    public int B0;
    public int C0;
    public int D0;
    public final Paint E;
    public ValueAnimator E0;
    public boolean F;
    public int F0;
    public final te2 G;
    public int G0;
    public final xe5 H;
    public ValueAnimator H0;
    public boolean I;
    public boolean I0;
    public float J;
    public final FrameLayout K;
    public final int L;
    public final kua M;
    public int N;
    public final ny0 O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public float S;
    public final Paint T;
    public final ca9 U;
    public final ImageView V;
    public boolean W;
    public final uf5 a;
    public float a0;
    public boolean b;
    public final xf5 b0;
    public ef5 c;
    public ValueAnimator c0;
    public cf5 d;
    public boolean d0;
    public ef5 e;
    public float e0;
    public boolean f;
    public float f0;
    public float g0;
    public boolean h;
    public float h0;
    public float i0;
    public boolean j0;
    public float k0;
    public final ImageReceiver l0;
    public final ArrayList m0;
    public boolean n;
    public eh5 n0;
    public boolean o0;
    public float p0;
    public Bitmap q0;
    public boolean r;
    public Paint r0;
    public boolean s;
    public boolean s0;
    public float t0;
    public final j63 u0;
    public final Drawable v0;
    public boolean w;
    public float w0;
    public ue2 x;
    public ImageView x0;
    public final zg5 y;
    public boolean y0;
    public final Rect z0;

    public yf5(zg5 zg5Var, te2 te2Var, xe5 xe5Var) {
        super(zg5Var.getContext());
        this.E = new Paint(1);
        Paint paint = new Paint(1);
        this.T = paint;
        this.a0 = 1.0f;
        this.l0 = new ImageReceiver(null);
        this.m0 = new ArrayList();
        this.z0 = new Rect();
        this.G = te2Var;
        int i = xe5Var.a;
        this.L = i;
        j63 j63Var = new j63(zg5Var.getContext(), 2131230929, -1);
        this.u0 = j63Var;
        j63Var.a(true, false);
        j63Var.i = -am.M(4.0f);
        j63Var.j = am.M(6.0f);
        j63Var.k = am.M(6.0f);
        j63Var.invalidateSelf();
        float O = am.O(3.4f);
        j63Var.c.setStrokeWidth(O);
        j63Var.d.setStrokeWidth(O * 1.47f);
        this.v0 = zg5Var.getContext().getResources().getDrawable(2131232705).mutate();
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTypeface(am.o());
        textPaint.setTextSize(am.M(13.0f));
        textPaint.setColor(-1);
        TextPaint textPaint2 = new TextPaint(1);
        textPaint2.setTypeface(am.o());
        textPaint2.setTextSize(am.M(15.0f));
        textPaint2.setColor(-1);
        String M0 = jh6.M0(2131742795, null);
        String M02 = jh6.M0(2131742792, null);
        int M = am.M(400.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        StaticLayout staticLayout = new StaticLayout(M02, textPaint, M, alignment, 1.0f, 0.0f, false);
        StaticLayout staticLayout2 = new StaticLayout(jh6.a0("VoipVideoNotAvailable", null, 2131742797, jh6.G(li7.s1(i).n4.W0.f(), "Participants", new Object[0])), textPaint, am.M(400.0f), alignment, 1.0f, 0.0f, false);
        String M03 = jh6.M0(2131742793, null);
        uf5 uf5Var = new uf5(this, zg5Var.getContext(), te2Var, zg5Var, textPaint, staticLayout2, textPaint2, M03, textPaint2.measureText(M03), staticLayout, xe5Var, M0, textPaint.measureText(M0));
        this.a = uf5Var;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        ouc oucVar = uf5Var.d;
        oucVar.setScalingType(scalingType);
        this.y = zg5Var;
        this.H = xe5Var;
        oucVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new vf5(this));
        TextureView textureView = uf5Var.e;
        if (textureView != null) {
            oucVar.setBackgroundRenderer(textureView);
            if (!oucVar.c.P) {
                textureView.setAlpha(0.0f);
            }
        }
        setClipChildren(false);
        oucVar.setAlpha(0.0f);
        addView(uf5Var);
        xf5 xf5Var = new xf5(this, getContext());
        this.b0 = xf5Var;
        addView(xf5Var);
        kua kuaVar = new kua(zg5Var.getContext());
        this.M = kuaVar;
        kuaVar.setTextSize(13);
        kuaVar.setTextColor(vo2.o(-1, 229));
        kuaVar.setTypeface(am.o());
        kuaVar.setFullTextMaxLines(1);
        kuaVar.setBuildFullLayout(true);
        FrameLayout frameLayout = new FrameLayout(zg5Var.getContext());
        this.K = frameLayout;
        frameLayout.addView(kuaVar, b1f.d(-1, -2.0f, 19, 32.0f, 0.0f, 8.0f, 0.0f));
        addView(frameLayout, b1f.c(32.0f, -1));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(am.M(2.0f));
        paint.setColor(jwb.x0(null, jwb.fh, false));
        frameLayout.setClipChildren(false);
        ?? imageView = new ImageView(zg5Var.getContext());
        this.U = imageView;
        addView((View) imageView, b1f.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        ImageView imageView2 = new ImageView(zg5Var.getContext());
        this.V = imageView2;
        addView(imageView2, b1f.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        imageView2.setPadding(am.M(4.0f), am.M(4.0f), am.M(4.0f), am.M(4.0f));
        imageView2.setImageDrawable(zg5Var.getContext().getDrawable(2131232840));
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        int M2 = am.M(19.0f);
        int o = vo2.o(-1, 100);
        pg0 i0 = jwb.i0(M2, M2, M2, M2, 0, o, o);
        ny0 ny0Var = new ny0((byte) 4, zg5Var.getContext(), this);
        this.O = ny0Var;
        ny0Var.setText(jh6.M0(2131742791, null));
        ny0Var.setTextSize(1, 15.0f);
        ny0Var.setTypeface(am.o());
        ny0Var.setPadding(am.M(21.0f), 0, am.M(21.0f), 0);
        ny0Var.setTextColor(-1);
        ny0Var.setBackground(i0);
        ny0Var.setGravity(17);
        ny0Var.setOnClickListener(new tf5(this, (byte) 0));
        addView(ny0Var, b1f.e(-2, 38, 51));
    }

    public static yf5 c(ArrayList arrayList, tc5 tc5Var, ef5 ef5Var, cf5 cf5Var, ef5 ef5Var2, ue2 ue2Var, te2 te2Var, xe5 xe5Var) {
        yf5 yf5Var;
        int i = 0;
        while (true) {
            if (i < arrayList.size()) {
                if (ue2Var.equals(((yf5) arrayList.get(i)).x)) {
                    yf5Var = (yf5) arrayList.get(i);
                    break;
                }
                i++;
            } else {
                yf5Var = null;
                break;
            }
        }
        if (yf5Var == null) {
            yf5Var = new yf5(tc5Var, te2Var, xe5Var);
        }
        if (ef5Var != null) {
            yf5Var.setPrimaryView(ef5Var);
        }
        if (cf5Var != null) {
            yf5Var.setSecondaryView(cf5Var);
        }
        if (ef5Var2 != null) {
            yf5Var.setTabletGridView(ef5Var2);
        }
        return yf5Var;
    }

    @Override
    public final void a() {
        invalidate();
        k(true);
        xf5 xf5Var = this.b0;
        if (xf5Var.getVisibility() == 0) {
            xf5Var.a(true);
        }
    }

    public final void b(boolean z) {
        this.P = true;
        this.w = false;
        this.y.e(this);
        if (z) {
            if (this.x.a.self) {
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().setLocalSink(null, this.x.b);
                }
            } else if (VoIPService.getSharedInstance() != null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                ue2 ue2Var = this.x;
                sharedInstance.removeRemoteSink(ue2Var.a, ue2Var.b);
            }
        }
        f();
        ValueAnimator valueAnimator = this.c0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.c0.cancel();
        }
        this.a.d.e();
    }

    public final void d() {
        String str;
        int f;
        int f2;
        if (this.q0 == null) {
            HashMap hashMap = this.G.h;
            ue2 ue2Var = this.x;
            boolean z = ue2Var.b;
            TLRPC.GroupCallParticipant groupCallParticipant = ue2Var.a;
            if (z) {
                str = groupCallParticipant.presentationEndpoint;
            } else {
                str = groupCallParticipant.videoEndpoint;
            }
            Bitmap bitmap = (Bitmap) hashMap.get(str);
            this.q0 = bitmap;
            this.a.setThumb(bitmap);
            if (this.q0 == null) {
                long C1 = ca7.C1(this.x.a.peer);
                ue2 ue2Var2 = this.x;
                boolean z2 = ue2Var2.a.self;
                ImageReceiver imageReceiver = this.l0;
                if (z2 && ue2Var2.b) {
                    imageReceiver.g0(new xm7(false, -14602694, -13935795, -14395293, -14203560));
                    return;
                }
                int i = (C1 > 0L ? 1 : (C1 == 0L ? 0 : -1));
                int i2 = this.L;
                if (i > 0) {
                    TLRPC.User X1 = li7.s1(i2).X1(Long.valueOf(C1));
                    vs5 l = vs5.l(i2, 1, X1);
                    if (X1 != null) {
                        f2 = zc0.c(X1.id);
                    } else {
                        f2 = vo2.f(0.2f, -16777216, -1);
                    }
                    imageReceiver.d0(l, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{vo2.f(0.2f, f2, -16777216), vo2.f(0.4f, f2, -16777216)}), null, X1, 0);
                    return;
                }
                TLRPC.Chat M0 = li7.s1(i2).M0(Long.valueOf(-C1));
                vs5 a = vs5.a(1, M0);
                if (M0 != null) {
                    f = zc0.c(M0.id);
                } else {
                    f = vo2.f(0.2f, -16777216, -1);
                }
                imageReceiver.d0(a, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{vo2.f(0.2f, f, -16777216), vo2.f(0.4f, f, -16777216)}), null, M0, 0);
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float M;
        boolean z = this.w;
        zg5 zg5Var = this.y;
        uf5 uf5Var = this.a;
        if (z) {
            float y = (uf5Var.getY() + uf5Var.getMeasuredHeight()) - uf5Var.O;
            FrameLayout frameLayout = this.K;
            float measuredHeight = (y - frameLayout.getMeasuredHeight()) + this.p0;
            boolean z2 = this.h;
            ca9 ca9Var = this.U;
            if (!z2 && !this.f) {
                if (!this.b && !this.r) {
                    if (this.d != null) {
                        frameLayout.setAlpha(1.0f - zg5Var.c);
                        ca9Var.setAlpha(1.0f - zg5Var.c);
                    } else {
                        frameLayout.setAlpha(1.0f);
                        ca9Var.setAlpha(1.0f);
                    }
                } else {
                    if (!xe5.q5 && !xe5.r5) {
                        measuredHeight = xz6.B(1.0f, zg5Var.a0, am.M(90.0f) * zg5Var.c, measuredHeight);
                    }
                    frameLayout.setAlpha(1.0f);
                    ca9Var.setAlpha(1.0f);
                }
            } else {
                frameLayout.setAlpha(1.0f - zg5Var.n);
                ca9Var.setAlpha(1.0f - zg5Var.n);
            }
            boolean z3 = this.b;
            kua kuaVar = this.M;
            if (!z3 && !this.r) {
                kuaVar.setFullAlpha(0.0f);
            } else {
                kuaVar.setFullAlpha(zg5Var.c);
            }
            ca9Var.setTranslationX(frameLayout.getX());
            ca9Var.setTranslationY(measuredHeight - am.M(2.0f));
            ImageView imageView = this.V;
            if (imageView.getVisibility() == 0) {
                imageView.setTranslationX((uf5Var.getMeasuredWidth() - (uf5Var.P * 2.0f)) - am.M(32.0f));
                imageView.setTranslationY(measuredHeight - am.M(2.0f));
                imageView.setAlpha(Math.min(1.0f - zg5Var.c, 1.0f - zg5Var.n));
            }
            frameLayout.setTranslationY(measuredHeight);
            if (this.y0) {
                M = 0.0f;
            } else {
                M = am.M(6.0f) * zg5Var.c;
            }
            frameLayout.setTranslationX(M);
        }
        super.dispatchDraw(canvas);
        if (this.w) {
            eh5 eh5Var = this.n0;
            if (eh5Var != null) {
                boolean z4 = eh5Var.e;
                float f = this.S;
                if (z4) {
                    if (f != 1.0f) {
                        float f2 = f + 0.053333335f;
                        this.S = f2;
                        if (f2 > 1.0f) {
                            this.S = 1.0f;
                        } else {
                            invalidate();
                        }
                    }
                } else if (f != 0.0f) {
                    float f3 = f - 0.053333335f;
                    this.S = f3;
                    if (f3 < 0.0f) {
                        this.S = 0.0f;
                    } else {
                        invalidate();
                    }
                }
            }
            float f4 = this.S;
            float f5 = (1.0f - zg5Var.n) * (1.0f - zg5Var.c) * f4;
            if (f4 > 0.0f) {
                int i = (int) (f5 * 255.0f);
                Paint paint = this.T;
                paint.setAlpha(i);
                float max = (Math.max(0.0f, 1.0f - (Math.abs(this.p0) / am.M(300.0f))) * 0.1f) + 0.9f;
                canvas.save();
                RectF rectF = am.P;
                rectF.set(uf5Var.getX() + uf5Var.P, uf5Var.getY() + uf5Var.O, (uf5Var.getX() + uf5Var.getMeasuredWidth()) - uf5Var.P, (uf5Var.getY() + uf5Var.getMeasuredHeight()) - uf5Var.O);
                canvas.scale(max, max, rectF.centerX(), rectF.centerY());
                canvas.translate(0.0f, this.p0);
                float f6 = uf5Var.b;
                canvas.drawRoundRect(rectF, f6, f6, paint);
                canvas.restore();
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.o0 && (view == this.a || view == this.b0)) {
            float max = (Math.max(0.0f, 1.0f - (Math.abs(this.p0) / am.M(300.0f))) * 0.1f) + 0.9f;
            canvas.save();
            canvas.scale(max, max, (view.getMeasuredWidth() / 2.0f) + view.getX(), (view.getMeasuredHeight() / 2.0f) + view.getY());
            canvas.translate(0.0f, this.p0);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e() {
        this.a.d.e();
        eh5 eh5Var = this.n0;
        if (eh5Var != null) {
            this.H.h4.add(eh5Var);
            this.n0.b();
            eh5 eh5Var2 = this.n0;
            eh5Var2.c = null;
            eh5Var2.c(false);
        }
        this.n0 = null;
    }

    public final void f() {
        if (this.x != null && this.a.d.getMeasuredHeight() != 0 && this.a.d.getMeasuredWidth() != 0) {
            c35 c35Var = new c35(this, (byte) 8);
            kvb kvbVar = this.a.d.c;
            synchronized (kvbVar.c) {
                try {
                    d1 d1Var = kvbVar.d;
                    if (d1Var != null) {
                        d1Var.post(new hjc(kvbVar, c35Var, (byte) 24));
                    }
                } catch (Exception e) {
                    lf4.g(e, true);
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
        long C1 = ca7.C1(this.x.a.peer);
        boolean D = fi3.D(C1);
        int i = djc.t0;
        if (D) {
            return rjc.r(li7.s1(k5.a(i).a).X1(Long.valueOf(C1)));
        }
        return li7.s1(k5.a(i).a).M0(Long.valueOf(-C1)).title;
    }

    public ef5 getPrimaryView() {
        return this.c;
    }

    public final void h(boolean z, boolean z2) {
        if (this.b != z) {
            this.b = z;
            this.R = true;
            j(z2);
        }
    }

    public final void i(float f, float f2, float f3, float f4, float f5, boolean z) {
        if (this.e0 == f && this.f0 == f2 && this.g0 == f3 && this.h0 == f4 && this.i0 == f5) {
            return;
        }
        this.j0 = z;
        this.e0 = f;
        this.f0 = f2;
        this.g0 = f3;
        this.h0 = f4;
        this.i0 = f5;
        this.a.invalidate();
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        if (!this.Q) {
            this.a.invalidate();
        }
        ef5 ef5Var = this.c;
        if (ef5Var != null) {
            ef5Var.invalidate();
            xe5 xe5Var = this.H;
            if (xe5Var.I4 == this.c) {
                xe5Var.b.invalidate();
            }
        }
        cf5 cf5Var = this.d;
        if (cf5Var != null) {
            cf5Var.invalidate();
            if (this.d.getParent() != null) {
                ((View) this.d.getParent()).invalidate();
            }
        }
        if (getParent() != null) {
            ((View) getParent()).invalidate();
        }
    }

    public final void j(boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yf5.j(boolean):void");
    }

    public final void k(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yf5.k(boolean):void");
    }

    public final void l(int i) {
        int measuredWidth = this.y.getMeasuredWidth() - am.M(6.0f);
        if ((this.F0 != i && i > 0) || (this.G0 != measuredWidth && measuredWidth > 0)) {
            if (i != 0) {
                this.F0 = i;
            }
            if (measuredWidth != 0) {
                this.G0 = measuredWidth;
            }
            this.M.h(measuredWidth - i, 0);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.l0.I();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.l0.K();
    }

    @Override
    public final void onMeasure(int r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yf5.onMeasure(int, int):void");
    }

    public void setAmplitude(double r2) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yf5.setAmplitude(double):void");
    }

    public void setPrimaryView(ef5 ef5Var) {
        if (this.c != ef5Var) {
            this.c = ef5Var;
            this.R = true;
            j(true);
        }
    }

    public void setSecondaryView(cf5 cf5Var) {
        if (this.d != cf5Var) {
            this.d = cf5Var;
            this.R = true;
            j(true);
        }
    }

    public void setTabletGridView(ef5 ef5Var) {
        if (this.e != ef5Var) {
            this.e = ef5Var;
            j(true);
        }
    }

    @Override
    public void setVisibility(int i) {
        super.setVisibility(i);
    }
}
