package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class x14 extends k99 {
    public boolean E;
    public boolean F;
    public final x24 G;
    public final s14 c;
    public long d;
    public TLRPC.StickerSet e;
    public ArrayList f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final ArrayList r = new ArrayList();
    public final ArrayList s = new ArrayList();
    public String w;
    public String x;
    public w14 y;

    public x14(x24 x24Var, Context context) {
        this.G = x24Var;
        s14 s14Var = new s14(context, x24Var.d1, new t82(this, (byte) 25), new ou3(this, (byte) 4), x24Var.a2);
        this.c = s14Var;
        s14Var.setPadding(gl.M(10.0f), 0, gl.M(10.0f), gl.M(5.0f));
        s14Var.setClipToPadding(false);
        s14Var.g3.r = false;
        s14Var.setNestedScrollingEnabled(false);
        s14Var.setDrawSelection(false);
        s14Var.setOnTouchListener(new t14(this, (byte) 0));
    }

    @Override
    public final boolean D(na9 na9Var) {
        int i = na9Var.f;
        if (i != 0 && i != 4) {
            return false;
        }
        return true;
    }

    public final void E(String str, boolean z) {
        x24 x24Var = this.G;
        k14 k14Var = x24Var.Q;
        long j = 0;
        if (TextUtils.isEmpty(str)) {
            this.w = null;
            r99 adapter = k14Var.getAdapter();
            h14 h14Var = x24Var.S;
            if (adapter != h14Var) {
                k14Var.setAdapter(h14Var);
                this.E = false;
            }
            this.d = 0L;
            x24Var.b.a(false, true);
            f();
        } else {
            this.w = str.toLowerCase();
        }
        w14 w14Var = this.y;
        if (w14Var != null) {
            gl.r(w14Var);
        }
        if (!TextUtils.isEmpty(this.w)) {
            this.n.clear();
            this.F = false;
            x24Var.W.d(true);
            w14 w14Var2 = new w14(this);
            this.y = w14Var2;
            if (z) {
                j = 300;
            }
            gl.e3(w14Var2, j);
        }
    }

    public final void F(Runnable runnable, ArrayList arrayList, boolean z) {
        String str;
        x24 x24Var = this.G;
        String[] strArr = x24Var.X0;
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
        ot6.d0(x24Var.d1).c2(true, str2, str3, new ku0((Object) this, str3, (Object) arrayList, (Object) runnable, (byte) 8), z);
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
        if (isEmpty && arrayList3.isEmpty() && arrayList2.isEmpty() && !this.E) {
            return this.G.getRecentEmoji().size() + 1;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x14.d(int):int");
    }

    @Override
    public final void f() {
        this.c.g3.O(false);
        super.f();
    }

    @Override
    public final void t(defpackage.na9 r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x14.t(na9, int):void");
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        yc ycVar;
        x24 x24Var = this.G;
        kqb kqbVar = x24Var.a2;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            yc ycVar2 = new yc((byte) 18, x24Var.getContext(), this);
                            TextView textView = new TextView(x24Var.getContext());
                            me4.u(16.0f, 2131747936, 1, textView, null);
                            int i2 = pqb.Df;
                            nrb.X(textView, i2, kqbVar);
                            ycVar2.addView(textView, que.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                            ImageView imageView = new ImageView(x24Var.getContext());
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232132);
                            nrb.s(imageView, i2, kqbVar, PorterDuff.Mode.MULTIPLY);
                            ycVar2.addView(imageView, que.e(48, 48, 85));
                            imageView.setOnClickListener(new g6(this, (byte) 5));
                            ycVar2.setLayoutParams(new z99(-1, -2));
                            ycVar = ycVar2;
                        } else {
                            View view = new View(x24Var.getContext());
                            view.setLayoutParams(new z99(-1, gl.M(68.0f)));
                            ycVar = view;
                        }
                    } else {
                        ViewGroup.LayoutParams z99Var = new z99(-1, gl.M(79.0f));
                        View view2 = this.c;
                        view2.setLayoutParams(z99Var);
                        ycVar = view2;
                    }
                } else {
                    ycVar = new j6b(x24Var.getContext(), true, false, x24Var.a2, x24Var.j2);
                }
            } else {
                View view3 = new View(x24Var.getContext());
                view3.setLayoutParams(new z99(-1, x24Var.c1));
                ycVar = view3;
            }
        } else {
            ycVar = new g24(x24Var.getContext());
        }
        return new na9(ycVar);
    }
}
