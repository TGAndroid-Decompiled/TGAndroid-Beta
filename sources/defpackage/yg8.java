package defpackage;

import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class yg8 {
    public final TLRPC.SecureValueType a;
    public final boolean b;
    public final int c;
    public final rh8 d;

    public yg8(rh8 rh8Var, TLRPC.SecureValueType secureValueType, boolean z, int i) {
        this.d = rh8Var;
        this.a = secureValueType;
        this.b = z;
        this.c = i;
    }

    public static x4c a(mga mgaVar) {
        if (mgaVar.d != null) {
            ?? tLObject = new TLObject();
            TLRPC.TL_inputFile tL_inputFile = mgaVar.d;
            tLObject.id = tL_inputFile.id;
            tLObject.parts = tL_inputFile.parts;
            tLObject.md5_checksum = tL_inputFile.md5_checksum;
            tLObject.file_hash = mgaVar.f;
            tLObject.secret = mgaVar.e;
            return tLObject;
        }
        ?? tLObject2 = new TLObject();
        TLRPC.TL_secureFile tL_secureFile = mgaVar.b;
        tLObject2.id = tL_secureFile.id;
        tLObject2.access_hash = tL_secureFile.access_hash;
        return tLObject2;
    }

    public static void b(mga mgaVar, TLRPC.TL_secureFile tL_secureFile) {
        hk4.I(mfe.w0);
        File L = hk4.L(mgaVar);
        hk4.I(mfe.w0);
        File L2 = hk4.L(tL_secureFile);
        L.renameTo(L2);
        nz5.z().P(mgaVar.b.dc_id + "_" + mgaVar.b.id, tL_secureFile.dc_id + "_" + tL_secureFile.id, null);
    }

    public final void c(e8c e8cVar, String str, String str2, e8c e8cVar2, String str3, ArrayList arrayList, mga mgaVar, ArrayList arrayList2, mga mgaVar2, mga mgaVar3, Runnable runnable, us4 us4Var) {
        TLRPC.TL_inputSecureValue tL_inputSecureValue;
        a8c a8cVar;
        TLRPC.TL_inputSecureValue tL_inputSecureValue2;
        int i;
        boolean isEmpty = TextUtils.isEmpty(str2);
        rh8 rh8Var = this.d;
        if (!isEmpty) {
            tL_inputSecureValue = new TLRPC.TL_inputSecureValue();
            tL_inputSecureValue.type = e8cVar.type;
            tL_inputSecureValue.flags |= 1;
            jq2 l1 = rh8Var.l1(an.k1(str2));
            ?? tLObject = new TLObject();
            tL_inputSecureValue.data = tLObject;
            tLObject.data = (byte[]) l1.d;
            tLObject.data_hash = (byte[]) l1.e;
            tLObject.secret = (byte[]) l1.b;
        } else if (!TextUtils.isEmpty(str)) {
            TLRPC.SecureValueType secureValueType = this.a;
            if (secureValueType instanceof TLRPC.TL_secureValueTypeEmail) {
                ?? tLObject2 = new TLObject();
                tLObject2.email = str;
                a8cVar = tLObject2;
            } else if (secureValueType instanceof TLRPC.TL_secureValueTypePhone) {
                ?? tLObject3 = new TLObject();
                tLObject3.phone = str;
                a8cVar = tLObject3;
            } else {
                return;
            }
            TLRPC.TL_inputSecureValue tL_inputSecureValue3 = new TLRPC.TL_inputSecureValue();
            tL_inputSecureValue3.type = e8cVar.type;
            tL_inputSecureValue3.flags |= 32;
            tL_inputSecureValue3.plain_data = a8cVar;
            tL_inputSecureValue = tL_inputSecureValue3;
        } else {
            tL_inputSecureValue = null;
        }
        boolean z = this.b;
        if (!z && tL_inputSecureValue == null) {
            if (us4Var != null) {
                us4Var.X(null, null);
                return;
            }
            return;
        }
        if (e8cVar2 != null) {
            TLRPC.TL_inputSecureValue tL_inputSecureValue4 = new TLRPC.TL_inputSecureValue();
            tL_inputSecureValue4.type = e8cVar2.type;
            if (!TextUtils.isEmpty(str3)) {
                tL_inputSecureValue4.flags |= 1;
                jq2 l12 = rh8Var.l1(an.k1(str3));
                ?? tLObject4 = new TLObject();
                tL_inputSecureValue4.data = tLObject4;
                tLObject4.data = (byte[]) l12.d;
                tLObject4.data_hash = (byte[]) l12.e;
                tLObject4.secret = (byte[]) l12.b;
            }
            if (mgaVar2 != null) {
                tL_inputSecureValue4.front_side = a(mgaVar2);
                tL_inputSecureValue4.flags |= 2;
            }
            if (mgaVar3 != null) {
                tL_inputSecureValue4.reverse_side = a(mgaVar3);
                tL_inputSecureValue4.flags |= 4;
            }
            if (mgaVar != null) {
                tL_inputSecureValue4.selfie = a(mgaVar);
                tL_inputSecureValue4.flags |= 8;
            }
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                tL_inputSecureValue4.flags |= 64;
                int size = arrayList2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    tL_inputSecureValue4.translation.add(a((mga) arrayList2.get(i2)));
                }
            }
            if (arrayList != null && !arrayList.isEmpty()) {
                tL_inputSecureValue4.flags |= 16;
                int size2 = arrayList.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    tL_inputSecureValue4.files.add(a((mga) arrayList.get(i3)));
                }
            }
            if (z) {
                tL_inputSecureValue = tL_inputSecureValue4;
            } else {
                tL_inputSecureValue2 = tL_inputSecureValue4;
                ?? tLMethod = new TLMethod();
                tLMethod.value = tL_inputSecureValue;
                tLMethod.secure_secret_id = rh8Var.f1;
                i = ((e) rh8Var).currentAccount;
                ConnectionsManager.getInstance(i).sendRequest(tLMethod, new xg8(this, us4Var, str, tLMethod, e8cVar2, e8cVar, arrayList, mgaVar, mgaVar2, mgaVar3, arrayList2, str2, str3, runnable, this, tL_inputSecureValue2));
            }
        }
        tL_inputSecureValue2 = null;
        ?? tLMethod2 = new TLMethod();
        tLMethod2.value = tL_inputSecureValue;
        tLMethod2.secure_secret_id = rh8Var.f1;
        i = ((e) rh8Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod2, new xg8(this, us4Var, str, tLMethod2, e8cVar2, e8cVar, arrayList, mgaVar, mgaVar2, mgaVar3, arrayList2, str2, str3, runnable, this, tL_inputSecureValue2));
    }
}
