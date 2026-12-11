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
public final class y34 extends xe9 {
    public boolean E;
    public boolean F;
    public final y44 G;
    public final t34 c;
    public long d;
    public TLRPC.StickerSet e;
    public ArrayList f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final ArrayList r = new ArrayList();
    public final ArrayList s = new ArrayList();
    public String w;
    public String x;
    public x34 y;

    public y34(y44 y44Var, Context context) {
        this.G = y44Var;
        t34 t34Var = new t34(context, y44Var.d1, new ia2(this, (byte) 25), new lw3(this, (byte) 5), y44Var.a2);
        this.c = t34Var;
        t34Var.setPadding(am.M(10.0f), 0, am.M(10.0f), am.M(5.0f));
        t34Var.setClipToPadding(false);
        t34Var.h3.r = false;
        t34Var.setNestedScrollingEnabled(false);
        t34Var.setDrawSelection(false);
        t34Var.setOnTouchListener(new u34(this, (byte) 0));
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        int i = zf9Var.f;
        if (i != 0 && i != 4) {
            return false;
        }
        return true;
    }

    public final void E(String str, boolean z) {
        y44 y44Var = this.G;
        l34 l34Var = y44Var.Q;
        long j = 0;
        if (TextUtils.isEmpty(str)) {
            this.w = null;
            df9 adapter = l34Var.getAdapter();
            i34 i34Var = y44Var.S;
            if (adapter != i34Var) {
                l34Var.setAdapter(i34Var);
                this.E = false;
            }
            this.d = 0L;
            y44Var.b.a(false, true);
            f();
        } else {
            this.w = str.toLowerCase();
        }
        x34 x34Var = this.y;
        if (x34Var != null) {
            am.r(x34Var);
        }
        if (!TextUtils.isEmpty(this.w)) {
            this.n.clear();
            this.F = false;
            y44Var.W.d(true);
            x34 x34Var2 = new x34(this);
            this.y = x34Var2;
            if (z) {
                j = 300;
            }
            am.g3(x34Var2, j);
        }
    }

    public final void F(Runnable runnable, ArrayList arrayList, boolean z) {
        String str;
        y44 y44Var = this.G;
        String[] strArr = y44Var.X0;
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
        rx6.d0(y44Var.d1).c2(true, str2, str3, new tv0((Object) this, str3, (Object) arrayList, (Object) runnable, (byte) 8), z);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y34.d(int):int");
    }

    @Override
    public final void f() {
        this.c.h3.O(false);
        super.f();
    }

    @Override
    public final void t(defpackage.zf9 r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y34.t(zf9, int):void");
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        jd jdVar;
        y44 y44Var = this.G;
        ewb ewbVar = y44Var.a2;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            jd jdVar2 = new jd((byte) 18, y44Var.getContext(), this);
                            TextView textView = new TextView(y44Var.getContext());
                            ah4.u(16.0f, 2131747875, 1, textView, null);
                            int i2 = jwb.Df;
                            hxb.X(textView, i2, ewbVar);
                            jdVar2.addView(textView, b1f.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                            ImageView imageView = new ImageView(y44Var.getContext());
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232134);
                            hxb.s(imageView, i2, ewbVar, PorterDuff.Mode.MULTIPLY);
                            jdVar2.addView(imageView, b1f.e(48, 48, 85));
                            imageView.setOnClickListener(new h6(this, (byte) 5));
                            jdVar2.setLayoutParams(new lf9(-1, -2));
                            jdVar = jdVar2;
                        } else {
                            View view = new View(y44Var.getContext());
                            view.setLayoutParams(new lf9(-1, am.M(68.0f)));
                            jdVar = view;
                        }
                    } else {
                        ViewGroup.LayoutParams lf9Var = new lf9(-1, am.M(79.0f));
                        View view2 = this.c;
                        view2.setLayoutParams(lf9Var);
                        jdVar = view2;
                    }
                } else {
                    jdVar = new bcb(y44Var.getContext(), true, false, y44Var.a2, y44Var.j2);
                }
            } else {
                View view3 = new View(y44Var.getContext());
                view3.setLayoutParams(new lf9(-1, y44Var.c1));
                jdVar = view3;
            }
        } else {
            jdVar = new h44(y44Var.getContext());
        }
        return new zf9(jdVar);
    }
}
