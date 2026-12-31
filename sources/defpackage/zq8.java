package defpackage;

import android.content.Context;
import android.graphics.Path;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.PremiumPreviewFragment;
public final class zq8 extends LinearLayout {
    public final TextView a;
    public final TextView b;
    public final FrameLayout c;
    public final ya4 d;
    public final xq8 e;
    public boolean f;
    public boolean h;
    public final PremiumPreviewFragment n;

    public zq8(PremiumPreviewFragment premiumPreviewFragment, Context context) {
        super(context);
        int i;
        int i2;
        int i3;
        this.n = premiumPreviewFragment;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        boolean z = premiumPreviewFragment.k0;
        if (z) {
            i = 175;
        } else {
            i = 190;
        }
        addView(frameLayout, g2i.r(i, i, 1));
        boolean z2 = premiumPreviewFragment.l0;
        if (z) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        ya4 ya4Var = new ya4(this, context, z2 ? 1 : 0, i2, context);
        this.d = ya4Var;
        frameLayout.addView(ya4Var, g2i.c(-1.0f, -1));
        frameLayout.setClipChildren(false);
        setClipChildren(false);
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 22.0f);
        textView.setTypeface(pm.o());
        textView.setGravity(1);
        if (z) {
            i3 = 8;
        } else {
            i3 = 20;
        }
        addView(textView, g2i.q(-2, -2, 0.0f, 1, 16, i3, 16, 0));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setLineSpacing(pm.M(2.0f), 1.0f);
        textView2.setGravity(1);
        addView(textView2, g2i.q(-1, -2, 0.0f, 1, 16, 7, 16, 0));
        xq8 xq8Var = new xq8(this, context);
        this.e = xq8Var;
        xq8Var.setOverScrollMode(2);
        xq8Var.setLayoutManager(new l86());
        xq8Var.setAdapter(new st(this, context, (byte) 23));
        xq8Var.setOnItemClickListener(new si4(this, (byte) 24));
        xq8Var.setSelectorTransformer(new iw0(this, new Path(), new float[8], (byte) 2));
        setClipChildren(false);
        setClipToPadding(false);
        addView(xq8Var, g2i.k(12.0f, 16.0f, 12.0f, 4.0f, -1, -2));
        a();
        b();
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zq8.a():void");
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zq8.b():void");
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }
}
