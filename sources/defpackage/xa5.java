package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class xa5 extends yc9 {
    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, ld9 ld9Var) {
        RecyclerView.S(view);
        if (!dd5.q5) {
            rect.set(ol.M(4.0f), 0, ol.M(4.0f), 0);
        } else {
            rect.set(0, ol.M(4.0f), 0, ol.M(4.0f));
        }
    }
}
