package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class xaa extends FrameLayout implements pp7 {
    public final e79 a;
    public final zaa b;

    public xaa(zaa zaaVar, Context context) {
        super(context);
        this.b = zaaVar;
        this.a = new e79((byte) 3);
    }

    @Override
    public final void k(int i, View view) {
        this.a.b = 0;
    }

    @Override
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        zaa zaaVar = this.b;
        ujb ujbVar = zaaVar.r;
        if (zaaVar.y <= 0 && i4 != 0 && i2 == 0) {
            float f = ujbVar.f0;
            float f2 = i4 + f;
            if (f2 <= f) {
                f = f2;
            }
            zaaVar.setOffset(f);
            ujbVar.f0 = f;
            wc8 currentPeerView = ujbVar.o0.getCurrentPeerView();
            if (currentPeerView != null) {
                currentPeerView.invalidate();
            }
            jjb jjbVar = ujbVar.w;
            if (jjbVar != null) {
                jjbVar.invalidate();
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
        zaa zaaVar = this.b;
        ujb ujbVar = zaaVar.r;
        if (zaaVar.y <= 0) {
            float f = ujbVar.f0;
            float f2 = zaaVar.c;
            if (f < f2 && i2 > 0) {
                float f3 = f + i2;
                iArr[1] = i2;
                if (f3 <= f2) {
                    f2 = f3;
                }
                zaaVar.setOffset(f2);
                ujbVar.f0 = f2;
                wc8 currentPeerView = ujbVar.o0.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                }
                jjb jjbVar = ujbVar.w;
                if (jjbVar != null) {
                    jjbVar.invalidate();
                }
            }
        }
    }

    @Override
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
