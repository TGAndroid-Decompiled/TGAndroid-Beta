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
public final class r extends ft5 {
    public static final int N0 = 0;
    public float A0;
    public float B0;
    public int C0;
    public int D0;
    public final xs5 E;
    public boolean E0;
    public final ws5 F;
    public boolean F0;
    public final LinearLayout G;
    public float G0;
    public final ql4 H;
    public int H0;
    public final ql4 I;
    public long I0;
    public final ImageView J;
    public boolean J0;
    public final sl4 K;
    public boolean K0;
    public final int[] L;
    public final us5 L0;
    public final Matrix M;
    public final bj4 M0;
    public final float[] N;
    public final Paint O;
    public final int P;
    public at9 Q;
    public ys9 R;
    public zs9 S;
    public ss9 T;
    public eob U;
    public nic V;
    public zs5 W;
    public boolean a0;
    public boolean b0;
    public AnimatorSet c0;
    public ValueAnimator d0;
    public ValueAnimator e0;
    public final bt5 f;
    public final p59 f0;
    public p59 g0;
    public final int h;
    public p59 h0;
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
    public final ys5 w;
    public Bitmap w0;
    public final cs9 x;
    public long x0;
    public final FrameLayout y;
    public float y0;
    public float z0;

    public r(Context context, bt5 bt5Var, trb trbVar, boolean z) {
        super(context);
        float f;
        this.h = wec.t0;
        this.L = new int[2];
        this.M = new Matrix();
        this.N = new float[9];
        this.O = new Paint(3);
        this.C0 = -1;
        this.D0 = -1;
        this.G0 = Float.NaN;
        this.L0 = new us5(this, (byte) 0);
        this.M0 = new bj4(this, (byte) 9);
        this.f = bt5Var;
        this.n = bt5Var.getClassGuid();
        this.r = bt5Var.x();
        this.s = bt5Var.getFragmentView();
        setWillNotDraw(false);
        sl4 sl4Var = new sl4(context, null, this, null);
        this.K = sl4Var;
        sl4Var.o = 0.5f;
        sl4Var.n = sl4.f(0.5f);
        sl4Var.g();
        addView(sl4Var.b, rwe.e(-1, -1, 119));
        ys5 ys5Var = new ys5(this, context);
        this.w = ys5Var;
        cs9 cs9Var = new cs9(context);
        this.x = cs9Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.y = frameLayout;
        xs5 xs5Var = new xs5((byte) 0, context, this);
        xs5Var.setOpaque(true);
        xs5Var.setClickable(true);
        xs5Var.setCameraDistance(hl.M(8000.0f));
        xs5Var.setOutlineProvider(new yi((byte) 6));
        xs5Var.setClipToOutline(true);
        this.E = xs5Var;
        frameLayout.addView(xs5Var, rwe.e(-1, -1, 119));
        Paint paint = new Paint(1);
        paint.setColor(671088640);
        ws5 ws5Var = new ws5(this, context, paint);
        this.F = ws5Var;
        ws5Var.setOutlineProvider(new yi((byte) 5));
        ws5Var.setClipToOutline(true);
        frameLayout.addView(ws5Var, rwe.e(-1, -1, 119));
        cs9Var.addView(frameLayout, rwe.d(-1, -1.0f, 119, 14.0f, 14.0f, 14.0f, 14.0f));
        ys5Var.addView(cs9Var, rwe.e(-1, -1, 119));
        int i = hl.v;
        addView(ys5Var, new FrameLayout.LayoutParams(i, i, 17));
        addView(sl4Var.c, rwe.e(-1, -1, 119));
        LinearLayout linearLayout = new LinearLayout(context);
        this.G = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setPadding(hl.M(6.0f), hl.M(6.0f), hl.M(6.0f), hl.M(6.0f));
        addView(linearLayout, rwe.d(-2, 56.0f, 83, 1.0f, 0.0f, 0.0f, 0.0f));
        ?? imageView = new ImageView(context);
        this.H = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setContentDescription(xd6.M0(2131754747, null));
        linearLayout.addView((View) imageView, rwe.o(44, 44));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final r b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                zs9 zs9Var;
                ss9 ss9Var;
                zs9 zs9Var2;
                int i2;
                byte b = r2;
                boolean z2 = true;
                r rVar = this.b;
                switch (b) {
                    case 0:
                        at9 at9Var = rVar.Q;
                        if (at9Var != null && (zs9Var = rVar.S) != null && (ss9Var = rVar.T) != null && zs9Var.a == 3 && !zs9Var.f && !rVar.q0) {
                            ts9 ts9Var = ss9Var.a;
                            ts9 ts9Var2 = ts9.a;
                            if (ts9Var == ts9Var2) {
                                ts9Var2 = ts9.b;
                            }
                            at9Var.getClass();
                            at9.v();
                            int i3 = at9Var.b0;
                            if (i3 != 7 && i3 != 8 && i3 != 9 && i3 != 10) {
                                if (at9Var.s != ts9Var2) {
                                    at9Var.m.b("camera facing requested: " + at9Var.s + " -> " + ts9Var2 + ", state=" + jl9.A(at9Var.b0));
                                    at9Var.s = ts9Var2;
                                    int i4 = at9Var.b0;
                                    if (i4 == 3 || i4 == 2) {
                                        at9Var.e();
                                        gr9 gr9Var = at9Var.l;
                                        gr9Var.E = ts9Var2;
                                        Handler handler = gr9Var.n;
                                        if (gr9Var.U && handler != null) {
                                            handler.post(new fp9(gr9Var, ts9Var2, (byte) 5));
                                        } else {
                                            z2 = false;
                                        }
                                        at9Var.z = z2;
                                    }
                                    at9Var.n();
                                    at9Var.o();
                                }
                                rVar.f0.H(0);
                                rVar.f0.start();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        at9 at9Var2 = rVar.Q;
                        if (at9Var2 != null && (zs9Var2 = rVar.S) != null && rVar.T != null) {
                            boolean z3 = !zs9Var2.g;
                            gr9 gr9Var2 = at9Var2.l;
                            at9.v();
                            if (at9Var2.b0 == 3 && !at9Var2.z && (i2 = at9Var2.c0) != 1) {
                                at9Var2.x = z3;
                                if (i2 == 3) {
                                    at9Var2.w(z3);
                                    gr9Var2.S(false);
                                } else {
                                    at9Var2.w(false);
                                    gr9Var2.S(z3);
                                }
                                at9Var2.o();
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
        linearLayout.addView((View) imageView2, rwe.o(44, 44));
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final r b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                zs9 zs9Var;
                ss9 ss9Var;
                zs9 zs9Var2;
                int i2;
                byte b = r2;
                boolean z2 = true;
                r rVar = this.b;
                switch (b) {
                    case 0:
                        at9 at9Var = rVar.Q;
                        if (at9Var != null && (zs9Var = rVar.S) != null && (ss9Var = rVar.T) != null && zs9Var.a == 3 && !zs9Var.f && !rVar.q0) {
                            ts9 ts9Var = ss9Var.a;
                            ts9 ts9Var2 = ts9.a;
                            if (ts9Var == ts9Var2) {
                                ts9Var2 = ts9.b;
                            }
                            at9Var.getClass();
                            at9.v();
                            int i3 = at9Var.b0;
                            if (i3 != 7 && i3 != 8 && i3 != 9 && i3 != 10) {
                                if (at9Var.s != ts9Var2) {
                                    at9Var.m.b("camera facing requested: " + at9Var.s + " -> " + ts9Var2 + ", state=" + jl9.A(at9Var.b0));
                                    at9Var.s = ts9Var2;
                                    int i4 = at9Var.b0;
                                    if (i4 == 3 || i4 == 2) {
                                        at9Var.e();
                                        gr9 gr9Var = at9Var.l;
                                        gr9Var.E = ts9Var2;
                                        Handler handler = gr9Var.n;
                                        if (gr9Var.U && handler != null) {
                                            handler.post(new fp9(gr9Var, ts9Var2, (byte) 5));
                                        } else {
                                            z2 = false;
                                        }
                                        at9Var.z = z2;
                                    }
                                    at9Var.n();
                                    at9Var.o();
                                }
                                rVar.f0.H(0);
                                rVar.f0.start();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        at9 at9Var2 = rVar.Q;
                        if (at9Var2 != null && (zs9Var2 = rVar.S) != null && rVar.T != null) {
                            boolean z3 = !zs9Var2.g;
                            gr9 gr9Var2 = at9Var2.l;
                            at9.v();
                            if (at9Var2.b0 == 3 && !at9Var2.z && (i2 = at9Var2.c0) != 1) {
                                at9Var2.x = z3;
                                if (i2 == 3) {
                                    at9Var2.w(z3);
                                    gr9Var2.S(false);
                                } else {
                                    at9Var2.w(false);
                                    gr9Var2.S(z3);
                                }
                                at9Var2.o();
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
        int M = hl.M(f);
        this.P = M;
        p59 p59Var = new p59(2131624184, M, M);
        this.f0 = p59Var;
        p59Var.setCallback(imageView);
        p59Var.H(p59Var.e[0] - 1);
        imageView.setImageDrawable(p59Var);
        A();
        if (!z) {
            sl4Var.a(imageView);
            sl4Var.a(imageView2);
        } else if (trbVar != null && !trbVar.a()) {
            imageView.setInvert(0.6f);
            imageView2.setInvert(0.6f);
        }
        ImageView imageView3 = new ImageView(context);
        this.J = imageView3;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(2131232822);
        imageView3.setAlpha(0.0f);
        addView(imageView3, rwe.e(48, 48, 17));
        xs5Var.setOnTouchListener(new a7(this, (byte) 6));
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
        zs9 zs9Var;
        at9 at9Var = this.Q;
        if (at9Var != null && (zs9Var = this.S) != null) {
            if (zs9Var.a == 3) {
                return at9Var.j();
            }
            return zs9Var.b;
        }
        return 0L;
    }

    public void setRecordingUiFrameClockActive(boolean z) {
        pr1 pr1Var;
        if (z != this.J0) {
            this.J0 = z;
            this.I0 = 0L;
            us5 us5Var = this.L0;
            if (z) {
                sh2.d().a(30, us5Var);
            } else {
                sh2.d().g(us5Var);
            }
            if (this.d != z) {
                this.d = z;
                dt5 dt5Var = this.c;
                if (dt5Var != null && (pr1Var = ((cv1) ((al6) dt5Var).b).a0) != null) {
                    pr1Var.setRoundVideoUiFrameClockActive(z);
                }
            }
        }
    }

    public void setScreenFlashEnabled(boolean z) {
        Activity parentActivity = this.f.getParentActivity();
        if (parentActivity == null) {
            parentActivity = hl.X(getContext());
        }
        if (parentActivity == null) {
            return;
        }
        WindowManager.LayoutParams attributes = parentActivity.getWindow().getAttributes();
        float f = this.G0;
        sl4 sl4Var = this.K;
        if (z) {
            if (Float.isNaN(f)) {
                this.G0 = attributes.screenBrightness;
            }
            attributes.screenBrightness = 1.0f;
            sl4Var.c(null);
        } else {
            if (!Float.isNaN(f)) {
                attributes.screenBrightness = this.G0;
                this.G0 = Float.NaN;
            }
            sl4Var.d();
        }
        parentActivity.getWindow().setAttributes(attributes);
    }

    public final void A() {
        zs9 zs9Var = this.S;
        int i = this.P;
        ql4 ql4Var = this.I;
        if (zs9Var != null && zs9Var.g) {
            if (this.h0 == null) {
                p59 p59Var = new p59(2131624182, i, i);
                this.h0 = p59Var;
                p59Var.setCallback(ql4Var);
            }
            ql4Var.setImageDrawable(this.h0);
            return;
        }
        if (this.g0 == null) {
            p59 p59Var2 = new p59(2131624183, i, i);
            this.g0 = p59Var2;
            p59Var2.setCallback(ql4Var);
        }
        ql4Var.setImageDrawable(this.g0);
    }

    public final void B() {
        pr1 pr1Var;
        zs9 zs9Var = this.S;
        if (zs9Var != null) {
            long j = zs9Var.d;
            if (zs9Var.a == 3) {
                long min = Math.min(j, (SystemClock.elapsedRealtime() + zs9Var.b) - zs9Var.c);
                this.x0 = min;
                this.x.setProgress(((float) min) / ((float) j));
                dt5 dt5Var = this.c;
                if (dt5Var != null && (pr1Var = ((cv1) ((al6) dt5Var).b).a0) != null && pr1Var.Y1) {
                    pr1Var.X1 = min;
                    hz1 hz1Var = pr1Var.Z0;
                    if (hz1Var != null && hz1Var.r) {
                        hz1Var.h = min;
                        hz1Var.invalidate();
                    }
                    cz1 cz1Var = pr1Var.a2;
                    if (cz1Var != null && cz1Var.f) {
                        if (!cz1Var.e) {
                            long j2 = cz1Var.h;
                            if (j2 >= 0) {
                                if (!cz1Var.c) {
                                    cz1Var.a = cz1.a(Math.max(0L, min - j2));
                                }
                                cz1Var.invalidate();
                            }
                        }
                        cz1Var.h = min;
                        cz1Var.a = 1.0f;
                        cz1Var.invalidate();
                    }
                    ChatActivityEnterView.SlideTextView slideTextView = pr1Var.Z1;
                    if (slideTextView != null && slideTextView.H && slideTextView.n != 1.0f) {
                        slideTextView.invalidate();
                    }
                }
            }
        }
    }

    public final void d() {
        zs9 zs9Var;
        nic nicVar;
        if (this.Q != null && (zs9Var = this.S) != null && (nicVar = this.V) != null) {
            long j = zs9Var.b;
            long max = Math.max(0L, nicVar.a);
            long j2 = this.V.b;
            if (j2 >= 0) {
                j = Math.min(j, j2);
            }
            at9 at9Var = this.Q;
            at9Var.getClass();
            at9.v();
            if (at9Var.b0 == 5) {
                long max2 = Math.max(0L, Math.min(at9Var.J, max));
                long max3 = Math.max(max2, Math.min(at9Var.J, j));
                if (max3 - max2 >= Math.min(800L, at9Var.J)) {
                    at9Var.L = max2;
                    at9Var.M = max3;
                    d74 d74Var = at9Var.X;
                    if (d74Var != null) {
                        d74Var.k1(max2);
                    }
                    at9Var.d.getClass();
                    at9Var.o();
                }
            }
        }
    }

    public final Bitmap e(Bitmap bitmap) {
        xs5 xs5Var = this.E;
        if (xs5Var.getWidth() > 0 && xs5Var.getHeight() > 0) {
            Matrix matrix = this.M;
            xs5Var.getTransform(matrix);
            if (!matrix.isIdentity()) {
                float[] fArr = this.N;
                matrix.getValues(fArr);
                float width = bitmap.getWidth() / xs5Var.getWidth();
                float height = bitmap.getHeight() / xs5Var.getHeight();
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
        at9 at9Var;
        int i;
        if (!p() && (at9Var = this.Q) != null && at9Var.a()) {
            this.W = null;
            if (z) {
                i = 0;
            } else {
                i = 6;
            }
            s(i);
            eob eobVar = this.U;
            if (eobVar != null) {
                eobVar.d(true);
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
    public ct5 getCameraContainer() {
        return this.w;
    }

    @Override
    public RectF getCameraRect() {
        xs5 xs5Var = this.E;
        int[] iArr = this.L;
        xs5Var.getLocationOnScreen(iArr);
        int i = iArr[0];
        return new RectF(i, iArr[1], xs5Var.getWidth() + i, xs5Var.getHeight() + iArr[1]);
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
        zs9 zs9Var;
        if (this.Q != null && (zs9Var = this.S) != null && zs9Var.a == 5) {
            d();
            if (i == 0) {
                this.Q.r();
            } else if (i == 1) {
                this.Q.p();
            } else if (i == 2) {
                at9 at9Var = this.Q;
                long j = f * ((float) this.S.b);
                at9Var.getClass();
                at9.v();
                if (at9Var.b0 == 5 && at9Var.X != null) {
                    long j2 = at9Var.L;
                    at9Var.X.k1(Math.max(j2, Math.min(Math.max(j2, at9Var.M - 1), j)));
                    at9Var.d.getClass();
                }
            }
        }
    }

    public final nic i(File file, long j, dob dobVar) {
        long j2;
        byte b;
        short s;
        vs9 vs9Var;
        nic nicVar = new nic();
        nicVar.a = -1L;
        nicVar.b = -1L;
        nicVar.r = j;
        if (dobVar == null) {
            j2 = file.length();
        } else {
            j2 = dobVar.a;
        }
        nicVar.q = Math.max(1L, j2);
        nicVar.s = true;
        at9 at9Var = this.Q;
        if (at9Var != null && (vs9Var = at9Var.v) != null) {
            b = vs9Var.a;
        } else {
            b = 30;
        }
        nicVar.n = b;
        ys9 ys9Var = this.R;
        if (ys9Var == null) {
            s = 480;
        } else {
            s = ys9Var.a;
        }
        nicVar.h = s;
        nicVar.k = s;
        nicVar.i = s;
        nicVar.l = s;
        nicVar.o = file.getAbsolutePath();
        if (dobVar != null) {
            nicVar.w = dobVar.b;
            nicVar.x = dobVar.c;
            nicVar.y = dobVar.d;
            nicVar.z = dobVar.e;
        }
        return nicVar;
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
            at9 at9Var = this.Q;
            if (at9Var != null) {
                at9Var.s();
                this.Q = null;
            }
        }
        eob eobVar = this.U;
        if (eobVar != null && !this.b0) {
            eobVar.d(!this.m0);
            this.U = null;
        }
        setScreenFlashEnabled(false);
        MediaController.z().b0(false);
        x();
    }

    public final void k() {
        zs9 zs9Var;
        boolean z;
        int i;
        if (this.W != null && !this.a0 && this.Q != null && (zs9Var = this.S) != null) {
            int i2 = zs9Var.a;
            if (i2 == 5) {
                d();
            } else if (i2 != 3) {
                return;
            }
            at9 at9Var = this.Q;
            boolean z2 = this.l0;
            boolean z3 = !z2;
            at9Var.getClass();
            at9.v();
            int i3 = at9Var.b0;
            boolean z4 = false;
            if (i3 == 3 || i3 == 5) {
                at9Var.m.b("finish requested: state=" + jl9.A(at9Var.b0) + ", includeAudio=" + z3 + ", durationMs=" + at9Var.j() + ", trim=" + at9Var.L + ".." + at9Var.M);
                at9Var.C = z3;
                if (at9Var.b0 == 3) {
                    at9Var.J = at9Var.j();
                    at9Var.B = true;
                    at9Var.e();
                    at9Var.i.removeCallbacks(at9Var.Y);
                    at9Var.x(7);
                    boolean W = at9Var.l.W();
                    at9Var.F = W;
                    if (!W) {
                        at9Var.h(new IllegalStateException("Unable to stop the camera segment"));
                    }
                } else {
                    at9Var.t();
                    at9Var.x(7);
                    if (!at9Var.l() && !z2) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (at9Var.l()) {
                        i = 1;
                    } else {
                        i = 2;
                    }
                    at9Var.j.execute(new ms9(at9Var, at9Var.V, z, at9Var.W, z3, i, at9Var.U));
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
            this.d0.addUpdateListener(new ts5(this, (byte) 1));
            this.d0.start();
        }
    }

    public final void m() {
        j();
        ys5 ys5Var = this.w;
        ys5Var.setTranslationX(0.0f);
        this.z0 = 0.0f;
        ys5Var.setTranslationY(0.0f + this.y0);
        ys5Var.setImageReceiver(null);
        MediaController.z().e0();
    }

    public final void n(boolean z) {
        if (!this.p0) {
            return;
        }
        this.p0 = false;
        ws5 ws5Var = this.F;
        ws5Var.animate().cancel();
        if (z) {
            ws5Var.animate().alpha(0.0f).setDuration(120L).setInterpolator(new DecelerateInterpolator()).start();
        } else {
            ws5Var.setAlpha(0.0f);
        }
    }

    public final void o() {
        if (!this.o0) {
            return;
        }
        this.o0 = false;
        ws5 ws5Var = this.F;
        ws5Var.invalidate();
        ws5Var.animate().cancel();
        ws5Var.animate().alpha(0.0f).setDuration(120L).setInterpolator(new DecelerateInterpolator()).start();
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
            i3 = hl.v;
        } else {
            i3 = hl.u;
        }
        if (this.H0 != i3) {
            this.H0 = i3;
            ys5 ys5Var = this.w;
            ys5Var.getLayoutParams().width = hl.M(28.0f) + i3;
            ys5Var.getLayoutParams().height = hl.M(28.0f) + i3;
            ((FrameLayout.LayoutParams) this.J.getLayoutParams()).topMargin = (i3 / 2) - hl.M(24.0f);
        }
        super.onMeasure(i, i2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
        sl4 sl4Var = this.K;
        sl4Var.b.measure(makeMeasureSpec, makeMeasureSpec2);
        sl4Var.c.measure(makeMeasureSpec, makeMeasureSpec2);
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
        at9 at9Var;
        zs9 zs9Var;
        super.onWindowVisibilityChanged(i);
        if (i != 0 && (at9Var = this.Q) != null && (zs9Var = this.S) != null) {
            if (zs9Var.a == 3) {
                r();
            } else if (zs9Var.e) {
                at9Var.p();
            }
        }
    }

    public final boolean p() {
        at9 at9Var;
        if (this.W != null && this.a0 && (at9Var = this.Q) != null) {
            at9.v();
            int i = at9Var.b0;
            new zs9(i, at9Var.J, at9Var.K, at9Var.r, at9Var.A, at9Var.z, at9Var.x);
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
            ed4.b("RoundVideo camera flip completed: elapsedMs=" + getCameraFlipElapsedMs());
            z();
        }
    }

    public final void r() {
        zs9 zs9Var;
        if (this.Q != null && (zs9Var = this.S) != null && zs9Var.a == 3) {
            s(2);
            this.Q.q();
        }
    }

    public final void s(int i) {
        if (this.k0 && i == 2) {
            return;
        }
        this.k0 = true;
        lq7.f(this.h).k(lq7.n2, Integer.valueOf(this.n), Integer.valueOf(i));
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
        ys5 ys5Var = this.w;
        ys5Var.setAlpha(0.0f);
        ys5Var.setScaleX(0.1f);
        ys5Var.setScaleY(0.1f);
        ys5Var.setTranslationX(0.0f);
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
            ed4.g(e, true);
        }
    }

    public final void t(boolean z) {
        Bitmap bitmap;
        xs5 xs5Var = this.E;
        if (xs5Var.isAvailable() && (bitmap = xs5Var.getBitmap(180, 180)) != null) {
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
                    lq7.f(this.h).k(lq7.s2, Integer.valueOf(this.n), Boolean.TRUE, Integer.valueOf((int) currentDurationMs));
                    f(false);
                    return;
                }
                if (this.S.a == 3) {
                    s(5);
                }
                this.j0 = false;
                this.W = new zs5(i2, i3, j, j2, z);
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
        ws5 ws5Var = this.F;
        if (!this.o0) {
            if (this.w0 == null) {
                try {
                    this.w0 = BitmapFactory.decodeFile(new File(org.telegram.messenger.a.h(), "icthumb.jpg").getAbsolutePath());
                } catch (Throwable unused) {
                }
            }
            Bitmap bitmap = this.w0;
            if (bitmap != null) {
                ws5Var.setImageBitmap(bitmap);
            } else {
                ws5Var.setImageResource(2131231498);
            }
            this.o0 = true;
            ws5Var.animate().cancel();
            ws5Var.setAlpha(1.0f);
            ws5Var.invalidate();
        }
        this.U = new eob(this.h, this.r);
        this.R = (ys9) gmd.d.a();
        rs9 rs9Var = new rs9(getContext(), this.E);
        rs9Var.c = new File(org.telegram.messenger.a.h(), "cache");
        rs9Var.d = (ts9) gmd.i.a();
        rs9Var.e = this.R;
        rs9Var.h = gmd.g.a();
        rs9Var.f = (us9) gmd.e.a();
        rs9Var.g = (vs9) gmd.f.a();
        im0 im0Var = gmd.h;
        im0Var.a();
        rs9Var.i = im0Var.e;
        rs9Var.j = this.r;
        bj4 bj4Var = this.M0;
        rs9Var.k = bj4Var;
        eob eobVar = this.U;
        rs9Var.l = eobVar;
        rs9Var.m = new n25(this, (byte) 12);
        if (rs9Var.d != null) {
            if (rs9Var.e != null) {
                if (rs9Var.h > 0) {
                    if (rs9Var.f != null) {
                        if (rs9Var.g != null) {
                            if (bj4Var != null) {
                                if (eobVar != null) {
                                    this.Q = new at9(rs9Var);
                                    MediaController.z().b0(true);
                                    at9 at9Var = this.Q;
                                    at9Var.getClass();
                                    at9.v();
                                    if (at9Var.b0 == 1) {
                                        try {
                                            at9Var.m.b("start requested");
                                            at9Var.c(true);
                                            at9Var.x(2);
                                            at9Var.l.V(at9Var.V, 0L, at9Var.s);
                                        } catch (Exception e) {
                                            at9Var.h(e);
                                        }
                                    }
                                    w(true);
                                    return;
                                }
                                llb.g("Output listener is required");
                                return;
                            }
                            llb.g("Session listener is required");
                            return;
                        }
                        llb.g("Frame rate is required");
                        return;
                    }
                    llb.g("Camera resolution is required");
                    return;
                }
                llb.g("Video bitrate is required");
                return;
            }
            llb.g("Output resolution is required");
            return;
        }
        llb.g("Initial camera is required");
    }

    public final void w(boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        at5 at5Var = this.a;
        if (at5Var != null) {
            ((gl1) at5Var).b.vd.a(z, true);
        }
        AnimatorSet animatorSet = this.c0;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.c0.cancel();
        }
        MediaController.z().r0(z);
        ys5 ys5Var = this.w;
        if (z && !this.n0) {
            ys5Var.setTranslationX(0.0f);
            float measuredHeight = getMeasuredHeight() * 0.5f;
            this.z0 = measuredHeight;
            ys5Var.setTranslationY(measuredHeight + this.y0);
        }
        this.n0 = z;
        View view = this.s;
        if (view != null) {
            view.invalidate();
        }
        if (!z && Math.max(getCurrentDurationMs(), this.x0) > 300) {
            f = hl.M(24.0f) - (getMeasuredWidth() * 0.5f);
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
        ofFloat.addUpdateListener(new ts5(this, (byte) 0));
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
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(ys5Var, property, f5);
        float f8 = 0.1f;
        if (z) {
            f6 = 1.0f;
        } else {
            f6 = 0.1f;
        }
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(ys5Var, View.SCALE_X, f6);
        if (z) {
            f8 = 1.0f;
        }
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(ys5Var, View.SCALE_Y, f8);
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(ys5Var, View.TRANSLATION_X, f);
        if (this.l0 && z) {
            f7 = 1.0f;
        } else {
            f7 = 0.0f;
        }
        animatorSet2.playTogether(ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ObjectAnimator.ofFloat(this.J, property, f7), ofFloat);
        this.c0.setDuration(180L);
        this.c0.setInterpolator(new DecelerateInterpolator());
        if (!z) {
            this.c0.addListener(new cf5(this, (byte) 3));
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
        lq7.e().k(lq7.k1, 512);
    }

    public final void y() {
        zs9 zs9Var;
        at9 at9Var = this.Q;
        if (at9Var != null && (zs9Var = this.S) != null) {
            int i = zs9Var.a;
            if (i == 3) {
                r();
            } else if (i == 5) {
                at9.v();
                if (at9Var.b0 == 5 && at9Var.M - at9Var.L < at9Var.r) {
                    at9Var.R++;
                    at9Var.E = false;
                    at9Var.m.b("resume requested: trim=" + at9Var.L + ".." + at9Var.M + ", sourceDurationMs=" + at9Var.J);
                    at9Var.t();
                    at9Var.x(6);
                    at9Var.j.execute(new fd7(at9Var, at9Var.l(), at9Var.V, at9Var.U, at9Var.W, (byte) 18));
                    this.V = null;
                    this.j0 = true;
                    this.k0 = false;
                }
            }
        }
    }

    public final void z() {
        boolean z;
        ss9 ss9Var;
        zs9 zs9Var = this.S;
        boolean z2 = false;
        if (zs9Var != null && zs9Var.a == 3 && !zs9Var.f && !this.q0) {
            z = true;
        } else {
            z = false;
        }
        this.H.setEnabled(z);
        if (z && (ss9Var = this.T) != null && ss9Var.b != 1) {
            z2 = true;
        }
        this.I.setEnabled(z2);
        A();
    }
}
