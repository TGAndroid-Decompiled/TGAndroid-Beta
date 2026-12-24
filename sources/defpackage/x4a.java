package defpackage;

import android.hardware.camera2.CameraDevice;
import java.util.ArrayList;
public final class x4a extends CameraDevice.StateCallback {
    public final byte a;
    public final d5a b;

    public x4a(d5a d5aVar, byte b) {
        this.a = b;
        this.b = d5aVar;
    }

    @Override
    public final void onClosed(CameraDevice cameraDevice) {
        byte b = this.a;
        d5a d5aVar = this.b;
        switch (b) {
            case 0:
                d5aVar.H(cameraDevice);
                return;
            default:
                d5aVar.H(cameraDevice);
                return;
        }
    }

    @Override
    public final void onDisconnected(CameraDevice cameraDevice) {
        boolean z;
        switch (this.a) {
            case 0:
                this.b.j.b("camera disconnected: id=" + cameraDevice.getId() + ", closing=" + this.b.v0.contains(cameraDevice));
                if (this.b.v0.contains(cameraDevice)) {
                    cameraDevice.close();
                    return;
                }
                d5a d5aVar = this.b;
                if (cameraDevice == d5aVar.r0) {
                    d5aVar.C(cameraDevice, "disconnected", null);
                    return;
                }
                if (d5aVar.V && !this.b.Z && !this.b.W) {
                    z = true;
                } else {
                    z = false;
                }
                d5a d5aVar2 = this.b;
                if (d5aVar2.y == cameraDevice) {
                    d5aVar2.k();
                    d5aVar2 = this.b;
                    d5aVar2.y = null;
                }
                d5aVar2.l(cameraDevice, 1);
                if (z) {
                    this.b.O(new IllegalStateException("Camera device disconnected"));
                    return;
                }
                return;
            default:
                d5a d5aVar3 = this.b;
                g5a g5aVar = d5aVar3.j;
                StringBuilder sb = new StringBuilder("warm camera disconnected: id=");
                sb.append(cameraDevice.getId());
                sb.append(", closing=");
                ArrayList arrayList = d5aVar3.v0;
                sb.append(arrayList.contains(cameraDevice));
                g5aVar.b(sb.toString());
                if (arrayList.contains(cameraDevice)) {
                    cameraDevice.close();
                    return;
                } else {
                    d5aVar3.C(cameraDevice, "disconnected", null);
                    return;
                }
        }
    }

    @Override
    public final void onError(CameraDevice cameraDevice, int i) {
        byte b = this.a;
        d5a d5aVar = this.b;
        switch (b) {
            case 0:
                g5a g5aVar = d5aVar.j;
                StringBuilder sb = new StringBuilder("camera error: id=");
                sb.append(cameraDevice.getId());
                sb.append(", error=");
                sb.append(d5a.e(i));
                sb.append(" (");
                sb.append(i);
                sb.append("), closing=");
                ArrayList arrayList = d5aVar.v0;
                sb.append(arrayList.contains(cameraDevice));
                g5aVar.b(sb.toString());
                if (arrayList.contains(cameraDevice)) {
                    cameraDevice.close();
                    return;
                } else if (cameraDevice == d5aVar.r0) {
                    d5aVar.C(cameraDevice, "error=" + d5a.e(i) + " (" + i + ")", null);
                    return;
                } else {
                    if (d5aVar.y == cameraDevice) {
                        d5aVar.k();
                        d5aVar.y = null;
                    }
                    d5aVar.l(cameraDevice, 1);
                    d5aVar.O(new IllegalStateException("Camera device error: " + d5a.e(i) + " (" + i + ")"));
                    return;
                }
            default:
                g5a g5aVar2 = d5aVar.j;
                StringBuilder sb2 = new StringBuilder("warm camera error: id=");
                sb2.append(cameraDevice.getId());
                sb2.append(", error=");
                sb2.append(d5a.e(i));
                sb2.append(" (");
                sb2.append(i);
                sb2.append("), closing=");
                ArrayList arrayList2 = d5aVar.v0;
                sb2.append(arrayList2.contains(cameraDevice));
                g5aVar2.b(sb2.toString());
                if (arrayList2.contains(cameraDevice)) {
                    cameraDevice.close();
                    return;
                }
                d5aVar.C(cameraDevice, "error=" + d5a.e(i) + " (" + i + ")", new IllegalStateException("Warm camera device error: " + d5a.e(i) + " (" + i + ")"));
                return;
        }
    }

    @Override
    public final void onOpened(CameraDevice cameraDevice) {
        String str;
        int i = 1;
        switch (this.a) {
            case 0:
                g5a g5aVar = this.b.j;
                StringBuilder sb = new StringBuilder("camera opened: id=");
                sb.append(cameraDevice.getId());
                sb.append(", elapsedMs=");
                sb.append(d5a.y(this.b.G0));
                if (this.b.X) {
                    str = ", switchElapsedMs=" + d5a.y(this.b.I0);
                } else {
                    str = "";
                }
                sb.append(str);
                g5aVar.b(sb.toString());
                if (this.b.V) {
                    d5a d5aVar = this.b;
                    if (!d5aVar.W) {
                        d5aVar.y = cameraDevice;
                        if (d5aVar.n0) {
                            if (d5aVar.y0 != null || d5aVar.r0 == null) {
                                d5aVar.j.b("active camera opened; waiting for dual peer before sessions");
                                return;
                            } else {
                                d5aVar.s();
                                return;
                            }
                        }
                        d5aVar.r();
                        return;
                    }
                }
                d5a d5aVar2 = this.b;
                if (d5aVar2.W) {
                    i = 2;
                }
                d5aVar2.l(cameraDevice, i);
                return;
            default:
                if (this.b.V && !this.b.Z) {
                    d5a d5aVar3 = this.b;
                    if (d5aVar3.n0 && d5aVar3.s0 != null && cameraDevice.getId().equals(this.b.s0.a)) {
                        d5a d5aVar4 = this.b;
                        d5aVar4.r0 = cameraDevice;
                        d5aVar4.j.b("warm camera opened: id=" + cameraDevice.getId() + ", facing=" + this.b.s0.b + ", elapsedMs=" + d5a.y(this.b.B0));
                        d5a d5aVar5 = this.b;
                        if (d5aVar5.y != null && d5aVar5.z == null && !d5aVar5.W) {
                            d5aVar5.j.b("both camera devices opened; configuring dual sessions");
                            this.b.s();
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
