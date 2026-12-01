package defpackage;

import android.app.Activity;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class zv2 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public zv2(yk3 yk3Var, boolean z, boolean z2, boolean z3, Activity activity) {
        this.a = (byte) 1;
        this.e = yk3Var;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.f = activity;
    }

    @Override
    public final void run() {
        w45 w45Var;
        String p;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                pw2 pw2Var = (pw2) obj2;
                HashMap hashMap = (HashMap) obj;
                if (r11.a) {
                    ae4.b("sync contacts by alert");
                }
                pw2Var.F(hashMap, true, this.b, this.c, false, false, this.d);
                return;
            case 1:
                yk3 yk3Var = (yk3) obj2;
                Activity activity = (Activity) obj;
                if (yk3Var.getParentActivity() != null) {
                    yk3Var.v2 = false;
                    boolean z2 = this.c;
                    boolean z3 = this.d;
                    if (z || z2 || z3) {
                        yk3Var.B0 = true;
                        if (z && xs7.z0(activity)) {
                            j1f.e(new String[]{"android.permission.POST_NOTIFICATIONS"}, new n72(new gy1(yk3Var, activity, (byte) 13), (byte) 3));
                            return;
                        } else if (z2 && yk3Var.W1 && yk3Var.getUserConfig().V && activity.shouldShowRequestPermissionRationale("android.permission.READ_CONTACTS")) {
                            hd hdVar = ij.v(activity, new vh3(yk3Var, (byte) 0)).a;
                            yk3Var.V1 = hdVar;
                            yk3Var.showDialog(hdVar);
                            return;
                        } else if (z3 && activity.shouldShowRequestPermissionRationale("android.permission.WRITE_EXTERNAL_STORAGE")) {
                            if (activity instanceof eh0) {
                                hd x = ((eh0) activity).x(2131624121, ve6.M0(2131747018, null));
                                yk3Var.V1 = x;
                                yk3Var.showDialog(x);
                                return;
                            }
                            return;
                        } else {
                            yk3Var.B2(true);
                            return;
                        }
                    }
                    return;
                }
                return;
            default:
                c cVar = (c) obj2;
                lhc lhcVar = (lhc) obj;
                c.S("getSecretPhrase: ready!");
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) cVar.e;
                if (cVar.c.f(tL_walletState.public_key)) {
                    c.S("getSecretPhrase: device has secured phrase, requesting");
                    j65 j65Var = cVar.c;
                    byte[] bArr = tL_walletState.public_key;
                    b62 b62Var = new b62(cVar, lhcVar, z, (byte) 2);
                    if (bArr == null) {
                        p = "";
                    } else {
                        j65Var.getClass();
                        p = j65.p(bArr);
                    }
                    j65.i.execute(new uf2(j65Var, j65Var.l(), p, true, (shc) b62Var));
                    return;
                } else if (!tL_walletState.backup_enabled) {
                    c.m("getSecretPhrase: no server backup!");
                    lhcVar.a(null, "NO_LOCAL_BACKUP");
                    return;
                } else {
                    c.S("getSecretPhrase: exportSecretPhrase through password request");
                    int i = cVar.a;
                    rb rbVar = new rb((byte) 5);
                    bp0 bp0Var = new bp0(cVar, lhcVar, (byte) 2);
                    if (!z) {
                        w45Var = null;
                    } else {
                        w45Var = new w45(cVar, lhcVar);
                    }
                    q58.a(i, rbVar, null, null, null, bp0Var, this.c, this.d, new l44((ql4) null, w45Var));
                    return;
                }
        }
    }

    public zv2(Object obj, Object obj2, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.f = obj2;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }
}
