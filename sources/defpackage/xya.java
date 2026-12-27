package defpackage;

import android.content.Context;
import android.graphics.Rect;
public final class xya extends tc9 {
    public final s1b y;

    public xya(s1b s1bVar, Context context, bpb bpbVar, wya wyaVar, krd krdVar) {
        super(context, bpbVar, wyaVar, krdVar);
        this.y = s1bVar;
    }

    @Override
    public final void c() {
        bza bzaVar;
        Rect rect = this.w;
        rect.set(0, 0, getMeasuredWidth(), (int) getVisualHeight());
        setClipBounds(rect);
        invalidate();
        s1b s1bVar = this.y;
        o0b[] o0bVarArr = s1bVar.b0;
        if (o0bVarArr != null) {
            for (o0b o0bVar : o0bVarArr) {
                if (o0bVar != null && (bzaVar = o0bVar.h) != null) {
                    int paddingTop = bzaVar.getPaddingTop();
                    bza bzaVar2 = o0bVar.h;
                    int paddingLeft = bzaVar2.getPaddingLeft();
                    int U = s1bVar.U(o0bVar.y);
                    int paddingRight = o0bVar.h.getPaddingRight();
                    bza bzaVar3 = o0bVar.h;
                    int T = s1bVar.T(s1bVar.y0());
                    bzaVar3.l3 = T;
                    bzaVar2.setPadding(paddingLeft, U, paddingRight, T);
                    int paddingTop2 = paddingTop - o0bVar.h.getPaddingTop();
                    if (paddingTop2 != 0) {
                        an.K(o0bVar.h, new bya(o0bVar, paddingTop2, (byte) 2));
                    }
                }
                if (o0bVar != null && o0bVar.n != null) {
                    s1bVar.N1(o0bVar);
                }
            }
        }
        cq3 cq3Var = s1bVar.G0;
        if (cq3Var != null) {
            cq3Var.setTranslationY(s1bVar.B1);
        }
    }
}
