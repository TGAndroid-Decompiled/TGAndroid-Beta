package defpackage;

import android.view.KeyEvent;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_getAuthorizationForm;
import org.telegram.tlgen.TLMethod_account_getPassword;
import org.telegram.tlgen.TLMethod_payments_canPurchaseStore;
import org.telegram.tlgen.TLMethod_phone_exportGroupCallInvite;
import org.telegram.ui.ExternalActionActivity;
public final class wb1 implements RequestDelegate {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public wb1(int i, TLRPC.InputGroupCall inputGroupCall, String[] strArr, FrameLayout frameLayout, tj6 tj6Var, h01 h01Var, z6c z6cVar) {
        this.a = (byte) 0;
        this.b = i;
        this.c = inputGroupCall;
        this.d = strArr;
        this.e = frameLayout;
        this.f = tj6Var;
        this.g = h01Var;
        this.h = z6cVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.g;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.d;
        Object obj6 = this.c;
        switch (b) {
            case 0:
                TLRPC.InputGroupCall inputGroupCall = (TLRPC.InputGroupCall) obj6;
                String[] strArr = (String[]) obj5;
                FrameLayout frameLayout = (FrameLayout) obj4;
                tj6 tj6Var = (tj6) obj3;
                h01 h01Var = (h01) obj2;
                z6c z6cVar = (z6c) obj;
                boolean z = tLObject instanceof TLRPC.Updates;
                int i = this.b;
                if (z) {
                    cq7.w1(i).e4((TLRPC.Updates) tLObject, false);
                }
                TLMethod_phone_exportGroupCallInvite tLMethod_phone_exportGroupCallInvite = new TLMethod_phone_exportGroupCallInvite();
                tLMethod_phone_exportGroupCallInvite.call = inputGroupCall;
                ConnectionsManager.getInstance(i).sendRequest(tLMethod_phone_exportGroupCallInvite, new gq0(strArr, frameLayout, tj6Var, h01Var, z6cVar, (byte) 2));
                return;
            case 1:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) obj6;
                int[] iArr = (int[]) obj5;
                ef efVar = (ef) obj4;
                TLMethod_account_getAuthorizationForm tLMethod_account_getAuthorizationForm = (TLMethod_account_getAuthorizationForm) obj3;
                String str = (String) obj2;
                String str2 = (String) obj;
                ArrayList arrayList = ExternalActionActivity.y;
                TL_account.authorizationForm authorizationform = (TL_account.authorizationForm) tLObject;
                if (authorizationform != null) {
                    TLMethod_account_getPassword tLMethod_account_getPassword = new TLMethod_account_getPassword();
                    int i2 = this.b;
                    iArr[0] = ConnectionsManager.getInstance(i2).sendRequest(tLMethod_account_getPassword, new wb1(externalActionActivity, efVar, i2, authorizationform, tLMethod_account_getAuthorizationForm, str, str2, (byte) 2));
                    return;
                }
                cn.g3(new v33(externalActionActivity, efVar, tL_error, (byte) 21));
                return;
            case 2:
                String str3 = (String) obj2;
                String str4 = (String) obj;
                ArrayList arrayList2 = ExternalActionActivity.y;
                cn.g3(new zm0((ExternalActionActivity) obj6, (ef) obj5, tLObject, this.b, (TL_account.authorizationForm) obj4, (TLMethod_account_getAuthorizationForm) obj3, str3, str4));
                return;
            default:
                cn.g3(new e12((ku6) obj6, tLObject, tL_error, (z49) obj5, this.b, (c59) obj4, (TLRPC.TL_inputStorePaymentAuthCode) obj3, (String) obj2, (TLMethod_payments_canPurchaseStore) obj));
                return;
        }
    }

    public wb1(KeyEvent.Callback callback, Object obj, int i, Object obj2, TLObject tLObject, String str, Object obj3, byte b) {
        this.a = b;
        this.c = callback;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.f = tLObject;
        this.g = str;
        this.h = obj3;
    }
}
