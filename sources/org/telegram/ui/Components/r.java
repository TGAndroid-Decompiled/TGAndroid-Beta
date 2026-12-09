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
public final class r extends pw5 {
    public static final int N0 = 0;
    public float A0;
    public float B0;
    public int C0;
    public int D0;
    public final hw5 E;
    public boolean E0;
    public final gw5 F;
    public boolean F0;
    public final LinearLayout G;
    public float G0;
    public final xn4 H;
    public int H0;
    public final xn4 I;
    public long I0;
    public final ImageView J;
    public boolean J0;
    public final zn4 K;
    public boolean K0;
    public final int[] L;
    public final ew5 L0;
    public final Matrix M;
    public final wr3 M0;
    public final float[] N;
    public final Paint O;
    public final int P;
    public fx9 Q;
    public dx9 R;
    public ex9 S;
    public xw9 T;
    public vsb U;
    public gnc V;
    public jw5 W;
    public boolean a0;
    public boolean b0;
    public AnimatorSet c0;
    public ValueAnimator d0;
    public ValueAnimator e0;
    public final lw5 f;
    public final ia9 f0;
    public ia9 g0;
    public final int h;
    public ia9 h0;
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
    public final iw5 w;
    public Bitmap w0;
    public final iw9 x;
    public long x0;
    public final FrameLayout y;
    public float y0;
    public float z0;

    public r(Context context, lw5 lw5Var, iwb iwbVar, boolean z) {
        super(context);
        float f;
        this.h = njc.t0;
        this.L = new int[2];
        this.M = new Matrix();
        this.N = new float[9];
        this.O = new Paint(3);
        this.C0 = -1;
        this.D0 = -1;
        this.G0 = Float.NaN;
        this.L0 = new ew5(this, (byte) 0);
        this.M0 = new wr3(this, (byte) 12);
        this.f = lw5Var;
        this.n = lw5Var.getClassGuid();
        this.r = lw5Var.z();
        this.s = lw5Var.getFragmentView();
        setWillNotDraw(false);
        zn4 zn4Var = new zn4(context, null, this, null);
        this.K = zn4Var;
        zn4Var.o = 0.5f;
        zn4Var.n = zn4.f(0.5f);
        zn4Var.g();
        addView(zn4Var.b, k1f.e(-1, -1, 119));
        iw5 iw5Var = new iw5(this, context);
        this.w = iw5Var;
        iw9 iw9Var = new iw9(context);
        this.x = iw9Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.y = frameLayout;
        hw5 hw5Var = new hw5((byte) 0, context, this);
        hw5Var.setOpaque(true);
        hw5Var.setClickable(true);
        hw5Var.setCameraDistance(bm.M(8000.0f));
        hw5Var.setOutlineProvider(new sj((byte) 6));
        hw5Var.setClipToOutline(true);
        this.E = hw5Var;
        frameLayout.addView(hw5Var, k1f.e(-1, -1, 119));
        Paint paint = new Paint(1);
        paint.setColor(671088640);
        gw5 gw5Var = new gw5(this, context, paint);
        this.F = gw5Var;
        gw5Var.setOutlineProvider(new sj((byte) 5));
        gw5Var.setClipToOutline(true);
        frameLayout.addView(gw5Var, k1f.e(-1, -1, 119));
        iw9Var.addView(frameLayout, k1f.d(-1, -1.0f, 119, 14.0f, 14.0f, 14.0f, 14.0f));
        iw5Var.addView(iw9Var, k1f.e(-1, -1, 119));
        int i = bm.v;
        addView(iw5Var, new FrameLayout.LayoutParams(i, i, 17));
        addView(zn4Var.c, k1f.e(-1, -1, 119));
        LinearLayout linearLayout = new LinearLayout(context);
        this.G = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setPadding(bm.M(6.0f), bm.M(6.0f), bm.M(6.0f), bm.M(6.0f));
        addView(linearLayout, k1f.d(-2, 56.0f, 83, 1.0f, 0.0f, 0.0f, 0.0f));
        ?? imageView = new ImageView(context);
        this.H = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setContentDescription(kh6.M0(2131754747, null));
        linearLayout.addView((View) imageView, k1f.o(44, 44));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final r b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                ex9 ex9Var;
                xw9 xw9Var;
                ex9 ex9Var2;
                int i2;
                byte b = r2;
                boolean z2 = true;
                r rVar = this.b;
                switch (b) {
                    case 0:
                        fx9 fx9Var = rVar.Q;
                        if (fx9Var != null && (ex9Var = rVar.S) != null && (xw9Var = rVar.T) != null && ex9Var.a == 3 && !ex9Var.f && !rVar.q0) {
                            yw9 yw9Var = xw9Var.a;
                            yw9 yw9Var2 = yw9.a;
                            if (yw9Var == yw9Var2) {
                                yw9Var2 = yw9.b;
                            }
                            fx9Var.getClass();
                            fx9.v();
                            int i3 = fx9Var.b0;
                            if (i3 != 7 && i3 != 8 && i3 != 9 && i3 != 10) {
                                if (fx9Var.s != yw9Var2) {
                                    fx9Var.m.b("camera facing requested: " + fx9Var.s + " -> " + yw9Var2 + ", state=" + op9.A(fx9Var.b0));
                                    fx9Var.s = yw9Var2;
                                    int i4 = fx9Var.b0;
                                    if (i4 == 3 || i4 == 2) {
                                        fx9Var.e();
                                        mv9 mv9Var = fx9Var.l;
                                        mv9Var.E = yw9Var2;
                                        Handler handler = mv9Var.n;
                                        if (mv9Var.U && handler != null) {
                                            handler.post(new hj9(mv9Var, yw9Var2, (byte) 25));
                                        } else {
                                            z2 = false;
                                        }
                                        fx9Var.z = z2;
                                    }
                                    fx9Var.n();
                                    fx9Var.o();
                                }
                                rVar.f0.I(0);
                                rVar.f0.start();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        fx9 fx9Var2 = rVar.Q;
                        if (fx9Var2 != null && (ex9Var2 = rVar.S) != null && rVar.T != null) {
                            boolean z3 = !ex9Var2.g;
                            mv9 mv9Var2 = fx9Var2.l;
                            fx9.v();
                            if (fx9Var2.b0 == 3 && !fx9Var2.z && (i2 = fx9Var2.c0) != 1) {
                                fx9Var2.x = z3;
                                if (i2 == 3) {
                                    fx9Var2.w(z3);
                                    mv9Var2.T(false);
                                } else {
                                    fx9Var2.w(false);
                                    mv9Var2.T(z3);
                                }
                                fx9Var2.o();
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
        linearLayout.addView((View) imageView2, k1f.o(44, 44));
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final r b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                ex9 ex9Var;
                xw9 xw9Var;
                ex9 ex9Var2;
                int i2;
                byte b = r2;
                boolean z2 = true;
                r rVar = this.b;
                switch (b) {
                    case 0:
                        fx9 fx9Var = rVar.Q;
                        if (fx9Var != null && (ex9Var = rVar.S) != null && (xw9Var = rVar.T) != null && ex9Var.a == 3 && !ex9Var.f && !rVar.q0) {
                            yw9 yw9Var = xw9Var.a;
                            yw9 yw9Var2 = yw9.a;
                            if (yw9Var == yw9Var2) {
                                yw9Var2 = yw9.b;
                            }
                            fx9Var.getClass();
                            fx9.v();
                            int i3 = fx9Var.b0;
                            if (i3 != 7 && i3 != 8 && i3 != 9 && i3 != 10) {
                                if (fx9Var.s != yw9Var2) {
                                    fx9Var.m.b("camera facing requested: " + fx9Var.s + " -> " + yw9Var2 + ", state=" + op9.A(fx9Var.b0));
                                    fx9Var.s = yw9Var2;
                                    int i4 = fx9Var.b0;
                                    if (i4 == 3 || i4 == 2) {
                                        fx9Var.e();
                                        mv9 mv9Var = fx9Var.l;
                                        mv9Var.E = yw9Var2;
                                        Handler handler = mv9Var.n;
                                        if (mv9Var.U && handler != null) {
                                            handler.post(new hj9(mv9Var, yw9Var2, (byte) 25));
                                        } else {
                                            z2 = false;
                                        }
                                        fx9Var.z = z2;
                                    }
                                    fx9Var.n();
                                    fx9Var.o();
                                }
                                rVar.f0.I(0);
                                rVar.f0.start();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        fx9 fx9Var2 = rVar.Q;
                        if (fx9Var2 != null && (ex9Var2 = rVar.S) != null && rVar.T != null) {
                            boolean z3 = !ex9Var2.g;
                            mv9 mv9Var2 = fx9Var2.l;
                            fx9.v();
                            if (fx9Var2.b0 == 3 && !fx9Var2.z && (i2 = fx9Var2.c0) != 1) {
                                fx9Var2.x = z3;
                                if (i2 == 3) {
                                    fx9Var2.w(z3);
                                    mv9Var2.T(false);
                                } else {
                                    fx9Var2.w(false);
                                    mv9Var2.T(z3);
                                }
                                fx9Var2.o();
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
        int M = bm.M(f);
        this.P = M;
        ia9 ia9Var = new ia9(2131624185, M, M);
        this.f0 = ia9Var;
        ia9Var.setCallback(imageView);
        ia9Var.I(ia9Var.e[0] - 1);
        imageView.setImageDrawable(ia9Var);
        A();
        if (!z) {
            zn4Var.a(imageView);
            zn4Var.a(imageView2);
        } else if (iwbVar != null && !iwbVar.b()) {
            imageView.setInvert(0.6f);
            imageView2.setInvert(0.6f);
        }
        ImageView imageView3 = new ImageView(context);
        this.J = imageView3;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(2131232830);
        imageView3.setAlpha(0.0f);
        addView(imageView3, k1f.e(48, 48, 17));
        hw5Var.setOnTouchListener(new c7(this, (byte) 6));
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
        ex9 ex9Var;
        fx9 fx9Var = this.Q;
        if (fx9Var != null && (ex9Var = this.S) != null) {
            if (ex9Var.a == 3) {
                return fx9Var.j();
            }
            return ex9Var.b;
        }
        return 0L;
    }

    public void setRecordingUiFrameClockActive(boolean z) {
        ys1 ys1Var;
        if (z != this.J0) {
            this.J0 = z;
            this.I0 = 0L;
            ew5 ew5Var = this.L0;
            if (z) {
                hj2.d().a(30, ew5Var);
            } else {
                hj2.d().g(ew5Var);
            }
            if (this.d != z) {
                this.d = z;
                nw5 nw5Var = this.c;
                if (nw5Var != null && (ys1Var = ((kw1) ((a55) nw5Var).b).a0) != null) {
                    ys1Var.setRoundVideoUiFrameClockActive(z);
                }
            }
        }
    }

    public void setScreenFlashEnabled(boolean z) {
        Activity parentActivity = this.f.getParentActivity();
        if (parentActivity == null) {
            parentActivity = bm.X(getContext());
        }
        if (parentActivity == null) {
            return;
        }
        WindowManager.LayoutParams attributes = parentActivity.getWindow().getAttributes();
        float f = this.G0;
        zn4 zn4Var = this.K;
        if (z) {
            if (Float.isNaN(f)) {
                this.G0 = attributes.screenBrightness;
            }
            attributes.screenBrightness = 1.0f;
            zn4Var.c(null);
        } else {
            if (!Float.isNaN(f)) {
                attributes.screenBrightness = this.G0;
                this.G0 = Float.NaN;
            }
            zn4Var.d();
        }
        parentActivity.getWindow().setAttributes(attributes);
    }

    public final void A() {
        ex9 ex9Var = this.S;
        int i = this.P;
        xn4 xn4Var = this.I;
        if (ex9Var != null && ex9Var.g) {
            if (this.h0 == null) {
                ia9 ia9Var = new ia9(2131624183, i, i);
                this.h0 = ia9Var;
                ia9Var.setCallback(xn4Var);
            }
            xn4Var.setImageDrawable(this.h0);
            return;
        }
        if (this.g0 == null) {
            ia9 ia9Var2 = new ia9(2131624184, i, i);
            this.g0 = ia9Var2;
            ia9Var2.setCallback(xn4Var);
        }
        xn4Var.setImageDrawable(this.g0);
    }

    public final void B() {
        ys1 ys1Var;
        ex9 ex9Var = this.S;
        if (ex9Var != null) {
            long j = ex9Var.d;
            if (ex9Var.a == 3) {
                long min = Math.min(j, (SystemClock.elapsedRealtime() + ex9Var.b) - ex9Var.c);
                this.x0 = min;
                this.x.setProgress(((float) min) / ((float) j));
                nw5 nw5Var = this.c;
                if (nw5Var != null && (ys1Var = ((kw1) ((a55) nw5Var).b).a0) != null && ys1Var.Y1) {
                    ys1Var.X1 = min;
                    o02 o02Var = ys1Var.Z0;
                    if (o02Var != null && o02Var.r) {
                        o02Var.h = min;
                        o02Var.invalidate();
                    }
                    k02 k02Var = ys1Var.a2;
                    if (k02Var != null && k02Var.f) {
                        if (!k02Var.e) {
                            long j2 = k02Var.h;
                            if (j2 >= 0) {
                                if (!k02Var.c) {
                                    k02Var.a = k02.a(Math.max(0L, min - j2));
                                }
                                k02Var.invalidate();
                            }
                        }
                        k02Var.h = min;
                        k02Var.a = 1.0f;
                        k02Var.invalidate();
                    }
                    ChatActivityEnterView.SlideTextView slideTextView = ys1Var.Z1;
                    if (slideTextView != null && slideTextView.H && slideTextView.n != 1.0f) {
                        slideTextView.invalidate();
                    }
                }
            }
        }
    }

    public final void d() {
        ex9 ex9Var;
        gnc gncVar;
        if (this.Q != null && (ex9Var = this.S) != null && (gncVar = this.V) != null) {
            long j = ex9Var.b;
            long max = Math.max(0L, gncVar.a);
            long j2 = this.V.b;
            if (j2 >= 0) {
                j = Math.min(j, j2);
            }
            fx9 fx9Var = this.Q;
            fx9Var.getClass();
            fx9.v();
            if (fx9Var.b0 == 5) {
                long max2 = Math.max(0L, Math.min(fx9Var.J, max));
                long max3 = Math.max(max2, Math.min(fx9Var.J, j));
                if (max3 - max2 >= Math.min(800L, fx9Var.J)) {
                    fx9Var.L = max2;
                    fx9Var.M = max3;
                    b94 b94Var = fx9Var.X;
                    if (b94Var != null) {
                        b94Var.k1(max2);
                    }
                    fx9Var.d.getClass();
                    fx9Var.o();
                }
            }
        }
    }

    public final Bitmap e(Bitmap bitmap) {
        hw5 hw5Var = this.E;
        if (hw5Var.getWidth() > 0 && hw5Var.getHeight() > 0) {
            Matrix matrix = this.M;
            hw5Var.getTransform(matrix);
            if (!matrix.isIdentity()) {
                float[] fArr = this.N;
                matrix.getValues(fArr);
                float width = bitmap.getWidth() / hw5Var.getWidth();
                float height = bitmap.getHeight() / hw5Var.getHeight();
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
        fx9 fx9Var;
        int i;
        if (!p() && (fx9Var = this.Q) != null && fx9Var.a()) {
            this.W = null;
            if (z) {
                i = 0;
            } else {
                i = 6;
            }
            s(i);
            vsb vsbVar = this.U;
            if (vsbVar != null) {
                vsbVar.d(true);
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
    public mw5 getCameraContainer() {
        return this.w;
    }

    @Override
    public RectF getCameraRect() {
        hw5 hw5Var = this.E;
        int[] iArr = this.L;
        hw5Var.getLocationOnScreen(iArr);
        int i = iArr[0];
        return new RectF(i, iArr[1], hw5Var.getWidth() + i, hw5Var.getHeight() + iArr[1]);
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
        ex9 ex9Var;
        if (this.Q != null && (ex9Var = this.S) != null && ex9Var.a == 5) {
            d();
            if (i == 0) {
                this.Q.r();
            } else if (i == 1) {
                this.Q.p();
            } else if (i == 2) {
                fx9 fx9Var = this.Q;
                long j = f * ((float) this.S.b);
                fx9Var.getClass();
                fx9.v();
                if (fx9Var.b0 == 5 && fx9Var.X != null) {
                    long j2 = fx9Var.L;
                    fx9Var.X.k1(Math.max(j2, Math.min(Math.max(j2, fx9Var.M - 1), j)));
                    fx9Var.d.getClass();
                }
            }
        }
    }

    public final gnc i(File file, long j, usb usbVar) {
        long j2;
        byte b;
        short s;
        ax9 ax9Var;
        gnc gncVar = new gnc();
        gncVar.a = -1L;
        gncVar.b = -1L;
        gncVar.r = j;
        if (usbVar == null) {
            j2 = file.length();
        } else {
            j2 = usbVar.a;
        }
        gncVar.q = Math.max(1L, j2);
        gncVar.s = true;
        fx9 fx9Var = this.Q;
        if (fx9Var != null && (ax9Var = fx9Var.v) != null) {
            b = ax9Var.a;
        } else {
            b = 30;
        }
        gncVar.n = b;
        dx9 dx9Var = this.R;
        if (dx9Var == null) {
            s = 480;
        } else {
            s = dx9Var.a;
        }
        gncVar.h = s;
        gncVar.k = s;
        gncVar.i = s;
        gncVar.l = s;
        gncVar.o = file.getAbsolutePath();
        if (usbVar != null) {
            gncVar.w = usbVar.b;
            gncVar.x = usbVar.c;
            gncVar.y = usbVar.d;
            gncVar.z = usbVar.e;
        }
        return gncVar;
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
            fx9 fx9Var = this.Q;
            if (fx9Var != null) {
                fx9Var.s();
                this.Q = null;
            }
        }
        vsb vsbVar = this.U;
        if (vsbVar != null && !this.b0) {
            vsbVar.d(!this.m0);
            this.U = null;
        }
        setScreenFlashEnabled(false);
        MediaController.z().b0(false);
        x();
    }

    public final void k() {
        ex9 ex9Var;
        boolean z;
        int i;
        if (this.W != null && !this.a0 && this.Q != null && (ex9Var = this.S) != null) {
            int i2 = ex9Var.a;
            if (i2 == 5) {
                d();
            } else if (i2 != 3) {
                return;
            }
            fx9 fx9Var = this.Q;
            boolean z2 = this.l0;
            boolean z3 = !z2;
            fx9Var.getClass();
            fx9.v();
            int i3 = fx9Var.b0;
            boolean z4 = false;
            if (i3 == 3 || i3 == 5) {
                fx9Var.m.b("finish requested: state=" + op9.A(fx9Var.b0) + ", includeAudio=" + z3 + ", durationMs=" + fx9Var.j() + ", trim=" + fx9Var.L + ".." + fx9Var.M);
                fx9Var.C = z3;
                if (fx9Var.b0 == 3) {
                    fx9Var.J = fx9Var.j();
                    fx9Var.B = true;
                    fx9Var.e();
                    fx9Var.i.removeCallbacks(fx9Var.Y);
                    fx9Var.x(7);
                    boolean Y = fx9Var.l.Y();
                    fx9Var.F = Y;
                    if (!Y) {
                        fx9Var.h(new IllegalStateException("Unable to stop the camera segment"));
                    }
                } else {
                    fx9Var.t();
                    fx9Var.x(7);
                    if (!fx9Var.l() && !z2) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (fx9Var.l()) {
                        i = 1;
                    } else {
                        i = 2;
                    }
                    fx9Var.j.execute(new rw9(fx9Var, fx9Var.V, z, fx9Var.W, z3, i, fx9Var.U));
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
            this.d0.addUpdateListener(new dw5(this, (byte) 1));
            this.d0.start();
        }
    }

    public final void m() {
        j();
        iw5 iw5Var = this.w;
        iw5Var.setTranslationX(0.0f);
        this.z0 = 0.0f;
        iw5Var.setTranslationY(0.0f + this.y0);
        iw5Var.setImageReceiver(null);
        MediaController.z().e0();
    }

    public final void n(boolean z) {
        if (!this.p0) {
            return;
        }
        this.p0 = false;
        gw5 gw5Var = this.F;
        gw5Var.animate().cancel();
        if (z) {
            gw5Var.animate().alpha(0.0f).setDuration(120L).setInterpolator(new DecelerateInterpolator()).start();
        } else {
            gw5Var.setAlpha(0.0f);
        }
    }

    public final void o() {
        if (!this.o0) {
            return;
        }
        this.o0 = false;
        gw5 gw5Var = this.F;
        gw5Var.invalidate();
        gw5Var.animate().cancel();
        gw5Var.animate().alpha(0.0f).setDuration(120L).setInterpolator(new DecelerateInterpolator()).start();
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
            i3 = bm.v;
        } else {
            i3 = bm.u;
        }
        if (this.H0 != i3) {
            this.H0 = i3;
            iw5 iw5Var = this.w;
            iw5Var.getLayoutParams().width = bm.M(28.0f) + i3;
            iw5Var.getLayoutParams().height = bm.M(28.0f) + i3;
            ((FrameLayout.LayoutParams) this.J.getLayoutParams()).topMargin = (i3 / 2) - bm.M(24.0f);
        }
        super.onMeasure(i, i2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
        zn4 zn4Var = this.K;
        zn4Var.b.measure(makeMeasureSpec, makeMeasureSpec2);
        zn4Var.c.measure(makeMeasureSpec, makeMeasureSpec2);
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
        fx9 fx9Var;
        ex9 ex9Var;
        super.onWindowVisibilityChanged(i);
        if (i != 0 && (fx9Var = this.Q) != null && (ex9Var = this.S) != null) {
            if (ex9Var.a == 3) {
                r();
            } else if (ex9Var.e) {
                fx9Var.p();
            }
        }
    }

    public final boolean p() {
        fx9 fx9Var;
        if (this.W != null && this.a0 && (fx9Var = this.Q) != null) {
            fx9.v();
            int i = fx9Var.b0;
            new ex9(i, fx9Var.J, fx9Var.K, fx9Var.r, fx9Var.A, fx9Var.z, fx9Var.x);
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
            mf4.b("RoundVideo camera flip completed: elapsedMs=" + getCameraFlipElapsedMs());
            z();
        }
    }

    public final void r() {
        ex9 ex9Var;
        if (this.Q != null && (ex9Var = this.S) != null && ex9Var.a == 3) {
            s(2);
            this.Q.q();
        }
    }

    public final void s(int i) {
        if (this.k0 && i == 2) {
            return;
        }
        this.k0 = true;
        dv7.f(this.h).k(dv7.p2, Integer.valueOf(this.n), Integer.valueOf(i));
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
        iw5 iw5Var = this.w;
        iw5Var.setAlpha(0.0f);
        iw5Var.setScaleX(0.1f);
        iw5Var.setScaleY(0.1f);
        iw5Var.setTranslationX(0.0f);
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
            mf4.g(e, true);
        }
    }

    public final void t(boolean z) {
        Bitmap bitmap;
        hw5 hw5Var = this.E;
        if (hw5Var.isAvailable() && (bitmap = hw5Var.getBitmap(180, 180)) != null) {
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
                    dv7.f(this.h).k(dv7.u2, Integer.valueOf(this.n), Boolean.TRUE, Integer.valueOf((int) currentDurationMs));
                    f(false);
                    return;
                }
                if (this.S.a == 3) {
                    s(5);
                }
                this.j0 = false;
                this.W = new jw5(i2, i3, j, j2, z);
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
        gw5 gw5Var = this.F;
        if (!this.o0) {
            if (this.w0 == null) {
                try {
                    this.w0 = BitmapFactory.decodeFile(new File(org.telegram.messenger.a.h(), "icthumb.jpg").getAbsolutePath());
                } catch (Throwable unused) {
                }
            }
            Bitmap bitmap = this.w0;
            if (bitmap != null) {
                gw5Var.setImageBitmap(bitmap);
            } else {
                gw5Var.setImageResource(2131231498);
            }
            this.o0 = true;
            gw5Var.animate().cancel();
            gw5Var.setAlpha(1.0f);
            gw5Var.invalidate();
        }
        this.U = new vsb(this.h, this.r);
        this.R = (dx9) xqd.c.a();
        ww9 ww9Var = new ww9(getContext(), this.E);
        ww9Var.c = new File(org.telegram.messenger.a.h(), "cache");
        ww9Var.d = (yw9) xqd.h.a();
        ww9Var.e = this.R;
        ww9Var.h = xqd.f.a();
        ww9Var.f = (zw9) xqd.d.a();
        ww9Var.g = (ax9) xqd.e.a();
        qn0 qn0Var = xqd.g;
        qn0Var.a();
        ww9Var.i = qn0Var.d;
        ww9Var.j = this.r;
        wr3 wr3Var = this.M0;
        ww9Var.k = wr3Var;
        vsb vsbVar = this.U;
        ww9Var.l = vsbVar;
        ww9Var.m = new c35(this, (byte) 14);
        if (ww9Var.d != null) {
            if (ww9Var.e != null) {
                if (ww9Var.h > 0) {
                    if (ww9Var.f != null) {
                        if (ww9Var.g != null) {
                            if (wr3Var != null) {
                                if (vsbVar != null) {
                                    this.Q = new fx9(ww9Var);
                                    MediaController.z().b0(true);
                                    fx9 fx9Var = this.Q;
                                    fx9Var.getClass();
                                    fx9.v();
                                    if (fx9Var.b0 == 1) {
                                        try {
                                            fx9Var.m.b("start requested");
                                            fx9Var.c(true);
                                            fx9Var.x(2);
                                            fx9Var.l.X(fx9Var.V, 0L, fx9Var.s);
                                        } catch (Exception e) {
                                            fx9Var.h(e);
                                        }
                                    }
                                    w(true);
                                    return;
                                }
                                bqb.d("Output listener is required");
                                return;
                            }
                            bqb.d("Session listener is required");
                            return;
                        }
                        bqb.d("Frame rate is required");
                        return;
                    }
                    bqb.d("Camera resolution is required");
                    return;
                }
                bqb.d("Video bitrate is required");
                return;
            }
            bqb.d("Output resolution is required");
            return;
        }
        bqb.d("Initial camera is required");
    }

    public final void w(boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        kw5 kw5Var = this.a;
        if (kw5Var != null) {
            ((sm1) kw5Var).b.Ad.a(z, true);
        }
        AnimatorSet animatorSet = this.c0;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.c0.cancel();
        }
        MediaController.z().r0(z);
        iw5 iw5Var = this.w;
        if (z && !this.n0) {
            iw5Var.setTranslationX(0.0f);
            float measuredHeight = getMeasuredHeight() * 0.5f;
            this.z0 = measuredHeight;
            iw5Var.setTranslationY(measuredHeight + this.y0);
        }
        this.n0 = z;
        View view = this.s;
        if (view != null) {
            view.invalidate();
        }
        if (!z && Math.max(getCurrentDurationMs(), this.x0) > 300) {
            f = bm.M(24.0f) - (getMeasuredWidth() * 0.5f);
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
        ofFloat.addUpdateListener(new dw5(this, (byte) 0));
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
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(iw5Var, property, f5);
        float f8 = 0.1f;
        if (z) {
            f6 = 1.0f;
        } else {
            f6 = 0.1f;
        }
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(iw5Var, View.SCALE_X, f6);
        if (z) {
            f8 = 1.0f;
        }
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(iw5Var, View.SCALE_Y, f8);
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(iw5Var, View.TRANSLATION_X, f);
        if (this.l0 && z) {
            f7 = 1.0f;
        } else {
            f7 = 0.0f;
        }
        animatorSet2.playTogether(ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ObjectAnimator.ofFloat(this.J, property, f7), ofFloat);
        this.c0.setDuration(180L);
        this.c0.setInterpolator(new DecelerateInterpolator());
        if (!z) {
            this.c0.addListener(new cx4(this, (byte) 11));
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
        dv7.e().k(dv7.m1, 512);
    }

    public final void y() {
        ex9 ex9Var;
        fx9 fx9Var = this.Q;
        if (fx9Var != null && (ex9Var = this.S) != null) {
            int i = ex9Var.a;
            if (i == 3) {
                r();
            } else if (i == 5) {
                fx9.v();
                if (fx9Var.b0 == 5 && fx9Var.M - fx9Var.L < fx9Var.r) {
                    fx9Var.R++;
                    fx9Var.E = false;
                    fx9Var.m.b("resume requested: trim=" + fx9Var.L + ".." + fx9Var.M + ", sourceDurationMs=" + fx9Var.J);
                    fx9Var.t();
                    fx9Var.x(6);
                    fx9Var.j.execute(new vg7(fx9Var, fx9Var.l(), fx9Var.V, fx9Var.U, fx9Var.W, (byte) 18));
                    this.V = null;
                    this.j0 = true;
                    this.k0 = false;
                }
            }
        }
    }

    public final void z() {
        boolean z;
        xw9 xw9Var;
        ex9 ex9Var = this.S;
        boolean z2 = false;
        if (ex9Var != null && ex9Var.a == 3 && !ex9Var.f && !this.q0) {
            z = true;
        } else {
            z = false;
        }
        this.H.setEnabled(z);
        if (z && (xw9Var = this.T) != null && xw9Var.b != 1) {
            z2 = true;
        }
        this.I.setEnabled(z2);
        A();
    }
}
