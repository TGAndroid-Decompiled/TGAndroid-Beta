package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.Dictation.DictationAsr;
public final class xo3 implements View.OnClickListener {
    public final byte a = 1;
    public final boolean b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public xo3(a61 a61Var, boolean z, int i, o71 o71Var, Runnable runnable, Context context, stb stbVar) {
        this.d = a61Var;
        this.b = z;
        this.c = i;
        this.e = o71Var;
        this.f = runnable;
        this.h = context;
        this.n = stbVar;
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
                cp3 cp3Var = (cp3) obj5;
                String str = (String) obj3;
                String[] strArr = (String[]) obj2;
                iz4 iz4Var = (iz4) obj;
                cp3Var.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                String q0 = DictationAsr.q0((lo3) obj4, str);
                int length = strArr.length;
                int i = 0;
                while (i < length) {
                    String str2 = strArr[i];
                    Context context = cp3Var.h;
                    String R = cp3.R(str2);
                    if (z3 && str2.equals(q0)) {
                        z = true;
                    } else {
                        z = z2;
                    }
                    arrayList.add(new k7(context, R, null, this.c, z));
                    arrayList2.add(new dx2(cp3Var, str, str2, (byte) 10));
                    i++;
                    z2 = false;
                }
                iz4Var.h(arrayList, arrayList2);
                return;
            default:
                a61 a61Var = (a61) obj5;
                o71 o71Var = (o71) obj4;
                Runnable runnable = (Runnable) obj3;
                Context context2 = (Context) obj2;
                stb stbVar = (stb) obj;
                a61Var.setLoading(true);
                int i2 = this.c;
                if (z3) {
                    TL_account.setPrivacy setprivacy = new TL_account.setPrivacy();
                    setprivacy.key = new TLRPC.TL_inputPrivacyKeyStatusTimestamp();
                    setprivacy.rules.add(new TLRPC.TL_inputPrivacyValueAllowAll());
                    ConnectionsManager.getInstance(i2).sendRequest(setprivacy, new fa5(a61Var, o71Var, runnable, (byte) 13));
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
                ConnectionsManager.getInstance(i2).sendRequest(setglobalprivacysettings, new fo0(context2, stbVar, a61Var, o71Var, runnable, (byte) 9));
                return;
        }
    }

    public xo3(cp3 cp3Var, lo3 lo3Var, String str, String[] strArr, int i, boolean z, iz4 iz4Var) {
        this.d = cp3Var;
        this.e = lo3Var;
        this.f = str;
        this.h = strArr;
        this.c = i;
        this.b = z;
        this.n = iz4Var;
    }
}
