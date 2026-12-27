package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public abstract class xah {
    public static rah a;

    public static eoe a(View view, goe goeVar) {
        eoe eoeVar = goeVar.b;
        if (eoeVar != null) {
            return eoeVar;
        }
        View rootView = view.getRootView();
        if (view != rootView) {
            if (!(rootView instanceof ViewGroup)) {
                return null;
            }
            ViewGroup viewGroup = (ViewGroup) rootView;
            eoe eoeVar2 = (eoe) viewGroup.getTag(2131296698);
            if (eoeVar2 == null) {
                dd ddVar = new dd(viewGroup.getContext());
                eoe eoeVar3 = new eoe(ddVar);
                viewGroup.setTag(2131296698, eoeVar3);
                if (viewGroup instanceof FrameLayout) {
                    viewGroup.addView(ddVar, new FrameLayout.LayoutParams(1, 1, 17));
                } else {
                    viewGroup.addView(ddVar, new ViewGroup.LayoutParams(1, 1));
                }
                eoeVar2 = eoeVar3;
            }
            goeVar.b = eoeVar2;
            return eoeVar2;
        }
        po6.j("Cannot add OnPostDrawListener to root view");
        return null;
    }

    public static synchronized m9h b(b8h b8hVar) {
        m9h m9hVar;
        synchronized (xah.class) {
            rah rahVar = a;
            if (rahVar == null) {
                rahVar = new rah((byte) 0);
                a = rahVar;
            }
            m9hVar = (m9h) rahVar.c(b8hVar);
        }
        return m9hVar;
    }
}
