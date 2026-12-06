package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import org.json.JSONObject;
public final class xs0 implements SensorEventListener {
    public long a;
    public float[] b;
    public float[] c;
    public final at0 d;

    public xs0(at0 at0Var) {
        this.d = at0Var;
    }

    public final void a() {
        if (this.b != null && this.c != null) {
            at0 at0Var = this.d;
            if (at0Var.k != null) {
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
                        qw0 qw0Var = at0Var.k;
                        qw0Var.c("window.Telegram.WebView.receiveEvent('device_orientation_changed', " + jSONObject + ");");
                    } catch (Exception unused) {
                    }
                }
            }
        }
    }

    @Override
    public final void onSensorChanged(SensorEvent sensorEvent) {
        at0 at0Var = this.d;
        k00 k00Var = at0Var.q;
        if (k00Var != null) {
            ul.r(k00Var);
            at0Var.q = null;
        }
        if (!at0Var.l && at0Var.k != null) {
            long currentTimeMillis = System.currentTimeMillis() - this.a;
            if (sensorEvent.sensor.getType() == 1) {
                this.b = sensorEvent.values;
            }
            if (sensorEvent.sensor.getType() == 2) {
                this.c = sensorEvent.values;
            }
            long j = at0Var.h;
            if (currentTimeMillis < j) {
                k00 k00Var2 = new k00(this, (byte) 29);
                at0Var.q = k00Var2;
                ul.f3(k00Var2, j - currentTimeMillis);
                return;
            }
            a();
        }
    }

    @Override
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
