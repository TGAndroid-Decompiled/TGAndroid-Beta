package defpackage;

import android.view.KeyEvent;
import android.view.View;
import org.telegram.ui.o;
public final class yt implements ot8, rm9, m8 {
    public final o a;

    public yt(o oVar) {
        this.a = oVar;
    }

    @Override
    public final void b(float[] fArr) {
        o oVar = this.a;
        fArr[0] = oVar.N0;
        fArr[1] = oVar.y0[0].b.getMeasuredHeight();
    }

    @Override
    public final boolean d(int i, View view) {
        if (view instanceof hw) {
            yx yxVar = ((hw) view).n;
            this.a.X(yxVar.a.articles.get(yxVar.b).url);
            return true;
        }
        return false;
    }

    @Override
    public final void o(KeyEvent keyEvent) {
        o oVar;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (oVar = this.a).L) != null && o8Var.isShowing()) {
            oVar.L.d(true);
        }
    }
}
