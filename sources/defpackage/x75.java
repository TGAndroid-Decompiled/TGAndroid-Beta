package defpackage;

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_getPassword;
import org.telegram.tlgen.TLMethod_payments_withdrawStarsRevenueToWallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
public final class x75 implements RequestDelegate {
    public final byte a = 3;
    public final long b;
    public final Object c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;

    public x75(de deVar, k5 k5Var, z26 z26Var, long j, Context context, e eVar, int i, TLRPC.Peer peer) {
        this.e = deVar;
        this.f = k5Var;
        this.g = z26Var;
        this.b = j;
        this.h = context;
        this.c = eVar;
        this.d = i;
        this.i = peer;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.i;
        Object obj2 = this.h;
        Object obj3 = this.g;
        Object obj4 = this.c;
        Object obj5 = this.f;
        Object obj6 = this.e;
        switch (b) {
            case 0:
                final ConnectionsManager connectionsManager = (ConnectionsManager) obj6;
                final TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj5;
                final e eVar = (e) obj4;
                final vt0 vt0Var = (vt0) obj3;
                final h00 h00Var = (h00) obj2;
                final TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP = (TLRPC.TL_inputCheckPasswordSRP) obj;
                final long j = this.b;
                final int i = this.d;
                bm.g3(new Runnable() {
                    @Override
                    public final void run() {
                        TLRPC.TL_error tL_error2 = TLRPC.TL_error.this;
                        ConnectionsManager connectionsManager2 = connectionsManager;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        e eVar2 = eVar;
                        long j2 = j;
                        vt0 vt0Var2 = vt0Var;
                        h00 h00Var2 = h00Var;
                        int i2 = i;
                        if (tL_error2 != null) {
                            if ("SRP_ID_INVALID".equals(tL_error2.text)) {
                                connectionsManager2.sendRequest(new TLMethod_account_getPassword(), new z75(twoStepVerificationActivity2, eVar2, j2, vt0Var2, h00Var2, i2), 8);
                                return;
                            }
                            f85.a[i2] = false;
                            twoStepVerificationActivity2.u0();
                            if (f85.h(tL_error2, twoStepVerificationActivity2)) {
                                return;
                            }
                            if ("PASSWORD_MISSING".equals(tL_error2.text)) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, twoStepVerificationActivity2.getResourceProvider(), twoStepVerificationActivity2.getParentActivity());
                                String M0 = wi6.M0(2131751253, null);
                                de deVar = alertDialog$Builder.a;
                                deVar.S = M0;
                                deVar.U = wi6.M0(2131749192, null);
                                alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                                alertDialog$Builder.j(wi6.M0(2131751247, null), new a85(twoStepVerificationActivity2, (byte) 0));
                                twoStepVerificationActivity2.showDialog(deVar);
                                return;
                            }
                            if (!"PASSWORD_HASH_INVALID".equals(tL_error2.text)) {
                                twoStepVerificationActivity2.finishFragment();
                            }
                            j41.e0(tL_error2);
                            return;
                        }
                        TLMethod_payments_withdrawStarsRevenueToWallet tLMethod_payments_withdrawStarsRevenueToWallet = new TLMethod_payments_withdrawStarsRevenueToWallet();
                        tLMethod_payments_withdrawStarsRevenueToWallet.ton = true;
                        tLMethod_payments_withdrawStarsRevenueToWallet.peer = pk7.u1(i2).l1(znc.h(i2).e());
                        tLMethod_payments_withdrawStarsRevenueToWallet.tmp_password = ((TL_account.tmpPassword) tLObject).tmp_password;
                        connectionsManager2.sendRequest(tLMethod_payments_withdrawStarsRevenueToWallet, new ct0(i2, vt0Var2, tL_inputCheckPasswordSRP, twoStepVerificationActivity2, h00Var2, eVar2, j2));
                    }
                });
                return;
            case 1:
                bm.g3(new it0((de) obj6, tLObject, (k5) obj5, (z26) obj3, this.b, (Context) obj2, (e) obj4, this.d, (TLRPC.Peer) obj));
                return;
            case 2:
                bm.g3(new it0((cqc) obj6, tLObject, this.d, (Context) obj5, (k0c) obj4, (j41) obj3, (Boolean) obj2, this.b, (d38) obj));
                return;
            default:
                Context context = (Context) obj6;
                k0c k0cVar = (k0c) obj5;
                byte[] bArr = (byte[]) obj4;
                Runnable runnable = (Runnable) obj3;
                j41 j41Var = (j41) obj2;
                Runnable runnable2 = (Runnable) obj;
                if (tLObject != null) {
                    if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) {
                        bm.g3(new wj3((TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) tLObject, context, k0cVar, this.b, bArr, runnable, j41Var, runnable2, (byte) 1));
                        return;
                    } else if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported) {
                        bm.h3(new em9(runnable, j41Var, context, k0cVar, (byte) 0), 200L);
                        return;
                    } else if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                        bm.h3(new b29(runnable, j41Var, this.d, (byte) 5), 200L);
                        return;
                    } else {
                        return;
                    }
                } else if (tL_error != null && "AD_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    bm.h3(new em9(runnable, j41Var, context, k0cVar, (byte) 1), 200L);
                    return;
                } else {
                    return;
                }
        }
    }

    public x75(cqc cqcVar, int i, Context context, k0c k0cVar, j41 j41Var, Boolean bool, long j, d38 d38Var) {
        this.e = cqcVar;
        this.d = i;
        this.f = context;
        this.c = k0cVar;
        this.g = j41Var;
        this.h = bool;
        this.b = j;
        this.i = d38Var;
    }

    public x75(Context context, k0c k0cVar, long j, byte[] bArr, Runnable runnable, j41 j41Var, Runnable runnable2, int i) {
        this.e = context;
        this.f = k0cVar;
        this.b = j;
        this.c = bArr;
        this.g = runnable;
        this.h = j41Var;
        this.i = runnable2;
        this.d = i;
    }

    public x75(ConnectionsManager connectionsManager, TwoStepVerificationActivity twoStepVerificationActivity, e eVar, long j, vt0 vt0Var, h00 h00Var, int i, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        this.e = connectionsManager;
        this.f = twoStepVerificationActivity;
        this.c = eVar;
        this.b = j;
        this.g = vt0Var;
        this.h = h00Var;
        this.d = i;
        this.i = tL_inputCheckPasswordSRP;
    }
}
