package defpackage;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.core.widget.NestedScrollView;
import java.util.WeakHashMap;
public class xd extends vp implements DialogInterface {
    public final dd f;

    public xd(ContextThemeWrapper contextThemeWrapper, int i) {
        super(contextThemeWrapper, e(contextThemeWrapper, i));
        this.f = new dd(getContext(), this, getWindow());
    }

    public static int e(Context context, int i) {
        if (((i >>> 24) & 255) >= 1) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(2130968615, typedValue, true);
        return typedValue.resourceId;
    }

    @Override
    public void onCreate(Bundle bundle) {
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        ListAdapter listAdapter;
        int i2;
        int i3;
        View view;
        View findViewById;
        super.onCreate(bundle);
        dd ddVar = this.f;
        ddVar.b.setContentView(ddVar.u);
        Context context = ddVar.a;
        Window window = ddVar.c;
        View findViewById2 = window.findViewById(2131296592);
        View findViewById3 = findViewById2.findViewById(2131296724);
        View findViewById4 = findViewById2.findViewById(2131296404);
        View findViewById5 = findViewById2.findViewById(2131296355);
        ViewGroup viewGroup = (ViewGroup) findViewById2.findViewById(2131296408);
        View view2 = ddVar.f;
        if (view2 == null) {
            view2 = null;
        }
        int i4 = 0;
        if (view2 != null) {
            z = true;
        } else {
            z = false;
        }
        if (!z || !dd.a(view2)) {
            window.setFlags(131072, 131072);
        }
        if (z) {
            FrameLayout frameLayout = (FrameLayout) window.findViewById(2131296407);
            frameLayout.addView(view2, new ViewGroup.LayoutParams(-1, -1));
            if (ddVar.g) {
                frameLayout.setPadding(0, 0, 0, 0);
            }
            if (ddVar.e != null) {
                ((LinearLayout.LayoutParams) ((f96) viewGroup.getLayoutParams())).weight = 0.0f;
            }
        } else {
            viewGroup.setVisibility(8);
        }
        View findViewById6 = viewGroup.findViewById(2131296724);
        View findViewById7 = viewGroup.findViewById(2131296404);
        View findViewById8 = viewGroup.findViewById(2131296355);
        ViewGroup b = dd.b(findViewById6, findViewById3);
        ViewGroup b2 = dd.b(findViewById7, findViewById4);
        ViewGroup b3 = dd.b(findViewById8, findViewById5);
        NestedScrollView nestedScrollView = (NestedScrollView) window.findViewById(2131296633);
        ddVar.m = nestedScrollView;
        nestedScrollView.setFocusable(false);
        ddVar.m.setNestedScrollingEnabled(false);
        TextView textView = (TextView) b2.findViewById(16908299);
        ddVar.q = textView;
        if (textView != null) {
            textView.setVisibility(8);
            ddVar.m.removeView(ddVar.q);
            if (ddVar.e != null) {
                ViewGroup viewGroup2 = (ViewGroup) ddVar.m.getParent();
                int indexOfChild = viewGroup2.indexOfChild(ddVar.m);
                viewGroup2.removeViewAt(indexOfChild);
                viewGroup2.addView(ddVar.e, indexOfChild, new ViewGroup.LayoutParams(-1, -1));
            } else {
                b2.setVisibility(8);
            }
        }
        Button button = (Button) b3.findViewById(16908313);
        ddVar.h = button;
        h6 h6Var = ddVar.A;
        button.setOnClickListener(h6Var);
        ddVar.h.setVisibility(8);
        Button button2 = (Button) b3.findViewById(16908314);
        ddVar.i = button2;
        button2.setOnClickListener(h6Var);
        boolean isEmpty = TextUtils.isEmpty(ddVar.j);
        Button button3 = ddVar.i;
        if (isEmpty) {
            button3.setVisibility(8);
            z2 = false;
        } else {
            button3.setText(ddVar.j);
            ddVar.i.setVisibility(0);
            z2 = true;
        }
        Button button4 = (Button) b3.findViewById(16908315);
        ddVar.l = button4;
        button4.setOnClickListener(h6Var);
        ddVar.l.setVisibility(8);
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(2130968613, typedValue, true);
        if (typedValue.data != 0) {
            if (z2) {
                Button button5 = ddVar.h;
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button5.getLayoutParams();
                layoutParams.gravity = 1;
                layoutParams.weight = 0.5f;
                button5.setLayoutParams(layoutParams);
            } else if (z2) {
                Button button6 = ddVar.i;
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) button6.getLayoutParams();
                layoutParams2.gravity = 1;
                layoutParams2.weight = 0.5f;
                button6.setLayoutParams(layoutParams2);
            }
        }
        if (!z2) {
            b3.setVisibility(8);
        }
        if (ddVar.r != null) {
            b.addView(ddVar.r, 0, new ViewGroup.LayoutParams(-1, -2));
            window.findViewById(2131296718).setVisibility(8);
        } else {
            ddVar.o = (ImageView) window.findViewById(16908294);
            if (!TextUtils.isEmpty(ddVar.d) && ddVar.y) {
                TextView textView2 = (TextView) window.findViewById(2131296334);
                ddVar.p = textView2;
                textView2.setText(ddVar.d);
                Drawable drawable = ddVar.n;
                if (drawable != null) {
                    ddVar.o.setImageDrawable(drawable);
                } else {
                    ddVar.p.setPadding(ddVar.o.getPaddingLeft(), ddVar.o.getPaddingTop(), ddVar.o.getPaddingRight(), ddVar.o.getPaddingBottom());
                    ddVar.o.setVisibility(8);
                }
            } else {
                window.findViewById(2131296718).setVisibility(8);
                ddVar.o.setVisibility(8);
                b.setVisibility(8);
            }
        }
        if (viewGroup.getVisibility() != 8) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (b != null && b.getVisibility() != 8) {
            i = 1;
        } else {
            i = 0;
        }
        if (b3.getVisibility() != 8) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (!z4 && (findViewById = b2.findViewById(2131296706)) != null) {
            findViewById.setVisibility(0);
        }
        if (i != 0) {
            NestedScrollView nestedScrollView2 = ddVar.m;
            if (nestedScrollView2 != null) {
                nestedScrollView2.setClipToPadding(true);
            }
            if (ddVar.e != null) {
                view = b.findViewById(2131296717);
            } else {
                view = null;
            }
            if (view != null) {
                view.setVisibility(0);
            }
        } else {
            View findViewById9 = b2.findViewById(2131296707);
            if (findViewById9 != null) {
                findViewById9.setVisibility(0);
            }
        }
        AlertController$RecycleListView alertController$RecycleListView = ddVar.e;
        if (alertController$RecycleListView != null) {
            alertController$RecycleListView.getClass();
            if (!z4 || i == 0) {
                int paddingLeft = alertController$RecycleListView.getPaddingLeft();
                if (i != 0) {
                    i2 = alertController$RecycleListView.getPaddingTop();
                } else {
                    i2 = alertController$RecycleListView.a;
                }
                int paddingRight = alertController$RecycleListView.getPaddingRight();
                if (z4) {
                    i3 = alertController$RecycleListView.getPaddingBottom();
                } else {
                    i3 = alertController$RecycleListView.b;
                }
                alertController$RecycleListView.setPadding(paddingLeft, i2, paddingRight, i3);
            }
        }
        if (!z3) {
            View view3 = ddVar.e;
            if (view3 == null) {
                view3 = ddVar.m;
            }
            if (view3 != null) {
                if (z4) {
                    i4 = 2;
                }
                View findViewById10 = window.findViewById(2131296632);
                View findViewById11 = window.findViewById(2131296631);
                WeakHashMap weakHashMap = gpc.a;
                zoc.b(view3, i | i4, 3);
                if (findViewById10 != null) {
                    b2.removeView(findViewById10);
                }
                if (findViewById11 != null) {
                    b2.removeView(findViewById11);
                }
            }
        }
        AlertController$RecycleListView alertController$RecycleListView2 = ddVar.e;
        if (alertController$RecycleListView2 != null && (listAdapter = ddVar.s) != null) {
            alertController$RecycleListView2.setAdapter(listAdapter);
            int i5 = ddVar.t;
            if (i5 > -1) {
                alertController$RecycleListView2.setItemChecked(i5, true);
                alertController$RecycleListView2.setSelection(i5);
            }
        }
    }

    @Override
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f.m;
        if (nestedScrollView != null && nestedScrollView.h(keyEvent)) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f.m;
        if (nestedScrollView != null && nestedScrollView.h(keyEvent)) {
            return true;
        }
        return super.onKeyUp(i, keyEvent);
    }

    @Override
    public final void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        dd ddVar = this.f;
        ddVar.d = charSequence;
        TextView textView = ddVar.p;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
