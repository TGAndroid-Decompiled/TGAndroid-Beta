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
public abstract class z6b extends FrameLayout {
    public final x6b a;
    public final y6b b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final Paint h;
    public final bc0 n;
    public final sbb r;
    public final atb s;
    public t6b w;
    public final TLRPC.ChatFull x;
    public boolean y;

    public z6b(Context context, TLRPC.ChatFull chatFull, atb atbVar) {
        super(context);
        int i;
        float f;
        float f2;
        int i2;
        float f3;
        float f4;
        this.h = new Paint(1);
        this.n = new bc0((atb) null);
        this.r = new sbb(null, false);
        this.x = chatFull;
        this.s = atbVar;
        x6b x6bVar = new x6b(this, context, atbVar);
        this.a = x6bVar;
        setClipChildren(false);
        boolean z = ue6.a0;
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
        addView(x6bVar, vxe.d(46, 46.0f, i3, f, 0.0f, f2, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout i4 = nm9.i(context, 0);
        ?? eraVar = new era(context);
        this.b = eraVar;
        or7.i(eraVar);
        eraVar.setTypeface(gl.o());
        eraVar.setTextSize(16);
        eraVar.setMaxLines(1);
        eraVar.setTextColor(-16777216);
        if (ue6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        eraVar.setGravity(i2);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-16777216);
        if (!ue6.a0) {
            i4.addView((View) eraVar, vxe.q(0, -2, 1.0f, 0, 0, 0, 16, 0));
            i4.addView(textView, vxe.r(-2, -2, 80));
        } else {
            i4.addView(textView, vxe.r(-2, -2, 80));
            i4.addView((View) eraVar, vxe.q(0, -2, 1.0f, 0, 16, 0, 0, 0));
        }
        linearLayout.addView(i4, vxe.d(-1, -2.0f, 8388659, 0.0f, 7.0f, 0.0f, 0.0f));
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
        LinearLayout i5 = nm9.i(context, 0);
        if (!ue6.a0) {
            i5.addView(textView2, vxe.q(0, -2, 1.0f, 0, 0, 0, 8, 0));
            i5.addView(textView4, vxe.r(-2, -2, 16));
            i5.addView(textView3, vxe.t(-2, -2, 16, 10, 0, 0, 0));
        } else {
            i5.addView(textView3, vxe.t(-2, -2, 16, 0, 0, 10, 0));
            i5.addView(textView4, vxe.r(-2, -2, 16));
            i5.addView(textView2, vxe.q(0, -2, 1.0f, 0, 8, 0, 0, 0));
        }
        linearLayout.addView(i5, vxe.d(-1, -2.0f, 8388659, 0.0f, 3.0f, 0.0f, 9.0f));
        boolean z2 = ue6.a0;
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
        addView(linearLayout, vxe.d(-1, -2.0f, 0, f3, 0.0f, f4, 0.0f));
        int i6 = etb.j5;
        cub.W(eraVar, i6, null);
        cub.X(textView, i6, null);
        int i7 = etb.A6;
        cub.X(textView2, i7, null);
        cub.X(textView3, i7, null);
        cub.X(textView4, i7, null);
        Drawable mutate = context.getDrawable(2131231981).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        cub.x(textView4, mutate, i7, null, mode);
        Drawable mutate2 = context.getDrawable(2131231982).mutate();
        cub.x(textView3, mutate2, i7, null, mode);
        co2 co2Var = new co2(null, mutate, 0, gl.M(1.0f));
        int intrinsicWidth = mutate2.getIntrinsicWidth();
        int intrinsicHeight = mutate2.getIntrinsicHeight();
        co2Var.h = intrinsicWidth;
        co2Var.n = intrinsicHeight;
        textView4.setCompoundDrawablesWithIntrinsicBounds(co2Var, (Drawable) null, (Drawable) null, (Drawable) null);
        textView4.setCompoundDrawablePadding(gl.M(2.0f));
        co2 co2Var2 = new co2(null, mutate2, 0, gl.M(1.0f));
        int intrinsicWidth2 = mutate2.getIntrinsicWidth();
        int intrinsicHeight2 = mutate2.getIntrinsicHeight();
        co2Var2.h = intrinsicWidth2;
        co2Var2.n = intrinsicHeight2;
        textView3.setCompoundDrawablesWithIntrinsicBounds(co2Var2, (Drawable) null, (Drawable) null, (Drawable) null);
        textView3.setCompoundDrawablePadding(gl.M(2.0f));
        setWillNotDraw(false);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.y) {
            int v0 = etb.v0(etb.d7, this.s);
            Paint paint = this.h;
            paint.setColor(v0);
            if (ue6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - gl.M(72.0f), getHeight(), paint);
            } else {
                canvas.drawRect(gl.M(72.0f), getHeight() - 1, getWidth(), getHeight(), paint);
            }
        }
    }

    public ne0 getImageView() {
        return this.a;
    }

    public t6b getPostInfo() {
        return this.w;
    }

    public sbb getStoryAvatarParams() {
        return this.r;
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.g();
    }

    public void setData(p6b p6bVar) {
        TLRPC.User user = p6bVar.a;
        bc0 bc0Var = this.n;
        bc0Var.q(user);
        TLRPC.User user2 = p6bVar.a;
        x6b x6bVar = this.a;
        x6bVar.g(user2, bc0Var);
        x6bVar.setRoundRadius(gl.M(46.0f) >> 1);
        this.b.k(p6bVar.a.first_name);
        this.e.setText(p6bVar.b);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.f.setVisibility(8);
    }

    public void setImageViewAction(View.OnClickListener onClickListener) {
        this.a.setOnClickListener(onClickListener);
    }
}
