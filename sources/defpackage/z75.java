package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
public final class z75 implements RequestDelegate {
    public final byte a = 0;
    public final long b;
    public final int c;
    public final tw7 d;
    public final Object e;
    public final Object f;
    public final Object g;

    public z75(pk7 pk7Var, HashMap hashMap, String str, kp6 kp6Var, long j, int i) {
        this.d = pk7Var;
        this.e = hashMap;
        this.f = str;
        this.g = kp6Var;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.g;
        Object obj2 = this.f;
        Object obj3 = this.e;
        tw7 tw7Var = this.d;
        switch (b) {
            case 0:
                bm.g3(new ft0(tL_error, tLObject, (TwoStepVerificationActivity) tw7Var, (e) obj3, this.b, (vt0) obj2, (h00) obj, this.c));
                return;
            default:
                bm.g3(new lf((pk7) tw7Var, (HashMap) obj3, (String) obj2, tLObject, (kp6) obj, this.b, this.c));
                return;
        }
    }

    public z75(TwoStepVerificationActivity twoStepVerificationActivity, e eVar, long j, vt0 vt0Var, h00 h00Var, int i) {
        this.d = twoStepVerificationActivity;
        this.e = eVar;
        this.b = j;
        this.f = vt0Var;
        this.g = h00Var;
        this.c = i;
    }
}
