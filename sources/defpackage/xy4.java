package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
public final class xy4 implements LayoutInflater.Factory2 {
    public final hz4 a;

    public xy4(hz4 hz4Var) {
        this.a = hz4Var;
    }

    @Override
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z;
        ey4 ey4Var;
        Activity activity;
        uz4 g;
        int i;
        Activity activity2;
        boolean equals = iy4.class.getName().equals(str);
        hz4 hz4Var = this.a;
        if (equals) {
            return new iy4(context, attributeSet, hz4Var);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, oj9.a);
            int i2 = 0;
            if (attributeValue == null) {
                attributeValue = obtainStyledAttributes.getString(0);
            }
            int resourceId = obtainStyledAttributes.getResourceId(1, -1);
            String string = obtainStyledAttributes.getString(2);
            obtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    z = ey4.class.isAssignableFrom(bz4.b(context.getClassLoader(), attributeValue));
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
                        ey4Var = hz4Var.C(resourceId);
                    } else {
                        ey4Var = null;
                    }
                    if (ey4Var == null && string != null) {
                        ey4Var = hz4Var.D(string);
                    }
                    if (ey4Var == null && i2 != -1) {
                        ey4Var = hz4Var.C(i2);
                    }
                    if (ey4Var == null) {
                        bz4 H = hz4Var.H();
                        context.getClassLoader();
                        ey4Var = H.a(attributeValue);
                        ey4Var.H = true;
                        if (resourceId != 0) {
                            i = resourceId;
                        } else {
                            i = i2;
                        }
                        ey4Var.R = i;
                        ey4Var.S = i2;
                        ey4Var.T = string;
                        ey4Var.I = true;
                        ey4Var.N = hz4Var;
                        gy4 gy4Var = hz4Var.w;
                        ey4Var.O = gy4Var;
                        Context context2 = gy4Var.b;
                        ey4Var.Y = true;
                        if (gy4Var == null) {
                            activity2 = null;
                        } else {
                            activity2 = gy4Var.a;
                        }
                        if (activity2 != null) {
                            ey4Var.Y = true;
                        }
                        g = hz4Var.a(ey4Var);
                        if (hz4.K(2)) {
                            Log.v("FragmentManager", "Fragment " + ey4Var + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else if (!ey4Var.I) {
                        ey4Var.I = true;
                        ey4Var.N = hz4Var;
                        gy4 gy4Var2 = hz4Var.w;
                        ey4Var.O = gy4Var2;
                        Context context3 = gy4Var2.b;
                        ey4Var.Y = true;
                        if (gy4Var2 == null) {
                            activity = null;
                        } else {
                            activity = gy4Var2.a;
                        }
                        if (activity != null) {
                            ey4Var.Y = true;
                        }
                        g = hz4Var.g(ey4Var);
                        if (hz4.K(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + ey4Var + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(i2) + " with another fragment for " + attributeValue);
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    vz4 vz4Var = wz4.a;
                    wz4.b(new mz4(ey4Var, "Attempting to use <fragment> tag to add fragment " + ey4Var + " to container " + viewGroup));
                    wz4.a(ey4Var).getClass();
                    ey4Var.Z = viewGroup;
                    g.j();
                    g.i();
                    w5c.h(yz6.m("Fragment ", attributeValue, " did not create a view."));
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
