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
import android.widget.FrameLayout;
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
public abstract class vub {
    public static final uub a = new uub();
    public static int b = 1;
    public static long c = -1;
    public static float d;

    public static void A(EditTextBoldCursor editTextBoldCursor, int i, stb stbVar) {
        l(editTextBoldCursor, 34, i, stbVar);
    }

    public static void B(View view, Drawable drawable, rub rubVar, stb stbVar) {
        view.setBackground(drawable);
        j(view, drawable, rubVar, null, stbVar);
    }

    public static void C(TextView textView, int i, stb stbVar) {
        n(textView, 3, i, -1, 0, 0.0f, stbVar);
    }

    public static void D(TextView textView, int i, stb stbVar) {
        n(textView, 1, i, -1, 0, 0.0f, stbVar);
    }

    public static void E(EditTextBoldCursor editTextBoldCursor, int i) {
        D(editTextBoldCursor, i, null);
    }

    public static void F(EditTextBoldCursor editTextBoldCursor, int i, int i2, int i3, stb stbVar) {
        editTextBoldCursor.v(xtb.v0(i, stbVar), xtb.v0(i2, stbVar), xtb.v0(i3, stbVar));
        T(editTextBoldCursor, 31, i, stbVar).g = editTextBoldCursor.getLineColor();
        T(editTextBoldCursor, 32, i2, stbVar).g = editTextBoldCursor.getActiveLineColor();
        T(editTextBoldCursor, 33, i3, stbVar).g = editTextBoldCursor.getErrorLineColor();
    }

    public static void G(TextView textView, int i, stb stbVar) {
        n(textView, 2, i, -1, 0, 0.0f, stbVar);
    }

    public static void H(RecyclerView recyclerView, int i, stb stbVar) {
        l(recyclerView, 21, i, stbVar);
    }

    public static void I(int i, mc5 mc5Var) {
        l(mc5Var, 20, i, null);
    }

    public static void J(mc9 mc9Var, int i, stb stbVar) {
        l(mc9Var, 20, i, stbVar);
    }

    public static rub K(float f, int i) {
        return new rub(i, -1, f, 2);
    }

    public static uub L(boolean z, int i, HashSet hashSet) {
        uub uubVar = a;
        if (uubVar.e) {
            uubVar = new uub();
        }
        uubVar.e = true;
        uubVar.b = z;
        uubVar.c = i;
        uubVar.d = hashSet;
        uubVar.a.clear();
        return uubVar;
    }

    public static rub M(int i) {
        return new rub(i, -1, 0.0f, 0);
    }

    public static pub N(View view, int i, int i2, int i3, int i4, float f, stb stbVar, int i5, PorterDuffColorFilter porterDuffColorFilter) {
        pub[] pubVarArr = o(view, true).a;
        pub pubVar = pubVarArr[i];
        if (pubVar == null) {
            pubVar = new pub();
            pubVarArr[i] = pubVar;
        }
        pub pubVar2 = pubVar;
        pubVar2.c(i2, i3, i4, f, stbVar);
        pubVar2.g = i5;
        pubVar2.i = porterDuffColorFilter;
        return pubVar2;
    }

    public static void O(RadioButton radioButton, int i, int i2, stb stbVar) {
        radioButton.b(xtb.v0(i, stbVar), xtb.v0(i2, stbVar));
        l(radioButton, 23, i, stbVar);
        l(radioButton, 24, i2, stbVar);
    }

    public static int P(int i, int i2, int i3, float f, stb stbVar) {
        int v0 = xtb.v0(i, stbVar);
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    if (i3 != 4) {
                        if (i3 != 5) {
                            return v0;
                        }
                        return otb.b(v0);
                    }
                    return xtb.v(v0, xtb.v0(i2, stbVar));
                }
                return lo2.f(f, v0, xtb.v0(i2, stbVar));
            }
            return xtb.p1(f, v0);
        }
        return lo2.o(v0, (int) f);
    }

    public static void Q(View view, eg0 eg0Var, rub rubVar, rub rubVar2) {
        R(view, eg0Var, rubVar, rubVar2, null);
    }

    public static void R(View view, Drawable drawable, rub rubVar, rub rubVar2, stb stbVar) {
        view.setBackground(drawable);
        j(view, drawable, rubVar, rubVar2, stbVar);
    }

    public static void S(View view, pub pubVar, int i) {
        Drawable drawable;
        byte b2 = pubVar.l;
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
                        if (view instanceof mc9) {
                            ((mc9) view).setSelectorDrawableColor(i);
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
                        WeakReference weakReference = pubVar.j;
                        if (weakReference != null) {
                            drawable = (Drawable) weakReference.get();
                        } else {
                            drawable = null;
                        }
                        if (drawable != null && i != pubVar.g) {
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

    public static pub T(View view, int i, int i2, stb stbVar) {
        pub w = w(i, view);
        w.c(i2, -1, 0, 0.0f, stbVar);
        w.n = null;
        w.o = null;
        w.m = true;
        return w;
    }

    public static void U(un unVar, int i, stb stbVar) {
        m(unVar, i, -1, 0, 0.0f, stbVar);
    }

    public static void V(ura uraVar, int i) {
        W(uraVar, i, null);
    }

    public static void W(ura uraVar, int i, stb stbVar) {
        m(uraVar, i, -1, 0, 0.0f, stbVar);
    }

    public static void X(TextView textView, int i, stb stbVar) {
        m(textView, i, -1, 0, 0.0f, stbVar);
    }

    public static void Y(TextView textView, rub rubVar, stb stbVar) {
        m(textView, rubVar.a, rubVar.b, rubVar.c, rubVar.d, stbVar);
    }

    public static void Z(View view, Context context, int i, int i2) {
        Drawable V0 = xtb.V0(context, i, xtb.v0(i2, null));
        view.setBackground(V0);
        if (V0 == null) {
            return;
        }
        pub T = T(view, 22, i2, null);
        T.j = new WeakReference(V0);
        T.g = xtb.w0(null, i2, false);
    }

    public static void a(a aVar, int i, stb stbVar, boolean z) {
        int i2;
        if (z) {
            i2 = 4;
        } else {
            i2 = 3;
        }
        l(aVar, i2, i, stbVar);
    }

    public static void a0(android.view.View r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vub.a0(android.view.View):void");
    }

    public static void b(a aVar, int i, stb stbVar, boolean z) {
        int i2;
        if (z) {
            i2 = 2;
        } else {
            i2 = 1;
        }
        l(aVar, i2, i, stbVar);
    }

    public static void b0(ActionBarLayout actionBarLayout, boolean z) {
        b++;
        uub L = L(z, 0, null);
        try {
            List j = ol.j();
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

    public static void c(xb5 xb5Var, int i) {
        l(xb5Var, 5, i, null);
    }

    public static void c0(FrameLayout frameLayout, boolean z) {
        uub L = L(z, 0, null);
        try {
            L.b(frameLayout);
        } finally {
            L.a();
        }
    }

    public static void d(a aVar, int i, stb stbVar) {
        l(aVar, 5, i, stbVar);
    }

    public static rub e(int i) {
        return new rub(i, -1, 0.0f, 5);
    }

    public static void f(pub pubVar, HashSet hashSet) {
        hashSet.add(Integer.valueOf(pubVar.a));
        int i = pubVar.b;
        if (i >= 0) {
            hashSet.add(Integer.valueOf(i));
        }
    }

    public static rub g(int i, int i2) {
        return new rub(i, -1, i2, 1);
    }

    public static void h(int i, stb stbVar, View view) {
        int P = P(i, -1, 0, 0.0f, stbVar);
        view.setBackgroundColor(P);
        N(view, 4, i, -1, 0, 0.0f, stbVar, P, null);
    }

    public static void i(View view, rub rubVar, stb stbVar) {
        int i = rubVar.a;
        int i2 = rubVar.b;
        byte b2 = rubVar.c;
        float f = rubVar.d;
        int P = P(i, i2, b2, f, stbVar);
        view.setBackgroundColor(P);
        N(view, 4, i, i2, b2, f, stbVar, P, null);
    }

    public static void j(View view, Drawable drawable, rub rubVar, rub rubVar2, stb stbVar) {
        qub o = o(view, true);
        o.d = drawable;
        o.e = null;
        o.f = null;
        if (drawable != null) {
            if (rubVar != null) {
                pub pubVar = new pub();
                o.e = pubVar;
                pubVar.c(rubVar.a, rubVar.b, rubVar.c, rubVar.d, stbVar);
                pubVar.g = t(drawable);
            }
            if (rubVar2 != null) {
                pub pubVar2 = new pub();
                o.f = pubVar2;
                pubVar2.c(rubVar2.a, rubVar2.b, rubVar2.c, rubVar2.d, stbVar);
                pubVar2.g = pubVar2.b();
            }
        }
    }

    public static void k(View view, Drawable drawable, int i, int i2, int i3, float f, stb stbVar, PorterDuff.Mode mode) {
        int P = P(i, i2, i3, f, stbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        drawable.setColorFilter(porterDuffColorFilter);
        if (view == null) {
            return;
        }
        boolean z = true;
        qub o = o(view, true);
        ArrayList arrayList = o.b;
        if (arrayList == null) {
            arrayList = new ArrayList(2);
            o.b = arrayList;
        }
        pub pubVar = null;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            pub pubVar2 = (pub) o.b.get(size);
            Drawable drawable2 = (Drawable) pubVar2.j.get();
            if (drawable2 == drawable) {
                pubVar = pubVar2;
            } else if (drawable2 == null || (!pubVar2.k && drawable2.getColorFilter() != pubVar2.i)) {
                o.b.remove(size);
            }
        }
        if (pubVar == null) {
            pubVar = new pub();
            pubVar.j = new WeakReference(drawable);
            o.b.add(pubVar);
        }
        pub pubVar3 = pubVar;
        pubVar3.c(i, i2, i3, f, stbVar);
        pubVar3.g = P;
        pubVar3.i = porterDuffColorFilter;
        pubVar3.h = mode;
        if (drawable.getColorFilter() == porterDuffColorFilter) {
            z = false;
        }
        pubVar3.k = z;
    }

    public static void l(View view, int i, int i2, stb stbVar) {
        pub T = T(view, i, i2, stbVar);
        int b2 = T.b();
        S(view, T, b2);
        T.g = b2;
    }

    public static void m(View view, int i, int i2, int i3, float f, stb stbVar) {
        int P = P(i, i2, i3, f, stbVar);
        if (view instanceof TextView) {
            ((TextView) view).setTextColor(P);
        } else if (view instanceof ura) {
            ((ura) view).setTextColor(P);
        } else {
            ((un) view).setTextColor(P);
        }
        N(view, 0, i, i2, i3, f, stbVar, P, null);
    }

    public static void n(TextView textView, int i, int i2, int i3, int i4, float f, stb stbVar) {
        int P = P(i2, i3, i4, f, stbVar);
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
        N(textView, i, i2, i3, i4, f, stbVar, P, null);
    }

    public static qub o(View view, boolean z) {
        Object tag = view.getTag(2131296711);
        if (tag instanceof qub) {
            return (qub) tag;
        }
        if (!z) {
            return null;
        }
        qub qubVar = new qub();
        view.setTag(2131296711, qubVar);
        return qubVar;
    }

    public static rub p(int i, int i2) {
        return new rub(i, i2, 0.0f, 4);
    }

    public static void q(View view) {
        if (view != null) {
            view.setTag(2131296711, null);
        }
    }

    public static HashSet r() {
        HashSet hashSet = new HashSet();
        uub L = L(true, 1, hashSet);
        try {
            List j = ol.j();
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

    public static void s(ImageView imageView, int i, stb stbVar, PorterDuff.Mode mode) {
        int P = P(i, -1, 0, 0.0f, stbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView.setColorFilter(porterDuffColorFilter);
        N(imageView, 5, i, -1, 0, 0.0f, stbVar, P, porterDuffColorFilter).h = mode;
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

    public static void v(EditTextBoldCursor editTextBoldCursor, int i, stb stbVar) {
        l(editTextBoldCursor, 30, i, stbVar);
    }

    public static pub w(int i, View view) {
        qub o = o(view, true);
        if (o.c == null) {
            o.c = new ArrayList(2);
        }
        for (int i2 = 0; i2 < o.c.size(); i2++) {
            if (((pub) o.c.get(i2)).l == i) {
                return (pub) o.c.get(i2);
            }
        }
        pub pubVar = new pub();
        pubVar.l = i;
        o.c.add(pubVar);
        return pubVar;
    }

    public static void x(View view, Drawable drawable, int i, stb stbVar, PorterDuff.Mode mode) {
        k(view, drawable, i, -1, 0, 0.0f, stbVar, mode);
    }

    public static void y(EditTextBoldCursor editTextBoldCursor, int i, stb stbVar) {
        l(editTextBoldCursor, 36, i, stbVar);
    }

    public static void z(EditTextBoldCursor editTextBoldCursor, int i, stb stbVar) {
        l(editTextBoldCursor, 35, i, stbVar);
    }
}
