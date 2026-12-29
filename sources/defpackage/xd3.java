package defpackage;

import android.util.Base64OutputStream;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;
public final class xd3 implements Callable {
    public final byte a;
    public final yd3 b;

    public xd3(yd3 yd3Var, byte b) {
        this.a = b;
        this.b = yd3Var;
    }

    private final Object a() {
        String byteArrayOutputStream;
        yd3 yd3Var = this.b;
        synchronized (yd3Var) {
            jm5 jm5Var = (jm5) yd3Var.a.get();
            ArrayList b = jm5Var.b();
            jm5Var.a();
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < b.size(); i++) {
                yb0 yb0Var = (yb0) b.get(i);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("agent", yb0Var.a);
                jSONObject.put("dates", new JSONArray((Collection) yb0Var.b));
                jSONArray.put(jSONObject);
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("heartbeats", jSONArray);
            jSONObject2.put("version", "2");
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            Base64OutputStream base64OutputStream = new Base64OutputStream(byteArrayOutputStream2, 11);
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(base64OutputStream);
            try {
                gZIPOutputStream.write(jSONObject2.toString().getBytes("UTF-8"));
                gZIPOutputStream.close();
                base64OutputStream.close();
                byteArrayOutputStream = byteArrayOutputStream2.toString("UTF-8");
            } catch (Throwable th) {
                try {
                    gZIPOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        return byteArrayOutputStream;
    }

    @Override
    public final Object call() {
        switch (this.a) {
            case 0:
                return a();
            default:
                yd3 yd3Var = this.b;
                synchronized (yd3Var) {
                    ((jm5) yd3Var.a.get()).i(System.currentTimeMillis(), ((ig3) yd3Var.c.get()).a());
                }
                return null;
        }
    }
}
