package defpackage;

import android.content.Context;
import android.os.CancellationSignal;
import java.util.ArrayList;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_initPasskeyRegistration;
public abstract class x98 {
    public static void a(Context context, int i, vpc vpcVar) {
        if (!l21.i) {
            return;
        }
        context.getClass();
        x43 x43Var = new x43(context, (byte) 0);
        de deVar = new de(3, null, context);
        deVar.r(500L);
        ConnectionsManager.getInstance(i).sendRequestTyped(new TLMethod_account_initPasskeyRegistration(), new tc((byte) 0), new ua5(deVar, vpcVar, x43Var, context, i));
    }

    public static void b(boolean[] zArr, to6 to6Var, boolean z, x43 x43Var, Context context, int i, Runnable[] runnableArr, TL_account.passkeyLoginOptions passkeyloginoptions, TLRPC.TL_error tL_error) {
        if (zArr[0]) {
            return;
        }
        if (tL_error != null) {
            to6Var.a(0L, null, tL_error.text);
            return;
        }
        try {
            c05 c05Var = new c05(new JSONObject(passkeyloginoptions.options.data).getJSONObject("publicKey").toString());
            ArrayList arrayList = new ArrayList();
            arrayList.add(c05Var);
            xz4 xz4Var = new xz4(co2.k(arrayList), !z);
            try {
                CancellationSignal cancellationSignal = new CancellationSignal();
                x43Var.e(context, xz4Var, cancellationSignal, context.getMainExecutor(), new v98(to6Var, context, i));
                runnableArr[0] = new nz3(cancellationSignal, (byte) 29);
            } catch (Exception e) {
                to6Var.a(0L, null, e.getMessage());
            }
        } catch (Exception e2) {
            zf4.g(e2, true);
            to6Var.a(0L, null, e2.getMessage());
        }
    }
}
