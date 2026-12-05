package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.util.Size;
import android.view.Surface;
public final class zt9 extends CameraCaptureSession.StateCallback {
    public final byte a;
    public final fu9 b;

    public zt9(fu9 fu9Var, byte b) {
        this.a = b;
        this.b = fu9Var;
    }

    @Override
    public final void onClosed(CameraCaptureSession cameraCaptureSession) {
        byte b = this.a;
        fu9 fu9Var = this.b;
        switch (b) {
            case 0:
                if (fu9Var.A == cameraCaptureSession) {
                    fu9Var.A = null;
                    fu9Var.C = null;
                    fu9Var.o0 = false;
                    return;
                }
                return;
            default:
                if (fu9Var.z == cameraCaptureSession) {
                    fu9Var.z = null;
                    fu9Var.B = null;
                    fu9Var.P = false;
                    fu9Var.j.b("capture session closed");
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
                fu9 fu9Var = this.b;
                if (fu9Var.m0 && fu9Var.q0 != null && cameraCaptureSession.getDevice() == fu9Var.q0) {
                    fu9Var.z("standby session configuration failed", null, true);
                    return;
                }
                return;
            default:
                cameraCaptureSession.close();
                fu9 fu9Var2 = this.b;
                if (fu9Var2.y != null) {
                    CameraDevice device = cameraCaptureSession.getDevice();
                    fu9 fu9Var3 = this.b;
                    if (device != fu9Var3.y) {
                        fu9Var2 = fu9Var3;
                    } else {
                        if (fu9Var3.z == cameraCaptureSession) {
                            fu9Var3.z = null;
                            fu9Var3.B = null;
                        }
                        if (fu9Var3.U) {
                            fu9 fu9Var4 = this.b;
                            if (fu9Var4.y != null && !fu9Var4.Y) {
                                fu9 fu9Var5 = this.b;
                                if (fu9Var5.m0) {
                                    fu9Var5.z("active session configuration failed", null, false);
                                    return;
                                } else if (fu9Var5.I == tv9.FPS_60) {
                                    fu9Var5.A("60 fps session configuration failed", null);
                                    return;
                                } else {
                                    fu9Var5.N(new IllegalStateException("Camera capture session configuration failed"));
                                    return;
                                }
                            }
                        }
                        this.b.j.b("stale capture session configuration failure ignored");
                        return;
                    }
                }
                ju9 ju9Var = fu9Var2.j;
                ju9Var.b("stale capture session configuration failure ignored: id=" + cameraCaptureSession.getDevice().getId());
                return;
        }
    }

    @Override
    public final void onConfigured(CameraCaptureSession cameraCaptureSession) {
        Surface surface;
        cu9 cu9Var;
        boolean z;
        boolean z2;
        String str;
        switch (this.a) {
            case 0:
                if (this.b.U) {
                    fu9 fu9Var = this.b;
                    if (fu9Var.m0 && fu9Var.q0 != null) {
                        CameraDevice device = cameraCaptureSession.getDevice();
                        fu9 fu9Var2 = this.b;
                        CameraDevice cameraDevice = fu9Var2.q0;
                        if (device == cameraDevice && (surface = fu9Var2.u) != null && (cu9Var = fu9Var2.r0) != null) {
                            try {
                                fu9Var2.A = cameraCaptureSession;
                                fu9Var2.C = fu9Var2.v(cameraDevice, surface, cu9Var, false, true);
                                CaptureRequest build = this.b.C.build();
                                fu9 fu9Var3 = this.b;
                                cameraCaptureSession.setRepeatingRequest(build, fu9Var3.u1, fu9Var3.n);
                                fu9 fu9Var4 = this.b;
                                fu9Var4.o0 = true;
                                fu9Var4.j.b("standby capture session configured: id=" + cameraCaptureSession.getDevice().getId() + ", elapsedMs=" + fu9.y(this.b.G0));
                                this.b.o();
                                return;
                            } catch (Exception e) {
                                this.b.z("standby request submission failed", e, true);
                                return;
                            }
                        }
                    }
                }
                this.b.j.b("stale standby capture session ignored: id=" + cameraCaptureSession.getDevice().getId());
                cameraCaptureSession.close();
                return;
            default:
                if (this.b.U && this.b.y != null) {
                    CameraDevice device2 = cameraCaptureSession.getDevice();
                    fu9 fu9Var5 = this.b;
                    CameraDevice cameraDevice2 = fu9Var5.y;
                    if (device2 == cameraDevice2) {
                        fu9Var5.z = cameraCaptureSession;
                        try {
                            fu9Var5.F = fu9Var5.G;
                            if (cameraDevice2 != null && fu9Var5.t != null) {
                                fu9Var5.B = fu9Var5.v(cameraDevice2, fu9Var5.t, fu9Var5.g(), true, true);
                                ou9 ou9Var = this.b.v;
                                if (ou9Var != null) {
                                    Handler handler = ou9Var.u;
                                    if (ou9Var.r0 && handler != null) {
                                        handler.post(new lu9(ou9Var, (byte) 0));
                                    }
                                }
                                fu9 fu9Var6 = this.b;
                                if (fu9Var6.m0 && fu9Var6.s0 != null) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (fu9Var6.W && !z) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                CameraCaptureSession cameraCaptureSession2 = fu9Var6.z;
                                CaptureRequest.Builder builder = fu9Var6.B;
                                if (cameraCaptureSession2 != null && builder != null) {
                                    cameraCaptureSession2.setRepeatingRequest(builder.build(), fu9Var6.u1, fu9Var6.n);
                                }
                                boolean z3 = this.b.d0;
                                fu9 fu9Var7 = this.b;
                                if (!z3) {
                                    fu9Var7.n.removeCallbacks(fu9Var7.n1);
                                    fu9 fu9Var8 = this.b;
                                    fu9Var8.n.postDelayed(fu9Var8.n1, 2000L);
                                } else {
                                    fu9Var7.W();
                                }
                                fu9 fu9Var9 = this.b;
                                if (fu9Var9.m0) {
                                    fu9Var9.n0 = true;
                                }
                                if (!z) {
                                    fu9Var9.W = false;
                                }
                                if (z2) {
                                    fu9Var9.V = false;
                                }
                                fu9Var9.X = z2;
                                ju9 ju9Var = this.b.j;
                                StringBuilder sb = new StringBuilder("capture session configured: facing=");
                                sb.append(this.b.F);
                                sb.append(", fpsRange=");
                                sb.append(this.b.J);
                                sb.append(", elapsedMs=");
                                sb.append(fu9.y(this.b.G0));
                                sb.append(", segmentElapsedMs=");
                                sb.append(fu9.y(this.b.E0));
                                if (z2) {
                                    str = ", switchPath=SEQUENTIAL, switchElapsedMs=" + fu9.y(this.b.H0);
                                } else {
                                    str = "";
                                }
                                sb.append(str);
                                ju9Var.b(sb.toString());
                                fu9 fu9Var10 = this.b;
                                fu9Var10.c.post(new ut9(fu9Var10, (byte) 4));
                                fu9 fu9Var11 = this.b;
                                mc9 mc9Var = fu9Var11.k;
                                rv9 rv9Var = fu9Var11.F;
                                sv9 sv9Var = fu9Var11.H;
                                tv9 tv9Var = fu9Var11.I;
                                Size size = fu9Var11.q;
                                fu9 fu9Var12 = this.b;
                                ((yv9) mc9Var.b).i.post(new dw6(mc9Var, new bu9(rv9Var, sv9Var, tv9Var, size, fu9Var12.N, fu9Var12.F()), z2, (byte) 20));
                                fu9 fu9Var13 = this.b;
                                if (z) {
                                    fu9Var13.o();
                                    return;
                                }
                                rv9 rv9Var2 = fu9Var13.E;
                                fu9 fu9Var14 = this.b;
                                if (rv9Var2 != fu9Var14.F) {
                                    fu9Var14.a0(fu9Var14.E);
                                    return;
                                }
                                return;
                            }
                            throw new IllegalStateException("Camera request surfaces are unavailable");
                        } catch (Exception e2) {
                            fu9 fu9Var15 = this.b;
                            if (fu9Var15.m0) {
                                fu9Var15.z("active request submission failed", e2, false);
                                return;
                            } else if (fu9Var15.I == tv9.FPS_60) {
                                fu9Var15.A("60 fps request submission rejected", e2);
                                return;
                            } else {
                                fu9Var15.N(e2);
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
