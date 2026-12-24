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
public final class r extends zx5 {
    public static final int N0 = 0;
    public float A0;
    public float B0;
    public int C0;
    public int D0;
    public final rx5 E;
    public boolean E0;
    public final qx5 F;
    public boolean F0;
    public final LinearLayout G;
    public float G0;
    public final lo4 H;
    public int H0;
    public final lo4 I;
    public long I0;
    public final ImageView J;
    public boolean J0;
    public final no4 K;
    public boolean K0;
    public final int[] L;
    public final ox5 L0;
    public final Matrix M;
    public final pr4 M0;
    public final float[] N;
    public final Paint O;
    public final int P;
    public c0a Q;
    public a0a R;
    public b0a S;
    public uz9 T;
    public vwb U;
    public fsc V;
    public tx5 W;
    public boolean a0;
    public boolean b0;
    public AnimatorSet c0;
    public ValueAnimator d0;
    public ValueAnimator e0;
    public final vx5 f;
    public final cd9 f0;
    public cd9 g0;
    public final int h;
    public cd9 h0;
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
    public final sx5 w;
    public Bitmap w0;
    public final gz9 x;
    public long x0;
    public final FrameLayout y;
    public float y0;
    public float z0;

    public r(Context context, vx5 vx5Var, k0c k0cVar, boolean z) {
        super(context);
        float f;
        this.h = znc.t0;
        this.L = new int[2];
        this.M = new Matrix();
        this.N = new float[9];
        this.O = new Paint(3);
        this.C0 = -1;
        this.D0 = -1;
        this.G0 = Float.NaN;
        this.L0 = new ox5(this, (byte) 0);
        this.M0 = new pr4(this, (byte) 9);
        this.f = vx5Var;
        this.n = vx5Var.getClassGuid();
        this.r = vx5Var.z();
        this.s = vx5Var.getFragmentView();
        setWillNotDraw(false);
        no4 no4Var = new no4(context, null, this, null);
        this.K = no4Var;
        no4Var.o = 0.5f;
        no4Var.n = no4.f(0.5f);
        no4Var.g();
        addView(no4Var.b, o6f.e(-1, -1, 119));
        sx5 sx5Var = new sx5(this, context);
        this.w = sx5Var;
        gz9 gz9Var = new gz9(context);
        this.x = gz9Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.y = frameLayout;
        rx5 rx5Var = new rx5((byte) 0, context, this);
        rx5Var.setOpaque(true);
        rx5Var.setClickable(true);
        rx5Var.setCameraDistance(bm.M(8000.0f));
        rx5Var.setOutlineProvider(new sj((byte) 6));
        rx5Var.setClipToOutline(true);
        this.E = rx5Var;
        frameLayout.addView(rx5Var, o6f.e(-1, -1, 119));
        Paint paint = new Paint(1);
        paint.setColor(671088640);
        qx5 qx5Var = new qx5(this, context, paint);
        this.F = qx5Var;
        qx5Var.setOutlineProvider(new sj((byte) 5));
        qx5Var.setClipToOutline(true);
        frameLayout.addView(qx5Var, o6f.e(-1, -1, 119));
        gz9Var.addView(frameLayout, o6f.d(-1, -1.0f, 119, 14.0f, 14.0f, 14.0f, 14.0f));
        sx5Var.addView(gz9Var, o6f.e(-1, -1, 119));
        int i = bm.v;
        addView(sx5Var, new FrameLayout.LayoutParams(i, i, 17));
        addView(no4Var.c, o6f.e(-1, -1, 119));
        LinearLayout linearLayout = new LinearLayout(context);
        this.G = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setPadding(bm.M(6.0f), bm.M(6.0f), bm.M(6.0f), bm.M(6.0f));
        addView(linearLayout, o6f.d(-2, 56.0f, 83, 1.0f, 0.0f, 0.0f, 0.0f));
        ?? imageView = new ImageView(context);
        this.H = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setContentDescription(wi6.M0(2131754747, null));
        linearLayout.addView((View) imageView, o6f.o(44, 44));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final r b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                b0a b0aVar;
                uz9 uz9Var;
                b0a b0aVar2;
                int i2;
                byte b = r2;
                boolean z2 = true;
                r rVar = this.b;
                switch (b) {
                    case 0:
                        c0a c0aVar = rVar.Q;
                        if (c0aVar != null && (b0aVar = rVar.S) != null && (uz9Var = rVar.T) != null && b0aVar.a == 3 && !b0aVar.f && !rVar.q0) {
                            vz9 vz9Var = uz9Var.a;
                            vz9 vz9Var2 = vz9.a;
                            if (vz9Var == vz9Var2) {
                                vz9Var2 = vz9.b;
                            }
                            c0aVar.getClass();
                            c0a.v();
                            int i3 = c0aVar.b0;
                            if (i3 != 7 && i3 != 8 && i3 != 9 && i3 != 10) {
                                if (c0aVar.s != vz9Var2) {
                                    c0aVar.m.b("camera facing requested: " + c0aVar.s + " -> " + vz9Var2 + ", state=" + nu9.A(c0aVar.b0));
                                    c0aVar.s = vz9Var2;
                                    int i4 = c0aVar.b0;
                                    if (i4 == 3 || i4 == 2) {
                                        c0aVar.e();
                                        ky9 ky9Var = c0aVar.l;
                                        ky9Var.E = vz9Var2;
                                        Handler handler = ky9Var.n;
                                        if (ky9Var.U && handler != null) {
                                            handler.post(new ay9(ky9Var, vz9Var2, (byte) 1));
                                        } else {
                                            z2 = false;
                                        }
                                        c0aVar.z = z2;
                                    }
                                    c0aVar.n();
                                    c0aVar.o();
                                }
                                rVar.f0.I(0);
                                rVar.f0.start();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        c0a c0aVar2 = rVar.Q;
                        if (c0aVar2 != null && (b0aVar2 = rVar.S) != null && rVar.T != null) {
                            boolean z3 = !b0aVar2.g;
                            ky9 ky9Var2 = c0aVar2.l;
                            c0a.v();
                            if (c0aVar2.b0 == 3 && !c0aVar2.z && (i2 = c0aVar2.c0) != 1) {
                                c0aVar2.x = z3;
                                if (i2 == 3) {
                                    c0aVar2.w(z3);
                                    ky9Var2.T(false);
                                } else {
                                    c0aVar2.w(false);
                                    ky9Var2.T(z3);
                                }
                                c0aVar2.o();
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
        linearLayout.addView((View) imageView2, o6f.o(44, 44));
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final r b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                b0a b0aVar;
                uz9 uz9Var;
                b0a b0aVar2;
                int i2;
                byte b = r2;
                boolean z2 = true;
                r rVar = this.b;
                switch (b) {
                    case 0:
                        c0a c0aVar = rVar.Q;
                        if (c0aVar != null && (b0aVar = rVar.S) != null && (uz9Var = rVar.T) != null && b0aVar.a == 3 && !b0aVar.f && !rVar.q0) {
                            vz9 vz9Var = uz9Var.a;
                            vz9 vz9Var2 = vz9.a;
                            if (vz9Var == vz9Var2) {
                                vz9Var2 = vz9.b;
                            }
                            c0aVar.getClass();
                            c0a.v();
                            int i3 = c0aVar.b0;
                            if (i3 != 7 && i3 != 8 && i3 != 9 && i3 != 10) {
                                if (c0aVar.s != vz9Var2) {
                                    c0aVar.m.b("camera facing requested: " + c0aVar.s + " -> " + vz9Var2 + ", state=" + nu9.A(c0aVar.b0));
                                    c0aVar.s = vz9Var2;
                                    int i4 = c0aVar.b0;
                                    if (i4 == 3 || i4 == 2) {
                                        c0aVar.e();
                                        ky9 ky9Var = c0aVar.l;
                                        ky9Var.E = vz9Var2;
                                        Handler handler = ky9Var.n;
                                        if (ky9Var.U && handler != null) {
                                            handler.post(new ay9(ky9Var, vz9Var2, (byte) 1));
                                        } else {
                                            z2 = false;
                                        }
                                        c0aVar.z = z2;
                                    }
                                    c0aVar.n();
                                    c0aVar.o();
                                }
                                rVar.f0.I(0);
                                rVar.f0.start();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        c0a c0aVar2 = rVar.Q;
                        if (c0aVar2 != null && (b0aVar2 = rVar.S) != null && rVar.T != null) {
                            boolean z3 = !b0aVar2.g;
                            ky9 ky9Var2 = c0aVar2.l;
                            c0a.v();
                            if (c0aVar2.b0 == 3 && !c0aVar2.z && (i2 = c0aVar2.c0) != 1) {
                                c0aVar2.x = z3;
                                if (i2 == 3) {
                                    c0aVar2.w(z3);
                                    ky9Var2.T(false);
                                } else {
                                    c0aVar2.w(false);
                                    ky9Var2.T(z3);
                                }
                                c0aVar2.o();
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
        cd9 cd9Var = new cd9(2131624186, M, M);
        this.f0 = cd9Var;
        cd9Var.setCallback(imageView);
        cd9Var.I(cd9Var.e[0] - 1);
        imageView.setImageDrawable(cd9Var);
        A();
        if (!z) {
            no4Var.a(imageView);
            no4Var.a(imageView2);
        } else if (k0cVar != null && !k0cVar.a()) {
            imageView.setInvert(0.6f);
            imageView2.setInvert(0.6f);
        }
        ImageView imageView3 = new ImageView(context);
        this.J = imageView3;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(2131232834);
        imageView3.setAlpha(0.0f);
        addView(imageView3, o6f.e(48, 48, 17));
        rx5Var.setOnTouchListener(new c7(this, (byte) 6));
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
        b0a b0aVar;
        c0a c0aVar = this.Q;
        if (c0aVar != null && (b0aVar = this.S) != null) {
            if (b0aVar.a == 3) {
                return c0aVar.j();
            }
            return b0aVar.b;
        }
        return 0L;
    }

    public void setRecordingUiFrameClockActive(boolean z) {
        ps1 ps1Var;
        if (z != this.J0) {
            this.J0 = z;
            this.I0 = 0L;
            ox5 ox5Var = this.L0;
            if (z) {
                tj2.e().a(30, ox5Var);
            } else {
                tj2.e().h(ox5Var);
            }
            if (this.d != z) {
                this.d = z;
                xx5 xx5Var = this.c;
                if (xx5Var != null && (ps1Var = ((zv1) ((cq6) xx5Var).b).b0) != null) {
                    ps1Var.setRoundVideoUiFrameClockActive(z);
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
        no4 no4Var = this.K;
        if (z) {
            if (Float.isNaN(f)) {
                this.G0 = attributes.screenBrightness;
            }
            attributes.screenBrightness = 1.0f;
            no4Var.c(null);
        } else {
            if (!Float.isNaN(f)) {
                attributes.screenBrightness = this.G0;
                this.G0 = Float.NaN;
            }
            no4Var.d();
        }
        parentActivity.getWindow().setAttributes(attributes);
    }

    public final void A() {
        b0a b0aVar = this.S;
        int i = this.P;
        lo4 lo4Var = this.I;
        if (b0aVar != null && b0aVar.g) {
            if (this.h0 == null) {
                cd9 cd9Var = new cd9(2131624184, i, i);
                this.h0 = cd9Var;
                cd9Var.setCallback(lo4Var);
            }
            lo4Var.setImageDrawable(this.h0);
            return;
        }
        if (this.g0 == null) {
            cd9 cd9Var2 = new cd9(2131624185, i, i);
            this.g0 = cd9Var2;
            cd9Var2.setCallback(lo4Var);
        }
        lo4Var.setImageDrawable(this.g0);
    }

    public final void B() {
        ps1 ps1Var;
        b0a b0aVar = this.S;
        if (b0aVar != null) {
            long j = b0aVar.d;
            if (b0aVar.a == 3) {
                long min = Math.min(j, (SystemClock.elapsedRealtime() + b0aVar.b) - b0aVar.c);
                this.x0 = min;
                this.x.setProgress(((float) min) / ((float) j));
                xx5 xx5Var = this.c;
                if (xx5Var != null && (ps1Var = ((zv1) ((cq6) xx5Var).b).b0) != null && ps1Var.Y1) {
                    ps1Var.X1 = min;
                    e02 e02Var = ps1Var.Z0;
                    if (e02Var != null && e02Var.r) {
                        e02Var.h = min;
                        e02Var.invalidate();
                    }
                    zz1 zz1Var = ps1Var.a2;
                    if (zz1Var != null && zz1Var.f) {
                        if (!zz1Var.e) {
                            long j2 = zz1Var.h;
                            if (j2 >= 0) {
                                if (!zz1Var.c) {
                                    zz1Var.a = zz1.a(Math.max(0L, min - j2));
                                }
                                zz1Var.invalidate();
                            }
                        }
                        zz1Var.h = min;
                        zz1Var.a = 1.0f;
                        zz1Var.invalidate();
                    }
                    ChatActivityEnterView.SlideTextView slideTextView = ps1Var.Z1;
                    if (slideTextView != null && slideTextView.H && slideTextView.n != 1.0f) {
                        slideTextView.invalidate();
                    }
                }
            }
        }
    }

    public final void d() {
        b0a b0aVar;
        fsc fscVar;
        if (this.Q != null && (b0aVar = this.S) != null && (fscVar = this.V) != null) {
            long j = b0aVar.b;
            long max = Math.max(0L, fscVar.a);
            long j2 = this.V.b;
            if (j2 >= 0) {
                j = Math.min(j, j2);
            }
            c0a c0aVar = this.Q;
            c0aVar.getClass();
            c0a.v();
            if (c0aVar.b0 == 5) {
                long max2 = Math.max(0L, Math.min(c0aVar.J, max));
                long max3 = Math.max(max2, Math.min(c0aVar.J, j));
                if (max3 - max2 >= Math.min(800L, c0aVar.J)) {
                    c0aVar.L = max2;
                    c0aVar.M = max3;
                    o94 o94Var = c0aVar.X;
                    if (o94Var != null) {
                        o94Var.k1(max2);
                    }
                    c0aVar.d.getClass();
                    c0aVar.o();
                }
            }
        }
    }

    public final Bitmap e(Bitmap bitmap) {
        rx5 rx5Var = this.E;
        if (rx5Var.getWidth() > 0 && rx5Var.getHeight() > 0) {
            Matrix matrix = this.M;
            rx5Var.getTransform(matrix);
            if (!matrix.isIdentity()) {
                float[] fArr = this.N;
                matrix.getValues(fArr);
                float width = bitmap.getWidth() / rx5Var.getWidth();
                float height = bitmap.getHeight() / rx5Var.getHeight();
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
        c0a c0aVar;
        int i;
        if (!p() && (c0aVar = this.Q) != null && c0aVar.a()) {
            this.W = null;
            if (z) {
                i = 0;
            } else {
                i = 6;
            }
            s(i);
            vwb vwbVar = this.U;
            if (vwbVar != null) {
                vwbVar.d(true);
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
    public wx5 getCameraContainer() {
        return this.w;
    }

    @Override
    public RectF getCameraRect() {
        rx5 rx5Var = this.E;
        int[] iArr = this.L;
        rx5Var.getLocationOnScreen(iArr);
        int i = iArr[0];
        return new RectF(i, iArr[1], rx5Var.getWidth() + i, rx5Var.getHeight() + iArr[1]);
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
        b0a b0aVar;
        if (this.Q != null && (b0aVar = this.S) != null && b0aVar.a == 5) {
            d();
            if (i == 0) {
                this.Q.r();
            } else if (i == 1) {
                this.Q.p();
            } else if (i == 2) {
                c0a c0aVar = this.Q;
                long j = f * ((float) this.S.b);
                c0aVar.getClass();
                c0a.v();
                if (c0aVar.b0 == 5 && c0aVar.X != null) {
                    long j2 = c0aVar.L;
                    c0aVar.X.k1(Math.max(j2, Math.min(Math.max(j2, c0aVar.M - 1), j)));
                    c0aVar.d.getClass();
                }
            }
        }
    }

    public final fsc i(File file, long j, uwb uwbVar) {
        long j2;
        byte b;
        short s;
        xz9 xz9Var;
        fsc fscVar = new fsc();
        fscVar.a = -1L;
        fscVar.b = -1L;
        fscVar.r = j;
        if (uwbVar == null) {
            j2 = file.length();
        } else {
            j2 = uwbVar.a;
        }
        fscVar.q = Math.max(1L, j2);
        fscVar.s = true;
        c0a c0aVar = this.Q;
        if (c0aVar != null && (xz9Var = c0aVar.v) != null) {
            b = xz9Var.a;
        } else {
            b = 30;
        }
        fscVar.n = b;
        a0a a0aVar = this.R;
        if (a0aVar == null) {
            s = 480;
        } else {
            s = a0aVar.a;
        }
        fscVar.h = s;
        fscVar.k = s;
        fscVar.i = s;
        fscVar.l = s;
        fscVar.o = file.getAbsolutePath();
        if (uwbVar != null) {
            fscVar.w = uwbVar.b;
            fscVar.x = uwbVar.c;
            fscVar.y = uwbVar.d;
            fscVar.z = uwbVar.e;
        }
        return fscVar;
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
            c0a c0aVar = this.Q;
            if (c0aVar != null) {
                c0aVar.s();
                this.Q = null;
            }
        }
        vwb vwbVar = this.U;
        if (vwbVar != null && !this.b0) {
            vwbVar.d(!this.m0);
            this.U = null;
        }
        setScreenFlashEnabled(false);
        MediaController.y().W(false);
        x();
    }

    public final void k() {
        b0a b0aVar;
        boolean z;
        int i;
        if (this.W != null && !this.a0 && this.Q != null && (b0aVar = this.S) != null) {
            int i2 = b0aVar.a;
            if (i2 == 5) {
                d();
            } else if (i2 != 3) {
                return;
            }
            c0a c0aVar = this.Q;
            boolean z2 = this.l0;
            boolean z3 = !z2;
            c0aVar.getClass();
            c0a.v();
            int i3 = c0aVar.b0;
            boolean z4 = false;
            if (i3 == 3 || i3 == 5) {
                c0aVar.m.b("finish requested: state=" + nu9.A(c0aVar.b0) + ", includeAudio=" + z3 + ", durationMs=" + c0aVar.j() + ", trim=" + c0aVar.L + ".." + c0aVar.M);
                c0aVar.C = z3;
                if (c0aVar.b0 == 3) {
                    c0aVar.J = c0aVar.j();
                    c0aVar.B = true;
                    c0aVar.e();
                    c0aVar.i.removeCallbacks(c0aVar.Y);
                    c0aVar.x(7);
                    boolean Y = c0aVar.l.Y();
                    c0aVar.F = Y;
                    if (!Y) {
                        c0aVar.h(new IllegalStateException("Unable to stop the camera segment"));
                    }
                } else {
                    c0aVar.t();
                    c0aVar.x(7);
                    if (!c0aVar.l() && !z2) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (c0aVar.l()) {
                        i = 1;
                    } else {
                        i = 2;
                    }
                    c0aVar.j.execute(new st7(c0aVar, c0aVar.V, z, c0aVar.W, z3, i, c0aVar.U));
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
            this.d0.addUpdateListener(new nx5(this, (byte) 1));
            this.d0.start();
        }
    }

    public final void m() {
        j();
        sx5 sx5Var = this.w;
        sx5Var.setTranslationX(0.0f);
        this.z0 = 0.0f;
        sx5Var.setTranslationY(0.0f + this.y0);
        sx5Var.setImageReceiver(null);
        MediaController.y().Z();
    }

    public final void n(boolean z) {
        if (!this.p0) {
            return;
        }
        this.p0 = false;
        qx5 qx5Var = this.F;
        qx5Var.animate().cancel();
        if (z) {
            qx5Var.animate().alpha(0.0f).setDuration(120L).setInterpolator(new DecelerateInterpolator()).start();
        } else {
            qx5Var.setAlpha(0.0f);
        }
    }

    public final void o() {
        if (!this.o0) {
            return;
        }
        this.o0 = false;
        qx5 qx5Var = this.F;
        qx5Var.invalidate();
        qx5Var.animate().cancel();
        qx5Var.animate().alpha(0.0f).setDuration(120L).setInterpolator(new DecelerateInterpolator()).start();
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
            sx5 sx5Var = this.w;
            sx5Var.getLayoutParams().width = bm.M(28.0f) + i3;
            sx5Var.getLayoutParams().height = bm.M(28.0f) + i3;
            ((FrameLayout.LayoutParams) this.J.getLayoutParams()).topMargin = (i3 / 2) - bm.M(24.0f);
        }
        super.onMeasure(i, i2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
        no4 no4Var = this.K;
        no4Var.b.measure(makeMeasureSpec, makeMeasureSpec2);
        no4Var.c.measure(makeMeasureSpec, makeMeasureSpec2);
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
        c0a c0aVar;
        b0a b0aVar;
        super.onWindowVisibilityChanged(i);
        if (i != 0 && (c0aVar = this.Q) != null && (b0aVar = this.S) != null) {
            if (b0aVar.a == 3) {
                r();
            } else if (b0aVar.e) {
                c0aVar.p();
            }
        }
    }

    public final boolean p() {
        c0a c0aVar;
        if (this.W != null && this.a0 && (c0aVar = this.Q) != null) {
            c0a.v();
            int i = c0aVar.b0;
            new b0a(i, c0aVar.J, c0aVar.K, c0aVar.r, c0aVar.A, c0aVar.z, c0aVar.x);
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
        b0a b0aVar;
        if (this.Q != null && (b0aVar = this.S) != null && b0aVar.a == 3) {
            s(2);
            this.Q.q();
        }
    }

    public final void s(int i) {
        if (this.k0 && i == 2) {
            return;
        }
        this.k0 = true;
        xw7.f(this.h).k(xw7.p2, Integer.valueOf(this.n), Integer.valueOf(i));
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
        sx5 sx5Var = this.w;
        sx5Var.setAlpha(0.0f);
        sx5Var.setScaleX(0.1f);
        sx5Var.setScaleY(0.1f);
        sx5Var.setTranslationX(0.0f);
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
        rx5 rx5Var = this.E;
        if (rx5Var.isAvailable() && (bitmap = rx5Var.getBitmap(180, 180)) != null) {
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
                    xw7.f(this.h).k(xw7.u2, Integer.valueOf(this.n), Boolean.TRUE, Integer.valueOf((int) currentDurationMs));
                    f(false);
                    return;
                }
                if (this.S.a == 3) {
                    s(5);
                }
                this.j0 = false;
                this.W = new tx5(i2, i3, j, j2, z);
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
        qx5 qx5Var = this.F;
        if (!this.o0) {
            if (this.w0 == null) {
                try {
                    this.w0 = BitmapFactory.decodeFile(new File(org.telegram.messenger.a.h(), "icthumb.jpg").getAbsolutePath());
                } catch (Throwable unused) {
                }
            }
            Bitmap bitmap = this.w0;
            if (bitmap != null) {
                qx5Var.setImageBitmap(bitmap);
            } else {
                qx5Var.setImageResource(2131231500);
            }
            this.o0 = true;
            qx5Var.animate().cancel();
            qx5Var.setAlpha(1.0f);
            qx5Var.invalidate();
        }
        this.U = new vwb(this.h, this.r);
        this.R = (a0a) ewd.b.a();
        tz9 tz9Var = new tz9(getContext(), this.E);
        tz9Var.c = new File(org.telegram.messenger.a.h(), "cache");
        tz9Var.d = (vz9) ewd.g.a();
        tz9Var.e = this.R;
        tz9Var.h = ewd.e.a();
        tz9Var.f = (wz9) ewd.c.a();
        tz9Var.g = (xz9) ewd.d.a();
        tz9Var.i = ewd.f.a();
        tz9Var.j = this.r;
        pr4 pr4Var = this.M0;
        tz9Var.k = pr4Var;
        vwb vwbVar = this.U;
        tz9Var.l = vwbVar;
        tz9Var.m = new c45(this, (byte) 14);
        if (tz9Var.d != null) {
            if (tz9Var.e != null) {
                if (tz9Var.h > 0) {
                    if (tz9Var.f != null) {
                        if (tz9Var.g != null) {
                            if (pr4Var != null) {
                                if (vwbVar != null) {
                                    this.Q = new c0a(tz9Var);
                                    MediaController.y().W(true);
                                    c0a c0aVar = this.Q;
                                    c0aVar.getClass();
                                    c0a.v();
                                    if (c0aVar.b0 == 1) {
                                        try {
                                            c0aVar.m.b("start requested");
                                            c0aVar.c(true);
                                            c0aVar.x(2);
                                            c0aVar.l.X(c0aVar.V, 0L, c0aVar.s);
                                        } catch (Exception e) {
                                            c0aVar.h(e);
                                        }
                                    }
                                    w(true);
                                    return;
                                }
                                cub.b("Output listener is required");
                                return;
                            }
                            cub.b("Session listener is required");
                            return;
                        }
                        cub.b("Frame rate is required");
                        return;
                    }
                    cub.b("Camera resolution is required");
                    return;
                }
                cub.b("Video bitrate is required");
                return;
            }
            cub.b("Output resolution is required");
            return;
        }
        cub.b("Initial camera is required");
    }

    public final void w(boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        ux5 ux5Var = this.a;
        if (ux5Var != null) {
            ((km1) ux5Var).b.Gd.a(z, true);
        }
        AnimatorSet animatorSet = this.c0;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.c0.cancel();
        }
        MediaController.y().n0(z);
        sx5 sx5Var = this.w;
        if (z && !this.n0) {
            sx5Var.setTranslationX(0.0f);
            float measuredHeight = getMeasuredHeight() * 0.5f;
            this.z0 = measuredHeight;
            sx5Var.setTranslationY(measuredHeight + this.y0);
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
        ofFloat.addUpdateListener(new nx5(this, (byte) 0));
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
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(sx5Var, property, f5);
        float f8 = 0.1f;
        if (z) {
            f6 = 1.0f;
        } else {
            f6 = 0.1f;
        }
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(sx5Var, View.SCALE_X, f6);
        if (z) {
            f8 = 1.0f;
        }
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(sx5Var, View.SCALE_Y, f8);
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(sx5Var, View.TRANSLATION_X, f);
        if (this.l0 && z) {
            f7 = 1.0f;
        } else {
            f7 = 0.0f;
        }
        animatorSet2.playTogether(ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ObjectAnimator.ofFloat(this.J, property, f7), ofFloat);
        this.c0.setDuration(180L);
        this.c0.setInterpolator(new DecelerateInterpolator());
        if (!z) {
            this.c0.addListener(new xx4(this, (byte) 12));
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
        xw7.e().k(xw7.m1, 512);
    }

    public final void y() {
        b0a b0aVar;
        c0a c0aVar = this.Q;
        if (c0aVar != null && (b0aVar = this.S) != null) {
            int i = b0aVar.a;
            if (i == 3) {
                r();
            } else if (i == 5) {
                c0a.v();
                if (c0aVar.b0 == 5 && c0aVar.M - c0aVar.L < c0aVar.r) {
                    c0aVar.R++;
                    c0aVar.E = false;
                    c0aVar.m.b("resume requested: trim=" + c0aVar.L + ".." + c0aVar.M + ", sourceDurationMs=" + c0aVar.J);
                    c0aVar.t();
                    c0aVar.x(6);
                    c0aVar.j.execute(new oi7(c0aVar, c0aVar.l(), c0aVar.V, c0aVar.U, c0aVar.W, (byte) 18));
                    this.V = null;
                    this.j0 = true;
                    this.k0 = false;
                }
            }
        }
    }

    public final void z() {
        boolean z;
        uz9 uz9Var;
        b0a b0aVar = this.S;
        boolean z2 = false;
        if (b0aVar != null && b0aVar.a == 3 && !b0aVar.f && !this.q0) {
            z = true;
        } else {
            z = false;
        }
        this.H.setEnabled(z);
        if (z && (uz9Var = this.T) != null && uz9Var.b != 1) {
            z2 = true;
        }
        this.I.setEnabled(z2);
        A();
    }
}
