package defpackage;

import android.os.CountDownTimer;
import android.view.View;
import java.util.ArrayList;
import java.util.Date;
import org.telegram.tgnet.tl.TL_stories;
public final class xm9 extends CountDownTimer {
    public final cn9 a;

    public xm9(cn9 cn9Var) {
        super(Long.MAX_VALUE, 1000L);
        this.a = cn9Var;
    }

    @Override
    public final void onTick(long j) {
        cn9 cn9Var = this.a;
        uo9 uo9Var = cn9Var.m1;
        ArrayList arrayList = cn9Var.S1;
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
            for (int i2 = 0; i2 < uo9Var.getChildCount(); i2++) {
                View childAt = uo9Var.getChildAt(i2);
                if (childAt instanceof rla) {
                    rla rlaVar = (rla) childAt;
                    if (arrayList2.contains(rlaVar.getBoost())) {
                        p5b p5bVar = rlaVar.e;
                        ai0 ai0Var = rlaVar.d;
                        int i3 = rlaVar.N.cooldown_until_date;
                        if (i3 > 0) {
                            rlaVar.setSubtitle(xo6.a0(null, null, 2131753549, rla.f((i3 * 1000) - System.currentTimeMillis())));
                            ai0Var.setAlpha(0.65f);
                            p5bVar.setAlpha(0.65f);
                            rlaVar.i(false, 0.3f);
                        } else {
                            rlaVar.setSubtitle(xo6.a0(null, null, 2131753616, xo6.D0().n0().format(new Date(rlaVar.N.expires * 1000))));
                            if (ai0Var.getAlpha() < 1.0f) {
                                ai0Var.animate().alpha(1.0f).start();
                                p5bVar.animate().alpha(1.0f).start();
                                rlaVar.i(true, 1.0f);
                            } else {
                                ai0Var.setAlpha(1.0f);
                                p5bVar.setAlpha(1.0f);
                                rlaVar.i(false, 1.0f);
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
