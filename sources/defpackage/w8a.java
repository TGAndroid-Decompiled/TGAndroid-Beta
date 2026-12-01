package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class w8a extends FrameLayout implements no7 {
    public final z49 a;
    public final y8a b;

    public w8a(y8a y8aVar, Context context) {
        super(context);
        this.b = y8aVar;
        this.a = new z49((byte) 3);
    }

    @Override
    public final void k(int i, View view) {
        this.a.b = 0;
    }

    @Override
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        y8a y8aVar = this.b;
        khb khbVar = y8aVar.r;
        if (y8aVar.y <= 0 && i4 != 0 && i2 == 0) {
            float f = khbVar.f0;
            float f2 = i4 + f;
            if (f2 <= f) {
                f = f2;
            }
            y8aVar.setOffset(f);
            khbVar.f0 = f;
            ua8 currentPeerView = khbVar.o0.getCurrentPeerView();
            if (currentPeerView != null) {
                currentPeerView.invalidate();
            }
            zgb zgbVar = khbVar.w;
            if (zgbVar != null) {
                zgbVar.invalidate();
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
        y8a y8aVar = this.b;
        khb khbVar = y8aVar.r;
        if (y8aVar.y <= 0) {
            float f = khbVar.f0;
            float f2 = y8aVar.c;
            if (f < f2 && i2 > 0) {
                float f3 = f + i2;
                iArr[1] = i2;
                if (f3 <= f2) {
                    f2 = f3;
                }
                y8aVar.setOffset(f2);
                khbVar.f0 = f2;
                ua8 currentPeerView = khbVar.o0.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                }
                zgb zgbVar = khbVar.w;
                if (zgbVar != null) {
                    zgbVar.invalidate();
                }
            }
        }
    }

    @Override
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
