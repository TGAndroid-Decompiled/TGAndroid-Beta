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
    private xw7 notificationCenter;
    private final tw7 observer;
    private final Runnable releaseRunnable;
    private boolean released;
    private final long userId;
    private final boolean video;

    private VoIPPendingCall(Activity activity, long j, boolean z, long j2, k5 k5Var) {
        ay2 ay2Var = new ay2(this, (byte) 5);
        this.observer = ay2Var;
        hsc hscVar = new hsc(this, (byte) 16);
        this.releaseRunnable = hscVar;
        this.activity = activity;
        this.userId = j;
        this.video = z;
        this.accountInstance = k5Var;
        if (!onConnectionStateUpdated(false)) {
            xw7 f = xw7.f(znc.t0);
            this.notificationCenter = f;
            f.a(ay2Var, xw7.V1);
            Handler handler = new Handler(Looper.myLooper());
            this.handler = handler;
            handler.postDelayed(hscVar, j2);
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
        if (i == xw7.V1) {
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
        pk7 u1 = pk7.u1(this.accountInstance.a);
        TLRPC.User Z1 = u1.Z1(Long.valueOf(this.userId));
        if (Z1 != null) {
            TLRPC.UserFull a2 = u1.a2(Z1.id);
            boolean z3 = this.video;
            if (a2 != null && a2.video_calls_available) {
                z2 = true;
            } else {
                z2 = false;
            }
            syc.m(Z1, z3, z2, this.activity, a2, this.accountInstance);
        } else if (isAirplaneMode()) {
            syc.m(null, this.video, false, this.activity, null, this.accountInstance);
        }
        release();
        return true;
    }

    public static VoIPPendingCall startOrSchedule(Activity activity, long j, boolean z, k5 k5Var) {
        return new VoIPPendingCall(activity, j, z, 1000L, k5Var);
    }

    public void release() {
        if (!this.released) {
            xw7 xw7Var = this.notificationCenter;
            if (xw7Var != null) {
                xw7Var.n(this.observer, xw7.V1);
            }
            Handler handler = this.handler;
            if (handler != null) {
                handler.removeCallbacks(this.releaseRunnable);
            }
            this.released = true;
        }
    }
}
