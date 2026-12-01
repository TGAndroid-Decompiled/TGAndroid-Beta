package defpackage;

import android.os.CountDownTimer;
import android.view.View;
import java.util.ArrayList;
import java.util.Date;
import org.telegram.tgnet.tl.TL_stories;
public final class w99 extends CountDownTimer {
    public final ba9 a;

    public w99(ba9 ba9Var) {
        super(Long.MAX_VALUE, 1000L);
        this.a = ba9Var;
    }

    @Override
    public final void onTick(long j) {
        ba9 ba9Var = this.a;
        ub9 ub9Var = ba9Var.j1;
        ArrayList arrayList = ba9Var.P1;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            TL_stories.TL_myBoost tL_myBoost = (TL_stories.TL_myBoost) obj;
            if (tL_myBoost.cooldown_until_date > 0) {
                arrayList2.add(tL_myBoost);
            }
            if (tL_myBoost.cooldown_until_date * 1000 < System.currentTimeMillis()) {
                tL_myBoost.cooldown_until_date = 0;
            }
        }
        if (!arrayList2.isEmpty()) {
            for (int i2 = 0; i2 < ub9Var.getChildCount(); i2++) {
                View childAt = ub9Var.getChildAt(i2);
                if (childAt instanceof a8a) {
                    a8a a8aVar = (a8a) childAt;
                    if (arrayList2.contains(a8aVar.getBoost())) {
                        era eraVar = a8aVar.e;
                        pf0 pf0Var = a8aVar.d;
                        int i3 = a8aVar.K.cooldown_until_date;
                        if (i3 > 0) {
                            a8aVar.setSubtitle(ue6.a0(null, null, 2131753579, a8a.f((i3 * 1000) - System.currentTimeMillis())));
                            pf0Var.setAlpha(0.65f);
                            eraVar.setAlpha(0.65f);
                            a8aVar.i(false, 0.3f);
                        } else {
                            a8aVar.setSubtitle(ue6.a0(null, null, 2131753646, ue6.D0().n0().format(new Date(a8aVar.K.expires * 1000))));
                            if (pf0Var.getAlpha() < 1.0f) {
                                pf0Var.animate().alpha(1.0f).start();
                                eraVar.animate().alpha(1.0f).start();
                                a8aVar.i(true, 1.0f);
                            } else {
                                pf0Var.setAlpha(1.0f);
                                eraVar.setAlpha(1.0f);
                                a8aVar.i(false, 1.0f);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void onFinish() {
    }
}
