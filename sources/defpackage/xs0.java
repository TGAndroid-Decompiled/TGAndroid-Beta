package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import org.json.JSONObject;
public final class xs0 implements SensorEventListener {
    public final byte a;
    public long b;
    public float[] c;
    public final bt0 d;

    public xs0(bt0 bt0Var, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.d = bt0Var;
                this.c = new float[3];
                return;
            default:
                this.d = bt0Var;
                return;
        }
    }

    public final void c() {
        byte b = this.a;
        bt0 bt0Var = this.d;
        switch (b) {
            case 0:
                if (bt0Var.k != null && this.c != null) {
                    this.b = System.currentTimeMillis();
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("x", -this.c[0]);
                        jSONObject.put("y", -this.c[1]);
                        jSONObject.put("z", -this.c[2]);
                        qw0 qw0Var = bt0Var.k;
                        qw0Var.c("window.Telegram.WebView.receiveEvent('accelerometer_changed', " + jSONObject + ");");
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            default:
                float[] fArr = this.c;
                if (bt0Var.k != null) {
                    this.b = System.currentTimeMillis();
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("x", fArr[0]);
                        jSONObject2.put("y", fArr[1]);
                        jSONObject2.put("z", fArr[2]);
                        qw0 qw0Var2 = bt0Var.k;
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
        bt0 bt0Var = this.d;
        switch (b) {
            case 0:
                vz vzVar = bt0Var.m;
                if (vzVar != null) {
                    bm.r(vzVar);
                    bt0Var.m = null;
                }
                if (!bt0Var.l && bt0Var.k != null) {
                    long currentTimeMillis = System.currentTimeMillis() - this.b;
                    this.c = sensorEvent.values;
                    long j = bt0Var.c;
                    if (currentTimeMillis < j) {
                        vz vzVar2 = new vz(this, (byte) 28);
                        bt0Var.m = vzVar2;
                        bm.h3(vzVar2, j - currentTimeMillis);
                        return;
                    }
                    c();
                    return;
                }
                return;
            default:
                vz vzVar3 = bt0Var.o;
                if (vzVar3 != null) {
                    bm.r(vzVar3);
                    bt0Var.o = null;
                }
                if (!bt0Var.l && bt0Var.k != null) {
                    float[] fArr = this.c;
                    float f = fArr[0];
                    float[] fArr2 = sensorEvent.values;
                    fArr[0] = f + fArr2[0];
                    fArr[1] = fArr[1] + fArr2[1];
                    fArr[2] = fArr[2] + fArr2[2];
                    long currentTimeMillis2 = System.currentTimeMillis() - this.b;
                    long j2 = bt0Var.e;
                    if (currentTimeMillis2 < j2) {
                        vz vzVar4 = new vz(this, (byte) 29);
                        bt0Var.o = vzVar4;
                        bm.h3(vzVar4, j2 - currentTimeMillis2);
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
