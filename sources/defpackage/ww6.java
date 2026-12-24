package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;
public final class ww6 extends yg0 {
    public final h8c K;
    public final yw6 L;

    public ww6(yw6 yw6Var, Context context, h8c h8cVar) {
        super(context);
        this.L = yw6Var;
        this.K = h8cVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        yw6 yw6Var = this.L;
        hqb hqbVar = yw6Var.R;
        if (yw6Var.r != null) {
            float M2 = cn.M(1.0f);
            hqbVar.F.set(M2, M2, getMeasuredWidth() - M, getMeasuredHeight() - M);
            hqbVar.a = false;
            hqbVar.b = false;
            hqbVar.v = true;
            hqbVar.o = false;
            hqbVar.J = this.K;
            TL_stories.StoryItem storyItem = yw6Var.r;
            hqbVar.d = storyItem;
            kqb.h(storyItem.dialogId, canvas, this.a, hqbVar);
            return;
        }
        super.onDraw(canvas);
    }
}
