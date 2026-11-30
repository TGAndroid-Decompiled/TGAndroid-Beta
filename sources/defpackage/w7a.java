package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class w7a extends FrameLayout implements on7 {
    public final a49 a;
    public final y7a b;

    public w7a(y7a y7aVar, Context context) {
        super(context);
        this.b = y7aVar;
        this.a = new a49((byte) 3);
    }

    @Override
    public final void k(int i, View view) {
        this.a.b = 0;
    }

    @Override
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        y7a y7aVar = this.b;
        jgb jgbVar = y7aVar.r;
        if (y7aVar.y <= 0 && i4 != 0 && i2 == 0) {
            float f = jgbVar.f0;
            float f2 = i4 + f;
            if (f2 <= f) {
                f = f2;
            }
            y7aVar.setOffset(f);
            jgbVar.f0 = f;
            t98 currentPeerView = jgbVar.o0.getCurrentPeerView();
            if (currentPeerView != null) {
                currentPeerView.invalidate();
            }
            yfb yfbVar = jgbVar.w;
            if (yfbVar != null) {
                yfbVar.invalidate();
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
        y7a y7aVar = this.b;
        jgb jgbVar = y7aVar.r;
        if (y7aVar.y <= 0) {
            float f = jgbVar.f0;
            float f2 = y7aVar.c;
            if (f < f2 && i2 > 0) {
                float f3 = f + i2;
                iArr[1] = i2;
                if (f3 <= f2) {
                    f2 = f3;
                }
                y7aVar.setOffset(f2);
                jgbVar.f0 = f2;
                t98 currentPeerView = jgbVar.o0.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                }
                yfb yfbVar = jgbVar.w;
                if (yfbVar != null) {
                    yfbVar.invalidate();
                }
            }
        }
    }

    @Override
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
