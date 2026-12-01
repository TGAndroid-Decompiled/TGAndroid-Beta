package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class xmc implements View.OnAttachStateChangeListener {
    @Override
    public final void onViewAttachedToWindow(View view) {
        wmc a;
        ymc ymcVar = (ymc) view.getTag(2131296699);
        if (ymcVar != null && (a = j8f.a(view, ymcVar)) != null) {
            ArrayList arrayList = ymcVar.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((kd9) a.a.b).add((b15) obj);
            }
        }
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        wmc wmcVar;
        ymc ymcVar = (ymc) view.getTag(2131296699);
        if (ymcVar != null && (wmcVar = ymcVar.b) != null) {
            ArrayList arrayList = ymcVar.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((kd9) wmcVar.a.b).remove((b15) obj);
            }
            ymcVar.b = null;
        }
    }
}
