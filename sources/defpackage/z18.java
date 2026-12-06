package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
public final class z18 extends FrameLayout implements ut7 {
    public static final List x = Arrays.asList(new w18(0, 1, 20, 0), new w18(0, 2, 20, 40), new w18(1, 0, 0, 20), new w18(1, 2, 60, 40), new w18(2, 0, 40, 20), new w18(2, 1, 40, 60));
    public int a;
    public final g99 b;
    public final ImageView c;
    public final ImageView d;
    public final View e;
    public final y18 f;
    public x18 h;
    public int n;
    public int r;
    public int s;
    public String w;

    public z18(Context context) {
        super(context);
        this.a = 0;
        setWillNotDraw(false);
        View view = new View(context);
        this.e = view;
        view.setOnClickListener(new View.OnClickListener(this) {
            public final z18 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                z18 z18Var = this.b;
                switch (b) {
                    case 0:
                        z18Var.h.a();
                        return;
                    case 1:
                        z18Var.d((z18Var.a + 1) % 3, true);
                        return;
                    case 2:
                        z18Var.h.b();
                        return;
                    case 3:
                        z18Var.h.t();
                        return;
                    default:
                        z18Var.h.D();
                        return;
                }
            }
        });
        addView(view, n0f.d(24, 24.0f, 48, 0.0f, 0.0f, 16.0f, 0.0f));
        ?? imageView = new ImageView(context);
        this.b = imageView;
        imageView.f(2131624137, 24, 24, null);
        d99 animatedDrawable = imageView.getAnimatedDrawable();
        animatedDrawable.h = true;
        animatedDrawable.L(20);
        animatedDrawable.I(20);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final z18 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                z18 z18Var = this.b;
                switch (b) {
                    case 0:
                        z18Var.h.a();
                        return;
                    case 1:
                        z18Var.d((z18Var.a + 1) % 3, true);
                        return;
                    case 2:
                        z18Var.h.b();
                        return;
                    case 3:
                        z18Var.h.t();
                        return;
                    default:
                        z18Var.h.D();
                        return;
                }
            }
        });
        imageView.setPadding(ul.M(2.0f), ul.M(2.0f), ul.M(2.0f), ul.M(2.0f));
        addView((View) imageView, n0f.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setImageResource(2131232407);
        imageView2.setPadding(ul.M(1.0f), ul.M(1.0f), ul.M(1.0f), ul.M(1.0f));
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final z18 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                z18 z18Var = this.b;
                switch (b) {
                    case 0:
                        z18Var.h.a();
                        return;
                    case 1:
                        z18Var.d((z18Var.a + 1) % 3, true);
                        return;
                    case 2:
                        z18Var.h.b();
                        return;
                    case 3:
                        z18Var.h.t();
                        return;
                    default:
                        z18Var.h.D();
                        return;
                }
            }
        });
        addView(imageView2, n0f.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        this.d = imageView3;
        imageView3.setImageResource(2131232050);
        imageView3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView3.setBackground(svb.f0(1090519039, 1, -1));
        imageView3.setOnClickListener(new View.OnClickListener(this) {
            public final z18 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                z18 z18Var = this.b;
                switch (b) {
                    case 0:
                        z18Var.h.a();
                        return;
                    case 1:
                        z18Var.d((z18Var.a + 1) % 3, true);
                        return;
                    case 2:
                        z18Var.h.b();
                        return;
                    case 3:
                        z18Var.h.t();
                        return;
                    default:
                        z18Var.h.D();
                        return;
                }
            }
        });
        imageView3.setPadding(ul.M(2.0f), ul.M(2.0f), ul.M(2.0f), ul.M(2.0f));
        addView(imageView3, n0f.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        y18 y18Var = new y18(context);
        this.f = y18Var;
        y18Var.setCurrent(true);
        y18Var.setOnClickListener(new View.OnClickListener(this) {
            public final z18 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                z18 z18Var = this.b;
                switch (b) {
                    case 0:
                        z18Var.h.a();
                        return;
                    case 1:
                        z18Var.d((z18Var.a + 1) % 3, true);
                        return;
                    case 2:
                        z18Var.h.b();
                        return;
                    case 3:
                        z18Var.h.t();
                        return;
                    default:
                        z18Var.h.D();
                        return;
                }
            }
        });
        addView(y18Var, n0f.p(-2, -2, 0.0f, 21));
    }

    public final void a(int i) {
        if (i == 0) {
            i = 2131232050;
        }
        if (this.s != i) {
            this.s = i;
            ul.N3(this.d, i);
        }
    }

    public final void b(RectF rectF) {
        y18 y18Var = this.f;
        rectF.set(ul.M(8.0f) + y18Var.getLeft(), y18Var.getTop(), ul.M(8.0f) + y18Var.getRight(), y18Var.getBottom());
    }

    public final void c(View view) {
        if (view.getVisibility() != 8) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            int i = this.r + layoutParams.leftMargin;
            this.r = i;
            view.layout(i, (getMeasuredHeight() - layoutParams.height) / 2, this.r + layoutParams.width, (getMeasuredHeight() + layoutParams.height) / 2);
            this.r = layoutParams.width + layoutParams.rightMargin + this.r;
        }
    }

    public final void d(int i, boolean z) {
        int i2 = this.a;
        this.a = i;
        List list = x;
        g99 g99Var = this.b;
        if (i2 == i) {
            d99 animatedDrawable = g99Var.getAnimatedDrawable();
            w18 w18Var = (w18) list.get(0);
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                w18 w18Var2 = (w18) it.next();
                if (this.a == w18Var2.b) {
                    w18Var = w18Var2;
                    break;
                }
            }
            animatedDrawable.I(w18Var.d);
            animatedDrawable.L(w18Var.d);
            if (z) {
                this.h.c(i);
                return;
            }
            return;
        }
        w18 w18Var3 = (w18) list.get(0);
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            w18 w18Var4 = (w18) it2.next();
            if (i2 == w18Var4.a && this.a == w18Var4.b) {
                w18Var3 = w18Var4;
                break;
            }
        }
        d99 animatedDrawable2 = g99Var.getAnimatedDrawable();
        animatedDrawable2.I(w18Var3.c);
        animatedDrawable2.L(w18Var3.d);
        animatedDrawable2.start();
        if (z) {
            this.h.c(i);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        if (i == yt7.H5 && (str = this.w) != null) {
            setTypeface(str);
            this.w = null;
        }
    }

    public final void e(int i, boolean z) {
        int i2;
        if (this.n == i) {
            return;
        }
        this.n = i;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    i2 = 2131232295;
                } else {
                    i2 = 2131232298;
                }
            } else {
                i2 = 2131232297;
            }
        } else {
            i2 = 2131232296;
        }
        ImageView imageView = this.c;
        if (z) {
            ul.N3(imageView, i2);
        } else {
            imageView.setImageResource(i2);
        }
    }

    public View getColorClickableView() {
        return this.e;
    }

    public o02 getEmojiButton() {
        return null;
    }

    public y18 getTypefaceCell() {
        return this.f;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yt7.e().b(this, yt7.H5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yt7.e().n(this, yt7.H5);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.r = getPaddingLeft();
        c(this.e);
        c(this.b);
        c(this.c);
        c(this.d);
        int measuredWidth = getMeasuredWidth() - getPaddingRight();
        y18 y18Var = this.f;
        y18Var.layout(measuredWidth - y18Var.getMeasuredWidth(), (getMeasuredHeight() - y18Var.getMeasuredHeight()) / 2, getMeasuredWidth() - getPaddingRight(), (y18Var.getMeasuredHeight() + getMeasuredHeight()) / 2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            y18 y18Var = this.f;
            if (childAt == y18Var) {
                y18Var.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
            } else {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                childAt.measure(View.MeasureSpec.makeMeasureSpec(layoutParams.width, 1073741824), View.MeasureSpec.makeMeasureSpec(layoutParams.height, 1073741824));
                paddingLeft -= (childAt.getMeasuredWidth() + layoutParams.leftMargin) + layoutParams.rightMargin;
            }
        }
        setMeasuredDimension(size, size2);
    }

    public void setAlignment(int i) {
        d(i, false);
    }

    public void setDelegate(x18 x18Var) {
        this.h = x18Var;
    }

    public void setOutlineType(int i) {
        e(i, false);
    }

    public void setTypeface(String str) {
        this.w = str;
        y18 y18Var = this.f;
        if (y18Var != null) {
            for (i28 i28Var : i28.a()) {
                if (i28Var.a.equals(str)) {
                    y18Var.setTypeface(i28Var.b());
                    String str2 = i28Var.c;
                    if (str2 == null) {
                        str2 = fg6.N0(i28Var.b);
                    }
                    y18Var.setText(str2);
                    return;
                }
            }
        }
    }

    public void setTypefaceListView(k28 k28Var) {
    }
}
