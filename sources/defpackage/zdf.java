package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public abstract class zdf {
    public static esc a(View view, gsc gscVar) {
        esc escVar = gscVar.b;
        if (escVar != null) {
            return escVar;
        }
        View rootView = view.getRootView();
        if (view != rootView) {
            if (!(rootView instanceof ViewGroup)) {
                return null;
            }
            ViewGroup viewGroup = (ViewGroup) rootView;
            esc escVar2 = (esc) viewGroup.getTag(2131296698);
            if (escVar2 == null) {
                ls1 ls1Var = new ls1(viewGroup.getContext());
                esc escVar3 = new esc(ls1Var);
                viewGroup.setTag(2131296698, escVar3);
                if (viewGroup instanceof FrameLayout) {
                    viewGroup.addView(ls1Var, new FrameLayout.LayoutParams(1, 1, 17));
                } else {
                    viewGroup.addView(ls1Var, new ViewGroup.LayoutParams(1, 1));
                }
                escVar2 = escVar3;
            }
            gscVar.b = escVar2;
            return escVar2;
        }
        hi6.j("Cannot add OnPostDrawListener to root view");
        return null;
    }
}
