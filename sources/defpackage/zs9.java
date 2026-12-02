package defpackage;

import android.hardware.camera2.CameraDevice;
import android.os.HandlerThread;
public final class zs9 extends CameraDevice.StateCallback {
    public final CameraDevice.StateCallback a;
    public final boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final at9 f;

    public zs9(at9 at9Var, CameraDevice.StateCallback stateCallback, boolean z) {
        this.f = at9Var;
        this.a = stateCallback;
        this.b = z;
        at9Var.w0++;
    }

    public final void a() {
        boolean z = this.b;
        at9 at9Var = this.f;
        if (z) {
            if (at9Var.v0 == this) {
                at9Var.v0 = null;
            }
        } else if (at9Var.u0 == this) {
            at9Var.u0 = null;
        }
    }

    public final boolean b() {
        zs9 zs9Var;
        if (!this.f.t0) {
            boolean z = this.b;
            at9 at9Var = this.f;
            if (z) {
                zs9Var = at9Var.v0;
            } else {
                zs9Var = at9Var.u0;
            }
            if (zs9Var == this) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void c() {
        if (!this.c) {
            this.c = true;
            at9 at9Var = this.f;
            int i = at9Var.w0 - 1;
            at9Var.w0 = i;
            HandlerThread handlerThread = at9Var.x0;
            if (i <= 0 && handlerThread != null) {
                at9Var.x0 = null;
                at9Var.j.b("camera open results settled after release; quitting thread");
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
        et9 et9Var = this.f.j;
        et9Var.b("stale camera error ignored: id=" + cameraDevice.getId() + ", error=" + at9.e(i) + ", warm=" + this.b);
        cameraDevice.close();
    }

    @Override
    public final void onOpened(CameraDevice cameraDevice) {
        boolean b = b();
        a();
        c();
        if (!b) {
            et9 et9Var = this.f.j;
            et9Var.b("stale camera open closed: id=" + cameraDevice.getId() + ", warm=" + this.b + ", released=" + this.f.t0);
            cameraDevice.close();
            return;
        }
        this.d = true;
        this.e = true;
        this.f.r0.add(cameraDevice);
        this.a.onOpened(cameraDevice);
    }
}
