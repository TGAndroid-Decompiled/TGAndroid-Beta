package defpackage;

import android.content.Context;
import android.os.CancellationSignal;
import java.util.ArrayList;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public abstract class y18 {
    public static void a(Context context, int i, kfc kfcVar) {
        if (!f21.i) {
            return;
        }
        context.getClass();
        vk0 vk0Var = new vk0(context, (byte) 1);
        ie ieVar = new ie(3, null, context);
        ieVar.q(500L);
        ConnectionsManager.getInstance(i).sendRequestTyped(new TL_account.initPasskeyRegistration(), new lc((byte) 0), new y55(ieVar, kfcVar, vk0Var, context, i));
    }

    public static void b(boolean[] zArr, kj6 kj6Var, boolean z, vk0 vk0Var, Context context, int i, Runnable[] runnableArr, TL_account.passkeyLoginOptions passkeyloginoptions, TLRPC.TL_error tL_error) {
        if (zArr[0]) {
            return;
        }
        if (tL_error != null) {
            kj6Var.a(0L, null, tL_error.text);
            return;
        }
        try {
            xw4 xw4Var = new xw4(new JSONObject(passkeyloginoptions.options.data).getJSONObject("publicKey").toString());
            ArrayList arrayList = new ArrayList();
            arrayList.add(xw4Var);
            sw4 sw4Var = new sw4(zm2.k(arrayList), !z);
            try {
                CancellationSignal cancellationSignal = new CancellationSignal();
                vk0Var.d(context, sw4Var, cancellationSignal, context.getMainExecutor(), new w18(kj6Var, context, i));
                runnableArr[0] = new qi4(cancellationSignal, (byte) 1);
            } catch (Exception e) {
                kj6Var.a(0L, null, e.getMessage());
            }
        } catch (Exception e2) {
            fd4.g(e2, true);
            kj6Var.a(0L, null, e2.getMessage());
        }
    }
}
