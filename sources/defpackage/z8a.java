package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class z8a extends FrameLayout implements oo7 {
    public final c59 a;
    public final b9a b;

    public z8a(b9a b9aVar, Context context) {
        super(context);
        this.b = b9aVar;
        this.a = new c59((byte) 3);
    }

    @Override
    public final void k(int i, View view) {
        this.a.b = 0;
    }

    @Override
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        b9a b9aVar = this.b;
        nhb nhbVar = b9aVar.r;
        if (b9aVar.y <= 0 && i4 != 0 && i2 == 0) {
            float f = nhbVar.f0;
            float f2 = i4 + f;
            if (f2 <= f) {
                f = f2;
            }
            b9aVar.setOffset(f);
            nhbVar.f0 = f;
            xa8 currentPeerView = nhbVar.o0.getCurrentPeerView();
            if (currentPeerView != null) {
                currentPeerView.invalidate();
            }
            chb chbVar = nhbVar.w;
            if (chbVar != null) {
                chbVar.invalidate();
            }
        }
    }

    @Override
    public final boolean n(View view, View view2, int i, int i2) {
        if (this.b.y <= 0 && i == 2) {
            return true;
        }
        return false;
    }

    @Override
    public final void q(View view, View view2, int i, int i2) {
        this.a.b = i;
    }

    @Override
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        b9a b9aVar = this.b;
        nhb nhbVar = b9aVar.r;
        if (b9aVar.y <= 0) {
            float f = nhbVar.f0;
            float f2 = b9aVar.c;
            if (f < f2 && i2 > 0) {
                float f3 = f + i2;
                iArr[1] = i2;
                if (f3 <= f2) {
                    f2 = f3;
                }
                b9aVar.setOffset(f2);
                nhbVar.f0 = f2;
                xa8 currentPeerView = nhbVar.o0.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                }
                chb chbVar = nhbVar.w;
                if (chbVar != null) {
                    chbVar.invalidate();
                }
            }
        }
    }

    @Override
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
