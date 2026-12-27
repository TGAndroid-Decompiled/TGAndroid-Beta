package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;
import org.telegram.ui.Components.UndoView;
public final class wcb extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public wcb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                zcb zcbVar = (zcb) obj;
                zcbVar.I = 1.0f;
                zcbVar.J = -1;
                ycb ycbVar = zcbVar.L;
                if (ycbVar != null && (z = ycbVar.l) && z) {
                    ycbVar.l = false;
                    ycbVar.b();
                }
                zcbVar.K = null;
                return;
            case 1:
                yk2 yk2Var = ((kib) obj).c;
                yk2Var.setScaleX(1.0f);
                yk2Var.setScaleY(1.0f);
                return;
            case 2:
                ((elb) obj).e0.setVisibility(8);
                return;
            case 3:
                bmb bmbVar = (bmb) obj;
                bmb.I1(bmbVar, ((Float) bmbVar.A3.getAnimatedValue()).floatValue());
                bmbVar.A3 = null;
                return;
            case 4:
                bob bobVar = (bob) obj;
                bobVar.v1.setVisibility(8);
                bobVar.y1.setImageDrawable(null);
                return;
            case 5:
                int i = 0;
                while (true) {
                    gf5[] gf5VarArr = (gf5[]) obj;
                    if (i < gf5VarArr.length) {
                        gf5 gf5Var = gf5VarArr[i];
                        if (gf5Var != null) {
                            gf5Var.c = false;
                        }
                        i++;
                    } else {
                        return;
                    }
                }
            case 6:
                super.onAnimationEnd(animator);
                ((lob) obj).L = null;
                return;
            case 7:
            default:
                super.onAnimationEnd(animator);
                return;
            case 8:
                pqb pqbVar = (pqb) obj;
                pqbVar.M = false;
                pqbVar.L = 0.0f;
                pqbVar.invalidate();
                pqbVar.requestLayout();
                pqbVar.O.requestLayout();
                return;
            case 9:
                ((ktb) obj).R = false;
                return;
            case 10:
                itb itbVar = (itb) obj;
                itbVar.setTranslationY(0.0f);
                itbVar.d = null;
                return;
            case 11:
                ((iyb) obj).e = false;
                return;
            case 12:
                ((eqd) obj).setVisibility(4);
                return;
            case 13:
                fsd fsdVar = (fsd) obj;
                if (fsdVar.J == animator) {
                    fsdVar.J = null;
                    fsdVar.x = null;
                    fsdVar.H = -1;
                    fsdVar.I = 1.0f;
                    fsdVar.getTextView().setAlpha(1.0f);
                    fsdVar.requestLayout();
                    fsdVar.invalidate();
                    return;
                }
                return;
            case 14:
                jud judVar = ((ytd) obj).a;
                if (!judVar.u1.a()) {
                    judVar.W1.setVisibility(8);
                    return;
                }
                return;
            case 15:
                super.onAnimationEnd(animator);
                ds3 ds3Var = (ds3) ((jb) obj).b;
                ((lud) ds3Var.b).getTransitionParams().e();
                ((lud) ds3Var.b).getTransitionParams().h = false;
                ((lud) ds3Var.b).getTransitionParams().N1 = 1.0f;
                return;
            case 16:
                ((n1e) obj).setVisibility(8);
                return;
            case 17:
                super.onAnimationEnd(animator);
                ((y1e) obj).d = null;
                return;
            case 18:
                super.onAnimationEnd(animator);
                ((s3e) obj).setScrollEnabled(true);
                return;
            case 19:
                dd ddVar = ((h5e) obj).f;
                ddVar.setScaleX(1.0f);
                ddVar.setScaleY(1.0f);
                ddVar.invalidate();
                return;
            case 20:
                l5e l5eVar = (l5e) obj;
                l5eVar.P = 1.0f;
                l5eVar.h.invalidate();
                return;
            case 21:
                ((m6e) obj).S = null;
                return;
            case 22:
                ((nae) obj).P = null;
                return;
            case 23:
                UndoView undoView = (UndoView) obj;
                undoView.setVisibility(4);
                undoView.setScaleX(1.0f);
                undoView.setScaleY(1.0f);
                undoView.setAlpha(1.0f);
                return;
            case 24:
                zee zeeVar = (zee) obj;
                if (zeeVar.a.getTag() == null) {
                    zeeVar.a.setVisibility(4);
                    return;
                }
                return;
            case 25:
                super.onAnimationEnd(animator);
                vge vgeVar = (vge) obj;
                vgeVar.b = 0.0f;
                vgeVar.setTranslationY(0.0f);
                vgeVar.a = null;
                return;
            case 26:
                che cheVar = (che) obj;
                cheVar.d = null;
                cheVar.a = null;
                cheVar.b = false;
                cheVar.f.c.setAllowDrawCursor(true);
                return;
            case 27:
                ime imeVar = (ime) ((rp2) obj).b;
                imeVar.N = true;
                imeVar.invalidate();
                return;
            case 28:
                epe epeVar = (epe) obj;
                epeVar.N = false;
                epeVar.setEnabled(true);
                dpe dpeVar = epeVar.H;
                if (dpeVar != null) {
                    dpeVar.a(1.0f);
                }
                epeVar.invalidate();
                return;
            case 29:
                upe upeVar = (upe) obj;
                upeVar.i = false;
                upeVar.l.setAlpha(35);
                upeVar.k.setAlpha(102);
                upeVar.j.setAlpha(35);
                upeVar.c();
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 7:
                super.onAnimationStart(animator);
                zv9 zv9Var = (zv9) this.b;
                qj9 qj9Var = ((qpb) ((ArrayList) zv9Var.d).get(zv9Var.c)).c;
                qj9Var.P = 2;
                qj9Var.start();
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
