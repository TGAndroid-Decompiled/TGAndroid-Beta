package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import java.util.List;
public final class zad extends cbd {
    public static final PathInterpolator e = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);
    public static final fb4 f = new fb4((byte) 0);
    public static final DecelerateInterpolator g = new DecelerateInterpolator(1.5f);
    public static final AccelerateInterpolator h = new AccelerateInterpolator(1.5f);

    public static void e(View view, dbd dbdVar) {
        qad i = i(view);
        if (i != null) {
            i.b(dbdVar);
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                e(viewGroup.getChildAt(i2), dbdVar);
            }
        }
    }

    public static void f(View view, dbd dbdVar, sbd sbdVar, boolean z) {
        qad i = i(view);
        if (i != null) {
            i.a = sbdVar;
            if (!z) {
                i.c(dbdVar);
                z = true;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                f(viewGroup.getChildAt(i2), dbdVar, sbdVar, z);
            }
        }
    }

    public static void g(View view, sbd sbdVar, List list) {
        qad i = i(view);
        if (i != null) {
            i.d(sbdVar, list);
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                g(viewGroup.getChildAt(i2), sbdVar, list);
            }
        }
    }

    public static void h(View view, dbd dbdVar, yxa yxaVar) {
        qad i = i(view);
        if (i != null) {
            i.e(dbdVar, yxaVar);
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                h(viewGroup.getChildAt(i2), dbdVar, yxaVar);
            }
        }
    }

    public static qad i(View view) {
        Object tag = view.getTag(2131296700);
        if (tag instanceof yad) {
            return ((yad) tag).a;
        }
        return null;
    }
}
