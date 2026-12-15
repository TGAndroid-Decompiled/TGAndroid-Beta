package defpackage;

import android.view.KeyEvent;
import android.view.View;
import org.telegram.ui.o;
public final class wt implements sm8, qf9, m8 {
    public final o a;

    public wt(o oVar) {
        this.a = oVar;
    }

    @Override
    public final void b(float[] fArr) {
        o oVar = this.a;
        fArr[0] = oVar.K0;
        fArr[1] = oVar.v0[0].b.getMeasuredHeight();
    }

    @Override
    public final boolean c(int i, View view) {
        if (view instanceof fw) {
            wx wxVar = ((fw) view).n;
            this.a.X(wxVar.a.articles.get(wxVar.b).url);
            return true;
        }
        return false;
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        o oVar;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (oVar = this.a).I) != null && o8Var.isShowing()) {
            oVar.I.d(true);
        }
    }
}
