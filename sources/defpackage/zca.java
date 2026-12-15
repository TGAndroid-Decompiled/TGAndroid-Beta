package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class zca extends FrameLayout implements mr7 {
    public final l99 a;
    public final bda b;

    public zca(bda bdaVar, Context context) {
        super(context);
        this.b = bdaVar;
        this.a = new l99((byte) 3);
    }

    @Override
    public final void k(int i, View view) {
        this.a.b = 0;
    }

    @Override
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        bda bdaVar = this.b;
        gmb gmbVar = bdaVar.r;
        if (bdaVar.y <= 0 && i4 != 0 && i2 == 0) {
            float f = gmbVar.f0;
            float f2 = i4 + f;
            if (f2 <= f) {
                f = f2;
            }
            bdaVar.setOffset(f);
            gmbVar.f0 = f;
            bf8 currentPeerView = gmbVar.o0.getCurrentPeerView();
            if (currentPeerView != null) {
                currentPeerView.invalidate();
            }
            vlb vlbVar = gmbVar.w;
            if (vlbVar != null) {
                vlbVar.invalidate();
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
        bda bdaVar = this.b;
        gmb gmbVar = bdaVar.r;
        if (bdaVar.y <= 0) {
            float f = gmbVar.f0;
            float f2 = bdaVar.c;
            if (f < f2 && i2 > 0) {
                float f3 = f + i2;
                iArr[1] = i2;
                if (f3 <= f2) {
                    f2 = f3;
                }
                bdaVar.setOffset(f2);
                gmbVar.f0 = f2;
                bf8 currentPeerView = gmbVar.o0.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                }
                vlb vlbVar = gmbVar.w;
                if (vlbVar != null) {
                    vlbVar.invalidate();
                }
            }
        }
    }

    @Override
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
