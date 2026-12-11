package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.util.Size;
import android.view.Surface;
public final class xu9 extends CameraCaptureSession.StateCallback {
    public final byte a;
    public final cv9 b;

    public xu9(cv9 cv9Var, byte b) {
        this.a = b;
        this.b = cv9Var;
    }

    @Override
    public final void onClosed(CameraCaptureSession cameraCaptureSession) {
        byte b = this.a;
        cv9 cv9Var = this.b;
        switch (b) {
            case 0:
                if (cv9Var.A == cameraCaptureSession) {
                    cv9Var.A = null;
                    cv9Var.C = null;
                    cv9Var.o0 = false;
                    return;
                }
                return;
            default:
                if (cv9Var.z == cameraCaptureSession) {
                    cv9Var.z = null;
                    cv9Var.B = null;
                    cv9Var.P = false;
                    cv9Var.j.b("capture session closed");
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
                cv9 cv9Var = this.b;
                if (cv9Var.m0 && cv9Var.q0 != null && cameraCaptureSession.getDevice() == cv9Var.q0) {
                    cv9Var.z("standby session configuration failed", null, true);
                    return;
                }
                return;
            default:
                cameraCaptureSession.close();
                cv9 cv9Var2 = this.b;
                if (cv9Var2.y != null) {
                    CameraDevice device = cameraCaptureSession.getDevice();
                    cv9 cv9Var3 = this.b;
                    if (device != cv9Var3.y) {
                        cv9Var2 = cv9Var3;
                    } else {
                        if (cv9Var3.z == cameraCaptureSession) {
                            cv9Var3.z = null;
                            cv9Var3.B = null;
                        }
                        if (cv9Var3.U) {
                            cv9 cv9Var4 = this.b;
                            if (cv9Var4.y != null && !cv9Var4.Y) {
                                cv9 cv9Var5 = this.b;
                                if (cv9Var5.m0) {
                                    cv9Var5.z("active session configuration failed", null, false);
                                    return;
                                } else if (cv9Var5.I == rw9.FPS_60) {
                                    cv9Var5.A("60 fps session configuration failed", null);
                                    return;
                                } else {
                                    cv9Var5.N(new IllegalStateException("Camera capture session configuration failed"));
                                    return;
                                }
                            }
                        }
                        this.b.j.b("stale capture session configuration failure ignored");
                        return;
                    }
                }
                gv9 gv9Var = cv9Var2.j;
                gv9Var.b("stale capture session configuration failure ignored: id=" + cameraCaptureSession.getDevice().getId());
                return;
        }
    }

    @Override
    public final void onConfigured(CameraCaptureSession cameraCaptureSession) {
        Surface surface;
        av9 av9Var;
        boolean z;
        boolean z2;
        String str;
        switch (this.a) {
            case 0:
                if (this.b.U) {
                    cv9 cv9Var = this.b;
                    if (cv9Var.m0 && cv9Var.q0 != null) {
                        CameraDevice device = cameraCaptureSession.getDevice();
                        cv9 cv9Var2 = this.b;
                        CameraDevice cameraDevice = cv9Var2.q0;
                        if (device == cameraDevice && (surface = cv9Var2.u) != null && (av9Var = cv9Var2.r0) != null) {
                            try {
                                cv9Var2.A = cameraCaptureSession;
                                cv9Var2.C = cv9Var2.v(cameraDevice, surface, av9Var, false, true);
                                CaptureRequest build = this.b.C.build();
                                cv9 cv9Var3 = this.b;
                                cameraCaptureSession.setRepeatingRequest(build, cv9Var3.u1, cv9Var3.n);
                                cv9 cv9Var4 = this.b;
                                cv9Var4.o0 = true;
                                cv9Var4.j.b("standby capture session configured: id=" + cameraCaptureSession.getDevice().getId() + ", elapsedMs=" + cv9.y(this.b.G0));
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
                    cv9 cv9Var5 = this.b;
                    CameraDevice cameraDevice2 = cv9Var5.y;
                    if (device2 == cameraDevice2) {
                        cv9Var5.z = cameraCaptureSession;
                        try {
                            cv9Var5.F = cv9Var5.G;
                            if (cameraDevice2 != null && cv9Var5.t != null) {
                                cv9Var5.B = cv9Var5.v(cameraDevice2, cv9Var5.t, cv9Var5.g(), true, true);
                                lv9 lv9Var = this.b.v;
                                if (lv9Var != null) {
                                    Handler handler = lv9Var.u;
                                    if (lv9Var.r0 && handler != null) {
                                        handler.post(new iv9(lv9Var, (byte) 0));
                                    }
                                }
                                cv9 cv9Var6 = this.b;
                                if (cv9Var6.m0 && cv9Var6.s0 != null) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (cv9Var6.W && !z) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                CameraCaptureSession cameraCaptureSession2 = cv9Var6.z;
                                CaptureRequest.Builder builder = cv9Var6.B;
                                if (cameraCaptureSession2 != null && builder != null) {
                                    cameraCaptureSession2.setRepeatingRequest(builder.build(), cv9Var6.u1, cv9Var6.n);
                                }
                                boolean z3 = this.b.d0;
                                cv9 cv9Var7 = this.b;
                                if (!z3) {
                                    cv9Var7.n.removeCallbacks(cv9Var7.n1);
                                    cv9 cv9Var8 = this.b;
                                    cv9Var8.n.postDelayed(cv9Var8.n1, 2000L);
                                } else {
                                    cv9Var7.W();
                                }
                                cv9 cv9Var9 = this.b;
                                if (cv9Var9.m0) {
                                    cv9Var9.n0 = true;
                                }
                                if (!z) {
                                    cv9Var9.W = false;
                                }
                                if (z2) {
                                    cv9Var9.V = false;
                                }
                                cv9Var9.X = z2;
                                gv9 gv9Var = this.b.j;
                                StringBuilder sb = new StringBuilder("capture session configured: facing=");
                                sb.append(this.b.F);
                                sb.append(", fpsRange=");
                                sb.append(this.b.J);
                                sb.append(", elapsedMs=");
                                sb.append(cv9.y(this.b.G0));
                                sb.append(", segmentElapsedMs=");
                                sb.append(cv9.y(this.b.E0));
                                if (z2) {
                                    str = ", switchPath=SEQUENTIAL, switchElapsedMs=" + cv9.y(this.b.H0);
                                } else {
                                    str = "";
                                }
                                sb.append(str);
                                gv9Var.b(sb.toString());
                                cv9 cv9Var10 = this.b;
                                cv9Var10.c.post(new su9(cv9Var10, (byte) 4));
                                cv9 cv9Var11 = this.b;
                                uj9 uj9Var = cv9Var11.k;
                                pw9 pw9Var = cv9Var11.F;
                                qw9 qw9Var = cv9Var11.H;
                                rw9 rw9Var = cv9Var11.I;
                                Size size = cv9Var11.q;
                                cv9 cv9Var12 = this.b;
                                ((ww9) uj9Var.b).i.post(new jx6(uj9Var, new zu9(pw9Var, qw9Var, rw9Var, size, cv9Var12.N, cv9Var12.F()), z2, (byte) 21));
                                cv9 cv9Var13 = this.b;
                                if (z) {
                                    cv9Var13.o();
                                    return;
                                }
                                pw9 pw9Var2 = cv9Var13.E;
                                cv9 cv9Var14 = this.b;
                                if (pw9Var2 != cv9Var14.F) {
                                    cv9Var14.a0(cv9Var14.E);
                                    return;
                                }
                                return;
                            }
                            throw new IllegalStateException("Camera request surfaces are unavailable");
                        } catch (Exception e2) {
                            cv9 cv9Var15 = this.b;
                            if (cv9Var15.m0) {
                                cv9Var15.z("active request submission failed", e2, false);
                                return;
                            } else if (cv9Var15.I == rw9.FPS_60) {
                                cv9Var15.A("60 fps request submission rejected", e2);
                                return;
                            } else {
                                cv9Var15.N(e2);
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
