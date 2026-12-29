package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class xd9 extends FrameLayout implements rle {
    public final Paint a;
    private Path b;
    public final RectF c;
    public final float d;
    public final cg0 e;
    public final ImageView f;
    public final TextView h;
    public final View n;
    public float r;
    public final Drawable s;
    public int w;
    public af9 x;

    public xd9(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = new Paint(1);
        this.b = new Path();
        this.c = new RectF();
        this.d = nm.M(32.0f);
        View view = new View(context);
        this.n = view;
        addView(view, euh.c(-1.0f, -1));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        Drawable mutate = context.getDrawable(2131232341).mutate();
        this.s = mutate;
        imageView.setImageDrawable(mutate);
        addView(imageView, euh.i(24.0f, 24.0f, 8388627, 8.0f, 0.0f, 8.0f, 0.0f));
        cg0 cg0Var = new cg0(context);
        this.e = cg0Var;
        addView(cg0Var, euh.i(24.0f, 24.0f, 8388627, 8.0f, 0.0f, 8.0f, 0.0f));
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setImportantForAccessibility(2);
        textView.setTextColor(yle.v0(null, yle.h8, false));
        textView.setTypeface(nm.o());
        addView(textView, euh.i(-1.0f, -2.0f, 8388627, 40.0f, 0.0f, 8.0f, 0.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(nm.M(1.0f));
        setWillNotDraw(false);
        setOutlineProgress(this.r);
    }

    public final void a(int i, TLRPC.ReactionCount reactionCount) {
        int i2 = reactionCount.count;
        this.w = i2;
        this.h.setText(fj6.S(null, i2));
        af9 e = af9.e(reactionCount.reaction);
        this.x = e;
        String str = e.f;
        ImageView imageView = this.f;
        cg0 cg0Var = this.e;
        if (str != null) {
            ArrayList arrayList = zz6.e0(i).h;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                lsb lsbVar = (lsb) obj;
                if (lsbVar.reaction.equals(this.x.f)) {
                    cg0Var.o(au5.b(lsbVar.center_icon), "40_40_lastreactframe", "webp", bt3.f(lsbVar.static_icon, yle.U6, 1.0f, null), lsbVar);
                    cg0Var.setVisibility(0);
                    imageView.setVisibility(8);
                    return;
                }
            }
            return;
        }
        cg0Var.setAnimatedEmojiDrawable(new cn(0, i, this.x.g));
        cg0Var.setVisibility(0);
        imageView.setVisibility(8);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.nk));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        RectF rectF = this.c;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        float f = this.d;
        canvas.drawRoundRect(rectF, f, f, this.a);
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Button");
        accessibilityNodeInfo.setClickable(true);
        if (this.r > 0.5d) {
            accessibilityNodeInfo.setSelected(true);
        }
        af9 af9Var = this.x;
        int i = this.w;
        if (af9Var != null) {
            accessibilityNodeInfo.setText(fj6.G(i, "AccDescrNumberOfPeopleReactions", af9Var));
        } else {
            accessibilityNodeInfo.setText(fj6.G(i, "ReactionsCount", new Object[0]));
        }
    }

    public void setCounter(int i) {
        this.w = i;
        this.h.setText(fj6.S(null, i));
        this.f.setVisibility(0);
        this.e.setVisibility(8);
    }

    public void setOutlineProgress(float f) {
        this.r = f;
        int i = yle.lk;
        int v0 = yle.v0(null, i, false);
        int p = so2.p(yle.v0(null, i, false), 16);
        int i2 = yle.ok;
        int f2 = so2.f(f, yle.v0(null, yle.nk, false), yle.v0(null, i2, false));
        this.a.setColor(so2.f(f, p, v0));
        this.h.setTextColor(f2);
        this.s.setColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.MULTIPLY));
        int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        float f3 = this.d;
        View view = this.n;
        if (i3 == 0) {
            int i4 = (int) f3;
            int p2 = so2.p(yle.v0(null, i2, false), 76);
            ane.R(view, yle.h0(i4, i4, i4, i4, 0, p2, p2), null, ane.g(i2, 76), null);
        } else if (f == 0.0f) {
            int i5 = (int) f3;
            int p3 = so2.p(v0, 76);
            ane.R(view, yle.h0(i5, i5, i5, i5, 0, p3, p3), null, ane.g(i, 76), null);
        }
        invalidate();
    }

    @Override
    public final void updateColors() {
        TextView textView;
        Drawable drawable;
        Paint paint = this.a;
        if (paint != null && (textView = this.h) != null && (drawable = this.s) != null) {
            try {
                int v0 = yle.v0(null, yle.lk, false);
                int p = so2.p(v0, 16);
                int f = so2.f(this.r, yle.v0(null, yle.nk, false), yle.v0(null, yle.ok, false));
                paint.setColor(so2.f(this.r, p, v0));
                if (textView.getCurrentTextColor() != f) {
                    textView.setTextColor(f);
                    drawable.setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.MULTIPLY));
                }
                invalidate();
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
    }
}
