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
public final class w34 extends be9 {
    public boolean E;
    public boolean F;
    public final w44 G;
    public final r34 c;
    public long d;
    public TLRPC.StickerSet e;
    public ArrayList f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final ArrayList r = new ArrayList();
    public final ArrayList s = new ArrayList();
    public String w;
    public String x;
    public v34 y;

    public w34(w44 w44Var, Context context) {
        this.G = w44Var;
        r34 r34Var = new r34(context, w44Var.d1, new ga2(this, (byte) 25), new ow3(this, (byte) 4), w44Var.a2);
        this.c = r34Var;
        r34Var.setPadding(ul.M(10.0f), 0, ul.M(10.0f), ul.M(5.0f));
        r34Var.setClipToPadding(false);
        r34Var.h3.r = false;
        r34Var.setNestedScrollingEnabled(false);
        r34Var.setDrawSelection(false);
        r34Var.setOnTouchListener(new s34(this, (byte) 0));
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        int i = ef9Var.f;
        if (i != 0 && i != 4) {
            return false;
        }
        return true;
    }

    public final void E(String str, boolean z) {
        w44 w44Var = this.G;
        j34 j34Var = w44Var.Q;
        long j = 0;
        if (TextUtils.isEmpty(str)) {
            this.w = null;
            ie9 adapter = j34Var.getAdapter();
            g34 g34Var = w44Var.S;
            if (adapter != g34Var) {
                j34Var.setAdapter(g34Var);
                this.E = false;
            }
            this.d = 0L;
            w44Var.b.a(false, true);
            f();
        } else {
            this.w = str.toLowerCase();
        }
        v34 v34Var = this.y;
        if (v34Var != null) {
            ul.r(v34Var);
        }
        if (!TextUtils.isEmpty(this.w)) {
            this.n.clear();
            this.F = false;
            w44Var.W.d(true);
            v34 v34Var2 = new v34(this);
            this.y = v34Var2;
            if (z) {
                j = 300;
            }
            ul.f3(v34Var2, j);
        }
    }

    public final void F(Runnable runnable, ArrayList arrayList, boolean z) {
        String str;
        w44 w44Var = this.G;
        String[] strArr = w44Var.X0;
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
        yw6.d0(w44Var.d1).c2(true, str2, str3, new ov0((Object) this, str3, (Object) arrayList, (Object) runnable, (byte) 8), z);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w34.d(int):int");
    }

    @Override
    public final void f() {
        this.c.h3.O(false);
        super.f();
    }

    @Override
    public final void t(defpackage.ef9 r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w34.t(ef9, int):void");
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        ld ldVar;
        w44 w44Var = this.G;
        nvb nvbVar = w44Var.a2;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            ld ldVar2 = new ld((byte) 18, w44Var.getContext(), this);
                            TextView textView = new TextView(w44Var.getContext());
                            xg4.u(16.0f, 2131747892, 1, textView, null);
                            int i2 = svb.Df;
                            qwb.X(textView, i2, nvbVar);
                            ldVar2.addView(textView, n0f.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                            ImageView imageView = new ImageView(w44Var.getContext());
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232132);
                            qwb.s(imageView, i2, nvbVar, PorterDuff.Mode.MULTIPLY);
                            ldVar2.addView(imageView, n0f.e(48, 48, 85));
                            imageView.setOnClickListener(new h6(this, (byte) 5));
                            ldVar2.setLayoutParams(new qe9(-1, -2));
                            ldVar = ldVar2;
                        } else {
                            View view = new View(w44Var.getContext());
                            view.setLayoutParams(new qe9(-1, ul.M(68.0f)));
                            ldVar = view;
                        }
                    } else {
                        ViewGroup.LayoutParams qe9Var = new qe9(-1, ul.M(79.0f));
                        View view2 = this.c;
                        view2.setLayoutParams(qe9Var);
                        ldVar = view2;
                    }
                } else {
                    ldVar = new kbb(w44Var.getContext(), true, false, w44Var.a2, w44Var.j2);
                }
            } else {
                View view3 = new View(w44Var.getContext());
                view3.setLayoutParams(new qe9(-1, w44Var.c1));
                ldVar = view3;
            }
        } else {
            ldVar = new f44(w44Var.getContext());
        }
        return new ef9(ldVar);
    }
}
