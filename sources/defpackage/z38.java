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
public final class z38 extends FrameLayout implements nv7 {
    public static final List x = Arrays.asList(new w38(0, 1, 20, 0), new w38(0, 2, 20, 40), new w38(1, 0, 0, 20), new w38(1, 2, 60, 40), new w38(2, 0, 40, 20), new w38(2, 1, 40, 60));
    public int a;
    public final gb9 b;
    public final ImageView c;
    public final ImageView d;
    public final View e;
    public final y38 f;
    public x38 h;
    public int n;
    public int r;
    public int s;
    public String w;

    public z38(Context context) {
        super(context);
        this.a = 0;
        setWillNotDraw(false);
        View view = new View(context);
        this.e = view;
        view.setOnClickListener(new View.OnClickListener(this) {
            public final z38 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                z38 z38Var = this.b;
                switch (b) {
                    case 0:
                        z38Var.h.a();
                        return;
                    case 1:
                        z38Var.d((z38Var.a + 1) % 3, true);
                        return;
                    case 2:
                        z38Var.h.b();
                        return;
                    case 3:
                        z38Var.h.t();
                        return;
                    default:
                        z38Var.h.D();
                        return;
                }
            }
        });
        addView(view, h3f.d(24, 24.0f, 48, 0.0f, 0.0f, 16.0f, 0.0f));
        ?? imageView = new ImageView(context);
        this.b = imageView;
        imageView.f(2131624137, 24, 24, null);
        db9 animatedDrawable = imageView.getAnimatedDrawable();
        animatedDrawable.h = true;
        animatedDrawable.L(20);
        animatedDrawable.I(20);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final z38 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                z38 z38Var = this.b;
                switch (b) {
                    case 0:
                        z38Var.h.a();
                        return;
                    case 1:
                        z38Var.d((z38Var.a + 1) % 3, true);
                        return;
                    case 2:
                        z38Var.h.b();
                        return;
                    case 3:
                        z38Var.h.t();
                        return;
                    default:
                        z38Var.h.D();
                        return;
                }
            }
        });
        imageView.setPadding(bm.M(2.0f), bm.M(2.0f), bm.M(2.0f), bm.M(2.0f));
        addView((View) imageView, h3f.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setImageResource(2131232409);
        imageView2.setPadding(bm.M(1.0f), bm.M(1.0f), bm.M(1.0f), bm.M(1.0f));
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final z38 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                z38 z38Var = this.b;
                switch (b) {
                    case 0:
                        z38Var.h.a();
                        return;
                    case 1:
                        z38Var.d((z38Var.a + 1) % 3, true);
                        return;
                    case 2:
                        z38Var.h.b();
                        return;
                    case 3:
                        z38Var.h.t();
                        return;
                    default:
                        z38Var.h.D();
                        return;
                }
            }
        });
        addView(imageView2, h3f.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        this.d = imageView3;
        imageView3.setImageResource(2131232052);
        imageView3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView3.setBackground(cyb.c0(1090519039, 1, -1));
        imageView3.setOnClickListener(new View.OnClickListener(this) {
            public final z38 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                z38 z38Var = this.b;
                switch (b) {
                    case 0:
                        z38Var.h.a();
                        return;
                    case 1:
                        z38Var.d((z38Var.a + 1) % 3, true);
                        return;
                    case 2:
                        z38Var.h.b();
                        return;
                    case 3:
                        z38Var.h.t();
                        return;
                    default:
                        z38Var.h.D();
                        return;
                }
            }
        });
        imageView3.setPadding(bm.M(2.0f), bm.M(2.0f), bm.M(2.0f), bm.M(2.0f));
        addView(imageView3, h3f.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        y38 y38Var = new y38(context);
        this.f = y38Var;
        y38Var.setCurrent(true);
        y38Var.setOnClickListener(new View.OnClickListener(this) {
            public final z38 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                z38 z38Var = this.b;
                switch (b) {
                    case 0:
                        z38Var.h.a();
                        return;
                    case 1:
                        z38Var.d((z38Var.a + 1) % 3, true);
                        return;
                    case 2:
                        z38Var.h.b();
                        return;
                    case 3:
                        z38Var.h.t();
                        return;
                    default:
                        z38Var.h.D();
                        return;
                }
            }
        });
        addView(y38Var, h3f.p(-2, -2, 0.0f, 21));
    }

    public final void a(int i) {
        if (i == 0) {
            i = 2131232052;
        }
        if (this.s != i) {
            this.s = i;
            bm.O3(this.d, i);
        }
    }

    public final void b(RectF rectF) {
        y38 y38Var = this.f;
        rectF.set(bm.M(8.0f) + y38Var.getLeft(), y38Var.getTop(), bm.M(8.0f) + y38Var.getRight(), y38Var.getBottom());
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
        gb9 gb9Var = this.b;
        if (i2 == i) {
            db9 animatedDrawable = gb9Var.getAnimatedDrawable();
            w38 w38Var = (w38) list.get(0);
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                w38 w38Var2 = (w38) it.next();
                if (this.a == w38Var2.b) {
                    w38Var = w38Var2;
                    break;
                }
            }
            animatedDrawable.I(w38Var.d);
            animatedDrawable.L(w38Var.d);
            if (z) {
                this.h.c(i);
                return;
            }
            return;
        }
        w38 w38Var3 = (w38) list.get(0);
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            w38 w38Var4 = (w38) it2.next();
            if (i2 == w38Var4.a && this.a == w38Var4.b) {
                w38Var3 = w38Var4;
                break;
            }
        }
        db9 animatedDrawable2 = gb9Var.getAnimatedDrawable();
        animatedDrawable2.I(w38Var3.c);
        animatedDrawable2.L(w38Var3.d);
        animatedDrawable2.start();
        if (z) {
            this.h.c(i);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        if (i == rv7.H5 && (str = this.w) != null) {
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
                    i2 = 2131232297;
                } else {
                    i2 = 2131232300;
                }
            } else {
                i2 = 2131232299;
            }
        } else {
            i2 = 2131232298;
        }
        ImageView imageView = this.c;
        if (z) {
            bm.O3(imageView, i2);
        } else {
            imageView.setImageResource(i2);
        }
    }

    public View getColorClickableView() {
        return this.e;
    }

    public p02 getEmojiButton() {
        return null;
    }

    public y38 getTypefaceCell() {
        return this.f;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        rv7.e().b(this, rv7.H5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rv7.e().n(this, rv7.H5);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.r = getPaddingLeft();
        c(this.e);
        c(this.b);
        c(this.c);
        c(this.d);
        int measuredWidth = getMeasuredWidth() - getPaddingRight();
        y38 y38Var = this.f;
        y38Var.layout(measuredWidth - y38Var.getMeasuredWidth(), (getMeasuredHeight() - y38Var.getMeasuredHeight()) / 2, getMeasuredWidth() - getPaddingRight(), (y38Var.getMeasuredHeight() + getMeasuredHeight()) / 2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            y38 y38Var = this.f;
            if (childAt == y38Var) {
                y38Var.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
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

    public void setDelegate(x38 x38Var) {
        this.h = x38Var;
    }

    public void setOutlineType(int i) {
        e(i, false);
    }

    public void setTypeface(String str) {
        this.w = str;
        y38 y38Var = this.f;
        if (y38Var != null) {
            for (j48 j48Var : j48.a()) {
                if (j48Var.a.equals(str)) {
                    y38Var.setTypeface(j48Var.b());
                    String str2 = j48Var.c;
                    if (str2 == null) {
                        str2 = hi6.N0(j48Var.b);
                    }
                    y38Var.setText(str2);
                    return;
                }
            }
        }
    }

    public void setTypefaceListView(l48 l48Var) {
    }
}
