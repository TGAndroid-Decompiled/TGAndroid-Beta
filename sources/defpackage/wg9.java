package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
public final class wg9 implements SensorEventListener {
    public final bh9 a;

    public wg9(bh9 bh9Var) {
        this.a = bh9Var;
    }

    @Override
    public final void onSensorChanged(SensorEvent sensorEvent) {
        float[] fArr = sensorEvent.values;
        float f = fArr[0];
        bh9 bh9Var = this.a;
        bh9Var.L6 = f;
        float f2 = fArr[1];
        bh9Var.M6 = f2;
        float f3 = fArr[2];
        if (!bh9Var.P6) {
            bh9Var.N6 = f;
            bh9Var.O6 = f2;
            bh9Var.P6 = true;
        }
    }

    @Override
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
