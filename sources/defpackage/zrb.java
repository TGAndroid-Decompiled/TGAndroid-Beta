package defpackage;

import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.IdentityHashMap;
public final class zrb implements uu2 {
    public final IdentityHashMap a = new IdentityHashMap();
    public boolean b;
    public boolean c;
    public HashSet d;
    public boolean e;

    public final void a() {
        this.a.clear();
        this.d = null;
        this.e = false;
    }

    @Override
    public final void accept(Object obj) {
        b((View) obj);
    }

    public final void b(View view) {
        pa9 recycledViewPool;
        if (view != null && this.a.put(view, Boolean.TRUE) == null) {
            int i = 0;
            if (!this.c) {
                if (view instanceof tqb) {
                    try {
                        ((tqb) view).updateColors();
                    } catch (Exception e) {
                        fd4.g(e, true);
                    }
                }
                try {
                    asb.a0(view);
                } catch (Exception e2) {
                    fd4.g(e2, true);
                }
                Drawable background = view.getBackground();
                if (background instanceof tqb) {
                    try {
                        ((tqb) background).updateColors();
                    } catch (Exception e3) {
                        fd4.g(e3, true);
                    }
                    background.invalidateSelf();
                }
                Drawable foreground = view.getForeground();
                if (foreground instanceof tqb) {
                    try {
                        ((tqb) foreground).updateColors();
                    } catch (Exception e4) {
                        fd4.g(e4, true);
                    }
                    foreground.invalidateSelf();
                }
                view.invalidate();
            } else {
                HashSet hashSet = this.d;
                if (view instanceof tqb) {
                    ((tqb) view).addColorKeys(hashSet);
                }
                vrb o = asb.o(view, false);
                if (o != null) {
                    for (int i2 = 0; i2 < 6; i2++) {
                        urb urbVar = o.a[i2];
                        if (urbVar != null) {
                            asb.f(urbVar, hashSet);
                        }
                    }
                    if (o.b != null) {
                        for (int i3 = 0; i3 < o.b.size(); i3++) {
                            asb.f((urb) o.b.get(i3), hashSet);
                        }
                    }
                    if (o.c != null) {
                        for (int i4 = 0; i4 < o.c.size(); i4++) {
                            asb.f((urb) o.c.get(i4), hashSet);
                        }
                    }
                    urb urbVar2 = o.e;
                    if (urbVar2 != null) {
                        asb.f(urbVar2, hashSet);
                    }
                    urb urbVar3 = o.f;
                    if (urbVar3 != null) {
                        asb.f(urbVar3, hashSet);
                    }
                }
            }
            if (view instanceof RecyclerView) {
                RecyclerView recyclerView = (RecyclerView) view;
                boolean z = this.b;
                for (int i5 = 0; i5 < recyclerView.getChildCount(); i5++) {
                    b(recyclerView.getChildAt(i5));
                }
                for (int i6 = 0; i6 < recyclerView.getHiddenChildCount(); i6++) {
                    b(recyclerView.X(i6));
                }
                for (int i7 = 0; i7 < recyclerView.getAttachedScrapChildCount(); i7++) {
                    b(recyclerView.P(i7));
                }
                for (int i8 = 0; i8 < recyclerView.getCachedChildCount(); i8++) {
                    b(recyclerView.Q(i8));
                }
                if (z && (recycledViewPool = recyclerView.getRecycledViewPool()) != null) {
                    ArrayList arrayList = new ArrayList();
                    SparseArray sparseArray = recycledViewPool.a;
                    for (int i9 = 0; i9 < sparseArray.size(); i9++) {
                        ArrayList arrayList2 = ((oa9) sparseArray.valueAt(i9)).a;
                        for (int i10 = 0; i10 < arrayList2.size(); i10++) {
                            arrayList.add(((xa9) arrayList2.get(i10)).a);
                        }
                    }
                    while (i < arrayList.size()) {
                        b((View) arrayList.get(i));
                        i++;
                    }
                }
            } else if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                while (i < viewGroup.getChildCount()) {
                    b(viewGroup.getChildAt(i));
                    i++;
                }
            }
        }
    }
}
