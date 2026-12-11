package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
public final class vvb implements SensorEventListener {
    @Override
    public final void onSensorChanged(SensorEvent sensorEvent) {
        float ceil;
        float f = sensorEvent.values[0];
        if (f <= 0.0f) {
            f = 0.1f;
        }
        if (!a.x && a.w) {
            if (f > 500.0f) {
                ceil = 1.0f;
                jwb.h = 1.0f;
            } else {
                ceil = ((float) Math.ceil((Math.log(f) * 9.932299613952637d) + 27.05900001525879d)) / 100.0f;
                jwb.h = ceil;
            }
            long j = 1800;
            if (ceil <= jwb.q) {
                MediaController y = MediaController.y();
                if (y.J) {
                    if (!y.J()) {
                        ca7 ca7Var = y.v0;
                        if (ca7Var != null && (ca7.R4(ca7Var.k) || y.v0.h4())) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                if (jwb.j) {
                    jwb.j = false;
                    am.r(jwb.l);
                }
                if (!jwb.k) {
                    jwb.k = true;
                    ow owVar = jwb.m;
                    if (Math.abs(jwb.i - SystemClock.elapsedRealtime()) < 12000) {
                        j = 12000;
                    }
                    am.g3(owVar, j);
                    return;
                }
                return;
            }
            if (jwb.k) {
                jwb.k = false;
                am.r(jwb.m);
            }
            if (!jwb.j) {
                jwb.j = true;
                ow owVar2 = jwb.l;
                if (Math.abs(jwb.i - SystemClock.elapsedRealtime()) < 12000) {
                    j = 12000;
                }
                am.g3(owVar2, j);
            }
        }
    }

    @Override
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
