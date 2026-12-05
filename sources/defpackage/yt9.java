package defpackage;

import android.hardware.camera2.CameraDevice;
import java.util.ArrayList;
public final class yt9 extends CameraDevice.StateCallback {
    public final byte a;
    public final fu9 b;

    public yt9(fu9 fu9Var, byte b) {
        this.a = b;
        this.b = fu9Var;
    }

    @Override
    public final void onClosed(CameraDevice cameraDevice) {
        byte b = this.a;
        fu9 fu9Var = this.b;
        switch (b) {
            case 0:
                fu9Var.G(cameraDevice);
                return;
            default:
                fu9Var.G(cameraDevice);
                return;
        }
    }

    @Override
    public final void onDisconnected(CameraDevice cameraDevice) {
        boolean z;
        switch (this.a) {
            case 0:
                this.b.j.b("camera disconnected: id=" + cameraDevice.getId() + ", closing=" + this.b.u0.contains(cameraDevice));
                if (this.b.u0.contains(cameraDevice)) {
                    cameraDevice.close();
                    return;
                }
                fu9 fu9Var = this.b;
                if (cameraDevice == fu9Var.q0) {
                    fu9Var.C(cameraDevice, "disconnected", null);
                    return;
                }
                if (fu9Var.U && !this.b.Y && !this.b.V) {
                    z = true;
                } else {
                    z = false;
                }
                fu9 fu9Var2 = this.b;
                if (fu9Var2.y == cameraDevice) {
                    fu9Var2.l();
                    fu9Var2 = this.b;
                    fu9Var2.y = null;
                }
                fu9Var2.m(cameraDevice, 1);
                if (z) {
                    this.b.M(new IllegalStateException("Camera device disconnected"));
                    return;
                }
                return;
            default:
                fu9 fu9Var3 = this.b;
                ju9 ju9Var = fu9Var3.j;
                StringBuilder sb = new StringBuilder("warm camera disconnected: id=");
                sb.append(cameraDevice.getId());
                sb.append(", closing=");
                ArrayList arrayList = fu9Var3.u0;
                sb.append(arrayList.contains(cameraDevice));
                ju9Var.b(sb.toString());
                if (arrayList.contains(cameraDevice)) {
                    cameraDevice.close();
                    return;
                } else {
                    fu9Var3.C(cameraDevice, "disconnected", null);
                    return;
                }
        }
    }

    @Override
    public final void onError(CameraDevice cameraDevice, int i) {
        byte b = this.a;
        fu9 fu9Var = this.b;
        switch (b) {
            case 0:
                ju9 ju9Var = fu9Var.j;
                StringBuilder sb = new StringBuilder("camera error: id=");
                sb.append(cameraDevice.getId());
                sb.append(", error=");
                sb.append(fu9.e(i));
                sb.append(" (");
                sb.append(i);
                sb.append("), closing=");
                ArrayList arrayList = fu9Var.u0;
                sb.append(arrayList.contains(cameraDevice));
                ju9Var.b(sb.toString());
                if (arrayList.contains(cameraDevice)) {
                    cameraDevice.close();
                    return;
                } else if (cameraDevice == fu9Var.q0) {
                    fu9Var.C(cameraDevice, "error=" + fu9.e(i) + " (" + i + ")", null);
                    return;
                } else {
                    if (fu9Var.y == cameraDevice) {
                        fu9Var.l();
                        fu9Var.y = null;
                    }
                    fu9Var.m(cameraDevice, 1);
                    fu9Var.M(new IllegalStateException("Camera device error: " + fu9.e(i) + " (" + i + ")"));
                    return;
                }
            default:
                ju9 ju9Var2 = fu9Var.j;
                StringBuilder sb2 = new StringBuilder("warm camera error: id=");
                sb2.append(cameraDevice.getId());
                sb2.append(", error=");
                sb2.append(fu9.e(i));
                sb2.append(" (");
                sb2.append(i);
                sb2.append("), closing=");
                ArrayList arrayList2 = fu9Var.u0;
                sb2.append(arrayList2.contains(cameraDevice));
                ju9Var2.b(sb2.toString());
                if (arrayList2.contains(cameraDevice)) {
                    cameraDevice.close();
                    return;
                }
                fu9Var.C(cameraDevice, "error=" + fu9.e(i) + " (" + i + ")", new IllegalStateException("Warm camera device error: " + fu9.e(i) + " (" + i + ")"));
                return;
        }
    }

    @Override
    public final void onOpened(CameraDevice cameraDevice) {
        String str;
        int i = 1;
        switch (this.a) {
            case 0:
                ju9 ju9Var = this.b.j;
                StringBuilder sb = new StringBuilder("camera opened: id=");
                sb.append(cameraDevice.getId());
                sb.append(", elapsedMs=");
                sb.append(fu9.y(this.b.F0));
                if (this.b.W) {
                    str = ", switchElapsedMs=" + fu9.y(this.b.H0);
                } else {
                    str = "";
                }
                sb.append(str);
                ju9Var.b(sb.toString());
                if (this.b.U) {
                    fu9 fu9Var = this.b;
                    if (!fu9Var.V) {
                        fu9Var.y = cameraDevice;
                        if (fu9Var.m0) {
                            if (fu9Var.x0 != null || fu9Var.q0 == null) {
                                fu9Var.j.b("active camera opened; waiting for dual peer before sessions");
                                return;
                            } else {
                                fu9Var.s();
                                return;
                            }
                        }
                        fu9Var.r();
                        return;
                    }
                }
                fu9 fu9Var2 = this.b;
                if (fu9Var2.V) {
                    i = 2;
                }
                fu9Var2.m(cameraDevice, i);
                return;
            default:
                if (this.b.U && !this.b.Y) {
                    fu9 fu9Var3 = this.b;
                    if (fu9Var3.m0 && fu9Var3.r0 != null && cameraDevice.getId().equals(this.b.r0.a)) {
                        fu9 fu9Var4 = this.b;
                        fu9Var4.q0 = cameraDevice;
                        fu9Var4.j.b("warm camera opened: id=" + cameraDevice.getId() + ", facing=" + this.b.r0.b + ", elapsedMs=" + fu9.y(this.b.A0));
                        fu9 fu9Var5 = this.b;
                        if (fu9Var5.y != null && fu9Var5.z == null && !fu9Var5.V) {
                            fu9Var5.j.b("both camera devices opened; configuring dual sessions");
                            this.b.s();
                            return;
                        }
                        return;
                    }
                }
                this.b.j.b("stale warm camera open ignored: id=" + cameraDevice.getId());
                this.b.m(cameraDevice, 1);
                return;
        }
    }
}
