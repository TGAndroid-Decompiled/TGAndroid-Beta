package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.tgnet.tl.TL_stars;
public final class y1b extends AnimatorListenerAdapter {
    public final z1b a;

    public y1b(z1b z1bVar) {
        this.a = z1bVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        z1b z1bVar = this.a;
        yma ymaVar = z1bVar.p0;
        z1bVar.z0 = z1bVar.y0;
        z1bVar.d(z1bVar.b0);
        TL_stars.starGiftAttributeModel[] stargiftattributemodelArr = z1bVar.e;
        int i = 2 - z1bVar.y0;
        stargiftattributemodelArr[i] = (TL_stars.starGiftAttributeModel) z1bVar.d0.f;
        t6b.e1(z1bVar.d[i].getImageReceiver(), stargiftattributemodelArr[2 - z1bVar.y0].document, 160);
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) z1bVar.e0.f;
        if (stargiftattributepattern != null) {
            em l = em.l(nic.t0, 7, stargiftattributepattern.document);
            l.m = true;
            l.u();
        }
        pl.r(ymaVar);
        pl.f3(ymaVar, 2500L);
    }
}
