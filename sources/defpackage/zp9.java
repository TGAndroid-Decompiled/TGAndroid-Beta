package defpackage;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URLConnection;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONObject;
public final class zp9 extends gyb implements l05 {
    public byte a;
    public final aq9 b;
    public final Map c;
    public final ok1 d;
    public final wb3 e;

    public zp9(aq9 aq9Var, Map map, ok1 ok1Var, wb3 wb3Var, v03 v03Var) {
        super(2, v03Var);
        this.b = aq9Var;
        this.c = map;
        this.d = ok1Var;
        this.e = wb3Var;
    }

    @Override
    public final v03 create(Object obj, v03 v03Var) {
        return new zp9(this.b, this.c, this.d, this.e, v03Var);
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((zp9) create((q13) obj, (v03) obj2)).invokeSuspend(fsc.a);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        fsc fscVar = fsc.a;
        wb3 wb3Var = this.e;
        r13 r13Var = r13.a;
        try {
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = e.toString();
            }
            this.a = (byte) 3;
            wb3Var.invoke(message, this);
            if (fscVar == r13Var) {
            }
        }
        if (b != 0) {
            if (b != 1 && b != 2) {
                if (b == 3) {
                    wjf.b(obj);
                } else {
                    wzb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
            } else {
                wjf.b(obj);
            }
        } else {
            wjf.b(obj);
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
                ok1 ok1Var = this.d;
                this.a = (byte) 1;
                if (ok1Var.invoke(jSONObject, this) == r13Var) {
                    return r13Var;
                }
            } else {
                this.a = (byte) 2;
                wb3Var.invoke("Bad response code: " + responseCode, this);
                if (fscVar == r13Var) {
                    return r13Var;
                }
            }
        }
        return fscVar;
    }
}
