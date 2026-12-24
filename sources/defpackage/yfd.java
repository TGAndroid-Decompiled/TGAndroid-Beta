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
public class yfd {
    public static final RectF e = new RectF();
    public static final Rect f = new Rect();
    public bhd a;
    public final FrameLayout b;
    public int c;
    public final oj9 d = new oj9(0, false);

    public yfd(FrameLayout frameLayout) {
        this.b = frameLayout;
        WeakHashMap weakHashMap = cvc.a;
        if (Build.VERSION.SDK_INT >= 30) {
            kgd.g(frameLayout, this);
            return;
        }
        PathInterpolator pathInterpolator = igd.e;
        View.OnApplyWindowInsetsListener hgdVar = new hgd(frameLayout, this);
        frameLayout.setTag(2131296700, hgdVar);
        if (frameLayout.getTag(2131296688) == null && frameLayout.getTag(2131296689) == null) {
            frameLayout.setOnApplyWindowInsetsListener(hgdVar);
        }
    }

    public static bhd a(bhd bhdVar, View view, View view2) {
        if (view != null && view2 != null && bhdVar != null) {
            RectF rectF = e;
            if (rwc.c(view, view2, rectF)) {
                Rect rect = f;
                rectF.round(rect);
                int i = rect.left;
                int i2 = rect.top;
                int width = view2.getWidth() - rect.right;
                int height = view2.getHeight() - rect.bottom;
                if (i == 0 && i2 == 0 && width == 0 && height == 0) {
                    return bhdVar;
                }
                return bhdVar.a.m(Math.max(0, i), Math.max(0, i2), Math.max(0, width), Math.max(0, height));
            }
            return null;
        }
        return null;
    }

    public void b(mgd mgdVar) {
        int i = this.c;
        if (i != 0) {
            int i2 = i - 1;
            this.c = i2;
            if (i2 == 0) {
                Iterator it = this.d.iterator();
                while (it.hasNext()) {
                    ((xfd) it.next()).P();
                }
            }
        }
    }

    public final void d(bhd bhdVar, List list) {
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            i |= ((mgd) it.next()).a.c();
        }
        if (q7e.a(i, 8)) {
            Iterator it2 = this.d.iterator();
            while (it2.hasNext()) {
                xfd xfdVar = (xfd) it2.next();
                bhd a = a(bhdVar, xfdVar.R(), this.b);
                if (a != null) {
                    xfdVar.p(a);
                }
            }
        }
    }

    public awb e(mgd mgdVar, awb awbVar) {
        if (this.c == 0) {
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                ((xfd) it.next()).w();
            }
        }
        this.c++;
        return awbVar;
    }

    public void c(mgd mgdVar) {
    }
}
