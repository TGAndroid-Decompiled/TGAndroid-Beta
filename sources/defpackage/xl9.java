package defpackage;

import android.os.CountDownTimer;
import android.view.View;
import java.util.ArrayList;
import java.util.Date;
import org.telegram.tgnet.tl.TL_stories;
public final class xl9 extends CountDownTimer {
    public final cm9 a;

    public xl9(cm9 cm9Var) {
        super(Long.MAX_VALUE, 1000L);
        this.a = cm9Var;
    }

    @Override
    public final void onTick(long j) {
        cm9 cm9Var = this.a;
        un9 un9Var = cm9Var.m1;
        ArrayList arrayList = cm9Var.S1;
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
            for (int i2 = 0; i2 < un9Var.getChildCount(); i2++) {
                View childAt = un9Var.getChildAt(i2);
                if (childAt instanceof qka) {
                    qka qkaVar = (qka) childAt;
                    if (arrayList2.contains(qkaVar.getBoost())) {
                        q4b q4bVar = qkaVar.e;
                        ai0 ai0Var = qkaVar.d;
                        int i3 = qkaVar.N.cooldown_until_date;
                        if (i3 > 0) {
                            qkaVar.setSubtitle(uo6.a0(null, null, 2131753549, qka.f((i3 * 1000) - System.currentTimeMillis())));
                            ai0Var.setAlpha(0.65f);
                            q4bVar.setAlpha(0.65f);
                            qkaVar.i(false, 0.3f);
                        } else {
                            qkaVar.setSubtitle(uo6.a0(null, null, 2131753616, uo6.D0().n0().format(new Date(qkaVar.N.expires * 1000))));
                            if (ai0Var.getAlpha() < 1.0f) {
                                ai0Var.animate().alpha(1.0f).start();
                                q4bVar.animate().alpha(1.0f).start();
                                qkaVar.i(true, 1.0f);
                            } else {
                                ai0Var.setAlpha(1.0f);
                                q4bVar.setAlpha(1.0f);
                                qkaVar.i(false, 1.0f);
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
