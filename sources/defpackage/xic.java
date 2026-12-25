package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.HashMap;
public final class xic extends View {
    public final HashMap a;
    public final yic b;

    public xic(yic yicVar, Activity activity) {
        super(activity);
        this.b = yicVar;
        this.a = new HashMap();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        float f;
        int M;
        boolean z;
        int i5;
        gjc gjcVar = this.b.d;
        int size = View.MeasureSpec.getSize(i);
        int M2 = cn.M(64.0f);
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 0; i8 < gjcVar.b.size(); i8++) {
            if (gjcVar.b.get(i8) != null && ((zic) gjcVar.b.get(i8)).c != null) {
                String str = ((zic) gjcVar.b.get(i8)).c.title;
                HashMap hashMap = this.a;
                Boolean bool = (Boolean) hashMap.get(str);
                if (bool == null) {
                    int i9 = 50;
                    if (!uo6.a0) {
                        if (gjcVar.isInPreviewMode()) {
                            i5 = 11;
                        } else {
                            i5 = 50;
                        }
                        f = i5 + 4;
                    } else {
                        f = 18.0f;
                    }
                    int M3 = size - cn.M(f);
                    if (!uo6.a0) {
                        M = cn.M(22.0f);
                    } else {
                        if (gjcVar.isInPreviewMode()) {
                            i9 = 11;
                        }
                        M = cn.M(i9 + 13);
                    }
                    if (d7c.y0[0].measureText(str) <= (M3 - M) - ((int) Math.ceil(d7c.F0.measureText("00:00")))) {
                        z = true;
                    } else {
                        z = false;
                    }
                    bool = Boolean.valueOf(z);
                    hashMap.put(str, bool);
                }
                if (!bool.booleanValue()) {
                    i4 = 20;
                } else {
                    i4 = 0;
                }
                int M4 = cn.M(i4 + 64);
                if (((zic) gjcVar.b.get(i8)).c.id == 1) {
                    M2 = M4;
                }
                if (((zic) gjcVar.b.get(i8)).c.hidden) {
                    i6++;
                }
                i7 += M4;
            }
        }
        if (i6 > 0) {
            i3 = (((gjcVar.R.getMeasuredHeight() - gjcVar.R.getPaddingTop()) - gjcVar.R.getPaddingBottom()) - i7) + M2;
        } else {
            i3 = 0;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, i3), 1073741824));
    }
}
