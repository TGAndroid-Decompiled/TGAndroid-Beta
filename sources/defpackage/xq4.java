package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
public final class xq4 implements LayoutInflater.Factory2 {
    public final hr4 a;

    public xq4(hr4 hr4Var) {
        this.a = hr4Var;
    }

    @Override
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z;
        eq4 eq4Var;
        Activity activity;
        ur4 g;
        int i;
        Activity activity2;
        boolean equals = iq4.class.getName().equals(str);
        hr4 hr4Var = this.a;
        if (equals) {
            return new iq4(context, attributeSet, hr4Var);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c49.a);
            int i2 = 0;
            if (attributeValue == null) {
                attributeValue = obtainStyledAttributes.getString(0);
            }
            int resourceId = obtainStyledAttributes.getResourceId(1, -1);
            String string = obtainStyledAttributes.getString(2);
            obtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    z = eq4.class.isAssignableFrom(br4.b(context.getClassLoader(), attributeValue));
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
                        eq4Var = hr4Var.C(resourceId);
                    } else {
                        eq4Var = null;
                    }
                    if (eq4Var == null && string != null) {
                        eq4Var = hr4Var.D(string);
                    }
                    if (eq4Var == null && i2 != -1) {
                        eq4Var = hr4Var.C(i2);
                    }
                    if (eq4Var == null) {
                        br4 H = hr4Var.H();
                        context.getClassLoader();
                        eq4Var = H.a(attributeValue);
                        eq4Var.E = true;
                        if (resourceId != 0) {
                            i = resourceId;
                        } else {
                            i = i2;
                        }
                        eq4Var.O = i;
                        eq4Var.P = i2;
                        eq4Var.Q = string;
                        eq4Var.F = true;
                        eq4Var.K = hr4Var;
                        gq4 gq4Var = hr4Var.w;
                        eq4Var.L = gq4Var;
                        Context context2 = gq4Var.b;
                        eq4Var.V = true;
                        if (gq4Var == null) {
                            activity2 = null;
                        } else {
                            activity2 = gq4Var.a;
                        }
                        if (activity2 != null) {
                            eq4Var.V = true;
                        }
                        g = hr4Var.a(eq4Var);
                        if (hr4.K(2)) {
                            Log.v("FragmentManager", "Fragment " + eq4Var + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else if (!eq4Var.F) {
                        eq4Var.F = true;
                        eq4Var.K = hr4Var;
                        gq4 gq4Var2 = hr4Var.w;
                        eq4Var.L = gq4Var2;
                        Context context3 = gq4Var2.b;
                        eq4Var.V = true;
                        if (gq4Var2 == null) {
                            activity = null;
                        } else {
                            activity = gq4Var2.a;
                        }
                        if (activity != null) {
                            eq4Var.V = true;
                        }
                        g = hr4Var.g(eq4Var);
                        if (hr4.K(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + eq4Var + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(i2) + " with another fragment for " + attributeValue);
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    vr4 vr4Var = wr4.a;
                    wr4.b(new mr4(eq4Var, "Attempting to use <fragment> tag to add fragment " + eq4Var + " to container " + viewGroup));
                    wr4.a(eq4Var).getClass();
                    eq4Var.W = viewGroup;
                    g.j();
                    g.i();
                    wtb.i(me4.y("Fragment ", attributeValue, " did not create a view."));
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
