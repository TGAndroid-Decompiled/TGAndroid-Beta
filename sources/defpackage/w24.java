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
public final class w24 extends tb9 {
    public boolean E;
    public boolean F;
    public final w34 G;
    public final r24 c;
    public long d;
    public TLRPC.StickerSet e;
    public ArrayList f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final ArrayList r = new ArrayList();
    public final ArrayList s = new ArrayList();
    public String w;
    public String x;
    public v24 y;

    public w24(w34 w34Var, Context context) {
        this.G = w34Var;
        r24 r24Var = new r24(context, w34Var.d1, new o92(this, (byte) 25), new ov3(this, (byte) 4), w34Var.a2);
        this.c = r24Var;
        r24Var.setPadding(gl.M(10.0f), 0, gl.M(10.0f), gl.M(5.0f));
        r24Var.setClipToPadding(false);
        r24Var.g3.r = false;
        r24Var.setNestedScrollingEnabled(false);
        r24Var.setDrawSelection(false);
        r24Var.setOnTouchListener(new s24(this, (byte) 0));
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        int i = zc9Var.f;
        if (i != 0 && i != 4) {
            return false;
        }
        return true;
    }

    public final void E(String str, boolean z) {
        w34 w34Var = this.G;
        j24 j24Var = w34Var.Q;
        long j = 0;
        if (TextUtils.isEmpty(str)) {
            this.w = null;
            cc9 adapter = j24Var.getAdapter();
            g24 g24Var = w34Var.S;
            if (adapter != g24Var) {
                j24Var.setAdapter(g24Var);
                this.E = false;
            }
            this.d = 0L;
            w34Var.b.a(false, true);
            f();
        } else {
            this.w = str.toLowerCase();
        }
        v24 v24Var = this.y;
        if (v24Var != null) {
            gl.r(v24Var);
        }
        if (!TextUtils.isEmpty(this.w)) {
            this.n.clear();
            this.F = false;
            w34Var.W.d(true);
            v24 v24Var2 = new v24(this);
            this.y = v24Var2;
            if (z) {
                j = 300;
            }
            gl.e3(v24Var2, j);
        }
    }

    public final void F(Runnable runnable, ArrayList arrayList, boolean z) {
        String str;
        w34 w34Var = this.G;
        String[] strArr = w34Var.X0;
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
        nv6.d0(w34Var.d1).c2(true, str2, str3, new wu0((Object) this, str3, (Object) arrayList, (Object) runnable, (byte) 8), z);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w24.d(int):int");
    }

    @Override
    public final void f() {
        this.c.g3.O(false);
        super.f();
    }

    @Override
    public final void t(defpackage.zc9 r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w24.t(zc9, int):void");
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        yc ycVar;
        w34 w34Var = this.G;
        atb atbVar = w34Var.a2;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            yc ycVar2 = new yc((byte) 18, w34Var.getContext(), this);
                            TextView textView = new TextView(w34Var.getContext());
                            nf4.v(16.0f, 2131747934, 1, textView, null);
                            int i2 = etb.Df;
                            cub.X(textView, i2, atbVar);
                            ycVar2.addView(textView, vxe.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                            ImageView imageView = new ImageView(w34Var.getContext());
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232132);
                            cub.s(imageView, i2, atbVar, PorterDuff.Mode.MULTIPLY);
                            ycVar2.addView(imageView, vxe.e(48, 48, 85));
                            imageView.setOnClickListener(new g6(this, (byte) 5));
                            ycVar2.setLayoutParams(new lc9(-1, -2));
                            ycVar = ycVar2;
                        } else {
                            View view = new View(w34Var.getContext());
                            view.setLayoutParams(new lc9(-1, gl.M(68.0f)));
                            ycVar = view;
                        }
                    } else {
                        ViewGroup.LayoutParams lc9Var = new lc9(-1, gl.M(79.0f));
                        View view2 = this.c;
                        view2.setLayoutParams(lc9Var);
                        ycVar = view2;
                    }
                } else {
                    ycVar = new v8b(w34Var.getContext(), true, false, w34Var.a2, w34Var.j2);
                }
            } else {
                View view3 = new View(w34Var.getContext());
                view3.setLayoutParams(new lc9(-1, w34Var.c1));
                ycVar = view3;
            }
        } else {
            ycVar = new f34(w34Var.getContext());
        }
        return new zc9(ycVar);
    }
}
