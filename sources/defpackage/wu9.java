package defpackage;

import android.hardware.camera2.CameraDevice;
import java.util.ArrayList;
public final class wu9 extends CameraDevice.StateCallback {
    public final byte a;
    public final cv9 b;

    public wu9(cv9 cv9Var, byte b) {
        this.a = b;
        this.b = cv9Var;
    }

    @Override
    public final void onClosed(CameraDevice cameraDevice) {
        byte b = this.a;
        cv9 cv9Var = this.b;
        switch (b) {
            case 0:
                cv9Var.G(cameraDevice);
                return;
            default:
                cv9Var.G(cameraDevice);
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
                cv9 cv9Var = this.b;
                if (cameraDevice == cv9Var.q0) {
                    cv9Var.C(cameraDevice, "disconnected", null);
                    return;
                }
                if (cv9Var.U && !this.b.Y && !this.b.V) {
                    z = true;
                } else {
                    z = false;
                }
                cv9 cv9Var2 = this.b;
                if (cv9Var2.y == cameraDevice) {
                    cv9Var2.l();
                    cv9Var2 = this.b;
                    cv9Var2.y = null;
                }
                cv9Var2.m(cameraDevice, 1);
                if (z) {
                    this.b.M(new IllegalStateException("Camera device disconnected"));
                    return;
                }
                return;
            default:
                cv9 cv9Var3 = this.b;
                gv9 gv9Var = cv9Var3.j;
                StringBuilder sb = new StringBuilder("warm camera disconnected: id=");
                sb.append(cameraDevice.getId());
                sb.append(", closing=");
                ArrayList arrayList = cv9Var3.u0;
                sb.append(arrayList.contains(cameraDevice));
                gv9Var.b(sb.toString());
                if (arrayList.contains(cameraDevice)) {
                    cameraDevice.close();
                    return;
                } else {
                    cv9Var3.C(cameraDevice, "disconnected", null);
                    return;
                }
        }
    }

    @Override
    public final void onError(CameraDevice cameraDevice, int i) {
        byte b = this.a;
        cv9 cv9Var = this.b;
        switch (b) {
            case 0:
                gv9 gv9Var = cv9Var.j;
                StringBuilder sb = new StringBuilder("camera error: id=");
                sb.append(cameraDevice.getId());
                sb.append(", error=");
                sb.append(cv9.e(i));
                sb.append(" (");
                sb.append(i);
                sb.append("), closing=");
                ArrayList arrayList = cv9Var.u0;
                sb.append(arrayList.contains(cameraDevice));
                gv9Var.b(sb.toString());
                if (arrayList.contains(cameraDevice)) {
                    cameraDevice.close();
                    return;
                } else if (cameraDevice == cv9Var.q0) {
                    cv9Var.C(cameraDevice, "error=" + cv9.e(i) + " (" + i + ")", null);
                    return;
                } else {
                    if (cv9Var.y == cameraDevice) {
                        cv9Var.l();
                        cv9Var.y = null;
                    }
                    cv9Var.m(cameraDevice, 1);
                    cv9Var.M(new IllegalStateException("Camera device error: " + cv9.e(i) + " (" + i + ")"));
                    return;
                }
            default:
                gv9 gv9Var2 = cv9Var.j;
                StringBuilder sb2 = new StringBuilder("warm camera error: id=");
                sb2.append(cameraDevice.getId());
                sb2.append(", error=");
                sb2.append(cv9.e(i));
                sb2.append(" (");
                sb2.append(i);
                sb2.append("), closing=");
                ArrayList arrayList2 = cv9Var.u0;
                sb2.append(arrayList2.contains(cameraDevice));
                gv9Var2.b(sb2.toString());
                if (arrayList2.contains(cameraDevice)) {
                    cameraDevice.close();
                    return;
                }
                cv9Var.C(cameraDevice, "error=" + cv9.e(i) + " (" + i + ")", new IllegalStateException("Warm camera device error: " + cv9.e(i) + " (" + i + ")"));
                return;
        }
    }

    @Override
    public final void onOpened(CameraDevice cameraDevice) {
        String str;
        int i = 1;
        switch (this.a) {
            case 0:
                gv9 gv9Var = this.b.j;
                StringBuilder sb = new StringBuilder("camera opened: id=");
                sb.append(cameraDevice.getId());
                sb.append(", elapsedMs=");
                sb.append(cv9.y(this.b.F0));
                if (this.b.W) {
                    str = ", switchElapsedMs=" + cv9.y(this.b.H0);
                } else {
                    str = "";
                }
                sb.append(str);
                gv9Var.b(sb.toString());
                if (this.b.U) {
                    cv9 cv9Var = this.b;
                    if (!cv9Var.V) {
                        cv9Var.y = cameraDevice;
                        if (cv9Var.m0) {
                            if (cv9Var.x0 != null || cv9Var.q0 == null) {
                                cv9Var.j.b("active camera opened; waiting for dual peer before sessions");
                                return;
                            } else {
                                cv9Var.s();
                                return;
                            }
                        }
                        cv9Var.r();
                        return;
                    }
                }
                cv9 cv9Var2 = this.b;
                if (cv9Var2.V) {
                    i = 2;
                }
                cv9Var2.m(cameraDevice, i);
                return;
            default:
                if (this.b.U && !this.b.Y) {
                    cv9 cv9Var3 = this.b;
                    if (cv9Var3.m0 && cv9Var3.r0 != null && cameraDevice.getId().equals(this.b.r0.a)) {
                        cv9 cv9Var4 = this.b;
                        cv9Var4.q0 = cameraDevice;
                        cv9Var4.j.b("warm camera opened: id=" + cameraDevice.getId() + ", facing=" + this.b.r0.b + ", elapsedMs=" + cv9.y(this.b.A0));
                        cv9 cv9Var5 = this.b;
                        if (cv9Var5.y != null && cv9Var5.z == null && !cv9Var5.V) {
                            cv9Var5.j.b("both camera devices opened; configuring dual sessions");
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
