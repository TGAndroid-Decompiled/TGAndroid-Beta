package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.os.SystemClock;
public final class z4a extends CameraCaptureSession.CaptureCallback {
    public final d5a a;

    public z4a(d5a d5aVar) {
        this.a = d5aVar;
    }

    @Override
    public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        byte b;
        Object valueOf;
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        d5a d5aVar = this.a;
        g5a g5aVar = d5aVar.j;
        if (cameraCaptureSession == d5aVar.z) {
            if (d5aVar.Q) {
                Object tag = captureRequest.getTag();
                if ((tag instanceof Integer) && ((Integer) tag).intValue() == d5aVar.U) {
                    d5aVar.R++;
                    Integer num = (Integer) totalCaptureResult.get(CaptureResult.FLASH_MODE);
                    Integer num2 = (Integer) totalCaptureResult.get(CaptureResult.FLASH_STATE);
                    if (!d5aVar.O ? !(num == null || num.intValue() == 0) : !(num != null && num.intValue() == 2)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (d5aVar.O && num2 != null && num2.intValue() != 3 && num2.intValue() != 4) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (z2 && z3) {
                        g5aVar.b("torch result confirmed: enabled=" + d5aVar.O + ", resultMode=" + num + ", flashState=" + num2 + ", frames=" + d5aVar.R + ", retries=" + d5aVar.S);
                        d5aVar.Q = false;
                    } else {
                        int i2 = d5aVar.R;
                        if (i2 == 3 && (i = d5aVar.S) == 0) {
                            d5aVar.S = i + 1;
                            d5aVar.R = 0;
                            g5aVar.b("torch result not applied; rebuilding request: enabled=" + d5aVar.O + ", resultMode=" + num + ", flashState=" + num2);
                            d5aVar.a();
                        } else if (i2 >= 6) {
                            g5aVar.b("torch result failed: enabled=" + d5aVar.O + ", resultMode=" + num + ", flashState=" + num2 + ", retries=" + d5aVar.S);
                            d5aVar.Q = false;
                        }
                    }
                }
            }
            Long l = (Long) totalCaptureResult.get(CaptureResult.SENSOR_TIMESTAMP);
            if (l != null && l.longValue() > d5aVar.Z0) {
                long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                if (d5aVar.Y0 == 0) {
                    d5aVar.Y0 = l.longValue();
                    d5aVar.a1 = 1L;
                } else {
                    long longValue = l.longValue() - d5aVar.Z0;
                    d5aVar.c1++;
                    d5aVar.d1 += longValue;
                    double d = longValue;
                    d5aVar.e1 = (d * d) + d5aVar.e1;
                    long j = d5aVar.f1;
                    if (j == 0 || longValue < j) {
                        d5aVar.f1 = longValue;
                    }
                    d5aVar.g1 = Math.max(d5aVar.g1, longValue);
                    if (longValue > 50000000) {
                        d5aVar.h1++;
                    }
                    if (longValue > 100000000) {
                        d5aVar.i1++;
                    }
                    d5aVar.a1++;
                }
                long j2 = d5aVar.b1;
                if (j2 != 0) {
                    long j3 = elapsedRealtimeNanos - j2;
                    d5aVar.j1++;
                    d5aVar.k1 += j3;
                    d5aVar.l1 = Math.max(d5aVar.l1, j3);
                }
                d5aVar.b1 = elapsedRealtimeNanos;
                d5aVar.Z0 = l.longValue();
                long longValue2 = l.longValue() - d5aVar.Y0;
                if (longValue2 >= 3000000000L) {
                    float f = (((float) (d5aVar.a1 - 1)) * 1.0E9f) / ((float) longValue2);
                    a7a a7aVar = d5aVar.I;
                    if (a7aVar == null) {
                        b = 0;
                    } else {
                        b = a7aVar.a;
                    }
                    StringBuilder sb = new StringBuilder("camera capture rate: measuredFps=");
                    sb.append(f);
                    sb.append(", requestedFps=");
                    sb.append((int) d5aVar.h.a);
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
                    sb.append(d5aVar.J);
                    sb.append(", sensorIntervalMs={avg=");
                    sb.append(d5a.d(d5aVar.d1, d5aVar.c1));
                    sb.append(", min=");
                    sb.append(((float) d5aVar.f1) / 1000000.0f);
                    sb.append(", max=");
                    sb.append(((float) d5aVar.g1) / 1000000.0f);
                    sb.append(", jitter=");
                    sb.append(d5a.W(d5aVar.e1, d5aVar.d1, d5aVar.c1));
                    sb.append("}, sensorGaps={over50ms=");
                    sb.append(d5aVar.h1);
                    sb.append(", over100ms=");
                    sb.append(d5aVar.i1);
                    sb.append("}, callbackIntervalMs={avg=");
                    sb.append(d5a.d(d5aVar.k1, d5aVar.j1));
                    sb.append(", max=");
                    sb.append(((float) d5aVar.l1) / 1000000.0f);
                    sb.append("}");
                    g5aVar.b(sb.toString());
                    d5aVar.Q();
                    d5aVar.Y0 = l.longValue();
                    d5aVar.Z0 = l.longValue();
                    d5aVar.a1 = 1L;
                    d5aVar.b1 = elapsedRealtimeNanos;
                }
            }
        }
    }
}
