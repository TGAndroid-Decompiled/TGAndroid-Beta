package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public abstract class xdf {
    public static csc a(View view, esc escVar) {
        csc cscVar = escVar.b;
        if (cscVar != null) {
            return cscVar;
        }
        View rootView = view.getRootView();
        if (view != rootView) {
            if (!(rootView instanceof ViewGroup)) {
                return null;
            }
            ViewGroup viewGroup = (ViewGroup) rootView;
            csc cscVar2 = (csc) viewGroup.getTag(2131296698);
            if (cscVar2 == null) {
                ls1 ls1Var = new ls1(viewGroup.getContext());
                csc cscVar3 = new csc(ls1Var);
                viewGroup.setTag(2131296698, cscVar3);
                if (viewGroup instanceof FrameLayout) {
                    viewGroup.addView(ls1Var, new FrameLayout.LayoutParams(1, 1, 17));
                } else {
                    viewGroup.addView(ls1Var, new ViewGroup.LayoutParams(1, 1));
                }
                cscVar2 = cscVar3;
            }
            escVar.b = cscVar2;
            return cscVar2;
        }
        gi6.j("Cannot add OnPostDrawListener to root view");
        return null;
    }
}
