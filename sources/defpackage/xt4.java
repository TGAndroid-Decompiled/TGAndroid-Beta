package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
public final class xt4 implements LayoutInflater.Factory2 {
    public final iu4 a;

    public xt4(iu4 iu4Var) {
        this.a = iu4Var;
    }

    @Override
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z;
        et4 et4Var;
        Activity activity;
        vu4 g;
        int i;
        Activity activity2;
        boolean equals = it4.class.getName().equals(str);
        iu4 iu4Var = this.a;
        if (equals) {
            return new it4(context, attributeSet, iu4Var);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, xa9.a);
            int i2 = 0;
            if (attributeValue == null) {
                attributeValue = obtainStyledAttributes.getString(0);
            }
            int resourceId = obtainStyledAttributes.getResourceId(1, -1);
            String string = obtainStyledAttributes.getString(2);
            obtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    z = et4.class.isAssignableFrom(cu4.b(context.getClassLoader(), attributeValue));
                } catch (ClassNotFoundException unused) {
                    z = false;
                }
                if (z) {
                    if (view != null) {
                        i2 = view.getId();
                    }
                    if (i2 == -1 && resourceId == -1 && string == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    if (resourceId != -1) {
                        et4Var = iu4Var.C(resourceId);
                    } else {
                        et4Var = null;
                    }
                    if (et4Var == null && string != null) {
                        et4Var = iu4Var.D(string);
                    }
                    if (et4Var == null && i2 != -1) {
                        et4Var = iu4Var.C(i2);
                    }
                    if (et4Var == null) {
                        cu4 H = iu4Var.H();
                        context.getClassLoader();
                        et4Var = H.a(attributeValue);
                        et4Var.E = true;
                        if (resourceId != 0) {
                            i = resourceId;
                        } else {
                            i = i2;
                        }
                        et4Var.O = i;
                        et4Var.P = i2;
                        et4Var.Q = string;
                        et4Var.F = true;
                        et4Var.K = iu4Var;
                        gt4 gt4Var = iu4Var.w;
                        et4Var.L = gt4Var;
                        Context context2 = gt4Var.b;
                        et4Var.V = true;
                        if (gt4Var == null) {
                            activity2 = null;
                        } else {
                            activity2 = gt4Var.a;
                        }
                        if (activity2 != null) {
                            et4Var.V = true;
                        }
                        g = iu4Var.a(et4Var);
                        if (iu4.K(2)) {
                            Log.v("FragmentManager", "Fragment " + et4Var + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else if (!et4Var.F) {
                        et4Var.F = true;
                        et4Var.K = iu4Var;
                        gt4 gt4Var2 = iu4Var.w;
                        et4Var.L = gt4Var2;
                        Context context3 = gt4Var2.b;
                        et4Var.V = true;
                        if (gt4Var2 == null) {
                            activity = null;
                        } else {
                            activity = gt4Var2.a;
                        }
                        if (activity != null) {
                            et4Var.V = true;
                        }
                        g = iu4Var.g(et4Var);
                        if (iu4.K(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + et4Var + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(i2) + " with another fragment for " + attributeValue);
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    wu4 wu4Var = xu4.a;
                    xu4.b(new nu4(et4Var, "Attempting to use <fragment> tag to add fragment " + et4Var + " to container " + viewGroup));
                    xu4.a(et4Var).getClass();
                    et4Var.W = viewGroup;
                    g.j();
                    g.i();
                    trb.b(jo4.x("Fragment ", attributeValue, " did not create a view."));
                    return null;
                }
            }
        }
        return null;
    }

    @Override
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
