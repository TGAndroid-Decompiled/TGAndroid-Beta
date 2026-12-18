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
public abstract class w39 extends FrameLayout implements VoIPService.StateListener {
    public float H;
    public float I;
    public float J;
    public float K;
    public float L;
    public final float M;
    public final float N;
    private final Path O;
    public final Camera P;
    public final Matrix Q;
    public final Matrix R;
    public final boolean S;
    public final fq T;
    public final fq U;
    public final rt7 V;
    public final rt7 W;
    public boolean a;
    public final GestureDetector a0;
    public final la6 b;
    public ValueAnimator b0;
    public final u39 c;
    public final y6c d;
    public final p7d[] e;
    public final e7d f;
    public int h;
    public boolean n;
    public final a r;
    public float s;
    public int w;
    public int x;
    public int y;

    public w39(Context context, float f, float f2) {
        super(context);
        String M0;
        this.h = 1;
        this.y = -1;
        this.H = 0.0f;
        this.I = 0.0f;
        this.J = 0.0f;
        this.O = new Path();
        this.P = new Camera();
        this.Q = new Matrix();
        this.R = new Matrix();
        this.T = new fq(80, 80);
        this.U = new fq(80, 80);
        this.V = new rt7(true, -10497967, -16730994, -5649306, -10833593);
        this.W = new rt7(true, -16735258, -14061833, -15151390, -12602625);
        this.M = f;
        this.N = f2;
        this.e = new p7d[3];
        c5d c5dVar = (c5d) this;
        this.a0 = new GestureDetector(context, new t39(c5dVar));
        la6 la6Var = new la6((byte) 16, context, c5dVar);
        this.b = la6Var;
        la6Var.setClickable(true);
        addView(la6Var, zdf.c(-1.0f, -1));
        e7d e7dVar = new e7d(context, false, false);
        this.f = e7dVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FILL;
        d7d d7dVar = e7dVar.d;
        d7dVar.setScalingType(scalingType);
        e7dVar.e0 = (byte) 1;
        e7dVar.g0 = true;
        d7dVar.setAlpha(0.0f);
        d7dVar.setRotateTextureWithScreen(true);
        d7dVar.setUseCameraRotation(true);
        addView(e7dVar, zdf.c(-1.0f, -1));
        a aVar = new a(context, null);
        this.r = aVar;
        aVar.setBackButtonDrawable(new af0(false));
        aVar.setBackgroundColor(0);
        m7c.l(aVar, 1, j6c.Qg, null);
        aVar.setOccupyStatusBar(true);
        aVar.setActionBarMenuOnItemClick(new h39(c5dVar, (byte) 3));
        addView(aVar);
        u39 u39Var = new u39(c5dVar, getContext());
        this.c = u39Var;
        u39Var.setMaxLines(1);
        u39Var.setEllipsize(null);
        u39Var.setMinWidth(cm.M(64.0f));
        u39Var.setTag(-1);
        u39Var.setTextSize(1, 14.0f);
        int i = j6c.Wg;
        m7c.X(u39Var, i, null);
        u39Var.setGravity(17);
        u39Var.setTypeface(cm.o());
        u39Var.getPaint().setTextAlign(Paint.Align.CENTER);
        u39Var.setContentDescription(on6.M0(2131742758, null));
        int M = cm.M(8.0f);
        int o = lq2.o(j6c.v0(null, i, false), 76);
        u39Var.setForeground(j6c.g0(M, M, M, M, 0, o, o));
        u39Var.setPadding(0, cm.M(12.0f), 0, cm.M(12.0f));
        u39Var.setOnClickListener(new b19(c5dVar, (byte) 7));
        addView(u39Var, zdf.d(52, 52.0f, 81, 0.0f, 0.0f, 0.0f, 80.0f));
        y6c y6cVar = new y6c((byte) 11, context, c5dVar);
        this.d = y6cVar;
        y6cVar.setClipChildren(false);
        addView(y6cVar, zdf.e(-1, 64, 80));
        for (int i2 = 0; i2 < this.e.length; i2++) {
            if (i2 == 0) {
                M0 = on6.M0(2131742777, null);
            } else if (i2 == 1) {
                M0 = on6.M0(2131742923, null);
            } else {
                M0 = on6.M0(2131743011, null);
            }
            this.e[i2] = new p7d(context, M0);
            this.e[i2].setContentDescription(M0);
            this.e[i2].setPadding(cm.M(16.0f), 0, cm.M(10.0f), 0);
            this.d.addView(this.e[i2], zdf.o(-2, -1));
            this.e[i2].setOnClickListener(new v0(c5dVar, i2, (byte) 20));
        }
        setWillNotDraw(false);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            this.f.d.setMirror(sharedInstance.isFrontFaceCamera());
            this.f.d.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new Object());
            sharedInstance.setLocalSink(this.f.d, false);
        }
        la6 la6Var2 = this.b;
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setBackground(new rt7(false, -14602694, -13935795, -14395293, -14203560));
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232709);
        frameLayout.addView(imageView, zdf.d(82, 82.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
        TextView textView = new TextView(getContext());
        textView.setText(on6.M0(2131742741, null));
        textView.setGravity(17);
        textView.setLineSpacing(cm.M(2.0f), 1.0f);
        textView.setTextColor(-1);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(cm.o());
        frameLayout.addView(textView, zdf.d(-1, -2.0f, 17, 21.0f, 28.0f, 21.0f, 0.0f));
        frameLayout.setTag("screencast_stub");
        frameLayout.setVisibility(8);
        la6Var2.addView(frameLayout);
        ImageView imageView2 = new ImageView(getContext());
        imageView2.setTag("image_stab");
        imageView2.setImageResource(2131231500);
        imageView2.setScaleType(ImageView.ScaleType.FIT_XY);
        la6Var2.addView(imageView2);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new m02(c5dVar, f, f2, (byte) 8));
        ofFloat.addListener(new ra8(c5dVar, (byte) 28));
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat2.addUpdateListener(new yk6(c5dVar, (byte) 26));
        i83 i83Var = i83.f;
        ofFloat.setInterpolator(i83Var);
        ofFloat.setDuration(320L);
        ofFloat.start();
        ofFloat2.setInterpolator(i83Var);
        ofFloat2.setDuration(320L);
        ofFloat2.setStartDelay(32L);
        ofFloat2.start();
        this.d.setAlpha(0.0f);
        this.d.setScaleY(0.8f);
        this.d.setScaleX(0.8f);
        this.d.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setStartDelay(120L).setDuration(250L).start();
        this.c.setTranslationY(cm.M(53.0f));
        this.c.setTranslationX((f - (cm.q.x / 2.0f)) + cm.M(8.0f) + cm.M(26.0f));
        this.c.animate().translationY(0.0f).translationX(0.0f).setDuration(320L).start();
        this.S = true;
        c(1, false);
    }

    public final void a(boolean z, boolean z2) {
        if (!this.a && this.H == 1.0f) {
            c5d c5dVar = (c5d) this;
            c5dVar.c0.w.W = false;
            c5dVar.c0.w.invalidate();
            this.a = true;
            b();
            i5d i5dVar = c5dVar.c0;
            i5dVar.r0 = null;
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            i5dVar.x0.setLockOnScreen(false);
            if (z2) {
                i5dVar.q0 = true;
                if (sharedInstance != null && !z) {
                    sharedInstance.requestVideoCall(false);
                    sharedInstance.setVideoState(false, 2);
                    sharedInstance.switchToSpeaker();
                }
                if (sharedInstance != null) {
                    i5dVar.m(i5dVar.f, sharedInstance, true);
                }
            } else if (sharedInstance != null) {
                sharedInstance.setVideoState(false, 0);
            }
            i5dVar.t0 = i5dVar.s0;
            i5dVar.y();
            if (c5dVar.c0.p0 && z2) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new r39(this, (byte) 0));
                ofFloat.setInterpolator(i83.f);
                ofFloat.setStartDelay(60L);
                ofFloat.setDuration(350L);
                ofFloat.addListener(new s39(this, (byte) 2));
                ofFloat.start();
                this.c.animate().setStartDelay(60L).alpha(0.0f).setDuration(100L).start();
                this.r.animate().setStartDelay(60L).alpha(0.0f).setDuration(100L).start();
                this.d.animate().setStartDelay(60L).alpha(0.0f).setDuration(100L).start();
            } else if (z2) {
                animate().setStartDelay(60L).alpha(0.0f).setDuration(350L).setInterpolator(i83.f).setListener(new s39(this, (byte) 0));
            } else {
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
                ofFloat2.addUpdateListener(new r39(this, (byte) 1));
                ofFloat2.addListener(new s39(this, (byte) 1));
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
                ofFloat3.addUpdateListener(new r39(this, (byte) 2));
                i83 i83Var = i83.f;
                ofFloat2.setInterpolator(i83Var);
                ofFloat2.setDuration(320L);
                ofFloat2.start();
                ofFloat3.setInterpolator(i83Var);
                ofFloat3.setDuration(320L);
                ofFloat3.start();
                this.d.setAlpha(1.0f);
                this.d.setScaleY(1.0f);
                this.d.setScaleX(1.0f);
                this.d.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                this.c.animate().translationY(cm.M(53.0f)).translationX((this.M - (cm.q.x / 2.0f)) + cm.M(8.0f) + cm.M(26.0f)).setDuration(192L).start();
                animate().alpha(0.0f).setDuration(80L).setStartDelay(240L).start();
            }
            invalidate();
        }
    }

    public final void b() {
        e7d e7dVar = this.f;
        if (this.n) {
            try {
                Bitmap bitmap = e7dVar.d.getBitmap();
                if (bitmap != null) {
                    Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), e7dVar.d.getMatrix(), true);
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
            e7d e7dVar = this.f;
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
                        e7dVar.animate().alpha(1.0f).setDuration(250L).start();
                    }
                } else if (i == 0) {
                    this.b.findViewWithTag("screencast_stub").setVisibility(0);
                    b();
                    d(false, false);
                    e7dVar.animate().alpha(0.0f).setDuration(250L).start();
                } else {
                    b();
                    this.h = i;
                    this.n = false;
                    d(true, false);
                    e7dVar.animate().alpha(0.0f).setDuration(250L).start();
                    if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().switchCamera();
                    }
                }
                int i3 = this.x;
                if (i > i3) {
                    this.y = i3;
                    this.x = i3 + 1;
                    ofFloat = ValueAnimator.ofFloat(0.1f, 1.0f);
                    this.b0 = ofFloat;
                } else {
                    this.y = i3;
                    this.x = i3 - 1;
                    this.w = i;
                    ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                    this.b0 = ofFloat;
                }
                ofFloat.addUpdateListener(new r39(this, (byte) 3));
                this.b0.addListener(new fo(this, i, (byte) 6));
                this.b0.setInterpolator(i83.f);
                this.b0.setDuration(350L);
                this.b0.start();
                return;
            }
            this.x = i;
            this.w = i;
            this.s = 0.0f;
            e();
            e7dVar.setVisibility(0);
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
            imageView.setImageResource(2131231500);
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
        if (this.H < 1.0f) {
            Point point = cm.q;
            int i = point.x;
            int i2 = point.y + cm.m + cm.n;
            float M = cm.M(28.0f) - (cm.M(28.0f) * this.H);
            this.O.reset();
            Path path = this.O;
            float f = this.M;
            float f2 = this.N;
            Path.Direction direction = Path.Direction.CW;
            path.addCircle(f + cm.M(33.5f), f2 + cm.M(26.6f), cm.M(26.0f), direction);
            int M2 = cm.M(52.0f);
            int M3 = cm.M(52.0f);
            int X1 = cm.X1(this.H, M2, i);
            int X12 = cm.X1(this.H, M3, i2);
            float M4 = this.K - ((1.0f - this.H) * cm.M(20.0f));
            float M5 = this.L - ((1.0f - this.H) * cm.M(51.0f));
            this.O.addRoundRect(M4, M5, M4 + X1, M5 + X12, M, M, direction);
            canvas.clipPath(this.O);
        }
        if (this.J > 0.0f) {
            int[] floatingViewLocation = getFloatingViewLocation();
            float f3 = this.J;
            int i3 = floatingViewLocation[2];
            int i4 = cm.q.x;
            float z = nk4.z(1.0f, f3, i4 - i3, i3) / i4;
            this.O.reset();
            this.O.addRoundRect(0.0f, 0.0f, getWidth() * z, getHeight() * z, cm.M(6.0f), cm.M(6.0f), Path.Direction.CW);
            canvas.translate((int) (floatingViewLocation[0] * f3), (int) (floatingViewLocation[1] * f3));
            canvas.clipPath(this.O);
            canvas.scale(z, z);
        }
        super.dispatchDraw(canvas);
    }

    public final void e() {
        p7d p7dVar;
        int i = this.w;
        p7d[] p7dVarArr = this.e;
        p7d p7dVar2 = p7dVarArr[i];
        if (i < p7dVarArr.length - 1) {
            p7dVar = p7dVarArr[i + 1];
        } else {
            p7dVar = null;
        }
        float measuredWidth = (p7dVar2.getMeasuredWidth() / 2) + p7dVar2.getLeft();
        float measuredWidth2 = (getMeasuredWidth() / 2) - measuredWidth;
        if (p7dVar != null) {
            measuredWidth2 -= (((p7dVar.getMeasuredWidth() / 2) + p7dVar.getLeft()) - measuredWidth) * this.s;
        }
        int i2 = 0;
        while (true) {
            float f = 0.7f;
            if (i2 >= p7dVarArr.length) {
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
            p7dVarArr[i2].setAlpha(f);
            p7dVarArr[i2].setScaleX(f2);
            p7dVarArr[i2].setScaleY(f2);
            p7dVarArr[i2].setTranslationX(measuredWidth2);
            i2++;
        }
        this.c.invalidate();
        if (this.x == 0) {
            p7dVarArr[2].setAlpha(this.s * 0.7f);
        }
        if (this.x == 2) {
            float f5 = this.s;
            if (f5 > 0.0f) {
                p7dVarArr[0].setAlpha((1.0f - f5) * 0.7f);
            } else {
                p7dVarArr[0].setAlpha(0.0f);
            }
        }
        if (this.x == 1) {
            if (this.y == 0) {
                p7dVarArr[2].setAlpha(this.s * 0.7f);
            }
            if (this.y == 2) {
                p7dVarArr[0].setAlpha((1.0f - this.s) * 0.7f);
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
        measureChildWithMargins(this.d, 0, 0, View.MeasureSpec.makeMeasureSpec(cm.M(64.0f), 1073741824), 0);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    public void setBottomPadding(int i) {
        ((FrameLayout.LayoutParams) this.c.getLayoutParams()).bottomMargin = cm.M(80.0f) + i;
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
