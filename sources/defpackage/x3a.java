package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.util.Size;
import android.view.Surface;
public final class x3a extends CameraCaptureSession.StateCallback {
    public final byte a;
    public final c4a b;

    public x3a(c4a c4aVar, byte b) {
        this.a = b;
        this.b = c4aVar;
    }

    @Override
    public final void onClosed(CameraCaptureSession cameraCaptureSession) {
        byte b = this.a;
        c4a c4aVar = this.b;
        switch (b) {
            case 0:
                if (c4aVar.A == cameraCaptureSession) {
                    c4aVar.A = null;
                    c4aVar.C = null;
                    c4aVar.q0 = false;
                    return;
                }
                return;
            default:
                if (c4aVar.z == cameraCaptureSession) {
                    c4aVar.z = null;
                    c4aVar.B = null;
                    c4aVar.Q = false;
                    c4aVar.j.b("capture session closed");
                    return;
                }
                return;
        }
    }

    @Override
    public final void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
        switch (this.a) {
            case 0:
                cameraCaptureSession.close();
                if (this.b.n0 && this.b.s0 != null) {
                    CameraDevice device = cameraCaptureSession.getDevice();
                    c4a c4aVar = this.b;
                    if (device == c4aVar.s0) {
                        c4aVar.z("standby session configuration failed", null, true);
                        return;
                    }
                    return;
                }
                return;
            default:
                cameraCaptureSession.close();
                c4a c4aVar2 = this.b;
                if (c4aVar2.y != null) {
                    CameraDevice device2 = cameraCaptureSession.getDevice();
                    c4a c4aVar3 = this.b;
                    if (device2 != c4aVar3.y) {
                        c4aVar2 = c4aVar3;
                    } else {
                        if (c4aVar3.z == cameraCaptureSession) {
                            c4aVar3.z = null;
                            c4aVar3.B = null;
                        }
                        if (c4aVar3.V) {
                            c4a c4aVar4 = this.b;
                            if (c4aVar4.y != null && !c4aVar4.Z) {
                                boolean z = this.b.n0;
                                c4a c4aVar5 = this.b;
                                if (z) {
                                    c4aVar5.z("active session configuration failed", null, false);
                                    return;
                                } else if (c4aVar5.I == a6a.FPS_60) {
                                    c4aVar5.A("60 fps session configuration failed", null);
                                    return;
                                } else {
                                    c4aVar5.R(new IllegalStateException("Camera capture session configuration failed"));
                                    return;
                                }
                            }
                        }
                        this.b.j.b("stale capture session configuration failure ignored");
                        return;
                    }
                }
                f4a f4aVar = c4aVar2.j;
                f4aVar.b("stale capture session configuration failure ignored: id=" + cameraCaptureSession.getDevice().getId());
                return;
        }
    }

    @Override
    public final void onConfigured(CameraCaptureSession cameraCaptureSession) {
        Surface surface;
        a4a a4aVar;
        boolean z;
        boolean z2;
        String str;
        switch (this.a) {
            case 0:
                if (this.b.V && this.b.n0 && this.b.s0 != null) {
                    CameraDevice device = cameraCaptureSession.getDevice();
                    c4a c4aVar = this.b;
                    CameraDevice cameraDevice = c4aVar.s0;
                    if (device == cameraDevice && (surface = c4aVar.u) != null && (a4aVar = c4aVar.t0) != null) {
                        try {
                            c4aVar.A = cameraCaptureSession;
                            c4aVar.C = c4aVar.v(cameraDevice, surface, a4aVar, false, true);
                            CaptureRequest build = this.b.C.build();
                            c4a c4aVar2 = this.b;
                            cameraCaptureSession.setRepeatingRequest(build, c4aVar2.B1, c4aVar2.n);
                            c4a c4aVar3 = this.b;
                            c4aVar3.q0 = true;
                            c4aVar3.j.b("standby capture session configured: id=" + cameraCaptureSession.getDevice().getId() + ", elapsedMs=" + c4a.y(this.b.I0));
                            this.b.o();
                            return;
                        } catch (Exception e) {
                            this.b.z("standby request submission failed", e, true);
                            return;
                        }
                    }
                }
                this.b.j.b("stale standby capture session ignored: id=" + cameraCaptureSession.getDevice().getId());
                cameraCaptureSession.close();
                return;
            default:
                if (this.b.V && this.b.y != null) {
                    CameraDevice device2 = cameraCaptureSession.getDevice();
                    c4a c4aVar4 = this.b;
                    CameraDevice cameraDevice2 = c4aVar4.y;
                    if (device2 == cameraDevice2) {
                        c4aVar4.z = cameraCaptureSession;
                        try {
                            c4aVar4.F = c4aVar4.G;
                            if (cameraDevice2 != null && c4aVar4.t != null) {
                                c4aVar4.B = c4aVar4.v(cameraDevice2, c4aVar4.t, c4aVar4.g(), true, true);
                                u4a u4aVar = this.b.v;
                                if (u4aVar != null) {
                                    Handler handler = u4aVar.E;
                                    if (u4aVar.W0 && handler != null) {
                                        handler.post(new q4a(u4aVar, (byte) 5));
                                    }
                                }
                                if (this.b.n0 && this.b.u0 != null) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                c4a c4aVar5 = this.b;
                                if (c4aVar5.X && !z) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                CameraCaptureSession cameraCaptureSession2 = c4aVar5.z;
                                CaptureRequest.Builder builder = c4aVar5.B;
                                if (cameraCaptureSession2 != null && builder != null) {
                                    cameraCaptureSession2.setRepeatingRequest(builder.build(), c4aVar5.B1, c4aVar5.n);
                                }
                                boolean z3 = this.b.e0;
                                c4a c4aVar6 = this.b;
                                if (!z3) {
                                    c4aVar6.n.removeCallbacks(c4aVar6.p1);
                                    c4a c4aVar7 = this.b;
                                    c4aVar7.n.postDelayed(c4aVar7.p1, 2000L);
                                } else {
                                    c4aVar6.Z();
                                }
                                if (this.b.n0) {
                                    this.b.p0 = true;
                                }
                                if (!z) {
                                    this.b.X = false;
                                }
                                if (z2) {
                                    this.b.W = false;
                                }
                                this.b.Y = z2;
                                f4a f4aVar = this.b.j;
                                StringBuilder sb = new StringBuilder("capture session configured: facing=");
                                sb.append(this.b.F);
                                sb.append(", fpsRange=");
                                sb.append(this.b.J);
                                sb.append(", elapsedMs=");
                                sb.append(c4a.y(this.b.I0));
                                sb.append(", segmentElapsedMs=");
                                sb.append(c4a.y(this.b.G0));
                                if (z2) {
                                    str = ", switchPath=SEQUENTIAL, switchElapsedMs=" + c4a.y(this.b.J0);
                                } else {
                                    str = "";
                                }
                                sb.append(str);
                                f4aVar.b(sb.toString());
                                c4a c4aVar8 = this.b;
                                c4aVar8.c.post(new q3a(c4aVar8, (byte) 4));
                                c4a c4aVar9 = this.b;
                                ap8 ap8Var = c4aVar9.k;
                                y5a y5aVar = c4aVar9.F;
                                z5a z5aVar = c4aVar9.H;
                                a6a a6aVar = c4aVar9.I;
                                Size size = c4aVar9.q;
                                c4a c4aVar10 = this.b;
                                ((f6a) ap8Var.b).i.post(new r47(ap8Var, new z3a(y5aVar, z5aVar, a6aVar, size, c4aVar10.N, c4aVar10.I()), z2, (byte) 22));
                                c4a c4aVar11 = this.b;
                                if (z) {
                                    c4aVar11.o();
                                    return;
                                }
                                y5a y5aVar2 = c4aVar11.E;
                                c4a c4aVar12 = this.b;
                                if (y5aVar2 != c4aVar12.F) {
                                    c4aVar12.d0(c4aVar12.E);
                                    return;
                                }
                                return;
                            }
                            throw new IllegalStateException("Camera request surfaces are unavailable");
                        } catch (Exception e2) {
                            boolean z4 = this.b.n0;
                            c4a c4aVar13 = this.b;
                            if (z4) {
                                c4aVar13.z("active request submission failed", e2, false);
                                return;
                            } else if (c4aVar13.I == a6a.FPS_60) {
                                c4aVar13.A("60 fps request submission rejected", e2);
                                return;
                            } else {
                                c4aVar13.R(e2);
                                return;
                            }
                        }
                    }
                }
                this.b.j.b("stale capture session ignored: deviceId=" + cameraCaptureSession.getDevice().getId());
                cameraCaptureSession.close();
                return;
        }
    }
}
