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

    public ws0(int i, qd qdVar, Context context, long j, hvb hvbVar, av0 av0Var, p pVar) {
        this.b = i;
        this.d = qdVar;
        this.e = context;
        this.c = j;
        this.f = hvbVar;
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
                pl.e3(new zs0(tLObject, this.b, (qd) obj5, (Context) obj3, this.c, (hvb) obj4, (av0) obj2, (p) obj));
                return;
            case 1:
                pl.e3(new zs0(this.b, tL_error, (pt0) obj5, (TLRPC.TL_inputCheckPasswordSRP) obj3, (TwoStepVerificationActivity) obj4, (vz) obj2, (e) obj, this.c));
                return;
            case 2:
                nd5 nd5Var = (nd5) obj5;
                HashSet hashSet = (HashSet) obj3;
                AtomicInteger atomicInteger = (AtomicInteger) obj4;
                le2 le2Var = (le2) obj2;
                String str = (String) obj;
                boolean z = tLObject instanceof TLRPC.Updates;
                long j = this.c;
                if (z) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    kh7.s1(nd5Var.a).Z3(updates, false);
                    pl.e3(new kg2(nd5Var, updates, j, (byte) 24));
                } else {
                    nd5Var.getClass();
                    if (tL_error != null && "USER_PRIVACY_RESTRICTED".equalsIgnoreCase(tL_error.text)) {
                        hashSet.add(Long.valueOf(j));
                    }
                }
                if (atomicInteger.incrementAndGet() == i && !hashSet.isEmpty()) {
                    pl.e3(new ia5(nd5Var, hashSet, le2Var, str, (byte) 1));
                    return;
                }
                return;
            case 3:
                String str2 = LaunchActivity.C1;
                pl.e3(new zs0((LaunchActivity) obj5, tLObject, this.b, (String) obj3, (String) obj4, (TLRPC.User) obj2, (String) obj, this.c));
                return;
            default:
                Activity activity = (Activity) obj5;
                hvb hvbVar = (hvb) obj4;
                byte[] bArr = (byte[]) obj3;
                bw1 bw1Var = (bw1) obj2;
                e97 e97Var = (e97) obj;
                if (tLObject != null) {
                    if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) {
                        pl.e3(new bu6((TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) tLObject, activity, hvbVar, this.c, bArr, bw1Var, e97Var, (byte) 4));
                        return;
                    } else if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported) {
                        pl.f3(new th9(bw1Var, activity, hvbVar, e97Var, (byte) 0), 200L);
                        return;
                    } else if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                        pl.f3(new vm1(bw1Var, i, e97Var), 200L);
                        return;
                    } else {
                        return;
                    }
                } else if (tL_error != null && "AD_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    pl.f3(new th9(bw1Var, activity, hvbVar, e97Var, (byte) 1), 200L);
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

    public ws0(nd5 nd5Var, long j, HashSet hashSet, AtomicInteger atomicInteger, int i, le2 le2Var, String str) {
        this.d = nd5Var;
        this.c = j;
        this.e = hashSet;
        this.f = atomicInteger;
        this.b = i;
        this.g = le2Var;
        this.h = str;
    }

    public ws0(Activity activity, hvb hvbVar, long j, byte[] bArr, bw1 bw1Var, e97 e97Var, int i) {
        this.d = activity;
        this.f = hvbVar;
        this.c = j;
        this.e = bArr;
        this.g = bw1Var;
        this.h = e97Var;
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
