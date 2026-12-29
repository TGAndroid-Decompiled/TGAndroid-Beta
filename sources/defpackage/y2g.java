package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
public class y2g {
    public static final RectF e = new RectF();
    public static final Rect f = new Rect();
    public b4g a;
    public final FrameLayout b;
    public int c;
    public final oi9 d = new oi9(0, false);

    public y2g(FrameLayout frameLayout) {
        this.b = frameLayout;
        WeakHashMap weakHashMap = cif.a;
        if (Build.VERSION.SDK_INT >= 30) {
            k3g.g(frameLayout, this);
            return;
        }
        PathInterpolator pathInterpolator = h3g.e;
        View.OnApplyWindowInsetsListener g3gVar = new g3g(frameLayout, this);
        frameLayout.setTag(2131296700, g3gVar);
        if (frameLayout.getTag(2131296688) == null && frameLayout.getTag(2131296689) == null) {
            frameLayout.setOnApplyWindowInsetsListener(g3gVar);
        }
    }

    public static b4g a(b4g b4gVar, View view, View view2) {
        if (view != null && view2 != null && b4gVar != null) {
            RectF rectF = e;
            if (tjf.c(view, view2, rectF)) {
                Rect rect = f;
                rectF.round(rect);
                int i = rect.left;
                int i2 = rect.top;
                int width = view2.getWidth() - rect.right;
                int height = view2.getHeight() - rect.bottom;
                if (i == 0 && i2 == 0 && width == 0 && height == 0) {
                    return b4gVar;
                }
                return b4gVar.a.m(Math.max(0, i), Math.max(0, i2), Math.max(0, width), Math.max(0, height));
            }
            return null;
        }
        return null;
    }

    public void b(m3g m3gVar) {
        int i = this.c;
        if (i != 0) {
            int i2 = i - 1;
            this.c = i2;
            if (i2 == 0) {
                Iterator it = this.d.iterator();
                while (it.hasNext()) {
                    ((x2g) it.next()).X();
                }
            }
        }
    }

    public final void d(b4g b4gVar, List list) {
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            i |= ((m3g) it.next()).a.c();
        }
        if (uvg.a(i, 8)) {
            Iterator it2 = this.d.iterator();
            while (it2.hasNext()) {
                x2g x2gVar = (x2g) it2.next();
                b4g a = a(b4gVar, x2gVar.Z(), this.b);
                if (a != null) {
                    x2gVar.r(a);
                }
            }
        }
    }

    public ul9 e(m3g m3gVar, ul9 ul9Var) {
        if (this.c == 0) {
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                ((x2g) it.next()).z();
            }
        }
        this.c++;
        return ul9Var;
    }

    public void c(m3g m3gVar) {
    }
}
