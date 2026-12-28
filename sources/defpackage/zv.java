package defpackage;

import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;
import org.telegram.messenger.a;
import org.telegram.ui.h;
import org.telegram.ui.l;
public final class zv implements xvf {
    public final h a;

    public zv(h hVar) {
        this.a = hVar;
    }

    @Override
    public final TextureView b(View view, boolean z, float f, int i, boolean z2) {
        h hVar = this.a;
        l lVar = hVar.y;
        if (z) {
            lVar.V.addView(lVar.U, nqh.c(-1.0f, -1));
            lVar.V.setVisibility(0);
            lVar.V.a(f, i);
            lVar.J0 = hVar.b;
            lVar.T.addView(view, nqh.c(-1.0f, -1));
            lVar.T.setVisibility(0);
        } else {
            lVar.V.removeView(lVar.U);
            lVar.J0 = null;
            lVar.V.setVisibility(8);
            lVar.T.setVisibility(4);
        }
        return lVar.U;
    }

    @Override
    public final void d(float f) {
        this.a.y.V.a(f, 0);
    }

    @Override
    public final void e() {
        this.a.a.setVisibility(0);
        this.a.b.setVisibility(4);
        this.a.b.g(null, null, null, null, false);
        HashMap hashMap = new HashMap();
        hashMap.put("Referer", a.b.getPackageName());
        h hVar = this.a;
        hVar.a.loadUrl(hVar.w.url, hashMap);
    }

    @Override
    public final TextureView f(View view, boolean z, int i, int i2, boolean z2) {
        return null;
    }

    @Override
    public final void g(awf awfVar, boolean z) {
        l lVar = this.a.y;
        if (z) {
            awf awfVar2 = lVar.I0;
            if (awfVar2 != null && awfVar2 != awfVar) {
                awfVar2.a.f0();
                awfVar2.n();
                awfVar2.j0.d(true, true);
            }
            lVar.I0 = awfVar;
            try {
                lVar.P.getWindow().addFlags(128);
                return;
            } catch (Exception e) {
                tg4.g(e, true);
                return;
            }
        }
        if (lVar.I0 == awfVar) {
            lVar.I0 = null;
        }
        try {
            lVar.P.getWindow().clearFlags(128);
        } catch (Exception e2) {
            tg4.g(e2, true);
        }
    }

    @Override
    public final ViewGroup h() {
        return null;
    }

    @Override
    public final boolean i() {
        return false;
    }

    @Override
    public final void c() {
    }

    @Override
    public final void a(boolean z, svf svfVar, float f, boolean z2) {
    }
}
