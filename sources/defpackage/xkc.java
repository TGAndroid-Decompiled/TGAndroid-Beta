package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class xkc implements View.OnAttachStateChangeListener {
    @Override
    public final void onViewAttachedToWindow(View view) {
        wkc a;
        ykc ykcVar = (ykc) view.getTag(2131296699);
        if (ykcVar != null && (a = x5f.a(view, ykcVar)) != null) {
            ArrayList arrayList = ykcVar.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((jb9) a.a.b).add((f05) obj);
            }
        }
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        wkc wkcVar;
        ykc ykcVar = (ykc) view.getTag(2131296699);
        if (ykcVar != null && (wkcVar = ykcVar.b) != null) {
            ArrayList arrayList = ykcVar.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((jb9) wkcVar.a.b).remove((f05) obj);
            }
            ykcVar.b = null;
        }
    }
}
