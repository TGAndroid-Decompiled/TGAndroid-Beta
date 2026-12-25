package defpackage;

import android.hardware.camera2.CameraDevice;
import java.util.ArrayList;
public final class w3a extends CameraDevice.StateCallback {
    public final byte a;
    public final c4a b;

    public w3a(c4a c4aVar, byte b) {
        this.a = b;
        this.b = c4aVar;
    }

    @Override
    public final void onClosed(CameraDevice cameraDevice) {
        byte b = this.a;
        c4a c4aVar = this.b;
        switch (b) {
            case 0:
                c4aVar.J(cameraDevice);
                return;
            default:
                c4aVar.J(cameraDevice);
                return;
        }
    }

    @Override
    public final void onDisconnected(CameraDevice cameraDevice) {
        boolean z;
        switch (this.a) {
            case 0:
                this.b.j.b("camera disconnected: id=" + cameraDevice.getId() + ", closing=" + this.b.w0.contains(cameraDevice));
                if (this.b.w0.contains(cameraDevice)) {
                    cameraDevice.close();
                    return;
                }
                c4a c4aVar = this.b;
                if (cameraDevice == c4aVar.s0) {
                    c4aVar.C(cameraDevice, "disconnected", null);
                    return;
                }
                if (c4aVar.V && !this.b.Z && !this.b.W) {
                    z = true;
                } else {
                    z = false;
                }
                c4a c4aVar2 = this.b;
                if (c4aVar2.y == cameraDevice) {
                    c4aVar2.k();
                    c4aVar2 = this.b;
                    c4aVar2.y = null;
                }
                c4aVar2.l(cameraDevice, 1);
                if (z) {
                    this.b.Q(new IllegalStateException("Camera device disconnected"));
                    return;
                }
                return;
            default:
                c4a c4aVar3 = this.b;
                f4a f4aVar = c4aVar3.j;
                StringBuilder sb = new StringBuilder("warm camera disconnected: id=");
                sb.append(cameraDevice.getId());
                sb.append(", closing=");
                ArrayList arrayList = c4aVar3.w0;
                sb.append(arrayList.contains(cameraDevice));
                f4aVar.b(sb.toString());
                if (arrayList.contains(cameraDevice)) {
                    cameraDevice.close();
                    return;
                } else {
                    c4aVar3.C(cameraDevice, "disconnected", null);
                    return;
                }
        }
    }

    @Override
    public final void onError(CameraDevice cameraDevice, int i) {
        byte b = this.a;
        c4a c4aVar = this.b;
        switch (b) {
            case 0:
                f4a f4aVar = c4aVar.j;
                StringBuilder sb = new StringBuilder("camera error: id=");
                sb.append(cameraDevice.getId());
                sb.append(", error=");
                sb.append(c4a.e(i));
                sb.append(" (");
                sb.append(i);
                sb.append("), closing=");
                ArrayList arrayList = c4aVar.w0;
                sb.append(arrayList.contains(cameraDevice));
                f4aVar.b(sb.toString());
                if (arrayList.contains(cameraDevice)) {
                    cameraDevice.close();
                    return;
                } else if (cameraDevice == c4aVar.s0) {
                    c4aVar.C(cameraDevice, "error=" + c4a.e(i) + " (" + i + ")", null);
                    return;
                } else {
                    if (c4aVar.y == cameraDevice) {
                        c4aVar.k();
                        c4aVar.y = null;
                    }
                    c4aVar.l(cameraDevice, 1);
                    c4aVar.Q(new IllegalStateException("Camera device error: " + c4a.e(i) + " (" + i + ")"));
                    return;
                }
            default:
                f4a f4aVar2 = c4aVar.j;
                StringBuilder sb2 = new StringBuilder("warm camera error: id=");
                sb2.append(cameraDevice.getId());
                sb2.append(", error=");
                sb2.append(c4a.e(i));
                sb2.append(" (");
                sb2.append(i);
                sb2.append("), closing=");
                ArrayList arrayList2 = c4aVar.w0;
                sb2.append(arrayList2.contains(cameraDevice));
                f4aVar2.b(sb2.toString());
                if (arrayList2.contains(cameraDevice)) {
                    cameraDevice.close();
                    return;
                }
                c4aVar.C(cameraDevice, "error=" + c4a.e(i) + " (" + i + ")", new IllegalStateException("Warm camera device error: " + c4a.e(i) + " (" + i + ")"));
                return;
        }
    }

    @Override
    public final void onOpened(CameraDevice cameraDevice) {
        String str;
        int i = 1;
        switch (this.a) {
            case 0:
                f4a f4aVar = this.b.j;
                StringBuilder sb = new StringBuilder("camera opened: id=");
                sb.append(cameraDevice.getId());
                sb.append(", elapsedMs=");
                sb.append(c4a.y(this.b.H0));
                if (this.b.X) {
                    str = ", switchElapsedMs=" + c4a.y(this.b.J0);
                } else {
                    str = "";
                }
                sb.append(str);
                f4aVar.b(sb.toString());
                if (this.b.V) {
                    c4a c4aVar = this.b;
                    if (!c4aVar.W) {
                        c4aVar.y = cameraDevice;
                        boolean z = c4aVar.n0;
                        c4a c4aVar2 = this.b;
                        if (z) {
                            if (c4aVar2.z0 != null || c4aVar2.s0 == null) {
                                c4aVar2.j.b("active camera opened; waiting for dual peer before sessions");
                                return;
                            } else {
                                c4aVar2.s();
                                return;
                            }
                        }
                        c4aVar2.r();
                        return;
                    }
                }
                c4a c4aVar3 = this.b;
                if (c4aVar3.W) {
                    i = 2;
                }
                c4aVar3.l(cameraDevice, i);
                return;
            default:
                if (this.b.V && !this.b.Z && this.b.n0 && this.b.t0 != null && cameraDevice.getId().equals(this.b.t0.a)) {
                    c4a c4aVar4 = this.b;
                    c4aVar4.s0 = cameraDevice;
                    c4aVar4.j.b("warm camera opened: id=" + cameraDevice.getId() + ", facing=" + this.b.t0.b + ", elapsedMs=" + c4a.y(this.b.C0));
                    c4a c4aVar5 = this.b;
                    if (c4aVar5.y != null && c4aVar5.z == null && !c4aVar5.W) {
                        c4aVar5.j.b("both camera devices opened; configuring dual sessions");
                        this.b.s();
                        return;
                    }
                    return;
                }
                this.b.j.b("stale warm camera open ignored: id=" + cameraDevice.getId());
                this.b.l(cameraDevice, 1);
                return;
        }
    }
}
