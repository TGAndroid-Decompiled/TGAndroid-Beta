package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Camera;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.io.File;
import java.io.FileOutputStream;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.ActionBar.a;
import org.webrtc.RendererCommon;
public abstract class yv8 extends FrameLayout implements VoIPService.StateListener {
    public float E;
    public float F;
    public float G;
    public float H;
    public float I;
    public final float J;
    public final float K;
    private final Path L;
    public final Camera M;
    public final Matrix N;
    public final Matrix O;
    public final boolean P;
    public final dq Q;
    public final dq R;
    public final xm7 S;
    public final xm7 T;
    public final GestureDetector U;
    public ValueAnimator V;
    public boolean a;
    public final u76 b;
    public final wv8 c;
    public final xwb d;
    public final zuc[] e;
    public final puc f;
    public int h;
    public boolean n;
    public final a r;
    public float s;
    public int w;
    public int x;
    public int y;

    public yv8(Context context, float f, float f2) {
        super(context);
        String M0;
        this.h = 1;
        this.y = -1;
        this.E = 0.0f;
        this.F = 0.0f;
        this.G = 0.0f;
        this.L = new Path();
        this.M = new Camera();
        this.N = new Matrix();
        this.O = new Matrix();
        this.Q = new dq(80, 80);
        this.R = new dq(80, 80);
        this.S = new xm7(true, -10497967, -16730994, -5649306, -10833593);
        this.T = new xm7(true, -16735258, -14061833, -15151390, -12602625);
        this.J = f;
        this.K = f2;
        this.e = new zuc[3];
        psc pscVar = (psc) this;
        this.U = new GestureDetector(context, new vv8(pscVar));
        u76 u76Var = new u76((byte) 15, context, pscVar);
        this.b = u76Var;
        u76Var.setClickable(true);
        addView(u76Var, b1f.c(-1.0f, -1));
        puc pucVar = new puc(context, false, false);
        this.f = pucVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FILL;
        ouc oucVar = pucVar.d;
        oucVar.setScalingType(scalingType);
        pucVar.b0 = (byte) 1;
        pucVar.d0 = true;
        oucVar.setAlpha(0.0f);
        oucVar.setRotateTextureWithScreen(true);
        oucVar.setUseCameraRotation(true);
        addView(pucVar, b1f.c(-1.0f, -1));
        a aVar = new a(context, null);
        this.r = aVar;
        aVar.setBackButtonDrawable(new oe0(false));
        aVar.setBackgroundColor(0);
        hxb.l(aVar, 1, jwb.Wg, null);
        aVar.setOccupyStatusBar(true);
        aVar.setActionBarMenuOnItemClick(new mv8(pscVar, (byte) 2));
        addView(aVar);
        wv8 wv8Var = new wv8(pscVar, getContext());
        this.c = wv8Var;
        wv8Var.setMaxLines(1);
        wv8Var.setEllipsize(null);
        wv8Var.setMinWidth(am.M(64.0f));
        wv8Var.setTag(-1);
        wv8Var.setTextSize(1, 14.0f);
        int i = jwb.ch;
        hxb.X(wv8Var, i, null);
        wv8Var.setGravity(17);
        wv8Var.setTypeface(am.o());
        wv8Var.getPaint().setTextAlign(Paint.Align.CENTER);
        wv8Var.setContentDescription(jh6.M0(2131742811, null));
        float f3 = 8.0f;
        int M = am.M(8.0f);
        int o = vo2.o(jwb.x0(null, i, false), 76);
        wv8Var.setForeground(jwb.i0(M, M, M, M, 0, o, o));
        wv8Var.setPadding(0, am.M(12.0f), 0, am.M(12.0f));
        wv8Var.setOnClickListener(new mt8(pscVar, (byte) 6));
        addView(wv8Var, b1f.d(52, 52.0f, 81, 0.0f, 0.0f, 0.0f, 80.0f));
        xwb xwbVar = new xwb((byte) 10, context, pscVar);
        this.d = xwbVar;
        xwbVar.setClipChildren(false);
        addView(xwbVar, b1f.e(-1, 64, 80));
        int i2 = 0;
        while (i2 < this.e.length) {
            if (i2 == 0) {
                M0 = jh6.M0(2131742830, null);
            } else if (i2 == 1) {
                M0 = jh6.M0(2131742976, null);
            } else {
                M0 = jh6.M0(2131743064, null);
            }
            this.e[i2] = new zuc(context, M0);
            this.e[i2].setContentDescription(M0);
            this.e[i2].setPadding(am.M(16.0f), 0, am.M(10.0f), 0);
            this.d.addView(this.e[i2], b1f.o(-2, -1));
            this.e[i2].setOnClickListener(new w0(pscVar, i2, (byte) 20));
            i2++;
            f3 = f3;
        }
        float f4 = f3;
        setWillNotDraw(false);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            this.f.d.setMirror(sharedInstance.isFrontFaceCamera());
            this.f.d.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new Object());
            sharedInstance.setLocalSink(this.f.d, false);
        }
        u76 u76Var2 = this.b;
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setBackground(new xm7(false, -14602694, -13935795, -14395293, -14203560));
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232705);
        frameLayout.addView(imageView, b1f.d(82, 82.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
        TextView textView = new TextView(getContext());
        textView.setText(jh6.M0(2131742794, null));
        textView.setGravity(17);
        textView.setLineSpacing(am.M(2.0f), 1.0f);
        textView.setTextColor(-1);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(am.o());
        frameLayout.addView(textView, b1f.d(-1, -2.0f, 17, 21.0f, 28.0f, 21.0f, 0.0f));
        frameLayout.setTag("screencast_stub");
        frameLayout.setVisibility(8);
        u76Var2.addView(frameLayout);
        ImageView imageView2 = new ImageView(getContext());
        imageView2.setTag("image_stab");
        imageView2.setImageResource(2131231498);
        imageView2.setScaleType(ImageView.ScaleType.FIT_XY);
        u76Var2.addView(imageView2);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new nz1(pscVar, f, f2, (byte) 6));
        ofFloat.addListener(new j48(pscVar, (byte) 27));
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat2.addUpdateListener(new ue6(pscVar, (byte) 24));
        r63 r63Var = r63.f;
        ofFloat.setInterpolator(r63Var);
        ofFloat.setDuration(320L);
        ofFloat.start();
        ofFloat2.setInterpolator(r63Var);
        ofFloat2.setDuration(320L);
        ofFloat2.setStartDelay(32L);
        ofFloat2.start();
        this.d.setAlpha(0.0f);
        this.d.setScaleY(0.8f);
        this.d.setScaleX(0.8f);
        this.d.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setStartDelay(120L).setDuration(250L).start();
        this.c.setTranslationY(am.M(53.0f));
        this.c.setTranslationX((f - (am.q.x / 2.0f)) + am.M(f4) + am.M(26.0f));
        this.c.animate().translationY(0.0f).translationX(0.0f).setDuration(320L).start();
        this.P = true;
        c(1, false);
    }

    public final void a(boolean z, boolean z2) {
        if (!this.a && this.E == 1.0f) {
            psc pscVar = (psc) this;
            pscVar.W.w.T = false;
            pscVar.W.w.invalidate();
            this.a = true;
            b();
            vsc vscVar = pscVar.W;
            vscVar.o0 = null;
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            vscVar.u0.setLockOnScreen(false);
            if (z2) {
                vscVar.n0 = true;
                if (sharedInstance != null && !z) {
                    sharedInstance.requestVideoCall(false);
                    sharedInstance.setVideoState(false, 2);
                    sharedInstance.switchToSpeaker();
                }
                if (sharedInstance != null) {
                    vscVar.m(vscVar.f, sharedInstance, true);
                }
            } else if (sharedInstance != null) {
                sharedInstance.setVideoState(false, 0);
            }
            vscVar.q0 = vscVar.p0;
            vscVar.y();
            if (pscVar.W.m0 && z2) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new tv8(this, (byte) 0));
                ofFloat.setInterpolator(r63.f);
                ofFloat.setStartDelay(60L);
                ofFloat.setDuration(350L);
                ofFloat.addListener(new uv8(this, (byte) 2));
                ofFloat.start();
                this.c.animate().setStartDelay(60L).alpha(0.0f).setDuration(100L).start();
                this.r.animate().setStartDelay(60L).alpha(0.0f).setDuration(100L).start();
                this.d.animate().setStartDelay(60L).alpha(0.0f).setDuration(100L).start();
            } else if (z2) {
                animate().setStartDelay(60L).alpha(0.0f).setDuration(350L).setInterpolator(r63.f).setListener(new uv8(this, (byte) 0));
            } else {
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
                ofFloat2.addUpdateListener(new tv8(this, (byte) 1));
                ofFloat2.addListener(new uv8(this, (byte) 1));
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
                ofFloat3.addUpdateListener(new tv8(this, (byte) 2));
                r63 r63Var = r63.f;
                ofFloat2.setInterpolator(r63Var);
                ofFloat2.setDuration(320L);
                ofFloat2.start();
                ofFloat3.setInterpolator(r63Var);
                ofFloat3.setDuration(320L);
                ofFloat3.start();
                this.d.setAlpha(1.0f);
                this.d.setScaleY(1.0f);
                this.d.setScaleX(1.0f);
                this.d.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                this.c.animate().translationY(am.M(53.0f)).translationX((this.J - (am.q.x / 2.0f)) + am.M(8.0f) + am.M(26.0f)).setDuration(192L).start();
                animate().alpha(0.0f).setDuration(80L).setStartDelay(240L).start();
            }
            invalidate();
        }
    }

    public final void b() {
        puc pucVar = this.f;
        if (this.n) {
            try {
                Bitmap bitmap = pucVar.d.getBitmap();
                if (bitmap != null) {
                    Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), pucVar.d.getMatrix(), true);
                    bitmap.recycle();
                    Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 80, (int) (createBitmap.getHeight() / (createBitmap.getWidth() / 80.0f)), true);
                    if (createScaledBitmap != null) {
                        if (createScaledBitmap != createBitmap) {
                            createBitmap.recycle();
                        }
                        Utilities.blurBitmap(createScaledBitmap, 7);
                        File h = org.telegram.messenger.a.h();
                        FileOutputStream fileOutputStream = new FileOutputStream(new File(h, "cthumb" + this.h + ".jpg"));
                        createScaledBitmap.compress(Bitmap.CompressFormat.JPEG, 87, fileOutputStream);
                        fileOutputStream.close();
                        View findViewWithTag = this.b.findViewWithTag("image_stab");
                        if (findViewWithTag instanceof ImageView) {
                            ((ImageView) findViewWithTag).setImageBitmap(createScaledBitmap);
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    public final void c(int i, boolean z) {
        int i2;
        ValueAnimator ofFloat;
        if (this.w != i && (i2 = this.x) != i) {
            puc pucVar = this.f;
            if (z) {
                if (i2 == 0) {
                    if (this.h != i) {
                        this.h = i;
                        this.n = false;
                        d(true, true);
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().switchCamera();
                        }
                    } else {
                        d(false, false);
                        pucVar.animate().alpha(1.0f).setDuration(250L).start();
                    }
                } else if (i == 0) {
                    this.b.findViewWithTag("screencast_stub").setVisibility(0);
                    b();
                    d(false, false);
                    pucVar.animate().alpha(0.0f).setDuration(250L).start();
                } else {
                    b();
                    this.h = i;
                    this.n = false;
                    d(true, false);
                    pucVar.animate().alpha(0.0f).setDuration(250L).start();
                    if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().switchCamera();
                    }
                }
                int i3 = this.x;
                if (i > i3) {
                    this.y = i3;
                    this.x = i3 + 1;
                    ofFloat = ValueAnimator.ofFloat(0.1f, 1.0f);
                    this.V = ofFloat;
                } else {
                    this.y = i3;
                    this.x = i3 - 1;
                    this.w = i;
                    ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                    this.V = ofFloat;
                }
                ofFloat.addUpdateListener(new tv8(this, (byte) 3));
                this.V.addListener(new co(this, i, (byte) 6));
                this.V.setInterpolator(r63.f);
                this.V.setDuration(350L);
                this.V.start();
                return;
            }
            this.x = i;
            this.w = i;
            this.s = 0.0f;
            e();
            pucVar.setVisibility(0);
            this.n = false;
            this.h = 1;
            d(true, false);
        }
    }

    public final void d(boolean z, boolean z2) {
        Bitmap bitmap;
        ImageView imageView = (ImageView) this.b.findViewWithTag("image_stab");
        if (!z) {
            imageView.setVisibility(8);
            return;
        }
        try {
            File h = org.telegram.messenger.a.h();
            bitmap = BitmapFactory.decodeFile(new File(h, "cthumb" + this.h + ".jpg").getAbsolutePath());
        } catch (Throwable unused) {
            bitmap = null;
        }
        if (bitmap != null && bitmap.getPixel(0, 0) != 0) {
            imageView.setImageBitmap(bitmap);
        } else {
            imageView.setImageResource(2131231498);
        }
        if (z2) {
            imageView.setVisibility(0);
            imageView.setAlpha(0.0f);
            imageView.animate().alpha(1.0f).setDuration(250L).start();
            return;
        }
        imageView.setAlpha(1.0f);
        imageView.setVisibility(0);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.E < 1.0f) {
            Point point = am.q;
            int i = point.x;
            int i2 = point.y + am.m + am.n;
            float M = am.M(28.0f) - (am.M(28.0f) * this.E);
            this.L.reset();
            Path path = this.L;
            float f = this.J;
            float f2 = this.K;
            Path.Direction direction = Path.Direction.CW;
            path.addCircle(f + am.M(33.5f), f2 + am.M(26.6f), am.M(26.0f), direction);
            int M2 = am.M(52.0f);
            int M3 = am.M(52.0f);
            int X1 = am.X1(this.E, M2, i);
            int X12 = am.X1(this.E, M3, i2);
            float M4 = this.H - ((1.0f - this.E) * am.M(20.0f));
            float M5 = this.I - ((1.0f - this.E) * am.M(51.0f));
            this.L.addRoundRect(M4, M5, M4 + X1, M5 + X12, M, M, direction);
            canvas.clipPath(this.L);
        }
        if (this.G > 0.0f) {
            int[] floatingViewLocation = getFloatingViewLocation();
            float f3 = this.G;
            int i3 = floatingViewLocation[2];
            int i4 = am.q.x;
            float A = ah4.A(1.0f, f3, i4 - i3, i3) / i4;
            this.L.reset();
            this.L.addRoundRect(0.0f, 0.0f, getWidth() * A, getHeight() * A, am.M(6.0f), am.M(6.0f), Path.Direction.CW);
            canvas.translate((int) (floatingViewLocation[0] * f3), (int) (floatingViewLocation[1] * f3));
            canvas.clipPath(this.L);
            canvas.scale(A, A);
        }
        super.dispatchDraw(canvas);
    }

    public final void e() {
        zuc zucVar;
        int i = this.w;
        zuc[] zucVarArr = this.e;
        zuc zucVar2 = zucVarArr[i];
        if (i < zucVarArr.length - 1) {
            zucVar = zucVarArr[i + 1];
        } else {
            zucVar = null;
        }
        float measuredWidth = (zucVar2.getMeasuredWidth() / 2) + zucVar2.getLeft();
        float measuredWidth2 = (getMeasuredWidth() / 2) - measuredWidth;
        if (zucVar != null) {
            measuredWidth2 -= (((zucVar.getMeasuredWidth() / 2) + zucVar.getLeft()) - measuredWidth) * this.s;
        }
        int i2 = 0;
        while (true) {
            float f = 0.7f;
            if (i2 >= zucVarArr.length) {
                break;
            }
            int i3 = this.w;
            float f2 = 0.9f;
            if (i2 >= i3 && i2 <= i3 + 1) {
                float f3 = this.s;
                float f4 = 0.3f * f3;
                if (i2 == i3) {
                    f = 1.0f - f4;
                    f2 = 1.0f - (f3 * 0.1f);
                } else {
                    f = 0.7f + f4;
                    f2 = 0.9f + (f3 * 0.1f);
                }
            }
            zucVarArr[i2].setAlpha(f);
            zucVarArr[i2].setScaleX(f2);
            zucVarArr[i2].setScaleY(f2);
            zucVarArr[i2].setTranslationX(measuredWidth2);
            i2++;
        }
        this.c.invalidate();
        if (this.x == 0) {
            zucVarArr[2].setAlpha(this.s * 0.7f);
        }
        if (this.x == 2) {
            float f5 = this.s;
            if (f5 > 0.0f) {
                zucVarArr[0].setAlpha((1.0f - f5) * 0.7f);
            } else {
                zucVarArr[0].setAlpha(0.0f);
            }
        }
        if (this.x == 1) {
            if (this.y == 0) {
                zucVarArr[2].setAlpha(this.s * 0.7f);
            }
            if (this.y == 2) {
                zucVarArr[0].setAlpha((1.0f - this.s) * 0.7f);
            }
        }
    }

    public int[] getFloatingViewLocation() {
        return null;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.registerStateListener(this);
        }
    }

    @Override
    public final void onCameraFirstFrameAvailable() {
        if (!this.n) {
            this.n = true;
            if (this.x != 0) {
                this.f.animate().alpha(1.0f).setDuration(250L).start();
            }
        }
    }

    @Override
    public final void onCameraSwitch(boolean z) {
        if (VoIPService.getSharedInstance() != null) {
            this.f.d.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.unregisterStateListener(this);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        e();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        measureChildWithMargins(this.d, 0, 0, View.MeasureSpec.makeMeasureSpec(am.M(64.0f), 1073741824), 0);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    public void setBottomPadding(int i) {
        ((FrameLayout.LayoutParams) this.c.getLayoutParams()).bottomMargin = am.M(80.0f) + i;
        ((FrameLayout.LayoutParams) this.d.getLayoutParams()).bottomMargin = i;
    }

    @Override
    public final void onAudioSettingsChanged() {
    }

    @Override
    public final void onScreenOnChange(boolean z) {
    }

    @Override
    public final void onSignalBarsCountChanged(int i) {
    }

    @Override
    public final void onStateChanged(int i) {
    }

    @Override
    public final void onVideoAvailableChange(boolean z) {
    }

    @Override
    public final void onMediaStateUpdated(int i, int i2) {
    }
}
