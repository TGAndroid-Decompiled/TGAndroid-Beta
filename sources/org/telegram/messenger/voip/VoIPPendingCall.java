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
    private j38 notificationCenter;
    private final f38 observer;
    private final Runnable releaseRunnable;
    private boolean released;
    private final long userId;
    private final boolean video;

    private VoIPPendingCall(Activity activity, long j, boolean z, long j2, k5 k5Var) {
        l03 l03Var = new l03(this, (byte) 5);
        this.observer = l03Var;
        g8d g8dVar = new g8d(this, (byte) 0);
        this.releaseRunnable = g8dVar;
        this.activity = activity;
        this.userId = j;
        this.video = z;
        this.accountInstance = k5Var;
        if (!onConnectionStateUpdated(false)) {
            j38 f = j38.f(hwc.w0);
            this.notificationCenter = f;
            f.a(l03Var, j38.V1);
            Handler handler = new Handler(Looper.myLooper());
            this.handler = handler;
            handler.postDelayed(g8dVar, j2);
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
        if (i == j38.V1) {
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
        pq7 v1 = pq7.v1(this.accountInstance.a);
        TLRPC.User a2 = v1.a2(Long.valueOf(this.userId));
        if (a2 != null) {
            TLRPC.UserFull b2 = v1.b2(a2.id);
            boolean z3 = this.video;
            if (b2 != null && b2.video_calls_available) {
                z2 = true;
            } else {
                z2 = false;
            }
            d8d.m(a2, z3, z2, this.activity, b2, this.accountInstance);
        } else if (isAirplaneMode()) {
            d8d.m(null, this.video, false, this.activity, null, this.accountInstance);
        }
        release();
        return true;
    }

    public static VoIPPendingCall startOrSchedule(Activity activity, long j, boolean z, k5 k5Var) {
        return new VoIPPendingCall(activity, j, z, 1000L, k5Var);
    }

    public void release() {
        if (!this.released) {
            j38 j38Var = this.notificationCenter;
            if (j38Var != null) {
                j38Var.n(this.observer, j38.V1);
            }
            Handler handler = this.handler;
            if (handler != null) {
                handler.removeCallbacks(this.releaseRunnable);
            }
            this.released = true;
        }
    }
}
