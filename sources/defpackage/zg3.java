package defpackage;

import android.util.Base64OutputStream;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;
public final class zg3 implements Callable {
    public final byte a;
    public final ah3 b;

    public zg3(ah3 ah3Var, byte b) {
        this.a = b;
        this.b = ah3Var;
    }

    private final Object a() {
        String byteArrayOutputStream;
        ah3 ah3Var = this.b;
        synchronized (ah3Var) {
            bs5 bs5Var = (bs5) ah3Var.a.get();
            ArrayList b = bs5Var.b();
            bs5Var.a();
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < b.size(); i++) {
                qc0 qc0Var = (qc0) b.get(i);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("agent", qc0Var.a);
                jSONObject.put("dates", new JSONArray((Collection) qc0Var.b));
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
                ah3 ah3Var = this.b;
                synchronized (ah3Var) {
                    ((bs5) ah3Var.a.get()).i(System.currentTimeMillis(), ((jj3) ah3Var.c.get()).a());
                }
                return null;
        }
    }
}
