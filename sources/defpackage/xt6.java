package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_confirmSimBind;
import org.telegram.ui.ActionBar.e;
public final class xt6 implements RequestDelegate {
    public final byte a = 1;
    public final Serializable b;
    public final boolean c;
    public final Serializable d;
    public final f38 e;
    public final Object f;
    public final Object g;
    public final Object h;

    public xt6(iu6 iu6Var, TL_account.inputSimStatus inputsimstatus, TL_account.inputSimInfo inputsiminfo, String str, boolean z, String str2, TLMethod_account_confirmSimBind tLMethod_account_confirmSimBind) {
        this.e = iu6Var;
        this.f = inputsimstatus;
        this.g = inputsiminfo;
        this.b = str;
        this.c = z;
        this.d = str2;
        this.h = tLMethod_account_confirmSimBind;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        String str;
        int i;
        int i2;
        int i3;
        int i4;
        boolean z;
        boolean[] zArr;
        Object obj;
        switch (this.a) {
            case 0:
                iu6 iu6Var = (iu6) this.e;
                TL_account.inputSimStatus inputsimstatus = (TL_account.inputSimStatus) this.f;
                TL_account.inputSimInfo inputsiminfo = (TL_account.inputSimInfo) this.g;
                String str2 = (String) this.b;
                boolean z2 = this.c;
                String str3 = (String) this.d;
                TLMethod_account_confirmSimBind tLMethod_account_confirmSimBind = (TLMethod_account_confirmSimBind) this.h;
                ev6 ev6Var = iu6Var.y0;
                if (tLObject instanceof TLRPC.Updates) {
                    i3 = ((e) ev6Var).currentAccount;
                    k4b n = k4b.n(i3);
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    if (inputsimstatus != null && (inputsimstatus.flags & 2) != 0) {
                        i4 = inputsimstatus.matched_subscription_id;
                    } else if (inputsiminfo != null && (inputsiminfo.flags & 1) != 0) {
                        i4 = inputsiminfo.subscription_id;
                    } else {
                        i4 = -1;
                    }
                    str = str2;
                    Utilities.d.b(new qxa(n, i4, updates, str2, (byte) 5));
                } else {
                    str = str2;
                    if (tL_error != null) {
                        i = ((e) ev6Var).currentAccount;
                        Utilities.d.b(new sta((byte) 8, k4b.n(i), tL_error, str));
                    }
                }
                if (z2 && tL_error != null && "SIM_BIND_STORE_FAILED".equals(tL_error.text)) {
                    i2 = ((e) ev6Var).currentAccount;
                    k4b.n(i2).u(null);
                    cn.h3(new p75(iu6Var, str3, inputsiminfo, inputsimstatus, str, (byte) 20), 2000L);
                    return;
                }
                cn.g3(new yt6(iu6Var, tL_error, tLMethod_account_confirmSimBind, (byte) 2));
                return;
            case 1:
                cn.g3(new x37((cf7) this.e, (String) this.b, this.c, tLObject, (TLRPC.User) this.f, (String) this.d, (et7) this.g, (String) this.h, (byte) 4));
                return;
            default:
                eqa eqaVar = (eqa) this.e;
                ArrayList arrayList = (ArrayList) this.f;
                TLMethod tLMethod = (TLMethod) this.g;
                ArrayList arrayList2 = (ArrayList) this.b;
                ArrayList arrayList3 = (ArrayList) this.d;
                qpa qpaVar = (qpa) this.h;
                boolean z3 = this.c;
                if (tL_error != null && ql4.r(tL_error.text)) {
                    int c = ql4.c(tL_error.text);
                    if (arrayList != null) {
                        ArrayList arrayList4 = new ArrayList(arrayList);
                        if (c >= 0) {
                            for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                                if (c == i5) {
                                    obj = arrayList4.get(i5);
                                } else {
                                    obj = null;
                                }
                                arrayList4.set(i5, obj);
                            }
                        }
                        eqaVar.getFileRefController().u(new Object[]{tLMethod, arrayList2, arrayList3, arrayList4, qpaVar, Boolean.valueOf(z3)}, arrayList4);
                        return;
                    } else if (qpaVar != null) {
                        if (c >= 0 && (zArr = qpaVar.s) != null && c < zArr.length) {
                            z = zArr[c];
                        } else {
                            z = qpaVar.r;
                        }
                        if (!z) {
                            if (c < 0) {
                                qpaVar.r = true;
                            } else {
                                boolean[] zArr2 = qpaVar.s;
                                if (zArr2 == null) {
                                    zArr2 = new boolean[qpaVar.x.size()];
                                    qpaVar.s = zArr2;
                                }
                                zArr2[c] = true;
                            }
                            cn.g3(new me5(eqaVar, tLMethod, c, qpaVar, arrayList2, z3, (byte) 3));
                            return;
                        }
                    }
                }
                cn.g3(new poa(eqaVar, tL_error, tLObject, z3, arrayList2, arrayList3, tLMethod));
                return;
        }
    }

    public xt6(cf7 cf7Var, String str, boolean z, TLRPC.User user, String str2, et7 et7Var, String str3) {
        this.e = cf7Var;
        this.b = str;
        this.c = z;
        this.f = user;
        this.d = str2;
        this.g = et7Var;
        this.h = str3;
    }

    public xt6(eqa eqaVar, ArrayList arrayList, TLMethod tLMethod, ArrayList arrayList2, ArrayList arrayList3, qpa qpaVar, boolean z) {
        this.e = eqaVar;
        this.f = arrayList;
        this.g = tLMethod;
        this.b = arrayList2;
        this.d = arrayList3;
        this.h = qpaVar;
        this.c = z;
    }
}
