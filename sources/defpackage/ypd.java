package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import java.util.List;
public final class ypd extends bqd {
    public static final PathInterpolator e = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);
    public static final mg4 f = new mg4((byte) 0);
    public static final DecelerateInterpolator g = new DecelerateInterpolator(1.5f);
    public static final AccelerateInterpolator h = new AccelerateInterpolator(1.5f);

    public static void e(View view, cqd cqdVar) {
        ppd i = i(view);
        if (i != null) {
            i.b(cqdVar);
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                e(viewGroup.getChildAt(i2), cqdVar);
            }
        }
    }

    public static void f(View view, cqd cqdVar, rqd rqdVar, boolean z) {
        ppd i = i(view);
        if (i != null) {
            i.a = rqdVar;
            if (!z) {
                i.c(cqdVar);
                z = true;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                f(viewGroup.getChildAt(i2), cqdVar, rqdVar, z);
            }
        }
    }

    public static void g(View view, rqd rqdVar, List list) {
        ppd i = i(view);
        if (i != null) {
            i.d(rqdVar, list);
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                g(viewGroup.getChildAt(i2), rqdVar, list);
            }
        }
    }

    public static void h(View view, cqd cqdVar, e6b e6bVar) {
        ppd i = i(view);
        if (i != null) {
            i.e(cqdVar, e6bVar);
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                h(viewGroup.getChildAt(i2), cqdVar, e6bVar);
            }
        }
    }

    public static ppd i(View view) {
        Object tag = view.getTag(2131296700);
        if (tag instanceof xpd) {
            return ((xpd) tag).a;
        }
        return null;
    }
}
