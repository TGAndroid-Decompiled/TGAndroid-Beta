package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class wnc implements View.OnAttachStateChangeListener {
    @Override
    public final void onViewAttachedToWindow(View view) {
        vnc a;
        xnc xncVar = (xnc) view.getTag(2131296699);
        if (xncVar != null && (a = j9f.a(view, xncVar)) != null) {
            ArrayList arrayList = xncVar.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((be9) a.a.b).add((w15) obj);
            }
        }
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        vnc vncVar;
        xnc xncVar = (xnc) view.getTag(2131296699);
        if (xncVar != null && (vncVar = xncVar.b) != null) {
            ArrayList arrayList = xncVar.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((be9) vncVar.a.b).remove((w15) obj);
            }
            xncVar.b = null;
        }
    }
}
