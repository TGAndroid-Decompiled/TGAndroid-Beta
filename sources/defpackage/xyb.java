package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadioButton;
public abstract class xyb {
    public static final wyb a = new wyb();
    public static int b = 1;
    public static long c = -1;
    public static float d;

    public static void A(EditTextBoldCursor editTextBoldCursor, int i, rxb rxbVar) {
        l(editTextBoldCursor, 34, i, rxbVar);
    }

    public static void B(View view, Drawable drawable, tyb tybVar, rxb rxbVar) {
        view.setBackground(drawable);
        j(view, drawable, tybVar, null, rxbVar);
    }

    public static void C(TextView textView, int i, rxb rxbVar) {
        n(textView, 3, i, -1, 0, 0.0f, rxbVar);
    }

    public static void D(TextView textView, int i, rxb rxbVar) {
        n(textView, 1, i, -1, 0, 0.0f, rxbVar);
    }

    public static void E(EditTextBoldCursor editTextBoldCursor, int i) {
        D(editTextBoldCursor, i, null);
    }

    public static void F(EditTextBoldCursor editTextBoldCursor, int i, int i2, int i3, rxb rxbVar) {
        editTextBoldCursor.v(vxb.u0(i, rxbVar), vxb.u0(i2, rxbVar), vxb.u0(i3, rxbVar));
        T(editTextBoldCursor, 31, i, rxbVar).g = editTextBoldCursor.getLineColor();
        T(editTextBoldCursor, 32, i2, rxbVar).g = editTextBoldCursor.getActiveLineColor();
        T(editTextBoldCursor, 33, i3, rxbVar).g = editTextBoldCursor.getErrorLineColor();
    }

    public static void G(TextView textView, int i, rxb rxbVar) {
        n(textView, 2, i, -1, 0, 0.0f, rxbVar);
    }

    public static void H(RecyclerView recyclerView, int i, rxb rxbVar) {
        l(recyclerView, 21, i, rxbVar);
    }

    public static void I(int i, bf5 bf5Var) {
        l(bf5Var, 20, i, null);
    }

    public static void J(ag9 ag9Var, int i, rxb rxbVar) {
        l(ag9Var, 20, i, rxbVar);
    }

    public static tyb K(float f, int i) {
        return new tyb(i, -1, f, 2);
    }

    public static wyb L(boolean z, int i, HashSet hashSet) {
        wyb wybVar = a;
        if (wybVar.e) {
            wybVar = new wyb();
        }
        wybVar.e = true;
        wybVar.b = z;
        wybVar.c = i;
        wybVar.d = hashSet;
        wybVar.a.clear();
        return wybVar;
    }

    public static tyb M(int i) {
        return new tyb(i, -1, 0.0f, 0);
    }

    public static ryb N(View view, int i, int i2, int i3, int i4, float f, rxb rxbVar, int i5, PorterDuffColorFilter porterDuffColorFilter) {
        ryb[] rybVarArr = o(view, true).a;
        ryb rybVar = rybVarArr[i];
        if (rybVar == null) {
            rybVar = new ryb();
            rybVarArr[i] = rybVar;
        }
        ryb rybVar2 = rybVar;
        rybVar2.c(i2, i3, i4, f, rxbVar);
        rybVar2.g = i5;
        rybVar2.i = porterDuffColorFilter;
        return rybVar2;
    }

    public static void O(RadioButton radioButton, int i, int i2, rxb rxbVar) {
        radioButton.b(vxb.u0(i, rxbVar), vxb.u0(i2, rxbVar));
        l(radioButton, 23, i, rxbVar);
        l(radioButton, 24, i2, rxbVar);
    }

    public static int P(int i, int i2, int i3, float f, rxb rxbVar) {
        int u0 = vxb.u0(i, rxbVar);
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    if (i3 != 4) {
                        if (i3 != 5) {
                            return u0;
                        }
                        return nxb.b(u0);
                    }
                    return vxb.s(u0, vxb.u0(i2, rxbVar));
                }
                return hp2.f(f, u0, vxb.u0(i2, rxbVar));
            }
            return vxb.p1(f, u0);
        }
        return hp2.o(u0, (int) f);
    }

    public static void Q(View view, tv9 tv9Var, tyb tybVar, tyb tybVar2) {
        R(view, tv9Var, tybVar, tybVar2, null);
    }

    public static void R(View view, Drawable drawable, tyb tybVar, tyb tybVar2, rxb rxbVar) {
        view.setBackground(drawable);
        j(view, drawable, tybVar, tybVar2, rxbVar);
    }

    public static void S(View view, ryb rybVar, int i) {
        Drawable drawable;
        byte b2 = rybVar.l;
        boolean z = false;
        switch (b2) {
            case 1:
            case 2:
                if (view instanceof a) {
                    a aVar = (a) view;
                    if (b2 == 2) {
                        z = true;
                    }
                    aVar.L(i, z);
                    return;
                }
                return;
            case 3:
            case 4:
                if (view instanceof a) {
                    a aVar2 = (a) view;
                    if (b2 == 4) {
                        z = true;
                    }
                    aVar2.K(i, z);
                    return;
                }
                return;
            case 5:
                if (view instanceof a) {
                    ((a) view).setTitleColor(i);
                    return;
                }
                return;
            case 6:
                if (view instanceof a) {
                    ((a) view).setSubtitleColor(i);
                    return;
                }
                return;
            default:
                switch (b2) {
                    case 20:
                        if (view instanceof ag9) {
                            ((ag9) view).setSelectorDrawableColor(i);
                            return;
                        }
                        return;
                    case 21:
                        if (view instanceof RecyclerView) {
                            ((RecyclerView) view).setGlowColor(i);
                            return;
                        }
                        return;
                    case 22:
                        WeakReference weakReference = rybVar.j;
                        if (weakReference != null) {
                            drawable = (Drawable) weakReference.get();
                        } else {
                            drawable = null;
                        }
                        if (drawable != null && i != rybVar.g) {
                            drawable.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                            view.invalidate();
                            return;
                        }
                        return;
                    case 23:
                        if (view instanceof RadioButton) {
                            ((RadioButton) view).setBackgroundColor(i);
                            return;
                        }
                        return;
                    case 24:
                        if (view instanceof RadioButton) {
                            ((RadioButton) view).setCheckedColor(i);
                            return;
                        }
                        return;
                    default:
                        if (view instanceof EditTextBoldCursor) {
                            EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) view;
                            switch (b2) {
                                case 30:
                                    editTextBoldCursor.setCursorColor(i);
                                    return;
                                case 31:
                                    editTextBoldCursor.setLineColor(i);
                                    return;
                                case 32:
                                    editTextBoldCursor.setActiveLineColor(i);
                                    return;
                                case 33:
                                    editTextBoldCursor.setErrorLineColor(i);
                                    return;
                                case 34:
                                    editTextBoldCursor.setHintColor(i);
                                    return;
                                case 35:
                                    editTextBoldCursor.setHeaderHintColor(i);
                                    return;
                                case 36:
                                    editTextBoldCursor.setHandlesColor(i);
                                    return;
                                default:
                                    return;
                            }
                        }
                        return;
                }
        }
    }

    public static ryb T(View view, int i, int i2, rxb rxbVar) {
        ryb w = w(i, view);
        w.c(i2, -1, 0, 0.0f, rxbVar);
        w.n = null;
        w.o = null;
        w.m = true;
        return w;
    }

    public static void U(jo joVar, int i, rxb rxbVar) {
        m(joVar, i, -1, 0, 0.0f, rxbVar);
    }

    public static void V(sva svaVar, int i) {
        W(svaVar, i, null);
    }

    public static void W(sva svaVar, int i, rxb rxbVar) {
        m(svaVar, i, -1, 0, 0.0f, rxbVar);
    }

    public static void X(TextView textView, int i, rxb rxbVar) {
        m(textView, i, -1, 0, 0.0f, rxbVar);
    }

    public static void Y(TextView textView, tyb tybVar, rxb rxbVar) {
        m(textView, tybVar.a, tybVar.b, tybVar.c, tybVar.d, rxbVar);
    }

    public static void Z(View view, Context context, int i, int i2) {
        Drawable V0 = vxb.V0(context, i, vxb.u0(i2, null));
        view.setBackground(V0);
        if (V0 == null) {
            return;
        }
        ryb T = T(view, 22, i2, null);
        T.j = new WeakReference(V0);
        T.g = vxb.v0(null, i2, false);
    }

    public static void a(a aVar, int i, rxb rxbVar, boolean z) {
        int i2;
        if (z) {
            i2 = 4;
        } else {
            i2 = 3;
        }
        l(aVar, i2, i, rxbVar);
    }

    public static void a0(android.view.View r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xyb.a0(android.view.View):void");
    }

    public static void b(a aVar, int i, rxb rxbVar, boolean z) {
        int i2;
        if (z) {
            i2 = 2;
        } else {
            i2 = 1;
        }
        l(aVar, i2, i, rxbVar);
    }

    public static void b0(ActionBarLayout actionBarLayout, boolean z) {
        b++;
        wyb L = L(z, 0, null);
        try {
            List j = bm.j();
            if (j == null) {
                j = new ArrayList();
            }
            for (int i = 0; i < j.size(); i++) {
                L.b((View) j.get(i));
            }
            L.b(actionBarLayout);
        } finally {
            L.a();
        }
    }

    public static void c(me5 me5Var, int i) {
        l(me5Var, 5, i, null);
    }

    public static void c0(ViewGroup viewGroup, boolean z) {
        wyb L = L(z, 0, null);
        try {
            L.b(viewGroup);
        } finally {
            L.a();
        }
    }

    public static void d(a aVar, int i, rxb rxbVar) {
        l(aVar, 5, i, rxbVar);
    }

    public static tyb e(int i) {
        return new tyb(i, -1, 0.0f, 5);
    }

    public static void f(ryb rybVar, HashSet hashSet) {
        hashSet.add(Integer.valueOf(rybVar.a));
        int i = rybVar.b;
        if (i >= 0) {
            hashSet.add(Integer.valueOf(i));
        }
    }

    public static tyb g(int i, int i2) {
        return new tyb(i, -1, i2, 1);
    }

    public static void h(int i, rxb rxbVar, View view) {
        int P = P(i, -1, 0, 0.0f, rxbVar);
        view.setBackgroundColor(P);
        N(view, 4, i, -1, 0, 0.0f, rxbVar, P, null);
    }

    public static void i(View view, tyb tybVar, rxb rxbVar) {
        int i = tybVar.a;
        int i2 = tybVar.b;
        byte b2 = tybVar.c;
        float f = tybVar.d;
        int P = P(i, i2, b2, f, rxbVar);
        view.setBackgroundColor(P);
        N(view, 4, i, i2, b2, f, rxbVar, P, null);
    }

    public static void j(View view, Drawable drawable, tyb tybVar, tyb tybVar2, rxb rxbVar) {
        syb o = o(view, true);
        o.d = drawable;
        o.e = null;
        o.f = null;
        if (drawable != null) {
            if (tybVar != null) {
                ryb rybVar = new ryb();
                o.e = rybVar;
                rybVar.c(tybVar.a, tybVar.b, tybVar.c, tybVar.d, rxbVar);
                rybVar.g = t(drawable);
            }
            if (tybVar2 != null) {
                ryb rybVar2 = new ryb();
                o.f = rybVar2;
                rybVar2.c(tybVar2.a, tybVar2.b, tybVar2.c, tybVar2.d, rxbVar);
                rybVar2.g = rybVar2.b();
            }
        }
    }

    public static void k(View view, Drawable drawable, int i, int i2, int i3, float f, rxb rxbVar, PorterDuff.Mode mode) {
        int P = P(i, i2, i3, f, rxbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        drawable.setColorFilter(porterDuffColorFilter);
        if (view == null) {
            return;
        }
        boolean z = true;
        syb o = o(view, true);
        ArrayList arrayList = o.b;
        if (arrayList == null) {
            arrayList = new ArrayList(2);
            o.b = arrayList;
        }
        ryb rybVar = null;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ryb rybVar2 = (ryb) o.b.get(size);
            Drawable drawable2 = (Drawable) rybVar2.j.get();
            if (drawable2 == drawable) {
                rybVar = rybVar2;
            } else if (drawable2 == null || (!rybVar2.k && drawable2.getColorFilter() != rybVar2.i)) {
                o.b.remove(size);
            }
        }
        if (rybVar == null) {
            rybVar = new ryb();
            rybVar.j = new WeakReference(drawable);
            o.b.add(rybVar);
        }
        ryb rybVar3 = rybVar;
        rybVar3.c(i, i2, i3, f, rxbVar);
        rybVar3.g = P;
        rybVar3.i = porterDuffColorFilter;
        rybVar3.h = mode;
        if (drawable.getColorFilter() == porterDuffColorFilter) {
            z = false;
        }
        rybVar3.k = z;
    }

    public static void l(View view, int i, int i2, rxb rxbVar) {
        ryb T = T(view, i, i2, rxbVar);
        int b2 = T.b();
        S(view, T, b2);
        T.g = b2;
    }

    public static void m(View view, int i, int i2, int i3, float f, rxb rxbVar) {
        int P = P(i, i2, i3, f, rxbVar);
        if (view instanceof TextView) {
            ((TextView) view).setTextColor(P);
        } else if (view instanceof sva) {
            ((sva) view).setTextColor(P);
        } else {
            ((jo) view).setTextColor(P);
        }
        N(view, 0, i, i2, i3, f, rxbVar, P, null);
    }

    public static void n(TextView textView, int i, int i2, int i3, int i4, float f, rxb rxbVar) {
        int P = P(i2, i3, i4, f, rxbVar);
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    textView.setHighlightColor(P);
                }
            } else {
                textView.setLinkTextColor(P);
            }
        } else {
            textView.setHintTextColor(P);
        }
        N(textView, i, i2, i3, i4, f, rxbVar, P, null);
    }

    public static syb o(View view, boolean z) {
        Object tag = view.getTag(2131296711);
        if (tag instanceof syb) {
            return (syb) tag;
        }
        if (!z) {
            return null;
        }
        syb sybVar = new syb();
        view.setTag(2131296711, sybVar);
        return sybVar;
    }

    public static tyb p(int i, int i2) {
        return new tyb(i, i2, 0.0f, 4);
    }

    public static void q(View view) {
        if (view != null) {
            view.setTag(2131296711, null);
        }
    }

    public static HashSet r() {
        HashSet hashSet = new HashSet();
        wyb L = L(true, 1, hashSet);
        try {
            List j = bm.j();
            if (j == null) {
                j = new ArrayList();
            }
            for (int i = 0; i < j.size(); i++) {
                L.b((View) j.get(i));
            }
            return hashSet;
        } finally {
            L.a();
        }
    }

    public static void s(ImageView imageView, int i, rxb rxbVar, PorterDuff.Mode mode) {
        int P = P(i, -1, 0, 0.0f, rxbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView.setColorFilter(porterDuffColorFilter);
        N(imageView, 5, i, -1, 0, 0.0f, rxbVar, P, porterDuffColorFilter).h = mode;
    }

    public static int t(Drawable drawable) {
        if (drawable instanceof InsetDrawable) {
            drawable = ((InsetDrawable) drawable).getDrawable();
        }
        if (drawable instanceof RippleDrawable) {
            RippleDrawable rippleDrawable = (RippleDrawable) drawable;
            if (rippleDrawable.getNumberOfLayers() > 0 && rippleDrawable.getId(0) != 16908334) {
                drawable = rippleDrawable.getDrawable(0);
            } else {
                drawable = null;
            }
        }
        if (drawable instanceof ShapeDrawable) {
            return ((ShapeDrawable) drawable).getPaint().getColor();
        }
        if (!(drawable instanceof ColorDrawable)) {
            return 0;
        }
        return ((ColorDrawable) drawable).getColor();
    }

    public static void u(EditTextBoldCursor editTextBoldCursor, int i) {
        v(editTextBoldCursor, i, null);
    }

    public static void v(EditTextBoldCursor editTextBoldCursor, int i, rxb rxbVar) {
        l(editTextBoldCursor, 30, i, rxbVar);
    }

    public static ryb w(int i, View view) {
        syb o = o(view, true);
        if (o.c == null) {
            o.c = new ArrayList(2);
        }
        for (int i2 = 0; i2 < o.c.size(); i2++) {
            if (((ryb) o.c.get(i2)).l == i) {
                return (ryb) o.c.get(i2);
            }
        }
        ryb rybVar = new ryb();
        rybVar.l = i;
        o.c.add(rybVar);
        return rybVar;
    }

    public static void x(View view, Drawable drawable, int i, rxb rxbVar, PorterDuff.Mode mode) {
        k(view, drawable, i, -1, 0, 0.0f, rxbVar, mode);
    }

    public static void y(EditTextBoldCursor editTextBoldCursor, int i, rxb rxbVar) {
        l(editTextBoldCursor, 36, i, rxbVar);
    }

    public static void z(EditTextBoldCursor editTextBoldCursor, int i, rxb rxbVar) {
        l(editTextBoldCursor, 35, i, rxbVar);
    }
}
