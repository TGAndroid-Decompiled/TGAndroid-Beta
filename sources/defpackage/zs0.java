package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import org.json.JSONObject;
public final class zs0 implements SensorEventListener {
    public long a;
    public float[] b;
    public float[] c;
    public final bt0 d;

    public zs0(bt0 bt0Var) {
        this.d = bt0Var;
    }

    public final void a() {
        if (this.b != null && this.c != null) {
            bt0 bt0Var = this.d;
            if (bt0Var.k != null) {
                this.a = System.currentTimeMillis();
                float[] fArr = new float[9];
                if (SensorManager.getRotationMatrix(fArr, new float[9], this.b, this.c)) {
                    float[] fArr2 = new float[3];
                    SensorManager.getOrientation(fArr, fArr2);
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("absolute", true);
                        jSONObject.put("alpha", -fArr2[0]);
                        jSONObject.put("beta", -fArr2[1]);
                        jSONObject.put("gamma", fArr2[2]);
                        qw0 qw0Var = bt0Var.k;
                        qw0Var.c("window.Telegram.WebView.receiveEvent('device_orientation_changed', " + jSONObject + ");");
                    } catch (Exception unused) {
                    }
                }
            }
        }
    }

    @Override
    public final void onSensorChanged(SensorEvent sensorEvent) {
        bt0 bt0Var = this.d;
        ys0 ys0Var = bt0Var.q;
        if (ys0Var != null) {
            bm.r(ys0Var);
            bt0Var.q = null;
        }
        if (!bt0Var.l && bt0Var.k != null) {
            long currentTimeMillis = System.currentTimeMillis() - this.a;
            if (sensorEvent.sensor.getType() == 1) {
                this.b = sensorEvent.values;
            }
            if (sensorEvent.sensor.getType() == 2) {
                this.c = sensorEvent.values;
            }
            long j = bt0Var.h;
            if (currentTimeMillis < j) {
                ys0 ys0Var2 = new ys0(this, (byte) 0);
                bt0Var.q = ys0Var2;
                bm.h3(ys0Var2, j - currentTimeMillis);
                return;
            }
            a();
        }
    }

    @Override
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
