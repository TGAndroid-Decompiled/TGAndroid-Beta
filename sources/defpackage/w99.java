package defpackage;

import android.os.CountDownTimer;
import android.view.View;
import java.util.ArrayList;
import java.util.Date;
public final class w99 extends CountDownTimer {
    public final z99 a;

    public w99(z99 z99Var) {
        super(Long.MAX_VALUE, 1000L);
        this.a = z99Var;
    }

    @Override
    public final void onTick(long j) {
        z99 z99Var = this.a;
        rb9 rb9Var = z99Var.m1;
        ArrayList arrayList = z99Var.S1;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            djc djcVar = (djc) obj;
            if (djcVar.cooldown_until_date > 0) {
                arrayList2.add(djcVar);
            }
            if (djcVar.cooldown_until_date * 1000 < System.currentTimeMillis()) {
                djcVar.cooldown_until_date = 0;
            }
        }
        if (!arrayList2.isEmpty()) {
            for (int i2 = 0; i2 < rb9Var.getChildCount(); i2++) {
                View childAt = rb9Var.getChildAt(i2);
                if (childAt instanceof b7a) {
                    b7a b7aVar = (b7a) childAt;
                    if (arrayList2.contains(b7aVar.getBoost())) {
                        kpa kpaVar = b7aVar.e;
                        yg0 yg0Var = b7aVar.d;
                        int i3 = b7aVar.N.cooldown_until_date;
                        if (i3 > 0) {
                            b7aVar.setSubtitle(rf6.a0(null, null, 2131753549, b7a.f((i3 * 1000) - System.currentTimeMillis())));
                            yg0Var.setAlpha(0.65f);
                            kpaVar.setAlpha(0.65f);
                            b7aVar.i(false, 0.3f);
                        } else {
                            b7aVar.setSubtitle(rf6.a0(null, null, 2131753616, rf6.D0().n0().format(new Date(b7aVar.N.expires * 1000))));
                            if (yg0Var.getAlpha() < 1.0f) {
                                yg0Var.animate().alpha(1.0f).start();
                                kpaVar.animate().alpha(1.0f).start();
                                b7aVar.i(true, 1.0f);
                            } else {
                                yg0Var.setAlpha(1.0f);
                                kpaVar.setAlpha(1.0f);
                                b7aVar.i(false, 1.0f);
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
