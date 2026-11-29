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
public final class xh implements ls7, su2, fe, OnFailureListener, v09, ffb, fu6, cj0 {
    public final Object a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public xh(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
        this.e = obj5;
    }

    @Override
    public final void a(gj0 gj0Var, List list) {
        hm.c3(new vc7((bj6) this.a, gj0Var, list, (String) this.b, (TLRPC.TL_inputStorePaymentAuthCode) this.c, (TLRPC.TL_payments_canPurchaseStore) this.d, (y75) this.e, (byte) 13));
    }

    @Override
    public final void b(gj0 gj0Var, List list) {
        hm.c3(new vc7((e0b) this.a, list, (ax4) this.b, (TLRPC.TL_inputStorePaymentStarsGift) this.c, (TL_stars.TL_starsGiftOption) this.d, gj0Var, (Activity) this.e, (byte) 19));
    }

    @Override
    public final void c(String str, ArrayList arrayList) {
        TLRPC.TL_availableReaction tL_availableReaction;
        g4a g4aVar = (g4a) this.a;
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.b;
        HashMap hashMap = (HashMap) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        Runnable runnable = (Runnable) this.e;
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                if (((eu6) arrayList.get(i)).a.startsWith("animated_")) {
                    linkedHashSet.add(Long.valueOf(Long.parseLong(((eu6) arrayList.get(i)).a.substring(9))));
                } else {
                    int i2 = g4aVar.a0;
                    if ((i2 == 1 || i2 == 11 || i2 == 2) && (tL_availableReaction = (TLRPC.TL_availableReaction) hashMap.get(((eu6) arrayList.get(i)).a)) != null) {
                        arrayList2.add(l79.c(tL_availableReaction));
                    }
                }
            } catch (Exception unused) {
            }
        }
        runnable.run();
    }

    @Override
    public final void d(gj0 gj0Var) {
        Purchase purchase = (Purchase) this.a;
        ArrayList arrayList = (ArrayList) this.b;
        String str = (String) this.c;
        AtomicInteger atomicInteger = (AtomicInteger) this.d;
        cb7 cb7Var = (cb7) this.e;
        if (gj0Var.a == 0) {
            fd4.b("BillingController.launchBillingFlow, consumed " + purchase.b() + ": OK");
            arrayList.add(str);
            if (atomicInteger.get() == arrayList.size()) {
                cb7Var.run();
                return;
            }
            return;
        }
        fd4.b("BillingController.launchBillingFlow, consumed " + purchase.b() + ": " + gj0Var.a + " " + gj0Var.c);
        arrayList.add(null);
        if (atomicInteger.get() == arrayList.size()) {
            cb7Var.run();
        }
    }

    @Override
    public final void e(ns7 ns7Var, int i) {
        jk.c((c61) this.a, (ns7) this.b, (ns7) this.c, (ns7) this.d, (ns7) this.e);
    }

    @Override
    public final void f(float f, Canvas canvas, RectF rectF, boolean z) {
        dr8 dr8Var = (dr8) this.a;
        RectF rectF2 = (RectF) this.b;
        xx8 xx8Var = (xx8) this.c;
        RectF rectF3 = (RectF) this.d;
        xx8 xx8Var2 = (xx8) this.e;
        RectF rectF4 = xx8Var.m;
        rectF2.set(rectF4);
        RectF rectF5 = xx8Var2.m;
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
        ((at8) dr8Var.b).a(canvas, xx8Var, xx8Var2);
        rectF4.set(rectF2);
        rectF5.set(rectF3);
    }

    @Override
    public final void onFailure(Exception exc) {
        sw4 sw4Var = (sw4) this.a;
        ow4 ow4Var = (ow4) this.b;
        o33 o33Var = (o33) this.c;
        Executor executor = (Executor) this.d;
        CancellationSignal cancellationSignal = (CancellationSignal) this.e;
        exc.getClass();
        CredentialProviderPlayServicesImpl.Companion.getClass();
        sw4Var.getClass();
        for (q33 q33Var : sw4Var.a) {
        }
        Log.w("GetCredentialController", "Pre-u credman get flow failed; retrying with gis flow");
        new v33(ow4Var.e).g(sw4Var, cancellationSignal, executor, o33Var);
    }

    @Override
    public final void v(ie ieVar, int i) {
        yy0 yy0Var = (yy0) this.a;
        ((boolean[]) this.b)[0] = true;
        yy0Var.h(yy0Var.x, (xy0) this.c, true);
        ((rfc) this.d).a(Boolean.TRUE);
        ((ie[]) this.e)[0].dismiss();
    }
}
