package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class z4d implements View.OnAttachStateChangeListener {
    @Override
    public final void onViewAttachedToWindow(View view) {
        y4d a;
        a5d a5dVar = (a5d) view.getTag(2131296699);
        if (a5dVar != null && (a = lrf.a(view, a5dVar)) != null) {
            ArrayList arrayList = a5dVar.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((hq9) a.a.c).add((ca5) obj);
            }
        }
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        y4d y4dVar;
        a5d a5dVar = (a5d) view.getTag(2131296699);
        if (a5dVar != null && (y4dVar = a5dVar.b) != null) {
            ArrayList arrayList = a5dVar.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((hq9) y4dVar.a.c).remove((ca5) obj);
            }
            a5dVar.b = null;
        }
    }
}
