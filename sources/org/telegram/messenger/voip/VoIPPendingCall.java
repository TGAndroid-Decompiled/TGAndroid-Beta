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
    private op7 notificationCenter;
    private final kp7 observer;
    private final Runnable releaseRunnable;
    private boolean released;
    private final long userId;
    private final boolean video;

    private VoIPPendingCall(Activity activity, long j, boolean z, long j2, k5 k5Var) {
        tw2 tw2Var = new tw2(this, (byte) 5);
        this.observer = tw2Var;
        boc bocVar = new boc(this, (byte) 1);
        this.releaseRunnable = bocVar;
        this.activity = activity;
        this.userId = j;
        this.video = z;
        this.accountInstance = k5Var;
        if (!onConnectionStateUpdated(false)) {
            op7 f = op7.f(aec.t0);
            this.notificationCenter = f;
            f.a(tw2Var, op7.T1);
            Handler handler = new Handler(Looper.myLooper());
            this.handler = handler;
            handler.postDelayed(bocVar, j2);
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
        if (i == op7.T1) {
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
        ye7 t1 = ye7.t1(this.accountInstance.a);
        TLRPC.User Y1 = t1.Y1(Long.valueOf(this.userId));
        if (Y1 != null) {
            TLRPC.UserFull Z1 = t1.Z1(Y1.id);
            boolean z3 = this.video;
            if (Z1 != null && Z1.video_calls_available) {
                z2 = true;
            } else {
                z2 = false;
            }
            aoc.m(Y1, z3, z2, this.activity, Z1, this.accountInstance);
        } else if (isAirplaneMode()) {
            aoc.m(null, this.video, false, this.activity, null, this.accountInstance);
        }
        release();
        return true;
    }

    public static VoIPPendingCall startOrSchedule(Activity activity, long j, boolean z, k5 k5Var) {
        return new VoIPPendingCall(activity, j, z, 1000L, k5Var);
    }

    public void release() {
        if (!this.released) {
            op7 op7Var = this.notificationCenter;
            if (op7Var != null) {
                op7Var.n(this.observer, op7.T1);
            }
            Handler handler = this.handler;
            if (handler != null) {
                handler.removeCallbacks(this.releaseRunnable);
            }
            this.released = true;
        }
    }
}
