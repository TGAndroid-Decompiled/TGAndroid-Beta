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
public final class r extends du5 {
    public static final int N0 = 0;
    public float A0;
    public float B0;
    public int C0;
    public int D0;
    public final vt5 E;
    public boolean E0;
    public final ut5 F;
    public boolean F0;
    public final LinearLayout G;
    public float G0;
    public final om4 H;
    public int H0;
    public final om4 I;
    public long I0;
    public final ImageView J;
    public boolean J0;
    public final qm4 K;
    public boolean K0;
    public final int[] L;
    public final st5 L0;
    public final Matrix M;
    public final uh4 M0;
    public final float[] N;
    public final Paint O;
    public final int P;
    public cu9 Q;
    public au9 R;
    public bu9 S;
    public ut9 T;
    public kpb U;
    public sjc V;
    public xt5 W;
    public boolean a0;
    public boolean b0;
    public AnimatorSet c0;
    public ValueAnimator d0;
    public ValueAnimator e0;
    public final zt5 f;
    public final r69 f0;
    public r69 g0;
    public final int h;
    public r69 h0;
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
    public final wt5 w;
    public Bitmap w0;
    public final ft9 x;
    public long x0;
    public final FrameLayout y;
    public float y0;
    public float z0;

    public r(Context context, zt5 zt5Var, ysb ysbVar, boolean z) {
        super(context);
        float f;
        this.h = bgc.t0;
        this.L = new int[2];
        this.M = new Matrix();
        this.N = new float[9];
        this.O = new Paint(3);
        this.C0 = -1;
        this.D0 = -1;
        this.G0 = Float.NaN;
        this.L0 = new st5(this, (byte) 0);
        this.M0 = new uh4(this, (byte) 11);
        this.f = zt5Var;
        this.n = zt5Var.getClassGuid();
        this.r = zt5Var.y();
        this.s = zt5Var.getFragmentView();
        setWillNotDraw(false);
        qm4 qm4Var = new qm4(context, null, this, null);
        this.K = qm4Var;
        qm4Var.o = 0.5f;
        qm4Var.n = qm4.f(0.5f);
        qm4Var.g();
        addView(qm4Var.b, uxe.e(-1, -1, 119));
        wt5 wt5Var = new wt5(this, context);
        this.w = wt5Var;
        ft9 ft9Var = new ft9(context);
        this.x = ft9Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.y = frameLayout;
        vt5 vt5Var = new vt5((byte) 0, context, this);
        vt5Var.setOpaque(true);
        vt5Var.setClickable(true);
        vt5Var.setCameraDistance(gl.M(8000.0f));
        vt5Var.setOutlineProvider(new xi((byte) 6));
        vt5Var.setClipToOutline(true);
        this.E = vt5Var;
        frameLayout.addView(vt5Var, uxe.e(-1, -1, 119));
        Paint paint = new Paint(1);
        paint.setColor(671088640);
        ut5 ut5Var = new ut5(this, context, paint);
        this.F = ut5Var;
        ut5Var.setOutlineProvider(new xi((byte) 5));
        ut5Var.setClipToOutline(true);
        frameLayout.addView(ut5Var, uxe.e(-1, -1, 119));
        ft9Var.addView(frameLayout, uxe.d(-1, -1.0f, 119, 14.0f, 14.0f, 14.0f, 14.0f));
        wt5Var.addView(ft9Var, uxe.e(-1, -1, 119));
        int i = gl.v;
        addView(wt5Var, new FrameLayout.LayoutParams(i, i, 17));
        addView(qm4Var.c, uxe.e(-1, -1, 119));
        LinearLayout linearLayout = new LinearLayout(context);
        this.G = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setPadding(gl.M(6.0f), gl.M(6.0f), gl.M(6.0f), gl.M(6.0f));
        addView(linearLayout, uxe.d(-2, 56.0f, 83, 1.0f, 0.0f, 0.0f, 0.0f));
        ?? imageView = new ImageView(context);
        this.H = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setContentDescription(ve6.M0(2131754747, null));
        linearLayout.addView((View) imageView, uxe.o(44, 44));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final r b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                bu9 bu9Var;
                ut9 ut9Var;
                bu9 bu9Var2;
                int i2;
                byte b = r2;
                boolean z2 = true;
                r rVar = this.b;
                switch (b) {
                    case 0:
                        cu9 cu9Var = rVar.Q;
                        if (cu9Var != null && (bu9Var = rVar.S) != null && (ut9Var = rVar.T) != null && bu9Var.a == 3 && !bu9Var.f && !rVar.q0) {
                            vt9 vt9Var = ut9Var.a;
                            vt9 vt9Var2 = vt9.a;
                            if (vt9Var == vt9Var2) {
                                vt9Var2 = vt9.b;
                            }
                            cu9Var.getClass();
                            cu9.v();
                            int i3 = cu9Var.b0;
                            if (i3 != 7 && i3 != 8 && i3 != 9 && i3 != 10) {
                                if (cu9Var.s != vt9Var2) {
                                    cu9Var.m.b("camera facing requested: " + cu9Var.s + " -> " + vt9Var2 + ", state=" + mm9.A(cu9Var.b0));
                                    cu9Var.s = vt9Var2;
                                    int i4 = cu9Var.b0;
                                    if (i4 == 3 || i4 == 2) {
                                        cu9Var.e();
                                        is9 is9Var = cu9Var.l;
                                        is9Var.E = vt9Var2;
                                        Handler handler = is9Var.n;
                                        if (is9Var.U && handler != null) {
                                            handler.post(new iq9(is9Var, vt9Var2, (byte) 5));
                                        } else {
                                            z2 = false;
                                        }
                                        cu9Var.z = z2;
                                    }
                                    cu9Var.n();
                                    cu9Var.o();
                                }
                                rVar.f0.H(0);
                                rVar.f0.start();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        cu9 cu9Var2 = rVar.Q;
                        if (cu9Var2 != null && (bu9Var2 = rVar.S) != null && rVar.T != null) {
                            boolean z3 = !bu9Var2.g;
                            is9 is9Var2 = cu9Var2.l;
                            cu9.v();
                            if (cu9Var2.b0 == 3 && !cu9Var2.z && (i2 = cu9Var2.c0) != 1) {
                                cu9Var2.x = z3;
                                if (i2 == 3) {
                                    cu9Var2.w(z3);
                                    is9Var2.S(false);
                                } else {
                                    cu9Var2.w(false);
                                    is9Var2.S(z3);
                                }
                                cu9Var2.o();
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
        linearLayout.addView((View) imageView2, uxe.o(44, 44));
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final r b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                bu9 bu9Var;
                ut9 ut9Var;
                bu9 bu9Var2;
                int i2;
                byte b = r2;
                boolean z2 = true;
                r rVar = this.b;
                switch (b) {
                    case 0:
                        cu9 cu9Var = rVar.Q;
                        if (cu9Var != null && (bu9Var = rVar.S) != null && (ut9Var = rVar.T) != null && bu9Var.a == 3 && !bu9Var.f && !rVar.q0) {
                            vt9 vt9Var = ut9Var.a;
                            vt9 vt9Var2 = vt9.a;
                            if (vt9Var == vt9Var2) {
                                vt9Var2 = vt9.b;
                            }
                            cu9Var.getClass();
                            cu9.v();
                            int i3 = cu9Var.b0;
                            if (i3 != 7 && i3 != 8 && i3 != 9 && i3 != 10) {
                                if (cu9Var.s != vt9Var2) {
                                    cu9Var.m.b("camera facing requested: " + cu9Var.s + " -> " + vt9Var2 + ", state=" + mm9.A(cu9Var.b0));
                                    cu9Var.s = vt9Var2;
                                    int i4 = cu9Var.b0;
                                    if (i4 == 3 || i4 == 2) {
                                        cu9Var.e();
                                        is9 is9Var = cu9Var.l;
                                        is9Var.E = vt9Var2;
                                        Handler handler = is9Var.n;
                                        if (is9Var.U && handler != null) {
                                            handler.post(new iq9(is9Var, vt9Var2, (byte) 5));
                                        } else {
                                            z2 = false;
                                        }
                                        cu9Var.z = z2;
                                    }
                                    cu9Var.n();
                                    cu9Var.o();
                                }
                                rVar.f0.H(0);
                                rVar.f0.start();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        cu9 cu9Var2 = rVar.Q;
                        if (cu9Var2 != null && (bu9Var2 = rVar.S) != null && rVar.T != null) {
                            boolean z3 = !bu9Var2.g;
                            is9 is9Var2 = cu9Var2.l;
                            cu9.v();
                            if (cu9Var2.b0 == 3 && !cu9Var2.z && (i2 = cu9Var2.c0) != 1) {
                                cu9Var2.x = z3;
                                if (i2 == 3) {
                                    cu9Var2.w(z3);
                                    is9Var2.S(false);
                                } else {
                                    cu9Var2.w(false);
                                    is9Var2.S(z3);
                                }
                                cu9Var2.o();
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
        int M = gl.M(f);
        this.P = M;
        r69 r69Var = new r69(2131624184, M, M);
        this.f0 = r69Var;
        r69Var.setCallback(imageView);
        r69Var.H(r69Var.e[0] - 1);
        imageView.setImageDrawable(r69Var);
        A();
        if (!z) {
            qm4Var.a(imageView);
            qm4Var.a(imageView2);
        } else if (ysbVar != null && !ysbVar.b()) {
            imageView.setInvert(0.6f);
            imageView2.setInvert(0.6f);
        }
        ImageView imageView3 = new ImageView(context);
        this.J = imageView3;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(2131232822);
        imageView3.setAlpha(0.0f);
        addView(imageView3, uxe.e(48, 48, 17));
        vt5Var.setOnTouchListener(new a7(this, (byte) 6));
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
        bu9 bu9Var;
        cu9 cu9Var = this.Q;
        if (cu9Var != null && (bu9Var = this.S) != null) {
            if (bu9Var.a == 3) {
                return cu9Var.j();
            }
            return bu9Var.b;
        }
        return 0L;
    }

    public void setRecordingUiFrameClockActive(boolean z) {
        as1 as1Var;
        if (z != this.J0) {
            this.J0 = z;
            this.I0 = 0L;
            st5 st5Var = this.L0;
            if (z) {
                li2.d().a(30, st5Var);
            } else {
                li2.d().g(st5Var);
            }
            if (this.d != z) {
                this.d = z;
                bu5 bu5Var = this.c;
                if (bu5Var != null && (as1Var = ((ov1) ((yl6) bu5Var).b).a0) != null) {
                    as1Var.setRoundVideoUiFrameClockActive(z);
                }
            }
        }
    }

    public void setScreenFlashEnabled(boolean z) {
        Activity parentActivity = this.f.getParentActivity();
        if (parentActivity == null) {
            parentActivity = gl.X(getContext());
        }
        if (parentActivity == null) {
            return;
        }
        WindowManager.LayoutParams attributes = parentActivity.getWindow().getAttributes();
        float f = this.G0;
        qm4 qm4Var = this.K;
        if (z) {
            if (Float.isNaN(f)) {
                this.G0 = attributes.screenBrightness;
            }
            attributes.screenBrightness = 1.0f;
            qm4Var.c(null);
        } else {
            if (!Float.isNaN(f)) {
                attributes.screenBrightness = this.G0;
                this.G0 = Float.NaN;
            }
            qm4Var.d();
        }
        parentActivity.getWindow().setAttributes(attributes);
    }

    public final void A() {
        bu9 bu9Var = this.S;
        int i = this.P;
        om4 om4Var = this.I;
        if (bu9Var != null && bu9Var.g) {
            if (this.h0 == null) {
                r69 r69Var = new r69(2131624182, i, i);
                this.h0 = r69Var;
                r69Var.setCallback(om4Var);
            }
            om4Var.setImageDrawable(this.h0);
            return;
        }
        if (this.g0 == null) {
            r69 r69Var2 = new r69(2131624183, i, i);
            this.g0 = r69Var2;
            r69Var2.setCallback(om4Var);
        }
        om4Var.setImageDrawable(this.g0);
    }

    public final void B() {
        as1 as1Var;
        bu9 bu9Var = this.S;
        if (bu9Var != null) {
            long j = bu9Var.d;
            if (bu9Var.a == 3) {
                long min = Math.min(j, (SystemClock.elapsedRealtime() + bu9Var.b) - bu9Var.c);
                this.x0 = min;
                this.x.setProgress(((float) min) / ((float) j));
                bu5 bu5Var = this.c;
                if (bu5Var != null && (as1Var = ((ov1) ((yl6) bu5Var).b).a0) != null && as1Var.Y1) {
                    as1Var.X1 = min;
                    sz1 sz1Var = as1Var.Z0;
                    if (sz1Var != null && sz1Var.r) {
                        sz1Var.h = min;
                        sz1Var.invalidate();
                    }
                    oz1 oz1Var = as1Var.a2;
                    if (oz1Var != null && oz1Var.f) {
                        if (!oz1Var.e) {
                            long j2 = oz1Var.h;
                            if (j2 >= 0) {
                                if (!oz1Var.c) {
                                    oz1Var.a = oz1.a(Math.max(0L, min - j2));
                                }
                                oz1Var.invalidate();
                            }
                        }
                        oz1Var.h = min;
                        oz1Var.a = 1.0f;
                        oz1Var.invalidate();
                    }
                    ChatActivityEnterView.SlideTextView slideTextView = as1Var.Z1;
                    if (slideTextView != null && slideTextView.H && slideTextView.n != 1.0f) {
                        slideTextView.invalidate();
                    }
                }
            }
        }
    }

    public final void d() {
        bu9 bu9Var;
        sjc sjcVar;
        if (this.Q != null && (bu9Var = this.S) != null && (sjcVar = this.V) != null) {
            long j = bu9Var.b;
            long max = Math.max(0L, sjcVar.a);
            long j2 = this.V.b;
            if (j2 >= 0) {
                j = Math.min(j, j2);
            }
            cu9 cu9Var = this.Q;
            cu9Var.getClass();
            cu9.v();
            if (cu9Var.b0 == 5) {
                long max2 = Math.max(0L, Math.min(cu9Var.J, max));
                long max3 = Math.max(max2, Math.min(cu9Var.J, j));
                if (max3 - max2 >= Math.min(800L, cu9Var.J)) {
                    cu9Var.L = max2;
                    cu9Var.M = max3;
                    z74 z74Var = cu9Var.X;
                    if (z74Var != null) {
                        z74Var.k1(max2);
                    }
                    cu9Var.d.getClass();
                    cu9Var.o();
                }
            }
        }
    }

    public final Bitmap e(Bitmap bitmap) {
        vt5 vt5Var = this.E;
        if (vt5Var.getWidth() > 0 && vt5Var.getHeight() > 0) {
            Matrix matrix = this.M;
            vt5Var.getTransform(matrix);
            if (!matrix.isIdentity()) {
                float[] fArr = this.N;
                matrix.getValues(fArr);
                float width = bitmap.getWidth() / vt5Var.getWidth();
                float height = bitmap.getHeight() / vt5Var.getHeight();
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
        cu9 cu9Var;
        int i;
        if (!p() && (cu9Var = this.Q) != null && cu9Var.a()) {
            this.W = null;
            if (z) {
                i = 0;
            } else {
                i = 6;
            }
            s(i);
            kpb kpbVar = this.U;
            if (kpbVar != null) {
                kpbVar.d(true);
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
    public au5 getCameraContainer() {
        return this.w;
    }

    @Override
    public RectF getCameraRect() {
        vt5 vt5Var = this.E;
        int[] iArr = this.L;
        vt5Var.getLocationOnScreen(iArr);
        int i = iArr[0];
        return new RectF(i, iArr[1], vt5Var.getWidth() + i, vt5Var.getHeight() + iArr[1]);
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
        bu9 bu9Var;
        if (this.Q != null && (bu9Var = this.S) != null && bu9Var.a == 5) {
            d();
            if (i == 0) {
                this.Q.r();
            } else if (i == 1) {
                this.Q.p();
            } else if (i == 2) {
                cu9 cu9Var = this.Q;
                long j = f * ((float) this.S.b);
                cu9Var.getClass();
                cu9.v();
                if (cu9Var.b0 == 5 && cu9Var.X != null) {
                    long j2 = cu9Var.L;
                    cu9Var.X.k1(Math.max(j2, Math.min(Math.max(j2, cu9Var.M - 1), j)));
                    cu9Var.d.getClass();
                }
            }
        }
    }

    public final sjc i(File file, long j, jpb jpbVar) {
        long j2;
        byte b;
        short s;
        xt9 xt9Var;
        sjc sjcVar = new sjc();
        sjcVar.a = -1L;
        sjcVar.b = -1L;
        sjcVar.r = j;
        if (jpbVar == null) {
            j2 = file.length();
        } else {
            j2 = jpbVar.a;
        }
        sjcVar.q = Math.max(1L, j2);
        sjcVar.s = true;
        cu9 cu9Var = this.Q;
        if (cu9Var != null && (xt9Var = cu9Var.v) != null) {
            b = xt9Var.a;
        } else {
            b = 30;
        }
        sjcVar.n = b;
        au9 au9Var = this.R;
        if (au9Var == null) {
            s = 480;
        } else {
            s = au9Var.a;
        }
        sjcVar.h = s;
        sjcVar.k = s;
        sjcVar.i = s;
        sjcVar.l = s;
        sjcVar.o = file.getAbsolutePath();
        if (jpbVar != null) {
            sjcVar.w = jpbVar.b;
            sjcVar.x = jpbVar.c;
            sjcVar.y = jpbVar.d;
            sjcVar.z = jpbVar.e;
        }
        return sjcVar;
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
            cu9 cu9Var = this.Q;
            if (cu9Var != null) {
                cu9Var.s();
                this.Q = null;
            }
        }
        kpb kpbVar = this.U;
        if (kpbVar != null && !this.b0) {
            kpbVar.d(!this.m0);
            this.U = null;
        }
        setScreenFlashEnabled(false);
        MediaController.z().b0(false);
        x();
    }

    public final void k() {
        bu9 bu9Var;
        boolean z;
        int i;
        if (this.W != null && !this.a0 && this.Q != null && (bu9Var = this.S) != null) {
            int i2 = bu9Var.a;
            if (i2 == 5) {
                d();
            } else if (i2 != 3) {
                return;
            }
            cu9 cu9Var = this.Q;
            boolean z2 = this.l0;
            boolean z3 = !z2;
            cu9Var.getClass();
            cu9.v();
            int i3 = cu9Var.b0;
            boolean z4 = false;
            if (i3 == 3 || i3 == 5) {
                cu9Var.m.b("finish requested: state=" + mm9.A(cu9Var.b0) + ", includeAudio=" + z3 + ", durationMs=" + cu9Var.j() + ", trim=" + cu9Var.L + ".." + cu9Var.M);
                cu9Var.C = z3;
                if (cu9Var.b0 == 3) {
                    cu9Var.J = cu9Var.j();
                    cu9Var.B = true;
                    cu9Var.e();
                    cu9Var.i.removeCallbacks(cu9Var.Y);
                    cu9Var.x(7);
                    boolean W = cu9Var.l.W();
                    cu9Var.F = W;
                    if (!W) {
                        cu9Var.h(new IllegalStateException("Unable to stop the camera segment"));
                    }
                } else {
                    cu9Var.t();
                    cu9Var.x(7);
                    if (!cu9Var.l() && !z2) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (cu9Var.l()) {
                        i = 1;
                    } else {
                        i = 2;
                    }
                    cu9Var.j.execute(new ot9(cu9Var, cu9Var.V, z, cu9Var.W, z3, i, cu9Var.U));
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
            this.d0.addUpdateListener(new rt5(this, (byte) 1));
            this.d0.start();
        }
    }

    public final void m() {
        j();
        wt5 wt5Var = this.w;
        wt5Var.setTranslationX(0.0f);
        this.z0 = 0.0f;
        wt5Var.setTranslationY(0.0f + this.y0);
        wt5Var.setImageReceiver(null);
        MediaController.z().e0();
    }

    public final void n(boolean z) {
        if (!this.p0) {
            return;
        }
        this.p0 = false;
        ut5 ut5Var = this.F;
        ut5Var.animate().cancel();
        if (z) {
            ut5Var.animate().alpha(0.0f).setDuration(120L).setInterpolator(new DecelerateInterpolator()).start();
        } else {
            ut5Var.setAlpha(0.0f);
        }
    }

    public final void o() {
        if (!this.o0) {
            return;
        }
        this.o0 = false;
        ut5 ut5Var = this.F;
        ut5Var.invalidate();
        ut5Var.animate().cancel();
        ut5Var.animate().alpha(0.0f).setDuration(120L).setInterpolator(new DecelerateInterpolator()).start();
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
            i3 = gl.v;
        } else {
            i3 = gl.u;
        }
        if (this.H0 != i3) {
            this.H0 = i3;
            wt5 wt5Var = this.w;
            wt5Var.getLayoutParams().width = gl.M(28.0f) + i3;
            wt5Var.getLayoutParams().height = gl.M(28.0f) + i3;
            ((FrameLayout.LayoutParams) this.J.getLayoutParams()).topMargin = (i3 / 2) - gl.M(24.0f);
        }
        super.onMeasure(i, i2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
        qm4 qm4Var = this.K;
        qm4Var.b.measure(makeMeasureSpec, makeMeasureSpec2);
        qm4Var.c.measure(makeMeasureSpec, makeMeasureSpec2);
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
        cu9 cu9Var;
        bu9 bu9Var;
        super.onWindowVisibilityChanged(i);
        if (i != 0 && (cu9Var = this.Q) != null && (bu9Var = this.S) != null) {
            if (bu9Var.a == 3) {
                r();
            } else if (bu9Var.e) {
                cu9Var.p();
            }
        }
    }

    public final boolean p() {
        cu9 cu9Var;
        if (this.W != null && this.a0 && (cu9Var = this.Q) != null) {
            cu9.v();
            int i = cu9Var.b0;
            new bu9(i, cu9Var.J, cu9Var.K, cu9Var.r, cu9Var.A, cu9Var.z, cu9Var.x);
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
            ae4.b("RoundVideo camera flip completed: elapsedMs=" + getCameraFlipElapsedMs());
            z();
        }
    }

    public final void r() {
        bu9 bu9Var;
        if (this.Q != null && (bu9Var = this.S) != null && bu9Var.a == 3) {
            s(2);
            this.Q.q();
        }
    }

    public final void s(int i) {
        if (this.k0 && i == 2) {
            return;
        }
        this.k0 = true;
        nr7.f(this.h).k(nr7.n2, Integer.valueOf(this.n), Integer.valueOf(i));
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
        wt5 wt5Var = this.w;
        wt5Var.setAlpha(0.0f);
        wt5Var.setScaleX(0.1f);
        wt5Var.setScaleY(0.1f);
        wt5Var.setTranslationX(0.0f);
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
            ae4.g(e, true);
        }
    }

    public final void t(boolean z) {
        Bitmap bitmap;
        vt5 vt5Var = this.E;
        if (vt5Var.isAvailable() && (bitmap = vt5Var.getBitmap(180, 180)) != null) {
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
                    nr7.f(this.h).k(nr7.s2, Integer.valueOf(this.n), Boolean.TRUE, Integer.valueOf((int) currentDurationMs));
                    f(false);
                    return;
                }
                if (this.S.a == 3) {
                    s(5);
                }
                this.j0 = false;
                this.W = new xt5(i2, i3, j, j2, z);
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
        ut5 ut5Var = this.F;
        if (!this.o0) {
            if (this.w0 == null) {
                try {
                    this.w0 = BitmapFactory.decodeFile(new File(org.telegram.messenger.a.h(), "icthumb.jpg").getAbsolutePath());
                } catch (Throwable unused) {
                }
            }
            Bitmap bitmap = this.w0;
            if (bitmap != null) {
                ut5Var.setImageBitmap(bitmap);
            } else {
                ut5Var.setImageResource(2131231498);
            }
            this.o0 = true;
            ut5Var.animate().cancel();
            ut5Var.setAlpha(1.0f);
            ut5Var.invalidate();
        }
        this.U = new kpb(this.h, this.r);
        this.R = (au9) knd.d.a();
        tt9 tt9Var = new tt9(getContext(), this.E);
        tt9Var.c = new File(org.telegram.messenger.a.h(), "cache");
        tt9Var.d = (vt9) knd.i.a();
        tt9Var.e = this.R;
        tt9Var.h = knd.g.a();
        tt9Var.f = (wt9) knd.e.a();
        tt9Var.g = (xt9) knd.f.a();
        tm0 tm0Var = knd.h;
        tm0Var.a();
        tt9Var.i = tm0Var.e;
        tt9Var.j = this.r;
        uh4 uh4Var = this.M0;
        tt9Var.k = uh4Var;
        kpb kpbVar = this.U;
        tt9Var.l = kpbVar;
        tt9Var.m = new u25(this, (byte) 13);
        if (tt9Var.d != null) {
            if (tt9Var.e != null) {
                if (tt9Var.h > 0) {
                    if (tt9Var.f != null) {
                        if (tt9Var.g != null) {
                            if (uh4Var != null) {
                                if (kpbVar != null) {
                                    this.Q = new cu9(tt9Var);
                                    MediaController.z().b0(true);
                                    cu9 cu9Var = this.Q;
                                    cu9Var.getClass();
                                    cu9.v();
                                    if (cu9Var.b0 == 1) {
                                        try {
                                            cu9Var.m.b("start requested");
                                            cu9Var.c(true);
                                            cu9Var.x(2);
                                            cu9Var.l.V(cu9Var.V, 0L, cu9Var.s);
                                        } catch (Exception e) {
                                            cu9Var.h(e);
                                        }
                                    }
                                    w(true);
                                    return;
                                }
                                qmb.g("Output listener is required");
                                return;
                            }
                            qmb.g("Session listener is required");
                            return;
                        }
                        qmb.g("Frame rate is required");
                        return;
                    }
                    qmb.g("Camera resolution is required");
                    return;
                }
                qmb.g("Video bitrate is required");
                return;
            }
            qmb.g("Output resolution is required");
            return;
        }
        qmb.g("Initial camera is required");
    }

    public final void w(boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        yt5 yt5Var = this.a;
        if (yt5Var != null) {
            ((sl1) yt5Var).b.vd.a(z, true);
        }
        AnimatorSet animatorSet = this.c0;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.c0.cancel();
        }
        MediaController.z().r0(z);
        wt5 wt5Var = this.w;
        if (z && !this.n0) {
            wt5Var.setTranslationX(0.0f);
            float measuredHeight = getMeasuredHeight() * 0.5f;
            this.z0 = measuredHeight;
            wt5Var.setTranslationY(measuredHeight + this.y0);
        }
        this.n0 = z;
        View view = this.s;
        if (view != null) {
            view.invalidate();
        }
        if (!z && Math.max(getCurrentDurationMs(), this.x0) > 300) {
            f = gl.M(24.0f) - (getMeasuredWidth() * 0.5f);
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
        ofFloat.addUpdateListener(new rt5(this, (byte) 0));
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
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(wt5Var, property, f5);
        float f8 = 0.1f;
        if (z) {
            f6 = 1.0f;
        } else {
            f6 = 0.1f;
        }
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(wt5Var, View.SCALE_X, f6);
        if (z) {
            f8 = 1.0f;
        }
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(wt5Var, View.SCALE_Y, f8);
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(wt5Var, View.TRANSLATION_X, f);
        if (this.l0 && z) {
            f7 = 1.0f;
        } else {
            f7 = 0.0f;
        }
        animatorSet2.playTogether(ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ObjectAnimator.ofFloat(this.J, property, f7), ofFloat);
        this.c0.setDuration(180L);
        this.c0.setInterpolator(new DecelerateInterpolator());
        if (!z) {
            this.c0.addListener(new gd5(this, (byte) 5));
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
        nr7.e().k(nr7.k1, 512);
    }

    public final void y() {
        bu9 bu9Var;
        cu9 cu9Var = this.Q;
        if (cu9Var != null && (bu9Var = this.S) != null) {
            int i = bu9Var.a;
            if (i == 3) {
                r();
            } else if (i == 5) {
                cu9.v();
                if (cu9Var.b0 == 5 && cu9Var.M - cu9Var.L < cu9Var.r) {
                    cu9Var.R++;
                    cu9Var.E = false;
                    cu9Var.m.b("resume requested: trim=" + cu9Var.L + ".." + cu9Var.M + ", sourceDurationMs=" + cu9Var.J);
                    cu9Var.t();
                    cu9Var.x(6);
                    cu9Var.j.execute(new ge7(cu9Var, cu9Var.l(), cu9Var.V, cu9Var.U, cu9Var.W, (byte) 18));
                    this.V = null;
                    this.j0 = true;
                    this.k0 = false;
                }
            }
        }
    }

    public final void z() {
        boolean z;
        ut9 ut9Var;
        bu9 bu9Var = this.S;
        boolean z2 = false;
        if (bu9Var != null && bu9Var.a == 3 && !bu9Var.f && !this.q0) {
            z = true;
        } else {
            z = false;
        }
        this.H.setEnabled(z);
        if (z && (ut9Var = this.T) != null && ut9Var.b != 1) {
            z2 = true;
        }
        this.I.setEnabled(z2);
        A();
    }
}
