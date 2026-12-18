package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class zka extends FrameLayout implements vx7 {
    public final mg9 a;
    public final bla b;

    public zka(bla blaVar, Context context) {
        super(context);
        this.b = blaVar;
        this.a = new mg9((byte) 3);
    }

    @Override
    public final void k(int i, View view) {
        this.a.b = 0;
    }

    @Override
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        bla blaVar = this.b;
        kub kubVar = blaVar.r;
        if (blaVar.y <= 0 && i4 != 0 && i2 == 0) {
            float f = kubVar.i0;
            float f2 = i4 + f;
            if (f2 <= f) {
                f = f2;
            }
            blaVar.setOffset(f);
            kubVar.i0 = f;
            xl8 currentPeerView = kubVar.r0.getCurrentPeerView();
            if (currentPeerView != null) {
                currentPeerView.invalidate();
            }
            ztb ztbVar = kubVar.w;
            if (ztbVar != null) {
                ztbVar.invalidate();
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
        bla blaVar = this.b;
        kub kubVar = blaVar.r;
        if (blaVar.y <= 0) {
            float f = kubVar.i0;
            float f2 = blaVar.c;
            if (f < f2 && i2 > 0) {
                float f3 = f + i2;
                iArr[1] = i2;
                if (f3 <= f2) {
                    f2 = f3;
                }
                blaVar.setOffset(f2);
                kubVar.i0 = f2;
                xl8 currentPeerView = kubVar.r0.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                }
                ztb ztbVar = kubVar.w;
                if (ztbVar != null) {
                    ztbVar.invalidate();
                }
            }
        }
    }

    @Override
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
