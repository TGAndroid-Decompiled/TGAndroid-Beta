package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class z7a extends FrameLayout implements wo7 {
    public final n59 a;
    public final b8a b;

    public z7a(b8a b8aVar, Context context) {
        super(context);
        this.b = b8aVar;
        this.a = new n59((byte) 3);
    }

    @Override
    public final void k(int i, View view) {
        this.a.b = 0;
    }

    @Override
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        b8a b8aVar = this.b;
        efb efbVar = b8aVar.r;
        if (b8aVar.y <= 0 && i4 != 0 && i2 == 0) {
            float f = efbVar.i0;
            float f2 = i4 + f;
            if (f2 <= f) {
                f = f2;
            }
            b8aVar.setOffset(f);
            efbVar.i0 = f;
            xb8 currentPeerView = efbVar.r0.getCurrentPeerView();
            if (currentPeerView != null) {
                currentPeerView.invalidate();
            }
            ueb uebVar = efbVar.w;
            if (uebVar != null) {
                uebVar.invalidate();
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
        b8a b8aVar = this.b;
        efb efbVar = b8aVar.r;
        if (b8aVar.y <= 0) {
            float f = efbVar.i0;
            float f2 = b8aVar.c;
            if (f < f2 && i2 > 0) {
                float f3 = f + i2;
                iArr[1] = i2;
                if (f3 <= f2) {
                    f2 = f3;
                }
                b8aVar.setOffset(f2);
                efbVar.i0 = f2;
                xb8 currentPeerView = efbVar.r0.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                }
                ueb uebVar = efbVar.w;
                if (uebVar != null) {
                    uebVar.invalidate();
                }
            }
        }
    }

    @Override
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
