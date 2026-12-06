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
public final class r extends lv5 {
    public static final int N0 = 0;
    public float A0;
    public float B0;
    public int C0;
    public int D0;
    public final dv5 E;
    public boolean E0;
    public final cv5 F;
    public boolean F0;
    public final LinearLayout G;
    public float G0;
    public final sn4 H;
    public int H0;
    public final sn4 I;
    public long I0;
    public final ImageView J;
    public boolean J0;
    public final un4 K;
    public boolean K0;
    public final int[] L;
    public final av5 L0;
    public final Matrix M;
    public final kt4 M0;
    public final float[] N;
    public final Paint O;
    public final int P;
    public jw9 Q;
    public hw9 R;
    public iw9 S;
    public bw9 T;
    public zrb U;
    public lmc V;
    public fv5 W;
    public boolean a0;
    public boolean b0;
    public AnimatorSet c0;
    public ValueAnimator d0;
    public ValueAnimator e0;
    public final hv5 f;
    public final d99 f0;
    public d99 g0;
    public final int h;
    public d99 h0;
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
    public final ev5 w;
    public Bitmap w0;
    public final mv9 x;
    public long x0;
    public final FrameLayout y;
    public float y0;
    public float z0;

    public r(Context context, hv5 hv5Var, nvb nvbVar, boolean z) {
        super(context);
        float f;
        this.h = uic.t0;
        this.L = new int[2];
        this.M = new Matrix();
        this.N = new float[9];
        this.O = new Paint(3);
        this.C0 = -1;
        this.D0 = -1;
        this.G0 = Float.NaN;
        this.L0 = new av5(this, (byte) 0);
        this.M0 = new kt4(this, (byte) 7);
        this.f = hv5Var;
        this.n = hv5Var.getClassGuid();
        this.r = hv5Var.z();
        this.s = hv5Var.getFragmentView();
        setWillNotDraw(false);
        un4 un4Var = new un4(context, null, this, null);
        this.K = un4Var;
        un4Var.o = 0.5f;
        un4Var.n = un4.f(0.5f);
        un4Var.g();
        addView(un4Var.b, n0f.e(-1, -1, 119));
        ev5 ev5Var = new ev5(this, context);
        this.w = ev5Var;
        mv9 mv9Var = new mv9(context);
        this.x = mv9Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.y = frameLayout;
        dv5 dv5Var = new dv5((byte) 0, context, this);
        dv5Var.setOpaque(true);
        dv5Var.setClickable(true);
        dv5Var.setCameraDistance(ul.M(8000.0f));
        dv5Var.setOutlineProvider(new mj((byte) 6));
        dv5Var.setClipToOutline(true);
        this.E = dv5Var;
        frameLayout.addView(dv5Var, n0f.e(-1, -1, 119));
        Paint paint = new Paint(1);
        paint.setColor(671088640);
        cv5 cv5Var = new cv5(this, context, paint);
        this.F = cv5Var;
        cv5Var.setOutlineProvider(new mj((byte) 5));
        cv5Var.setClipToOutline(true);
        frameLayout.addView(cv5Var, n0f.e(-1, -1, 119));
        mv9Var.addView(frameLayout, n0f.d(-1, -1.0f, 119, 14.0f, 14.0f, 14.0f, 14.0f));
        ev5Var.addView(mv9Var, n0f.e(-1, -1, 119));
        int i = ul.v;
        addView(ev5Var, new FrameLayout.LayoutParams(i, i, 17));
        addView(un4Var.c, n0f.e(-1, -1, 119));
        LinearLayout linearLayout = new LinearLayout(context);
        this.G = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setPadding(ul.M(6.0f), ul.M(6.0f), ul.M(6.0f), ul.M(6.0f));
        addView(linearLayout, n0f.d(-2, 56.0f, 83, 1.0f, 0.0f, 0.0f, 0.0f));
        ?? imageView = new ImageView(context);
        this.H = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setContentDescription(fg6.M0(2131754747, null));
        linearLayout.addView((View) imageView, n0f.o(44, 44));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final r b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                iw9 iw9Var;
                bw9 bw9Var;
                iw9 iw9Var2;
                int i2;
                byte b = r2;
                boolean z2 = true;
                r rVar = this.b;
                switch (b) {
                    case 0:
                        jw9 jw9Var = rVar.Q;
                        if (jw9Var != null && (iw9Var = rVar.S) != null && (bw9Var = rVar.T) != null && iw9Var.a == 3 && !iw9Var.f && !rVar.q0) {
                            cw9 cw9Var = bw9Var.a;
                            cw9 cw9Var2 = cw9.a;
                            if (cw9Var == cw9Var2) {
                                cw9Var2 = cw9.b;
                            }
                            jw9Var.getClass();
                            jw9.v();
                            int i3 = jw9Var.b0;
                            if (i3 != 7 && i3 != 8 && i3 != 9 && i3 != 10) {
                                if (jw9Var.s != cw9Var2) {
                                    jw9Var.m.b("camera facing requested: " + jw9Var.s + " -> " + cw9Var2 + ", state=" + to9.A(jw9Var.b0));
                                    jw9Var.s = cw9Var2;
                                    int i4 = jw9Var.b0;
                                    if (i4 == 3 || i4 == 2) {
                                        jw9Var.e();
                                        qu9 qu9Var = jw9Var.l;
                                        qu9Var.E = cw9Var2;
                                        Handler handler = qu9Var.n;
                                        if (qu9Var.U && handler != null) {
                                            handler.post(new si9(qu9Var, cw9Var2, (byte) 17));
                                        } else {
                                            z2 = false;
                                        }
                                        jw9Var.z = z2;
                                    }
                                    jw9Var.n();
                                    jw9Var.o();
                                }
                                rVar.f0.I(0);
                                rVar.f0.start();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        jw9 jw9Var2 = rVar.Q;
                        if (jw9Var2 != null && (iw9Var2 = rVar.S) != null && rVar.T != null) {
                            boolean z3 = !iw9Var2.g;
                            qu9 qu9Var2 = jw9Var2.l;
                            jw9.v();
                            if (jw9Var2.b0 == 3 && !jw9Var2.z && (i2 = jw9Var2.c0) != 1) {
                                jw9Var2.x = z3;
                                if (i2 == 3) {
                                    jw9Var2.w(z3);
                                    qu9Var2.T(false);
                                } else {
                                    jw9Var2.w(false);
                                    qu9Var2.T(z3);
                                }
                                jw9Var2.o();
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
        linearLayout.addView((View) imageView2, n0f.o(44, 44));
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final r b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                iw9 iw9Var;
                bw9 bw9Var;
                iw9 iw9Var2;
                int i2;
                byte b = r2;
                boolean z2 = true;
                r rVar = this.b;
                switch (b) {
                    case 0:
                        jw9 jw9Var = rVar.Q;
                        if (jw9Var != null && (iw9Var = rVar.S) != null && (bw9Var = rVar.T) != null && iw9Var.a == 3 && !iw9Var.f && !rVar.q0) {
                            cw9 cw9Var = bw9Var.a;
                            cw9 cw9Var2 = cw9.a;
                            if (cw9Var == cw9Var2) {
                                cw9Var2 = cw9.b;
                            }
                            jw9Var.getClass();
                            jw9.v();
                            int i3 = jw9Var.b0;
                            if (i3 != 7 && i3 != 8 && i3 != 9 && i3 != 10) {
                                if (jw9Var.s != cw9Var2) {
                                    jw9Var.m.b("camera facing requested: " + jw9Var.s + " -> " + cw9Var2 + ", state=" + to9.A(jw9Var.b0));
                                    jw9Var.s = cw9Var2;
                                    int i4 = jw9Var.b0;
                                    if (i4 == 3 || i4 == 2) {
                                        jw9Var.e();
                                        qu9 qu9Var = jw9Var.l;
                                        qu9Var.E = cw9Var2;
                                        Handler handler = qu9Var.n;
                                        if (qu9Var.U && handler != null) {
                                            handler.post(new si9(qu9Var, cw9Var2, (byte) 17));
                                        } else {
                                            z2 = false;
                                        }
                                        jw9Var.z = z2;
                                    }
                                    jw9Var.n();
                                    jw9Var.o();
                                }
                                rVar.f0.I(0);
                                rVar.f0.start();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        jw9 jw9Var2 = rVar.Q;
                        if (jw9Var2 != null && (iw9Var2 = rVar.S) != null && rVar.T != null) {
                            boolean z3 = !iw9Var2.g;
                            qu9 qu9Var2 = jw9Var2.l;
                            jw9.v();
                            if (jw9Var2.b0 == 3 && !jw9Var2.z && (i2 = jw9Var2.c0) != 1) {
                                jw9Var2.x = z3;
                                if (i2 == 3) {
                                    jw9Var2.w(z3);
                                    qu9Var2.T(false);
                                } else {
                                    jw9Var2.w(false);
                                    qu9Var2.T(z3);
                                }
                                jw9Var2.o();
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
        int M = ul.M(f);
        this.P = M;
        d99 d99Var = new d99(2131624185, M, M);
        this.f0 = d99Var;
        d99Var.setCallback(imageView);
        d99Var.I(d99Var.e[0] - 1);
        imageView.setImageDrawable(d99Var);
        A();
        if (!z) {
            un4Var.a(imageView);
            un4Var.a(imageView2);
        } else if (nvbVar != null && !nvbVar.b()) {
            imageView.setInvert(0.6f);
            imageView2.setInvert(0.6f);
        }
        ImageView imageView3 = new ImageView(context);
        this.J = imageView3;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(2131232827);
        imageView3.setAlpha(0.0f);
        addView(imageView3, n0f.e(48, 48, 17));
        dv5Var.setOnTouchListener(new c7(this, (byte) 6));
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
        iw9 iw9Var;
        jw9 jw9Var = this.Q;
        if (jw9Var != null && (iw9Var = this.S) != null) {
            if (iw9Var.a == 3) {
                return jw9Var.j();
            }
            return iw9Var.b;
        }
        return 0L;
    }

    public void setRecordingUiFrameClockActive(boolean z) {
        ts1 ts1Var;
        if (z != this.J0) {
            this.J0 = z;
            this.I0 = 0L;
            av5 av5Var = this.L0;
            if (z) {
                dj2.d().a(30, av5Var);
            } else {
                dj2.d().g(av5Var);
            }
            if (this.d != z) {
                this.d = z;
                jv5 jv5Var = this.c;
                if (jv5Var != null && (ts1Var = ((gw1) ((v35) jv5Var).b).a0) != null) {
                    ts1Var.setRoundVideoUiFrameClockActive(z);
                }
            }
        }
    }

    public void setScreenFlashEnabled(boolean z) {
        Activity parentActivity = this.f.getParentActivity();
        if (parentActivity == null) {
            parentActivity = ul.X(getContext());
        }
        if (parentActivity == null) {
            return;
        }
        WindowManager.LayoutParams attributes = parentActivity.getWindow().getAttributes();
        float f = this.G0;
        un4 un4Var = this.K;
        if (z) {
            if (Float.isNaN(f)) {
                this.G0 = attributes.screenBrightness;
            }
            attributes.screenBrightness = 1.0f;
            un4Var.c(null);
        } else {
            if (!Float.isNaN(f)) {
                attributes.screenBrightness = this.G0;
                this.G0 = Float.NaN;
            }
            un4Var.d();
        }
        parentActivity.getWindow().setAttributes(attributes);
    }

    public final void A() {
        iw9 iw9Var = this.S;
        int i = this.P;
        sn4 sn4Var = this.I;
        if (iw9Var != null && iw9Var.g) {
            if (this.h0 == null) {
                d99 d99Var = new d99(2131624183, i, i);
                this.h0 = d99Var;
                d99Var.setCallback(sn4Var);
            }
            sn4Var.setImageDrawable(this.h0);
            return;
        }
        if (this.g0 == null) {
            d99 d99Var2 = new d99(2131624184, i, i);
            this.g0 = d99Var2;
            d99Var2.setCallback(sn4Var);
        }
        sn4Var.setImageDrawable(this.g0);
    }

    public final void B() {
        ts1 ts1Var;
        iw9 iw9Var = this.S;
        if (iw9Var != null) {
            long j = iw9Var.d;
            if (iw9Var.a == 3) {
                long min = Math.min(j, (SystemClock.elapsedRealtime() + iw9Var.b) - iw9Var.c);
                this.x0 = min;
                this.x.setProgress(((float) min) / ((float) j));
                jv5 jv5Var = this.c;
                if (jv5Var != null && (ts1Var = ((gw1) ((v35) jv5Var).b).a0) != null && ts1Var.Y1) {
                    ts1Var.X1 = min;
                    k02 k02Var = ts1Var.Z0;
                    if (k02Var != null && k02Var.r) {
                        k02Var.h = min;
                        k02Var.invalidate();
                    }
                    g02 g02Var = ts1Var.a2;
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
                    ChatActivityEnterView.SlideTextView slideTextView = ts1Var.Z1;
                    if (slideTextView != null && slideTextView.H && slideTextView.n != 1.0f) {
                        slideTextView.invalidate();
                    }
                }
            }
        }
    }

    public final void d() {
        iw9 iw9Var;
        lmc lmcVar;
        if (this.Q != null && (iw9Var = this.S) != null && (lmcVar = this.V) != null) {
            long j = iw9Var.b;
            long max = Math.max(0L, lmcVar.a);
            long j2 = this.V.b;
            if (j2 >= 0) {
                j = Math.min(j, j2);
            }
            jw9 jw9Var = this.Q;
            jw9Var.getClass();
            jw9.v();
            if (jw9Var.b0 == 5) {
                long max2 = Math.max(0L, Math.min(jw9Var.J, max));
                long max3 = Math.max(max2, Math.min(jw9Var.J, j));
                if (max3 - max2 >= Math.min(800L, jw9Var.J)) {
                    jw9Var.L = max2;
                    jw9Var.M = max3;
                    x84 x84Var = jw9Var.X;
                    if (x84Var != null) {
                        x84Var.k1(max2);
                    }
                    jw9Var.d.getClass();
                    jw9Var.o();
                }
            }
        }
    }

    public final Bitmap e(Bitmap bitmap) {
        dv5 dv5Var = this.E;
        if (dv5Var.getWidth() > 0 && dv5Var.getHeight() > 0) {
            Matrix matrix = this.M;
            dv5Var.getTransform(matrix);
            if (!matrix.isIdentity()) {
                float[] fArr = this.N;
                matrix.getValues(fArr);
                float width = bitmap.getWidth() / dv5Var.getWidth();
                float height = bitmap.getHeight() / dv5Var.getHeight();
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
        jw9 jw9Var;
        int i;
        if (!p() && (jw9Var = this.Q) != null && jw9Var.a()) {
            this.W = null;
            if (z) {
                i = 0;
            } else {
                i = 6;
            }
            s(i);
            zrb zrbVar = this.U;
            if (zrbVar != null) {
                zrbVar.d(true);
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
    public iv5 getCameraContainer() {
        return this.w;
    }

    @Override
    public RectF getCameraRect() {
        dv5 dv5Var = this.E;
        int[] iArr = this.L;
        dv5Var.getLocationOnScreen(iArr);
        int i = iArr[0];
        return new RectF(i, iArr[1], dv5Var.getWidth() + i, dv5Var.getHeight() + iArr[1]);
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
        iw9 iw9Var;
        if (this.Q != null && (iw9Var = this.S) != null && iw9Var.a == 5) {
            d();
            if (i == 0) {
                this.Q.r();
            } else if (i == 1) {
                this.Q.p();
            } else if (i == 2) {
                jw9 jw9Var = this.Q;
                long j = f * ((float) this.S.b);
                jw9Var.getClass();
                jw9.v();
                if (jw9Var.b0 == 5 && jw9Var.X != null) {
                    long j2 = jw9Var.L;
                    jw9Var.X.k1(Math.max(j2, Math.min(Math.max(j2, jw9Var.M - 1), j)));
                    jw9Var.d.getClass();
                }
            }
        }
    }

    public final lmc i(File file, long j, yrb yrbVar) {
        long j2;
        byte b;
        short s;
        ew9 ew9Var;
        lmc lmcVar = new lmc();
        lmcVar.a = -1L;
        lmcVar.b = -1L;
        lmcVar.r = j;
        if (yrbVar == null) {
            j2 = file.length();
        } else {
            j2 = yrbVar.a;
        }
        lmcVar.q = Math.max(1L, j2);
        lmcVar.s = true;
        jw9 jw9Var = this.Q;
        if (jw9Var != null && (ew9Var = jw9Var.v) != null) {
            b = ew9Var.a;
        } else {
            b = 30;
        }
        lmcVar.n = b;
        hw9 hw9Var = this.R;
        if (hw9Var == null) {
            s = 480;
        } else {
            s = hw9Var.a;
        }
        lmcVar.h = s;
        lmcVar.k = s;
        lmcVar.i = s;
        lmcVar.l = s;
        lmcVar.o = file.getAbsolutePath();
        if (yrbVar != null) {
            lmcVar.w = yrbVar.b;
            lmcVar.x = yrbVar.c;
            lmcVar.y = yrbVar.d;
            lmcVar.z = yrbVar.e;
        }
        return lmcVar;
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
            jw9 jw9Var = this.Q;
            if (jw9Var != null) {
                jw9Var.s();
                this.Q = null;
            }
        }
        zrb zrbVar = this.U;
        if (zrbVar != null && !this.b0) {
            zrbVar.d(!this.m0);
            this.U = null;
        }
        setScreenFlashEnabled(false);
        MediaController.z().b0(false);
        x();
    }

    public final void k() {
        iw9 iw9Var;
        boolean z;
        int i;
        if (this.W != null && !this.a0 && this.Q != null && (iw9Var = this.S) != null) {
            int i2 = iw9Var.a;
            if (i2 == 5) {
                d();
            } else if (i2 != 3) {
                return;
            }
            jw9 jw9Var = this.Q;
            boolean z2 = this.l0;
            boolean z3 = !z2;
            jw9Var.getClass();
            jw9.v();
            int i3 = jw9Var.b0;
            boolean z4 = false;
            if (i3 == 3 || i3 == 5) {
                jw9Var.m.b("finish requested: state=" + to9.A(jw9Var.b0) + ", includeAudio=" + z3 + ", durationMs=" + jw9Var.j() + ", trim=" + jw9Var.L + ".." + jw9Var.M);
                jw9Var.C = z3;
                if (jw9Var.b0 == 3) {
                    jw9Var.J = jw9Var.j();
                    jw9Var.B = true;
                    jw9Var.e();
                    jw9Var.i.removeCallbacks(jw9Var.Y);
                    jw9Var.x(7);
                    boolean Y = jw9Var.l.Y();
                    jw9Var.F = Y;
                    if (!Y) {
                        jw9Var.h(new IllegalStateException("Unable to stop the camera segment"));
                    }
                } else {
                    jw9Var.t();
                    jw9Var.x(7);
                    if (!jw9Var.l() && !z2) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (jw9Var.l()) {
                        i = 1;
                    } else {
                        i = 2;
                    }
                    jw9Var.j.execute(new vv9(jw9Var, jw9Var.V, z, jw9Var.W, z3, i, jw9Var.U));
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
            this.d0.addUpdateListener(new zu5(this, (byte) 1));
            this.d0.start();
        }
    }

    public final void m() {
        j();
        ev5 ev5Var = this.w;
        ev5Var.setTranslationX(0.0f);
        this.z0 = 0.0f;
        ev5Var.setTranslationY(0.0f + this.y0);
        ev5Var.setImageReceiver(null);
        MediaController.z().e0();
    }

    public final void n(boolean z) {
        if (!this.p0) {
            return;
        }
        this.p0 = false;
        cv5 cv5Var = this.F;
        cv5Var.animate().cancel();
        if (z) {
            cv5Var.animate().alpha(0.0f).setDuration(120L).setInterpolator(new DecelerateInterpolator()).start();
        } else {
            cv5Var.setAlpha(0.0f);
        }
    }

    public final void o() {
        if (!this.o0) {
            return;
        }
        this.o0 = false;
        cv5 cv5Var = this.F;
        cv5Var.invalidate();
        cv5Var.animate().cancel();
        cv5Var.animate().alpha(0.0f).setDuration(120L).setInterpolator(new DecelerateInterpolator()).start();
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
            i3 = ul.v;
        } else {
            i3 = ul.u;
        }
        if (this.H0 != i3) {
            this.H0 = i3;
            ev5 ev5Var = this.w;
            ev5Var.getLayoutParams().width = ul.M(28.0f) + i3;
            ev5Var.getLayoutParams().height = ul.M(28.0f) + i3;
            ((FrameLayout.LayoutParams) this.J.getLayoutParams()).topMargin = (i3 / 2) - ul.M(24.0f);
        }
        super.onMeasure(i, i2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
        un4 un4Var = this.K;
        un4Var.b.measure(makeMeasureSpec, makeMeasureSpec2);
        un4Var.c.measure(makeMeasureSpec, makeMeasureSpec2);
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
        jw9 jw9Var;
        iw9 iw9Var;
        super.onWindowVisibilityChanged(i);
        if (i != 0 && (jw9Var = this.Q) != null && (iw9Var = this.S) != null) {
            if (iw9Var.a == 3) {
                r();
            } else if (iw9Var.e) {
                jw9Var.p();
            }
        }
    }

    public final boolean p() {
        jw9 jw9Var;
        if (this.W != null && this.a0 && (jw9Var = this.Q) != null) {
            jw9.v();
            int i = jw9Var.b0;
            new iw9(i, jw9Var.J, jw9Var.K, jw9Var.r, jw9Var.A, jw9Var.z, jw9Var.x);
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
            if4.b("RoundVideo camera flip completed: elapsedMs=" + getCameraFlipElapsedMs());
            z();
        }
    }

    public final void r() {
        iw9 iw9Var;
        if (this.Q != null && (iw9Var = this.S) != null && iw9Var.a == 3) {
            s(2);
            this.Q.q();
        }
    }

    public final void s(int i) {
        if (this.k0 && i == 2) {
            return;
        }
        this.k0 = true;
        yt7.f(this.h).k(yt7.p2, Integer.valueOf(this.n), Integer.valueOf(i));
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
        ev5 ev5Var = this.w;
        ev5Var.setAlpha(0.0f);
        ev5Var.setScaleX(0.1f);
        ev5Var.setScaleY(0.1f);
        ev5Var.setTranslationX(0.0f);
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
            if4.g(e, true);
        }
    }

    public final void t(boolean z) {
        Bitmap bitmap;
        dv5 dv5Var = this.E;
        if (dv5Var.isAvailable() && (bitmap = dv5Var.getBitmap(180, 180)) != null) {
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
                    yt7.f(this.h).k(yt7.u2, Integer.valueOf(this.n), Boolean.TRUE, Integer.valueOf((int) currentDurationMs));
                    f(false);
                    return;
                }
                if (this.S.a == 3) {
                    s(5);
                }
                this.j0 = false;
                this.W = new fv5(i2, i3, j, j2, z);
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
        cv5 cv5Var = this.F;
        if (!this.o0) {
            if (this.w0 == null) {
                try {
                    this.w0 = BitmapFactory.decodeFile(new File(org.telegram.messenger.a.h(), "icthumb.jpg").getAbsolutePath());
                } catch (Throwable unused) {
                }
            }
            Bitmap bitmap = this.w0;
            if (bitmap != null) {
                cv5Var.setImageBitmap(bitmap);
            } else {
                cv5Var.setImageResource(2131231498);
            }
            this.o0 = true;
            cv5Var.animate().cancel();
            cv5Var.setAlpha(1.0f);
            cv5Var.invalidate();
        }
        this.U = new zrb(this.h, this.r);
        this.R = (hw9) eqd.c.a();
        aw9 aw9Var = new aw9(getContext(), this.E);
        aw9Var.c = new File(org.telegram.messenger.a.h(), "cache");
        aw9Var.d = (cw9) eqd.h.a();
        aw9Var.e = this.R;
        aw9Var.h = eqd.f.a();
        aw9Var.f = (dw9) eqd.d.a();
        aw9Var.g = (ew9) eqd.e.a();
        ln0 ln0Var = eqd.g;
        ln0Var.a();
        aw9Var.i = ln0Var.d;
        aw9Var.j = this.r;
        kt4 kt4Var = this.M0;
        aw9Var.k = kt4Var;
        zrb zrbVar = this.U;
        aw9Var.l = zrbVar;
        aw9Var.m = new d45(this, (byte) 13);
        if (aw9Var.d != null) {
            if (aw9Var.e != null) {
                if (aw9Var.h > 0) {
                    if (aw9Var.f != null) {
                        if (aw9Var.g != null) {
                            if (kt4Var != null) {
                                if (zrbVar != null) {
                                    this.Q = new jw9(aw9Var);
                                    MediaController.z().b0(true);
                                    jw9 jw9Var = this.Q;
                                    jw9Var.getClass();
                                    jw9.v();
                                    if (jw9Var.b0 == 1) {
                                        try {
                                            jw9Var.m.b("start requested");
                                            jw9Var.c(true);
                                            jw9Var.x(2);
                                            jw9Var.l.X(jw9Var.V, 0L, jw9Var.s);
                                        } catch (Exception e) {
                                            jw9Var.h(e);
                                        }
                                    }
                                    w(true);
                                    return;
                                }
                                fpb.c("Output listener is required");
                                return;
                            }
                            fpb.c("Session listener is required");
                            return;
                        }
                        fpb.c("Frame rate is required");
                        return;
                    }
                    fpb.c("Camera resolution is required");
                    return;
                }
                fpb.c("Video bitrate is required");
                return;
            }
            fpb.c("Output resolution is required");
            return;
        }
        fpb.c("Initial camera is required");
    }

    public final void w(boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        gv5 gv5Var = this.a;
        if (gv5Var != null) {
            ((nm1) gv5Var).b.Ad.a(z, true);
        }
        AnimatorSet animatorSet = this.c0;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.c0.cancel();
        }
        MediaController.z().r0(z);
        ev5 ev5Var = this.w;
        if (z && !this.n0) {
            ev5Var.setTranslationX(0.0f);
            float measuredHeight = getMeasuredHeight() * 0.5f;
            this.z0 = measuredHeight;
            ev5Var.setTranslationY(measuredHeight + this.y0);
        }
        this.n0 = z;
        View view = this.s;
        if (view != null) {
            view.invalidate();
        }
        if (!z && Math.max(getCurrentDurationMs(), this.x0) > 300) {
            f = ul.M(24.0f) - (getMeasuredWidth() * 0.5f);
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
        ofFloat.addUpdateListener(new zu5(this, (byte) 0));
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
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(ev5Var, property, f5);
        float f8 = 0.1f;
        if (z) {
            f6 = 1.0f;
        } else {
            f6 = 0.1f;
        }
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(ev5Var, View.SCALE_X, f6);
        if (z) {
            f8 = 1.0f;
        }
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(ev5Var, View.SCALE_Y, f8);
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(ev5Var, View.TRANSLATION_X, f);
        if (this.l0 && z) {
            f7 = 1.0f;
        } else {
            f7 = 0.0f;
        }
        animatorSet2.playTogether(ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ObjectAnimator.ofFloat(this.J, property, f7), ofFloat);
        this.c0.setDuration(180L);
        this.c0.setInterpolator(new DecelerateInterpolator());
        if (!z) {
            this.c0.addListener(new xw4(this, (byte) 9));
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
        yt7.e().k(yt7.m1, 512);
    }

    public final void y() {
        iw9 iw9Var;
        jw9 jw9Var = this.Q;
        if (jw9Var != null && (iw9Var = this.S) != null) {
            int i = iw9Var.a;
            if (i == 3) {
                r();
            } else if (i == 5) {
                jw9.v();
                if (jw9Var.b0 == 5 && jw9Var.M - jw9Var.L < jw9Var.r) {
                    jw9Var.R++;
                    jw9Var.E = false;
                    jw9Var.m.b("resume requested: trim=" + jw9Var.L + ".." + jw9Var.M + ", sourceDurationMs=" + jw9Var.J);
                    jw9Var.t();
                    jw9Var.x(6);
                    jw9Var.j.execute(new pf7(jw9Var, jw9Var.l(), jw9Var.V, jw9Var.U, jw9Var.W, (byte) 18));
                    this.V = null;
                    this.j0 = true;
                    this.k0 = false;
                }
            }
        }
    }

    public final void z() {
        boolean z;
        bw9 bw9Var;
        iw9 iw9Var = this.S;
        boolean z2 = false;
        if (iw9Var != null && iw9Var.a == 3 && !iw9Var.f && !this.q0) {
            z = true;
        } else {
            z = false;
        }
        this.H.setEnabled(z);
        if (z && (bw9Var = this.T) != null && bw9Var.b != 1) {
            z2 = true;
        }
        this.I.setEnabled(z2);
        A();
    }
}
