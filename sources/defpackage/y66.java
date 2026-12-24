package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_getAuthorizationForm;
import org.telegram.tlgen.TLMethod_account_getPassword;
import org.telegram.ui.LaunchActivity;
public final class y66 implements RequestDelegate {
    public final byte a;
    public final LaunchActivity b;
    public final int c;
    public final n86 d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;

    public y66(LaunchActivity launchActivity, n86 n86Var, int i, TL_account.authorizationForm authorizationform, TLMethod_account_getAuthorizationForm tLMethod_account_getAuthorizationForm, String str, String str2, String str3) {
        this.a = (byte) 0;
        this.b = launchActivity;
        this.d = n86Var;
        this.c = i;
        this.i = authorizationform;
        this.e = tLMethod_account_getAuthorizationForm;
        this.f = str;
        this.g = str2;
        this.h = str3;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.g;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.i;
        switch (b) {
            case 0:
                String str = LaunchActivity.G1;
                bm.g3(new zy1(this.b, this.d, tLObject, this.c, (TL_account.authorizationForm) obj5, (TLMethod_account_getAuthorizationForm) obj4, (String) obj3, (String) obj2, (String) obj, (byte) 3));
                return;
            case 1:
                int[] iArr = (int[]) obj5;
                TLMethod_account_getAuthorizationForm tLMethod_account_getAuthorizationForm = (TLMethod_account_getAuthorizationForm) obj4;
                String str2 = (String) obj3;
                String str3 = (String) obj2;
                String str4 = (String) obj;
                String str5 = LaunchActivity.G1;
                TL_account.authorizationForm authorizationform = (TL_account.authorizationForm) tLObject;
                LaunchActivity launchActivity = this.b;
                n86 n86Var = this.d;
                if (authorizationform != null) {
                    TLMethod_account_getPassword tLMethod_account_getPassword = new TLMethod_account_getPassword();
                    int i = this.c;
                    iArr[0] = ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_getPassword, new y66(launchActivity, n86Var, i, authorizationform, tLMethod_account_getAuthorizationForm, str2, str3, str4));
                    return;
                }
                bm.g3(new sz5(launchActivity, n86Var, tL_error, false, (byte) 6));
                return;
            default:
                String str6 = LaunchActivity.G1;
                bm.g3(new zy1(this.b, tLObject, (int[]) obj5, this.c, this.d, (Integer) obj4, (Integer) obj3, (Long) obj2, (Integer) obj, (byte) 2));
                return;
        }
    }

    public y66(LaunchActivity launchActivity, int[] iArr, int i, n86 n86Var, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = launchActivity;
        this.i = iArr;
        this.c = i;
        this.d = n86Var;
        this.e = obj;
        this.f = obj2;
        this.g = obj3;
        this.h = obj4;
    }
}
