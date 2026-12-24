package defpackage;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URLConnection;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONObject;
public final class yk9 extends lsb implements ow4 {
    public byte a;
    public final zk9 b;
    public final Map c;
    public final rj1 d;
    public final la3 e;

    public yk9(zk9 zk9Var, Map map, rj1 rj1Var, la3 la3Var, nz2 nz2Var) {
        super(2, nz2Var);
        this.b = zk9Var;
        this.c = map;
        this.d = rj1Var;
        this.e = la3Var;
    }

    @Override
    public final nz2 create(Object obj, nz2 nz2Var) {
        return new yk9(this.b, this.c, this.d, this.e, nz2Var);
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((yk9) create((i03) obj, (nz2) obj2)).invokeSuspend(emc.a);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        emc emcVar = emc.a;
        la3 la3Var = this.e;
        j03 j03Var = j03.a;
        try {
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = e.toString();
            }
            this.a = (byte) 3;
            la3Var.invoke(message, this);
            if (emcVar == j03Var) {
            }
        }
        if (b != 0) {
            if (b != 1 && b != 2) {
                if (b == 3) {
                    icf.b(obj);
                } else {
                    cub.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
            } else {
                icf.b(obj);
            }
        } else {
            icf.b(obj);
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
                rj1 rj1Var = this.d;
                this.a = (byte) 1;
                if (rj1Var.invoke(jSONObject, this) == j03Var) {
                    return j03Var;
                }
            } else {
                this.a = (byte) 2;
                la3Var.invoke("Bad response code: " + responseCode, this);
                if (emcVar == j03Var) {
                    return j03Var;
                }
            }
        }
        return emcVar;
    }
}
