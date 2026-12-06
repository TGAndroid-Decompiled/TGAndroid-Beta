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
public class x9d {
    public static final RectF e = new RectF();
    public static final Rect f = new Rect();
    public zad a;
    public final FrameLayout b;
    public int c;
    public final qf9 d = new qf9(0, false);

    public x9d(FrameLayout frameLayout) {
        this.b = frameLayout;
        WeakHashMap weakHashMap = gpc.a;
        if (Build.VERSION.SDK_INT >= 30) {
            iad.g(frameLayout, this);
            return;
        }
        PathInterpolator pathInterpolator = gad.e;
        View.OnApplyWindowInsetsListener fadVar = new fad(frameLayout, this);
        frameLayout.setTag(2131296700, fadVar);
        if (frameLayout.getTag(2131296688) == null && frameLayout.getTag(2131296689) == null) {
            frameLayout.setOnApplyWindowInsetsListener(fadVar);
        }
    }

    public static zad a(zad zadVar, View view, View view2) {
        if (view != null && view2 != null && zadVar != null) {
            RectF rectF = e;
            if (wqc.c(view, view2, rectF)) {
                Rect rect = f;
                rectF.round(rect);
                int i = rect.left;
                int i2 = rect.top;
                int width = view2.getWidth() - rect.right;
                int height = view2.getHeight() - rect.bottom;
                if (i == 0 && i2 == 0 && width == 0 && height == 0) {
                    return zadVar;
                }
                return zadVar.a.m(Math.max(0, i), Math.max(0, i2), Math.max(0, width), Math.max(0, height));
            }
            return null;
        }
        return null;
    }

    public void b(kad kadVar) {
        int i = this.c;
        if (i != 0) {
            int i2 = i - 1;
            this.c = i2;
            if (i2 == 0) {
                Iterator it = this.d.iterator();
                while (it.hasNext()) {
                    ((w9d) it.next()).Q();
                }
            }
        }
    }

    public final void d(zad zadVar, List list) {
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            i |= ((kad) it.next()).a.c();
        }
        if (v1e.a(i, 8)) {
            Iterator it2 = this.d.iterator();
            while (it2.hasNext()) {
                w9d w9dVar = (w9d) it2.next();
                zad a = a(zadVar, w9dVar.S(), this.b);
                if (a != null) {
                    w9dVar.p(a);
                }
            }
        }
    }

    public cxa e(kad kadVar, cxa cxaVar) {
        if (this.c == 0) {
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                ((w9d) it.next()).x();
            }
        }
        this.c++;
        return cxaVar;
    }

    public void c(kad kadVar) {
    }
}
