package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.os.SystemClock;
public final class yu9 extends CameraCaptureSession.CaptureCallback {
    public final cv9 a;

    public yu9(cv9 cv9Var) {
        this.a = cv9Var;
    }

    @Override
    public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        byte b;
        Object valueOf;
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        cv9 cv9Var = this.a;
        gv9 gv9Var = cv9Var.j;
        if (cameraCaptureSession == cv9Var.z) {
            if (cv9Var.P) {
                Object tag = captureRequest.getTag();
                if ((tag instanceof Integer) && ((Integer) tag).intValue() == cv9Var.T) {
                    cv9Var.Q++;
                    Integer num = (Integer) totalCaptureResult.get(CaptureResult.FLASH_MODE);
                    Integer num2 = (Integer) totalCaptureResult.get(CaptureResult.FLASH_STATE);
                    if (!cv9Var.O ? !(num == null || num.intValue() == 0) : !(num != null && num.intValue() == 2)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (cv9Var.O && num2 != null && num2.intValue() != 3 && num2.intValue() != 4) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (z2 && z3) {
                        gv9Var.b("torch result confirmed: enabled=" + cv9Var.O + ", resultMode=" + num + ", flashState=" + num2 + ", frames=" + cv9Var.Q + ", retries=" + cv9Var.R);
                        cv9Var.P = false;
                    } else {
                        int i2 = cv9Var.Q;
                        if (i2 == 3 && (i = cv9Var.R) == 0) {
                            cv9Var.R = i + 1;
                            cv9Var.Q = 0;
                            gv9Var.b("torch result not applied; rebuilding request: enabled=" + cv9Var.O + ", resultMode=" + num + ", flashState=" + num2);
                            cv9Var.a();
                        } else if (i2 >= 6) {
                            gv9Var.b("torch result failed: enabled=" + cv9Var.O + ", resultMode=" + num + ", flashState=" + num2 + ", retries=" + cv9Var.R);
                            cv9Var.P = false;
                        }
                    }
                }
            }
            Long l = (Long) totalCaptureResult.get(CaptureResult.SENSOR_TIMESTAMP);
            if (l != null && l.longValue() > cv9Var.Y0) {
                long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                if (cv9Var.X0 == 0) {
                    cv9Var.X0 = l.longValue();
                    cv9Var.Z0 = 1L;
                } else {
                    long longValue = l.longValue() - cv9Var.Y0;
                    cv9Var.b1++;
                    cv9Var.c1 += longValue;
                    double d = longValue;
                    cv9Var.d1 = (d * d) + cv9Var.d1;
                    long j = cv9Var.e1;
                    if (j == 0 || longValue < j) {
                        cv9Var.e1 = longValue;
                    }
                    cv9Var.f1 = Math.max(cv9Var.f1, longValue);
                    if (longValue > 50000000) {
                        cv9Var.g1++;
                    }
                    if (longValue > 100000000) {
                        cv9Var.h1++;
                    }
                    cv9Var.Z0++;
                }
                long j2 = cv9Var.a1;
                if (j2 != 0) {
                    long j3 = elapsedRealtimeNanos - j2;
                    cv9Var.i1++;
                    cv9Var.j1 += j3;
                    cv9Var.k1 = Math.max(cv9Var.k1, j3);
                }
                cv9Var.a1 = elapsedRealtimeNanos;
                cv9Var.Y0 = l.longValue();
                long longValue2 = l.longValue() - cv9Var.X0;
                if (longValue2 >= 3000000000L) {
                    float f = (((float) (cv9Var.Z0 - 1)) * 1.0E9f) / ((float) longValue2);
                    rw9 rw9Var = cv9Var.I;
                    if (rw9Var == null) {
                        b = 0;
                    } else {
                        b = rw9Var.a;
                    }
                    StringBuilder sb = new StringBuilder("camera capture rate: measuredFps=");
                    sb.append(f);
                    sb.append(", requestedFps=");
                    sb.append((int) cv9Var.h.a);
                    sb.append(", activeFps=");
                    if (b == 0) {
                        valueOf = "unknown";
                    } else {
                        valueOf = Integer.valueOf(b);
                    }
                    sb.append(valueOf);
                    sb.append(", targetMet=");
                    if (b != 0 && f < b * 0.85f) {
                        z = false;
                    } else {
                        z = true;
                    }
                    sb.append(z);
                    sb.append(", fpsRange=");
                    sb.append(cv9Var.J);
                    sb.append(", sensorIntervalMs={avg=");
                    sb.append(cv9.d(cv9Var.c1, cv9Var.b1));
                    sb.append(", min=");
                    sb.append(((float) cv9Var.e1) / 1000000.0f);
                    sb.append(", max=");
                    sb.append(((float) cv9Var.f1) / 1000000.0f);
                    sb.append(", jitter=");
                    sb.append(cv9.V(cv9Var.d1, cv9Var.c1, cv9Var.b1));
                    sb.append("}, sensorGaps={over50ms=");
                    sb.append(cv9Var.g1);
                    sb.append(", over100ms=");
                    sb.append(cv9Var.h1);
                    sb.append("}, callbackIntervalMs={avg=");
                    sb.append(cv9.d(cv9Var.j1, cv9Var.i1));
                    sb.append(", max=");
                    sb.append(((float) cv9Var.k1) / 1000000.0f);
                    sb.append("}");
                    gv9Var.b(sb.toString());
                    cv9Var.O();
                    cv9Var.X0 = l.longValue();
                    cv9Var.Y0 = l.longValue();
                    cv9Var.Z0 = 1L;
                    cv9Var.a1 = elapsedRealtimeNanos;
                }
            }
        }
    }
}
