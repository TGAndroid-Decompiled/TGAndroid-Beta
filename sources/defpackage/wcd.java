package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import java.util.List;
public final class wcd extends zcd {
    public static final PathInterpolator e = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);
    public static final vb4 f = new vb4((byte) 0);
    public static final DecelerateInterpolator g = new DecelerateInterpolator(1.5f);
    public static final AccelerateInterpolator h = new AccelerateInterpolator(1.5f);

    public static void e(View view, add addVar) {
        ncd i = i(view);
        if (i != null) {
            i.b(addVar);
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                e(viewGroup.getChildAt(i2), addVar);
            }
        }
    }

    public static void f(View view, add addVar, pdd pddVar, boolean z) {
        ncd i = i(view);
        if (i != null) {
            i.a = pddVar;
            if (!z) {
                i.c(addVar);
                z = true;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                f(viewGroup.getChildAt(i2), addVar, pddVar, z);
            }
        }
    }

    public static void g(View view, pdd pddVar, List list) {
        ncd i = i(view);
        if (i != null) {
            i.d(pddVar, list);
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                g(viewGroup.getChildAt(i2), pddVar, list);
            }
        }
    }

    public static void h(View view, add addVar, fza fzaVar) {
        ncd i = i(view);
        if (i != null) {
            i.e(addVar, fzaVar);
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                h(viewGroup.getChildAt(i2), addVar, fzaVar);
            }
        }
    }

    public static ncd i(View view) {
        Object tag = view.getTag(2131296700);
        if (tag instanceof vcd) {
            return ((vcd) tag).a;
        }
        return null;
    }
}
