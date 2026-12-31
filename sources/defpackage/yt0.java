package defpackage;

import android.app.Activity;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.TwoStepVerificationActivity;
public final class yt0 implements RequestDelegate {
    public final byte a;
    public final long b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;

    public yt0(gu0 gu0Var, TwoStepVerificationActivity twoStepVerificationActivity, Activity activity, boolean z, long j) {
        this.a = (byte) 0;
        this.d = gu0Var;
        this.e = twoStepVerificationActivity;
        this.f = activity;
        this.c = z;
        this.b = j;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                pm.h3(new zt0((gu0) obj3, jxbVar, (TwoStepVerificationActivity) obj2, (Activity) obj, this.c, this.b, tLObject));
                return;
            case 1:
                pm.h3(new ef2((gf2) obj3, tLObject, this.b, this.c, (String) obj2, (ud) obj));
                return;
            case 2:
                j47 j47Var = (j47) obj3;
                j47Var.getClass();
                pm.h3(new zt0(j47Var, jxbVar, tLObject, (csb) obj2, this.c, this.b, (l47) obj));
                return;
            case 3:
                gg7 gg7Var = (gg7) obj3;
                bm6 bm6Var = (bm6) obj2;
                cg7 cg7Var = (cg7) obj;
                khd khdVar = null;
                if (tLObject != null) {
                    khd khdVar2 = (khd) tLObject;
                    if (!khdVar2.peers.isEmpty()) {
                        pm.h3(new a27(gg7Var, khdVar2, (byte) 22));
                        khdVar = khdVar2;
                    }
                }
                pm.h3(new bu0(gg7Var, khdVar, bm6Var, this.b, cg7Var, this.c, (byte) 4));
                return;
            case 4:
                pm.h3(new bu0((t8b) obj3, jxbVar, this.c, this.b, (yjf) obj2, (wue) obj));
                return;
            case 5:
                pm.h3(new bu0((r5f) obj3, tLObject, this.c, this.b, (HashSet) obj2, (k50) obj));
                return;
            default:
                pm.h3(new zt0((ecf) obj3, (bcf) obj2, tLObject, this.c, jxbVar, this.b, (HashSet) obj));
                return;
        }
    }

    public yt0(jh0 jh0Var, Object obj, boolean z, long j, Object obj2, byte b) {
        this.a = b;
        this.d = jh0Var;
        this.e = obj;
        this.c = z;
        this.b = j;
        this.f = obj2;
    }

    public yt0(gf2 gf2Var, long j, boolean z, String str, ud udVar) {
        this.a = (byte) 1;
        this.d = gf2Var;
        this.b = j;
        this.c = z;
        this.e = str;
        this.f = udVar;
    }

    public yt0(gg7 gg7Var, bm6 bm6Var, long j, cg7 cg7Var, boolean z) {
        this.a = (byte) 3;
        this.d = gg7Var;
        this.e = bm6Var;
        this.b = j;
        this.f = cg7Var;
        this.c = z;
    }

    public yt0(Object obj, boolean z, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = z;
        this.b = j;
        this.e = obj2;
        this.f = obj3;
    }
}
