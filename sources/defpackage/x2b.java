package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.tgnet.tl.TL_stars;
public final class x2b extends AnimatorListenerAdapter {
    public final z2b a;

    public x2b(z2b z2bVar) {
        this.a = z2bVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        z2b z2bVar = this.a;
        jia jiaVar = z2bVar.q0;
        z2bVar.A0 = z2bVar.z0;
        z2bVar.d(z2bVar.c0);
        TL_stars.starGiftAttributeModel[] stargiftattributemodelArr = z2bVar.e;
        int i = 2 - z2bVar.z0;
        stargiftattributemodelArr[i] = (TL_stars.starGiftAttributeModel) z2bVar.e0.f;
        t7b.f1(z2bVar.d[i].getImageReceiver(), stargiftattributemodelArr[2 - z2bVar.z0].document, 160);
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) z2bVar.f0.f;
        if (stargiftattributepattern != null) {
            pm l = pm.l(djc.t0, 7, stargiftattributepattern.document);
            l.m = true;
            l.u();
        }
        am.r(jiaVar);
        am.g3(jiaVar, 2500L);
    }
}
