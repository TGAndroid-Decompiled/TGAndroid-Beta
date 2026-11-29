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
public final class r extends xs5 {
    public static final int N0 = 0;
    public float A0;
    public float B0;
    public int C0;
    public int D0;
    public final ps5 E;
    public boolean E0;
    public final os5 F;
    public boolean F0;
    public final LinearLayout G;
    public float G0;
    public final tl4 H;
    public int H0;
    public final tl4 I;
    public long I0;
    public final ImageView J;
    public boolean J0;
    public final vl4 K;
    public boolean K0;
    public final int[] L;
    public final ms5 L0;
    public final Matrix M;
    public final dj4 M0;
    public final float[] N;
    public final Paint O;
    public final int P;
    public bs9 Q;
    public zr9 R;
    public as9 S;
    public tr9 T;
    public inb U;
    public qhc V;
    public rs5 W;
    public boolean a0;
    public boolean b0;
    public AnimatorSet c0;
    public ValueAnimator d0;
    public ValueAnimator e0;
    public final ts5 f;
    public final q49 f0;
    public q49 g0;
    public final int h;
    public q49 h0;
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
    public final qs5 w;
    public Bitmap w0;
    public final er9 x;
    public long x0;
    public final FrameLayout y;
    public float y0;
    public float z0;

    public r(Context context, ts5 ts5Var, wqb wqbVar, boolean z) {
        super(context);
        float f;
        this.h = aec.t0;
        this.L = new int[2];
        this.M = new Matrix();
        this.N = new float[9];
        this.O = new Paint(3);
        this.C0 = -1;
        this.D0 = -1;
        this.G0 = Float.NaN;
        this.L0 = new ms5(this, (byte) 0);
        this.M0 = new dj4(this, (byte) 9);
        this.f = ts5Var;
        this.n = ts5Var.getClassGuid();
        this.r = ts5Var.x();
        this.s = ts5Var.getFragmentView();
        setWillNotDraw(false);
        vl4 vl4Var = new vl4(context, null, this, null);
        this.K = vl4Var;
        vl4Var.o = 0.5f;
        vl4Var.n = vl4.f(0.5f);
        vl4Var.g();
        addView(vl4Var.b, dve.e(-1, -1, 119));
        qs5 qs5Var = new qs5(this, context);
        this.w = qs5Var;
        er9 er9Var = new er9(context);
        this.x = er9Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.y = frameLayout;
        ps5 ps5Var = new ps5((byte) 0, context, this);
        ps5Var.setOpaque(true);
        ps5Var.setClickable(true);
        ps5Var.setCameraDistance(hm.L(8000.0f));
        ps5Var.setOutlineProvider(new yj((byte) 6));
        ps5Var.setClipToOutline(true);
        this.E = ps5Var;
        frameLayout.addView(ps5Var, dve.e(-1, -1, 119));
        Paint paint = new Paint(1);
        paint.setColor(671088640);
        os5 os5Var = new os5(this, context, paint);
        this.F = os5Var;
        os5Var.setOutlineProvider(new yj((byte) 5));
        os5Var.setClipToOutline(true);
        frameLayout.addView(os5Var, dve.e(-1, -1, 119));
        er9Var.addView(frameLayout, dve.d(-1, -1.0f, 119, 14.0f, 14.0f, 14.0f, 14.0f));
        qs5Var.addView(er9Var, dve.e(-1, -1, 119));
        int i = hm.v;
        addView(qs5Var, new FrameLayout.LayoutParams(i, i, 17));
        addView(vl4Var.c, dve.e(-1, -1, 119));
        LinearLayout linearLayout = new LinearLayout(context);
        this.G = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setPadding(hm.L(6.0f), hm.L(6.0f), hm.L(6.0f), hm.L(6.0f));
        addView(linearLayout, dve.d(-2, 56.0f, 83, 1.0f, 0.0f, 0.0f, 0.0f));
        ?? imageView = new ImageView(context);
        this.H = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setContentDescription(nd6.M0(2131754747, null));
        linearLayout.addView((View) imageView, dve.o(44, 44));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final r b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                as9 as9Var;
                tr9 tr9Var;
                as9 as9Var2;
                int i2;
                byte b = r2;
                boolean z2 = true;
                r rVar = this.b;
                switch (b) {
                    case 0:
                        bs9 bs9Var = rVar.Q;
                        if (bs9Var != null && (as9Var = rVar.S) != null && (tr9Var = rVar.T) != null && as9Var.a == 3 && !as9Var.f && !rVar.q0) {
                            ur9 ur9Var = tr9Var.a;
                            ur9 ur9Var2 = ur9.a;
                            if (ur9Var == ur9Var2) {
                                ur9Var2 = ur9.b;
                            }
                            bs9Var.getClass();
                            bs9.v();
                            int i3 = bs9Var.b0;
                            if (i3 != 7 && i3 != 8 && i3 != 9 && i3 != 10) {
                                if (bs9Var.s != ur9Var2) {
                                    bs9Var.m.b("camera facing requested: " + bs9Var.s + " -> " + ur9Var2 + ", state=" + mk9.A(bs9Var.b0));
                                    bs9Var.s = ur9Var2;
                                    int i4 = bs9Var.b0;
                                    if (i4 == 3 || i4 == 2) {
                                        bs9Var.e();
                                        iq9 iq9Var = bs9Var.l;
                                        iq9Var.E = ur9Var2;
                                        Handler handler = iq9Var.n;
                                        if (iq9Var.U && handler != null) {
                                            handler.post(new op9(iq9Var, ur9Var2, (byte) 2));
                                        } else {
                                            z2 = false;
                                        }
                                        bs9Var.z = z2;
                                    }
                                    bs9Var.n();
                                    bs9Var.o();
                                }
                                rVar.f0.H(0);
                                rVar.f0.start();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        bs9 bs9Var2 = rVar.Q;
                        if (bs9Var2 != null && (as9Var2 = rVar.S) != null && rVar.T != null) {
                            boolean z3 = !as9Var2.g;
                            iq9 iq9Var2 = bs9Var2.l;
                            bs9.v();
                            if (bs9Var2.b0 == 3 && !bs9Var2.z && (i2 = bs9Var2.c0) != 1) {
                                bs9Var2.x = z3;
                                if (i2 == 3) {
                                    bs9Var2.w(z3);
                                    iq9Var2.S(false);
                                } else {
                                    bs9Var2.w(false);
                                    iq9Var2.S(z3);
                                }
                                bs9Var2.o();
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
        linearLayout.addView((View) imageView2, dve.o(44, 44));
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final r b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                as9 as9Var;
                tr9 tr9Var;
                as9 as9Var2;
                int i2;
                byte b = r2;
                boolean z2 = true;
                r rVar = this.b;
                switch (b) {
                    case 0:
                        bs9 bs9Var = rVar.Q;
                        if (bs9Var != null && (as9Var = rVar.S) != null && (tr9Var = rVar.T) != null && as9Var.a == 3 && !as9Var.f && !rVar.q0) {
                            ur9 ur9Var = tr9Var.a;
                            ur9 ur9Var2 = ur9.a;
                            if (ur9Var == ur9Var2) {
                                ur9Var2 = ur9.b;
                            }
                            bs9Var.getClass();
                            bs9.v();
                            int i3 = bs9Var.b0;
                            if (i3 != 7 && i3 != 8 && i3 != 9 && i3 != 10) {
                                if (bs9Var.s != ur9Var2) {
                                    bs9Var.m.b("camera facing requested: " + bs9Var.s + " -> " + ur9Var2 + ", state=" + mk9.A(bs9Var.b0));
                                    bs9Var.s = ur9Var2;
                                    int i4 = bs9Var.b0;
                                    if (i4 == 3 || i4 == 2) {
                                        bs9Var.e();
                                        iq9 iq9Var = bs9Var.l;
                                        iq9Var.E = ur9Var2;
                                        Handler handler = iq9Var.n;
                                        if (iq9Var.U && handler != null) {
                                            handler.post(new op9(iq9Var, ur9Var2, (byte) 2));
                                        } else {
                                            z2 = false;
                                        }
                                        bs9Var.z = z2;
                                    }
                                    bs9Var.n();
                                    bs9Var.o();
                                }
                                rVar.f0.H(0);
                                rVar.f0.start();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        bs9 bs9Var2 = rVar.Q;
                        if (bs9Var2 != null && (as9Var2 = rVar.S) != null && rVar.T != null) {
                            boolean z3 = !as9Var2.g;
                            iq9 iq9Var2 = bs9Var2.l;
                            bs9.v();
                            if (bs9Var2.b0 == 3 && !bs9Var2.z && (i2 = bs9Var2.c0) != 1) {
                                bs9Var2.x = z3;
                                if (i2 == 3) {
                                    bs9Var2.w(z3);
                                    iq9Var2.S(false);
                                } else {
                                    bs9Var2.w(false);
                                    iq9Var2.S(z3);
                                }
                                bs9Var2.o();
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
        int L = hm.L(f);
        this.P = L;
        q49 q49Var = new q49(2131624182, L, L);
        this.f0 = q49Var;
        q49Var.setCallback(imageView);
        q49Var.H(q49Var.e[0] - 1);
        imageView.setImageDrawable(q49Var);
        A();
        if (!z) {
            vl4Var.a(imageView);
            vl4Var.a(imageView2);
        } else if (wqbVar != null && !wqbVar.a()) {
            imageView.setInvert(0.6f);
            imageView2.setInvert(0.6f);
        }
        ImageView imageView3 = new ImageView(context);
        this.J = imageView3;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(2131232820);
        imageView3.setAlpha(0.0f);
        addView(imageView3, dve.e(48, 48, 17));
        ps5Var.setOnTouchListener(new a7(this, (byte) 6));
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
        as9 as9Var;
        bs9 bs9Var = this.Q;
        if (bs9Var != null && (as9Var = this.S) != null) {
            if (as9Var.a == 3) {
                return bs9Var.j();
            }
            return as9Var.b;
        }
        return 0L;
    }

    public void setRecordingUiFrameClockActive(boolean z) {
        ns1 ns1Var;
        if (z != this.J0) {
            this.J0 = z;
            this.I0 = 0L;
            ms5 ms5Var = this.L0;
            if (z) {
                qi2.d().a(30, ms5Var);
            } else {
                qi2.d().g(ms5Var);
            }
            if (this.d != z) {
                this.d = z;
                vs5 vs5Var = this.c;
                if (vs5Var != null && (ns1Var = ((zv1) ((rk6) vs5Var).b).a0) != null) {
                    ns1Var.setRoundVideoUiFrameClockActive(z);
                }
            }
        }
    }

    public void setScreenFlashEnabled(boolean z) {
        Activity parentActivity = this.f.getParentActivity();
        if (parentActivity == null) {
            parentActivity = hm.W(getContext());
        }
        if (parentActivity == null) {
            return;
        }
        WindowManager.LayoutParams attributes = parentActivity.getWindow().getAttributes();
        float f = this.G0;
        vl4 vl4Var = this.K;
        if (z) {
            if (Float.isNaN(f)) {
                this.G0 = attributes.screenBrightness;
            }
            attributes.screenBrightness = 1.0f;
            vl4Var.c(null);
        } else {
            if (!Float.isNaN(f)) {
                attributes.screenBrightness = this.G0;
                this.G0 = Float.NaN;
            }
            vl4Var.d();
        }
        parentActivity.getWindow().setAttributes(attributes);
    }

    public final void A() {
        as9 as9Var = this.S;
        int i = this.P;
        tl4 tl4Var = this.I;
        if (as9Var != null && as9Var.g) {
            if (this.h0 == null) {
                q49 q49Var = new q49(2131624180, i, i);
                this.h0 = q49Var;
                q49Var.setCallback(tl4Var);
            }
            tl4Var.setImageDrawable(this.h0);
            return;
        }
        if (this.g0 == null) {
            q49 q49Var2 = new q49(2131624181, i, i);
            this.g0 = q49Var2;
            q49Var2.setCallback(tl4Var);
        }
        tl4Var.setImageDrawable(this.g0);
    }

    public final void B() {
        ns1 ns1Var;
        as9 as9Var = this.S;
        if (as9Var != null) {
            long j = as9Var.d;
            if (as9Var.a == 3) {
                long min = Math.min(j, (SystemClock.elapsedRealtime() + as9Var.b) - as9Var.c);
                this.x0 = min;
                this.x.setProgress(((float) min) / ((float) j));
                vs5 vs5Var = this.c;
                if (vs5Var != null && (ns1Var = ((zv1) ((rk6) vs5Var).b).a0) != null && ns1Var.Y1) {
                    ns1Var.X1 = min;
                    d02 d02Var = ns1Var.Z0;
                    if (d02Var != null && d02Var.r) {
                        d02Var.h = min;
                        d02Var.invalidate();
                    }
                    zz1 zz1Var = ns1Var.a2;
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
                    ChatActivityEnterView.SlideTextView slideTextView = ns1Var.Z1;
                    if (slideTextView != null && slideTextView.H && slideTextView.n != 1.0f) {
                        slideTextView.invalidate();
                    }
                }
            }
        }
    }

    public final void d() {
        as9 as9Var;
        qhc qhcVar;
        if (this.Q != null && (as9Var = this.S) != null && (qhcVar = this.V) != null) {
            long j = as9Var.b;
            long max = Math.max(0L, qhcVar.a);
            long j2 = this.V.b;
            if (j2 >= 0) {
                j = Math.min(j, j2);
            }
            bs9 bs9Var = this.Q;
            bs9Var.getClass();
            bs9.v();
            if (bs9Var.b0 == 5) {
                long max2 = Math.max(0L, Math.min(bs9Var.J, max));
                long max3 = Math.max(max2, Math.min(bs9Var.J, j));
                if (max3 - max2 >= Math.min(800L, bs9Var.J)) {
                    bs9Var.L = max2;
                    bs9Var.M = max3;
                    v74 v74Var = bs9Var.X;
                    if (v74Var != null) {
                        v74Var.k1(max2);
                    }
                    bs9Var.d.getClass();
                    bs9Var.o();
                }
            }
        }
    }

    public final Bitmap e(Bitmap bitmap) {
        ps5 ps5Var = this.E;
        if (ps5Var.getWidth() > 0 && ps5Var.getHeight() > 0) {
            Matrix matrix = this.M;
            ps5Var.getTransform(matrix);
            if (!matrix.isIdentity()) {
                float[] fArr = this.N;
                matrix.getValues(fArr);
                float width = bitmap.getWidth() / ps5Var.getWidth();
                float height = bitmap.getHeight() / ps5Var.getHeight();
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
        bs9 bs9Var;
        int i;
        if (!p() && (bs9Var = this.Q) != null && bs9Var.a()) {
            this.W = null;
            if (z) {
                i = 0;
            } else {
                i = 6;
            }
            s(i);
            inb inbVar = this.U;
            if (inbVar != null) {
                inbVar.d(true);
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
    public us5 getCameraContainer() {
        return this.w;
    }

    @Override
    public RectF getCameraRect() {
        ps5 ps5Var = this.E;
        int[] iArr = this.L;
        ps5Var.getLocationOnScreen(iArr);
        int i = iArr[0];
        return new RectF(i, iArr[1], ps5Var.getWidth() + i, ps5Var.getHeight() + iArr[1]);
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
        as9 as9Var;
        if (this.Q != null && (as9Var = this.S) != null && as9Var.a == 5) {
            d();
            if (i == 0) {
                this.Q.r();
            } else if (i == 1) {
                this.Q.p();
            } else if (i == 2) {
                bs9 bs9Var = this.Q;
                long j = f * ((float) this.S.b);
                bs9Var.getClass();
                bs9.v();
                if (bs9Var.b0 == 5 && bs9Var.X != null) {
                    long j2 = bs9Var.L;
                    bs9Var.X.k1(Math.max(j2, Math.min(Math.max(j2, bs9Var.M - 1), j)));
                    bs9Var.d.getClass();
                }
            }
        }
    }

    public final qhc i(File file, long j, hnb hnbVar) {
        long j2;
        byte b;
        short s;
        wr9 wr9Var;
        qhc qhcVar = new qhc();
        qhcVar.a = -1L;
        qhcVar.b = -1L;
        qhcVar.r = j;
        if (hnbVar == null) {
            j2 = file.length();
        } else {
            j2 = hnbVar.a;
        }
        qhcVar.q = Math.max(1L, j2);
        qhcVar.s = true;
        bs9 bs9Var = this.Q;
        if (bs9Var != null && (wr9Var = bs9Var.v) != null) {
            b = wr9Var.a;
        } else {
            b = 30;
        }
        qhcVar.n = b;
        zr9 zr9Var = this.R;
        if (zr9Var == null) {
            s = 480;
        } else {
            s = zr9Var.a;
        }
        qhcVar.h = s;
        qhcVar.k = s;
        qhcVar.i = s;
        qhcVar.l = s;
        qhcVar.o = file.getAbsolutePath();
        if (hnbVar != null) {
            qhcVar.w = hnbVar.b;
            qhcVar.x = hnbVar.c;
            qhcVar.y = hnbVar.d;
            qhcVar.z = hnbVar.e;
        }
        return qhcVar;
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
            bs9 bs9Var = this.Q;
            if (bs9Var != null) {
                bs9Var.s();
                this.Q = null;
            }
        }
        inb inbVar = this.U;
        if (inbVar != null && !this.b0) {
            inbVar.d(!this.m0);
            this.U = null;
        }
        setScreenFlashEnabled(false);
        MediaController.z().b0(false);
        x();
    }

    public final void k() {
        as9 as9Var;
        boolean z;
        int i;
        if (this.W != null && !this.a0 && this.Q != null && (as9Var = this.S) != null) {
            int i2 = as9Var.a;
            if (i2 == 5) {
                d();
            } else if (i2 != 3) {
                return;
            }
            bs9 bs9Var = this.Q;
            boolean z2 = this.l0;
            boolean z3 = !z2;
            bs9Var.getClass();
            bs9.v();
            int i3 = bs9Var.b0;
            boolean z4 = false;
            if (i3 == 3 || i3 == 5) {
                bs9Var.m.b("finish requested: state=" + mk9.A(bs9Var.b0) + ", includeAudio=" + z3 + ", durationMs=" + bs9Var.j() + ", trim=" + bs9Var.L + ".." + bs9Var.M);
                bs9Var.C = z3;
                if (bs9Var.b0 == 3) {
                    bs9Var.J = bs9Var.j();
                    bs9Var.B = true;
                    bs9Var.e();
                    bs9Var.i.removeCallbacks(bs9Var.Y);
                    bs9Var.x(7);
                    boolean W = bs9Var.l.W();
                    bs9Var.F = W;
                    if (!W) {
                        bs9Var.h(new IllegalStateException("Unable to stop the camera segment"));
                    }
                } else {
                    bs9Var.t();
                    bs9Var.x(7);
                    if (!bs9Var.l() && !z2) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (bs9Var.l()) {
                        i = 1;
                    } else {
                        i = 2;
                    }
                    bs9Var.j.execute(new nr9(bs9Var, bs9Var.V, z, bs9Var.W, z3, i, bs9Var.U));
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
            this.d0.addUpdateListener(new ls5(this, (byte) 1));
            this.d0.start();
        }
    }

    public final void m() {
        j();
        qs5 qs5Var = this.w;
        qs5Var.setTranslationX(0.0f);
        this.z0 = 0.0f;
        qs5Var.setTranslationY(0.0f + this.y0);
        qs5Var.setImageReceiver(null);
        MediaController.z().e0();
    }

    public final void n(boolean z) {
        if (!this.p0) {
            return;
        }
        this.p0 = false;
        os5 os5Var = this.F;
        os5Var.animate().cancel();
        if (z) {
            os5Var.animate().alpha(0.0f).setDuration(120L).setInterpolator(new DecelerateInterpolator()).start();
        } else {
            os5Var.setAlpha(0.0f);
        }
    }

    public final void o() {
        if (!this.o0) {
            return;
        }
        this.o0 = false;
        os5 os5Var = this.F;
        os5Var.invalidate();
        os5Var.animate().cancel();
        os5Var.animate().alpha(0.0f).setDuration(120L).setInterpolator(new DecelerateInterpolator()).start();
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
            i3 = hm.v;
        } else {
            i3 = hm.u;
        }
        if (this.H0 != i3) {
            this.H0 = i3;
            qs5 qs5Var = this.w;
            qs5Var.getLayoutParams().width = hm.L(28.0f) + i3;
            qs5Var.getLayoutParams().height = hm.L(28.0f) + i3;
            ((FrameLayout.LayoutParams) this.J.getLayoutParams()).topMargin = (i3 / 2) - hm.L(24.0f);
        }
        super.onMeasure(i, i2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
        vl4 vl4Var = this.K;
        vl4Var.b.measure(makeMeasureSpec, makeMeasureSpec2);
        vl4Var.c.measure(makeMeasureSpec, makeMeasureSpec2);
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
        bs9 bs9Var;
        as9 as9Var;
        super.onWindowVisibilityChanged(i);
        if (i != 0 && (bs9Var = this.Q) != null && (as9Var = this.S) != null) {
            if (as9Var.a == 3) {
                r();
            } else if (as9Var.e) {
                bs9Var.p();
            }
        }
    }

    public final boolean p() {
        bs9 bs9Var;
        if (this.W != null && this.a0 && (bs9Var = this.Q) != null) {
            bs9.v();
            int i = bs9Var.b0;
            new as9(i, bs9Var.J, bs9Var.K, bs9Var.r, bs9Var.A, bs9Var.z, bs9Var.x);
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
            fd4.b("RoundVideo camera flip completed: elapsedMs=" + getCameraFlipElapsedMs());
            z();
        }
    }

    public final void r() {
        as9 as9Var;
        if (this.Q != null && (as9Var = this.S) != null && as9Var.a == 3) {
            s(2);
            this.Q.q();
        }
    }

    public final void s(int i) {
        if (this.k0 && i == 2) {
            return;
        }
        this.k0 = true;
        op7.f(this.h).k(op7.n2, Integer.valueOf(this.n), Integer.valueOf(i));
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
        qs5 qs5Var = this.w;
        qs5Var.setAlpha(0.0f);
        qs5Var.setScaleX(0.1f);
        qs5Var.setScaleY(0.1f);
        qs5Var.setTranslationX(0.0f);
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
            fd4.g(e, true);
        }
    }

    public final void t(boolean z) {
        Bitmap bitmap;
        ps5 ps5Var = this.E;
        if (ps5Var.isAvailable() && (bitmap = ps5Var.getBitmap(180, 180)) != null) {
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
                    op7.f(this.h).k(op7.s2, Integer.valueOf(this.n), Boolean.TRUE, Integer.valueOf((int) currentDurationMs));
                    f(false);
                    return;
                }
                if (this.S.a == 3) {
                    s(5);
                }
                this.j0 = false;
                this.W = new rs5(i2, i3, j, j2, z);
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
        os5 os5Var = this.F;
        if (!this.o0) {
            if (this.w0 == null) {
                try {
                    this.w0 = BitmapFactory.decodeFile(new File(org.telegram.messenger.a.h(), "icthumb.jpg").getAbsolutePath());
                } catch (Throwable unused) {
                }
            }
            Bitmap bitmap = this.w0;
            if (bitmap != null) {
                os5Var.setImageBitmap(bitmap);
            } else {
                os5Var.setImageResource(2131231496);
            }
            this.o0 = true;
            os5Var.animate().cancel();
            os5Var.setAlpha(1.0f);
            os5Var.invalidate();
        }
        this.U = new inb(this.h, this.r);
        this.R = (zr9) zkd.d.a();
        sr9 sr9Var = new sr9(getContext(), this.E);
        sr9Var.c = new File(org.telegram.messenger.a.h(), "cache");
        sr9Var.d = (ur9) zkd.i.a();
        sr9Var.e = this.R;
        sr9Var.h = zkd.g.a();
        sr9Var.f = (vr9) zkd.e.a();
        sr9Var.g = (wr9) zkd.f.a();
        in0 in0Var = zkd.h;
        in0Var.a();
        sr9Var.i = in0Var.e;
        sr9Var.j = this.r;
        dj4 dj4Var = this.M0;
        sr9Var.k = dj4Var;
        inb inbVar = this.U;
        sr9Var.l = inbVar;
        sr9Var.m = new ux4(this, (byte) 16);
        if (sr9Var.d != null) {
            if (sr9Var.e != null) {
                if (sr9Var.h > 0) {
                    if (sr9Var.f != null) {
                        if (sr9Var.g != null) {
                            if (dj4Var != null) {
                                if (inbVar != null) {
                                    this.Q = new bs9(sr9Var);
                                    MediaController.z().b0(true);
                                    bs9 bs9Var = this.Q;
                                    bs9Var.getClass();
                                    bs9.v();
                                    if (bs9Var.b0 == 1) {
                                        try {
                                            bs9Var.m.b("start requested");
                                            bs9Var.c(true);
                                            bs9Var.x(2);
                                            bs9Var.l.V(bs9Var.V, 0L, bs9Var.s);
                                        } catch (Exception e) {
                                            bs9Var.h(e);
                                        }
                                    }
                                    w(true);
                                    return;
                                }
                                okb.g("Output listener is required");
                                return;
                            }
                            okb.g("Session listener is required");
                            return;
                        }
                        okb.g("Frame rate is required");
                        return;
                    }
                    okb.g("Camera resolution is required");
                    return;
                }
                okb.g("Video bitrate is required");
                return;
            }
            okb.g("Output resolution is required");
            return;
        }
        okb.g("Initial camera is required");
    }

    public final void w(boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        ss5 ss5Var = this.a;
        if (ss5Var != null) {
            ((em1) ss5Var).b.ud.a(z, true);
        }
        AnimatorSet animatorSet = this.c0;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.c0.cancel();
        }
        MediaController.z().r0(z);
        qs5 qs5Var = this.w;
        if (z && !this.n0) {
            qs5Var.setTranslationX(0.0f);
            float measuredHeight = getMeasuredHeight() * 0.5f;
            this.z0 = measuredHeight;
            qs5Var.setTranslationY(measuredHeight + this.y0);
        }
        this.n0 = z;
        View view = this.s;
        if (view != null) {
            view.invalidate();
        }
        if (!z && Math.max(getCurrentDurationMs(), this.x0) > 300) {
            f = hm.L(24.0f) - (getMeasuredWidth() * 0.5f);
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
        ofFloat.addUpdateListener(new ls5(this, (byte) 0));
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
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(qs5Var, property, f5);
        float f8 = 0.1f;
        if (z) {
            f6 = 1.0f;
        } else {
            f6 = 0.1f;
        }
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(qs5Var, View.SCALE_X, f6);
        if (z) {
            f8 = 1.0f;
        }
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(qs5Var, View.SCALE_Y, f8);
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(qs5Var, View.TRANSLATION_X, f);
        if (this.l0 && z) {
            f7 = 1.0f;
        } else {
            f7 = 0.0f;
        }
        animatorSet2.playTogether(ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ObjectAnimator.ofFloat(this.J, property, f7), ofFloat);
        this.c0.setDuration(180L);
        this.c0.setInterpolator(new DecelerateInterpolator());
        if (!z) {
            this.c0.addListener(new zb5(this, (byte) 5));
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
        op7.e().k(op7.k1, 512);
    }

    public final void y() {
        as9 as9Var;
        bs9 bs9Var = this.Q;
        if (bs9Var != null && (as9Var = this.S) != null) {
            int i = as9Var.a;
            if (i == 3) {
                r();
            } else if (i == 5) {
                bs9.v();
                if (bs9Var.b0 == 5 && bs9Var.M - bs9Var.L < bs9Var.r) {
                    bs9Var.R++;
                    bs9Var.E = false;
                    bs9Var.m.b("resume requested: trim=" + bs9Var.L + ".." + bs9Var.M + ", sourceDurationMs=" + bs9Var.J);
                    bs9Var.t();
                    bs9Var.x(6);
                    bs9Var.j.execute(new zc7(bs9Var, bs9Var.l(), bs9Var.V, bs9Var.U, bs9Var.W, (byte) 18));
                    this.V = null;
                    this.j0 = true;
                    this.k0 = false;
                }
            }
        }
    }

    public final void z() {
        boolean z;
        tr9 tr9Var;
        as9 as9Var = this.S;
        boolean z2 = false;
        if (as9Var != null && as9Var.a == 3 && !as9Var.f && !this.q0) {
            z = true;
        } else {
            z = false;
        }
        this.H.setEnabled(z);
        if (z && (tr9Var = this.T) != null && tr9Var.b != 1) {
            z2 = true;
        }
        this.I.setEnabled(z2);
        A();
    }
}
