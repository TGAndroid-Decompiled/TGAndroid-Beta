package defpackage;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URLConnection;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONObject;
public final class yj9 extends lqb implements lx4 {
    public byte a;
    public final zj9 b;
    public final Map c;
    public final xj1 d;
    public final w93 e;

    public yj9(zj9 zj9Var, Map map, xj1 xj1Var, w93 w93Var, wy2 wy2Var) {
        super(2, wy2Var);
        this.b = zj9Var;
        this.c = map;
        this.d = xj1Var;
        this.e = w93Var;
    }

    @Override
    public final wy2 create(Object obj, wy2 wy2Var) {
        return new yj9(this.b, this.c, this.d, this.e, wy2Var);
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((yj9) create((rz2) obj, (wy2) obj2)).invokeSuspend(a8f.a);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        a8f a8fVar = a8f.a;
        w93 w93Var = this.e;
        sz2 sz2Var = sz2.a;
        try {
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = e.toString();
            }
            this.a = (byte) 3;
            w93Var.invoke(message, this);
            if (a8fVar == sz2Var) {
            }
        }
        if (b != 0) {
            if (b != 1 && b != 2) {
                if (b == 3) {
                    wzh.b(obj);
                } else {
                    rfe.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
            } else {
                wzh.b(obj);
            }
        } else {
            wzh.b(obj);
            URLConnection openConnection = this.b.a().openConnection();
            openConnection.getClass();
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) openConnection;
            httpsURLConnection.setRequestMethod("GET");
            httpsURLConnection.setRequestProperty("Accept", "application/json");
            for (Map.Entry entry : this.c.entrySet()) {
                httpsURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
            }
            int responseCode = httpsURLConnection.getResponseCode();
            if (responseCode == 200) {
                InputStream inputStream = httpsURLConnection.getInputStream();
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                StringBuilder sb = new StringBuilder();
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        break;
                    }
                    sb.append(readLine);
                }
                bufferedReader.close();
                inputStream.close();
                JSONObject jSONObject = new JSONObject(sb.toString());
                xj1 xj1Var = this.d;
                this.a = (byte) 1;
                if (xj1Var.invoke(jSONObject, this) == sz2Var) {
                    return sz2Var;
                }
            } else {
                this.a = (byte) 2;
                w93Var.invoke("Bad response code: " + responseCode, this);
                if (a8fVar == sz2Var) {
                    return sz2Var;
                }
            }
        }
        return a8fVar;
    }
}
