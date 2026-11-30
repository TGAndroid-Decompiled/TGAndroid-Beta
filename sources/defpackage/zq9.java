package defpackage;

import android.hardware.camera2.CameraDevice;
import java.util.ArrayList;
public final class zq9 extends CameraDevice.StateCallback {
    public final byte a;
    public final gr9 b;

    public zq9(gr9 gr9Var, byte b) {
        this.a = b;
        this.b = gr9Var;
    }

    @Override
    public final void onClosed(CameraDevice cameraDevice) {
        byte b = this.a;
        gr9 gr9Var = this.b;
        switch (b) {
            case 0:
                gr9Var.F(cameraDevice);
                return;
            default:
                gr9Var.F(cameraDevice);
                return;
        }
    }

    @Override
    public final void onDisconnected(CameraDevice cameraDevice) {
        boolean z;
        switch (this.a) {
            case 0:
                this.b.j.b("camera disconnected: id=" + cameraDevice.getId() + ", closing=" + this.b.s0.contains(cameraDevice));
                if (this.b.s0.contains(cameraDevice)) {
                    cameraDevice.close();
                    return;
                }
                gr9 gr9Var = this.b;
                if (cameraDevice == gr9Var.o0) {
                    gr9Var.B(cameraDevice, "disconnected", null);
                    return;
                }
                if (gr9Var.U && !this.b.Y && !this.b.V) {
                    z = true;
                } else {
                    z = false;
                }
                gr9 gr9Var2 = this.b;
                if (gr9Var2.y == cameraDevice) {
                    gr9Var2.k();
                    gr9Var2 = this.b;
                    gr9Var2.y = null;
                }
                gr9Var2.l(cameraDevice, 1);
                if (z) {
                    this.b.L(new IllegalStateException("Camera device disconnected"));
                    return;
                }
                return;
            default:
                gr9 gr9Var3 = this.b;
                kr9 kr9Var = gr9Var3.j;
                StringBuilder sb = new StringBuilder("warm camera disconnected: id=");
                sb.append(cameraDevice.getId());
                sb.append(", closing=");
                ArrayList arrayList = gr9Var3.s0;
                sb.append(arrayList.contains(cameraDevice));
                kr9Var.b(sb.toString());
                if (arrayList.contains(cameraDevice)) {
                    cameraDevice.close();
                    return;
                } else {
                    gr9Var3.B(cameraDevice, "disconnected", null);
                    return;
                }
        }
    }

    @Override
    public final void onError(CameraDevice cameraDevice, int i) {
        byte b = this.a;
        gr9 gr9Var = this.b;
        switch (b) {
            case 0:
                kr9 kr9Var = gr9Var.j;
                StringBuilder sb = new StringBuilder("camera error: id=");
                sb.append(cameraDevice.getId());
                sb.append(", error=");
                sb.append(gr9.e(i));
                sb.append(" (");
                sb.append(i);
                sb.append("), closing=");
                ArrayList arrayList = gr9Var.s0;
                sb.append(arrayList.contains(cameraDevice));
                kr9Var.b(sb.toString());
                if (arrayList.contains(cameraDevice)) {
                    cameraDevice.close();
                    return;
                } else if (cameraDevice == gr9Var.o0) {
                    gr9Var.B(cameraDevice, "error=" + gr9.e(i) + " (" + i + ")", null);
                    return;
                } else {
                    if (gr9Var.y == cameraDevice) {
                        gr9Var.k();
                        gr9Var.y = null;
                    }
                    gr9Var.l(cameraDevice, 1);
                    gr9Var.L(new IllegalStateException("Camera device error: " + gr9.e(i) + " (" + i + ")"));
                    return;
                }
            default:
                kr9 kr9Var2 = gr9Var.j;
                StringBuilder sb2 = new StringBuilder("warm camera error: id=");
                sb2.append(cameraDevice.getId());
                sb2.append(", error=");
                sb2.append(gr9.e(i));
                sb2.append(" (");
                sb2.append(i);
                sb2.append("), closing=");
                ArrayList arrayList2 = gr9Var.s0;
                sb2.append(arrayList2.contains(cameraDevice));
                kr9Var2.b(sb2.toString());
                if (arrayList2.contains(cameraDevice)) {
                    cameraDevice.close();
                    return;
                }
                gr9Var.B(cameraDevice, "error=" + gr9.e(i) + " (" + i + ")", new IllegalStateException("Warm camera device error: " + gr9.e(i) + " (" + i + ")"));
                return;
        }
    }

    @Override
    public final void onOpened(CameraDevice cameraDevice) {
        String str;
        int i = 1;
        switch (this.a) {
            case 0:
                kr9 kr9Var = this.b.j;
                StringBuilder sb = new StringBuilder("camera opened: id=");
                sb.append(cameraDevice.getId());
                sb.append(", elapsedMs=");
                sb.append(gr9.x(this.b.D0));
                if (this.b.W) {
                    str = ", switchElapsedMs=" + gr9.x(this.b.F0);
                } else {
                    str = "";
                }
                sb.append(str);
                kr9Var.b(sb.toString());
                if (this.b.U) {
                    gr9 gr9Var = this.b;
                    if (!gr9Var.V) {
                        gr9Var.y = cameraDevice;
                        if (gr9Var.k0) {
                            if (gr9Var.v0 != null || gr9Var.o0 == null) {
                                gr9Var.j.b("active camera opened; waiting for dual peer before sessions");
                                return;
                            } else {
                                gr9Var.r();
                                return;
                            }
                        }
                        gr9Var.q();
                        return;
                    }
                }
                gr9 gr9Var2 = this.b;
                if (gr9Var2.V) {
                    i = 2;
                }
                gr9Var2.l(cameraDevice, i);
                return;
            default:
                if (this.b.U && !this.b.Y) {
                    gr9 gr9Var3 = this.b;
                    if (gr9Var3.k0 && gr9Var3.p0 != null && cameraDevice.getId().equals(this.b.p0.a)) {
                        gr9 gr9Var4 = this.b;
                        gr9Var4.o0 = cameraDevice;
                        gr9Var4.j.b("warm camera opened: id=" + cameraDevice.getId() + ", facing=" + this.b.p0.b + ", elapsedMs=" + gr9.x(this.b.y0));
                        gr9 gr9Var5 = this.b;
                        if (gr9Var5.y != null && gr9Var5.z == null && !gr9Var5.V) {
                            gr9Var5.j.b("both camera devices opened; configuring dual sessions");
                            this.b.r();
                            return;
                        }
                        return;
                    }
                }
                this.b.j.b("stale warm camera open ignored: id=" + cameraDevice.getId());
                this.b.l(cameraDevice, 1);
                return;
        }
    }
}
