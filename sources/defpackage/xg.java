package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.CancellationSignal;
import android.util.Log;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import com.android.billingclient.api.Purchase;
import com.google.android.gms.tasks.OnFailureListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class xg implements it7, wt2, fd, OnFailureListener, w19, dgb, nu6, ci0 {
    public final Object a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public xg(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
        this.e = obj5;
    }

    @Override
    public final void a(gi0 gi0Var, List list) {
        hl.d3(new bd7((jj6) this.a, gi0Var, list, (String) this.b, (TLRPC.TL_inputStorePaymentAuthCode) this.c, (TLRPC.TL_payments_canPurchaseStore) this.d, (h85) this.e, (byte) 13));
    }

    @Override
    public final void b(String str, ArrayList arrayList) {
        TLRPC.TL_availableReaction tL_availableReaction;
        f5a f5aVar = (f5a) this.a;
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.b;
        HashMap hashMap = (HashMap) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        Runnable runnable = (Runnable) this.e;
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                if (((mu6) arrayList.get(i)).a.startsWith("animated_")) {
                    linkedHashSet.add(Long.valueOf(Long.parseLong(((mu6) arrayList.get(i)).a.substring(9))));
                } else {
                    int i2 = f5aVar.a0;
                    if ((i2 == 1 || i2 == 11 || i2 == 2) && (tL_availableReaction = (TLRPC.TL_availableReaction) hashMap.get(((mu6) arrayList.get(i)).a)) != null) {
                        arrayList2.add(k89.c(tL_availableReaction));
                    }
                }
            } catch (Exception unused) {
            }
        }
        runnable.run();
    }

    @Override
    public final void c(gi0 gi0Var, List list) {
        hl.d3(new bd7((e1b) this.a, list, (ax4) this.b, (TLRPC.TL_inputStorePaymentStarsGift) this.c, (TL_stars.TL_starsGiftOption) this.d, gi0Var, (Activity) this.e, (byte) 19));
    }

    @Override
    public final void d(gi0 gi0Var) {
        Purchase purchase = (Purchase) this.a;
        ArrayList arrayList = (ArrayList) this.b;
        String str = (String) this.c;
        AtomicInteger atomicInteger = (AtomicInteger) this.d;
        ib7 ib7Var = (ib7) this.e;
        if (gi0Var.a == 0) {
            ed4.b("BillingController.launchBillingFlow, consumed " + purchase.b() + ": OK");
            arrayList.add(str);
            if (atomicInteger.get() == arrayList.size()) {
                ib7Var.run();
                return;
            }
            return;
        }
        ed4.b("BillingController.launchBillingFlow, consumed " + purchase.b() + ": " + gi0Var.a + " " + gi0Var.c);
        arrayList.add(null);
        if (atomicInteger.get() == arrayList.size()) {
            ib7Var.run();
        }
    }

    @Override
    public final void e(kt7 kt7Var, int i) {
        jj.c((d51) this.a, (kt7) this.b, (kt7) this.c, (kt7) this.d, (kt7) this.e);
    }

    @Override
    public final void h(float f, Canvas canvas, RectF rectF, boolean z) {
        es8 es8Var = (es8) this.a;
        RectF rectF2 = (RectF) this.b;
        xy8 xy8Var = (xy8) this.c;
        RectF rectF3 = (RectF) this.d;
        xy8 xy8Var2 = (xy8) this.e;
        RectF rectF4 = xy8Var.m;
        rectF2.set(rectF4);
        RectF rectF5 = xy8Var2.m;
        rectF3.set(rectF5);
        rectF4.set(rectF);
        try {
            float width = rectF.width() / rectF2.width();
            float centerX = rectF.centerX() - ((((1.0f - f) * 2.0f) + width) * (rectF2.centerX() - rectF3.centerX()));
            float centerY = rectF.centerY();
            float width2 = (rectF3.width() / 2.0f) * width;
            float height = (rectF3.height() / 2.0f) * width;
            rectF5.set(centerX - width2, centerY - height, centerX + width2, centerY + height);
        } catch (Exception unused) {
        }
        int i = ProfileStoriesView.t0;
        ((zt8) es8Var.b).a(canvas, xy8Var, xy8Var2);
        rectF4.set(rectF2);
        rectF5.set(rectF3);
    }

    @Override
    public final void onFailure(Exception exc) {
        sw4 sw4Var = (sw4) this.a;
        ow4 ow4Var = (ow4) this.b;
        s23 s23Var = (s23) this.c;
        Executor executor = (Executor) this.d;
        CancellationSignal cancellationSignal = (CancellationSignal) this.e;
        exc.getClass();
        CredentialProviderPlayServicesImpl.Companion.getClass();
        sw4Var.getClass();
        for (u23 u23Var : sw4Var.a) {
        }
        Log.w("GetCredentialController", "Pre-u credman get flow failed; retrying with gis flow");
        new z23(ow4Var.e).g(sw4Var, cancellationSignal, executor, s23Var);
    }

    @Override
    public final void u(id idVar, int i) {
        zx0 zx0Var = (zx0) this.a;
        ((boolean[]) this.b)[0] = true;
        zx0Var.h(zx0Var.x, (yx0) this.c, true);
        ((ngc) this.d).a(Boolean.TRUE);
        ((id[]) this.e)[0].dismiss();
    }
}
