package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
public final class vy4 implements LayoutInflater.Factory2 {
    public final fz4 a;

    public vy4(fz4 fz4Var) {
        this.a = fz4Var;
    }

    @Override
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z;
        cy4 cy4Var;
        Activity activity;
        sz4 g;
        int i;
        Activity activity2;
        boolean equals = gy4.class.getName().equals(str);
        fz4 fz4Var = this.a;
        if (equals) {
            return new gy4(context, attributeSet, fz4Var);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, oi9.a);
            int i2 = 0;
            if (attributeValue == null) {
                attributeValue = obtainStyledAttributes.getString(0);
            }
            int resourceId = obtainStyledAttributes.getResourceId(1, -1);
            String string = obtainStyledAttributes.getString(2);
            obtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    z = cy4.class.isAssignableFrom(zy4.b(context.getClassLoader(), attributeValue));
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
                        cy4Var = fz4Var.C(resourceId);
                    } else {
                        cy4Var = null;
                    }
                    if (cy4Var == null && string != null) {
                        cy4Var = fz4Var.D(string);
                    }
                    if (cy4Var == null && i2 != -1) {
                        cy4Var = fz4Var.C(i2);
                    }
                    if (cy4Var == null) {
                        zy4 H = fz4Var.H();
                        context.getClassLoader();
                        cy4Var = H.a(attributeValue);
                        cy4Var.H = true;
                        if (resourceId != 0) {
                            i = resourceId;
                        } else {
                            i = i2;
                        }
                        cy4Var.R = i;
                        cy4Var.S = i2;
                        cy4Var.T = string;
                        cy4Var.I = true;
                        cy4Var.N = fz4Var;
                        ey4 ey4Var = fz4Var.w;
                        cy4Var.O = ey4Var;
                        Context context2 = ey4Var.b;
                        cy4Var.Y = true;
                        if (ey4Var == null) {
                            activity2 = null;
                        } else {
                            activity2 = ey4Var.a;
                        }
                        if (activity2 != null) {
                            cy4Var.Y = true;
                        }
                        g = fz4Var.a(cy4Var);
                        if (fz4.K(2)) {
                            Log.v("FragmentManager", "Fragment " + cy4Var + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else if (!cy4Var.I) {
                        cy4Var.I = true;
                        cy4Var.N = fz4Var;
                        ey4 ey4Var2 = fz4Var.w;
                        cy4Var.O = ey4Var2;
                        Context context3 = ey4Var2.b;
                        cy4Var.Y = true;
                        if (ey4Var2 == null) {
                            activity = null;
                        } else {
                            activity = ey4Var2.a;
                        }
                        if (activity != null) {
                            cy4Var.Y = true;
                        }
                        g = fz4Var.g(cy4Var);
                        if (fz4.K(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + cy4Var + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(i2) + " with another fragment for " + attributeValue);
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    tz4 tz4Var = uz4.a;
                    uz4.b(new kz4(cy4Var, "Attempting to use <fragment> tag to add fragment " + cy4Var + " to container " + viewGroup));
                    uz4.a(cy4Var).getClass();
                    cy4Var.Z = viewGroup;
                    g.j();
                    g.i();
                    qac.g(jz6.n("Fragment ", attributeValue, " did not create a view."));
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
