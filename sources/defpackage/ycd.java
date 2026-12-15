package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import java.util.List;
public final class ycd extends bdd {
    public static final PathInterpolator e = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);
    public static final vb4 f = new vb4((byte) 0);
    public static final DecelerateInterpolator g = new DecelerateInterpolator(1.5f);
    public static final AccelerateInterpolator h = new AccelerateInterpolator(1.5f);

    public static void e(View view, cdd cddVar) {
        pcd i = i(view);
        if (i != null) {
            i.b(cddVar);
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                e(viewGroup.getChildAt(i2), cddVar);
            }
        }
    }

    public static void f(View view, cdd cddVar, rdd rddVar, boolean z) {
        pcd i = i(view);
        if (i != null) {
            i.a = rddVar;
            if (!z) {
                i.c(cddVar);
                z = true;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                f(viewGroup.getChildAt(i2), cddVar, rddVar, z);
            }
        }
    }

    public static void g(View view, rdd rddVar, List list) {
        pcd i = i(view);
        if (i != null) {
            i.d(rddVar, list);
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                g(viewGroup.getChildAt(i2), rddVar, list);
            }
        }
    }

    public static void h(View view, cdd cddVar, hza hzaVar) {
        pcd i = i(view);
        if (i != null) {
            i.e(cddVar, hzaVar);
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                h(viewGroup.getChildAt(i2), cddVar, hzaVar);
            }
        }
    }

    public static pcd i(View view) {
        Object tag = view.getTag(2131296700);
        if (tag instanceof xcd) {
            return ((xcd) tag).a;
        }
        return null;
    }
}
