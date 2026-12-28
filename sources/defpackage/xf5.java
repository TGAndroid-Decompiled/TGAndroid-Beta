package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class xf5 implements nu5 {
    public float a;
    public TLRPC.FileLocation b;
    public TLRPC.FileLocation c;
    public yt5 d;
    public final long e;
    public final mg5 f;

    public xf5(mg5 mg5Var, long j) {
        this.f = mg5Var;
        this.e = j;
    }

    @Override
    public final boolean B() {
        return false;
    }

    @Override
    public final void N(float f) {
        this.f.k1.O(this.d, f);
        a(f);
    }

    public final void a(float f) {
        this.a = f;
        qx qxVar = this.f.I1;
        if (qxVar != null) {
            for (int i = 0; i < qxVar.getChildCount(); i++) {
                View childAt = qxVar.getChildAt(i);
                if (childAt instanceof si5) {
                    si5 si5Var = (si5) childAt;
                    if (si5Var.c()) {
                        oi5 oi5Var = si5Var.y;
                        oi5Var.setProgress(f);
                        if (f < 1.0f) {
                            nm.Y3(oi5Var, true, 1.0f, true, true);
                        } else {
                            nm.Y3(oi5Var, false, 1.0f, true, true);
                        }
                    }
                }
            }
        }
    }

    @Override
    public final boolean d() {
        return true;
    }

    @Override
    public final ol8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final void p(p3c p3cVar, p3c p3cVar2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        nm.h3(new kj1(this, p3cVar, p3cVar2, videoSize, d, str, photoSize2, photoSize));
    }

    @Override
    public final void c0() {
    }

    @Override
    public final void V(boolean z, boolean z2) {
    }
}
