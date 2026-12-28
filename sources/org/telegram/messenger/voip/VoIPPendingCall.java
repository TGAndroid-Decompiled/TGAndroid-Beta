package org.telegram.messenger.voip;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import org.telegram.tgnet.ConnectionsManager;
public final class VoIPPendingCall {
    private j5 accountInstance;
    private final Activity activity;
    private Handler handler;
    private yv7 notificationCenter;
    private final uv7 observer;
    private final Runnable releaseRunnable;
    private boolean released;
    private final long userId;
    private final boolean video;

    private VoIPPendingCall(Activity activity, long j, boolean z, long j2, j5 j5Var) {
        jx2 jx2Var = new jx2(this, (byte) 6);
        this.observer = jx2Var;
        ehf ehfVar = new ehf(this, (byte) 4);
        this.releaseRunnable = ehfVar;
        this.activity = activity;
        this.userId = j;
        this.video = z;
        this.accountInstance = j5Var;
        if (!onConnectionStateUpdated(false)) {
            yv7 f = yv7.f(b6f.w0);
            this.notificationCenter = f;
            f.a(jx2Var, yv7.V1);
            Handler handler = new Handler(Looper.myLooper());
            this.handler = handler;
            handler.postDelayed(ehfVar, j2);
        }
    }

    private boolean isAirplaneMode() {
        if (Settings.System.getInt(this.activity.getContentResolver(), "airplane_mode_on", 0) == 0) {
            return false;
        }
        return true;
    }

    private boolean isConnected(j5 j5Var) {
        if (ConnectionsManager.getInstance(j5Var.a).getConnectionState() == 3) {
            return true;
        }
        return false;
    }

    public void lambda$new$0(int i, int i2, Object[] objArr) {
        if (i == yv7.V1) {
            onConnectionStateUpdated(false);
        }
    }

    public void lambda$new$1() {
        onConnectionStateUpdated(true);
    }

    private boolean onConnectionStateUpdated(boolean z) {
        boolean z2;
        if (this.released || (!z && !isConnected(this.accountInstance) && !isAirplaneMode())) {
            return false;
        }
        gj7 w1 = gj7.w1(this.accountInstance.a);
        qzc b2 = w1.b2(Long.valueOf(this.userId));
        if (b2 != null) {
            rzc c2 = w1.c2(b2.id);
            boolean z3 = this.video;
            if (c2 != null && c2.video_calls_available) {
                z2 = true;
            } else {
                z2 = false;
            }
            yhf.m(b2, z3, z2, this.activity, c2, this.accountInstance);
        } else if (isAirplaneMode()) {
            yhf.m(null, this.video, false, this.activity, null, this.accountInstance);
        }
        release();
        return true;
    }

    public static VoIPPendingCall startOrSchedule(Activity activity, long j, boolean z, j5 j5Var) {
        return new VoIPPendingCall(activity, j, z, 1000L, j5Var);
    }

    public void release() {
        if (!this.released) {
            yv7 yv7Var = this.notificationCenter;
            if (yv7Var != null) {
                yv7Var.n(this.observer, yv7.V1);
            }
            Handler handler = this.handler;
            if (handler != null) {
                handler.removeCallbacks(this.releaseRunnable);
            }
            this.released = true;
        }
    }
}
