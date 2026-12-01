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
public class z6d {
    public static final RectF e = new RectF();
    public static final Rect f = new Rect();
    public b8d a;
    public final FrameLayout b;
    public int c;
    public final hd9 d = new hd9(0, false);

    public z6d(FrameLayout frameLayout) {
        this.b = frameLayout;
        WeakHashMap weakHashMap = imc.a;
        if (Build.VERSION.SDK_INT >= 30) {
            k7d.g(frameLayout, this);
            return;
        }
        PathInterpolator pathInterpolator = i7d.e;
        View.OnApplyWindowInsetsListener h7dVar = new h7d(frameLayout, this);
        frameLayout.setTag(2131296700, h7dVar);
        if (frameLayout.getTag(2131296688) == null && frameLayout.getTag(2131296689) == null) {
            frameLayout.setOnApplyWindowInsetsListener(h7dVar);
        }
    }

    public static b8d a(b8d b8dVar, View view, View view2) {
        if (view != null && view2 != null && b8dVar != null) {
            RectF rectF = e;
            if (xnc.c(view, view2, rectF)) {
                Rect rect = f;
                rectF.round(rect);
                int i = rect.left;
                int i2 = rect.top;
                int width = view2.getWidth() - rect.right;
                int height = view2.getHeight() - rect.bottom;
                if (i == 0 && i2 == 0 && width == 0 && height == 0) {
                    return b8dVar;
                }
                return b8dVar.a.m(Math.max(0, i), Math.max(0, i2), Math.max(0, width), Math.max(0, height));
            }
            return null;
        }
        return null;
    }

    public void b(m7d m7dVar) {
        int i = this.c;
        if (i != 0) {
            int i2 = i - 1;
            this.c = i2;
            if (i2 == 0) {
                Iterator it = this.d.iterator();
                while (it.hasNext()) {
                    ((y6d) it.next()).P();
                }
            }
        }
    }

    public final void d(b8d b8dVar, List list) {
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            i |= ((m7d) it.next()).a.c();
        }
        if (xyd.a(i, 8)) {
            Iterator it2 = this.d.iterator();
            while (it2.hasNext()) {
                y6d y6dVar = (y6d) it2.next();
                b8d a = a(b8dVar, y6dVar.R(), this.b);
                if (a != null) {
                    y6dVar.o(a);
                }
            }
        }
    }

    public thb e(m7d m7dVar, thb thbVar) {
        if (this.c == 0) {
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                ((y6d) it.next()).w();
            }
        }
        this.c++;
        return thbVar;
    }

    public void c(m7d m7dVar) {
    }
}
