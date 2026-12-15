package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public abstract class ybb extends FrameLayout {
    public final wbb a;
    public final xbb b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final Paint h;
    public final ad0 n;
    public final rgb r;
    public final cyb s;
    public sbb w;
    public final TLRPC.ChatFull x;
    public boolean y;

    public ybb(Context context, TLRPC.ChatFull chatFull, cyb cybVar) {
        super(context);
        int i;
        float f;
        float f2;
        int i2;
        float f3;
        float f4;
        this.h = new Paint(1);
        this.n = new ad0((cyb) null);
        this.r = new rgb(null, false);
        this.x = chatFull;
        this.s = cybVar;
        wbb wbbVar = new wbb(this, context, cybVar);
        this.a = wbbVar;
        setClipChildren(false);
        boolean z = ki6.a0;
        if (!z) {
            i = 8388611;
        } else {
            i = 8388613;
        }
        int i3 = i | 16;
        if (!z) {
            f = 12.0f;
        } else {
            f = 16.0f;
        }
        if (!z) {
            f2 = 16.0f;
        } else {
            f2 = 12.0f;
        }
        addView(wbbVar, l3f.d(46, 46.0f, i3, f, 0.0f, f2, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout i4 = ss9.i(context, 0);
        ?? yvaVar = new yva(context);
        this.b = yvaVar;
        uv7.i(yvaVar);
        yvaVar.setTypeface(bm.o());
        yvaVar.setTextSize(16);
        yvaVar.setMaxLines(1);
        yvaVar.setTextColor(-16777216);
        if (ki6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        yvaVar.setGravity(i2);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-16777216);
        if (!ki6.a0) {
            i4.addView((View) yvaVar, l3f.q(0, -2, 1.0f, 0, 0, 0, 16, 0));
            i4.addView(textView, l3f.r(-2, -2, 80));
        } else {
            i4.addView(textView, l3f.r(-2, -2, 80));
            i4.addView((View) yvaVar, l3f.q(0, -2, 1.0f, 0, 16, 0, 0, 0));
        }
        linearLayout.addView(i4, l3f.d(-1, -2.0f, 8388659, 0.0f, 7.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setTextColor(-16777216);
        textView2.setLines(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        TextView textView3 = new TextView(context);
        this.d = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(-16777216);
        textView3.setGravity(16);
        TextView textView4 = new TextView(context);
        this.f = textView4;
        textView4.setTextSize(1, 13.0f);
        textView4.setTextColor(-16777216);
        textView4.setGravity(16);
        LinearLayout i5 = ss9.i(context, 0);
        if (!ki6.a0) {
            i5.addView(textView2, l3f.q(0, -2, 1.0f, 0, 0, 0, 8, 0));
            i5.addView(textView4, l3f.r(-2, -2, 16));
            i5.addView(textView3, l3f.t(-2, -2, 16, 10, 0, 0, 0));
        } else {
            i5.addView(textView3, l3f.t(-2, -2, 16, 0, 0, 10, 0));
            i5.addView(textView4, l3f.r(-2, -2, 16));
            i5.addView(textView2, l3f.q(0, -2, 1.0f, 0, 8, 0, 0, 0));
        }
        linearLayout.addView(i5, l3f.d(-1, -2.0f, 8388659, 0.0f, 3.0f, 0.0f, 9.0f));
        boolean z2 = ki6.a0;
        if (!z2) {
            f3 = 72.0f;
        } else {
            f3 = 18.0f;
        }
        if (!z2) {
            f4 = 18.0f;
        } else {
            f4 = 72.0f;
        }
        addView(linearLayout, l3f.d(-1, -2.0f, 0, f3, 0.0f, f4, 0.0f));
        int i6 = gyb.d5;
        izb.W(yvaVar, i6, null);
        izb.X(textView, i6, null);
        int i7 = gyb.u6;
        izb.X(textView2, i7, null);
        izb.X(textView3, i7, null);
        izb.X(textView4, i7, null);
        Drawable mutate = context.getDrawable(2131231983).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        izb.x(textView4, mutate, i7, null, mode);
        Drawable mutate2 = context.getDrawable(2131231984).mutate();
        izb.x(textView3, mutate2, i7, null, mode);
        lp2 lp2Var = new lp2(null, mutate, 0, bm.M(1.0f));
        int intrinsicWidth = mutate2.getIntrinsicWidth();
        int intrinsicHeight = mutate2.getIntrinsicHeight();
        lp2Var.h = intrinsicWidth;
        lp2Var.n = intrinsicHeight;
        textView4.setCompoundDrawablesWithIntrinsicBounds(lp2Var, (Drawable) null, (Drawable) null, (Drawable) null);
        textView4.setCompoundDrawablePadding(bm.M(2.0f));
        lp2 lp2Var2 = new lp2(null, mutate2, 0, bm.M(1.0f));
        int intrinsicWidth2 = mutate2.getIntrinsicWidth();
        int intrinsicHeight2 = mutate2.getIntrinsicHeight();
        lp2Var2.h = intrinsicWidth2;
        lp2Var2.n = intrinsicHeight2;
        textView3.setCompoundDrawablesWithIntrinsicBounds(lp2Var2, (Drawable) null, (Drawable) null, (Drawable) null);
        textView3.setCompoundDrawablePadding(bm.M(2.0f));
        setWillNotDraw(false);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.y) {
            int u0 = gyb.u0(gyb.X6, this.s);
            Paint paint = this.h;
            paint.setColor(u0);
            if (ki6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - bm.M(72.0f), getHeight(), paint);
            } else {
                canvas.drawRect(bm.M(72.0f), getHeight() - 1, getWidth(), getHeight(), paint);
            }
        }
    }

    public mf0 getImageView() {
        return this.a;
    }

    public sbb getPostInfo() {
        return this.w;
    }

    public rgb getStoryAvatarParams() {
        return this.r;
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.g();
    }

    public void setData(obb obbVar) {
        TLRPC.User user = obbVar.a;
        ad0 ad0Var = this.n;
        ad0Var.q(user);
        TLRPC.User user2 = obbVar.a;
        wbb wbbVar = this.a;
        wbbVar.g(user2, ad0Var);
        wbbVar.setRoundRadius(bm.M(46.0f) >> 1);
        this.b.k(obbVar.a.first_name);
        this.e.setText(obbVar.b);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.f.setVisibility(8);
    }

    public void setImageViewAction(View.OnClickListener onClickListener) {
        this.a.setOnClickListener(onClickListener);
    }
}
