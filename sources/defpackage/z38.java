package defpackage;

import android.content.Context;
import android.os.CancellationSignal;
import java.util.ArrayList;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public abstract class z38 {
    public static void a(Context context, int i, ohc ohcVar) {
        if (!r11.i) {
            return;
        }
        context.getClass();
        m33 m33Var = new m33(context, (byte) 0);
        hd hdVar = new hd(3, null, context);
        hdVar.q(500L);
        ConnectionsManager.getInstance(i).sendRequestTyped(new TL_account.initPasskeyRegistration(), new hc((byte) 0), new d75(hdVar, ohcVar, m33Var, context, i));
    }

    public static void b(boolean[] zArr, pk6 pk6Var, boolean z, m33 m33Var, Context context, int i, Runnable[] runnableArr, TL_account.passkeyLoginOptions passkeyloginoptions, TLRPC.TL_error tL_error) {
        if (zArr[0]) {
            return;
        }
        if (tL_error != null) {
            pk6Var.a(0L, null, tL_error.text);
            return;
        }
        try {
            tx4 tx4Var = new tx4(new JSONObject(passkeyloginoptions.options.data).getJSONObject("publicKey").toString());
            ArrayList arrayList = new ArrayList();
            arrayList.add(tx4Var);
            ox4 ox4Var = new ox4(vm2.k(arrayList), !z);
            try {
                CancellationSignal cancellationSignal = new CancellationSignal();
                m33Var.d(context, ox4Var, cancellationSignal, context.getMainExecutor(), new x38(pk6Var, context, i));
                runnableArr[0] = new lj4(cancellationSignal, (byte) 1);
            } catch (Exception e) {
                pk6Var.a(0L, null, e.getMessage());
            }
        } catch (Exception e2) {
            zd4.g(e2, true);
            pk6Var.a(0L, null, e2.getMessage());
        }
    }
}
