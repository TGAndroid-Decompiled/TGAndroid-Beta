package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public abstract class x5f {
    public static wkc a(View view, ykc ykcVar) {
        wkc wkcVar = ykcVar.b;
        if (wkcVar != null) {
            return wkcVar;
        }
        View rootView = view.getRootView();
        if (view != rootView) {
            if (!(rootView instanceof ViewGroup)) {
                return null;
            }
            ViewGroup viewGroup = (ViewGroup) rootView;
            wkc wkcVar2 = (wkc) viewGroup.getTag(2131296698);
            if (wkcVar2 == null) {
                zc zcVar = new zc(viewGroup.getContext());
                wkc wkcVar3 = new wkc(zcVar);
                viewGroup.setTag(2131296698, wkcVar3);
                if (viewGroup instanceof FrameLayout) {
                    viewGroup.addView(zcVar, new FrameLayout.LayoutParams(1, 1, 17));
                } else {
                    viewGroup.addView(zcVar, new ViewGroup.LayoutParams(1, 1));
                }
                wkcVar2 = wkcVar3;
            }
            ykcVar.b = wkcVar2;
            return wkcVar2;
        }
        no5.i("Cannot add OnPostDrawListener to root view");
        return null;
    }
}
