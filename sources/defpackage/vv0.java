package defpackage;

import android.content.DialogInterface;
import java.util.Arrays;
import org.telegram.tgnet.tl.TL_wallet;
public final class vv0 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final boolean[] b;
    public final Object c;
    public final Object d;
    public final Object e;

    public vv0(zw0 zw0Var, boolean[] zArr, ww0 ww0Var, String str) {
        this.a = (byte) 0;
        this.c = zw0Var;
        this.b = zArr;
        this.d = ww0Var;
        this.e = str;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        boolean[] zArr = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                zw0 zw0Var = (zw0) obj3;
                ww0 ww0Var = (ww0) obj2;
                String str = (String) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    zw0Var.u(ww0Var, "requested_chat_failed", zw0.x(str, "req_id"));
                    return;
                }
                return;
            case 1:
                TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = (TL_wallet.inputTonConnectOauthSession[]) obj3;
                vy0[] vy0VarArr = (vy0[]) obj2;
                vy0[] vy0VarArr2 = (vy0[]) obj;
                zArr[0] = true;
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession = inputtonconnectoauthsessionArr[0];
                if (inputtonconnectoauthsession != null) {
                    Arrays.fill(inputtonconnectoauthsession.challenge_answer, (byte) 0);
                    inputtonconnectoauthsessionArr[0] = null;
                }
                vy0 vy0Var = vy0VarArr[0];
                if (vy0Var != null) {
                    vy0Var.dismiss();
                    vy0VarArr[0] = null;
                }
                dz7.a = null;
                vy0 vy0Var2 = vy0VarArr2[0];
                if (vy0Var2 != null) {
                    vy0Var2.dismiss();
                    vy0VarArr2[0] = null;
                    return;
                }
                return;
            case 2:
                cnc cncVar = (cnc) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                vmc vmcVar = (vmc) obj;
                if (cncVar != null && !zArr[0]) {
                    cncVar.a(Boolean.FALSE);
                    if (!zArr2[0]) {
                        vmcVar.a("cancelled", 0L);
                        zArr2[0] = true;
                        return;
                    }
                    return;
                }
                return;
            default:
                cnc cncVar2 = (cnc) obj3;
                boolean[] zArr3 = (boolean[]) obj2;
                cnc cncVar3 = (cnc) obj;
                if (cncVar2 != null && !zArr[0]) {
                    cncVar2.a(Boolean.FALSE);
                    if (!zArr3[0] && cncVar3 != null) {
                        cncVar3.a("cancelled");
                        zArr3[0] = true;
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public vv0(g7b g7bVar, cnc cncVar, boolean[] zArr, boolean[] zArr2, Object obj, byte b) {
        this.a = b;
        this.c = cncVar;
        this.b = zArr;
        this.d = zArr2;
        this.e = obj;
    }

    public vv0(boolean[] zArr, TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr, vy0[] vy0VarArr, vy0[] vy0VarArr2) {
        this.a = (byte) 1;
        this.b = zArr;
        this.c = inputtonconnectoauthsessionArr;
        this.d = vy0VarArr;
        this.e = vy0VarArr2;
    }
}
