package defpackage;

import android.content.Context;
import android.os.CancellationSignal;
import java.util.ArrayList;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public abstract class y38 {
    public static void a(Context context, int i, lhc lhcVar) {
        if (!r11.i) {
            return;
        }
        context.getClass();
        m33 m33Var = new m33(context, (byte) 0);
        hd hdVar = new hd(3, null, context);
        hdVar.q(500L);
        ConnectionsManager.getInstance(i).sendRequestTyped(new TL_account.initPasskeyRegistration(), new hc((byte) 0), new e75(hdVar, lhcVar, m33Var, context, i));
    }

    public static void b(boolean[] zArr, qk6 qk6Var, boolean z, m33 m33Var, Context context, int i, Runnable[] runnableArr, TL_account.passkeyLoginOptions passkeyloginoptions, TLRPC.TL_error tL_error) {
        if (zArr[0]) {
            return;
        }
        if (tL_error != null) {
            qk6Var.a(0L, null, tL_error.text);
            return;
        }
        try {
            ux4 ux4Var = new ux4(new JSONObject(passkeyloginoptions.options.data).getJSONObject("publicKey").toString());
            ArrayList arrayList = new ArrayList();
            arrayList.add(ux4Var);
            px4 px4Var = new px4(vm2.k(arrayList), !z);
            try {
                CancellationSignal cancellationSignal = new CancellationSignal();
                m33Var.d(context, px4Var, cancellationSignal, context.getMainExecutor(), new w38(qk6Var, context, i));
                runnableArr[0] = new px3(cancellationSignal, (byte) 29);
            } catch (Exception e) {
                qk6Var.a(0L, null, e.getMessage());
            }
        } catch (Exception e2) {
            ae4.g(e2, true);
            qk6Var.a(0L, null, e2.getMessage());
        }
    }
}
