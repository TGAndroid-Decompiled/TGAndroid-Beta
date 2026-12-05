package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.Dictation.DictationAsr;
public final class yo3 implements View.OnClickListener {
    public final byte a = 1;
    public final boolean b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public yo3(b61 b61Var, boolean z, int i, p71 p71Var, Runnable runnable, Context context, hvb hvbVar) {
        this.d = b61Var;
        this.b = z;
        this.c = i;
        this.e = p71Var;
        this.f = runnable;
        this.h = context;
        this.n = hvbVar;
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
                dp3 dp3Var = (dp3) obj5;
                String str = (String) obj3;
                String[] strArr = (String[]) obj2;
                rz4 rz4Var = (rz4) obj;
                dp3Var.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                String v0 = DictationAsr.v0((mo3) obj4, str);
                int length = strArr.length;
                int i = 0;
                while (i < length) {
                    String str2 = strArr[i];
                    Context context = dp3Var.h;
                    String R = dp3.R(str2);
                    if (z3 && str2.equals(v0)) {
                        z = true;
                    } else {
                        z = z2;
                    }
                    arrayList.add(new l7(context, R, null, this.c, z));
                    arrayList2.add(new dx2(dp3Var, str, str2, (byte) 10));
                    i++;
                    z2 = false;
                }
                rz4Var.h(arrayList, arrayList2);
                return;
            default:
                b61 b61Var = (b61) obj5;
                p71 p71Var = (p71) obj4;
                Runnable runnable = (Runnable) obj3;
                Context context2 = (Context) obj2;
                hvb hvbVar = (hvb) obj;
                b61Var.setLoading(true);
                int i2 = this.c;
                if (z3) {
                    TL_account.setPrivacy setprivacy = new TL_account.setPrivacy();
                    setprivacy.key = new TLRPC.TL_inputPrivacyKeyStatusTimestamp();
                    setprivacy.rules.add(new TLRPC.TL_inputPrivacyValueAllowAll());
                    ConnectionsManager.getInstance(i2).sendRequest(setprivacy, new oa5(b61Var, p71Var, runnable, (byte) 13));
                    return;
                }
                TL_account.setGlobalPrivacySettings setglobalprivacysettings = new TL_account.setGlobalPrivacySettings();
                TLRPC.GlobalPrivacySettings globalPrivacySettings = ix2.r(i2).Y;
                setglobalprivacysettings.settings = globalPrivacySettings;
                if (globalPrivacySettings == null) {
                    globalPrivacySettings = new TLRPC.TL_globalPrivacySettings();
                    setglobalprivacysettings.settings = globalPrivacySettings;
                }
                globalPrivacySettings.hide_read_marks = false;
                ConnectionsManager.getInstance(i2).sendRequest(setglobalprivacysettings, new go0(context2, hvbVar, b61Var, p71Var, runnable, (byte) 9));
                return;
        }
    }

    public yo3(dp3 dp3Var, mo3 mo3Var, String str, String[] strArr, int i, boolean z, rz4 rz4Var) {
        this.d = dp3Var;
        this.e = mo3Var;
        this.f = str;
        this.h = strArr;
        this.c = i;
        this.b = z;
        this.n = rz4Var;
    }
}
