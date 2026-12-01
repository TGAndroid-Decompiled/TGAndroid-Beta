package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
public final class yr4 implements LayoutInflater.Factory2 {
    public final is4 a;

    public yr4(is4 is4Var) {
        this.a = is4Var;
    }

    @Override
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z;
        fr4 fr4Var;
        Activity activity;
        vs4 g;
        int i;
        Activity activity2;
        boolean equals = jr4.class.getName().equals(str);
        is4 is4Var = this.a;
        if (equals) {
            return new jr4(context, attributeSet, is4Var);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, m69.a);
            int i2 = 0;
            if (attributeValue == null) {
                attributeValue = obtainStyledAttributes.getString(0);
            }
            int resourceId = obtainStyledAttributes.getResourceId(1, -1);
            String string = obtainStyledAttributes.getString(2);
            obtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    z = fr4.class.isAssignableFrom(cs4.b(context.getClassLoader(), attributeValue));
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
                        fr4Var = is4Var.C(resourceId);
                    } else {
                        fr4Var = null;
                    }
                    if (fr4Var == null && string != null) {
                        fr4Var = is4Var.D(string);
                    }
                    if (fr4Var == null && i2 != -1) {
                        fr4Var = is4Var.C(i2);
                    }
                    if (fr4Var == null) {
                        cs4 H = is4Var.H();
                        context.getClassLoader();
                        fr4Var = H.a(attributeValue);
                        fr4Var.E = true;
                        if (resourceId != 0) {
                            i = resourceId;
                        } else {
                            i = i2;
                        }
                        fr4Var.O = i;
                        fr4Var.P = i2;
                        fr4Var.Q = string;
                        fr4Var.F = true;
                        fr4Var.K = is4Var;
                        hr4 hr4Var = is4Var.w;
                        fr4Var.L = hr4Var;
                        Context context2 = hr4Var.b;
                        fr4Var.V = true;
                        if (hr4Var == null) {
                            activity2 = null;
                        } else {
                            activity2 = hr4Var.a;
                        }
                        if (activity2 != null) {
                            fr4Var.V = true;
                        }
                        g = is4Var.a(fr4Var);
                        if (is4.K(2)) {
                            Log.v("FragmentManager", "Fragment " + fr4Var + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else if (!fr4Var.F) {
                        fr4Var.F = true;
                        fr4Var.K = is4Var;
                        hr4 hr4Var2 = is4Var.w;
                        fr4Var.L = hr4Var2;
                        Context context3 = hr4Var2.b;
                        fr4Var.V = true;
                        if (hr4Var2 == null) {
                            activity = null;
                        } else {
                            activity = hr4Var2.a;
                        }
                        if (activity != null) {
                            fr4Var.V = true;
                        }
                        g = is4Var.g(fr4Var);
                        if (is4.K(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + fr4Var + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(i2) + " with another fragment for " + attributeValue);
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    ws4 ws4Var = xs4.a;
                    xs4.b(new ns4(fr4Var, "Attempting to use <fragment> tag to add fragment " + fr4Var + " to container " + viewGroup));
                    xs4.a(fr4Var).getClass();
                    fr4Var.W = viewGroup;
                    g.j();
                    g.i();
                    rmb.g(rw6.o("Fragment ", attributeValue, " did not create a view."));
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
