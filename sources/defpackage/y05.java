package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class y05 extends vy0 {
    public static final Object N1 = new Object();
    public final o61 A1;
    public final View B1;
    public final int C1;
    public final int D1;
    public final kd E1;
    public final LinearLayout F1;
    public final nb6 G1;
    public final GradientDrawable H1;
    public int I1;
    public float J1;
    public boolean K1;
    public boolean L1;
    public ValueAnimator M1;
    public final byte h1;
    public final ArrayList i1;
    public final ArrayList j1;
    public final HashSet k1;
    public xp1 l1;
    public boolean m1;
    public int n1;
    public String o1;
    public final HashSet p1;
    public final cv q1;
    public final wy0 r1;
    public final TextView s1;
    public final TextView t1;
    public String u1;
    public boolean v1;
    public int w1;
    public final int x1;
    public final int y1;
    public final int z1;

    public y05(Activity activity, int i, String str, String str2, HashSet hashSet, final xmc xmcVar, yxb yxbVar) {
        super(1, yxbVar, (Context) activity, true);
        this.i1 = new ArrayList();
        this.j1 = new ArrayList();
        HashSet hashSet2 = new HashSet();
        this.k1 = hashSet2;
        this.n1 = Integer.MAX_VALUE;
        this.p1 = new HashSet();
        this.u1 = "";
        this.v1 = false;
        this.w1 = 0;
        int M = bm.M(72.0f);
        this.C1 = M;
        int M2 = bm.M(99.0f);
        this.D1 = M2;
        this.I1 = bm.M(72.0f);
        this.h1 = i;
        hashSet2.addAll(hashSet);
        int u0 = cyb.u0(cyb.A6, yxbVar);
        this.x1 = u0;
        int i2 = cyb.s6;
        int u02 = cyb.u0(i2, yxbVar);
        this.y1 = u02;
        int u03 = cyb.u0(cyb.X5, yxbVar);
        this.z1 = u03;
        this.t0 = false;
        this.u0 = false;
        this.O0 = true;
        H(u03);
        kd kdVar = new kd((byte) 23, activity, this);
        this.E1 = kdVar;
        LinearLayout k = zu2.k(activity, 1);
        this.F1 = k;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i3 = cyb.b5;
        this.H1 = new GradientDrawable(orientation, new int[]{cyb.u0(i3, this.H0), cyb.u0(i3, this.H0) & 16777215});
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        textView.setTextColor(u0);
        textView.setText(str);
        frameLayout.addView(textView, h3f.d(-2, -2.0f, 19, 20.0f, 0.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        this.s1 = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(bm.o());
        textView2.setTextColor(u0);
        textView2.setGravity(17);
        textView2.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        textView2.setText(hi6.M0(2131745757, null));
        int M3 = bm.M(14.0f);
        int p1 = cyb.p1(0.06f, u0);
        int p12 = cyb.p1(0.12f, u0);
        textView2.setBackground(cyb.g0(M3, M3, M3, M3, p1, p12, p12));
        r9f.a(textView2);
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final y05 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                xmc xmcVar2 = xmcVar;
                y05 y05Var = this.b;
                switch (b) {
                    case 0:
                        y05Var.k1.clear();
                        y05Var.C0();
                        xmcVar2.a(new HashSet());
                        y05Var.dismiss();
                        return;
                    default:
                        xmcVar2.a(new HashSet(y05Var.k1));
                        y05Var.dismiss();
                        return;
                }
            }
        });
        frameLayout.addView(textView2, h3f.d(-2, 28.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        k.addView(frameLayout, h3f.o(-1, 56));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        frameLayout2.setBackground(cyb.Y(bm.M(20.0f), cyb.p1(0.06f, u0)));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(2131232531);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setColorFilter(new PorterDuffColorFilter(cyb.u0(i2, yxbVar), PorterDuff.Mode.SRC_IN));
        frameLayout2.addView(imageView, h3f.d(24, 24.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(activity);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setTextSize(1, 14.0f);
        editTextBoldCursor.setGravity(19);
        editTextBoldCursor.setTextColor(u0);
        editTextBoldCursor.setHintTextColor(cyb.u0(i2, yxbVar));
        editTextBoldCursor.setHint(str2);
        editTextBoldCursor.setSingleLine();
        editTextBoldCursor.setImeOptions(268435459);
        editTextBoldCursor.setCursorColor(cyb.u0(cyb.xi, yxbVar));
        editTextBoldCursor.setCursorSize(bm.M(18.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.addTextChangedListener(new d7(this, (byte) 24));
        frameLayout2.addView(editTextBoldCursor, h3f.d(-1, -1.0f, 119, 48.0f, 0.0f, 12.0f, 0.0f));
        k.addView(frameLayout2, h3f.k(14.0f, 0.0f, 14.0f, 3.0f, -1, 40));
        cv cvVar = new cv(this, activity, yxbVar, (byte) 24);
        this.q1 = cvVar;
        nb6 nb6Var = new nb6();
        this.G1 = nb6Var;
        cvVar.setLayoutManager(nb6Var);
        cvVar.setClipToPadding(false);
        cvVar.setOverScrollMode(2);
        cvVar.setPadding(0, M + M2, 0, bm.M(76.0f));
        wy0 wy0Var = new wy0(this, (byte) 4);
        this.r1 = wy0Var;
        cvVar.setAdapter(wy0Var);
        cvVar.setItemAnimator(new p05(this));
        cvVar.k(new br2(this, (byte) 14));
        cvVar.setOnItemClickListener(new zk4(this, (byte) 3));
        kdVar.addView(cvVar, h3f.c(-1.0f, -1));
        kdVar.addView(k, h3f.e(-1, -2, 48));
        k.setTranslationY(this.I1);
        TextView textView3 = new TextView(activity);
        this.t1 = textView3;
        textView3.setTextSize(1, 15.0f);
        textView3.setTextColor(u02);
        textView3.setGravity(17);
        textView3.setText(hi6.M0(2131747813, null));
        textView3.setVisibility(8);
        kdVar.addView(textView3, h3f.d(-1, -2.0f, 48, 24.0f, 180.0f, 24.0f, 0.0f));
        textView3.setTranslationY(this.I1);
        View view = new View(activity);
        this.B1 = view;
        view.setBackground(new GradientDrawable(orientation, new int[]{u03 & 16777215, u03, u03}));
        kdVar.addView(view, h3f.e(-1, 84, 80));
        o61 o61Var = new o61(yxbVar, activity, true);
        o61Var.setRoundRadius(24);
        this.A1 = o61Var;
        o61Var.i(hi6.M0(2131749671, null), false, true);
        o61Var.setOnClickListener(new View.OnClickListener(this) {
            public final y05 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r3;
                xmc xmcVar2 = xmcVar;
                y05 y05Var = this.b;
                switch (b) {
                    case 0:
                        y05Var.k1.clear();
                        y05Var.C0();
                        xmcVar2.a(new HashSet());
                        y05Var.dismiss();
                        return;
                    default:
                        xmcVar2.a(new HashSet(y05Var.k1));
                        y05Var.dismiss();
                        return;
                }
            }
        });
        kdVar.addView(o61Var, h3f.d(-1, 48.0f, 80, 14.0f, 0.0f, 14.0f, 14.0f));
        kdVar.setTag(2131296353, new dz(o61Var, (byte) 10));
        this.N = kdVar;
        E0(false);
    }

    @Override
    public final boolean A() {
        return false;
    }

    public final void A0() {
        int i;
        boolean z;
        String str;
        ArrayList arrayList = this.j1;
        arrayList.clear();
        ArrayList arrayList2 = this.i1;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            u05 u05Var = (u05) obj;
            if (TextUtils.isEmpty(this.u1) || ((str = u05Var.b) != null && str.toLowerCase().contains(this.u1))) {
                arrayList.add(u05Var);
            }
        }
        if (B0() && (i = this.w1) != 0) {
            if (i == 1) {
                z = true;
            } else {
                z = false;
            }
            this.v1 = z;
            Collections.sort(arrayList, new Comparator(this) {
                public final y05 b;

                {
                    this.b = this;
                }

                @Override
                public final int compare(Object obj2, Object obj3) {
                    boolean z2;
                    byte b = r2;
                    y05 y05Var = this.b;
                    u05 u05Var2 = (u05) obj2;
                    u05 u05Var3 = (u05) obj3;
                    switch (b) {
                        case 0:
                            double d = u05Var2.h;
                            boolean z3 = false;
                            if (d >= 0.0d) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            double d2 = u05Var3.h;
                            if (d2 >= 0.0d) {
                                z3 = true;
                            }
                            if (z2 != z3) {
                                if (!z2) {
                                    return 1;
                                }
                                return -1;
                            } else if (!z2) {
                                return Integer.compare(u05Var2.i, u05Var3.i);
                            } else {
                                if (y05Var.v1) {
                                    return Double.compare(d2, d);
                                }
                                return Double.compare(d, d2);
                            }
                        default:
                            HashSet hashSet = y05Var.k1;
                            return Boolean.compare(hashSet.contains(Long.valueOf(u05Var3.a)), hashSet.contains(Long.valueOf(u05Var2.a)));
                    }
                }
            });
        }
        Collections.sort(arrayList, new Comparator(this) {
            public final y05 b;

            {
                this.b = this;
            }

            @Override
            public final int compare(Object obj2, Object obj3) {
                boolean z2;
                byte b = r2;
                y05 y05Var = this.b;
                u05 u05Var2 = (u05) obj2;
                u05 u05Var3 = (u05) obj3;
                switch (b) {
                    case 0:
                        double d = u05Var2.h;
                        boolean z3 = false;
                        if (d >= 0.0d) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        double d2 = u05Var3.h;
                        if (d2 >= 0.0d) {
                            z3 = true;
                        }
                        if (z2 != z3) {
                            if (!z2) {
                                return 1;
                            }
                            return -1;
                        } else if (!z2) {
                            return Integer.compare(u05Var2.i, u05Var3.i);
                        } else {
                            if (y05Var.v1) {
                                return Double.compare(d2, d);
                            }
                            return Double.compare(d, d2);
                        }
                    default:
                        HashSet hashSet = y05Var.k1;
                        return Boolean.compare(hashSet.contains(Long.valueOf(u05Var3.a)), hashSet.contains(Long.valueOf(u05Var2.a)));
                }
            }
        });
    }

    public final boolean B0() {
        byte b = this.h1;
        if (b == 0 || b == 1) {
            return true;
        }
        return false;
    }

    public final void C0() {
        E0(true);
        this.m1 = true;
        F0();
        o05 o05Var = new o05(this, (byte) 0);
        cv cvVar = this.q1;
        cvVar.post(o05Var);
        for (int i = 0; i < cvVar.getChildCount(); i++) {
            View childAt = cvVar.getChildAt(i);
            int T = RecyclerView.T(childAt);
            if ((childAt instanceof v05) && T > 0) {
                int i2 = T - 1;
                ArrayList arrayList = this.j1;
                if (i2 < arrayList.size()) {
                    ((v05) childAt).a.a(this.k1.contains(Long.valueOf(((u05) arrayList.get(i2)).a)), true);
                }
            }
        }
        for (int i3 = 0; i3 < cvVar.getChildCount(); i3++) {
            View childAt2 = cvVar.getChildAt(i3);
            if (childAt2 instanceof w05) {
                ((w05) childAt2).a.a(y0(), true);
            }
        }
    }

    public final void D0(ArrayList arrayList) {
        ArrayList arrayList2 = this.i1;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        for (int i = 0; i < arrayList2.size(); i++) {
            ((u05) arrayList2.get(i)).i = i;
        }
        z0();
    }

    public final void E0(boolean z) {
        float f;
        float f2;
        boolean isEmpty = this.k1.isEmpty();
        TextView textView = this.s1;
        textView.setEnabled(!isEmpty);
        textView.animate().cancel();
        float f3 = 0.0f;
        float f4 = 0.6f;
        if (z) {
            ViewPropertyAnimator animate = textView.animate();
            if (!isEmpty) {
                f3 = 1.0f;
            }
            ViewPropertyAnimator alpha = animate.alpha(f3);
            if (!isEmpty) {
                f2 = 1.0f;
            } else {
                f2 = 0.6f;
            }
            ViewPropertyAnimator scaleX = alpha.scaleX(f2);
            if (!isEmpty) {
                f4 = 1.0f;
            }
            scaleX.scaleY(f4).setDuration(320L).setInterpolator(f73.h).start();
            return;
        }
        if (!isEmpty) {
            f3 = 1.0f;
        }
        textView.setAlpha(f3);
        if (!isEmpty) {
            f = 1.0f;
        } else {
            f = 0.6f;
        }
        textView.setScaleX(f);
        if (!isEmpty) {
            f4 = 1.0f;
        }
        textView.setScaleY(f4);
    }

    public final void F0() {
        ArrayList arrayList = this.j1;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            arrayList2.add(Long.valueOf(((u05) obj).a));
        }
        A0();
        if (arrayList2.isEmpty() != arrayList.isEmpty()) {
            this.r1.f();
        } else {
            q68.a(new z62(this, arrayList2, (byte) 3), true).b(new v64(this));
        }
    }

    public final void G0() {
        int i;
        View view;
        int i2;
        cv cvVar = this.q1;
        int childCount = cvVar.getChildCount();
        int i3 = this.C1;
        int i4 = 0;
        if (childCount > 0) {
            int i5 = 0;
            while (true) {
                if (i5 < childCount) {
                    view = cvVar.getChildAt(i5);
                    if (RecyclerView.T(view) == 0) {
                        break;
                    }
                    i5++;
                } else {
                    view = null;
                    break;
                }
            }
            if (view != null) {
                i4 = Math.max(0, Math.min(i3, view.getTop() - this.D1));
                i2 = cvVar.getPaddingTop() - view.getTop();
            } else {
                i2 = 1073741823;
            }
            int i6 = i4;
            i4 = i2;
            i = i6;
        } else {
            i = i3;
        }
        float d = d37.d(i4 - i3, bm.M(14.0f), 1.0f, 0.0f);
        if (i != this.I1 || d != this.J1) {
            this.I1 = i;
            this.J1 = d;
            float f = i;
            this.F1.setTranslationY(f);
            this.t1.setTranslationY(f);
            this.E1.invalidate();
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
    }

    @Override
    public final void dismiss() {
        kd kdVar = this.E1;
        if (kdVar != null) {
            kdVar.setTag(2131296353, null);
        }
        super.dismiss();
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewGroup viewGroup = this.b;
        if (viewGroup == null) {
            return;
        }
        viewGroup.setBackground(new tm5(this, (byte) 3));
    }

    public final boolean y0() {
        ArrayList arrayList = this.j1;
        if (arrayList.isEmpty()) {
            return false;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (!this.k1.contains(Long.valueOf(((u05) obj).a))) {
                return false;
            }
        }
        return true;
    }

    public final void z0() {
        int i;
        A0();
        if (this.j1.isEmpty() && !this.i1.isEmpty()) {
            i = 0;
        } else {
            i = 8;
        }
        this.t1.setVisibility(i);
        this.r1.f();
    }
}
