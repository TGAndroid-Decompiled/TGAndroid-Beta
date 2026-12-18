package defpackage;

import android.content.Context;
import android.os.CancellationSignal;
import java.util.ArrayList;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public abstract class we8 {
    public static void a(Context context, int i, rvc rvcVar) {
        if (!g31.i) {
            return;
        }
        context.getClass();
        f63 f63Var = new f63(context, (byte) 0);
        ee eeVar = new ee(3, null, context);
        eeVar.r(500L);
        ConnectionsManager.getInstance(i).sendRequestTyped(new TL_account.initPasskeyRegistration(), new tc((byte) 0), new bf5(eeVar, rvcVar, f63Var, context, i));
    }

    public static void b(boolean[] zArr, nt6 nt6Var, boolean z, f63 f63Var, Context context, int i, Runnable[] runnableArr, TL_account.passkeyLoginOptions passkeyloginoptions, TLRPC.TL_error tL_error) {
        if (zArr[0]) {
            return;
        }
        if (tL_error != null) {
            nt6Var.a(0L, null, tL_error.text);
            return;
        }
        try {
            z35 z35Var = new z35(new JSONObject(passkeyloginoptions.options.data).getJSONObject("publicKey").toString());
            ArrayList arrayList = new ArrayList();
            arrayList.add(z35Var);
            u35 u35Var = new u35(hp2.k(arrayList), !z);
            try {
                CancellationSignal cancellationSignal = new CancellationSignal();
                f63Var.e(context, u35Var, cancellationSignal, context.getMainExecutor(), new ue8(nt6Var, context, i));
                runnableArr[0] = new cp4(cancellationSignal, (byte) 1);
            } catch (Exception e) {
                nt6Var.a(0L, null, e.getMessage());
            }
        } catch (Exception e2) {
            pj4.g(e2, true);
            nt6Var.a(0L, null, e2.getMessage());
        }
    }
}
