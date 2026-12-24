package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
public final class wh9 implements SensorEventListener {
    public final bi9 a;

    public wh9(bi9 bi9Var) {
        this.a = bi9Var;
    }

    @Override
    public final void onSensorChanged(SensorEvent sensorEvent) {
        float[] fArr = sensorEvent.values;
        float f = fArr[0];
        bi9 bi9Var = this.a;
        bi9Var.L6 = f;
        float f2 = fArr[1];
        bi9Var.M6 = f2;
        float f3 = fArr[2];
        if (!bi9Var.P6) {
            bi9Var.N6 = f;
            bi9Var.O6 = f2;
            bi9Var.P6 = true;
        }
    }

    @Override
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
