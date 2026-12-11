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
public final class r extends nw5 {
    public static final int N0 = 0;
    public float A0;
    public float B0;
    public int C0;
    public int D0;
    public final fw5 E;
    public boolean E0;
    public final ew5 F;
    public boolean F0;
    public final LinearLayout G;
    public float G0;
    public final wn4 H;
    public int H0;
    public final wn4 I;
    public long I0;
    public final ImageView J;
    public boolean J0;
    public final yn4 K;
    public boolean K0;
    public final int[] L;
    public final cw5 L0;
    public final Matrix M;
    public final dd3 M0;
    public final float[] N;
    public final Paint O;
    public final int P;
    public ww9 Q;
    public uw9 R;
    public vw9 S;
    public ow9 T;
    public qsb U;
    public wmc V;
    public hw5 W;
    public boolean a0;
    public boolean b0;
    public AnimatorSet c0;
    public ValueAnimator d0;
    public ValueAnimator e0;
    public final jw5 f;
    public final z99 f0;
    public z99 g0;
    public final int h;
    public z99 h0;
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
    public final gw5 w;
    public Bitmap w0;
    public final yv9 x;
    public long x0;
    public final FrameLayout y;
    public float y0;
    public float z0;

    public r(Context context, jw5 jw5Var, ewb ewbVar, boolean z) {
        super(context);
        float f;
        this.h = djc.t0;
        this.L = new int[2];
        this.M = new Matrix();
        this.N = new float[9];
        this.O = new Paint(3);
        this.C0 = -1;
        this.D0 = -1;
        this.G0 = Float.NaN;
        this.L0 = new cw5(this, (byte) 0);
        this.M0 = new dd3(this, (byte) 15);
        this.f = jw5Var;
        this.n = jw5Var.getClassGuid();
        this.r = jw5Var.z();
        this.s = jw5Var.getFragmentView();
        setWillNotDraw(false);
        yn4 yn4Var = new yn4(context, null, this, null);
        this.K = yn4Var;
        yn4Var.o = 0.5f;
        yn4Var.n = yn4.f(0.5f);
        yn4Var.g();
        addView(yn4Var.b, b1f.e(-1, -1, 119));
        gw5 gw5Var = new gw5(this, context);
        this.w = gw5Var;
        yv9 yv9Var = new yv9(context);
        this.x = yv9Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.y = frameLayout;
        fw5 fw5Var = new fw5((byte) 0, context, this);
        fw5Var.setOpaque(true);
        fw5Var.setClickable(true);
        fw5Var.setCameraDistance(am.M(8000.0f));
        fw5Var.setOutlineProvider(new rj((byte) 6));
        fw5Var.setClipToOutline(true);
        this.E = fw5Var;
        frameLayout.addView(fw5Var, b1f.e(-1, -1, 119));
        Paint paint = new Paint(1);
        paint.setColor(671088640);
        ew5 ew5Var = new ew5(this, context, paint);
        this.F = ew5Var;
        ew5Var.setOutlineProvider(new rj((byte) 5));
        ew5Var.setClipToOutline(true);
        frameLayout.addView(ew5Var, b1f.e(-1, -1, 119));
        yv9Var.addView(frameLayout, b1f.d(-1, -1.0f, 119, 14.0f, 14.0f, 14.0f, 14.0f));
        gw5Var.addView(yv9Var, b1f.e(-1, -1, 119));
        int i = am.v;
        addView(gw5Var, new FrameLayout.LayoutParams(i, i, 17));
        addView(yn4Var.c, b1f.e(-1, -1, 119));
        LinearLayout linearLayout = new LinearLayout(context);
        this.G = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setPadding(am.M(6.0f), am.M(6.0f), am.M(6.0f), am.M(6.0f));
        addView(linearLayout, b1f.d(-2, 56.0f, 83, 1.0f, 0.0f, 0.0f, 0.0f));
        ?? imageView = new ImageView(context);
        this.H = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setContentDescription(jh6.M0(2131754747, null));
        linearLayout.addView((View) imageView, b1f.o(44, 44));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final r b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                vw9 vw9Var;
                ow9 ow9Var;
                vw9 vw9Var2;
                int i2;
                byte b = r2;
                boolean z2 = true;
                r rVar = this.b;
                switch (b) {
                    case 0:
                        ww9 ww9Var = rVar.Q;
                        if (ww9Var != null && (vw9Var = rVar.S) != null && (ow9Var = rVar.T) != null && vw9Var.a == 3 && !vw9Var.f && !rVar.q0) {
                            pw9 pw9Var = ow9Var.a;
                            pw9 pw9Var2 = pw9.a;
                            if (pw9Var == pw9Var2) {
                                pw9Var2 = pw9.b;
                            }
                            ww9Var.getClass();
                            ww9.v();
                            int i3 = ww9Var.b0;
                            if (i3 != 7 && i3 != 8 && i3 != 9 && i3 != 10) {
                                if (ww9Var.s != pw9Var2) {
                                    ww9Var.m.b("camera facing requested: " + ww9Var.s + " -> " + pw9Var2 + ", state=" + gp9.A(ww9Var.b0));
                                    ww9Var.s = pw9Var2;
                                    int i4 = ww9Var.b0;
                                    if (i4 == 3 || i4 == 2) {
                                        ww9Var.e();
                                        cv9 cv9Var = ww9Var.l;
                                        cv9Var.E = pw9Var2;
                                        Handler handler = cv9Var.n;
                                        if (cv9Var.U && handler != null) {
                                            handler.post(new yi9(cv9Var, pw9Var2, (byte) 25));
                                        } else {
                                            z2 = false;
                                        }
                                        ww9Var.z = z2;
                                    }
                                    ww9Var.n();
                                    ww9Var.o();
                                }
                                rVar.f0.I(0);
                                rVar.f0.start();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        ww9 ww9Var2 = rVar.Q;
                        if (ww9Var2 != null && (vw9Var2 = rVar.S) != null && rVar.T != null) {
                            boolean z3 = !vw9Var2.g;
                            cv9 cv9Var2 = ww9Var2.l;
                            ww9.v();
                            if (ww9Var2.b0 == 3 && !ww9Var2.z && (i2 = ww9Var2.c0) != 1) {
                                ww9Var2.x = z3;
                                if (i2 == 3) {
                                    ww9Var2.w(z3);
                                    cv9Var2.T(false);
                                } else {
                                    ww9Var2.w(false);
                                    cv9Var2.T(z3);
                                }
                                ww9Var2.o();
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
        linearLayout.addView((View) imageView2, b1f.o(44, 44));
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final r b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                vw9 vw9Var;
                ow9 ow9Var;
                vw9 vw9Var2;
                int i2;
                byte b = r2;
                boolean z2 = true;
                r rVar = this.b;
                switch (b) {
                    case 0:
                        ww9 ww9Var = rVar.Q;
                        if (ww9Var != null && (vw9Var = rVar.S) != null && (ow9Var = rVar.T) != null && vw9Var.a == 3 && !vw9Var.f && !rVar.q0) {
                            pw9 pw9Var = ow9Var.a;
                            pw9 pw9Var2 = pw9.a;
                            if (pw9Var == pw9Var2) {
                                pw9Var2 = pw9.b;
                            }
                            ww9Var.getClass();
                            ww9.v();
                            int i3 = ww9Var.b0;
                            if (i3 != 7 && i3 != 8 && i3 != 9 && i3 != 10) {
                                if (ww9Var.s != pw9Var2) {
                                    ww9Var.m.b("camera facing requested: " + ww9Var.s + " -> " + pw9Var2 + ", state=" + gp9.A(ww9Var.b0));
                                    ww9Var.s = pw9Var2;
                                    int i4 = ww9Var.b0;
                                    if (i4 == 3 || i4 == 2) {
                                        ww9Var.e();
                                        cv9 cv9Var = ww9Var.l;
                                        cv9Var.E = pw9Var2;
                                        Handler handler = cv9Var.n;
                                        if (cv9Var.U && handler != null) {
                                            handler.post(new yi9(cv9Var, pw9Var2, (byte) 25));
                                        } else {
                                            z2 = false;
                                        }
                                        ww9Var.z = z2;
                                    }
                                    ww9Var.n();
                                    ww9Var.o();
                                }
                                rVar.f0.I(0);
                                rVar.f0.start();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        ww9 ww9Var2 = rVar.Q;
                        if (ww9Var2 != null && (vw9Var2 = rVar.S) != null && rVar.T != null) {
                            boolean z3 = !vw9Var2.g;
                            cv9 cv9Var2 = ww9Var2.l;
                            ww9.v();
                            if (ww9Var2.b0 == 3 && !ww9Var2.z && (i2 = ww9Var2.c0) != 1) {
                                ww9Var2.x = z3;
                                if (i2 == 3) {
                                    ww9Var2.w(z3);
                                    cv9Var2.T(false);
                                } else {
                                    ww9Var2.w(false);
                                    cv9Var2.T(z3);
                                }
                                ww9Var2.o();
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
        int M = am.M(f);
        this.P = M;
        z99 z99Var = new z99(2131624185, M, M);
        this.f0 = z99Var;
        z99Var.setCallback(imageView);
        z99Var.I(z99Var.e[0] - 1);
        imageView.setImageDrawable(z99Var);
        A();
        if (!z) {
            yn4Var.a(imageView);
            yn4Var.a(imageView2);
        } else if (ewbVar != null && !ewbVar.b()) {
            imageView.setInvert(0.6f);
            imageView2.setInvert(0.6f);
        }
        ImageView imageView3 = new ImageView(context);
        this.J = imageView3;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(2131232830);
        imageView3.setAlpha(0.0f);
        addView(imageView3, b1f.e(48, 48, 17));
        fw5Var.setOnTouchListener(new c7(this, (byte) 6));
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
        vw9 vw9Var;
        ww9 ww9Var = this.Q;
        if (ww9Var != null && (vw9Var = this.S) != null) {
            if (vw9Var.a == 3) {
                return ww9Var.j();
            }
            return vw9Var.b;
        }
        return 0L;
    }

    public void setRecordingUiFrameClockActive(boolean z) {
        ws1 ws1Var;
        if (z != this.J0) {
            this.J0 = z;
            this.I0 = 0L;
            cw5 cw5Var = this.L0;
            if (z) {
                hj2.d().a(30, cw5Var);
            } else {
                hj2.d().g(cw5Var);
            }
            if (this.d != z) {
                this.d = z;
                lw5 lw5Var = this.c;
                if (lw5Var != null && (ws1Var = ((hw1) ((no6) lw5Var).a).a0) != null) {
                    ws1Var.setRoundVideoUiFrameClockActive(z);
                }
            }
        }
    }

    public void setScreenFlashEnabled(boolean z) {
        Activity parentActivity = this.f.getParentActivity();
        if (parentActivity == null) {
            parentActivity = am.X(getContext());
        }
        if (parentActivity == null) {
            return;
        }
        WindowManager.LayoutParams attributes = parentActivity.getWindow().getAttributes();
        float f = this.G0;
        yn4 yn4Var = this.K;
        if (z) {
            if (Float.isNaN(f)) {
                this.G0 = attributes.screenBrightness;
            }
            attributes.screenBrightness = 1.0f;
            yn4Var.c(null);
        } else {
            if (!Float.isNaN(f)) {
                attributes.screenBrightness = this.G0;
                this.G0 = Float.NaN;
            }
            yn4Var.d();
        }
        parentActivity.getWindow().setAttributes(attributes);
    }

    public final void A() {
        vw9 vw9Var = this.S;
        int i = this.P;
        wn4 wn4Var = this.I;
        if (vw9Var != null && vw9Var.g) {
            if (this.h0 == null) {
                z99 z99Var = new z99(2131624183, i, i);
                this.h0 = z99Var;
                z99Var.setCallback(wn4Var);
            }
            wn4Var.setImageDrawable(this.h0);
            return;
        }
        if (this.g0 == null) {
            z99 z99Var2 = new z99(2131624184, i, i);
            this.g0 = z99Var2;
            z99Var2.setCallback(wn4Var);
        }
        wn4Var.setImageDrawable(this.g0);
    }

    public final void B() {
        ws1 ws1Var;
        vw9 vw9Var = this.S;
        if (vw9Var != null) {
            long j = vw9Var.d;
            if (vw9Var.a == 3) {
                long min = Math.min(j, (SystemClock.elapsedRealtime() + vw9Var.b) - vw9Var.c);
                this.x0 = min;
                this.x.setProgress(((float) min) / ((float) j));
                lw5 lw5Var = this.c;
                if (lw5Var != null && (ws1Var = ((hw1) ((no6) lw5Var).a).a0) != null && ws1Var.Y1) {
                    ws1Var.X1 = min;
                    l02 l02Var = ws1Var.Z0;
                    if (l02Var != null && l02Var.r) {
                        l02Var.h = min;
                        l02Var.invalidate();
                    }
                    g02 g02Var = ws1Var.a2;
                    if (g02Var != null && g02Var.f) {
                        if (!g02Var.e) {
                            long j2 = g02Var.h;
                            if (j2 >= 0) {
                                if (!g02Var.c) {
                                    g02Var.a = g02.a(Math.max(0L, min - j2));
                                }
                                g02Var.invalidate();
                            }
                        }
                        g02Var.h = min;
                        g02Var.a = 1.0f;
                        g02Var.invalidate();
                    }
                    ChatActivityEnterView.SlideTextView slideTextView = ws1Var.Z1;
                    if (slideTextView != null && slideTextView.H && slideTextView.n != 1.0f) {
                        slideTextView.invalidate();
                    }
                }
            }
        }
    }

    public final void d() {
        vw9 vw9Var;
        wmc wmcVar;
        if (this.Q != null && (vw9Var = this.S) != null && (wmcVar = this.V) != null) {
            long j = vw9Var.b;
            long max = Math.max(0L, wmcVar.a);
            long j2 = this.V.b;
            if (j2 >= 0) {
                j = Math.min(j, j2);
            }
            ww9 ww9Var = this.Q;
            ww9Var.getClass();
            ww9.v();
            if (ww9Var.b0 == 5) {
                long max2 = Math.max(0L, Math.min(ww9Var.J, max));
                long max3 = Math.max(max2, Math.min(ww9Var.J, j));
                if (max3 - max2 >= Math.min(800L, ww9Var.J)) {
                    ww9Var.L = max2;
                    ww9Var.M = max3;
                    a94 a94Var = ww9Var.X;
                    if (a94Var != null) {
                        a94Var.k1(max2);
                    }
                    ww9Var.d.getClass();
                    ww9Var.o();
                }
            }
        }
    }

    public final Bitmap e(Bitmap bitmap) {
        fw5 fw5Var = this.E;
        if (fw5Var.getWidth() > 0 && fw5Var.getHeight() > 0) {
            Matrix matrix = this.M;
            fw5Var.getTransform(matrix);
            if (!matrix.isIdentity()) {
                float[] fArr = this.N;
                matrix.getValues(fArr);
                float width = bitmap.getWidth() / fw5Var.getWidth();
                float height = bitmap.getHeight() / fw5Var.getHeight();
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
        ww9 ww9Var;
        int i;
        if (!p() && (ww9Var = this.Q) != null && ww9Var.a()) {
            this.W = null;
            if (z) {
                i = 0;
            } else {
                i = 6;
            }
            s(i);
            qsb qsbVar = this.U;
            if (qsbVar != null) {
                qsbVar.d(true);
            }
            this.U = null;
            MediaController.y().X(false);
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
    public kw5 getCameraContainer() {
        return this.w;
    }

    @Override
    public RectF getCameraRect() {
        fw5 fw5Var = this.E;
        int[] iArr = this.L;
        fw5Var.getLocationOnScreen(iArr);
        int i = iArr[0];
        return new RectF(i, iArr[1], fw5Var.getWidth() + i, fw5Var.getHeight() + iArr[1]);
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
        vw9 vw9Var;
        if (this.Q != null && (vw9Var = this.S) != null && vw9Var.a == 5) {
            d();
            if (i == 0) {
                this.Q.r();
            } else if (i == 1) {
                this.Q.p();
            } else if (i == 2) {
                ww9 ww9Var = this.Q;
                long j = f * ((float) this.S.b);
                ww9Var.getClass();
                ww9.v();
                if (ww9Var.b0 == 5 && ww9Var.X != null) {
                    long j2 = ww9Var.L;
                    ww9Var.X.k1(Math.max(j2, Math.min(Math.max(j2, ww9Var.M - 1), j)));
                    ww9Var.d.getClass();
                }
            }
        }
    }

    public final wmc i(File file, long j, psb psbVar) {
        long j2;
        byte b;
        short s;
        rw9 rw9Var;
        wmc wmcVar = new wmc();
        wmcVar.a = -1L;
        wmcVar.b = -1L;
        wmcVar.r = j;
        if (psbVar == null) {
            j2 = file.length();
        } else {
            j2 = psbVar.a;
        }
        wmcVar.q = Math.max(1L, j2);
        wmcVar.s = true;
        ww9 ww9Var = this.Q;
        if (ww9Var != null && (rw9Var = ww9Var.v) != null) {
            b = rw9Var.a;
        } else {
            b = 30;
        }
        wmcVar.n = b;
        uw9 uw9Var = this.R;
        if (uw9Var == null) {
            s = 480;
        } else {
            s = uw9Var.a;
        }
        wmcVar.h = s;
        wmcVar.k = s;
        wmcVar.i = s;
        wmcVar.l = s;
        wmcVar.o = file.getAbsolutePath();
        if (psbVar != null) {
            wmcVar.w = psbVar.b;
            wmcVar.x = psbVar.c;
            wmcVar.y = psbVar.d;
            wmcVar.z = psbVar.e;
        }
        return wmcVar;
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
            ww9 ww9Var = this.Q;
            if (ww9Var != null) {
                ww9Var.s();
                this.Q = null;
            }
        }
        qsb qsbVar = this.U;
        if (qsbVar != null && !this.b0) {
            qsbVar.d(!this.m0);
            this.U = null;
        }
        setScreenFlashEnabled(false);
        MediaController.y().X(false);
        x();
    }

    public final void k() {
        vw9 vw9Var;
        boolean z;
        int i;
        if (this.W != null && !this.a0 && this.Q != null && (vw9Var = this.S) != null) {
            int i2 = vw9Var.a;
            if (i2 == 5) {
                d();
            } else if (i2 != 3) {
                return;
            }
            ww9 ww9Var = this.Q;
            boolean z2 = this.l0;
            boolean z3 = !z2;
            ww9Var.getClass();
            ww9.v();
            int i3 = ww9Var.b0;
            boolean z4 = false;
            if (i3 == 3 || i3 == 5) {
                ww9Var.m.b("finish requested: state=" + gp9.A(ww9Var.b0) + ", includeAudio=" + z3 + ", durationMs=" + ww9Var.j() + ", trim=" + ww9Var.L + ".." + ww9Var.M);
                ww9Var.C = z3;
                if (ww9Var.b0 == 3) {
                    ww9Var.J = ww9Var.j();
                    ww9Var.B = true;
                    ww9Var.e();
                    ww9Var.i.removeCallbacks(ww9Var.Y);
                    ww9Var.x(7);
                    boolean Y = ww9Var.l.Y();
                    ww9Var.F = Y;
                    if (!Y) {
                        ww9Var.h(new IllegalStateException("Unable to stop the camera segment"));
                    }
                } else {
                    ww9Var.t();
                    ww9Var.x(7);
                    if (!ww9Var.l() && !z2) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (ww9Var.l()) {
                        i = 1;
                    } else {
                        i = 2;
                    }
                    ww9Var.j.execute(new hw9(ww9Var, ww9Var.V, z, ww9Var.W, z3, i, ww9Var.U));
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
            this.d0.addUpdateListener(new bw5(this, (byte) 1));
            this.d0.start();
        }
    }

    public final void m() {
        j();
        gw5 gw5Var = this.w;
        gw5Var.setTranslationX(0.0f);
        this.z0 = 0.0f;
        gw5Var.setTranslationY(0.0f + this.y0);
        gw5Var.setImageReceiver(null);
        MediaController.y().a0();
    }

    public final void n(boolean z) {
        if (!this.p0) {
            return;
        }
        this.p0 = false;
        ew5 ew5Var = this.F;
        ew5Var.animate().cancel();
        if (z) {
            ew5Var.animate().alpha(0.0f).setDuration(120L).setInterpolator(new DecelerateInterpolator()).start();
        } else {
            ew5Var.setAlpha(0.0f);
        }
    }

    public final void o() {
        if (!this.o0) {
            return;
        }
        this.o0 = false;
        ew5 ew5Var = this.F;
        ew5Var.invalidate();
        ew5Var.animate().cancel();
        ew5Var.animate().alpha(0.0f).setDuration(120L).setInterpolator(new DecelerateInterpolator()).start();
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
            i3 = am.v;
        } else {
            i3 = am.u;
        }
        if (this.H0 != i3) {
            this.H0 = i3;
            gw5 gw5Var = this.w;
            gw5Var.getLayoutParams().width = am.M(28.0f) + i3;
            gw5Var.getLayoutParams().height = am.M(28.0f) + i3;
            ((FrameLayout.LayoutParams) this.J.getLayoutParams()).topMargin = (i3 / 2) - am.M(24.0f);
        }
        super.onMeasure(i, i2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
        yn4 yn4Var = this.K;
        yn4Var.b.measure(makeMeasureSpec, makeMeasureSpec2);
        yn4Var.c.measure(makeMeasureSpec, makeMeasureSpec2);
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
        ww9 ww9Var;
        vw9 vw9Var;
        super.onWindowVisibilityChanged(i);
        if (i != 0 && (ww9Var = this.Q) != null && (vw9Var = this.S) != null) {
            if (vw9Var.a == 3) {
                r();
            } else if (vw9Var.e) {
                ww9Var.p();
            }
        }
    }

    public final boolean p() {
        ww9 ww9Var;
        if (this.W != null && this.a0 && (ww9Var = this.Q) != null) {
            ww9.v();
            int i = ww9Var.b0;
            new vw9(i, ww9Var.J, ww9Var.K, ww9Var.r, ww9Var.A, ww9Var.z, ww9Var.x);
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
            lf4.b("RoundVideo camera flip completed: elapsedMs=" + getCameraFlipElapsedMs());
            z();
        }
    }

    public final void r() {
        vw9 vw9Var;
        if (this.Q != null && (vw9Var = this.S) != null && vw9Var.a == 3) {
            s(2);
            this.Q.q();
        }
    }

    public final void s(int i) {
        if (this.k0 && i == 2) {
            return;
        }
        this.k0 = true;
        ru7.f(this.h).k(ru7.p2, Integer.valueOf(this.n), Integer.valueOf(i));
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
        gw5 gw5Var = this.w;
        gw5Var.setAlpha(0.0f);
        gw5Var.setScaleX(0.1f);
        gw5Var.setScaleY(0.1f);
        gw5Var.setTranslationX(0.0f);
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
            lf4.g(e, true);
        }
    }

    public final void t(boolean z) {
        Bitmap bitmap;
        fw5 fw5Var = this.E;
        if (fw5Var.isAvailable() && (bitmap = fw5Var.getBitmap(180, 180)) != null) {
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
                    ru7.f(this.h).k(ru7.u2, Integer.valueOf(this.n), Boolean.TRUE, Integer.valueOf((int) currentDurationMs));
                    f(false);
                    return;
                }
                if (this.S.a == 3) {
                    s(5);
                }
                this.j0 = false;
                this.W = new hw5(i2, i3, j, j2, z);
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
        ew5 ew5Var = this.F;
        if (!this.o0) {
            if (this.w0 == null) {
                try {
                    this.w0 = BitmapFactory.decodeFile(new File(org.telegram.messenger.a.h(), "icthumb.jpg").getAbsolutePath());
                } catch (Throwable unused) {
                }
            }
            Bitmap bitmap = this.w0;
            if (bitmap != null) {
                ew5Var.setImageBitmap(bitmap);
            } else {
                ew5Var.setImageResource(2131231498);
            }
            this.o0 = true;
            ew5Var.animate().cancel();
            ew5Var.setAlpha(1.0f);
            ew5Var.invalidate();
        }
        this.U = new qsb(this.h, this.r);
        this.R = (uw9) qqd.b.a();
        nw9 nw9Var = new nw9(getContext(), this.E);
        nw9Var.c = new File(org.telegram.messenger.a.h(), "cache");
        nw9Var.d = (pw9) qqd.g.a();
        nw9Var.e = this.R;
        nw9Var.h = qqd.e.a();
        nw9Var.f = (qw9) qqd.c.a();
        nw9Var.g = (rw9) qqd.d.a();
        nw9Var.i = qqd.f.a();
        nw9Var.j = this.r;
        dd3 dd3Var = this.M0;
        nw9Var.k = dd3Var;
        qsb qsbVar = this.U;
        nw9Var.l = qsbVar;
        nw9Var.m = new c35(this, (byte) 14);
        if (nw9Var.d != null) {
            if (nw9Var.e != null) {
                if (nw9Var.h > 0) {
                    if (nw9Var.f != null) {
                        if (nw9Var.g != null) {
                            if (dd3Var != null) {
                                if (qsbVar != null) {
                                    this.Q = new ww9(nw9Var);
                                    MediaController.y().X(true);
                                    ww9 ww9Var = this.Q;
                                    ww9Var.getClass();
                                    ww9.v();
                                    if (ww9Var.b0 == 1) {
                                        try {
                                            ww9Var.m.b("start requested");
                                            ww9Var.c(true);
                                            ww9Var.x(2);
                                            ww9Var.l.X(ww9Var.V, 0L, ww9Var.s);
                                        } catch (Exception e) {
                                            ww9Var.h(e);
                                        }
                                    }
                                    w(true);
                                    return;
                                }
                                xpb.d("Output listener is required");
                                return;
                            }
                            xpb.d("Session listener is required");
                            return;
                        }
                        xpb.d("Frame rate is required");
                        return;
                    }
                    xpb.d("Camera resolution is required");
                    return;
                }
                xpb.d("Video bitrate is required");
                return;
            }
            xpb.d("Output resolution is required");
            return;
        }
        xpb.d("Initial camera is required");
    }

    public final void w(boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        iw5 iw5Var = this.a;
        if (iw5Var != null) {
            ((pm1) iw5Var).b.Ed.a(z, true);
        }
        AnimatorSet animatorSet = this.c0;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.c0.cancel();
        }
        MediaController.y().o0(z);
        gw5 gw5Var = this.w;
        if (z && !this.n0) {
            gw5Var.setTranslationX(0.0f);
            float measuredHeight = getMeasuredHeight() * 0.5f;
            this.z0 = measuredHeight;
            gw5Var.setTranslationY(measuredHeight + this.y0);
        }
        this.n0 = z;
        View view = this.s;
        if (view != null) {
            view.invalidate();
        }
        if (!z && Math.max(getCurrentDurationMs(), this.x0) > 300) {
            f = am.M(24.0f) - (getMeasuredWidth() * 0.5f);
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
        ofFloat.addUpdateListener(new bw5(this, (byte) 0));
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
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(gw5Var, property, f5);
        float f8 = 0.1f;
        if (z) {
            f6 = 1.0f;
        } else {
            f6 = 0.1f;
        }
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(gw5Var, View.SCALE_X, f6);
        if (z) {
            f8 = 1.0f;
        }
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(gw5Var, View.SCALE_Y, f8);
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(gw5Var, View.TRANSLATION_X, f);
        if (this.l0 && z) {
            f7 = 1.0f;
        } else {
            f7 = 0.0f;
        }
        animatorSet2.playTogether(ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ObjectAnimator.ofFloat(this.J, property, f7), ofFloat);
        this.c0.setDuration(180L);
        this.c0.setInterpolator(new DecelerateInterpolator());
        if (!z) {
            this.c0.addListener(new ax4(this, (byte) 11));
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
        ru7.e().k(ru7.m1, 512);
    }

    public final void y() {
        vw9 vw9Var;
        ww9 ww9Var = this.Q;
        if (ww9Var != null && (vw9Var = this.S) != null) {
            int i = vw9Var.a;
            if (i == 3) {
                r();
            } else if (i == 5) {
                ww9.v();
                if (ww9Var.b0 == 5 && ww9Var.M - ww9Var.L < ww9Var.r) {
                    ww9Var.R++;
                    ww9Var.E = false;
                    ww9Var.m.b("resume requested: trim=" + ww9Var.L + ".." + ww9Var.M + ", sourceDurationMs=" + ww9Var.J);
                    ww9Var.t();
                    ww9Var.x(6);
                    ww9Var.j.execute(new ig7(ww9Var, ww9Var.l(), ww9Var.V, ww9Var.U, ww9Var.W, (byte) 18));
                    this.V = null;
                    this.j0 = true;
                    this.k0 = false;
                }
            }
        }
    }

    public final void z() {
        boolean z;
        ow9 ow9Var;
        vw9 vw9Var = this.S;
        boolean z2 = false;
        if (vw9Var != null && vw9Var.a == 3 && !vw9Var.f && !this.q0) {
            z = true;
        } else {
            z = false;
        }
        this.H.setEnabled(z);
        if (z && (ow9Var = this.T) != null && ow9Var.b != 1) {
            z2 = true;
        }
        this.I.setEnabled(z2);
        A();
    }
}
