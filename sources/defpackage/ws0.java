package defpackage;

import android.app.Activity;
import android.content.Context;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class ws0 implements RequestDelegate {
    public final byte a = 1;
    public final int b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public ws0(int i, qd qdVar, Context context, long j, stb stbVar, av0 av0Var, p pVar) {
        this.b = i;
        this.d = qdVar;
        this.e = context;
        this.c = j;
        this.f = stbVar;
        this.g = av0Var;
        this.h = pVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.h;
        Object obj2 = this.g;
        Object obj3 = this.e;
        Object obj4 = this.f;
        Object obj5 = this.d;
        switch (b) {
            case 0:
                pl.e3(new zs0(tLObject, this.b, (qd) obj5, (Context) obj3, this.c, (stb) obj4, (av0) obj2, (p) obj));
                return;
            case 1:
                pl.e3(new zs0(this.b, tL_error, (pt0) obj5, (TLRPC.TL_inputCheckPasswordSRP) obj3, (TwoStepVerificationActivity) obj4, (vz) obj2, (e) obj, this.c));
                return;
            case 2:
                fd5 fd5Var = (fd5) obj5;
                HashSet hashSet = (HashSet) obj3;
                AtomicInteger atomicInteger = (AtomicInteger) obj4;
                me2 me2Var = (me2) obj2;
                String str = (String) obj;
                boolean z = tLObject instanceof TLRPC.Updates;
                long j = this.c;
                if (z) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ah7.s1(fd5Var.a).Z3(updates, false);
                    pl.e3(new lg2(fd5Var, updates, j, (byte) 24));
                } else {
                    fd5Var.getClass();
                    if (tL_error != null && "USER_PRIVACY_RESTRICTED".equalsIgnoreCase(tL_error.text)) {
                        hashSet.add(Long.valueOf(j));
                    }
                }
                if (atomicInteger.incrementAndGet() == i && !hashSet.isEmpty()) {
                    pl.e3(new aa5(fd5Var, hashSet, me2Var, str, (byte) 1));
                    return;
                }
                return;
            case 3:
                String str2 = LaunchActivity.C1;
                pl.e3(new zs0((LaunchActivity) obj5, tLObject, this.b, (String) obj3, (String) obj4, (TLRPC.User) obj2, (String) obj, this.c));
                return;
            default:
                Activity activity = (Activity) obj5;
                stb stbVar = (stb) obj4;
                byte[] bArr = (byte[]) obj3;
                cw1 cw1Var = (cw1) obj2;
                u87 u87Var = (u87) obj;
                if (tLObject != null) {
                    if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) {
                        pl.e3(new rt6((TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) tLObject, activity, stbVar, this.c, bArr, cw1Var, u87Var, (byte) 4));
                        return;
                    } else if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported) {
                        pl.f3(new og9(cw1Var, activity, stbVar, u87Var, (byte) 0), 200L);
                        return;
                    } else if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                        pl.f3(new wm1(cw1Var, i, u87Var), 200L);
                        return;
                    } else {
                        return;
                    }
                } else if (tL_error != null && "AD_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    pl.f3(new og9(cw1Var, activity, stbVar, u87Var, (byte) 1), 200L);
                    return;
                } else {
                    return;
                }
        }
    }

    public ws0(int i, pt0 pt0Var, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity, vz vzVar, e eVar, long j) {
        this.b = i;
        this.d = pt0Var;
        this.e = tL_inputCheckPasswordSRP;
        this.f = twoStepVerificationActivity;
        this.g = vzVar;
        this.h = eVar;
        this.c = j;
    }

    public ws0(fd5 fd5Var, long j, HashSet hashSet, AtomicInteger atomicInteger, int i, me2 me2Var, String str) {
        this.d = fd5Var;
        this.c = j;
        this.e = hashSet;
        this.f = atomicInteger;
        this.b = i;
        this.g = me2Var;
        this.h = str;
    }

    public ws0(Activity activity, stb stbVar, long j, byte[] bArr, cw1 cw1Var, u87 u87Var, int i) {
        this.d = activity;
        this.f = stbVar;
        this.c = j;
        this.e = bArr;
        this.g = cw1Var;
        this.h = u87Var;
        this.b = i;
    }

    public ws0(LaunchActivity launchActivity, int i, String str, String str2, TLRPC.User user, String str3, long j) {
        this.d = launchActivity;
        this.b = i;
        this.e = str;
        this.f = str2;
        this.g = user;
        this.h = str3;
        this.c = j;
    }
}
