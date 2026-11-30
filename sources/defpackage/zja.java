package defpackage;

import android.content.Context;
import android.graphics.Rect;
public final class zja extends vy8 {
    public final yma x;

    public zja(yma ymaVar, Context context, o9b o9bVar, yja yjaVar) {
        super(context, o9bVar, yjaVar);
        this.x = ymaVar;
    }

    @Override
    public final void b() {
        dka dkaVar;
        Rect rect = this.s;
        rect.set(0, 0, getMeasuredWidth(), (int) getVisualHeight());
        setClipBounds(rect);
        invalidate();
        yma ymaVar = this.x;
        tla[] tlaVarArr = ymaVar.n0;
        if (tlaVarArr != null) {
            for (tla tlaVar : tlaVarArr) {
                if (tlaVar != null && (dkaVar = tlaVar.h) != null) {
                    int paddingTop = dkaVar.getPaddingTop();
                    dka dkaVar2 = tlaVar.h;
                    int paddingLeft = dkaVar2.getPaddingLeft();
                    int T = ymaVar.T(tlaVar.F);
                    int paddingRight = tlaVar.h.getPaddingRight();
                    dka dkaVar3 = tlaVar.h;
                    int S = ymaVar.S(ymaVar.s0());
                    dkaVar3.i3 = S;
                    dkaVar2.setPadding(paddingLeft, T, paddingRight, S);
                    int paddingTop2 = paddingTop - tlaVar.h.getPaddingTop();
                    if (paddingTop2 != 0) {
                        hl.K(tlaVar.h, new bja(tlaVar, paddingTop2, (byte) 2));
                    }
                }
                if (tlaVar != null && tlaVar.s != null) {
                    ymaVar.I1(tlaVar);
                }
            }
        }
        jk3 jk3Var = ymaVar.S0;
        if (jk3Var != null) {
            jk3Var.setTranslationY(ymaVar.O1);
        }
    }
}
