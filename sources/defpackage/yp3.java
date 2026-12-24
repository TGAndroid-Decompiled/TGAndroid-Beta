package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_setGlobalPrivacySettings;
import org.telegram.tlgen.TLMethod_account_setPrivacy;
import org.telegram.ui.Dictation.DictationAsr;
public final class yp3 implements View.OnClickListener {
    public final byte a = 0;
    public final boolean b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public yp3(l61 l61Var, boolean z, int i, z71 z71Var, Runnable runnable, Context context, k0c k0cVar) {
        this.d = l61Var;
        this.b = z;
        this.c = i;
        this.e = z71Var;
        this.f = runnable;
        this.h = context;
        this.n = k0cVar;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        byte b = this.a;
        boolean z2 = false;
        Object obj = this.n;
        Object obj2 = this.h;
        Object obj3 = this.f;
        Object obj4 = this.e;
        boolean z3 = this.b;
        Object obj5 = this.d;
        switch (b) {
            case 0:
                cq3 cq3Var = (cq3) obj5;
                String str = (String) obj3;
                String[] strArr = (String[]) obj2;
                y15 y15Var = (y15) obj;
                cq3Var.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                String M0 = DictationAsr.M0((np3) obj4, str);
                int length = strArr.length;
                int i = 0;
                while (i < length) {
                    String str2 = strArr[i];
                    Context context = cq3Var.h;
                    String R = cq3.R(str2);
                    if (z3 && str2.equals(M0)) {
                        z = true;
                    } else {
                        z = z2;
                    }
                    arrayList.add(new m7(context, R, null, this.c, z));
                    arrayList2.add(new n13(cq3Var, str, str2, (byte) 9));
                    i++;
                    z2 = false;
                }
                y15Var.h(arrayList, arrayList2);
                return;
            default:
                l61 l61Var = (l61) obj5;
                z71 z71Var = (z71) obj4;
                Runnable runnable = (Runnable) obj3;
                Context context2 = (Context) obj2;
                k0c k0cVar = (k0c) obj;
                l61Var.setLoading(true);
                int i2 = this.c;
                if (z3) {
                    TLMethod_account_setPrivacy tLMethod_account_setPrivacy = new TLMethod_account_setPrivacy();
                    tLMethod_account_setPrivacy.key = new TLRPC.TL_inputPrivacyKeyStatusTimestamp();
                    tLMethod_account_setPrivacy.rules.add(new TLRPC.TL_inputPrivacyValueAllowAll());
                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod_account_setPrivacy, new jd5(l61Var, z71Var, runnable, (byte) 16));
                    return;
                }
                TLMethod_account_setGlobalPrivacySettings tLMethod_account_setGlobalPrivacySettings = new TLMethod_account_setGlobalPrivacySettings();
                TLRPC.GlobalPrivacySettings globalPrivacySettings = yx2.r(i2).Y;
                tLMethod_account_setGlobalPrivacySettings.settings = globalPrivacySettings;
                if (globalPrivacySettings == null) {
                    globalPrivacySettings = new TLRPC.TL_globalPrivacySettings();
                    tLMethod_account_setGlobalPrivacySettings.settings = globalPrivacySettings;
                }
                globalPrivacySettings.hide_read_marks = false;
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod_account_setGlobalPrivacySettings, new po0(context2, k0cVar, l61Var, z71Var, runnable, (byte) 8));
                return;
        }
    }

    public yp3(cq3 cq3Var, np3 np3Var, String str, String[] strArr, int i, boolean z, y15 y15Var) {
        this.d = cq3Var;
        this.e = np3Var;
        this.f = str;
        this.h = strArr;
        this.c = i;
        this.b = z;
        this.n = y15Var;
    }
}
