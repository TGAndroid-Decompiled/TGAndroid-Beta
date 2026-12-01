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
public final class r extends cu5 {
    public static final int N0 = 0;
    public float A0;
    public float B0;
    public int C0;
    public int D0;
    public final ut5 E;
    public boolean E0;
    public final tt5 F;
    public boolean F0;
    public final LinearLayout G;
    public float G0;
    public final nm4 H;
    public int H0;
    public final nm4 I;
    public long I0;
    public final ImageView J;
    public boolean J0;
    public final pm4 K;
    public boolean K0;
    public final int[] L;
    public final rt5 L0;
    public final Matrix M;
    public final th4 M0;
    public final float[] N;
    public final Paint O;
    public final int P;
    public du9 Q;
    public bu9 R;
    public cu9 S;
    public vt9 T;
    public mpb U;
    public vjc V;
    public wt5 W;
    public boolean a0;
    public boolean b0;
    public AnimatorSet c0;
    public ValueAnimator d0;
    public ValueAnimator e0;
    public final yt5 f;
    public final t69 f0;
    public t69 g0;
    public final int h;
    public t69 h0;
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
    public final vt5 w;
    public Bitmap w0;
    public final gt9 x;
    public long x0;
    public final FrameLayout y;
    public float y0;
    public float z0;

    public r(Context context, yt5 yt5Var, atb atbVar, boolean z) {
        super(context);
        float f;
        this.h = dgc.t0;
        this.L = new int[2];
        this.M = new Matrix();
        this.N = new float[9];
        this.O = new Paint(3);
        this.C0 = -1;
        this.D0 = -1;
        this.G0 = Float.NaN;
        this.L0 = new rt5(this, (byte) 0);
        this.M0 = new th4(this, (byte) 11);
        this.f = yt5Var;
        this.n = yt5Var.getClassGuid();
        this.r = yt5Var.y();
        this.s = yt5Var.getFragmentView();
        setWillNotDraw(false);
        pm4 pm4Var = new pm4(context, null, this, null);
        this.K = pm4Var;
        pm4Var.o = 0.5f;
        pm4Var.n = pm4.f(0.5f);
        pm4Var.g();
        addView(pm4Var.b, vxe.e(-1, -1, 119));
        vt5 vt5Var = new vt5(this, context);
        this.w = vt5Var;
        gt9 gt9Var = new gt9(context);
        this.x = gt9Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.y = frameLayout;
        ut5 ut5Var = new ut5((byte) 0, context, this);
        ut5Var.setOpaque(true);
        ut5Var.setClickable(true);
        ut5Var.setCameraDistance(gl.M(8000.0f));
        ut5Var.setOutlineProvider(new xi((byte) 6));
        ut5Var.setClipToOutline(true);
        this.E = ut5Var;
        frameLayout.addView(ut5Var, vxe.e(-1, -1, 119));
        Paint paint = new Paint(1);
        paint.setColor(671088640);
        tt5 tt5Var = new tt5(this, context, paint);
        this.F = tt5Var;
        tt5Var.setOutlineProvider(new xi((byte) 5));
        tt5Var.setClipToOutline(true);
        frameLayout.addView(tt5Var, vxe.e(-1, -1, 119));
        gt9Var.addView(frameLayout, vxe.d(-1, -1.0f, 119, 14.0f, 14.0f, 14.0f, 14.0f));
        vt5Var.addView(gt9Var, vxe.e(-1, -1, 119));
        int i = gl.v;
        addView(vt5Var, new FrameLayout.LayoutParams(i, i, 17));
        addView(pm4Var.c, vxe.e(-1, -1, 119));
        LinearLayout linearLayout = new LinearLayout(context);
        this.G = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setPadding(gl.M(6.0f), gl.M(6.0f), gl.M(6.0f), gl.M(6.0f));
        addView(linearLayout, vxe.d(-2, 56.0f, 83, 1.0f, 0.0f, 0.0f, 0.0f));
        ?? imageView = new ImageView(context);
        this.H = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setContentDescription(ue6.M0(2131754747, null));
        linearLayout.addView((View) imageView, vxe.o(44, 44));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final r b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                cu9 cu9Var;
                vt9 vt9Var;
                cu9 cu9Var2;
                int i2;
                byte b = r2;
                boolean z2 = true;
                r rVar = this.b;
                switch (b) {
                    case 0:
                        du9 du9Var = rVar.Q;
                        if (du9Var != null && (cu9Var = rVar.S) != null && (vt9Var = rVar.T) != null && cu9Var.a == 3 && !cu9Var.f && !rVar.q0) {
                            wt9 wt9Var = vt9Var.a;
                            wt9 wt9Var2 = wt9.a;
                            if (wt9Var == wt9Var2) {
                                wt9Var2 = wt9.b;
                            }
                            du9Var.getClass();
                            du9.v();
                            int i3 = du9Var.b0;
                            if (i3 != 7 && i3 != 8 && i3 != 9 && i3 != 10) {
                                if (du9Var.s != wt9Var2) {
                                    du9Var.m.b("camera facing requested: " + du9Var.s + " -> " + wt9Var2 + ", state=" + nm9.A(du9Var.b0));
                                    du9Var.s = wt9Var2;
                                    int i4 = du9Var.b0;
                                    if (i4 == 3 || i4 == 2) {
                                        du9Var.e();
                                        ks9 ks9Var = du9Var.l;
                                        ks9Var.E = wt9Var2;
                                        Handler handler = ks9Var.n;
                                        if (ks9Var.U && handler != null) {
                                            handler.post(new ko9(ks9Var, wt9Var2, (byte) 6));
                                        } else {
                                            z2 = false;
                                        }
                                        du9Var.z = z2;
                                    }
                                    du9Var.n();
                                    du9Var.o();
                                }
                                rVar.f0.H(0);
                                rVar.f0.start();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        du9 du9Var2 = rVar.Q;
                        if (du9Var2 != null && (cu9Var2 = rVar.S) != null && rVar.T != null) {
                            boolean z3 = !cu9Var2.g;
                            ks9 ks9Var2 = du9Var2.l;
                            du9.v();
                            if (du9Var2.b0 == 3 && !du9Var2.z && (i2 = du9Var2.c0) != 1) {
                                du9Var2.x = z3;
                                if (i2 == 3) {
                                    du9Var2.w(z3);
                                    ks9Var2.S(false);
                                } else {
                                    du9Var2.w(false);
                                    ks9Var2.S(z3);
                                }
                                du9Var2.o();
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
        linearLayout.addView((View) imageView2, vxe.o(44, 44));
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final r b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                cu9 cu9Var;
                vt9 vt9Var;
                cu9 cu9Var2;
                int i2;
                byte b = r2;
                boolean z2 = true;
                r rVar = this.b;
                switch (b) {
                    case 0:
                        du9 du9Var = rVar.Q;
                        if (du9Var != null && (cu9Var = rVar.S) != null && (vt9Var = rVar.T) != null && cu9Var.a == 3 && !cu9Var.f && !rVar.q0) {
                            wt9 wt9Var = vt9Var.a;
                            wt9 wt9Var2 = wt9.a;
                            if (wt9Var == wt9Var2) {
                                wt9Var2 = wt9.b;
                            }
                            du9Var.getClass();
                            du9.v();
                            int i3 = du9Var.b0;
                            if (i3 != 7 && i3 != 8 && i3 != 9 && i3 != 10) {
                                if (du9Var.s != wt9Var2) {
                                    du9Var.m.b("camera facing requested: " + du9Var.s + " -> " + wt9Var2 + ", state=" + nm9.A(du9Var.b0));
                                    du9Var.s = wt9Var2;
                                    int i4 = du9Var.b0;
                                    if (i4 == 3 || i4 == 2) {
                                        du9Var.e();
                                        ks9 ks9Var = du9Var.l;
                                        ks9Var.E = wt9Var2;
                                        Handler handler = ks9Var.n;
                                        if (ks9Var.U && handler != null) {
                                            handler.post(new ko9(ks9Var, wt9Var2, (byte) 6));
                                        } else {
                                            z2 = false;
                                        }
                                        du9Var.z = z2;
                                    }
                                    du9Var.n();
                                    du9Var.o();
                                }
                                rVar.f0.H(0);
                                rVar.f0.start();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        du9 du9Var2 = rVar.Q;
                        if (du9Var2 != null && (cu9Var2 = rVar.S) != null && rVar.T != null) {
                            boolean z3 = !cu9Var2.g;
                            ks9 ks9Var2 = du9Var2.l;
                            du9.v();
                            if (du9Var2.b0 == 3 && !du9Var2.z && (i2 = du9Var2.c0) != 1) {
                                du9Var2.x = z3;
                                if (i2 == 3) {
                                    du9Var2.w(z3);
                                    ks9Var2.S(false);
                                } else {
                                    du9Var2.w(false);
                                    ks9Var2.S(z3);
                                }
                                du9Var2.o();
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
        t69 t69Var = new t69(2131624184, M, M);
        this.f0 = t69Var;
        t69Var.setCallback(imageView);
        t69Var.H(t69Var.e[0] - 1);
        imageView.setImageDrawable(t69Var);
        A();
        if (!z) {
            pm4Var.a(imageView);
            pm4Var.a(imageView2);
        } else if (atbVar != null && !atbVar.b()) {
            imageView.setInvert(0.6f);
            imageView2.setInvert(0.6f);
        }
        ImageView imageView3 = new ImageView(context);
        this.J = imageView3;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(2131232823);
        imageView3.setAlpha(0.0f);
        addView(imageView3, vxe.e(48, 48, 17));
        ut5Var.setOnTouchListener(new a7(this, (byte) 6));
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
        cu9 cu9Var;
        du9 du9Var = this.Q;
        if (du9Var != null && (cu9Var = this.S) != null) {
            if (cu9Var.a == 3) {
                return du9Var.j();
            }
            return cu9Var.b;
        }
        return 0L;
    }

    public void setRecordingUiFrameClockActive(boolean z) {
        as1 as1Var;
        if (z != this.J0) {
            this.J0 = z;
            this.I0 = 0L;
            rt5 rt5Var = this.L0;
            if (z) {
                li2.d().a(30, rt5Var);
            } else {
                li2.d().g(rt5Var);
            }
            if (this.d != z) {
                this.d = z;
                au5 au5Var = this.c;
                if (au5Var != null && (as1Var = ((ov1) ((xl6) au5Var).b).a0) != null) {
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
        pm4 pm4Var = this.K;
        if (z) {
            if (Float.isNaN(f)) {
                this.G0 = attributes.screenBrightness;
            }
            attributes.screenBrightness = 1.0f;
            pm4Var.c(null);
        } else {
            if (!Float.isNaN(f)) {
                attributes.screenBrightness = this.G0;
                this.G0 = Float.NaN;
            }
            pm4Var.d();
        }
        parentActivity.getWindow().setAttributes(attributes);
    }

    public final void A() {
        cu9 cu9Var = this.S;
        int i = this.P;
        nm4 nm4Var = this.I;
        if (cu9Var != null && cu9Var.g) {
            if (this.h0 == null) {
                t69 t69Var = new t69(2131624182, i, i);
                this.h0 = t69Var;
                t69Var.setCallback(nm4Var);
            }
            nm4Var.setImageDrawable(this.h0);
            return;
        }
        if (this.g0 == null) {
            t69 t69Var2 = new t69(2131624183, i, i);
            this.g0 = t69Var2;
            t69Var2.setCallback(nm4Var);
        }
        nm4Var.setImageDrawable(this.g0);
    }

    public final void B() {
        as1 as1Var;
        cu9 cu9Var = this.S;
        if (cu9Var != null) {
            long j = cu9Var.d;
            if (cu9Var.a == 3) {
                long min = Math.min(j, (SystemClock.elapsedRealtime() + cu9Var.b) - cu9Var.c);
                this.x0 = min;
                this.x.setProgress(((float) min) / ((float) j));
                au5 au5Var = this.c;
                if (au5Var != null && (as1Var = ((ov1) ((xl6) au5Var).b).a0) != null && as1Var.Y1) {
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
        cu9 cu9Var;
        vjc vjcVar;
        if (this.Q != null && (cu9Var = this.S) != null && (vjcVar = this.V) != null) {
            long j = cu9Var.b;
            long max = Math.max(0L, vjcVar.a);
            long j2 = this.V.b;
            if (j2 >= 0) {
                j = Math.min(j, j2);
            }
            du9 du9Var = this.Q;
            du9Var.getClass();
            du9.v();
            if (du9Var.b0 == 5) {
                long max2 = Math.max(0L, Math.min(du9Var.J, max));
                long max3 = Math.max(max2, Math.min(du9Var.J, j));
                if (max3 - max2 >= Math.min(800L, du9Var.J)) {
                    du9Var.L = max2;
                    du9Var.M = max3;
                    y74 y74Var = du9Var.X;
                    if (y74Var != null) {
                        y74Var.k1(max2);
                    }
                    du9Var.d.getClass();
                    du9Var.o();
                }
            }
        }
    }

    public final Bitmap e(Bitmap bitmap) {
        ut5 ut5Var = this.E;
        if (ut5Var.getWidth() > 0 && ut5Var.getHeight() > 0) {
            Matrix matrix = this.M;
            ut5Var.getTransform(matrix);
            if (!matrix.isIdentity()) {
                float[] fArr = this.N;
                matrix.getValues(fArr);
                float width = bitmap.getWidth() / ut5Var.getWidth();
                float height = bitmap.getHeight() / ut5Var.getHeight();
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
        du9 du9Var;
        int i;
        if (!p() && (du9Var = this.Q) != null && du9Var.a()) {
            this.W = null;
            if (z) {
                i = 0;
            } else {
                i = 6;
            }
            s(i);
            mpb mpbVar = this.U;
            if (mpbVar != null) {
                mpbVar.d(true);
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
    public zt5 getCameraContainer() {
        return this.w;
    }

    @Override
    public RectF getCameraRect() {
        ut5 ut5Var = this.E;
        int[] iArr = this.L;
        ut5Var.getLocationOnScreen(iArr);
        int i = iArr[0];
        return new RectF(i, iArr[1], ut5Var.getWidth() + i, ut5Var.getHeight() + iArr[1]);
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
        cu9 cu9Var;
        if (this.Q != null && (cu9Var = this.S) != null && cu9Var.a == 5) {
            d();
            if (i == 0) {
                this.Q.r();
            } else if (i == 1) {
                this.Q.p();
            } else if (i == 2) {
                du9 du9Var = this.Q;
                long j = f * ((float) this.S.b);
                du9Var.getClass();
                du9.v();
                if (du9Var.b0 == 5 && du9Var.X != null) {
                    long j2 = du9Var.L;
                    du9Var.X.k1(Math.max(j2, Math.min(Math.max(j2, du9Var.M - 1), j)));
                    du9Var.d.getClass();
                }
            }
        }
    }

    public final vjc i(File file, long j, lpb lpbVar) {
        long j2;
        byte b;
        short s;
        yt9 yt9Var;
        vjc vjcVar = new vjc();
        vjcVar.a = -1L;
        vjcVar.b = -1L;
        vjcVar.r = j;
        if (lpbVar == null) {
            j2 = file.length();
        } else {
            j2 = lpbVar.a;
        }
        vjcVar.q = Math.max(1L, j2);
        vjcVar.s = true;
        du9 du9Var = this.Q;
        if (du9Var != null && (yt9Var = du9Var.v) != null) {
            b = yt9Var.a;
        } else {
            b = 30;
        }
        vjcVar.n = b;
        bu9 bu9Var = this.R;
        if (bu9Var == null) {
            s = 480;
        } else {
            s = bu9Var.a;
        }
        vjcVar.h = s;
        vjcVar.k = s;
        vjcVar.i = s;
        vjcVar.l = s;
        vjcVar.o = file.getAbsolutePath();
        if (lpbVar != null) {
            vjcVar.w = lpbVar.b;
            vjcVar.x = lpbVar.c;
            vjcVar.y = lpbVar.d;
            vjcVar.z = lpbVar.e;
        }
        return vjcVar;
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
            du9 du9Var = this.Q;
            if (du9Var != null) {
                du9Var.s();
                this.Q = null;
            }
        }
        mpb mpbVar = this.U;
        if (mpbVar != null && !this.b0) {
            mpbVar.d(!this.m0);
            this.U = null;
        }
        setScreenFlashEnabled(false);
        MediaController.z().b0(false);
        x();
    }

    public final void k() {
        cu9 cu9Var;
        boolean z;
        int i;
        if (this.W != null && !this.a0 && this.Q != null && (cu9Var = this.S) != null) {
            int i2 = cu9Var.a;
            if (i2 == 5) {
                d();
            } else if (i2 != 3) {
                return;
            }
            du9 du9Var = this.Q;
            boolean z2 = this.l0;
            boolean z3 = !z2;
            du9Var.getClass();
            du9.v();
            int i3 = du9Var.b0;
            boolean z4 = false;
            if (i3 == 3 || i3 == 5) {
                du9Var.m.b("finish requested: state=" + nm9.A(du9Var.b0) + ", includeAudio=" + z3 + ", durationMs=" + du9Var.j() + ", trim=" + du9Var.L + ".." + du9Var.M);
                du9Var.C = z3;
                if (du9Var.b0 == 3) {
                    du9Var.J = du9Var.j();
                    du9Var.B = true;
                    du9Var.e();
                    du9Var.i.removeCallbacks(du9Var.Y);
                    du9Var.x(7);
                    boolean W = du9Var.l.W();
                    du9Var.F = W;
                    if (!W) {
                        du9Var.h(new IllegalStateException("Unable to stop the camera segment"));
                    }
                } else {
                    du9Var.t();
                    du9Var.x(7);
                    if (!du9Var.l() && !z2) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (du9Var.l()) {
                        i = 1;
                    } else {
                        i = 2;
                    }
                    du9Var.j.execute(new pt9(du9Var, du9Var.V, z, du9Var.W, z3, i, du9Var.U));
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
            this.d0.addUpdateListener(new qt5(this, (byte) 1));
            this.d0.start();
        }
    }

    public final void m() {
        j();
        vt5 vt5Var = this.w;
        vt5Var.setTranslationX(0.0f);
        this.z0 = 0.0f;
        vt5Var.setTranslationY(0.0f + this.y0);
        vt5Var.setImageReceiver(null);
        MediaController.z().e0();
    }

    public final void n(boolean z) {
        if (!this.p0) {
            return;
        }
        this.p0 = false;
        tt5 tt5Var = this.F;
        tt5Var.animate().cancel();
        if (z) {
            tt5Var.animate().alpha(0.0f).setDuration(120L).setInterpolator(new DecelerateInterpolator()).start();
        } else {
            tt5Var.setAlpha(0.0f);
        }
    }

    public final void o() {
        if (!this.o0) {
            return;
        }
        this.o0 = false;
        tt5 tt5Var = this.F;
        tt5Var.invalidate();
        tt5Var.animate().cancel();
        tt5Var.animate().alpha(0.0f).setDuration(120L).setInterpolator(new DecelerateInterpolator()).start();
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
            vt5 vt5Var = this.w;
            vt5Var.getLayoutParams().width = gl.M(28.0f) + i3;
            vt5Var.getLayoutParams().height = gl.M(28.0f) + i3;
            ((FrameLayout.LayoutParams) this.J.getLayoutParams()).topMargin = (i3 / 2) - gl.M(24.0f);
        }
        super.onMeasure(i, i2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
        pm4 pm4Var = this.K;
        pm4Var.b.measure(makeMeasureSpec, makeMeasureSpec2);
        pm4Var.c.measure(makeMeasureSpec, makeMeasureSpec2);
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
        du9 du9Var;
        cu9 cu9Var;
        super.onWindowVisibilityChanged(i);
        if (i != 0 && (du9Var = this.Q) != null && (cu9Var = this.S) != null) {
            if (cu9Var.a == 3) {
                r();
            } else if (cu9Var.e) {
                du9Var.p();
            }
        }
    }

    public final boolean p() {
        du9 du9Var;
        if (this.W != null && this.a0 && (du9Var = this.Q) != null) {
            du9.v();
            int i = du9Var.b0;
            new cu9(i, du9Var.J, du9Var.K, du9Var.r, du9Var.A, du9Var.z, du9Var.x);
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
            zd4.b("RoundVideo camera flip completed: elapsedMs=" + getCameraFlipElapsedMs());
            z();
        }
    }

    public final void r() {
        cu9 cu9Var;
        if (this.Q != null && (cu9Var = this.S) != null && cu9Var.a == 3) {
            s(2);
            this.Q.q();
        }
    }

    public final void s(int i) {
        if (this.k0 && i == 2) {
            return;
        }
        this.k0 = true;
        or7.f(this.h).k(or7.n2, Integer.valueOf(this.n), Integer.valueOf(i));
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
        vt5 vt5Var = this.w;
        vt5Var.setAlpha(0.0f);
        vt5Var.setScaleX(0.1f);
        vt5Var.setScaleY(0.1f);
        vt5Var.setTranslationX(0.0f);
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
            zd4.g(e, true);
        }
    }

    public final void t(boolean z) {
        Bitmap bitmap;
        ut5 ut5Var = this.E;
        if (ut5Var.isAvailable() && (bitmap = ut5Var.getBitmap(180, 180)) != null) {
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
                    or7.f(this.h).k(or7.s2, Integer.valueOf(this.n), Boolean.TRUE, Integer.valueOf((int) currentDurationMs));
                    f(false);
                    return;
                }
                if (this.S.a == 3) {
                    s(5);
                }
                this.j0 = false;
                this.W = new wt5(i2, i3, j, j2, z);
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
        tt5 tt5Var = this.F;
        if (!this.o0) {
            if (this.w0 == null) {
                try {
                    this.w0 = BitmapFactory.decodeFile(new File(org.telegram.messenger.a.h(), "icthumb.jpg").getAbsolutePath());
                } catch (Throwable unused) {
                }
            }
            Bitmap bitmap = this.w0;
            if (bitmap != null) {
                tt5Var.setImageBitmap(bitmap);
            } else {
                tt5Var.setImageResource(2131231498);
            }
            this.o0 = true;
            tt5Var.animate().cancel();
            tt5Var.setAlpha(1.0f);
            tt5Var.invalidate();
        }
        this.U = new mpb(this.h, this.r);
        this.R = (bu9) lnd.d.a();
        ut9 ut9Var = new ut9(getContext(), this.E);
        ut9Var.c = new File(org.telegram.messenger.a.h(), "cache");
        ut9Var.d = (wt9) lnd.i.a();
        ut9Var.e = this.R;
        ut9Var.h = lnd.g.a();
        ut9Var.f = (xt9) lnd.e.a();
        ut9Var.g = (yt9) lnd.f.a();
        tm0 tm0Var = lnd.h;
        tm0Var.a();
        ut9Var.i = tm0Var.e;
        ut9Var.j = this.r;
        th4 th4Var = this.M0;
        ut9Var.k = th4Var;
        mpb mpbVar = this.U;
        ut9Var.l = mpbVar;
        ut9Var.m = new t25(this, (byte) 13);
        if (ut9Var.d != null) {
            if (ut9Var.e != null) {
                if (ut9Var.h > 0) {
                    if (ut9Var.f != null) {
                        if (ut9Var.g != null) {
                            if (th4Var != null) {
                                if (mpbVar != null) {
                                    this.Q = new du9(ut9Var);
                                    MediaController.z().b0(true);
                                    du9 du9Var = this.Q;
                                    du9Var.getClass();
                                    du9.v();
                                    if (du9Var.b0 == 1) {
                                        try {
                                            du9Var.m.b("start requested");
                                            du9Var.c(true);
                                            du9Var.x(2);
                                            du9Var.l.V(du9Var.V, 0L, du9Var.s);
                                        } catch (Exception e) {
                                            du9Var.h(e);
                                        }
                                    }
                                    w(true);
                                    return;
                                }
                                rmb.g("Output listener is required");
                                return;
                            }
                            rmb.g("Session listener is required");
                            return;
                        }
                        rmb.g("Frame rate is required");
                        return;
                    }
                    rmb.g("Camera resolution is required");
                    return;
                }
                rmb.g("Video bitrate is required");
                return;
            }
            rmb.g("Output resolution is required");
            return;
        }
        rmb.g("Initial camera is required");
    }

    public final void w(boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        xt5 xt5Var = this.a;
        if (xt5Var != null) {
            ((sl1) xt5Var).b.vd.a(z, true);
        }
        AnimatorSet animatorSet = this.c0;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.c0.cancel();
        }
        MediaController.z().r0(z);
        vt5 vt5Var = this.w;
        if (z && !this.n0) {
            vt5Var.setTranslationX(0.0f);
            float measuredHeight = getMeasuredHeight() * 0.5f;
            this.z0 = measuredHeight;
            vt5Var.setTranslationY(measuredHeight + this.y0);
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
        ofFloat.addUpdateListener(new qt5(this, (byte) 0));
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
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(vt5Var, property, f5);
        float f8 = 0.1f;
        if (z) {
            f6 = 1.0f;
        } else {
            f6 = 0.1f;
        }
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(vt5Var, View.SCALE_X, f6);
        if (z) {
            f8 = 1.0f;
        }
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(vt5Var, View.SCALE_Y, f8);
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(vt5Var, View.TRANSLATION_X, f);
        if (this.l0 && z) {
            f7 = 1.0f;
        } else {
            f7 = 0.0f;
        }
        animatorSet2.playTogether(ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ObjectAnimator.ofFloat(this.J, property, f7), ofFloat);
        this.c0.setDuration(180L);
        this.c0.setInterpolator(new DecelerateInterpolator());
        if (!z) {
            this.c0.addListener(new fd5(this, (byte) 5));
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
        or7.e().k(or7.k1, 512);
    }

    public final void y() {
        cu9 cu9Var;
        du9 du9Var = this.Q;
        if (du9Var != null && (cu9Var = this.S) != null) {
            int i = cu9Var.a;
            if (i == 3) {
                r();
            } else if (i == 5) {
                du9.v();
                if (du9Var.b0 == 5 && du9Var.M - du9Var.L < du9Var.r) {
                    du9Var.R++;
                    du9Var.E = false;
                    du9Var.m.b("resume requested: trim=" + du9Var.L + ".." + du9Var.M + ", sourceDurationMs=" + du9Var.J);
                    du9Var.t();
                    du9Var.x(6);
                    du9Var.j.execute(new ge7(du9Var, du9Var.l(), du9Var.V, du9Var.U, du9Var.W, (byte) 18));
                    this.V = null;
                    this.j0 = true;
                    this.k0 = false;
                }
            }
        }
    }

    public final void z() {
        boolean z;
        vt9 vt9Var;
        cu9 cu9Var = this.S;
        boolean z2 = false;
        if (cu9Var != null && cu9Var.a == 3 && !cu9Var.f && !this.q0) {
            z = true;
        } else {
            z = false;
        }
        this.H.setEnabled(z);
        if (z && (vt9Var = this.T) != null && vt9Var.b != 1) {
            z2 = true;
        }
        this.I.setEnabled(z2);
        A();
    }
}
