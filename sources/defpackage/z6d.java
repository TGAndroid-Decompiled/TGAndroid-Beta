package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.provider.Settings;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
public final class z6d implements VoIPService.StateListener, r28 {
    public static boolean W = false;
    public static z6d X;
    public static z6d Y;
    public static int Z;
    public final int I;
    public final int J;
    public boolean K;
    public boolean L;
    public float M;
    public float N;
    public boolean O;
    public long P;
    public int Q;
    public AnimatorSet S;
    public final b9c a;
    public final y6d b;
    public WindowManager c;
    public WindowManager.LayoutParams d;
    public boolean e;
    public final int f;
    public final int h;
    public final View n;
    public final f8d r;
    public final f8d s;
    public float w;
    public ValueAnimator x;
    public final grb y = new grb(this, (byte) 25);
    public final float[] H = new float[2];
    public final rx R = new rx((byte) 13);
    public final w6d T = new w6d(this, (byte) 0);
    public final w6d U = new w6d(this, (byte) 1);
    public final x6d V = new Object();

    public z6d(Context context, int i, int i2, boolean z) {
        this.f = i;
        this.h = i2;
        float f = i2 * 0.4f;
        int i3 = ((int) ((f * 1.05f) - f)) / 2;
        this.J = i3;
        float f2 = i * 0.4f;
        int i4 = ((int) ((1.05f * f2) - f2)) / 2;
        this.I = i4;
        b9c b9cVar = new b9c(this, context, context.getDrawable(2131230927));
        this.a = b9cVar;
        b9cVar.setWillNotDraw(false);
        b9cVar.setPadding(i4, i3, i4, i3);
        y6d y6dVar = new y6d(this, context);
        this.b = y6dVar;
        f8d f8dVar = new f8d(context, false, true);
        this.s = f8dVar;
        f8dVar.e0 = (byte) 3;
        f8d f8dVar2 = new f8d(context, false, true);
        this.r = f8dVar2;
        f8dVar2.d.setMirror(true);
        y6dVar.addView(f8dVar);
        y6dVar.addView(f8dVar2);
        y6dVar.setBackgroundColor(-7829368);
        b9cVar.addView(y6dVar);
        b9cVar.setClipChildren(false);
        b9cVar.setClipToPadding(false);
        if (z) {
            View view = new View(context);
            this.n = view;
            view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{mr2.p(-16777216, 76), 0}));
            y6dVar.addView(view, -1, cn.M(60.0f));
            ImageView imageView = new ImageView(context);
            imageView.setImageResource(2131232573);
            imageView.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
            imageView.setContentDescription(uo6.M0(2131751964, null));
            y6dVar.addView(imageView, eff.d(40, 40.0f, 53, 4.0f, 4.0f, 4.0f, 0.0f));
            ImageView imageView2 = new ImageView(context);
            imageView2.setImageResource(2131232574);
            imageView2.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
            imageView2.setContentDescription(uo6.M0(2131747382, null));
            y6dVar.addView(imageView2, eff.d(40, 40.0f, 51, 4.0f, 4.0f, 4.0f, 0.0f));
            imageView.setOnClickListener(new q30((byte) 17));
            imageView2.setOnClickListener(new i1c(this, context, (byte) 18));
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.registerStateListener(this);
        }
        g();
    }

    public static void a(LaunchActivity launchActivity) {
        z6d z6dVar = X;
        if (z6dVar != null && Y == null && !W && z6dVar.a.getParent() != null && Settings.canDrawOverlays(launchActivity) != z6dVar.e) {
            int i = z6dVar.Q;
            int i2 = z6dVar.f;
            int i3 = z6dVar.h;
            b();
            f(launchActivity, i, i2, i3, 0);
        }
    }

    public static void b() {
        if (W) {
            return;
        }
        z6d z6dVar = Y;
        if (z6dVar != null) {
            z6dVar.c();
        }
        z6d z6dVar2 = X;
        if (z6dVar2 != null) {
            z6dVar2.c();
        }
        Y = null;
        X = null;
        a7d.d();
    }

    public static z6d d() {
        z6d z6dVar = Y;
        if (z6dVar != null) {
            return z6dVar;
        }
        return X;
    }

    public static void f(Activity activity, int i, int i2, int i3, int i4) {
        WindowManager windowManager;
        if (X == null && VideoCapturerDevice.eglBase != null) {
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            float f = i3;
            float f2 = f * 0.4f;
            float f3 = i2;
            float f4 = 0.4f * f3;
            layoutParams.height = (int) ((f * 0.25f) + ((((int) ((f2 * 1.05f) - f2)) / 2) << 1));
            layoutParams.width = (int) ((f3 * 0.25f) + ((((int) ((1.05f * f4) - f4)) / 2) << 1));
            layoutParams.gravity = 51;
            layoutParams.format = -3;
            if (Settings.canDrawOverlays(activity)) {
                if (Build.VERSION.SDK_INT >= 26) {
                    layoutParams.type = 2038;
                } else {
                    layoutParams.type = 2003;
                }
            } else {
                layoutParams.type = 2;
            }
            layoutParams.flags = 16778120;
            z6d z6dVar = new z6d(activity, i2, i3, false);
            X = z6dVar;
            z6dVar.e = Settings.canDrawOverlays(activity);
            if (X.e) {
                windowManager = (WindowManager) a.b.getSystemService("window");
            } else {
                windowManager = (WindowManager) activity.getSystemService("window");
            }
            z6d z6dVar2 = X;
            z6dVar2.Q = i;
            z6dVar2.c = windowManager;
            z6dVar2.d = layoutParams;
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("voippipconfig", 0);
            float f5 = sharedPreferences.getFloat("relativeX", 1.0f);
            float f6 = sharedPreferences.getFloat("relativeY", 0.0f);
            z6d z6dVar3 = X;
            z6dVar3.getClass();
            Point point = cn.q;
            float f7 = point.x;
            float f8 = point.y;
            float M = cn.M(16.0f);
            float M2 = cn.M(16.0f);
            float M3 = cn.M(60.0f);
            float M4 = cn.M(16.0f);
            float f9 = z6dVar3.f * 0.25f;
            float f10 = z6dVar3.h * 0.25f;
            y6d y6dVar = z6dVar3.b;
            if (y6dVar.getMeasuredWidth() != 0) {
                f9 = y6dVar.getMeasuredWidth();
            }
            if (y6dVar.getMeasuredWidth() != 0) {
                f10 = y6dVar.getMeasuredHeight();
            }
            WindowManager.LayoutParams layoutParams2 = z6dVar3.d;
            layoutParams2.x = (int) (((((f7 - M) - M2) - f9) * f5) - (z6dVar3.I - M));
            layoutParams2.y = (int) (((((f8 - M3) - M4) - f10) * f6) - (z6dVar3.J - M3));
            cn.R3(z6dVar3.c, z6dVar3.a, layoutParams2);
            v28.e().a(X, v28.E2);
            windowManager.addView(X.a, layoutParams);
            X.r.d.b(VideoCapturerDevice.eglBase.getEglBaseContext(), null);
            X.s.d.b(VideoCapturerDevice.eglBase.getEglBaseContext(), X.V);
            if (i4 == 0) {
                X.a.setScaleX(0.5f);
                X.a.setScaleY(0.5f);
                X.a.setAlpha(0.0f);
                X.a.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).start();
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                    z6d z6dVar4 = X;
                    sharedInstance.setSinks(z6dVar4.r.d, z6dVar4.s.d);
                }
            } else if (i4 == 1) {
                X.a.setAlpha(0.0f);
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    z6d z6dVar5 = X;
                    sharedInstance2.setBackgroundSinks(z6dVar5.r.d, z6dVar5.s.d);
                }
            }
            a7d.d();
        }
    }

    public final void c() {
        this.r.d.e();
        this.s.d.e();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.unregisterStateListener(this);
        }
        this.a.setVisibility(8);
        if (this.a.getParent() != null) {
            y6d y6dVar = this.b;
            float[] fArr = this.H;
            int i = y6d.h;
            y6dVar.getClass();
            Point point = cn.q;
            z6d z6dVar = y6dVar.f;
            int i2 = z6dVar.d.x;
            y6d y6dVar2 = z6dVar.b;
            float left = y6dVar2.getLeft() + i2;
            float f = y6dVar.b;
            fArr[0] = (left - f) / (((point.x - f) - y6dVar.c) - y6dVar2.getMeasuredWidth());
            float top = y6dVar2.getTop() + z6dVar.d.y;
            float f2 = y6dVar.d;
            fArr[1] = (top - f2) / (((point.y - f2) - y6dVar.e) - y6dVar2.getMeasuredHeight());
            fArr[0] = Math.min(1.0f, Math.max(0.0f, fArr[0]));
            fArr[1] = Math.min(1.0f, Math.max(0.0f, fArr[1]));
            a.b.getSharedPreferences("voippipconfig", 0).edit().putFloat("relativeX", Math.min(1.0f, Math.max(0.0f, this.H[0]))).putFloat("relativeY", Math.min(1.0f, Math.max(0.0f, this.H[1]))).apply();
            try {
                this.c.removeView(this.a);
            } catch (Throwable th) {
                rk4.g(th, true);
            }
        }
        v28.e().n(this, v28.E2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.E2) {
            b();
        }
    }

    public final void e() {
        VoIPService sharedInstance;
        if (!this.e && !mjf.a(a.b) && (sharedInstance = VoIPService.getSharedInstance()) != null && this.K) {
            sharedInstance.setVideoState(false, 1);
        }
    }

    public final void g() {
        boolean z;
        boolean z2;
        boolean z3;
        if (this.b.getMeasuredWidth() != 0) {
            z = true;
        } else {
            z = false;
        }
        boolean z4 = this.L;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        float f = 1.0f;
        if (sharedInstance != null) {
            if (sharedInstance.getRemoteVideoState() == 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.L = z2;
            if (sharedInstance.getVideoState(false) != 2 && sharedInstance.getVideoState(false) != 1) {
                z3 = false;
            } else {
                z3 = true;
            }
            this.K = z3;
            f8d f8dVar = this.r;
            f8dVar.d.setMirror(sharedInstance.isFrontFaceCamera());
            f8dVar.setIsScreencast(sharedInstance.isScreencast());
            f8dVar.d(false, 1.0f);
        }
        boolean z5 = this.L;
        if (!z) {
            if (!z5) {
                f = 0.0f;
            }
            this.w = f;
        } else if (z4 != z5) {
            ValueAnimator valueAnimator = this.x;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f2 = this.w;
            if (!this.L) {
                f = 0.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.x = ofFloat;
            ofFloat.addUpdateListener(this.y);
            this.x.setDuration(300L).setInterpolator(k93.f);
            this.x.start();
        }
    }

    @Override
    public final void onCameraSwitch(boolean z) {
        g();
    }

    @Override
    public final void onMediaStateUpdated(int i, int i2) {
        a7d.d();
        g();
    }

    @Override
    public final void onScreenOnChange(boolean z) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (!z) {
                if (this.K) {
                    sharedInstance.setVideoState(false, 1);
                }
            } else if (sharedInstance.getVideoState(false) == 1) {
                sharedInstance.setVideoState(false, 2);
            }
        }
    }

    @Override
    public final void onStateChanged(int i) {
        if (i == 11 || i == 17 || i == 4 || i == 10) {
            cn.h3(new ebb((byte) 12), 200L);
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null) {
            b();
        } else if (i == 3 && !sharedInstance.isVideoAvailable()) {
            b();
        } else {
            g();
        }
    }

    @Override
    public final void onAudioSettingsChanged() {
    }

    @Override
    public final void onCameraFirstFrameAvailable() {
    }

    @Override
    public final void onSignalBarsCountChanged(int i) {
    }

    @Override
    public final void onVideoAvailableChange(boolean z) {
    }
}
