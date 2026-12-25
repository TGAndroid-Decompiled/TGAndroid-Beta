package org.telegram.messenger.voip;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class VoIPPendingCall {
    private k5 accountInstance;
    private final Activity activity;
    private Handler handler;
    private v28 notificationCenter;
    private final r28 observer;
    private final Runnable releaseRunnable;
    private boolean released;
    private final long userId;
    private final boolean video;

    private VoIPPendingCall(Activity activity, long j, boolean z, long j2, k5 k5Var) {
        j03 j03Var = new j03(this, (byte) 5);
        this.observer = j03Var;
        z5d z5dVar = new z5d(this, (byte) 3);
        this.releaseRunnable = z5dVar;
        this.activity = activity;
        this.userId = j;
        this.video = z;
        this.accountInstance = k5Var;
        if (!onConnectionStateUpdated(false)) {
            v28 f = v28.f(yuc.w0);
            this.notificationCenter = f;
            f.a(j03Var, v28.V1);
            Handler handler = new Handler(Looper.myLooper());
            this.handler = handler;
            handler.postDelayed(z5dVar, j2);
        }
    }

    private boolean isAirplaneMode() {
        if (Settings.System.getInt(this.activity.getContentResolver(), "airplane_mode_on", 0) == 0) {
            return false;
        }
        return true;
    }

    private boolean isConnected(k5 k5Var) {
        if (ConnectionsManager.getInstance(k5Var.a).getConnectionState() == 3) {
            return true;
        }
        return false;
    }

    public void lambda$new$0(int i, int i2, Object[] objArr) {
        if (i == v28.V1) {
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
        cq7 w1 = cq7.w1(this.accountInstance.a);
        TLRPC.User b2 = w1.b2(Long.valueOf(this.userId));
        if (b2 != null) {
            TLRPC.UserFull c2 = w1.c2(b2.id);
            boolean z3 = this.video;
            if (c2 != null && c2.video_calls_available) {
                z2 = true;
            } else {
                z2 = false;
            }
            t6d.m(b2, z3, z2, this.activity, c2, this.accountInstance);
        } else if (isAirplaneMode()) {
            t6d.m(null, this.video, false, this.activity, null, this.accountInstance);
        }
        release();
        return true;
    }

    public static VoIPPendingCall startOrSchedule(Activity activity, long j, boolean z, k5 k5Var) {
        return new VoIPPendingCall(activity, j, z, 1000L, k5Var);
    }

    public void release() {
        if (!this.released) {
            v28 v28Var = this.notificationCenter;
            if (v28Var != null) {
                v28Var.n(this.observer, v28.V1);
            }
            Handler handler = this.handler;
            if (handler != null) {
                handler.removeCallbacks(this.releaseRunnable);
            }
            this.released = true;
        }
    }
}
