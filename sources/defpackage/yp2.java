package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
public final class yp2 extends FrameLayout implements hrd {
    public final krd a;
    public final vg0 b;
    public final TextView c;
    public final TextView d;
    public boolean e;
    public boolean f;
    public Drawable h;
    public ShapeDrawable n;
    public int r;

    public yp2(Context context, krd krdVar) {
        super(context);
        this.a = krdVar;
        setWillNotDraw(false);
        vg0 vg0Var = new vg0(context);
        this.b = vg0Var;
        vg0Var.setRoundRadius(an.M(8.0f));
        addView(vg0Var, tzg.d(46, 46.0f, 19, 15.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(16);
        addView(linearLayout, tzg.d(-1, -1.0f, 119, 71.0f, 0.0f, 20.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setIncludeFontPadding(false);
        textView.setGravity(16);
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(an.r1("fonts/rmedium.ttf"));
        linearLayout.addView(textView, tzg.o(-1, 20));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        textView2.setIncludeFontPadding(false);
        textView2.setGravity(16);
        textView2.setTextSize(1, 14.0f);
        linearLayout.addView(textView2, tzg.k(0.0f, 2.0f, 0.0f, 0.0f, -1, 18));
        updateColors();
    }

    public static String b(TL_wallet.nftItem nftitem, String str) {
        ArrayList<uqc> arrayList = nftitem.attributes;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            uqc uqcVar = arrayList.get(i);
            i++;
            uqc uqcVar2 = uqcVar;
            if (TextUtils.equals(uqcVar2.trait_type, str)) {
                return uqcVar2.value;
            }
        }
        return null;
    }

    public static oz5 c(TL_wallet.nftItem nftitem, boolean z) {
        TLRPC.WebDocument webDocument;
        if ((!z || (webDocument = nftitem.image_small) == null) && (webDocument = nftitem.image) == null) {
            webDocument = nftitem.image_small;
        }
        if (webDocument == null) {
            return null;
        }
        return oz5.p(r4f.c(webDocument));
    }

    public void setGrid(boolean z) {
        FrameLayout.LayoutParams d;
        float f;
        int i;
        if (this.f == z) {
            return;
        }
        this.f = z;
        if (z) {
            d = tzg.d(-1, -1.0f, 119, 3.33f, 4.0f, 3.33f, 4.0f);
        } else {
            d = tzg.d(46, 46.0f, 19, 15.0f, 0.0f, 0.0f, 0.0f);
        }
        vg0 vg0Var = this.b;
        vg0Var.setLayoutParams(d);
        if (z) {
            f = 11.0f;
        } else {
            f = 8.0f;
        }
        vg0Var.setRoundRadius(an.M(f));
        View view = (View) this.c.getParent();
        if (z) {
            i = 8;
        } else {
            i = 0;
        }
        view.setVisibility(i);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.A6));
        hashSet.add(Integer.valueOf(ord.t6));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        int u0;
        super.onDraw(canvas);
        if (this.h != null && this.n != null && (u0 = ord.u0(ord.s6, this.a)) != this.r) {
            this.r = u0;
            this.h.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            ord.B1(ord.q1(0.1f, u0), this.n);
            vg0 vg0Var = this.b;
            if (vg0Var != null) {
                vg0Var.invalidate();
            }
        }
        if (this.e) {
            if (qo6.a0) {
                M = 0.0f;
            } else {
                M = an.M(71.0f);
            }
            float f = M;
            float height = getHeight() - 1;
            int width = getWidth();
            if (qo6.a0) {
                i = an.M(71.0f);
            } else {
                i = 0;
            }
            canvas.drawRect(f, height, width - i, getHeight(), ord.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int max;
        if (!this.f) {
            max = an.M(58.0f);
        } else if (View.MeasureSpec.getMode(i2) == 1073741824) {
            max = View.MeasureSpec.getSize(i2);
        } else {
            max = Math.max(an.M(112.0f), aq2.g(this));
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(max, 1073741824));
    }

    @Override
    public final void updateColors() {
        setBackgroundColor(0);
        int i = ord.A6;
        krd krdVar = this.a;
        this.c.setTextColor(ord.u0(i, krdVar));
        this.d.setTextColor(ord.u0(ord.t6, krdVar));
    }
}
