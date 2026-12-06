package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import org.json.JSONObject;
public final class ws0 implements SensorEventListener {
    public final byte a;
    public long b;
    public float[] c;
    public final at0 d;

    public ws0(at0 at0Var, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.d = at0Var;
                this.c = new float[3];
                return;
            default:
                this.d = at0Var;
                return;
        }
    }

    public final void c() {
        byte b = this.a;
        at0 at0Var = this.d;
        switch (b) {
            case 0:
                if (at0Var.k != null && this.c != null) {
                    this.b = System.currentTimeMillis();
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("x", -this.c[0]);
                        jSONObject.put("y", -this.c[1]);
                        jSONObject.put("z", -this.c[2]);
                        qw0 qw0Var = at0Var.k;
                        qw0Var.c("window.Telegram.WebView.receiveEvent('accelerometer_changed', " + jSONObject + ");");
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            default:
                float[] fArr = this.c;
                if (at0Var.k != null) {
                    this.b = System.currentTimeMillis();
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("x", fArr[0]);
                        jSONObject2.put("y", fArr[1]);
                        jSONObject2.put("z", fArr[2]);
                        qw0 qw0Var2 = at0Var.k;
                        qw0Var2.c("window.Telegram.WebView.receiveEvent('gyroscope_changed', " + jSONObject2 + ");");
                    } catch (Exception unused2) {
                    }
                    fArr[0] = 0.0f;
                    fArr[1] = 0.0f;
                    fArr[2] = 0.0f;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAccuracyChanged(Sensor sensor, int i) {
        byte b = this.a;
    }

    @Override
    public final void onSensorChanged(SensorEvent sensorEvent) {
        byte b = this.a;
        at0 at0Var = this.d;
        switch (b) {
            case 0:
                k00 k00Var = at0Var.m;
                if (k00Var != null) {
                    ul.r(k00Var);
                    at0Var.m = null;
                }
                if (!at0Var.l && at0Var.k != null) {
                    long currentTimeMillis = System.currentTimeMillis() - this.b;
                    this.c = sensorEvent.values;
                    long j = at0Var.c;
                    if (currentTimeMillis < j) {
                        k00 k00Var2 = new k00(this, (byte) 27);
                        at0Var.m = k00Var2;
                        ul.f3(k00Var2, j - currentTimeMillis);
                        return;
                    }
                    c();
                    return;
                }
                return;
            default:
                k00 k00Var3 = at0Var.o;
                if (k00Var3 != null) {
                    ul.r(k00Var3);
                    at0Var.o = null;
                }
                if (!at0Var.l && at0Var.k != null) {
                    float[] fArr = this.c;
                    float f = fArr[0];
                    float[] fArr2 = sensorEvent.values;
                    fArr[0] = f + fArr2[0];
                    fArr[1] = fArr[1] + fArr2[1];
                    fArr[2] = fArr[2] + fArr2[2];
                    long currentTimeMillis2 = System.currentTimeMillis() - this.b;
                    long j2 = at0Var.e;
                    if (currentTimeMillis2 < j2) {
                        k00 k00Var4 = new k00(this, (byte) 28);
                        at0Var.o = k00Var4;
                        ul.f3(k00Var4, j2 - currentTimeMillis2);
                        return;
                    }
                    c();
                    return;
                }
                return;
        }
    }

    private final void a(Sensor sensor, int i) {
    }

    private final void b(Sensor sensor, int i) {
    }
}
