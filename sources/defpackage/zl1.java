package defpackage;

import android.app.Activity;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_channels_toggleUsername;
import org.telegram.tlgen.TLMethod_messages_getInlineBotResults;
import org.telegram.ui.TwoStepVerificationActivity;
public final class zl1 implements RequestDelegate {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public zl1(k34 k34Var, boolean z, TLMethod_messages_getInlineBotResults tLMethod_messages_getInlineBotResults, String str) {
        this.a = (byte) 4;
        this.c = k34Var;
        this.b = z;
        this.d = tLMethod_messages_getInlineBotResults;
        this.e = str;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.e;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                cn.g3(new zoa((pm1) obj3, tL_error, (TwoStepVerificationActivity) obj, (Activity) obj2, this.b, tLObject, (byte) 2));
                return;
            case 1:
                cn.g3(new oo7((Object) ((yx1) obj3), (Object) ((ct1) obj), (Object) tLObject, (Object) ((qp1) obj2), this.b, (byte) 7));
                return;
            case 2:
                cn.g3(new zoa((vd2) obj3, (TLMethod_channels_toggleUsername) obj, tLObject, (TLRPC.TL_username) obj2, this.b, tL_error));
                return;
            case 3:
                cn.g3(new zoa((j63) obj3, tLObject, (f81) obj, this.b, (HashSet) obj2, tL_error));
                return;
            case 4:
                cn.g3(new oo7((k34) obj3, tLObject, this.b, (TLMethod_messages_getInlineBotResults) obj, (String) obj2, (byte) 11));
                return;
            case 5:
                cn.g3(new oo7((x84) obj3, (String) obj, this.b, (String) obj2, tLObject, (byte) 12));
                return;
            case 6:
                cn.g3(new oo7((fg4) obj3, tLObject, (TLRPC.TL_textWithEntities) obj, this.b, (ef) obj2, (byte) 13));
                return;
            default:
                cn.g3(new zoa((meb) obj3, tL_error, (xg5) obj2, (TwoStepVerificationActivity) obj, this.b, tLObject, (byte) 14));
                return;
        }
    }

    public zl1(meb mebVar, xg5 xg5Var, TwoStepVerificationActivity twoStepVerificationActivity, boolean z) {
        this.a = (byte) 7;
        this.c = mebVar;
        this.e = xg5Var;
        this.d = twoStepVerificationActivity;
        this.b = z;
    }

    public zl1(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public zl1(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }
}
