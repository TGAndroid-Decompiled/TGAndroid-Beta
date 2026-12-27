package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class xg8 implements RequestDelegate {
    public final us4 a;
    public final String b;
    public final ytc c;
    public final e8c d;
    public final e8c e;
    public final ArrayList f;
    public final mga g;
    public final mga h;
    public final mga i;
    public final ArrayList j;
    public final String k;
    public final String l;
    public final Runnable m;
    public final yg8 n;
    public final TLRPC.TL_inputSecureValue o;
    public final yg8 p;

    public xg8(yg8 yg8Var, us4 us4Var, String str, ytc ytcVar, e8c e8cVar, e8c e8cVar2, ArrayList arrayList, mga mgaVar, mga mgaVar2, mga mgaVar3, ArrayList arrayList2, String str2, String str3, Runnable runnable, yg8 yg8Var2, TLRPC.TL_inputSecureValue tL_inputSecureValue) {
        this.p = yg8Var;
        this.a = us4Var;
        this.b = str;
        this.c = ytcVar;
        this.d = e8cVar;
        this.e = e8cVar2;
        this.f = arrayList;
        this.g = mgaVar;
        this.h = mgaVar2;
        this.i = mgaVar3;
        this.j = arrayList2;
        this.k = str2;
        this.l = str3;
        this.m = runnable;
        this.n = yg8Var2;
        this.o = tL_inputSecureValue;
    }

    public final void a(final TLRPC.TL_error tL_error, final TLRPC.TL_secureValue tL_secureValue, final TLRPC.TL_secureValue tL_secureValue2) {
        yg8 yg8Var = this.p;
        final boolean z = yg8Var.b;
        final int i = yg8Var.c;
        final us4 us4Var = this.a;
        final String str = this.b;
        final ytc ytcVar = this.c;
        final e8c e8cVar = this.d;
        final e8c e8cVar2 = this.e;
        final ArrayList arrayList = this.f;
        final mga mgaVar = this.g;
        final mga mgaVar2 = this.h;
        final mga mgaVar3 = this.i;
        final ArrayList arrayList2 = this.j;
        final String str2 = this.k;
        final String str3 = this.l;
        final Runnable runnable = this.m;
        an.h3(new Runnable() {
            @Override
            public final void run() {
                e8c e8cVar3;
                int i2;
                rh8 rh8Var = xg8.this.p.d;
                TLRPC.TL_error tL_error2 = tL_error;
                String str4 = str;
                if (tL_error2 != null) {
                    us4 us4Var2 = us4Var;
                    if (us4Var2 != null) {
                        us4Var2.X(tL_error2.text, str4);
                    }
                    i2 = ((e) rh8Var).currentAccount;
                    dl.c0(i2, tL_error2, rh8Var, ytcVar, str4);
                    return;
                }
                boolean z2 = z;
                e8c e8cVar4 = e8cVar;
                e8c e8cVar5 = e8cVar2;
                if (z2) {
                    if (e8cVar4 != null) {
                        rh8Var.S1(e8cVar4);
                    } else {
                        rh8Var.S1(e8cVar5);
                    }
                } else {
                    rh8Var.S1(e8cVar5);
                    rh8Var.S1(e8cVar4);
                }
                TLRPC.TL_secureValue tL_secureValue3 = tL_secureValue;
                if (tL_secureValue3 != null) {
                    rh8Var.H.values.add(tL_secureValue3);
                }
                TLRPC.TL_secureValue tL_secureValue4 = tL_secureValue2;
                if (tL_secureValue4 != null) {
                    rh8Var.H.values.add(tL_secureValue4);
                }
                ArrayList arrayList3 = arrayList;
                if (arrayList3 != null && !arrayList3.isEmpty()) {
                    int size = arrayList3.size();
                    int i3 = 0;
                    while (i3 < size) {
                        mga mgaVar4 = (mga) arrayList3.get(i3);
                        if (mgaVar4.d != null) {
                            int size2 = tL_secureValue3.files.size();
                            int i4 = 0;
                            while (i4 < size2) {
                                TLRPC.SecureFile secureFile = tL_secureValue3.files.get(i4);
                                if (secureFile instanceof TLRPC.TL_secureFile) {
                                    TLRPC.TL_secureFile tL_secureFile = (TLRPC.TL_secureFile) secureFile;
                                    e8cVar3 = e8cVar5;
                                    if (Utilities.d(mgaVar4.e, tL_secureFile.secret, 0)) {
                                        yg8.b(mgaVar4, tL_secureFile);
                                        break;
                                    }
                                } else {
                                    e8cVar3 = e8cVar5;
                                }
                                i4++;
                                e8cVar5 = e8cVar3;
                            }
                        }
                        e8cVar3 = e8cVar5;
                        i3++;
                        e8cVar5 = e8cVar3;
                    }
                }
                e8c e8cVar6 = e8cVar5;
                mga mgaVar5 = mgaVar;
                if (mgaVar5 != null && mgaVar5.d != null) {
                    TLRPC.SecureFile secureFile2 = tL_secureValue3.selfie;
                    if (secureFile2 instanceof TLRPC.TL_secureFile) {
                        TLRPC.TL_secureFile tL_secureFile2 = (TLRPC.TL_secureFile) secureFile2;
                        if (Utilities.d(mgaVar5.e, tL_secureFile2.secret, 0)) {
                            yg8.b(mgaVar5, tL_secureFile2);
                        }
                    }
                }
                mga mgaVar6 = mgaVar2;
                if (mgaVar6 != null && mgaVar6.d != null) {
                    TLRPC.SecureFile secureFile3 = tL_secureValue3.front_side;
                    if (secureFile3 instanceof TLRPC.TL_secureFile) {
                        TLRPC.TL_secureFile tL_secureFile3 = (TLRPC.TL_secureFile) secureFile3;
                        if (Utilities.d(mgaVar6.e, tL_secureFile3.secret, 0)) {
                            yg8.b(mgaVar6, tL_secureFile3);
                        }
                    }
                }
                mga mgaVar7 = mgaVar3;
                if (mgaVar7 != null && mgaVar7.d != null) {
                    TLRPC.SecureFile secureFile4 = tL_secureValue3.reverse_side;
                    if (secureFile4 instanceof TLRPC.TL_secureFile) {
                        TLRPC.TL_secureFile tL_secureFile4 = (TLRPC.TL_secureFile) secureFile4;
                        if (Utilities.d(mgaVar7.e, tL_secureFile4.secret, 0)) {
                            yg8.b(mgaVar7, tL_secureFile4);
                        }
                    }
                }
                ArrayList arrayList4 = arrayList2;
                if (arrayList4 != null && !arrayList4.isEmpty()) {
                    int size3 = arrayList4.size();
                    for (int i5 = 0; i5 < size3; i5++) {
                        mga mgaVar8 = (mga) arrayList4.get(i5);
                        if (mgaVar8.d != null) {
                            int size4 = tL_secureValue3.translation.size();
                            int i6 = 0;
                            while (true) {
                                if (i6 < size4) {
                                    TLRPC.SecureFile secureFile5 = tL_secureValue3.translation.get(i6);
                                    if (secureFile5 instanceof TLRPC.TL_secureFile) {
                                        TLRPC.TL_secureFile tL_secureFile5 = (TLRPC.TL_secureFile) secureFile5;
                                        if (Utilities.d(mgaVar8.e, tL_secureFile5.secret, 0)) {
                                            yg8.b(mgaVar8, tL_secureFile5);
                                            break;
                                        }
                                    }
                                    i6++;
                                }
                            }
                        }
                    }
                }
                rh8Var.W1(e8cVar6, str4, str2, e8cVar4, str3, z2, i);
                runnable.run();
            }
        });
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        xg8 xg8Var;
        int i;
        int i2;
        rh8 rh8Var = this.p.d;
        if (tL_error != null) {
            boolean equals = tL_error.text.equals("EMAIL_VERIFICATION_NEEDED");
            String str = this.b;
            if (equals) {
                ?? tLMethod = new TLMethod();
                tLMethod.purpose = new t2c((byte) 1);
                tLMethod.email = str;
                i2 = ((e) rh8Var).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new dq0(this, this.b, this.e, this.n, this.a, (byte) 12));
                return;
            }
            xg8Var = this;
            if (tL_error.text.equals("PHONE_VERIFICATION_NEEDED")) {
                an.h3(new m98(xg8Var.a, tL_error, str, (byte) 3));
                return;
            }
        } else {
            xg8Var = this;
            TLRPC.TL_inputSecureValue tL_inputSecureValue = xg8Var.o;
            if (tL_inputSecureValue != null) {
                ?? tLMethod2 = new TLMethod();
                tLMethod2.value = tL_inputSecureValue;
                tLMethod2.secure_secret_id = rh8Var.f1;
                i = ((e) rh8Var).currentAccount;
                ConnectionsManager.getInstance(i).sendRequest(tLMethod2, new pk7(xg8Var, (TLRPC.TL_secureValue) tLObject, (byte) 5));
                return;
            }
        }
        xg8Var.a(tL_error, (TLRPC.TL_secureValue) tLObject, null);
    }
}
