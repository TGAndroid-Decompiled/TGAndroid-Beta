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
    private ds7 notificationCenter;
    private final zr7 observer;
    private final Runnable releaseRunnable;
    private boolean released;
    private final long userId;
    private final boolean video;

    private VoIPPendingCall(Activity activity, long j, boolean z, long j2, k5 k5Var) {
        kx2 kx2Var = new kx2(this, (byte) 5);
        this.observer = kx2Var;
        hqc hqcVar = new hqc(this, (byte) 3);
        this.releaseRunnable = hqcVar;
        this.activity = activity;
        this.userId = j;
        this.video = z;
        this.accountInstance = k5Var;
        if (!onConnectionStateUpdated(false)) {
            ds7 f = ds7.f(xgc.t0);
            this.notificationCenter = f;
            f.a(kx2Var, ds7.T1);
            Handler handler = new Handler(Looper.myLooper());
            this.handler = handler;
            handler.postDelayed(hqcVar, j2);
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
        if (i == ds7.T1) {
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
        yg7 s1 = yg7.s1(this.accountInstance.a);
        TLRPC.User X1 = s1.X1(Long.valueOf(this.userId));
        if (X1 != null) {
            TLRPC.UserFull Y1 = s1.Y1(X1.id);
            boolean z3 = this.video;
            if (Y1 != null && Y1.video_calls_available) {
                z2 = true;
            } else {
                z2 = false;
            }
            arc.m(X1, z3, z2, this.activity, Y1, this.accountInstance);
        } else if (isAirplaneMode()) {
            arc.m(null, this.video, false, this.activity, null, this.accountInstance);
        }
        release();
        return true;
    }

    public static VoIPPendingCall startOrSchedule(Activity activity, long j, boolean z, k5 k5Var) {
        return new VoIPPendingCall(activity, j, z, 1000L, k5Var);
    }

    public void release() {
        if (!this.released) {
            ds7 ds7Var = this.notificationCenter;
            if (ds7Var != null) {
                ds7Var.n(this.observer, ds7.T1);
            }
            Handler handler = this.handler;
            if (handler != null) {
                handler.removeCallbacks(this.releaseRunnable);
            }
            this.released = true;
        }
    }
}
