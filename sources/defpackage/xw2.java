package defpackage;

import android.app.Activity;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class xw2 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public xw2(xl3 xl3Var, boolean z, boolean z2, boolean z3, Activity activity) {
        this.a = (byte) 1;
        this.e = xl3Var;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.f = activity;
    }

    @Override
    public final void run() {
        f65 f65Var;
        String p;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                nx2 nx2Var = (nx2) obj2;
                HashMap hashMap = (HashMap) obj;
                if (j21.a) {
                    if4.b("sync contacts by alert");
                }
                nx2Var.F(hashMap, true, this.b, this.c, false, false, this.d);
                return;
            case 1:
                xl3 xl3Var = (xl3) obj2;
                Activity activity = (Activity) obj;
                if (xl3Var.getParentActivity() != null) {
                    xl3Var.v2 = false;
                    boolean z2 = this.c;
                    boolean z3 = this.d;
                    if (z || z2 || z3) {
                        xl3Var.B0 = true;
                        if (z && hv7.z0(activity)) {
                            h4f.e(new String[]{"android.permission.POST_NOTIFICATIONS"}, new f82(new yy1(xl3Var, activity, (byte) 13), (byte) 3));
                            return;
                        } else if (z2 && xl3Var.W1 && xl3Var.getUserConfig().V && activity.shouldShowRequestPermissionRationale("android.permission.READ_CONTACTS")) {
                            wd wdVar = xj.v(activity, new ui3(xl3Var, (byte) 0)).a;
                            xl3Var.V1 = wdVar;
                            xl3Var.showDialog(wdVar);
                            return;
                        } else if (z3 && activity.shouldShowRequestPermissionRationale("android.permission.WRITE_EXTERNAL_STORAGE")) {
                            if (activity instanceof xh0) {
                                wd x = ((xh0) activity).x(2131624122, fg6.M0(2131746974, null));
                                xl3Var.V1 = x;
                                xl3Var.showDialog(x);
                                return;
                            }
                            return;
                        } else {
                            xl3Var.B2(true);
                            return;
                        }
                    }
                    return;
                }
                return;
            default:
                c cVar = (c) obj2;
                fkc fkcVar = (fkc) obj;
                c.S("getSecretPhrase: ready!");
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) cVar.e;
                if (cVar.c.f(tL_walletState.public_key)) {
                    c.S("getSecretPhrase: device has secured phrase, requesting");
                    s75 s75Var = cVar.c;
                    byte[] bArr = tL_walletState.public_key;
                    t62 t62Var = new t62(cVar, fkcVar, z, (byte) 2);
                    if (bArr == null) {
                        p = "";
                    } else {
                        s75Var.getClass();
                        p = s75.p(bArr);
                    }
                    s75.i.execute(new mg2(s75Var, s75Var.l(), p, true, (mkc) t62Var));
                    return;
                } else if (!tL_walletState.backup_enabled) {
                    c.m("getSecretPhrase: no server backup!");
                    fkcVar.a(null, "NO_LOCAL_BACKUP");
                    return;
                } else {
                    c.S("getSecretPhrase: exportSecretPhrase through password request");
                    int i = cVar.a;
                    ub ubVar = new ub((byte) 5);
                    tp0 tp0Var = new tp0(cVar, fkcVar, (byte) 2);
                    if (!z) {
                        f65Var = null;
                    } else {
                        f65Var = new f65(cVar, fkcVar);
                    }
                    y78.a(i, ubVar, null, null, null, tp0Var, this.c, this.d, new k54((sk4) null, f65Var));
                    return;
                }
        }
    }

    public xw2(Object obj, Object obj2, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.f = obj2;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }
}
