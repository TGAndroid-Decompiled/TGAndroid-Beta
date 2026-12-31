package defpackage;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.view.Surface;
public final class yq9 implements Runnable {
    public final byte a;
    public final jr9 b;
    public final boolean c;

    public yq9(jr9 jr9Var, boolean z, byte b) {
        this.a = b;
        this.b = jr9Var;
        this.c = z;
    }

    @Override
    public final void run() {
        String str;
        CameraDevice cameraDevice;
        hr9 hr9Var;
        Surface surface;
        boolean z = false;
        switch (this.a) {
            case 0:
                jr9 jr9Var = this.b;
                boolean z2 = this.c;
                if (jr9Var.P != z2) {
                    jr9Var.P = z2;
                    CameraCaptureSession cameraCaptureSession = jr9Var.A;
                    mr9 mr9Var = jr9Var.j;
                    StringBuilder sb = new StringBuilder("standby torch requested: enabled=");
                    sb.append(z2);
                    sb.append(", available=");
                    hr9 hr9Var2 = jr9Var.t0;
                    if (hr9Var2 != null && hr9Var2.b == et9.b && jr9.D(hr9Var2.c)) {
                        z = true;
                    }
                    sb.append(z);
                    sb.append(", standbyId=");
                    CameraDevice cameraDevice2 = jr9Var.s0;
                    if (cameraDevice2 != null) {
                        str = cameraDevice2.getId();
                    } else {
                        str = null;
                    }
                    sb.append(str);
                    mr9Var.b(sb.toString());
                    if (jr9Var.n0 && cameraCaptureSession != null && (cameraDevice = jr9Var.s0) != null && (hr9Var = jr9Var.t0) != null && (surface = jr9Var.u) != null) {
                        try {
                            CaptureRequest.Builder v = jr9Var.v(cameraDevice, surface, hr9Var, false, false);
                            jr9Var.C = v;
                            cameraCaptureSession.setRepeatingRequest(v.build(), jr9Var.B1, jr9Var.n);
                            return;
                        } catch (CameraAccessException | IllegalArgumentException | IllegalStateException e) {
                            mr9 mr9Var2 = jr9Var.j;
                            mr9Var2.b("standby torch request failed: " + e.getMessage());
                            return;
                        }
                    }
                    return;
                }
                return;
            default:
                jr9 jr9Var2 = this.b;
                boolean z3 = this.c;
                jr9Var2.O = z3;
                jr9Var2.Q = jr9Var2.I();
                jr9Var2.R = 0;
                jr9Var2.S = 0;
                mr9 mr9Var3 = jr9Var2.j;
                mr9Var3.b("torch requested: enabled=" + z3 + ", available=" + jr9Var2.I() + ", cameraId=" + jr9Var2.o + ", facing=" + jr9Var2.F);
                jr9Var2.a();
                return;
        }
    }
}
