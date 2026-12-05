package org.telegram.ui.Components;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Property;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.io.File;
import java.io.FileOutputStream;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.r;
public final class r extends gv5 {
    public static final int N0 = 0;
    public float A0;
    public float B0;
    public int C0;
    public int D0;
    public final yu5 E;
    public boolean E0;
    public final xu5 F;
    public boolean F0;
    public final LinearLayout G;
    public float G0;
    public final rn4 H;
    public int H0;
    public final rn4 I;
    public long I0;
    public final ImageView J;
    public boolean J0;
    public final tn4 K;
    public boolean K0;
    public final int[] L;
    public final vu5 L0;
    public final Matrix M;
    public final yi4 M0;
    public final float[] N;
    public final Paint O;
    public final int P;
    public yv9 Q;
    public wv9 R;
    public xv9 S;
    public qv9 T;
    public srb U;
    public emc V;
    public av5 W;
    public boolean a0;
    public boolean b0;
    public AnimatorSet c0;
    public ValueAnimator d0;
    public ValueAnimator e0;
    public final cv5 f;
    public final u89 f0;
    public u89 g0;
    public final int h;
    public u89 h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public final int n;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public boolean q0;
    public final boolean r;
    public boolean r0;
    public final View s;
    public boolean s0;
    public boolean t0;
    public long u0;
    public int v0;
    public final zu5 w;
    public Bitmap w0;
    public final bv9 x;
    public long x0;
    public final FrameLayout y;
    public float y0;
    public float z0;

    public r(Context context, cv5 cv5Var, hvb hvbVar, boolean z) {
        super(context);
        float f;
        this.h = nic.t0;
        this.L = new int[2];
        this.M = new Matrix();
        this.N = new float[9];
        this.O = new Paint(3);
        this.C0 = -1;
        this.D0 = -1;
        this.G0 = Float.NaN;
        this.L0 = new vu5(this, (byte) 0);
        this.M0 = new yi4(this, (byte) 11);
        this.f = cv5Var;
        this.n = cv5Var.getClassGuid();
        this.r = cv5Var.y();
        this.s = cv5Var.getFragmentView();
        setWillNotDraw(false);
        tn4 tn4Var = new tn4(context, null, this, null);
        this.K = tn4Var;
        tn4Var.o = 0.5f;
        tn4Var.n = tn4.f(0.5f);
        tn4Var.g();
        addView(tn4Var.b, j0f.e(-1, -1, 119));
        zu5 zu5Var = new zu5(this, context);
        this.w = zu5Var;
        bv9 bv9Var = new bv9(context);
        this.x = bv9Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.y = frameLayout;
        yu5 yu5Var = new yu5((byte) 0, context, this);
        yu5Var.setOpaque(true);
        yu5Var.setClickable(true);
        yu5Var.setCameraDistance(pl.M(8000.0f));
        yu5Var.setOutlineProvider(new gj((byte) 6));
        yu5Var.setClipToOutline(true);
        this.E = yu5Var;
        frameLayout.addView(yu5Var, j0f.e(-1, -1, 119));
        Paint paint = new Paint(1);
        paint.setColor(671088640);
        xu5 xu5Var = new xu5(this, context, paint);
        this.F = xu5Var;
        xu5Var.setOutlineProvider(new gj((byte) 5));
        xu5Var.setClipToOutline(true);
        frameLayout.addView(xu5Var, j0f.e(-1, -1, 119));
        bv9Var.addView(frameLayout, j0f.d(-1, -1.0f, 119, 14.0f, 14.0f, 14.0f, 14.0f));
        zu5Var.addView(bv9Var, j0f.e(-1, -1, 119));
        int i = pl.v;
        addView(zu5Var, new FrameLayout.LayoutParams(i, i, 17));
        addView(tn4Var.c, j0f.e(-1, -1, 119));
        LinearLayout linearLayout = new LinearLayout(context);
        this.G = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setPadding(pl.M(6.0f), pl.M(6.0f), pl.M(6.0f), pl.M(6.0f));
        addView(linearLayout, j0f.d(-2, 56.0f, 83, 1.0f, 0.0f, 0.0f, 0.0f));
        ?? imageView = new ImageView(context);
        this.H = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setContentDescription(ag6.M0(2131754747, null));
        linearLayout.addView((View) imageView, j0f.o(44, 44));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final r b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                xv9 xv9Var;
                qv9 qv9Var;
                xv9 xv9Var2;
                int i2;
                byte b = r2;
                boolean z2 = true;
                r rVar = this.b;
                switch (b) {
                    case 0:
                        yv9 yv9Var = rVar.Q;
                        if (yv9Var != null && (xv9Var = rVar.S) != null && (qv9Var = rVar.T) != null && xv9Var.a == 3 && !xv9Var.f && !rVar.q0) {
                            rv9 rv9Var = qv9Var.a;
                            rv9 rv9Var2 = rv9.a;
                            if (rv9Var == rv9Var2) {
                                rv9Var2 = rv9.b;
                            }
                            yv9Var.getClass();
                            yv9.v();
                            int i3 = yv9Var.b0;
                            if (i3 != 7 && i3 != 8 && i3 != 9 && i3 != 10) {
                                if (yv9Var.s != rv9Var2) {
                                    yv9Var.m.b("camera facing requested: " + yv9Var.s + " -> " + rv9Var2 + ", state=" + io9.A(yv9Var.b0));
                                    yv9Var.s = rv9Var2;
                                    int i4 = yv9Var.b0;
                                    if (i4 == 3 || i4 == 2) {
                                        yv9Var.e();
                                        fu9 fu9Var = yv9Var.l;
                                        fu9Var.E = rv9Var2;
                                        Handler handler = fu9Var.n;
                                        if (fu9Var.U && handler != null) {
                                            handler.post(new hi9(fu9Var, rv9Var2, (byte) 17));
                                        } else {
                                            z2 = false;
                                        }
                                        yv9Var.z = z2;
                                    }
                                    yv9Var.n();
                                    yv9Var.o();
                                }
                                rVar.f0.I(0);
                                rVar.f0.start();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        yv9 yv9Var2 = rVar.Q;
                        if (yv9Var2 != null && (xv9Var2 = rVar.S) != null && rVar.T != null) {
                            boolean z3 = !xv9Var2.g;
                            fu9 fu9Var2 = yv9Var2.l;
                            yv9.v();
                            if (yv9Var2.b0 == 3 && !yv9Var2.z && (i2 = yv9Var2.c0) != 1) {
                                yv9Var2.x = z3;
                                if (i2 == 3) {
                                    yv9Var2.w(z3);
                                    fu9Var2.T(false);
                                } else {
                                    yv9Var2.w(false);
                                    fu9Var2.T(z3);
                                }
                                yv9Var2.o();
                                rVar.A();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        ?? imageView2 = new ImageView(context);
        this.I = imageView2;
        imageView2.setScaleType(scaleType);
        linearLayout.addView((View) imageView2, j0f.o(44, 44));
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final r b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                xv9 xv9Var;
                qv9 qv9Var;
                xv9 xv9Var2;
                int i2;
                byte b = r2;
                boolean z2 = true;
                r rVar = this.b;
                switch (b) {
                    case 0:
                        yv9 yv9Var = rVar.Q;
                        if (yv9Var != null && (xv9Var = rVar.S) != null && (qv9Var = rVar.T) != null && xv9Var.a == 3 && !xv9Var.f && !rVar.q0) {
                            rv9 rv9Var = qv9Var.a;
                            rv9 rv9Var2 = rv9.a;
                            if (rv9Var == rv9Var2) {
                                rv9Var2 = rv9.b;
                            }
                            yv9Var.getClass();
                            yv9.v();
                            int i3 = yv9Var.b0;
                            if (i3 != 7 && i3 != 8 && i3 != 9 && i3 != 10) {
                                if (yv9Var.s != rv9Var2) {
                                    yv9Var.m.b("camera facing requested: " + yv9Var.s + " -> " + rv9Var2 + ", state=" + io9.A(yv9Var.b0));
                                    yv9Var.s = rv9Var2;
                                    int i4 = yv9Var.b0;
                                    if (i4 == 3 || i4 == 2) {
                                        yv9Var.e();
                                        fu9 fu9Var = yv9Var.l;
                                        fu9Var.E = rv9Var2;
                                        Handler handler = fu9Var.n;
                                        if (fu9Var.U && handler != null) {
                                            handler.post(new hi9(fu9Var, rv9Var2, (byte) 17));
                                        } else {
                                            z2 = false;
                                        }
                                        yv9Var.z = z2;
                                    }
                                    yv9Var.n();
                                    yv9Var.o();
                                }
                                rVar.f0.I(0);
                                rVar.f0.start();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        yv9 yv9Var2 = rVar.Q;
                        if (yv9Var2 != null && (xv9Var2 = rVar.S) != null && rVar.T != null) {
                            boolean z3 = !xv9Var2.g;
                            fu9 fu9Var2 = yv9Var2.l;
                            yv9.v();
                            if (yv9Var2.b0 == 3 && !yv9Var2.z && (i2 = yv9Var2.c0) != 1) {
                                yv9Var2.x = z3;
                                if (i2 == 3) {
                                    yv9Var2.w(z3);
                                    fu9Var2.T(false);
                                } else {
                                    yv9Var2.w(false);
                                    fu9Var2.T(z3);
                                }
                                yv9Var2.o();
                                rVar.A();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        if (z) {
            f = 24.0f;
        } else {
            f = 28.0f;
        }
        int M = pl.M(f);
        this.P = M;
        u89 u89Var = new u89(2131624184, M, M);
        this.f0 = u89Var;
        u89Var.setCallback(imageView);
        u89Var.I(u89Var.e[0] - 1);
        imageView.setImageDrawable(u89Var);
        A();
        if (!z) {
            tn4Var.a(imageView);
            tn4Var.a(imageView2);
        } else if (hvbVar != null && !hvbVar.b()) {
            imageView.setInvert(0.6f);
            imageView2.setInvert(0.6f);
        }
        ImageView imageView3 = new ImageView(context);
        this.J = imageView3;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(2131232827);
        imageView3.setAlpha(0.0f);
        addView(imageView3, j0f.e(48, 48, 17));
        yu5Var.setOnTouchListener(new b7(this, (byte) 6));
        super.setVisibility(4);
    }

    public static long b(r rVar) {
        return rVar.getCameraFlipElapsedMs();
    }

    public long getCameraFlipElapsedMs() {
        if (this.u0 == 0) {
            return 0L;
        }
        return Math.max(0L, SystemClock.elapsedRealtime() - this.u0);
    }

    private long getCurrentDurationMs() {
        xv9 xv9Var;
        yv9 yv9Var = this.Q;
        if (yv9Var != null && (xv9Var = this.S) != null) {
            if (xv9Var.a == 3) {
                return yv9Var.j();
            }
            return xv9Var.b;
        }
        return 0L;
    }

    public void setRecordingUiFrameClockActive(boolean z) {
        ns1 ns1Var;
        if (z != this.J0) {
            this.J0 = z;
            this.I0 = 0L;
            vu5 vu5Var = this.L0;
            if (z) {
                yi2.d().a(30, vu5Var);
            } else {
                yi2.d().g(vu5Var);
            }
            if (this.d != z) {
                this.d = z;
                ev5 ev5Var = this.c;
                if (ev5Var != null && (ns1Var = ((bw1) ((ng9) ev5Var).b).a0) != null) {
                    ns1Var.setRoundVideoUiFrameClockActive(z);
                }
            }
        }
    }

    public void setScreenFlashEnabled(boolean z) {
        Activity parentActivity = this.f.getParentActivity();
        if (parentActivity == null) {
            parentActivity = pl.X(getContext());
        }
        if (parentActivity == null) {
            return;
        }
        WindowManager.LayoutParams attributes = parentActivity.getWindow().getAttributes();
        float f = this.G0;
        tn4 tn4Var = this.K;
        if (z) {
            if (Float.isNaN(f)) {
                this.G0 = attributes.screenBrightness;
            }
            attributes.screenBrightness = 1.0f;
            tn4Var.c(null);
        } else {
            if (!Float.isNaN(f)) {
                attributes.screenBrightness = this.G0;
                this.G0 = Float.NaN;
            }
            tn4Var.d();
        }
        parentActivity.getWindow().setAttributes(attributes);
    }

    public final void A() {
        xv9 xv9Var = this.S;
        int i = this.P;
        rn4 rn4Var = this.I;
        if (xv9Var != null && xv9Var.g) {
            if (this.h0 == null) {
                u89 u89Var = new u89(2131624182, i, i);
                this.h0 = u89Var;
                u89Var.setCallback(rn4Var);
            }
            rn4Var.setImageDrawable(this.h0);
            return;
        }
        if (this.g0 == null) {
            u89 u89Var2 = new u89(2131624183, i, i);
            this.g0 = u89Var2;
            u89Var2.setCallback(rn4Var);
        }
        rn4Var.setImageDrawable(this.g0);
    }

    public final void B() {
        ns1 ns1Var;
        xv9 xv9Var = this.S;
        if (xv9Var != null) {
            long j = xv9Var.d;
            if (xv9Var.a == 3) {
                long min = Math.min(j, (SystemClock.elapsedRealtime() + xv9Var.b) - xv9Var.c);
                this.x0 = min;
                this.x.setProgress(((float) min) / ((float) j));
                ev5 ev5Var = this.c;
                if (ev5Var != null && (ns1Var = ((bw1) ((ng9) ev5Var).b).a0) != null && ns1Var.Y1) {
                    ns1Var.X1 = min;
                    f02 f02Var = ns1Var.Z0;
                    if (f02Var != null && f02Var.r) {
                        f02Var.h = min;
                        f02Var.invalidate();
                    }
                    b02 b02Var = ns1Var.a2;
                    if (b02Var != null && b02Var.f) {
                        if (!b02Var.e) {
                            long j2 = b02Var.h;
                            if (j2 >= 0) {
                                if (!b02Var.c) {
                                    b02Var.a = b02.a(Math.max(0L, min - j2));
                                }
                                b02Var.invalidate();
                            }
                        }
                        b02Var.h = min;
                        b02Var.a = 1.0f;
                        b02Var.invalidate();
                    }
                    ChatActivityEnterView.SlideTextView slideTextView = ns1Var.Z1;
                    if (slideTextView != null && slideTextView.H && slideTextView.n != 1.0f) {
                        slideTextView.invalidate();
                    }
                }
            }
        }
    }

    public final void d() {
        xv9 xv9Var;
        emc emcVar;
        if (this.Q != null && (xv9Var = this.S) != null && (emcVar = this.V) != null) {
            long j = xv9Var.b;
            long max = Math.max(0L, emcVar.a);
            long j2 = this.V.b;
            if (j2 >= 0) {
                j = Math.min(j, j2);
            }
            yv9 yv9Var = this.Q;
            yv9Var.getClass();
            yv9.v();
            if (yv9Var.b0 == 5) {
                long max2 = Math.max(0L, Math.min(yv9Var.J, max));
                long max3 = Math.max(max2, Math.min(yv9Var.J, j));
                if (max3 - max2 >= Math.min(800L, yv9Var.J)) {
                    yv9Var.L = max2;
                    yv9Var.M = max3;
                    t84 t84Var = yv9Var.X;
                    if (t84Var != null) {
                        t84Var.k1(max2);
                    }
                    yv9Var.d.getClass();
                    yv9Var.o();
                }
            }
        }
    }

    public final Bitmap e(Bitmap bitmap) {
        yu5 yu5Var = this.E;
        if (yu5Var.getWidth() > 0 && yu5Var.getHeight() > 0) {
            Matrix matrix = this.M;
            yu5Var.getTransform(matrix);
            if (!matrix.isIdentity()) {
                float[] fArr = this.N;
                matrix.getValues(fArr);
                float width = bitmap.getWidth() / yu5Var.getWidth();
                float height = bitmap.getHeight() / yu5Var.getHeight();
                fArr[1] = (width / height) * fArr[1];
                fArr[2] = fArr[2] * width;
                fArr[3] = (height / width) * fArr[3];
                fArr[5] = fArr[5] * height;
                fArr[6] = fArr[6] / width;
                fArr[7] = fArr[7] / height;
                matrix.setValues(fArr);
                Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
                new Canvas(createBitmap).drawBitmap(bitmap, matrix, this.O);
                bitmap.recycle();
                return createBitmap;
            }
        }
        return bitmap;
    }

    public final void f(boolean z) {
        yv9 yv9Var;
        int i;
        if (!p() && (yv9Var = this.Q) != null && yv9Var.a()) {
            this.W = null;
            if (z) {
                i = 0;
            } else {
                i = 6;
            }
            s(i);
            srb srbVar = this.U;
            if (srbVar != null) {
                srbVar.d(true);
            }
            this.U = null;
            MediaController.z().b0(false);
            w(false);
        }
    }

    public final void g() {
        if (!this.q0 && this.e0 == null) {
            return;
        }
        this.v0++;
        ValueAnimator valueAnimator = this.e0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.e0.cancel();
            this.e0 = null;
        }
        FrameLayout frameLayout = this.y;
        frameLayout.animate().cancel();
        frameLayout.animate().setListener(null);
        frameLayout.setRotationY(0.0f);
        this.q0 = false;
        this.r0 = false;
        this.s0 = false;
        this.t0 = false;
        n(false);
    }

    @Override
    public View getButtonsLayout() {
        return this.G;
    }

    @Override
    public dv5 getCameraContainer() {
        return this.w;
    }

    @Override
    public RectF getCameraRect() {
        yu5 yu5Var = this.E;
        int[] iArr = this.L;
        yu5Var.getLocationOnScreen(iArr);
        int i = iArr[0];
        return new RectF(i, iArr[1], yu5Var.getWidth() + i, yu5Var.getHeight() + iArr[1]);
    }

    @Override
    public View getMuteImageView() {
        return this.J;
    }

    @Override
    public Paint getPaint() {
        return this.x.getPaint();
    }

    @Override
    public TextureView getTextureView() {
        return this.E;
    }

    public final void h(float f, int i) {
        xv9 xv9Var;
        if (this.Q != null && (xv9Var = this.S) != null && xv9Var.a == 5) {
            d();
            if (i == 0) {
                this.Q.r();
            } else if (i == 1) {
                this.Q.p();
            } else if (i == 2) {
                yv9 yv9Var = this.Q;
                long j = f * ((float) this.S.b);
                yv9Var.getClass();
                yv9.v();
                if (yv9Var.b0 == 5 && yv9Var.X != null) {
                    long j2 = yv9Var.L;
                    yv9Var.X.k1(Math.max(j2, Math.min(Math.max(j2, yv9Var.M - 1), j)));
                    yv9Var.d.getClass();
                }
            }
        }
    }

    public final emc i(File file, long j, rrb rrbVar) {
        long j2;
        byte b;
        short s;
        tv9 tv9Var;
        emc emcVar = new emc();
        emcVar.a = -1L;
        emcVar.b = -1L;
        emcVar.r = j;
        if (rrbVar == null) {
            j2 = file.length();
        } else {
            j2 = rrbVar.a;
        }
        emcVar.q = Math.max(1L, j2);
        emcVar.s = true;
        yv9 yv9Var = this.Q;
        if (yv9Var != null && (tv9Var = yv9Var.v) != null) {
            b = tv9Var.a;
        } else {
            b = 30;
        }
        emcVar.n = b;
        wv9 wv9Var = this.R;
        if (wv9Var == null) {
            s = 480;
        } else {
            s = wv9Var.a;
        }
        emcVar.h = s;
        emcVar.k = s;
        emcVar.i = s;
        emcVar.l = s;
        emcVar.o = file.getAbsolutePath();
        if (rrbVar != null) {
            emcVar.w = rrbVar.b;
            emcVar.x = rrbVar.c;
            emcVar.y = rrbVar.d;
            emcVar.z = rrbVar.e;
        }
        return emcVar;
    }

    public final void j() {
        setRecordingUiFrameClockActive(false);
        g();
        ValueAnimator valueAnimator = this.d0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (this.Q != null && p()) {
            this.b0 = true;
            this.Q.s();
        } else {
            yv9 yv9Var = this.Q;
            if (yv9Var != null) {
                yv9Var.s();
                this.Q = null;
            }
        }
        srb srbVar = this.U;
        if (srbVar != null && !this.b0) {
            srbVar.d(!this.m0);
            this.U = null;
        }
        setScreenFlashEnabled(false);
        MediaController.z().b0(false);
        x();
    }

    public final void k() {
        xv9 xv9Var;
        boolean z;
        int i;
        if (this.W != null && !this.a0 && this.Q != null && (xv9Var = this.S) != null) {
            int i2 = xv9Var.a;
            if (i2 == 5) {
                d();
            } else if (i2 != 3) {
                return;
            }
            yv9 yv9Var = this.Q;
            boolean z2 = this.l0;
            boolean z3 = !z2;
            yv9Var.getClass();
            yv9.v();
            int i3 = yv9Var.b0;
            boolean z4 = false;
            if (i3 == 3 || i3 == 5) {
                yv9Var.m.b("finish requested: state=" + io9.A(yv9Var.b0) + ", includeAudio=" + z3 + ", durationMs=" + yv9Var.j() + ", trim=" + yv9Var.L + ".." + yv9Var.M);
                yv9Var.C = z3;
                if (yv9Var.b0 == 3) {
                    yv9Var.J = yv9Var.j();
                    yv9Var.B = true;
                    yv9Var.e();
                    yv9Var.i.removeCallbacks(yv9Var.Y);
                    yv9Var.x(7);
                    boolean Y = yv9Var.l.Y();
                    yv9Var.F = Y;
                    if (!Y) {
                        yv9Var.h(new IllegalStateException("Unable to stop the camera segment"));
                    }
                } else {
                    yv9Var.t();
                    yv9Var.x(7);
                    if (!yv9Var.l() && !z2) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (yv9Var.l()) {
                        i = 1;
                    } else {
                        i = 2;
                    }
                    yv9Var.j.execute(new kv9(yv9Var, yv9Var.V, z, yv9Var.W, z3, i, yv9Var.U));
                }
                z4 = true;
            }
            this.a0 = z4;
        }
    }

    public final void l() {
        if (this.E0) {
            this.E0 = false;
            this.C0 = -1;
            this.D0 = -1;
            if (this.Q == null) {
                return;
            }
            ValueAnimator valueAnimator = this.d0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.B0, 0.0f);
            this.d0 = ofFloat;
            ofFloat.setDuration(350L);
            this.d0.addUpdateListener(new uu5(this, (byte) 1));
            this.d0.start();
        }
    }

    public final void m() {
        j();
        zu5 zu5Var = this.w;
        zu5Var.setTranslationX(0.0f);
        this.z0 = 0.0f;
        zu5Var.setTranslationY(0.0f + this.y0);
        zu5Var.setImageReceiver(null);
        MediaController.z().e0();
    }

    public final void n(boolean z) {
        if (!this.p0) {
            return;
        }
        this.p0 = false;
        xu5 xu5Var = this.F;
        xu5Var.animate().cancel();
        if (z) {
            xu5Var.animate().alpha(0.0f).setDuration(120L).setInterpolator(new DecelerateInterpolator()).start();
        } else {
            xu5Var.setAlpha(0.0f);
        }
    }

    public final void o() {
        if (!this.o0) {
            return;
        }
        this.o0 = false;
        xu5 xu5Var = this.F;
        xu5Var.invalidate();
        xu5Var.animate().cancel();
        xu5Var.animate().alpha(0.0f).setDuration(120L).setInterpolator(new DecelerateInterpolator()).start();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setScreenFlashEnabled(false);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        if (View.MeasureSpec.getSize(i2) - getPaddingBottom() > View.MeasureSpec.getSize(i) * 1.3f) {
            i3 = pl.v;
        } else {
            i3 = pl.u;
        }
        if (this.H0 != i3) {
            this.H0 = i3;
            zu5 zu5Var = this.w;
            zu5Var.getLayoutParams().width = pl.M(28.0f) + i3;
            zu5Var.getLayoutParams().height = pl.M(28.0f) + i3;
            ((FrameLayout.LayoutParams) this.J.getLayoutParams()).topMargin = (i3 / 2) - pl.M(24.0f);
        }
        super.onMeasure(i, i2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
        tn4 tn4Var = this.K;
        tn4Var.b.measure(makeMeasureSpec, makeMeasureSpec2);
        tn4Var.c.measure(makeMeasureSpec, makeMeasureSpec2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() > getMeasuredHeight() - getPaddingBottom()) {
            return false;
        }
        return true;
    }

    @Override
    public final void onWindowVisibilityChanged(int i) {
        yv9 yv9Var;
        xv9 xv9Var;
        super.onWindowVisibilityChanged(i);
        if (i != 0 && (yv9Var = this.Q) != null && (xv9Var = this.S) != null) {
            if (xv9Var.a == 3) {
                r();
            } else if (xv9Var.e) {
                yv9Var.p();
            }
        }
    }

    public final boolean p() {
        yv9 yv9Var;
        if (this.W != null && this.a0 && (yv9Var = this.Q) != null) {
            yv9.v();
            int i = yv9Var.b0;
            new xv9(i, yv9Var.J, yv9Var.K, yv9Var.r, yv9Var.A, yv9Var.z, yv9Var.x);
            if (i == 7) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void q() {
        if (this.q0 && this.t0 && this.r0 && this.s0) {
            this.q0 = false;
            ef4.b("RoundVideo camera flip completed: elapsedMs=" + getCameraFlipElapsedMs());
            z();
        }
    }

    public final void r() {
        xv9 xv9Var;
        if (this.Q != null && (xv9Var = this.S) != null && xv9Var.a == 3) {
            s(2);
            this.Q.q();
        }
    }

    public final void s(int i) {
        if (this.k0 && i == 2) {
            return;
        }
        this.k0 = true;
        rt7.f(this.h).k(rt7.p2, Integer.valueOf(this.n), Integer.valueOf(i));
    }

    @Override
    public void setInternalPadding(int i) {
        setPadding(0, 0, 0, i);
    }

    @Override
    public void setIsMessageTransition(boolean z) {
        this.w.getClass();
    }

    @Override
    public void setVisibility(int i) {
        super.setVisibility(i);
        this.G.setAlpha(0.0f);
        zu5 zu5Var = this.w;
        zu5Var.setAlpha(0.0f);
        zu5Var.setScaleX(0.1f);
        zu5Var.setScaleY(0.1f);
        zu5Var.setTranslationX(0.0f);
        ImageView imageView = this.J;
        imageView.setAlpha(0.0f);
        imageView.setScaleX(1.0f);
        imageView.setScaleY(1.0f);
        this.x.getPaint().setAlpha(0);
        try {
            Activity activity = (Activity) getContext();
            if (i == 0) {
                activity.getWindow().addFlags(128);
            } else {
                activity.getWindow().clearFlags(128);
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    public final void t(boolean z) {
        Bitmap bitmap;
        yu5 yu5Var = this.E;
        if (yu5Var.isAvailable() && (bitmap = yu5Var.getBitmap(180, 180)) != null) {
            try {
                if (bitmap.getWidth() != 0 && bitmap.getHeight() != 0 && bitmap.getPixel(bitmap.getWidth() / 2, bitmap.getHeight() / 2) != 0) {
                    bitmap = e(bitmap);
                    Utilities.stackBlurBitmap(bitmap, 15);
                    Bitmap bitmap2 = this.w0;
                    this.w0 = bitmap;
                    if (bitmap2 != null && bitmap2 != bitmap && !bitmap2.isRecycled()) {
                        bitmap2.recycle();
                    }
                    if (z) {
                        try {
                            FileOutputStream fileOutputStream = new FileOutputStream(new File(org.telegram.messenger.a.h(), "icthumb.jpg"));
                            bitmap.compress(Bitmap.CompressFormat.JPEG, 87, fileOutputStream);
                            fileOutputStream.close();
                        } catch (Throwable unused) {
                        }
                    }
                    if (bitmap != this.w0) {
                        bitmap.recycle();
                    }
                }
            } finally {
                if (bitmap != this.w0) {
                    bitmap.recycle();
                }
            }
        }
    }

    public final void u(int i, int i2, int i3, long j, long j2, boolean z) {
        if (this.Q != null && this.S != null) {
            if (i == 3) {
                r();
            } else if ((i == 1 || i == 4) && this.W == null) {
                long currentDurationMs = getCurrentDurationMs();
                if (currentDurationMs < 800) {
                    rt7.f(this.h).k(rt7.u2, Integer.valueOf(this.n), Boolean.TRUE, Integer.valueOf((int) currentDurationMs));
                    f(false);
                    return;
                }
                if (this.S.a == 3) {
                    s(5);
                }
                this.j0 = false;
                this.W = new av5(i2, i3, j, j2, z);
                k();
            }
        }
    }

    public final void v() {
        if (this.Q != null) {
            return;
        }
        setVisibility(0);
        this.x.getPaint().setAlpha(255);
        this.m0 = false;
        this.l0 = false;
        this.W = null;
        this.a0 = false;
        this.i0 = false;
        this.k0 = false;
        this.x0 = 0L;
        this.x.setProgress(0.0f);
        xu5 xu5Var = this.F;
        if (!this.o0) {
            if (this.w0 == null) {
                try {
                    this.w0 = BitmapFactory.decodeFile(new File(org.telegram.messenger.a.h(), "icthumb.jpg").getAbsolutePath());
                } catch (Throwable unused) {
                }
            }
            Bitmap bitmap = this.w0;
            if (bitmap != null) {
                xu5Var.setImageBitmap(bitmap);
            } else {
                xu5Var.setImageResource(2131231498);
            }
            this.o0 = true;
            xu5Var.animate().cancel();
            xu5Var.setAlpha(1.0f);
            xu5Var.invalidate();
        }
        this.U = new srb(this.h, this.r);
        this.R = (wv9) aqd.d.a();
        pv9 pv9Var = new pv9(getContext(), this.E);
        pv9Var.c = new File(org.telegram.messenger.a.h(), "cache");
        pv9Var.d = (rv9) aqd.i.a();
        pv9Var.e = this.R;
        pv9Var.h = aqd.g.a();
        pv9Var.f = (sv9) aqd.e.a();
        pv9Var.g = (tv9) aqd.f.a();
        gn0 gn0Var = aqd.h;
        gn0Var.a();
        pv9Var.i = gn0Var.d;
        pv9Var.j = this.r;
        yi4 yi4Var = this.M0;
        pv9Var.k = yi4Var;
        srb srbVar = this.U;
        pv9Var.l = srbVar;
        pv9Var.m = new x35(this, (byte) 13);
        if (pv9Var.d != null) {
            if (pv9Var.e != null) {
                if (pv9Var.h > 0) {
                    if (pv9Var.f != null) {
                        if (pv9Var.g != null) {
                            if (yi4Var != null) {
                                if (srbVar != null) {
                                    this.Q = new yv9(pv9Var);
                                    MediaController.z().b0(true);
                                    yv9 yv9Var = this.Q;
                                    yv9Var.getClass();
                                    yv9.v();
                                    if (yv9Var.b0 == 1) {
                                        try {
                                            yv9Var.m.b("start requested");
                                            yv9Var.c(true);
                                            yv9Var.x(2);
                                            yv9Var.l.X(yv9Var.V, 0L, yv9Var.s);
                                        } catch (Exception e) {
                                            yv9Var.h(e);
                                        }
                                    }
                                    w(true);
                                    return;
                                }
                                xob.c("Output listener is required");
                                return;
                            }
                            xob.c("Session listener is required");
                            return;
                        }
                        xob.c("Frame rate is required");
                        return;
                    }
                    xob.c("Camera resolution is required");
                    return;
                }
                xob.c("Video bitrate is required");
                return;
            }
            xob.c("Output resolution is required");
            return;
        }
        xob.c("Initial camera is required");
    }

    public final void w(boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        bv5 bv5Var = this.a;
        if (bv5Var != null) {
            ((hm1) bv5Var).b.Ad.a(z, true);
        }
        AnimatorSet animatorSet = this.c0;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.c0.cancel();
        }
        MediaController.z().r0(z);
        zu5 zu5Var = this.w;
        if (z && !this.n0) {
            zu5Var.setTranslationX(0.0f);
            float measuredHeight = getMeasuredHeight() * 0.5f;
            this.z0 = measuredHeight;
            zu5Var.setTranslationY(measuredHeight + this.y0);
        }
        this.n0 = z;
        View view = this.s;
        if (view != null) {
            view.invalidate();
        }
        if (!z && Math.max(getCurrentDurationMs(), this.x0) > 300) {
            f = pl.M(24.0f) - (getMeasuredWidth() * 0.5f);
        } else {
            f = 0.0f;
        }
        if (z) {
            f3 = 0.0f;
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
            f3 = 1.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f3);
        ofFloat.addUpdateListener(new uu5(this, (byte) 0));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.c0 = animatorSet2;
        if (z) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        float[] fArr = {f4};
        LinearLayout linearLayout = this.G;
        Property property = View.ALPHA;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(linearLayout, property, fArr);
        if (z) {
            f5 = 1.0f;
        } else {
            f5 = 0.0f;
        }
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(zu5Var, property, f5);
        float f8 = 0.1f;
        if (z) {
            f6 = 1.0f;
        } else {
            f6 = 0.1f;
        }
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(zu5Var, View.SCALE_X, f6);
        if (z) {
            f8 = 1.0f;
        }
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(zu5Var, View.SCALE_Y, f8);
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(zu5Var, View.TRANSLATION_X, f);
        if (this.l0 && z) {
            f7 = 1.0f;
        } else {
            f7 = 0.0f;
        }
        animatorSet2.playTogether(ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ObjectAnimator.ofFloat(this.J, property, f7), ofFloat);
        this.c0.setDuration(180L);
        this.c0.setInterpolator(new DecelerateInterpolator());
        if (!z) {
            this.c0.addListener(new sw4(this, (byte) 9));
        } else {
            setTranslationX(0.0f);
        }
        this.c0.start();
    }

    public final void x() {
        if (!this.F0) {
            return;
        }
        this.F0 = false;
        rt7.e().k(rt7.m1, 512);
    }

    public final void y() {
        xv9 xv9Var;
        yv9 yv9Var = this.Q;
        if (yv9Var != null && (xv9Var = this.S) != null) {
            int i = xv9Var.a;
            if (i == 3) {
                r();
            } else if (i == 5) {
                yv9.v();
                if (yv9Var.b0 == 5 && yv9Var.M - yv9Var.L < yv9Var.r) {
                    yv9Var.R++;
                    yv9Var.E = false;
                    yv9Var.m.b("resume requested: trim=" + yv9Var.L + ".." + yv9Var.M + ", sourceDurationMs=" + yv9Var.J);
                    yv9Var.t();
                    yv9Var.x(6);
                    yv9Var.j.execute(new kf7(yv9Var, yv9Var.l(), yv9Var.V, yv9Var.U, yv9Var.W, (byte) 18));
                    this.V = null;
                    this.j0 = true;
                    this.k0 = false;
                }
            }
        }
    }

    public final void z() {
        boolean z;
        qv9 qv9Var;
        xv9 xv9Var = this.S;
        boolean z2 = false;
        if (xv9Var != null && xv9Var.a == 3 && !xv9Var.f && !this.q0) {
            z = true;
        } else {
            z = false;
        }
        this.H.setEnabled(z);
        if (z && (qv9Var = this.T) != null && qv9Var.b != 1) {
            z2 = true;
        }
        this.I.setEnabled(z2);
        A();
    }
}
