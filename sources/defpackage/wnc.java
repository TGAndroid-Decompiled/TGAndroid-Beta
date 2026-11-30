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
public final class wnc implements VoIPService.StateListener, ap7 {
    public static boolean T = false;
    public static wnc U;
    public static wnc V;
    public static int W;
    public final int F;
    public final int G;
    public boolean H;
    public boolean I;
    public float J;
    public float K;
    public boolean L;
    public long M;
    public int N;
    public AnimatorSet P;
    public final isb a;
    public final vnc b;
    public WindowManager c;
    public WindowManager.LayoutParams d;
    public boolean e;
    public final int f;
    public final int h;
    public final View n;
    public final apc r;
    public final apc s;
    public float w;
    public ValueAnimator x;
    public final h2c y = new h2c(this, (byte) 9);
    public final float[] E = new float[2];
    public final sv O = new sv((byte) 13);
    public final tnc Q = new tnc(this, (byte) 0);
    public final tnc R = new tnc(this, (byte) 1);
    public final unc S = new Object();

    public wnc(Context context, int i, int i2, boolean z) {
        this.f = i;
        this.h = i2;
        float f = i2 * 0.4f;
        int i3 = ((int) ((f * 1.05f) - f)) / 2;
        this.G = i3;
        float f2 = i * 0.4f;
        int i4 = ((int) ((1.05f * f2) - f2)) / 2;
        this.F = i4;
        isb isbVar = new isb(this, context, context.getDrawable(2131230926));
        this.a = isbVar;
        isbVar.setWillNotDraw(false);
        isbVar.setPadding(i4, i3, i4, i3);
        vnc vncVar = new vnc(this, context);
        this.b = vncVar;
        apc apcVar = new apc(context, false, true);
        this.s = apcVar;
        apcVar.b0 = (byte) 3;
        apc apcVar2 = new apc(context, false, true);
        this.r = apcVar2;
        apcVar2.d.setMirror(true);
        vncVar.addView(apcVar);
        vncVar.addView(apcVar2);
        vncVar.setBackgroundColor(-7829368);
        isbVar.addView(vncVar);
        isbVar.setClipChildren(false);
        isbVar.setClipToPadding(false);
        if (z) {
            View view = new View(context);
            this.n = view;
            view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{en2.o(-16777216, 76), 0}));
            vncVar.addView(view, -1, gl.M(60.0f));
            ImageView imageView = new ImageView(context);
            imageView.setImageResource(2131232561);
            imageView.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
            imageView.setContentDescription(sc6.M0(2131751998, null));
            vncVar.addView(imageView, que.d(40, 40.0f, 53, 4.0f, 4.0f, 4.0f, 0.0f));
            ImageView imageView2 = new ImageView(context);
            imageView2.setImageResource(2131232562);
            imageView2.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
            imageView2.setContentDescription(sc6.M0(2131747536, null));
            vncVar.addView(imageView2, que.d(40, 40.0f, 51, 4.0f, 4.0f, 4.0f, 0.0f));
            imageView.setOnClickListener(new x00((byte) 17));
            imageView2.setOnClickListener(new slb(this, context, (byte) 16));
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.registerStateListener(this);
        }
        g();
    }

    public static void a(LaunchActivity launchActivity) {
        wnc wncVar = U;
        if (wncVar != null && V == null && !T && wncVar.a.getParent() != null && Settings.canDrawOverlays(launchActivity) != wncVar.e) {
            int i = wncVar.N;
            int i2 = wncVar.f;
            int i3 = wncVar.h;
            b();
            f(launchActivity, i, i2, i3, 0);
        }
    }

    public static void b() {
        if (T) {
            return;
        }
        wnc wncVar = V;
        if (wncVar != null) {
            wncVar.c();
        }
        wnc wncVar2 = U;
        if (wncVar2 != null) {
            wncVar2.c();
        }
        V = null;
        U = null;
        xnc.c();
    }

    public static wnc d() {
        wnc wncVar = V;
        if (wncVar != null) {
            return wncVar;
        }
        return U;
    }

    public static void f(Activity activity, int i, int i2, int i3, int i4) {
        WindowManager windowManager;
        if (U == null && VideoCapturerDevice.eglBase != null) {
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
            wnc wncVar = new wnc(activity, i2, i3, false);
            U = wncVar;
            wncVar.e = Settings.canDrawOverlays(activity);
            if (U.e) {
                windowManager = (WindowManager) a.b.getSystemService("window");
            } else {
                windowManager = (WindowManager) activity.getSystemService("window");
            }
            wnc wncVar2 = U;
            wncVar2.N = i;
            wncVar2.c = windowManager;
            wncVar2.d = layoutParams;
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("voippipconfig", 0);
            float f5 = sharedPreferences.getFloat("relativeX", 1.0f);
            float f6 = sharedPreferences.getFloat("relativeY", 0.0f);
            wnc wncVar3 = U;
            wncVar3.getClass();
            Point point = gl.q;
            float f7 = point.x;
            float f8 = point.y;
            float M = gl.M(16.0f);
            float M2 = gl.M(16.0f);
            float M3 = gl.M(60.0f);
            float M4 = gl.M(16.0f);
            float f9 = wncVar3.f * 0.25f;
            float f10 = wncVar3.h * 0.25f;
            vnc vncVar = wncVar3.b;
            if (vncVar.getMeasuredWidth() != 0) {
                f9 = vncVar.getMeasuredWidth();
            }
            if (vncVar.getMeasuredWidth() != 0) {
                f10 = vncVar.getMeasuredHeight();
            }
            WindowManager.LayoutParams layoutParams2 = wncVar3.d;
            layoutParams2.x = (int) (((((f7 - M) - M2) - f9) * f5) - (wncVar3.F - M));
            layoutParams2.y = (int) (((((f8 - M3) - M4) - f10) * f6) - (wncVar3.G - M3));
            gl.O3(wncVar3.c, wncVar3.a, layoutParams2);
            ep7.e().a(U, ep7.D2);
            windowManager.addView(U.a, layoutParams);
            U.r.d.b(VideoCapturerDevice.eglBase.getEglBaseContext(), null);
            U.s.d.b(VideoCapturerDevice.eglBase.getEglBaseContext(), U.S);
            if (i4 == 0) {
                U.a.setScaleX(0.5f);
                U.a.setScaleY(0.5f);
                U.a.setAlpha(0.0f);
                U.a.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).start();
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                    wnc wncVar4 = U;
                    sharedInstance.setSinks(wncVar4.r.d, wncVar4.s.d);
                }
            } else if (i4 == 1) {
                U.a.setAlpha(0.0f);
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    wnc wncVar5 = U;
                    sharedInstance2.setBackgroundSinks(wncVar5.r.d, wncVar5.s.d);
                }
            }
            xnc.c();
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
            vnc vncVar = this.b;
            float[] fArr = this.E;
            int i = vnc.h;
            vncVar.getClass();
            Point point = gl.q;
            wnc wncVar = vncVar.f;
            int i2 = wncVar.d.x;
            vnc vncVar2 = wncVar.b;
            float left = vncVar2.getLeft() + i2;
            float f = vncVar.b;
            fArr[0] = (left - f) / (((point.x - f) - vncVar.c) - vncVar2.getMeasuredWidth());
            float top = vncVar2.getTop() + wncVar.d.y;
            float f2 = vncVar.d;
            fArr[1] = (top - f2) / (((point.y - f2) - vncVar.e) - vncVar2.getMeasuredHeight());
            fArr[0] = Math.min(1.0f, Math.max(0.0f, fArr[0]));
            fArr[1] = Math.min(1.0f, Math.max(0.0f, fArr[1]));
            a.b.getSharedPreferences("voippipconfig", 0).edit().putFloat("relativeX", Math.min(1.0f, Math.max(0.0f, this.E[0]))).putFloat("relativeY", Math.min(1.0f, Math.max(0.0f, this.E[1]))).apply();
            try {
                this.c.removeView(this.a);
            } catch (Throwable th) {
                yc4.g(th, true);
            }
        }
        ep7.e().n(this, ep7.D2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.D2) {
            b();
        }
    }

    public final void e() {
        VoIPService sharedInstance;
        if (!this.e && !oye.a(a.b) && (sharedInstance = VoIPService.getSharedInstance()) != null && this.H) {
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
        boolean z4 = this.I;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        float f = 1.0f;
        if (sharedInstance != null) {
            if (sharedInstance.getRemoteVideoState() == 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.I = z2;
            if (sharedInstance.getVideoState(false) != 2 && sharedInstance.getVideoState(false) != 1) {
                z3 = false;
            } else {
                z3 = true;
            }
            this.H = z3;
            apc apcVar = this.r;
            apcVar.d.setMirror(sharedInstance.isFrontFaceCamera());
            apcVar.setIsScreencast(sharedInstance.isScreencast());
            apcVar.d(false, 1.0f);
        }
        boolean z5 = this.I;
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
            if (!this.I) {
                f = 0.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.x = ofFloat;
            ofFloat.addUpdateListener(this.y);
            this.x.setDuration(300L).setInterpolator(t43.f);
            this.x.start();
        }
    }

    @Override
    public final void onCameraSwitch(boolean z) {
        g();
    }

    @Override
    public final void onMediaStateUpdated(int i, int i2) {
        xnc.c();
        g();
    }

    @Override
    public final void onScreenOnChange(boolean z) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (!z) {
                if (this.H) {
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
            gl.e3(new bva((byte) 10), 200L);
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
