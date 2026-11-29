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
public final class ys0 implements RequestDelegate {
    public final byte a = 0;
    public final int b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public ys0(int i, ie ieVar, Context context, long j, wqb wqbVar, bv0 bv0Var, p pVar) {
        this.b = i;
        this.d = ieVar;
        this.e = context;
        this.c = j;
        this.f = wqbVar;
        this.g = bv0Var;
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
                hm.c3(new bt0(tLObject, this.b, (ie) obj5, (Context) obj3, this.c, (wqb) obj4, (bv0) obj2, (p) obj));
                return;
            case 1:
                hm.c3(new bt0(this.b, tL_error, (rt0) obj5, (TLRPC.TL_inputCheckPasswordSRP) obj3, (TwoStepVerificationActivity) obj4, (vz) obj2, (e) obj, this.c));
                return;
            case 2:
                db5 db5Var = (db5) obj5;
                HashSet hashSet = (HashSet) obj3;
                AtomicInteger atomicInteger = (AtomicInteger) obj4;
                be2 be2Var = (be2) obj2;
                String str = (String) obj;
                boolean z = tLObject instanceof TLRPC.Updates;
                long j = this.c;
                if (z) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ye7.t1(db5Var.a).Z3(updates, false);
                    hm.c3(new ag2(db5Var, updates, j, (byte) 24));
                } else {
                    db5Var.getClass();
                    if (tL_error != null && "USER_PRIVACY_RESTRICTED".equalsIgnoreCase(tL_error.text)) {
                        hashSet.add(Long.valueOf(j));
                    }
                }
                if (atomicInteger.incrementAndGet() == i && !hashSet.isEmpty()) {
                    hm.c3(new y75(db5Var, hashSet, be2Var, str, (byte) 1));
                    return;
                }
                return;
            case 3:
                String str2 = LaunchActivity.C1;
                hm.c3(new bt0((LaunchActivity) obj5, tLObject, this.b, (String) obj3, (String) obj4, (TLRPC.User) obj2, (String) obj, this.c));
                return;
            default:
                Activity activity = (Activity) obj5;
                wqb wqbVar = (wqb) obj4;
                byte[] bArr = (byte[]) obj3;
                zv1 zv1Var = (zv1) obj2;
                s67 s67Var = (s67) obj;
                if (tLObject != null) {
                    if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) {
                        hm.c3(new qr6((TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) tLObject, activity, wqbVar, this.c, bArr, zv1Var, s67Var, (byte) 4));
                        return;
                    } else if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported) {
                        hm.d3(new xd9(zv1Var, activity, wqbVar, s67Var, (byte) 0), 200L);
                        return;
                    } else if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                        hm.d3(new tm1(zv1Var, i, s67Var), 200L);
                        return;
                    } else {
                        return;
                    }
                } else if (tL_error != null && "AD_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    hm.d3(new xd9(zv1Var, activity, wqbVar, s67Var, (byte) 1), 200L);
                    return;
                } else {
                    return;
                }
        }
    }

    public ys0(int i, rt0 rt0Var, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity, vz vzVar, e eVar, long j) {
        this.b = i;
        this.d = rt0Var;
        this.e = tL_inputCheckPasswordSRP;
        this.f = twoStepVerificationActivity;
        this.g = vzVar;
        this.h = eVar;
        this.c = j;
    }

    public ys0(db5 db5Var, long j, HashSet hashSet, AtomicInteger atomicInteger, int i, be2 be2Var, String str) {
        this.d = db5Var;
        this.c = j;
        this.e = hashSet;
        this.f = atomicInteger;
        this.b = i;
        this.g = be2Var;
        this.h = str;
    }

    public ys0(Activity activity, wqb wqbVar, long j, byte[] bArr, zv1 zv1Var, s67 s67Var, int i) {
        this.d = activity;
        this.f = wqbVar;
        this.c = j;
        this.e = bArr;
        this.g = zv1Var;
        this.h = s67Var;
        this.b = i;
    }

    public ys0(LaunchActivity launchActivity, int i, String str, String str2, TLRPC.User user, String str3, long j) {
        this.d = launchActivity;
        this.b = i;
        this.e = str;
        this.f = str2;
        this.g = user;
        this.h = str3;
        this.c = j;
    }
}
