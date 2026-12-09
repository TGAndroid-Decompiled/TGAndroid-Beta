package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
public final class zvb implements SensorEventListener {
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
                nwb.h = 1.0f;
            } else {
                ceil = ((float) Math.ceil((Math.log(f) * 9.932299613952637d) + 27.05900001525879d)) / 100.0f;
                nwb.h = ceil;
            }
            long j = 1800;
            if (ceil <= nwb.q) {
                MediaController z = MediaController.z();
                if (z.J) {
                    if (!z.I()) {
                        pa7 pa7Var = z.v0;
                        if (pa7Var != null && (pa7.R4(pa7Var.k) || z.v0.h4())) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                if (nwb.j) {
                    nwb.j = false;
                    bm.r(nwb.l);
                }
                if (!nwb.k) {
                    nwb.k = true;
                    pw pwVar = nwb.m;
                    if (Math.abs(nwb.i - SystemClock.elapsedRealtime()) < 12000) {
                        j = 12000;
                    }
                    bm.g3(pwVar, j);
                    return;
                }
                return;
            }
            if (nwb.k) {
                nwb.k = false;
                bm.r(nwb.m);
            }
            if (!nwb.j) {
                nwb.j = true;
                pw pwVar2 = nwb.l;
                if (Math.abs(nwb.i - SystemClock.elapsedRealtime()) < 12000) {
                    j = 12000;
                }
                bm.g3(pwVar2, j);
            }
        }
    }

    @Override
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
