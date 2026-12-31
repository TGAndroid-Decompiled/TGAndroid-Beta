package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
public final class z24 extends qb9 {
    public boolean H;
    public boolean I;
    public final w34 J;
    public final v24 c;
    public long d;
    public rzc e;
    public ArrayList f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final ArrayList r = new ArrayList();
    public final ArrayList s = new ArrayList();
    public String w;
    public String x;
    public y24 y;

    public z24(w34 w34Var, Context context) {
        this.J = w34Var;
        v24 v24Var = new v24(context, w34Var.g1, new z82(this, (byte) 25), new et3(this, (byte) 6), w34Var.d2);
        this.c = v24Var;
        v24Var.setPadding(pm.M(10.0f), 0, pm.M(10.0f), pm.M(5.0f));
        v24Var.setClipToPadding(false);
        v24Var.j3.r = false;
        v24Var.setNestedScrollingEnabled(false);
        v24Var.setDrawSelection(false);
        v24Var.setOnTouchListener(new w24(this, (byte) 0));
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        int i = rc9Var.f;
        if (i != 0 && i != 4) {
            return false;
        }
        return true;
    }

    public final void E(String str, boolean z) {
        w34 w34Var = this.J;
        n24 n24Var = w34Var.T;
        long j = 0;
        if (TextUtils.isEmpty(str)) {
            this.w = null;
            vb9 adapter = n24Var.getAdapter();
            l24 l24Var = w34Var.V;
            if (adapter != l24Var) {
                n24Var.setAdapter(l24Var);
                this.H = false;
            }
            this.d = 0L;
            w34Var.b.a(false, true);
            f();
        } else {
            this.w = str.toLowerCase();
        }
        y24 y24Var = this.y;
        if (y24Var != null) {
            pm.r(y24Var);
        }
        if (!TextUtils.isEmpty(this.w)) {
            this.n.clear();
            this.I = false;
            w34Var.c0.d(true);
            y24 y24Var2 = new y24(this);
            this.y = y24Var2;
            if (z) {
                j = 300;
            }
            pm.i3(y24Var2, j);
        }
    }

    public final void F(Runnable runnable, ArrayList arrayList, boolean z) {
        String str;
        w34 w34Var = this.J;
        String[] strArr = w34Var.a1;
        if (strArr != null && strArr.length != 0) {
            str = strArr[0];
        } else {
            str = "";
        }
        String str2 = str;
        String str3 = this.w;
        if (str3 == null) {
            return;
        }
        cw6.e0(w34Var.g1).d2(true, str2, str3, new qv0((Object) this, str3, (Object) arrayList, (Object) runnable, (byte) 8), z);
    }

    @Override
    public final int b() {
        if (this.d != 0) {
            return this.f.size() + 4;
        }
        ArrayList arrayList = this.h;
        boolean isEmpty = arrayList.isEmpty();
        ArrayList arrayList2 = this.s;
        ArrayList arrayList3 = this.r;
        if (isEmpty && arrayList3.isEmpty() && arrayList2.isEmpty() && !this.H) {
            return this.J.getRecentEmoji().size() + 1;
        }
        int i = 2;
        if (arrayList.isEmpty() && arrayList3.isEmpty() && arrayList2.isEmpty()) {
            return 2;
        }
        if (!arrayList2.isEmpty()) {
            i = 3;
        } else if (arrayList.isEmpty()) {
            i = 1;
        }
        int size = arrayList.size() + i;
        if (!arrayList3.isEmpty()) {
            return arrayList3.size() + size + 1;
        }
        return size;
    }

    @Override
    public final int d(int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z24.d(int):int");
    }

    @Override
    public final void f() {
        this.c.j3.O(false);
        super.f();
    }

    @Override
    public final void t(defpackage.rc9 r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z24.t(rc9, int):void");
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        ke keVar;
        w34 w34Var = this.J;
        wue wueVar = w34Var.d2;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            ke keVar2 = new ke((byte) 19, w34Var.getContext(), this);
                            TextView textView = new TextView(w34Var.getContext());
                            of4.v(16.0f, 2131747749, 1, textView, null);
                            int i2 = ave.xf;
                            bwe.X(textView, i2, wueVar);
                            keVar2.addView(textView, g2i.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                            ImageView imageView = new ImageView(w34Var.getContext());
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232139);
                            bwe.s(imageView, i2, wueVar, PorterDuff.Mode.MULTIPLY);
                            keVar2.addView(imageView, g2i.e(48, 48, 85));
                            imageView.setOnClickListener(new i6(this, (byte) 5));
                            keVar2.setLayoutParams(new dc9(-1, -2));
                            keVar = keVar2;
                        } else {
                            View view = new View(w34Var.getContext());
                            view.setLayoutParams(new dc9(-1, pm.M(68.0f)));
                            keVar = view;
                        }
                    } else {
                        ViewGroup.LayoutParams dc9Var = new dc9(-1, pm.M(79.0f));
                        View view2 = this.c;
                        view2.setLayoutParams(dc9Var);
                        keVar = view2;
                    }
                } else {
                    keVar = new n6b(w34Var.getContext(), true, false, w34Var.d2, w34Var.l2);
                }
            } else {
                View view3 = new View(w34Var.getContext());
                view3.setLayoutParams(new dc9(-1, w34Var.f1));
                keVar = view3;
            }
        } else {
            keVar = new h34(w34Var.getContext());
        }
        return new rc9(keVar);
    }
}
