package defpackage;

import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public final class x88 {
    public final TLRPC.SecureValueType a;
    public final boolean b;
    public final int c;
    public final r98 d;

    public x88(r98 r98Var, TLRPC.SecureValueType secureValueType, boolean z, int i) {
        this.d = r98Var;
        this.a = secureValueType;
        this.b = z;
        this.c = i;
    }

    public static TLRPC.InputSecureFile a(k7a k7aVar) {
        if (k7aVar.d != null) {
            TLRPC.TL_inputSecureFileUploaded tL_inputSecureFileUploaded = new TLRPC.TL_inputSecureFileUploaded();
            TLRPC.TL_inputFile tL_inputFile = k7aVar.d;
            tL_inputSecureFileUploaded.id = tL_inputFile.id;
            tL_inputSecureFileUploaded.parts = tL_inputFile.parts;
            tL_inputSecureFileUploaded.md5_checksum = tL_inputFile.md5_checksum;
            tL_inputSecureFileUploaded.file_hash = k7aVar.f;
            tL_inputSecureFileUploaded.secret = k7aVar.e;
            return tL_inputSecureFileUploaded;
        }
        TLRPC.TL_inputSecureFile tL_inputSecureFile = new TLRPC.TL_inputSecureFile();
        TLRPC.TL_secureFile tL_secureFile = k7aVar.b;
        tL_inputSecureFile.id = tL_secureFile.id;
        tL_inputSecureFile.access_hash = tL_secureFile.access_hash;
        return tL_inputSecureFile;
    }

    public static void b(k7a k7aVar, TLRPC.TL_secureFile tL_secureFile) {
        wf4.H(dlc.t0);
        File K = wf4.K(k7aVar);
        wf4.H(dlc.t0);
        File K2 = wf4.K(tL_secureFile);
        K.renameTo(K2);
        rt5.z().P(k7aVar.b.dc_id + "_" + k7aVar.b.id, tL_secureFile.dc_id + "_" + tL_secureFile.id, null);
    }

    public final void c(TLRPC.TL_secureRequiredType tL_secureRequiredType, String str, String str2, TLRPC.TL_secureRequiredType tL_secureRequiredType2, String str3, ArrayList arrayList, k7a k7aVar, ArrayList arrayList2, k7a k7aVar2, k7a k7aVar3, Runnable runnable, xt4 xt4Var) {
        TLRPC.TL_inputSecureValue tL_inputSecureValue;
        TLRPC.TL_securePlainPhone tL_securePlainPhone;
        TLRPC.TL_inputSecureValue tL_inputSecureValue2;
        int i;
        boolean isEmpty = TextUtils.isEmpty(str2);
        r98 r98Var = this.d;
        if (!isEmpty) {
            tL_inputSecureValue = new TLRPC.TL_inputSecureValue();
            tL_inputSecureValue.type = tL_secureRequiredType.type;
            tL_inputSecureValue.flags |= 1;
            mo2 e1 = r98Var.e1(bm.j1(str2));
            TLRPC.TL_secureData tL_secureData = new TLRPC.TL_secureData();
            tL_inputSecureValue.data = tL_secureData;
            tL_secureData.data = (byte[]) e1.d;
            tL_secureData.data_hash = (byte[]) e1.e;
            tL_secureData.secret = (byte[]) e1.b;
        } else if (!TextUtils.isEmpty(str)) {
            TLRPC.SecureValueType secureValueType = this.a;
            if (secureValueType instanceof TLRPC.TL_secureValueTypeEmail) {
                TLRPC.TL_securePlainEmail tL_securePlainEmail = new TLRPC.TL_securePlainEmail();
                tL_securePlainEmail.email = str;
                tL_securePlainPhone = tL_securePlainEmail;
            } else if (secureValueType instanceof TLRPC.TL_secureValueTypePhone) {
                TLRPC.TL_securePlainPhone tL_securePlainPhone2 = new TLRPC.TL_securePlainPhone();
                tL_securePlainPhone2.phone = str;
                tL_securePlainPhone = tL_securePlainPhone2;
            } else {
                return;
            }
            TLRPC.TL_inputSecureValue tL_inputSecureValue3 = new TLRPC.TL_inputSecureValue();
            tL_inputSecureValue3.type = tL_secureRequiredType.type;
            tL_inputSecureValue3.flags |= 32;
            tL_inputSecureValue3.plain_data = tL_securePlainPhone;
            tL_inputSecureValue = tL_inputSecureValue3;
        } else {
            tL_inputSecureValue = null;
        }
        boolean z = this.b;
        if (!z && tL_inputSecureValue == null) {
            if (xt4Var != null) {
                xt4Var.S(null, null);
                return;
            }
            return;
        }
        if (tL_secureRequiredType2 != null) {
            TLRPC.TL_inputSecureValue tL_inputSecureValue4 = new TLRPC.TL_inputSecureValue();
            tL_inputSecureValue4.type = tL_secureRequiredType2.type;
            if (!TextUtils.isEmpty(str3)) {
                tL_inputSecureValue4.flags |= 1;
                mo2 e12 = r98Var.e1(bm.j1(str3));
                TLRPC.TL_secureData tL_secureData2 = new TLRPC.TL_secureData();
                tL_inputSecureValue4.data = tL_secureData2;
                tL_secureData2.data = (byte[]) e12.d;
                tL_secureData2.data_hash = (byte[]) e12.e;
                tL_secureData2.secret = (byte[]) e12.b;
            }
            if (k7aVar2 != null) {
                tL_inputSecureValue4.front_side = a(k7aVar2);
                tL_inputSecureValue4.flags |= 2;
            }
            if (k7aVar3 != null) {
                tL_inputSecureValue4.reverse_side = a(k7aVar3);
                tL_inputSecureValue4.flags |= 4;
            }
            if (k7aVar != null) {
                tL_inputSecureValue4.selfie = a(k7aVar);
                tL_inputSecureValue4.flags |= 8;
            }
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                tL_inputSecureValue4.flags |= 64;
                int size = arrayList2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    tL_inputSecureValue4.translation.add(a((k7a) arrayList2.get(i2)));
                }
            }
            if (arrayList != null && !arrayList.isEmpty()) {
                tL_inputSecureValue4.flags |= 16;
                int size2 = arrayList.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    tL_inputSecureValue4.files.add(a((k7a) arrayList.get(i3)));
                }
            }
            if (z) {
                tL_inputSecureValue = tL_inputSecureValue4;
            } else {
                tL_inputSecureValue2 = tL_inputSecureValue4;
                TL_account.saveSecureValue savesecurevalue = new TL_account.saveSecureValue();
                savesecurevalue.value = tL_inputSecureValue;
                savesecurevalue.secure_secret_id = r98Var.c1;
                i = ((e) r98Var).currentAccount;
                ConnectionsManager.getInstance(i).sendRequest(savesecurevalue, new w88(this, xt4Var, str, savesecurevalue, tL_secureRequiredType2, tL_secureRequiredType, arrayList, k7aVar, k7aVar2, k7aVar3, arrayList2, str2, str3, runnable, this, tL_inputSecureValue2));
            }
        }
        tL_inputSecureValue2 = null;
        TL_account.saveSecureValue savesecurevalue2 = new TL_account.saveSecureValue();
        savesecurevalue2.value = tL_inputSecureValue;
        savesecurevalue2.secure_secret_id = r98Var.c1;
        i = ((e) r98Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(savesecurevalue2, new w88(this, xt4Var, str, savesecurevalue2, tL_secureRequiredType2, tL_secureRequiredType, arrayList, k7aVar, k7aVar2, k7aVar3, arrayList2, str2, str3, runnable, this, tL_inputSecureValue2));
    }
}
