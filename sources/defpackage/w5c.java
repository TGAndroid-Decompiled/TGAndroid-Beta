package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
public final class w5c implements SensorEventListener {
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
                j6c.h = 1.0f;
            } else {
                ceil = ((float) Math.ceil((Math.log(f) * 9.932299613952637d) + 27.05900001525879d)) / 100.0f;
                j6c.h = ceil;
            }
            long j = 1800;
            if (ceil <= j6c.q) {
                MediaController x = MediaController.x();
                if (x.M) {
                    if (!x.I()) {
                        ug7 ug7Var = x.y0;
                        if (ug7Var != null && (ug7.W4(ug7Var.k) || x.y0.l4())) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                if (j6c.j) {
                    j6c.j = false;
                    cm.r(j6c.l);
                }
                if (!j6c.k) {
                    j6c.k = true;
                    rw rwVar = j6c.m;
                    if (Math.abs(j6c.i - SystemClock.elapsedRealtime()) < 12000) {
                        j = 12000;
                    }
                    cm.g3(rwVar, j);
                    return;
                }
                return;
            }
            if (j6c.k) {
                j6c.k = false;
                cm.r(j6c.m);
            }
            if (!j6c.j) {
                j6c.j = true;
                rw rwVar2 = j6c.l;
                if (Math.abs(j6c.i - SystemClock.elapsedRealtime()) < 12000) {
                    j = 12000;
                }
                cm.g3(rwVar2, j);
            }
        }
    }

    @Override
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
