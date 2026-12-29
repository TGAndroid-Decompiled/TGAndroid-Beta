package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class xp2 extends FrameLayout implements rle {
    public final ule a;
    public final cg0 b;
    public final TextView c;
    public final TextView d;
    public final ImageView e;

    public xp2(Context context, ule uleVar) {
        super(context);
        this.a = uleVar;
        cg0 cg0Var = new cg0(context);
        this.b = cg0Var;
        cg0Var.setRoundRadius(nm.M(9.0f));
        addView(cg0Var, euh.d(32, 32.0f, 19, 20.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(16);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTypeface(nm.o());
        textView.setTextSize(1, 16.0f);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        linearLayout.addView(textView, euh.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        linearLayout.addView(textView2, euh.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        addView(linearLayout, euh.d(-1, -2.0f, 19, 67.0f, 0.0f, 48.0f, 1.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(2131232204);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, euh.d(24, 24.0f, 21, 0.0f, 0.0f, 11.0f, 0.0f));
        updateColors();
    }

    public final void a(int i, bxb bxbVar) {
        int i2;
        if (bxbVar == null) {
            return;
        }
        dxb P0 = mk7.w1(i).P0(bxbVar.id);
        setTitle(gj3.t(bxbVar));
        if (P0 != null) {
            i2 = P0.linked_peers.size();
        } else {
            i2 = 0;
        }
        setSubtitle(fj6.G(i2, "CommunityWithChats", new Object[0]));
        this.b.g(bxbVar, new sd0(bxbVar));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.t6));
        hashSet.add(Integer.valueOf(yle.A6));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Drawable drawable = yle.P0;
        cg0 cg0Var = this.b;
        su3.a(canvas, drawable, (cg0Var.getWidth() / 2.0f) + cg0Var.getLeft(), (cg0Var.getHeight() / 2.0f) + cg0Var.getTop(), cg0Var.getHeight());
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(60.0f), 1073741824));
    }

    public void setSubtitle(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    public void setTitle(CharSequence charSequence) {
        this.c.setText(charSequence);
    }

    @Override
    public final void updateColors() {
        int i = yle.t6;
        ule uleVar = this.a;
        this.e.setColorFilter(yle.u0(i, uleVar));
        this.c.setTextColor(yle.u0(yle.A6, uleVar));
        this.d.setTextColor(yle.u0(i, uleVar));
    }
}
