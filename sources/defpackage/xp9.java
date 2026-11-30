package defpackage;

import android.hardware.camera2.CameraDevice;
import android.os.HandlerThread;
public final class xp9 extends CameraDevice.StateCallback {
    public final CameraDevice.StateCallback a;
    public final boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final yp9 f;

    public xp9(yp9 yp9Var, CameraDevice.StateCallback stateCallback, boolean z) {
        this.f = yp9Var;
        this.a = stateCallback;
        this.b = z;
        yp9Var.w0++;
    }

    public final void a() {
        boolean z = this.b;
        yp9 yp9Var = this.f;
        if (z) {
            if (yp9Var.v0 == this) {
                yp9Var.v0 = null;
            }
        } else if (yp9Var.u0 == this) {
            yp9Var.u0 = null;
        }
    }

    public final boolean b() {
        xp9 xp9Var;
        if (!this.f.t0) {
            boolean z = this.b;
            yp9 yp9Var = this.f;
            if (z) {
                xp9Var = yp9Var.v0;
            } else {
                xp9Var = yp9Var.u0;
            }
            if (xp9Var == this) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void c() {
        if (!this.c) {
            this.c = true;
            yp9 yp9Var = this.f;
            int i = yp9Var.w0 - 1;
            yp9Var.w0 = i;
            HandlerThread handlerThread = yp9Var.x0;
            if (i <= 0 && handlerThread != null) {
                yp9Var.x0 = null;
                yp9Var.j.b("camera open results settled after release; quitting thread");
                handlerThread.quitSafely();
            }
        }
    }

    @Override
    public final void onClosed(CameraDevice cameraDevice) {
        if (this.e && !this.f.t0) {
            this.a.onClosed(cameraDevice);
        }
    }

    @Override
    public final void onDisconnected(CameraDevice cameraDevice) {
        boolean b = b();
        c();
        if (!this.f.t0 && (this.d || b)) {
            a();
            this.e = true;
            this.a.onDisconnected(cameraDevice);
            return;
        }
        cameraDevice.close();
    }

    @Override
    public final void onError(CameraDevice cameraDevice, int i) {
        boolean b = b();
        c();
        if (!this.f.t0 && (this.d || b)) {
            a();
            this.e = true;
            this.a.onError(cameraDevice, i);
            return;
        }
        cq9 cq9Var = this.f.j;
        cq9Var.b("stale camera error ignored: id=" + cameraDevice.getId() + ", error=" + yp9.e(i) + ", warm=" + this.b);
        cameraDevice.close();
    }

    @Override
    public final void onOpened(CameraDevice cameraDevice) {
        boolean b = b();
        a();
        c();
        if (!b) {
            cq9 cq9Var = this.f.j;
            cq9Var.b("stale camera open closed: id=" + cameraDevice.getId() + ", warm=" + this.b + ", released=" + this.f.t0);
            cameraDevice.close();
            return;
        }
        this.d = true;
        this.e = true;
        this.f.r0.add(cameraDevice);
        this.a.onOpened(cameraDevice);
    }
}
