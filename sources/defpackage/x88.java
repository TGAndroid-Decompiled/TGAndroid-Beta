package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public final class x88 implements RequestDelegate {
    public final yt4 a;
    public final String b;
    public final TL_account.saveSecureValue c;
    public final TLRPC.TL_secureRequiredType d;
    public final TLRPC.TL_secureRequiredType e;
    public final ArrayList f;
    public final l7a g;
    public final l7a h;
    public final l7a i;
    public final ArrayList j;
    public final String k;
    public final String l;
    public final Runnable m;
    public final y88 n;
    public final TLRPC.TL_inputSecureValue o;
    public final y88 p;

    public x88(y88 y88Var, yt4 yt4Var, String str, TL_account.saveSecureValue savesecurevalue, TLRPC.TL_secureRequiredType tL_secureRequiredType, TLRPC.TL_secureRequiredType tL_secureRequiredType2, ArrayList arrayList, l7a l7aVar, l7a l7aVar2, l7a l7aVar3, ArrayList arrayList2, String str2, String str3, Runnable runnable, y88 y88Var2, TLRPC.TL_inputSecureValue tL_inputSecureValue) {
        this.p = y88Var;
        this.a = yt4Var;
        this.b = str;
        this.c = savesecurevalue;
        this.d = tL_secureRequiredType;
        this.e = tL_secureRequiredType2;
        this.f = arrayList;
        this.g = l7aVar;
        this.h = l7aVar2;
        this.i = l7aVar3;
        this.j = arrayList2;
        this.k = str2;
        this.l = str3;
        this.m = runnable;
        this.n = y88Var2;
        this.o = tL_inputSecureValue;
    }

    public final void a(final TLRPC.TL_error tL_error, final TLRPC.TL_secureValue tL_secureValue, final TLRPC.TL_secureValue tL_secureValue2) {
        y88 y88Var = this.p;
        final boolean z = y88Var.b;
        final int i = y88Var.c;
        final yt4 yt4Var = this.a;
        final String str = this.b;
        final TL_account.saveSecureValue savesecurevalue = this.c;
        final TLRPC.TL_secureRequiredType tL_secureRequiredType = this.d;
        final TLRPC.TL_secureRequiredType tL_secureRequiredType2 = this.e;
        final ArrayList arrayList = this.f;
        final l7a l7aVar = this.g;
        final l7a l7aVar2 = this.h;
        final l7a l7aVar3 = this.i;
        final ArrayList arrayList2 = this.j;
        final String str2 = this.k;
        final String str3 = this.l;
        final Runnable runnable = this.m;
        bm.f3(new Runnable() {
            @Override
            public final void run() {
                TLRPC.TL_secureRequiredType tL_secureRequiredType3;
                int i2;
                s98 s98Var = x88.this.p.d;
                TLRPC.TL_error tL_error2 = tL_error;
                String str4 = str;
                if (tL_error2 != null) {
                    yt4 yt4Var2 = yt4Var;
                    if (yt4Var2 != null) {
                        yt4Var2.S(tL_error2.text, str4);
                    }
                    i2 = ((e) s98Var).currentAccount;
                    dk.c0(i2, tL_error2, s98Var, savesecurevalue, str4);
                    return;
                }
                boolean z2 = z;
                TLRPC.TL_secureRequiredType tL_secureRequiredType4 = tL_secureRequiredType;
                TLRPC.TL_secureRequiredType tL_secureRequiredType5 = tL_secureRequiredType2;
                if (z2) {
                    if (tL_secureRequiredType4 != null) {
                        s98Var.L1(tL_secureRequiredType4);
                    } else {
                        s98Var.L1(tL_secureRequiredType5);
                    }
                } else {
                    s98Var.L1(tL_secureRequiredType5);
                    s98Var.L1(tL_secureRequiredType4);
                }
                TLRPC.TL_secureValue tL_secureValue3 = tL_secureValue;
                if (tL_secureValue3 != null) {
                    s98Var.E.values.add(tL_secureValue3);
                }
                TLRPC.TL_secureValue tL_secureValue4 = tL_secureValue2;
                if (tL_secureValue4 != null) {
                    s98Var.E.values.add(tL_secureValue4);
                }
                ArrayList arrayList3 = arrayList;
                if (arrayList3 != null && !arrayList3.isEmpty()) {
                    int size = arrayList3.size();
                    int i3 = 0;
                    while (i3 < size) {
                        l7a l7aVar4 = (l7a) arrayList3.get(i3);
                        if (l7aVar4.d != null) {
                            int size2 = tL_secureValue3.files.size();
                            int i4 = 0;
                            while (i4 < size2) {
                                TLRPC.SecureFile secureFile = tL_secureValue3.files.get(i4);
                                if (secureFile instanceof TLRPC.TL_secureFile) {
                                    TLRPC.TL_secureFile tL_secureFile = (TLRPC.TL_secureFile) secureFile;
                                    tL_secureRequiredType3 = tL_secureRequiredType5;
                                    if (Utilities.d(l7aVar4.e, tL_secureFile.secret, 0)) {
                                        y88.b(l7aVar4, tL_secureFile);
                                        break;
                                    }
                                } else {
                                    tL_secureRequiredType3 = tL_secureRequiredType5;
                                }
                                i4++;
                                tL_secureRequiredType5 = tL_secureRequiredType3;
                            }
                        }
                        tL_secureRequiredType3 = tL_secureRequiredType5;
                        i3++;
                        tL_secureRequiredType5 = tL_secureRequiredType3;
                    }
                }
                TLRPC.TL_secureRequiredType tL_secureRequiredType6 = tL_secureRequiredType5;
                l7a l7aVar5 = l7aVar;
                if (l7aVar5 != null && l7aVar5.d != null) {
                    TLRPC.SecureFile secureFile2 = tL_secureValue3.selfie;
                    if (secureFile2 instanceof TLRPC.TL_secureFile) {
                        TLRPC.TL_secureFile tL_secureFile2 = (TLRPC.TL_secureFile) secureFile2;
                        if (Utilities.d(l7aVar5.e, tL_secureFile2.secret, 0)) {
                            y88.b(l7aVar5, tL_secureFile2);
                        }
                    }
                }
                l7a l7aVar6 = l7aVar2;
                if (l7aVar6 != null && l7aVar6.d != null) {
                    TLRPC.SecureFile secureFile3 = tL_secureValue3.front_side;
                    if (secureFile3 instanceof TLRPC.TL_secureFile) {
                        TLRPC.TL_secureFile tL_secureFile3 = (TLRPC.TL_secureFile) secureFile3;
                        if (Utilities.d(l7aVar6.e, tL_secureFile3.secret, 0)) {
                            y88.b(l7aVar6, tL_secureFile3);
                        }
                    }
                }
                l7a l7aVar7 = l7aVar3;
                if (l7aVar7 != null && l7aVar7.d != null) {
                    TLRPC.SecureFile secureFile4 = tL_secureValue3.reverse_side;
                    if (secureFile4 instanceof TLRPC.TL_secureFile) {
                        TLRPC.TL_secureFile tL_secureFile4 = (TLRPC.TL_secureFile) secureFile4;
                        if (Utilities.d(l7aVar7.e, tL_secureFile4.secret, 0)) {
                            y88.b(l7aVar7, tL_secureFile4);
                        }
                    }
                }
                ArrayList arrayList4 = arrayList2;
                if (arrayList4 != null && !arrayList4.isEmpty()) {
                    int size3 = arrayList4.size();
                    for (int i5 = 0; i5 < size3; i5++) {
                        l7a l7aVar8 = (l7a) arrayList4.get(i5);
                        if (l7aVar8.d != null) {
                            int size4 = tL_secureValue3.translation.size();
                            int i6 = 0;
                            while (true) {
                                if (i6 < size4) {
                                    TLRPC.SecureFile secureFile5 = tL_secureValue3.translation.get(i6);
                                    if (secureFile5 instanceof TLRPC.TL_secureFile) {
                                        TLRPC.TL_secureFile tL_secureFile5 = (TLRPC.TL_secureFile) secureFile5;
                                        if (Utilities.d(l7aVar8.e, tL_secureFile5.secret, 0)) {
                                            y88.b(l7aVar8, tL_secureFile5);
                                            break;
                                        }
                                    }
                                    i6++;
                                }
                            }
                        }
                    }
                }
                s98Var.P1(tL_secureRequiredType6, str4, str2, tL_secureRequiredType4, str3, z2, i);
                runnable.run();
            }
        });
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        x88 x88Var;
        int i;
        int i2;
        s98 s98Var = this.p.d;
        if (tL_error != null) {
            boolean equals = tL_error.text.equals("EMAIL_VERIFICATION_NEEDED");
            String str = this.b;
            if (equals) {
                TL_account.sendVerifyEmailCode sendverifyemailcode = new TL_account.sendVerifyEmailCode();
                sendverifyemailcode.purpose = new TLRPC.TL_emailVerifyPurposePassport();
                sendverifyemailcode.email = str;
                i2 = ((e) s98Var).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(sendverifyemailcode, new ro0(this, this.b, this.e, this.n, this.a, (byte) 13));
                return;
            }
            x88Var = this;
            if (tL_error.text.equals("PHONE_VERIFICATION_NEEDED")) {
                bm.f3(new gj7(x88Var.a, tL_error, str, (byte) 27));
                return;
            }
        } else {
            x88Var = this;
            TLRPC.TL_inputSecureValue tL_inputSecureValue = x88Var.o;
            if (tL_inputSecureValue != null) {
                TL_account.saveSecureValue savesecurevalue = new TL_account.saveSecureValue();
                savesecurevalue.value = tL_inputSecureValue;
                savesecurevalue.secure_secret_id = s98Var.c1;
                i = ((e) s98Var).currentAccount;
                ConnectionsManager.getInstance(i).sendRequest(savesecurevalue, new ds7(x88Var, (TLRPC.TL_secureValue) tLObject, (byte) 2));
                return;
            }
        }
        x88Var.a(tL_error, (TLRPC.TL_secureValue) tLObject, null);
    }
}
