package defpackage;

import android.hardware.camera2.CameraDevice;
import android.os.HandlerThread;
public final class ys9 extends CameraDevice.StateCallback {
    public final CameraDevice.StateCallback a;
    public final boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final zs9 f;

    public ys9(zs9 zs9Var, CameraDevice.StateCallback stateCallback, boolean z) {
        this.f = zs9Var;
        this.a = stateCallback;
        this.b = z;
        zs9Var.w0++;
    }

    public final void a() {
        boolean z = this.b;
        zs9 zs9Var = this.f;
        if (z) {
            if (zs9Var.v0 == this) {
                zs9Var.v0 = null;
            }
        } else if (zs9Var.u0 == this) {
            zs9Var.u0 = null;
        }
    }

    public final boolean b() {
        ys9 ys9Var;
        if (!this.f.t0) {
            boolean z = this.b;
            zs9 zs9Var = this.f;
            if (z) {
                ys9Var = zs9Var.v0;
            } else {
                ys9Var = zs9Var.u0;
            }
            if (ys9Var == this) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void c() {
        if (!this.c) {
            this.c = true;
            zs9 zs9Var = this.f;
            int i = zs9Var.w0 - 1;
            zs9Var.w0 = i;
            HandlerThread handlerThread = zs9Var.x0;
            if (i <= 0 && handlerThread != null) {
                zs9Var.x0 = null;
                zs9Var.j.b("camera open results settled after release; quitting thread");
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
        dt9 dt9Var = this.f.j;
        dt9Var.b("stale camera error ignored: id=" + cameraDevice.getId() + ", error=" + zs9.e(i) + ", warm=" + this.b);
        cameraDevice.close();
    }

    @Override
    public final void onOpened(CameraDevice cameraDevice) {
        boolean b = b();
        a();
        c();
        if (!b) {
            dt9 dt9Var = this.f.j;
            dt9Var.b("stale camera open closed: id=" + cameraDevice.getId() + ", warm=" + this.b + ", released=" + this.f.t0);
            cameraDevice.close();
            return;
        }
        this.d = true;
        this.e = true;
        this.f.r0.add(cameraDevice);
        this.a.onOpened(cameraDevice);
    }
}
