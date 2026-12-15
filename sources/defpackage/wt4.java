package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
public final class wt4 implements LayoutInflater.Factory2 {
    public final hu4 a;

    public wt4(hu4 hu4Var) {
        this.a = hu4Var;
    }

    @Override
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z;
        dt4 dt4Var;
        Activity activity;
        uu4 g;
        int i;
        Activity activity2;
        boolean equals = ht4.class.getName().equals(str);
        hu4 hu4Var = this.a;
        if (equals) {
            return new ht4(context, attributeSet, hu4Var);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, wa9.a);
            int i2 = 0;
            if (attributeValue == null) {
                attributeValue = obtainStyledAttributes.getString(0);
            }
            int resourceId = obtainStyledAttributes.getResourceId(1, -1);
            String string = obtainStyledAttributes.getString(2);
            obtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    z = dt4.class.isAssignableFrom(bu4.b(context.getClassLoader(), attributeValue));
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
                        dt4Var = hu4Var.C(resourceId);
                    } else {
                        dt4Var = null;
                    }
                    if (dt4Var == null && string != null) {
                        dt4Var = hu4Var.D(string);
                    }
                    if (dt4Var == null && i2 != -1) {
                        dt4Var = hu4Var.C(i2);
                    }
                    if (dt4Var == null) {
                        bu4 H = hu4Var.H();
                        context.getClassLoader();
                        dt4Var = H.a(attributeValue);
                        dt4Var.E = true;
                        if (resourceId != 0) {
                            i = resourceId;
                        } else {
                            i = i2;
                        }
                        dt4Var.O = i;
                        dt4Var.P = i2;
                        dt4Var.Q = string;
                        dt4Var.F = true;
                        dt4Var.K = hu4Var;
                        ft4 ft4Var = hu4Var.w;
                        dt4Var.L = ft4Var;
                        Context context2 = ft4Var.b;
                        dt4Var.V = true;
                        if (ft4Var == null) {
                            activity2 = null;
                        } else {
                            activity2 = ft4Var.a;
                        }
                        if (activity2 != null) {
                            dt4Var.V = true;
                        }
                        g = hu4Var.a(dt4Var);
                        if (hu4.K(2)) {
                            Log.v("FragmentManager", "Fragment " + dt4Var + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else if (!dt4Var.F) {
                        dt4Var.F = true;
                        dt4Var.K = hu4Var;
                        ft4 ft4Var2 = hu4Var.w;
                        dt4Var.L = ft4Var2;
                        Context context3 = ft4Var2.b;
                        dt4Var.V = true;
                        if (ft4Var2 == null) {
                            activity = null;
                        } else {
                            activity = ft4Var2.a;
                        }
                        if (activity != null) {
                            dt4Var.V = true;
                        }
                        g = hu4Var.g(dt4Var);
                        if (hu4.K(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + dt4Var + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(i2) + " with another fragment for " + attributeValue);
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    vu4 vu4Var = wu4.a;
                    wu4.b(new mu4(dt4Var, "Attempting to use <fragment> tag to add fragment " + dt4Var + " to container " + viewGroup));
                    wu4.a(dt4Var).getClass();
                    dt4Var.W = viewGroup;
                    g.j();
                    g.i();
                    prb.b(io4.x("Fragment ", attributeValue, " did not create a view."));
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
