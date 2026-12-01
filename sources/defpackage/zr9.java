package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.util.Size;
import android.view.Surface;
public final class zr9 extends CameraCaptureSession.StateCallback {
    public final byte a;
    public final fs9 b;

    public zr9(fs9 fs9Var, byte b) {
        this.a = b;
        this.b = fs9Var;
    }

    @Override
    public final void onClosed(CameraCaptureSession cameraCaptureSession) {
        byte b = this.a;
        fs9 fs9Var = this.b;
        switch (b) {
            case 0:
                if (fs9Var.A == cameraCaptureSession) {
                    fs9Var.A = null;
                    fs9Var.C = null;
                    fs9Var.m0 = false;
                    return;
                }
                return;
            default:
                if (fs9Var.z == cameraCaptureSession) {
                    fs9Var.z = null;
                    fs9Var.B = null;
                    fs9Var.P = false;
                    fs9Var.j.b("capture session closed");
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
                fs9 fs9Var = this.b;
                if (fs9Var.k0 && fs9Var.o0 != null && cameraCaptureSession.getDevice() == fs9Var.o0) {
                    fs9Var.y("standby session configuration failed", null, true);
                    return;
                }
                return;
            default:
                cameraCaptureSession.close();
                fs9 fs9Var2 = this.b;
                if (fs9Var2.y != null) {
                    CameraDevice device = cameraCaptureSession.getDevice();
                    fs9 fs9Var3 = this.b;
                    if (device != fs9Var3.y) {
                        fs9Var2 = fs9Var3;
                    } else {
                        if (fs9Var3.z == cameraCaptureSession) {
                            fs9Var3.z = null;
                            fs9Var3.B = null;
                        }
                        if (fs9Var3.U) {
                            fs9 fs9Var4 = this.b;
                            if (fs9Var4.y != null && !fs9Var4.Y) {
                                fs9 fs9Var5 = this.b;
                                if (fs9Var5.k0) {
                                    fs9Var5.y("active session configuration failed", null, false);
                                    return;
                                } else if (fs9Var5.I == ut9.FPS_60) {
                                    fs9Var5.z("60 fps session configuration failed", null);
                                    return;
                                } else {
                                    fs9Var5.M(new IllegalStateException("Camera capture session configuration failed"));
                                    return;
                                }
                            }
                        }
                        this.b.j.b("stale capture session configuration failure ignored");
                        return;
                    }
                }
                js9 js9Var = fs9Var2.j;
                js9Var.b("stale capture session configuration failure ignored: id=" + cameraCaptureSession.getDevice().getId());
                return;
        }
    }

    @Override
    public final void onConfigured(CameraCaptureSession cameraCaptureSession) {
        Surface surface;
        cs9 cs9Var;
        boolean z;
        boolean z2;
        String str;
        switch (this.a) {
            case 0:
                if (this.b.U) {
                    fs9 fs9Var = this.b;
                    if (fs9Var.k0 && fs9Var.o0 != null) {
                        CameraDevice device = cameraCaptureSession.getDevice();
                        fs9 fs9Var2 = this.b;
                        CameraDevice cameraDevice = fs9Var2.o0;
                        if (device == cameraDevice && (surface = fs9Var2.u) != null && (cs9Var = fs9Var2.p0) != null) {
                            try {
                                fs9Var2.A = cameraCaptureSession;
                                fs9Var2.C = fs9Var2.u(cameraDevice, surface, cs9Var, false, true);
                                CaptureRequest build = this.b.C.build();
                                fs9 fs9Var3 = this.b;
                                cameraCaptureSession.setRepeatingRequest(build, fs9Var3.r1, fs9Var3.n);
                                fs9 fs9Var4 = this.b;
                                fs9Var4.m0 = true;
                                fs9Var4.j.b("standby capture session configured: id=" + cameraCaptureSession.getDevice().getId() + ", elapsedMs=" + fs9.x(this.b.E0));
                                this.b.n();
                                return;
                            } catch (Exception e) {
                                this.b.y("standby request submission failed", e, true);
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
                    fs9 fs9Var5 = this.b;
                    CameraDevice cameraDevice2 = fs9Var5.y;
                    if (device2 == cameraDevice2) {
                        fs9Var5.z = cameraCaptureSession;
                        try {
                            fs9Var5.F = fs9Var5.G;
                            if (cameraDevice2 != null && fs9Var5.t != null) {
                                fs9Var5.B = fs9Var5.u(cameraDevice2, fs9Var5.t, fs9Var5.g(), true, true);
                                ps9 ps9Var = this.b.v;
                                if (ps9Var != null) {
                                    Handler handler = ps9Var.u;
                                    if (ps9Var.r0 && handler != null) {
                                        handler.post(new ms9(ps9Var, (byte) 0));
                                    }
                                }
                                fs9 fs9Var6 = this.b;
                                if (fs9Var6.k0 && fs9Var6.q0 != null) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (fs9Var6.W && !z) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                CameraCaptureSession cameraCaptureSession2 = fs9Var6.z;
                                CaptureRequest.Builder builder = fs9Var6.B;
                                if (cameraCaptureSession2 != null && builder != null) {
                                    cameraCaptureSession2.setRepeatingRequest(builder.build(), fs9Var6.r1, fs9Var6.n);
                                }
                                fs9 fs9Var7 = this.b;
                                if (fs9Var7.k0) {
                                    fs9Var7.l0 = true;
                                }
                                if (!z) {
                                    fs9Var7.W = false;
                                }
                                if (z2) {
                                    fs9Var7.V = false;
                                }
                                fs9Var7.X = z2;
                                js9 js9Var = this.b.j;
                                StringBuilder sb = new StringBuilder("capture session configured: facing=");
                                sb.append(this.b.F);
                                sb.append(", fpsRange=");
                                sb.append(this.b.J);
                                sb.append(", elapsedMs=");
                                sb.append(fs9.x(this.b.E0));
                                sb.append(", segmentElapsedMs=");
                                sb.append(fs9.x(this.b.C0));
                                if (z2) {
                                    str = ", switchPath=SEQUENTIAL, switchElapsedMs=" + fs9.x(this.b.F0);
                                } else {
                                    str = "";
                                }
                                sb.append(str);
                                js9Var.b(sb.toString());
                                fs9 fs9Var8 = this.b;
                                fs9Var8.c.post(new ur9(fs9Var8, (byte) 4));
                                fs9 fs9Var9 = this.b;
                                tm8 tm8Var = fs9Var9.k;
                                st9 st9Var = fs9Var9.F;
                                tt9 tt9Var = fs9Var9.H;
                                ut9 ut9Var = fs9Var9.I;
                                Size size = fs9Var9.q;
                                fs9 fs9Var10 = this.b;
                                ((zt9) tm8Var.b).i.post(new yu6(tm8Var, new bs9(st9Var, tt9Var, ut9Var, size, fs9Var10.N, fs9Var10.E()), z2, (byte) 20));
                                fs9 fs9Var11 = this.b;
                                if (z) {
                                    fs9Var11.n();
                                    return;
                                }
                                st9 st9Var2 = fs9Var11.E;
                                fs9 fs9Var12 = this.b;
                                if (st9Var2 != fs9Var12.F) {
                                    fs9Var12.Y(fs9Var12.E);
                                    return;
                                }
                                return;
                            }
                            throw new IllegalStateException("Camera request surfaces are unavailable");
                        } catch (Exception e2) {
                            fs9 fs9Var13 = this.b;
                            if (fs9Var13.k0) {
                                fs9Var13.y("active request submission failed", e2, false);
                                return;
                            } else if (fs9Var13.I == ut9.FPS_60) {
                                fs9Var13.z("60 fps request submission rejected", e2);
                                return;
                            } else {
                                fs9Var13.M(e2);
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
