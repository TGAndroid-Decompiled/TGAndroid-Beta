package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Date;
public final class zb3 extends FrameLayout {
    public final wva a;
    public long b;

    public zb3(Context context, ayb aybVar) {
        super(context);
        int i;
        int i2;
        int i3;
        float f;
        float f2;
        float f3;
        float f4;
        wva wvaVar = new wva(context);
        wvaVar.setTextSize(16);
        gzb.W(wvaVar, eyb.d5, aybVar);
        if (ii6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        wvaVar.setGravity(i);
        addView(wvaVar);
        wva wvaVar2 = new wva(context);
        this.a = wvaVar2;
        wvaVar2.setTextSize(16);
        gzb.W(wvaVar2, eyb.F6, aybVar);
        if (ii6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        wvaVar2.setGravity(i2);
        addView(wvaVar2);
        wvaVar.l(ii6.a0("BoostingDateAndTime", null, 2131753526, new Object[0]), false);
        boolean z = ii6.a0;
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
        wvaVar.setLayoutParams(j3f.d(-1, -2.0f, i4, f, 0.0f, f2, 0.0f));
        boolean z2 = ii6.a0;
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
        wvaVar2.setLayoutParams(j3f.d(-1, -2.0f, i5, f3, 0.0f, f4, 0.0f));
        gzb.h(eyb.b5, aybVar, this);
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
        this.a.l(ii6.a0("formatDateAtTime", null, 2131742240, ii6.D0().p0().format(date), ii6.D0().o0().format(date)), false);
    }
}
