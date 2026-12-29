package defpackage;

import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.voip.VoIPService;
public final class xh5 extends FrameLayout implements ax7, VoIPService.StateListener {
    public float H;
    public final int I;
    public final lc9 J;
    public final ic9 K;
    public boolean L;
    public final wh5[] M;
    public boolean N;
    public float O;
    public float P;
    public final OvershootInterpolator Q;
    public float R;
    public final Paint a;
    public final hm0 b;
    public final hm0 c;
    public float d;
    public float e;
    public float f;
    public wh5 h;
    public wh5 n;
    public float r;
    public boolean s;
    public float w;
    public final LinearGradient x;
    public final Matrix y;

    public xh5(Context context, int i) {
        super(context);
        this.a = new Paint(1);
        this.b = new hm0(8);
        this.c = new hm0(9);
        this.r = 1.0f;
        this.y = new Matrix();
        this.H = 0.0f;
        this.M = new wh5[4];
        this.Q = new OvershootInterpolator();
        this.I = i;
        for (int i2 = 0; i2 < 4; i2++) {
            this.M[i2] = new wh5(i2);
        }
        this.b.b = nm.M(37.0f);
        this.b.a = nm.M(32.0f);
        this.c.b = nm.M(37.0f);
        this.c.a = nm.M(32.0f);
        this.b.b();
        this.c.b();
        ic9 ic9Var = new ic9(2131624349, nm.M(22.0f), nm.M(30.0f), true, null);
        this.K = ic9Var;
        setWillNotDraw(false);
        ?? imageView = new ImageView(context);
        this.J = imageView;
        imageView.setAnimation(ic9Var);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView);
        this.x = new LinearGradient(0.0f, 0.0f, nm.M(350.0f), 0.0f, new int[]{-2801343, -561538, 0}, new float[]{0.0f, 0.4f, 1.0f}, Shader.TileMode.CLAMP);
    }

    private void setAmplitude(double d) {
        float min = (float) (Math.min(8500.0d, d) / 8500.0d);
        this.e = min;
        this.f = (min - this.d) / 265.0f;
    }

    public final void a() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.groupCall != null) {
            int callState = sharedInstance.getCallState();
            if (callState != 1 && callState != 2 && callState != 6 && callState != 5) {
                u3c u3cVar = (u3c) sharedInstance.groupCall.d.f(sharedInstance.getSelfId());
                if (u3cVar != null && !u3cVar.can_self_unmute && u3cVar.muted && !qe2.w(14, sharedInstance.getChat())) {
                    if (!sharedInstance.isMicMute()) {
                        sharedInstance.setMicMute(true, false, false);
                    }
                    setState(3);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    if (getParent() != null) {
                        ((View) getParent()).dispatchTouchEvent(obtain);
                        return;
                    }
                    return;
                }
                setState(sharedInstance.isMicMute() ? 1 : 0);
                return;
            }
            setState(2);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.W4) {
            setAmplitude(((Float) objArr[0]).floatValue() * 4000.0f);
        } else if (i == ex7.x2) {
            a();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        boolean z;
        int i;
        super.onAttachedToWindow();
        setAmplitude(0.0d);
        ex7.e().b(this, ex7.W4);
        ex7.f(this.I).b(this, ex7.x2);
        if (VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().isMicMute()) {
            z = true;
        } else {
            z = false;
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().registerStateListener(this);
        }
        if (z) {
            i = 13;
        } else {
            i = 24;
        }
        ic9 ic9Var = this.K;
        ic9Var.L(i);
        ic9Var.J(ic9Var.f - 1, false, true);
        a();
    }

    @Override
    public final void onAudioSettingsChanged() {
        boolean z;
        int i;
        if (VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().isMicMute()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 13;
        } else {
            i = 24;
        }
        ic9 ic9Var = this.K;
        if (ic9Var.L(i)) {
            if (z) {
                ic9Var.I(0);
            } else {
                ic9Var.I(12);
            }
        }
        this.J.d();
        a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ex7.e().n(this, ex7.W4);
        ex7.f(this.I).n(this, ex7.x2);
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xh5.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int i;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        th5 th5Var = th5.i0;
        if (th5Var != null) {
            if (th5Var.y) {
                i = 2131754897;
            } else {
                i = 2131754811;
            }
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, fj6.M0(i, null)));
        }
    }

    @Override
    public final void onStateChanged(int i) {
        a();
    }

    public void setPinnedProgress(float f) {
        this.P = f;
    }

    public void setPressedState(boolean z) {
        this.N = z;
    }

    public void setRemoveAngle(double d) {
        this.R = (float) d;
    }

    public void setState(int i) {
        String M0;
        wh5 wh5Var = this.h;
        if (wh5Var != null && wh5Var.i == i) {
            return;
        }
        this.n = wh5Var;
        wh5 wh5Var2 = this.M[i];
        this.h = wh5Var2;
        float f = 0.0f;
        if (wh5Var != null) {
            this.r = 0.0f;
        } else {
            this.r = 1.0f;
            int i2 = wh5Var2.i;
            if (i2 != 3 && i2 != 2) {
                f = 1.0f;
            }
            this.H = f;
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && qe2.W(sharedInstance.getChat())) {
            M0 = fj6.M0(2131742857, null);
        } else {
            M0 = fj6.M0(2131742716, null);
        }
        if (i == 0) {
            StringBuilder l = h50.l(M0, ", ");
            l.append(fj6.M0(2131742643, null));
            M0 = l.toString();
        } else if (i == 2) {
            StringBuilder l2 = h50.l(M0, ", ");
            l2.append(fj6.M0(2131751732, null));
            M0 = l2.toString();
        } else if (i == 3) {
            StringBuilder l3 = h50.l(M0, ", ");
            l3.append(fj6.M0(2131742702, null));
            M0 = l3.toString();
        }
        setContentDescription(M0);
        invalidate();
    }

    @Override
    public final void onCameraFirstFrameAvailable() {
    }

    @Override
    public final void onCameraSwitch(boolean z) {
    }

    @Override
    public final void onScreenOnChange(boolean z) {
    }

    @Override
    public final void onSignalBarsCountChanged(int i) {
    }

    @Override
    public final void onVideoAvailableChange(boolean z) {
    }

    @Override
    public final void onMediaStateUpdated(int i, int i2) {
    }
}
