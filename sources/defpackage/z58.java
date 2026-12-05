package defpackage;

import android.content.Context;
import android.os.CancellationSignal;
import java.util.ArrayList;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public abstract class z58 {
    public static void a(Context context, int i, yjc yjcVar) {
        if (!e21.i) {
            return;
        }
        context.getClass();
        g43 g43Var = new g43(context, (byte) 0);
        qd qdVar = new qd(3, null, context);
        qdVar.q(500L);
        ConnectionsManager.getInstance(i).sendRequestTyped(new TL_account.initPasskeyRegistration(), new qc((byte) 0), new h85(qdVar, yjcVar, g43Var, context, i));
    }

    public static void b(boolean[] zArr, vl6 vl6Var, boolean z, g43 g43Var, Context context, int i, Runnable[] runnableArr, TL_account.passkeyLoginOptions passkeyloginoptions, TLRPC.TL_error tL_error) {
        if (zArr[0]) {
            return;
        }
        if (tL_error != null) {
            vl6Var.a(0L, null, tL_error.text);
            return;
        }
        try {
            xy4 xy4Var = new xy4(new JSONObject(passkeyloginoptions.options.data).getJSONObject("publicKey").toString());
            ArrayList arrayList = new ArrayList();
            arrayList.add(xy4Var);
            sy4 sy4Var = new sy4(jn2.k(arrayList), !z);
            try {
                CancellationSignal cancellationSignal = new CancellationSignal();
                g43Var.d(context, sy4Var, cancellationSignal, context.getMainExecutor(), new x58(vl6Var, context, i));
                runnableArr[0] = new qk4(cancellationSignal, (byte) 1);
            } catch (Exception e) {
                vl6Var.a(0L, null, e.getMessage());
            }
        } catch (Exception e2) {
            ef4.g(e2, true);
            vl6Var.a(0L, null, e2.getMessage());
        }
    }
}
