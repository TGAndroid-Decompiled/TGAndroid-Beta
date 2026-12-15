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
public final class r extends jx5 {
    public static final int N0 = 0;
    public float A0;
    public float B0;
    public int C0;
    public int D0;
    public final bx5 E;
    public boolean E0;
    public final ax5 F;
    public boolean F0;
    public final LinearLayout G;
    public float G0;
    public final ko4 H;
    public int H0;
    public final ko4 I;
    public long I0;
    public final ImageView J;
    public boolean J0;
    public final mo4 K;
    public boolean K0;
    public final int[] L;
    public final yw5 L0;
    public final Matrix M;
    public final ul4 M0;
    public final float[] N;
    public final Paint O;
    public final int P;
    public cy9 Q;
    public ay9 R;
    public by9 S;
    public ux9 T;
    public eub U;
    public qoc V;
    public dx5 W;
    public boolean a0;
    public boolean b0;
    public AnimatorSet c0;
    public ValueAnimator d0;
    public ValueAnimator e0;
    public final fx5 f;
    public final ab9 f0;
    public ab9 g0;
    public final int h;
    public ab9 h0;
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
    public final cx5 w;
    public Bitmap w0;
    public final fx9 x;
    public long x0;
    public final FrameLayout y;
    public float y0;
    public float z0;

    public r(Context context, fx5 fx5Var, rxb rxbVar, boolean z) {
        super(context);
        float f;
        this.h = wkc.t0;
        this.L = new int[2];
        this.M = new Matrix();
        this.N = new float[9];
        this.O = new Paint(3);
        this.C0 = -1;
        this.D0 = -1;
        this.G0 = Float.NaN;
        this.L0 = new yw5(this, (byte) 0);
        this.M0 = new ul4(this, (byte) 11);
        this.f = fx5Var;
        this.n = fx5Var.getClassGuid();
        this.r = fx5Var.z();
        this.s = fx5Var.getFragmentView();
        setWillNotDraw(false);
        mo4 mo4Var = new mo4(context, null, this, null);
        this.K = mo4Var;
        mo4Var.o = 0.5f;
        mo4Var.n = mo4.f(0.5f);
        mo4Var.g();
        addView(mo4Var.b, x2f.e(-1, -1, 119));
        cx5 cx5Var = new cx5(this, context);
        this.w = cx5Var;
        fx9 fx9Var = new fx9(context);
        this.x = fx9Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.y = frameLayout;
        bx5 bx5Var = new bx5((byte) 0, context, this);
        bx5Var.setOpaque(true);
        bx5Var.setClickable(true);
        bx5Var.setCameraDistance(bm.M(8000.0f));
        bx5Var.setOutlineProvider(new sj((byte) 6));
        bx5Var.setClipToOutline(true);
        this.E = bx5Var;
        frameLayout.addView(bx5Var, x2f.e(-1, -1, 119));
        Paint paint = new Paint(1);
        paint.setColor(671088640);
        ax5 ax5Var = new ax5(this, context, paint);
        this.F = ax5Var;
        ax5Var.setOutlineProvider(new sj((byte) 5));
        ax5Var.setClipToOutline(true);
        frameLayout.addView(ax5Var, x2f.e(-1, -1, 119));
        fx9Var.addView(frameLayout, x2f.d(-1, -1.0f, 119, 14.0f, 14.0f, 14.0f, 14.0f));
        cx5Var.addView(fx9Var, x2f.e(-1, -1, 119));
        int i = bm.v;
        addView(cx5Var, new FrameLayout.LayoutParams(i, i, 17));
        addView(mo4Var.c, x2f.e(-1, -1, 119));
        LinearLayout linearLayout = new LinearLayout(context);
        this.G = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setPadding(bm.M(6.0f), bm.M(6.0f), bm.M(6.0f), bm.M(6.0f));
        addView(linearLayout, x2f.d(-2, 56.0f, 83, 1.0f, 0.0f, 0.0f, 0.0f));
        ?? imageView = new ImageView(context);
        this.H = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setContentDescription(fi6.M0(2131754747, null));
        linearLayout.addView((View) imageView, x2f.o(44, 44));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final r b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                by9 by9Var;
                ux9 ux9Var;
                by9 by9Var2;
                int i2;
                byte b = r2;
                boolean z2 = true;
                r rVar = this.b;
                switch (b) {
                    case 0:
                        cy9 cy9Var = rVar.Q;
                        if (cy9Var != null && (by9Var = rVar.S) != null && (ux9Var = rVar.T) != null && by9Var.a == 3 && !by9Var.f && !rVar.q0) {
                            vx9 vx9Var = ux9Var.a;
                            vx9 vx9Var2 = vx9.a;
                            if (vx9Var == vx9Var2) {
                                vx9Var2 = vx9.b;
                            }
                            cy9Var.getClass();
                            cy9.v();
                            int i3 = cy9Var.b0;
                            if (i3 != 7 && i3 != 8 && i3 != 9 && i3 != 10) {
                                if (cy9Var.s != vx9Var2) {
                                    cy9Var.m.b("camera facing requested: " + cy9Var.s + " -> " + vx9Var2 + ", state=" + ms9.A(cy9Var.b0));
                                    cy9Var.s = vx9Var2;
                                    int i4 = cy9Var.b0;
                                    if (i4 == 3 || i4 == 2) {
                                        cy9Var.e();
                                        jw9 jw9Var = cy9Var.l;
                                        jw9Var.E = vx9Var2;
                                        Handler handler = jw9Var.n;
                                        if (jw9Var.U && handler != null) {
                                            handler.post(new ak9(jw9Var, vx9Var2, (byte) 25));
                                        } else {
                                            z2 = false;
                                        }
                                        cy9Var.z = z2;
                                    }
                                    cy9Var.n();
                                    cy9Var.o();
                                }
                                rVar.f0.I(0);
                                rVar.f0.start();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        cy9 cy9Var2 = rVar.Q;
                        if (cy9Var2 != null && (by9Var2 = rVar.S) != null && rVar.T != null) {
                            boolean z3 = !by9Var2.g;
                            jw9 jw9Var2 = cy9Var2.l;
                            cy9.v();
                            if (cy9Var2.b0 == 3 && !cy9Var2.z && (i2 = cy9Var2.c0) != 1) {
                                cy9Var2.x = z3;
                                if (i2 == 3) {
                                    cy9Var2.w(z3);
                                    jw9Var2.T(false);
                                } else {
                                    cy9Var2.w(false);
                                    jw9Var2.T(z3);
                                }
                                cy9Var2.o();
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
        linearLayout.addView((View) imageView2, x2f.o(44, 44));
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final r b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                by9 by9Var;
                ux9 ux9Var;
                by9 by9Var2;
                int i2;
                byte b = r2;
                boolean z2 = true;
                r rVar = this.b;
                switch (b) {
                    case 0:
                        cy9 cy9Var = rVar.Q;
                        if (cy9Var != null && (by9Var = rVar.S) != null && (ux9Var = rVar.T) != null && by9Var.a == 3 && !by9Var.f && !rVar.q0) {
                            vx9 vx9Var = ux9Var.a;
                            vx9 vx9Var2 = vx9.a;
                            if (vx9Var == vx9Var2) {
                                vx9Var2 = vx9.b;
                            }
                            cy9Var.getClass();
                            cy9.v();
                            int i3 = cy9Var.b0;
                            if (i3 != 7 && i3 != 8 && i3 != 9 && i3 != 10) {
                                if (cy9Var.s != vx9Var2) {
                                    cy9Var.m.b("camera facing requested: " + cy9Var.s + " -> " + vx9Var2 + ", state=" + ms9.A(cy9Var.b0));
                                    cy9Var.s = vx9Var2;
                                    int i4 = cy9Var.b0;
                                    if (i4 == 3 || i4 == 2) {
                                        cy9Var.e();
                                        jw9 jw9Var = cy9Var.l;
                                        jw9Var.E = vx9Var2;
                                        Handler handler = jw9Var.n;
                                        if (jw9Var.U && handler != null) {
                                            handler.post(new ak9(jw9Var, vx9Var2, (byte) 25));
                                        } else {
                                            z2 = false;
                                        }
                                        cy9Var.z = z2;
                                    }
                                    cy9Var.n();
                                    cy9Var.o();
                                }
                                rVar.f0.I(0);
                                rVar.f0.start();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        cy9 cy9Var2 = rVar.Q;
                        if (cy9Var2 != null && (by9Var2 = rVar.S) != null && rVar.T != null) {
                            boolean z3 = !by9Var2.g;
                            jw9 jw9Var2 = cy9Var2.l;
                            cy9.v();
                            if (cy9Var2.b0 == 3 && !cy9Var2.z && (i2 = cy9Var2.c0) != 1) {
                                cy9Var2.x = z3;
                                if (i2 == 3) {
                                    cy9Var2.w(z3);
                                    jw9Var2.T(false);
                                } else {
                                    cy9Var2.w(false);
                                    jw9Var2.T(z3);
                                }
                                cy9Var2.o();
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
        ab9 ab9Var = new ab9(2131624185, M, M);
        this.f0 = ab9Var;
        ab9Var.setCallback(imageView);
        ab9Var.I(ab9Var.e[0] - 1);
        imageView.setImageDrawable(ab9Var);
        A();
        if (!z) {
            mo4Var.a(imageView);
            mo4Var.a(imageView2);
        } else if (rxbVar != null && !rxbVar.a()) {
            imageView.setInvert(0.6f);
            imageView2.setInvert(0.6f);
        }
        ImageView imageView3 = new ImageView(context);
        this.J = imageView3;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(2131232830);
        imageView3.setAlpha(0.0f);
        addView(imageView3, x2f.e(48, 48, 17));
        bx5Var.setOnTouchListener(new c7(this, (byte) 6));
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
        by9 by9Var;
        cy9 cy9Var = this.Q;
        if (cy9Var != null && (by9Var = this.S) != null) {
            if (by9Var.a == 3) {
                return cy9Var.j();
            }
            return by9Var.b;
        }
        return 0L;
    }

    public void setRecordingUiFrameClockActive(boolean z) {
        ws1 ws1Var;
        if (z != this.J0) {
            this.J0 = z;
            this.I0 = 0L;
            yw5 yw5Var = this.L0;
            if (z) {
                tj2.d().a(30, yw5Var);
            } else {
                tj2.d().g(yw5Var);
            }
            if (this.d != z) {
                this.d = z;
                hx5 hx5Var = this.c;
                if (hx5Var != null && (ws1Var = ((gw1) ((ui9) hx5Var).a).a0) != null) {
                    ws1Var.setRoundVideoUiFrameClockActive(z);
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
        mo4 mo4Var = this.K;
        if (z) {
            if (Float.isNaN(f)) {
                this.G0 = attributes.screenBrightness;
            }
            attributes.screenBrightness = 1.0f;
            mo4Var.c(null);
        } else {
            if (!Float.isNaN(f)) {
                attributes.screenBrightness = this.G0;
                this.G0 = Float.NaN;
            }
            mo4Var.d();
        }
        parentActivity.getWindow().setAttributes(attributes);
    }

    public final void A() {
        by9 by9Var = this.S;
        int i = this.P;
        ko4 ko4Var = this.I;
        if (by9Var != null && by9Var.g) {
            if (this.h0 == null) {
                ab9 ab9Var = new ab9(2131624183, i, i);
                this.h0 = ab9Var;
                ab9Var.setCallback(ko4Var);
            }
            ko4Var.setImageDrawable(this.h0);
            return;
        }
        if (this.g0 == null) {
            ab9 ab9Var2 = new ab9(2131624184, i, i);
            this.g0 = ab9Var2;
            ab9Var2.setCallback(ko4Var);
        }
        ko4Var.setImageDrawable(this.g0);
    }

    public final void B() {
        ws1 ws1Var;
        by9 by9Var = this.S;
        if (by9Var != null) {
            long j = by9Var.d;
            if (by9Var.a == 3) {
                long min = Math.min(j, (SystemClock.elapsedRealtime() + by9Var.b) - by9Var.c);
                this.x0 = min;
                this.x.setProgress(((float) min) / ((float) j));
                hx5 hx5Var = this.c;
                if (hx5Var != null && (ws1Var = ((gw1) ((ui9) hx5Var).a).a0) != null && ws1Var.Y1) {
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
        by9 by9Var;
        qoc qocVar;
        if (this.Q != null && (by9Var = this.S) != null && (qocVar = this.V) != null) {
            long j = by9Var.b;
            long max = Math.max(0L, qocVar.a);
            long j2 = this.V.b;
            if (j2 >= 0) {
                j = Math.min(j, j2);
            }
            cy9 cy9Var = this.Q;
            cy9Var.getClass();
            cy9.v();
            if (cy9Var.b0 == 5) {
                long max2 = Math.max(0L, Math.min(cy9Var.J, max));
                long max3 = Math.max(max2, Math.min(cy9Var.J, j));
                if (max3 - max2 >= Math.min(800L, cy9Var.J)) {
                    cy9Var.L = max2;
                    cy9Var.M = max3;
                    o94 o94Var = cy9Var.X;
                    if (o94Var != null) {
                        o94Var.k1(max2);
                    }
                    cy9Var.d.getClass();
                    cy9Var.o();
                }
            }
        }
    }

    public final Bitmap e(Bitmap bitmap) {
        bx5 bx5Var = this.E;
        if (bx5Var.getWidth() > 0 && bx5Var.getHeight() > 0) {
            Matrix matrix = this.M;
            bx5Var.getTransform(matrix);
            if (!matrix.isIdentity()) {
                float[] fArr = this.N;
                matrix.getValues(fArr);
                float width = bitmap.getWidth() / bx5Var.getWidth();
                float height = bitmap.getHeight() / bx5Var.getHeight();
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
        cy9 cy9Var;
        int i;
        if (!p() && (cy9Var = this.Q) != null && cy9Var.a()) {
            this.W = null;
            if (z) {
                i = 0;
            } else {
                i = 6;
            }
            s(i);
            eub eubVar = this.U;
            if (eubVar != null) {
                eubVar.d(true);
            }
            this.U = null;
            MediaController.y().W(false);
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
    public gx5 getCameraContainer() {
        return this.w;
    }

    @Override
    public RectF getCameraRect() {
        bx5 bx5Var = this.E;
        int[] iArr = this.L;
        bx5Var.getLocationOnScreen(iArr);
        int i = iArr[0];
        return new RectF(i, iArr[1], bx5Var.getWidth() + i, bx5Var.getHeight() + iArr[1]);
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
        by9 by9Var;
        if (this.Q != null && (by9Var = this.S) != null && by9Var.a == 5) {
            d();
            if (i == 0) {
                this.Q.r();
            } else if (i == 1) {
                this.Q.p();
            } else if (i == 2) {
                cy9 cy9Var = this.Q;
                long j = f * ((float) this.S.b);
                cy9Var.getClass();
                cy9.v();
                if (cy9Var.b0 == 5 && cy9Var.X != null) {
                    long j2 = cy9Var.L;
                    cy9Var.X.k1(Math.max(j2, Math.min(Math.max(j2, cy9Var.M - 1), j)));
                    cy9Var.d.getClass();
                }
            }
        }
    }

    public final qoc i(File file, long j, dub dubVar) {
        long j2;
        byte b;
        short s;
        xx9 xx9Var;
        qoc qocVar = new qoc();
        qocVar.a = -1L;
        qocVar.b = -1L;
        qocVar.r = j;
        if (dubVar == null) {
            j2 = file.length();
        } else {
            j2 = dubVar.a;
        }
        qocVar.q = Math.max(1L, j2);
        qocVar.s = true;
        cy9 cy9Var = this.Q;
        if (cy9Var != null && (xx9Var = cy9Var.v) != null) {
            b = xx9Var.a;
        } else {
            b = 30;
        }
        qocVar.n = b;
        ay9 ay9Var = this.R;
        if (ay9Var == null) {
            s = 480;
        } else {
            s = ay9Var.a;
        }
        qocVar.h = s;
        qocVar.k = s;
        qocVar.i = s;
        qocVar.l = s;
        qocVar.o = file.getAbsolutePath();
        if (dubVar != null) {
            qocVar.w = dubVar.b;
            qocVar.x = dubVar.c;
            qocVar.y = dubVar.d;
            qocVar.z = dubVar.e;
        }
        return qocVar;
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
            cy9 cy9Var = this.Q;
            if (cy9Var != null) {
                cy9Var.s();
                this.Q = null;
            }
        }
        eub eubVar = this.U;
        if (eubVar != null && !this.b0) {
            eubVar.d(!this.m0);
            this.U = null;
        }
        setScreenFlashEnabled(false);
        MediaController.y().W(false);
        x();
    }

    public final void k() {
        by9 by9Var;
        boolean z;
        int i;
        if (this.W != null && !this.a0 && this.Q != null && (by9Var = this.S) != null) {
            int i2 = by9Var.a;
            if (i2 == 5) {
                d();
            } else if (i2 != 3) {
                return;
            }
            cy9 cy9Var = this.Q;
            boolean z2 = this.l0;
            boolean z3 = !z2;
            cy9Var.getClass();
            cy9.v();
            int i3 = cy9Var.b0;
            boolean z4 = false;
            if (i3 == 3 || i3 == 5) {
                cy9Var.m.b("finish requested: state=" + ms9.A(cy9Var.b0) + ", includeAudio=" + z3 + ", durationMs=" + cy9Var.j() + ", trim=" + cy9Var.L + ".." + cy9Var.M);
                cy9Var.C = z3;
                if (cy9Var.b0 == 3) {
                    cy9Var.J = cy9Var.j();
                    cy9Var.B = true;
                    cy9Var.e();
                    cy9Var.i.removeCallbacks(cy9Var.Y);
                    cy9Var.x(7);
                    boolean Y = cy9Var.l.Y();
                    cy9Var.F = Y;
                    if (!Y) {
                        cy9Var.h(new IllegalStateException("Unable to stop the camera segment"));
                    }
                } else {
                    cy9Var.t();
                    cy9Var.x(7);
                    if (!cy9Var.l() && !z2) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (cy9Var.l()) {
                        i = 1;
                    } else {
                        i = 2;
                    }
                    cy9Var.j.execute(new ox9(cy9Var, cy9Var.V, z, cy9Var.W, z3, i, cy9Var.U));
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
            this.d0.addUpdateListener(new xw5(this, (byte) 1));
            this.d0.start();
        }
    }

    public final void m() {
        j();
        cx5 cx5Var = this.w;
        cx5Var.setTranslationX(0.0f);
        this.z0 = 0.0f;
        cx5Var.setTranslationY(0.0f + this.y0);
        cx5Var.setImageReceiver(null);
        MediaController.y().Z();
    }

    public final void n(boolean z) {
        if (!this.p0) {
            return;
        }
        this.p0 = false;
        ax5 ax5Var = this.F;
        ax5Var.animate().cancel();
        if (z) {
            ax5Var.animate().alpha(0.0f).setDuration(120L).setInterpolator(new DecelerateInterpolator()).start();
        } else {
            ax5Var.setAlpha(0.0f);
        }
    }

    public final void o() {
        if (!this.o0) {
            return;
        }
        this.o0 = false;
        ax5 ax5Var = this.F;
        ax5Var.invalidate();
        ax5Var.animate().cancel();
        ax5Var.animate().alpha(0.0f).setDuration(120L).setInterpolator(new DecelerateInterpolator()).start();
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
            cx5 cx5Var = this.w;
            cx5Var.getLayoutParams().width = bm.M(28.0f) + i3;
            cx5Var.getLayoutParams().height = bm.M(28.0f) + i3;
            ((FrameLayout.LayoutParams) this.J.getLayoutParams()).topMargin = (i3 / 2) - bm.M(24.0f);
        }
        super.onMeasure(i, i2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
        mo4 mo4Var = this.K;
        mo4Var.b.measure(makeMeasureSpec, makeMeasureSpec2);
        mo4Var.c.measure(makeMeasureSpec, makeMeasureSpec2);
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
        cy9 cy9Var;
        by9 by9Var;
        super.onWindowVisibilityChanged(i);
        if (i != 0 && (cy9Var = this.Q) != null && (by9Var = this.S) != null) {
            if (by9Var.a == 3) {
                r();
            } else if (by9Var.e) {
                cy9Var.p();
            }
        }
    }

    public final boolean p() {
        cy9 cy9Var;
        if (this.W != null && this.a0 && (cy9Var = this.Q) != null) {
            cy9.v();
            int i = cy9Var.b0;
            new by9(i, cy9Var.J, cy9Var.K, cy9Var.r, cy9Var.A, cy9Var.z, cy9Var.x);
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
            zf4.b("RoundVideo camera flip completed: elapsedMs=" + getCameraFlipElapsedMs());
            z();
        }
    }

    public final void r() {
        by9 by9Var;
        if (this.Q != null && (by9Var = this.S) != null && by9Var.a == 3) {
            s(2);
            this.Q.q();
        }
    }

    public final void s(int i) {
        if (this.k0 && i == 2) {
            return;
        }
        this.k0 = true;
        ov7.f(this.h).k(ov7.p2, Integer.valueOf(this.n), Integer.valueOf(i));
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
        cx5 cx5Var = this.w;
        cx5Var.setAlpha(0.0f);
        cx5Var.setScaleX(0.1f);
        cx5Var.setScaleY(0.1f);
        cx5Var.setTranslationX(0.0f);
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
            zf4.g(e, true);
        }
    }

    public final void t(boolean z) {
        Bitmap bitmap;
        bx5 bx5Var = this.E;
        if (bx5Var.isAvailable() && (bitmap = bx5Var.getBitmap(180, 180)) != null) {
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
                    ov7.f(this.h).k(ov7.u2, Integer.valueOf(this.n), Boolean.TRUE, Integer.valueOf((int) currentDurationMs));
                    f(false);
                    return;
                }
                if (this.S.a == 3) {
                    s(5);
                }
                this.j0 = false;
                this.W = new dx5(i2, i3, j, j2, z);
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
        ax5 ax5Var = this.F;
        if (!this.o0) {
            if (this.w0 == null) {
                try {
                    this.w0 = BitmapFactory.decodeFile(new File(org.telegram.messenger.a.h(), "icthumb.jpg").getAbsolutePath());
                } catch (Throwable unused) {
                }
            }
            Bitmap bitmap = this.w0;
            if (bitmap != null) {
                ax5Var.setImageBitmap(bitmap);
            } else {
                ax5Var.setImageResource(2131231498);
            }
            this.o0 = true;
            ax5Var.animate().cancel();
            ax5Var.setAlpha(1.0f);
            ax5Var.invalidate();
        }
        this.U = new eub(this.h, this.r);
        this.R = (ay9) isd.b.a();
        tx9 tx9Var = new tx9(getContext(), this.E);
        tx9Var.c = new File(org.telegram.messenger.a.h(), "cache");
        tx9Var.d = (vx9) isd.g.a();
        tx9Var.e = this.R;
        tx9Var.h = isd.e.a();
        tx9Var.f = (wx9) isd.c.a();
        tx9Var.g = (xx9) isd.d.a();
        tx9Var.i = isd.f.a();
        tx9Var.j = this.r;
        ul4 ul4Var = this.M0;
        tx9Var.k = ul4Var;
        eub eubVar = this.U;
        tx9Var.l = eubVar;
        tx9Var.m = new x55(this, (byte) 13);
        if (tx9Var.d != null) {
            if (tx9Var.e != null) {
                if (tx9Var.h > 0) {
                    if (tx9Var.f != null) {
                        if (tx9Var.g != null) {
                            if (ul4Var != null) {
                                if (eubVar != null) {
                                    this.Q = new cy9(tx9Var);
                                    MediaController.y().W(true);
                                    cy9 cy9Var = this.Q;
                                    cy9Var.getClass();
                                    cy9.v();
                                    if (cy9Var.b0 == 1) {
                                        try {
                                            cy9Var.m.b("start requested");
                                            cy9Var.c(true);
                                            cy9Var.x(2);
                                            cy9Var.l.X(cy9Var.V, 0L, cy9Var.s);
                                        } catch (Exception e) {
                                            cy9Var.h(e);
                                        }
                                    }
                                    w(true);
                                    return;
                                }
                                irb.b("Output listener is required");
                                return;
                            }
                            irb.b("Session listener is required");
                            return;
                        }
                        irb.b("Frame rate is required");
                        return;
                    }
                    irb.b("Camera resolution is required");
                    return;
                }
                irb.b("Video bitrate is required");
                return;
            }
            irb.b("Output resolution is required");
            return;
        }
        irb.b("Initial camera is required");
    }

    public final void w(boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        ex5 ex5Var = this.a;
        if (ex5Var != null) {
            ((om1) ex5Var).b.Dd.a(z, true);
        }
        AnimatorSet animatorSet = this.c0;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.c0.cancel();
        }
        MediaController.y().n0(z);
        cx5 cx5Var = this.w;
        if (z && !this.n0) {
            cx5Var.setTranslationX(0.0f);
            float measuredHeight = getMeasuredHeight() * 0.5f;
            this.z0 = measuredHeight;
            cx5Var.setTranslationY(measuredHeight + this.y0);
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
        ofFloat.addUpdateListener(new xw5(this, (byte) 0));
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
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(cx5Var, property, f5);
        float f8 = 0.1f;
        if (z) {
            f6 = 1.0f;
        } else {
            f6 = 0.1f;
        }
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(cx5Var, View.SCALE_X, f6);
        if (z) {
            f8 = 1.0f;
        }
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(cx5Var, View.SCALE_Y, f8);
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(cx5Var, View.TRANSLATION_X, f);
        if (this.l0 && z) {
            f7 = 1.0f;
        } else {
            f7 = 0.0f;
        }
        animatorSet2.playTogether(ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ObjectAnimator.ofFloat(this.J, property, f7), ofFloat);
        this.c0.setDuration(180L);
        this.c0.setInterpolator(new DecelerateInterpolator());
        if (!z) {
            this.c0.addListener(new nx4(this, (byte) 12));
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
        ov7.e().k(ov7.m1, 512);
    }

    public final void y() {
        by9 by9Var;
        cy9 cy9Var = this.Q;
        if (cy9Var != null && (by9Var = this.S) != null) {
            int i = by9Var.a;
            if (i == 3) {
                r();
            } else if (i == 5) {
                cy9.v();
                if (cy9Var.b0 == 5 && cy9Var.M - cy9Var.L < cy9Var.r) {
                    cy9Var.R++;
                    cy9Var.E = false;
                    cy9Var.m.b("resume requested: trim=" + cy9Var.L + ".." + cy9Var.M + ", sourceDurationMs=" + cy9Var.J);
                    cy9Var.t();
                    cy9Var.x(6);
                    cy9Var.j.execute(new fh7(cy9Var, cy9Var.l(), cy9Var.V, cy9Var.U, cy9Var.W, (byte) 18));
                    this.V = null;
                    this.j0 = true;
                    this.k0 = false;
                }
            }
        }
    }

    public final void z() {
        boolean z;
        ux9 ux9Var;
        by9 by9Var = this.S;
        boolean z2 = false;
        if (by9Var != null && by9Var.a == 3 && !by9Var.f && !this.q0) {
            z = true;
        } else {
            z = false;
        }
        this.H.setEnabled(z);
        if (z && (ux9Var = this.T) != null && ux9Var.b != 1) {
            z2 = true;
        }
        this.I.setEnabled(z2);
        A();
    }
}
