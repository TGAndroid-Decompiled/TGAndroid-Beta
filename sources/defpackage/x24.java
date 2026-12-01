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
public final class x24 extends sb9 {
    public boolean E;
    public boolean F;
    public final x34 G;
    public final s24 c;
    public long d;
    public TLRPC.StickerSet e;
    public ArrayList f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final ArrayList r = new ArrayList();
    public final ArrayList s = new ArrayList();
    public String w;
    public String x;
    public w24 y;

    public x24(x34 x34Var, Context context) {
        this.G = x34Var;
        s24 s24Var = new s24(context, x34Var.d1, new o92(this, (byte) 25), new pv3(this, (byte) 4), x34Var.a2);
        this.c = s24Var;
        s24Var.setPadding(gl.M(10.0f), 0, gl.M(10.0f), gl.M(5.0f));
        s24Var.setClipToPadding(false);
        s24Var.g3.r = false;
        s24Var.setNestedScrollingEnabled(false);
        s24Var.setDrawSelection(false);
        s24Var.setOnTouchListener(new t24(this, (byte) 0));
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        int i = yc9Var.f;
        if (i != 0 && i != 4) {
            return false;
        }
        return true;
    }

    public final void E(String str, boolean z) {
        x34 x34Var = this.G;
        k24 k24Var = x34Var.Q;
        long j = 0;
        if (TextUtils.isEmpty(str)) {
            this.w = null;
            bc9 adapter = k24Var.getAdapter();
            h24 h24Var = x34Var.S;
            if (adapter != h24Var) {
                k24Var.setAdapter(h24Var);
                this.E = false;
            }
            this.d = 0L;
            x34Var.b.a(false, true);
            f();
        } else {
            this.w = str.toLowerCase();
        }
        w24 w24Var = this.y;
        if (w24Var != null) {
            gl.r(w24Var);
        }
        if (!TextUtils.isEmpty(this.w)) {
            this.n.clear();
            this.F = false;
            x34Var.W.d(true);
            w24 w24Var2 = new w24(this);
            this.y = w24Var2;
            if (z) {
                j = 300;
            }
            gl.e3(w24Var2, j);
        }
    }

    public final void F(Runnable runnable, ArrayList arrayList, boolean z) {
        String str;
        x34 x34Var = this.G;
        String[] strArr = x34Var.X0;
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
        ov6.d0(x34Var.d1).c2(true, str2, str3, new wu0((Object) this, str3, (Object) arrayList, (Object) runnable, (byte) 8), z);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x24.d(int):int");
    }

    @Override
    public final void f() {
        this.c.g3.O(false);
        super.f();
    }

    @Override
    public final void t(defpackage.yc9 r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x24.t(yc9, int):void");
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        yc ycVar;
        x34 x34Var = this.G;
        ysb ysbVar = x34Var.a2;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            yc ycVar2 = new yc((byte) 18, x34Var.getContext(), this);
                            TextView textView = new TextView(x34Var.getContext());
                            of4.v(16.0f, 2131747936, 1, textView, null);
                            int i2 = ctb.Df;
                            aub.X(textView, i2, ysbVar);
                            ycVar2.addView(textView, uxe.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                            ImageView imageView = new ImageView(x34Var.getContext());
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232132);
                            aub.s(imageView, i2, ysbVar, PorterDuff.Mode.MULTIPLY);
                            ycVar2.addView(imageView, uxe.e(48, 48, 85));
                            imageView.setOnClickListener(new g6(this, (byte) 5));
                            ycVar2.setLayoutParams(new kc9(-1, -2));
                            ycVar = ycVar2;
                        } else {
                            View view = new View(x34Var.getContext());
                            view.setLayoutParams(new kc9(-1, gl.M(68.0f)));
                            ycVar = view;
                        }
                    } else {
                        ViewGroup.LayoutParams kc9Var = new kc9(-1, gl.M(79.0f));
                        View view2 = this.c;
                        view2.setLayoutParams(kc9Var);
                        ycVar = view2;
                    }
                } else {
                    ycVar = new u8b(x34Var.getContext(), true, false, x34Var.a2, x34Var.j2);
                }
            } else {
                View view3 = new View(x34Var.getContext());
                view3.setLayoutParams(new kc9(-1, x34Var.c1));
                ycVar = view3;
            }
        } else {
            ycVar = new g34(x34Var.getContext());
        }
        return new yc9(ycVar);
    }
}
