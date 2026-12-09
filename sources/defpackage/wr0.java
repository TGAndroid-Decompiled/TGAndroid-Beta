package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
import java.util.Iterator;
import org.telegram.tgnet.TLRPC;
public abstract class wr0 extends LinearLayout implements su5, zi9 {
    public final iwb a;
    public final FrameLayout b;
    public TLRPC.TL_replyKeyboardMarkup c;
    public tr0 d;
    public int e;
    public boolean f;
    public int h;
    public final ArrayList n;
    public final ScrollView r;
    public int s;
    public final GradientDrawable w;
    public int x;
    public final aj9 y;

    public wr0(Context context, iwb iwbVar) {
        super(context);
        this.n = new ArrayList();
        this.w = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, null);
        this.y = new aj9(this, t63.h, 320L);
        this.a = iwbVar;
        setOrientation(1);
        ScrollView scrollView = new ScrollView(context);
        this.r = scrollView;
        scrollView.setClipToPadding(false);
        addView(scrollView);
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        scrollView.addView(frameLayout);
        d();
    }

    @Override
    public final void b(int i) {
        if (this.s == i) {
            return;
        }
        this.s = i;
        ScrollView scrollView = this.r;
        if (scrollView.getPaddingBottom() != i) {
            scrollView.setPadding(0, 0, 0, i);
        }
        invalidate();
    }

    public final void d() {
        bm.x3(this.r, nwb.w0(nwb.zf, this.a));
        int i = 0;
        while (true) {
            ArrayList arrayList = this.n;
            if (i < arrayList.size()) {
                ((ur0) arrayList.get(i)).a();
                i++;
            } else {
                invalidate();
                return;
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        float S0 = bm.S0(this.s);
        if (S0 > 0.0f) {
            int r1 = nwb.r1(S0, nwb.w0(nwb.zf, this.a));
            int i = this.x;
            GradientDrawable gradientDrawable = this.w;
            if (i != r1) {
                gradientDrawable.setColors(new int[]{r1, nwb.r1(0.66f, r1), vo2.o(r1, 0)});
                this.x = r1;
            }
            gradientDrawable.setBounds(0, getMeasuredHeight() - this.s, getMeasuredWidth(), getMeasuredHeight());
            gradientDrawable.draw(canvas);
        }
    }

    public int getKeyboardHeight() {
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup = this.c;
        if (tL_replyKeyboardMarkup == null) {
            return 0;
        }
        if (this.f) {
            return this.e;
        }
        int M = bm.M(this.h) * tL_replyKeyboardMarkup.rows.size();
        return op9.y(4.0f, this.c.rows.size() - 1, bm.M(16.0f) + M);
    }

    @Override
    public final void h(aj9 aj9Var) {
        Iterator it = this.y.iterator();
        while (it.hasNext()) {
            rc6 rc6Var = (rc6) it.next();
            float c = rc6Var.c();
            Object obj = rc6Var.a;
            float U1 = bm.U1(0.7f, 1.0f, c);
            ((vr0) obj).setAlpha(c);
            ((vr0) obj).setScaleX(U1);
            ((vr0) obj).setScaleY(U1);
        }
    }

    public void setButtons(org.telegram.tgnet.TLRPC.TL_replyKeyboardMarkup r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wr0.setButtons(org.telegram.tgnet.TLRPC$TL_replyKeyboardMarkup):void");
    }

    public void setDelegate(tr0 tr0Var) {
        this.d = tr0Var;
    }

    public void setPanelHeight(int i) {
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup;
        int max;
        this.e = i;
        if (this.f && (tL_replyKeyboardMarkup = this.c) != null && !tL_replyKeyboardMarkup.rows.isEmpty()) {
            if (!this.f) {
                max = 44;
            } else {
                max = (int) Math.max(44.0f, (((this.e - bm.M(16.0f)) - (bm.M(4.0f) * (this.c.rows.size() - 1))) / this.c.rows.size()) / bm.p);
            }
            this.h = max;
            int M = bm.M(max);
            Iterator it = this.y.iterator();
            while (it.hasNext()) {
                rc6 rc6Var = (rc6) it.next();
                int childCount = ((vr0) rc6Var.a).getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = ((vr0) rc6Var.a).getChildAt(i2);
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
                    if (layoutParams.height != M) {
                        layoutParams.height = M;
                        childAt.setLayoutParams(layoutParams);
                    }
                }
            }
        }
    }

    @Override
    public final void a() {
    }

    @Override
    public final void c(float f) {
    }
}
