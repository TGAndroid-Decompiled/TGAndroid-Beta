package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.util.SparseIntArray;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;
public final class vw0 {
    public final SparseIntArray a = new SparseIntArray();
    public final SparseIntArray b = new SparseIntArray();
    public final int[] c = {svb.G6, svb.u8, svb.G8, svb.E8, svb.F8, svb.I5, svb.xj};
    public float d;

    public final int a(int i) {
        return qo2.f(this.d, this.a.get(i), this.b.get(i));
    }

    public final void b(a aVar, float f) {
        this.d = f;
        int i = svb.G6;
        aVar.setTitleColor(a(i));
        aVar.setSubtitleColor(svb.r1(0.45f, a(i)));
        aVar.L(a(i), false);
        ImageView imageView = aVar.e;
        if (imageView != null) {
            imageView.setColorFilter(new PorterDuffColorFilter(a(i), PorterDuff.Mode.SRC_IN));
        }
        aVar.K(a(svb.u8), false);
    }

    public final void c(SparseIntArray sparseIntArray, int i, nvb nvbVar) {
        int i2;
        int i3;
        int[] iArr = this.c;
        int i4 = 0;
        if (i == 0) {
            while (i4 < iArr.length) {
                int i5 = iArr[i4];
                sparseIntArray.put(i5, svb.w0(i5, nvbVar));
                i4++;
            }
            return;
        }
        if (qo2.h(i) < 0.5d) {
            i2 = -1;
        } else {
            i2 = -16777216;
        }
        int o = qo2.o(i2, 60);
        while (i4 < iArr.length) {
            int i6 = iArr[i4];
            if (i6 != svb.G8 && i6 != svb.E8 && i6 != svb.F8 && i6 != (i3 = svb.I5)) {
                if (i6 == svb.xj) {
                    sparseIntArray.put(i6, qo2.f(0.5f, i, i2));
                } else if (i6 != svb.u8 && i6 != i3) {
                    sparseIntArray.put(i6, i2);
                } else {
                    sparseIntArray.put(i6, o);
                }
            } else {
                sparseIntArray.put(i6, svb.w0(i6, nvbVar));
            }
            i4++;
        }
    }
}
