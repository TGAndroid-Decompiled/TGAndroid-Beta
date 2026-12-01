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
import org.telegram.tgnet.TLRPC;
public final class yd5 extends FrameLayout implements jr7, VoIPService.StateListener {
    public float E;
    public final int F;
    public final u69 G;
    public final r69 H;
    public boolean I;
    public final xd5[] J;
    public boolean K;
    public float L;
    public float M;
    public final OvershootInterpolator N;
    public float O;
    public final Paint a;
    public final rk0 b;
    public final rk0 c;
    public float d;
    public float e;
    public float f;
    public xd5 h;
    public xd5 n;
    public float r;
    public boolean s;
    public float w;
    public final LinearGradient x;
    public final Matrix y;

    public yd5(Context context, int i) {
        super(context);
        this.a = new Paint(1);
        this.b = new rk0(8);
        this.c = new rk0(9);
        this.r = 1.0f;
        this.y = new Matrix();
        this.E = 0.0f;
        this.J = new xd5[4];
        this.N = new OvershootInterpolator();
        this.F = i;
        for (int i2 = 0; i2 < 4; i2++) {
            this.J[i2] = new xd5(i2);
        }
        this.b.b = gl.M(37.0f);
        this.b.a = gl.M(32.0f);
        this.c.b = gl.M(37.0f);
        this.c.a = gl.M(32.0f);
        this.b.b();
        this.c.b();
        r69 r69Var = new r69(2131624331, gl.M(22.0f), gl.M(30.0f), true, null);
        this.H = r69Var;
        setWillNotDraw(false);
        ?? imageView = new ImageView(context);
        this.G = imageView;
        imageView.setAnimation(r69Var);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView);
        this.x = new LinearGradient(0.0f, 0.0f, gl.M(350.0f), 0.0f, new int[]{-2801343, -561538, 0}, new float[]{0.0f, 0.4f, 1.0f}, Shader.TileMode.CLAMP);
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
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) sharedInstance.groupCall.d.f(sharedInstance.getSelfId());
                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !ae2.w(14, sharedInstance.getChat())) {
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
        if (i == nr7.Q4) {
            setAmplitude(((Float) objArr[0]).floatValue() * 4000.0f);
        } else if (i == nr7.v2) {
            a();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        boolean z;
        int i;
        super.onAttachedToWindow();
        setAmplitude(0.0d);
        nr7.e().b(this, nr7.Q4);
        nr7.f(this.F).b(this, nr7.v2);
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
        r69 r69Var = this.H;
        r69Var.K(i);
        r69Var.I(r69Var.f - 1, false, true);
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
        r69 r69Var = this.H;
        if (r69Var.K(i)) {
            if (z) {
                r69Var.H(0);
            } else {
                r69Var.H(12);
            }
        }
        this.G.d();
        a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nr7.e().n(this, nr7.Q4);
        nr7.f(this.F).n(this, nr7.v2);
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd5.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int i;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        sd5 sd5Var = sd5.f0;
        if (sd5Var != null) {
            if (sd5Var.y) {
                i = 2131754897;
            } else {
                i = 2131754811;
            }
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, ve6.M0(i, null)));
        }
    }

    @Override
    public final void onStateChanged(int i) {
        a();
    }

    public void setPinnedProgress(float f) {
        this.M = f;
    }

    public void setPressedState(boolean z) {
        this.K = z;
    }

    public void setRemoveAngle(double d) {
        this.O = (float) d;
    }

    public void setState(int i) {
        String M0;
        xd5 xd5Var = this.h;
        if (xd5Var != null && xd5Var.i == i) {
            return;
        }
        this.n = xd5Var;
        xd5 xd5Var2 = this.J[i];
        this.h = xd5Var2;
        float f = 0.0f;
        if (xd5Var != null) {
            this.r = 0.0f;
        } else {
            this.r = 1.0f;
            int i2 = xd5Var2.i;
            if (i2 != 3 && i2 != 2) {
                f = 1.0f;
            }
            this.E = f;
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && ae2.W(sharedInstance.getChat())) {
            M0 = ve6.M0(2131743091, null);
        } else {
            M0 = ve6.M0(2131742950, null);
        }
        if (i == 0) {
            StringBuilder l = m00.l(M0, ", ");
            l.append(ve6.M0(2131742877, null));
            M0 = l.toString();
        } else if (i == 2) {
            StringBuilder l2 = m00.l(M0, ", ");
            l2.append(ve6.M0(2131751766, null));
            M0 = l2.toString();
        } else if (i == 3) {
            StringBuilder l3 = m00.l(M0, ", ");
            l3.append(ve6.M0(2131742936, null));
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
