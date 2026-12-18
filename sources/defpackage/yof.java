package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public abstract class yof {
    public static o2d a(View view, q2d q2dVar) {
        o2d o2dVar = q2dVar.b;
        if (o2dVar != null) {
            return o2dVar;
        }
        View rootView = view.getRootView();
        if (view != rootView) {
            if (!(rootView instanceof ViewGroup)) {
                return null;
            }
            ViewGroup viewGroup = (ViewGroup) rootView;
            o2d o2dVar2 = (o2d) viewGroup.getTag(2131296698);
            if (o2dVar2 == null) {
                dt1 dt1Var = new dt1(viewGroup.getContext());
                o2d o2dVar3 = new o2d(dt1Var);
                viewGroup.setTag(2131296698, o2dVar3);
                if (viewGroup instanceof FrameLayout) {
                    viewGroup.addView(dt1Var, new FrameLayout.LayoutParams(1, 1, 17));
                } else {
                    viewGroup.addView(dt1Var, new ViewGroup.LayoutParams(1, 1));
                }
                o2dVar2 = o2dVar3;
            }
            q2dVar.b = o2dVar2;
            return o2dVar2;
        }
        nn6.k("Cannot add OnPostDrawListener to root view");
        return null;
    }
}
