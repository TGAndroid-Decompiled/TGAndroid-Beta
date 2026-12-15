package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Date;
public final class zb3 extends FrameLayout {
    public final sva a;
    public long b;

    public zb3(Context context, rxb rxbVar) {
        super(context);
        int i;
        int i2;
        int i3;
        float f;
        float f2;
        float f3;
        float f4;
        sva svaVar = new sva(context);
        svaVar.setTextSize(16);
        xyb.W(svaVar, vxb.d5, rxbVar);
        if (fi6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        svaVar.setGravity(i);
        addView(svaVar);
        sva svaVar2 = new sva(context);
        this.a = svaVar2;
        svaVar2.setTextSize(16);
        xyb.W(svaVar2, vxb.F6, rxbVar);
        if (fi6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        svaVar2.setGravity(i2);
        addView(svaVar2);
        svaVar.l(fi6.a0("BoostingDateAndTime", null, 2131753526, new Object[0]), false);
        boolean z = fi6.a0;
        if (z) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        int i4 = i3 | 16;
        if (z) {
            f = 0.0f;
        } else {
            f = 21.0f;
        }
        if (z) {
            f2 = 21.0f;
        } else {
            f2 = 0.0f;
        }
        svaVar.setLayoutParams(x2f.d(-1, -2.0f, i4, f, 0.0f, f2, 0.0f));
        boolean z2 = fi6.a0;
        int i5 = (z2 ? 3 : 5) | 16;
        if (z2) {
            f3 = 21.0f;
        } else {
            f3 = 0.0f;
        }
        if (z2) {
            f4 = 0.0f;
        } else {
            f4 = 21.0f;
        }
        svaVar2.setLayoutParams(x2f.d(-1, -2.0f, i5, f3, 0.0f, f4, 0.0f));
        xyb.h(vxb.b5, rxbVar, this);
    }

    public long getSelectedTime() {
        return this.b;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(50.0f), 1073741824));
    }

    public void setDate(long j) {
        this.b = j;
        Date date = new Date(j);
        this.a.l(fi6.a0("formatDateAtTime", null, 2131742240, fi6.D0().p0().format(date), fi6.D0().o0().format(date)), false);
    }
}
