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
public abstract class xtb {
    public static final wtb a = new wtb();
    public static int b = 1;
    public static long c = -1;
    public static float d;

    public static void A(EditTextBoldCursor editTextBoldCursor, int i, vsb vsbVar) {
        l(editTextBoldCursor, 34, i, vsbVar);
    }

    public static void B(View view, Drawable drawable, ttb ttbVar, vsb vsbVar) {
        view.setBackground(drawable);
        j(view, drawable, ttbVar, null, vsbVar);
    }

    public static void C(TextView textView, int i, vsb vsbVar) {
        n(textView, 3, i, -1, 0, 0.0f, vsbVar);
    }

    public static void D(TextView textView, int i, vsb vsbVar) {
        n(textView, 1, i, -1, 0, 0.0f, vsbVar);
    }

    public static void E(EditTextBoldCursor editTextBoldCursor, int i) {
        D(editTextBoldCursor, i, null);
    }

    public static void F(EditTextBoldCursor editTextBoldCursor, int i, int i2, int i3, vsb vsbVar) {
        editTextBoldCursor.u(zsb.v0(i, vsbVar), zsb.v0(i2, vsbVar), zsb.v0(i3, vsbVar));
        T(editTextBoldCursor, 31, i, vsbVar).g = editTextBoldCursor.getLineColor();
        T(editTextBoldCursor, 32, i2, vsbVar).g = editTextBoldCursor.getActiveLineColor();
        T(editTextBoldCursor, 33, i3, vsbVar).g = editTextBoldCursor.getErrorLineColor();
    }

    public static void G(TextView textView, int i, vsb vsbVar) {
        n(textView, 2, i, -1, 0, 0.0f, vsbVar);
    }

    public static void H(RecyclerView recyclerView, int i, vsb vsbVar) {
        l(recyclerView, 21, i, vsbVar);
    }

    public static void I(int i, rb5 rb5Var) {
        l(rb5Var, 20, i, null);
    }

    public static void J(qb9 qb9Var, int i, vsb vsbVar) {
        l(qb9Var, 20, i, vsbVar);
    }

    public static ttb K(float f, int i) {
        return new ttb(i, -1, f, 2);
    }

    public static wtb L(boolean z, int i, HashSet hashSet) {
        wtb wtbVar = a;
        if (wtbVar.e) {
            wtbVar = new wtb();
        }
        wtbVar.e = true;
        wtbVar.b = z;
        wtbVar.c = i;
        wtbVar.d = hashSet;
        wtbVar.a.clear();
        return wtbVar;
    }

    public static ttb M(int i) {
        return new ttb(i, -1, 0.0f, 0);
    }

    public static rtb N(View view, int i, int i2, int i3, int i4, float f, vsb vsbVar, int i5, PorterDuffColorFilter porterDuffColorFilter) {
        rtb[] rtbVarArr = o(view, true).a;
        rtb rtbVar = rtbVarArr[i];
        if (rtbVar == null) {
            rtbVar = new rtb();
            rtbVarArr[i] = rtbVar;
        }
        rtb rtbVar2 = rtbVar;
        rtbVar2.c(i2, i3, i4, f, vsbVar);
        rtbVar2.g = i5;
        rtbVar2.i = porterDuffColorFilter;
        return rtbVar2;
    }

    public static void O(RadioButton radioButton, int i, int i2, vsb vsbVar) {
        radioButton.b(zsb.v0(i, vsbVar), zsb.v0(i2, vsbVar));
        l(radioButton, 23, i, vsbVar);
        l(radioButton, 24, i2, vsbVar);
    }

    public static int P(int i, int i2, int i3, float f, vsb vsbVar) {
        int v0 = zsb.v0(i, vsbVar);
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    if (i3 != 4) {
                        if (i3 != 5) {
                            return v0;
                        }
                        return rsb.b(v0);
                    }
                    return zsb.v(v0, zsb.v0(i2, vsbVar));
                }
                return yn2.f(f, v0, zsb.v0(i2, vsbVar));
            }
            return zsb.p1(f, v0);
        }
        return yn2.o(v0, (int) f);
    }

    public static void Q(View view, rf0 rf0Var, ttb ttbVar, ttb ttbVar2) {
        R(view, rf0Var, ttbVar, ttbVar2, null);
    }

    public static void R(View view, Drawable drawable, ttb ttbVar, ttb ttbVar2, vsb vsbVar) {
        view.setBackground(drawable);
        j(view, drawable, ttbVar, ttbVar2, vsbVar);
    }

    public static void S(View view, rtb rtbVar, int i) {
        Drawable drawable;
        byte b2 = rtbVar.l;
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
                        if (view instanceof qb9) {
                            ((qb9) view).setSelectorDrawableColor(i);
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
                        WeakReference weakReference = rtbVar.j;
                        if (weakReference != null) {
                            drawable = (Drawable) weakReference.get();
                        } else {
                            drawable = null;
                        }
                        if (drawable != null && i != rtbVar.g) {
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

    public static rtb T(View view, int i, int i2, vsb vsbVar) {
        rtb w = w(i, view);
        w.c(i2, -1, 0, 0.0f, vsbVar);
        w.n = null;
        w.o = null;
        w.m = true;
        return w;
    }

    public static void U(hn hnVar, int i, vsb vsbVar) {
        m(hnVar, i, -1, 0, 0.0f, vsbVar);
    }

    public static void V(ara araVar, int i) {
        W(araVar, i, null);
    }

    public static void W(ara araVar, int i, vsb vsbVar) {
        m(araVar, i, -1, 0, 0.0f, vsbVar);
    }

    public static void X(TextView textView, int i, vsb vsbVar) {
        m(textView, i, -1, 0, 0.0f, vsbVar);
    }

    public static void Y(TextView textView, ttb ttbVar, vsb vsbVar) {
        m(textView, ttbVar.a, ttbVar.b, ttbVar.c, ttbVar.d, vsbVar);
    }

    public static void Z(View view, Context context, int i, int i2) {
        Drawable V0 = zsb.V0(context, i, zsb.v0(i2, null));
        view.setBackground(V0);
        if (V0 == null) {
            return;
        }
        rtb T = T(view, 22, i2, null);
        T.j = new WeakReference(V0);
        T.g = zsb.w0(null, i2, false);
    }

    public static void a(a aVar, int i, vsb vsbVar, boolean z) {
        int i2;
        if (z) {
            i2 = 4;
        } else {
            i2 = 3;
        }
        l(aVar, i2, i, vsbVar);
    }

    public static void a0(android.view.View r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xtb.a0(android.view.View):void");
    }

    public static void b(a aVar, int i, vsb vsbVar, boolean z) {
        int i2;
        if (z) {
            i2 = 2;
        } else {
            i2 = 1;
        }
        l(aVar, i2, i, vsbVar);
    }

    public static void b0(ActionBarLayout actionBarLayout, boolean z) {
        b++;
        wtb L = L(z, 0, null);
        try {
            List j = gl.j();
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

    public static void c(cb5 cb5Var, int i) {
        l(cb5Var, 5, i, null);
    }

    public static void c0(FrameLayout frameLayout, boolean z) {
        wtb L = L(z, 0, null);
        try {
            L.b(frameLayout);
        } finally {
            L.a();
        }
    }

    public static void d(a aVar, int i, vsb vsbVar) {
        l(aVar, 5, i, vsbVar);
    }

    public static ttb e(int i) {
        return new ttb(i, -1, 0.0f, 5);
    }

    public static void f(rtb rtbVar, HashSet hashSet) {
        hashSet.add(Integer.valueOf(rtbVar.a));
        int i = rtbVar.b;
        if (i >= 0) {
            hashSet.add(Integer.valueOf(i));
        }
    }

    public static ttb g(int i, int i2) {
        return new ttb(i, -1, i2, 1);
    }

    public static void h(int i, vsb vsbVar, View view) {
        int P = P(i, -1, 0, 0.0f, vsbVar);
        view.setBackgroundColor(P);
        N(view, 4, i, -1, 0, 0.0f, vsbVar, P, null);
    }

    public static void i(View view, ttb ttbVar, vsb vsbVar) {
        int i = ttbVar.a;
        int i2 = ttbVar.b;
        byte b2 = ttbVar.c;
        float f = ttbVar.d;
        int P = P(i, i2, b2, f, vsbVar);
        view.setBackgroundColor(P);
        N(view, 4, i, i2, b2, f, vsbVar, P, null);
    }

    public static void j(View view, Drawable drawable, ttb ttbVar, ttb ttbVar2, vsb vsbVar) {
        stb o = o(view, true);
        o.d = drawable;
        o.e = null;
        o.f = null;
        if (drawable != null) {
            if (ttbVar != null) {
                rtb rtbVar = new rtb();
                o.e = rtbVar;
                rtbVar.c(ttbVar.a, ttbVar.b, ttbVar.c, ttbVar.d, vsbVar);
                rtbVar.g = t(drawable);
            }
            if (ttbVar2 != null) {
                rtb rtbVar2 = new rtb();
                o.f = rtbVar2;
                rtbVar2.c(ttbVar2.a, ttbVar2.b, ttbVar2.c, ttbVar2.d, vsbVar);
                rtbVar2.g = rtbVar2.b();
            }
        }
    }

    public static void k(View view, Drawable drawable, int i, int i2, int i3, float f, vsb vsbVar, PorterDuff.Mode mode) {
        int P = P(i, i2, i3, f, vsbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        drawable.setColorFilter(porterDuffColorFilter);
        if (view == null) {
            return;
        }
        boolean z = true;
        stb o = o(view, true);
        ArrayList arrayList = o.b;
        if (arrayList == null) {
            arrayList = new ArrayList(2);
            o.b = arrayList;
        }
        rtb rtbVar = null;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            rtb rtbVar2 = (rtb) o.b.get(size);
            Drawable drawable2 = (Drawable) rtbVar2.j.get();
            if (drawable2 == drawable) {
                rtbVar = rtbVar2;
            } else if (drawable2 == null || (!rtbVar2.k && drawable2.getColorFilter() != rtbVar2.i)) {
                o.b.remove(size);
            }
        }
        if (rtbVar == null) {
            rtbVar = new rtb();
            rtbVar.j = new WeakReference(drawable);
            o.b.add(rtbVar);
        }
        rtb rtbVar3 = rtbVar;
        rtbVar3.c(i, i2, i3, f, vsbVar);
        rtbVar3.g = P;
        rtbVar3.i = porterDuffColorFilter;
        rtbVar3.h = mode;
        if (drawable.getColorFilter() == porterDuffColorFilter) {
            z = false;
        }
        rtbVar3.k = z;
    }

    public static void l(View view, int i, int i2, vsb vsbVar) {
        rtb T = T(view, i, i2, vsbVar);
        int b2 = T.b();
        S(view, T, b2);
        T.g = b2;
    }

    public static void m(View view, int i, int i2, int i3, float f, vsb vsbVar) {
        int P = P(i, i2, i3, f, vsbVar);
        if (view instanceof TextView) {
            ((TextView) view).setTextColor(P);
        } else if (view instanceof ara) {
            ((ara) view).setTextColor(P);
        } else {
            ((hn) view).setTextColor(P);
        }
        N(view, 0, i, i2, i3, f, vsbVar, P, null);
    }

    public static void n(TextView textView, int i, int i2, int i3, int i4, float f, vsb vsbVar) {
        int P = P(i2, i3, i4, f, vsbVar);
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
        N(textView, i, i2, i3, i4, f, vsbVar, P, null);
    }

    public static stb o(View view, boolean z) {
        Object tag = view.getTag(2131296711);
        if (tag instanceof stb) {
            return (stb) tag;
        }
        if (!z) {
            return null;
        }
        stb stbVar = new stb();
        view.setTag(2131296711, stbVar);
        return stbVar;
    }

    public static ttb p(int i, int i2) {
        return new ttb(i, i2, 0.0f, 4);
    }

    public static void q(View view) {
        if (view != null) {
            view.setTag(2131296711, null);
        }
    }

    public static HashSet r() {
        HashSet hashSet = new HashSet();
        wtb L = L(true, 1, hashSet);
        try {
            List j = gl.j();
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

    public static void s(ImageView imageView, int i, vsb vsbVar, PorterDuff.Mode mode) {
        int P = P(i, -1, 0, 0.0f, vsbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView.setColorFilter(porterDuffColorFilter);
        N(imageView, 5, i, -1, 0, 0.0f, vsbVar, P, porterDuffColorFilter).h = mode;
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

    public static void v(EditTextBoldCursor editTextBoldCursor, int i, vsb vsbVar) {
        l(editTextBoldCursor, 30, i, vsbVar);
    }

    public static rtb w(int i, View view) {
        stb o = o(view, true);
        if (o.c == null) {
            o.c = new ArrayList(2);
        }
        for (int i2 = 0; i2 < o.c.size(); i2++) {
            if (((rtb) o.c.get(i2)).l == i) {
                return (rtb) o.c.get(i2);
            }
        }
        rtb rtbVar = new rtb();
        rtbVar.l = i;
        o.c.add(rtbVar);
        return rtbVar;
    }

    public static void x(View view, Drawable drawable, int i, vsb vsbVar, PorterDuff.Mode mode) {
        k(view, drawable, i, -1, 0, 0.0f, vsbVar, mode);
    }

    public static void y(EditTextBoldCursor editTextBoldCursor, int i, vsb vsbVar) {
        l(editTextBoldCursor, 36, i, vsbVar);
    }

    public static void z(EditTextBoldCursor editTextBoldCursor, int i, vsb vsbVar) {
        l(editTextBoldCursor, 35, i, vsbVar);
    }
}
