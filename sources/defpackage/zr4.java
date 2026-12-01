package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
public final class zr4 implements LayoutInflater.Factory2 {
    public final js4 a;

    public zr4(js4 js4Var) {
        this.a = js4Var;
    }

    @Override
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z;
        gr4 gr4Var;
        Activity activity;
        ws4 g;
        int i;
        Activity activity2;
        boolean equals = kr4.class.getName().equals(str);
        js4 js4Var = this.a;
        if (equals) {
            return new kr4(context, attributeSet, js4Var);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, k69.a);
            int i2 = 0;
            if (attributeValue == null) {
                attributeValue = obtainStyledAttributes.getString(0);
            }
            int resourceId = obtainStyledAttributes.getResourceId(1, -1);
            String string = obtainStyledAttributes.getString(2);
            obtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    z = gr4.class.isAssignableFrom(ds4.b(context.getClassLoader(), attributeValue));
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
                        gr4Var = js4Var.C(resourceId);
                    } else {
                        gr4Var = null;
                    }
                    if (gr4Var == null && string != null) {
                        gr4Var = js4Var.D(string);
                    }
                    if (gr4Var == null && i2 != -1) {
                        gr4Var = js4Var.C(i2);
                    }
                    if (gr4Var == null) {
                        ds4 H = js4Var.H();
                        context.getClassLoader();
                        gr4Var = H.a(attributeValue);
                        gr4Var.E = true;
                        if (resourceId != 0) {
                            i = resourceId;
                        } else {
                            i = i2;
                        }
                        gr4Var.O = i;
                        gr4Var.P = i2;
                        gr4Var.Q = string;
                        gr4Var.F = true;
                        gr4Var.K = js4Var;
                        ir4 ir4Var = js4Var.w;
                        gr4Var.L = ir4Var;
                        Context context2 = ir4Var.b;
                        gr4Var.V = true;
                        if (ir4Var == null) {
                            activity2 = null;
                        } else {
                            activity2 = ir4Var.a;
                        }
                        if (activity2 != null) {
                            gr4Var.V = true;
                        }
                        g = js4Var.a(gr4Var);
                        if (js4.K(2)) {
                            Log.v("FragmentManager", "Fragment " + gr4Var + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else if (!gr4Var.F) {
                        gr4Var.F = true;
                        gr4Var.K = js4Var;
                        ir4 ir4Var2 = js4Var.w;
                        gr4Var.L = ir4Var2;
                        Context context3 = ir4Var2.b;
                        gr4Var.V = true;
                        if (ir4Var2 == null) {
                            activity = null;
                        } else {
                            activity = ir4Var2.a;
                        }
                        if (activity != null) {
                            gr4Var.V = true;
                        }
                        g = js4Var.g(gr4Var);
                        if (js4.K(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + gr4Var + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(i2) + " with another fragment for " + attributeValue);
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    xs4 xs4Var = ys4.a;
                    ys4.b(new os4(gr4Var, "Attempting to use <fragment> tag to add fragment " + gr4Var + " to container " + viewGroup));
                    ys4.a(gr4Var).getClass();
                    gr4Var.W = viewGroup;
                    g.j();
                    g.i();
                    qmb.g(sw6.o("Fragment ", attributeValue, " did not create a view."));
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
