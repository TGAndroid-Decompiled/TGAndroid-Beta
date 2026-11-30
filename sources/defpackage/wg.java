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
public final class wg implements as7, wt2, ed, OnFailureListener, n09, web, lt6, ci0 {
    public final Object a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public wg(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
        this.e = obj5;
    }

    @Override
    public final void a(gi0 gi0Var, List list) {
        gl.d3(new zb7((ei6) this.a, gi0Var, list, (String) this.b, (TLRPC.TL_inputStorePaymentAuthCode) this.c, (TLRPC.TL_payments_canPurchaseStore) this.d, (d75) this.e, (byte) 13));
    }

    @Override
    public final void b(gi0 gi0Var, List list) {
        gl.d3(new zb7((wza) this.a, list, (fw4) this.b, (TLRPC.TL_inputStorePaymentStarsGift) this.c, (TL_stars.TL_starsGiftOption) this.d, gi0Var, (Activity) this.e, (byte) 19));
    }

    @Override
    public final void c(String str, ArrayList arrayList) {
        TLRPC.TL_availableReaction tL_availableReaction;
        y3a y3aVar = (y3a) this.a;
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.b;
        HashMap hashMap = (HashMap) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        Runnable runnable = (Runnable) this.e;
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                if (((kt6) arrayList.get(i)).a.startsWith("animated_")) {
                    linkedHashSet.add(Long.valueOf(Long.parseLong(((kt6) arrayList.get(i)).a.substring(9))));
                } else {
                    int i2 = y3aVar.a0;
                    if ((i2 == 1 || i2 == 11 || i2 == 2) && (tL_availableReaction = (TLRPC.TL_availableReaction) hashMap.get(((kt6) arrayList.get(i)).a)) != null) {
                        arrayList2.add(e79.c(tL_availableReaction));
                    }
                }
            } catch (Exception unused) {
            }
        }
        runnable.run();
    }

    @Override
    public final void d(float f, Canvas canvas, RectF rectF, boolean z) {
        ui4 ui4Var = (ui4) this.a;
        RectF rectF2 = (RectF) this.b;
        ox8 ox8Var = (ox8) this.c;
        RectF rectF3 = (RectF) this.d;
        ox8 ox8Var2 = (ox8) this.e;
        RectF rectF4 = ox8Var.m;
        rectF2.set(rectF4);
        RectF rectF5 = ox8Var2.m;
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
        ((qs8) ui4Var.b).a(canvas, ox8Var, ox8Var2);
        rectF4.set(rectF2);
        rectF5.set(rectF3);
    }

    @Override
    public final void e(gi0 gi0Var) {
        Purchase purchase = (Purchase) this.a;
        ArrayList arrayList = (ArrayList) this.b;
        String str = (String) this.c;
        AtomicInteger atomicInteger = (AtomicInteger) this.d;
        ga7 ga7Var = (ga7) this.e;
        if (gi0Var.a == 0) {
            yc4.b("BillingController.launchBillingFlow, consumed " + purchase.b() + ": OK");
            arrayList.add(str);
            if (atomicInteger.get() == arrayList.size()) {
                ga7Var.run();
                return;
            }
            return;
        }
        yc4.b("BillingController.launchBillingFlow, consumed " + purchase.b() + ": " + gi0Var.a + " " + gi0Var.c);
        arrayList.add(null);
        if (atomicInteger.get() == arrayList.size()) {
            ga7Var.run();
        }
    }

    @Override
    public final void i(cs7 cs7Var, int i) {
        ij.c((d51) this.a, (cs7) this.b, (cs7) this.c, (cs7) this.d, (cs7) this.e);
    }

    @Override
    public final void onFailure(Exception exc) {
        xv4 xv4Var = (xv4) this.a;
        tv4 tv4Var = (tv4) this.b;
        q23 q23Var = (q23) this.c;
        Executor executor = (Executor) this.d;
        CancellationSignal cancellationSignal = (CancellationSignal) this.e;
        exc.getClass();
        CredentialProviderPlayServicesImpl.Companion.getClass();
        xv4Var.getClass();
        for (s23 s23Var : xv4Var.a) {
        }
        Log.w("GetCredentialController", "Pre-u credman get flow failed; retrying with gis flow");
        new x23(tv4Var.e).g(xv4Var, cancellationSignal, executor, q23Var);
    }

    @Override
    public final void w(hd hdVar, int i) {
        zx0 zx0Var = (zx0) this.a;
        ((boolean[]) this.b)[0] = true;
        zx0Var.h(zx0Var.x, (yx0) this.c, true);
        ((gfc) this.d).a(Boolean.TRUE);
        ((hd[]) this.e)[0].dismiss();
    }
}
