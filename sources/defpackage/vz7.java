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
public final class vz7 extends FrameLayout implements kr7 {
    public static final List x = Arrays.asList(new sz7(0, 1, 20, 0), new sz7(0, 2, 20, 40), new sz7(1, 0, 0, 20), new sz7(1, 2, 60, 40), new sz7(2, 0, 40, 20), new sz7(2, 1, 40, 60));
    public int a;
    public final w69 b;
    public final ImageView c;
    public final ImageView d;
    public final View e;
    public final uz7 f;
    public tz7 h;
    public int n;
    public int r;
    public int s;
    public String w;

    public vz7(Context context) {
        super(context);
        this.a = 0;
        setWillNotDraw(false);
        View view = new View(context);
        this.e = view;
        view.setOnClickListener(new View.OnClickListener(this) {
            public final vz7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                vz7 vz7Var = this.b;
                switch (b) {
                    case 0:
                        vz7Var.h.a();
                        return;
                    case 1:
                        vz7Var.d((vz7Var.a + 1) % 3, true);
                        return;
                    case 2:
                        vz7Var.h.b();
                        return;
                    case 3:
                        vz7Var.h.t();
                        return;
                    default:
                        vz7Var.h.D();
                        return;
                }
            }
        });
        addView(view, vxe.d(24, 24.0f, 48, 0.0f, 0.0f, 16.0f, 0.0f));
        ?? imageView = new ImageView(context);
        this.b = imageView;
        imageView.f(2131624136, 24, 24, null);
        t69 animatedDrawable = imageView.getAnimatedDrawable();
        animatedDrawable.h = true;
        animatedDrawable.K(20);
        animatedDrawable.H(20);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final vz7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                vz7 vz7Var = this.b;
                switch (b) {
                    case 0:
                        vz7Var.h.a();
                        return;
                    case 1:
                        vz7Var.d((vz7Var.a + 1) % 3, true);
                        return;
                    case 2:
                        vz7Var.h.b();
                        return;
                    case 3:
                        vz7Var.h.t();
                        return;
                    default:
                        vz7Var.h.D();
                        return;
                }
            }
        });
        imageView.setPadding(gl.M(2.0f), gl.M(2.0f), gl.M(2.0f), gl.M(2.0f));
        addView((View) imageView, vxe.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setImageResource(2131232407);
        imageView2.setPadding(gl.M(1.0f), gl.M(1.0f), gl.M(1.0f), gl.M(1.0f));
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final vz7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                vz7 vz7Var = this.b;
                switch (b) {
                    case 0:
                        vz7Var.h.a();
                        return;
                    case 1:
                        vz7Var.d((vz7Var.a + 1) % 3, true);
                        return;
                    case 2:
                        vz7Var.h.b();
                        return;
                    case 3:
                        vz7Var.h.t();
                        return;
                    default:
                        vz7Var.h.D();
                        return;
                }
            }
        });
        addView(imageView2, vxe.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        this.d = imageView3;
        imageView3.setImageResource(2131232050);
        imageView3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView3.setBackground(etb.f0(1090519039, 1, -1));
        imageView3.setOnClickListener(new View.OnClickListener(this) {
            public final vz7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                vz7 vz7Var = this.b;
                switch (b) {
                    case 0:
                        vz7Var.h.a();
                        return;
                    case 1:
                        vz7Var.d((vz7Var.a + 1) % 3, true);
                        return;
                    case 2:
                        vz7Var.h.b();
                        return;
                    case 3:
                        vz7Var.h.t();
                        return;
                    default:
                        vz7Var.h.D();
                        return;
                }
            }
        });
        imageView3.setPadding(gl.M(2.0f), gl.M(2.0f), gl.M(2.0f), gl.M(2.0f));
        addView(imageView3, vxe.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        uz7 uz7Var = new uz7(context);
        this.f = uz7Var;
        uz7Var.setCurrent(true);
        uz7Var.setOnClickListener(new View.OnClickListener(this) {
            public final vz7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                vz7 vz7Var = this.b;
                switch (b) {
                    case 0:
                        vz7Var.h.a();
                        return;
                    case 1:
                        vz7Var.d((vz7Var.a + 1) % 3, true);
                        return;
                    case 2:
                        vz7Var.h.b();
                        return;
                    case 3:
                        vz7Var.h.t();
                        return;
                    default:
                        vz7Var.h.D();
                        return;
                }
            }
        });
        addView(uz7Var, vxe.p(-2, -2, 0.0f, 21));
    }

    public final void a(int i) {
        if (i == 0) {
            i = 2131232050;
        }
        if (this.s != i) {
            this.s = i;
            gl.M3(this.d, i);
        }
    }

    public final void b(RectF rectF) {
        uz7 uz7Var = this.f;
        rectF.set(gl.M(8.0f) + uz7Var.getLeft(), uz7Var.getTop(), gl.M(8.0f) + uz7Var.getRight(), uz7Var.getBottom());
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
        w69 w69Var = this.b;
        if (i2 == i) {
            t69 animatedDrawable = w69Var.getAnimatedDrawable();
            sz7 sz7Var = (sz7) list.get(0);
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                sz7 sz7Var2 = (sz7) it.next();
                if (this.a == sz7Var2.b) {
                    sz7Var = sz7Var2;
                    break;
                }
            }
            animatedDrawable.H(sz7Var.d);
            animatedDrawable.K(sz7Var.d);
            if (z) {
                this.h.c(i);
                return;
            }
            return;
        }
        sz7 sz7Var3 = (sz7) list.get(0);
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            sz7 sz7Var4 = (sz7) it2.next();
            if (i2 == sz7Var4.a && this.a == sz7Var4.b) {
                sz7Var3 = sz7Var4;
                break;
            }
        }
        t69 animatedDrawable2 = w69Var.getAnimatedDrawable();
        animatedDrawable2.H(sz7Var3.c);
        animatedDrawable2.K(sz7Var3.d);
        animatedDrawable2.start();
        if (z) {
            this.h.c(i);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        if (i == or7.F5 && (str = this.w) != null) {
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
            gl.M3(imageView, i2);
        } else {
            imageView.setImageResource(i2);
        }
    }

    public View getColorClickableView() {
        return this.e;
    }

    public wz1 getEmojiButton() {
        return null;
    }

    public uz7 getTypefaceCell() {
        return this.f;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        or7.e().b(this, or7.F5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        or7.e().n(this, or7.F5);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.r = getPaddingLeft();
        c(this.e);
        c(this.b);
        c(this.c);
        c(this.d);
        int measuredWidth = getMeasuredWidth() - getPaddingRight();
        uz7 uz7Var = this.f;
        uz7Var.layout(measuredWidth - uz7Var.getMeasuredWidth(), (getMeasuredHeight() - uz7Var.getMeasuredHeight()) / 2, getMeasuredWidth() - getPaddingRight(), (uz7Var.getMeasuredHeight() + getMeasuredHeight()) / 2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            uz7 uz7Var = this.f;
            if (childAt == uz7Var) {
                uz7Var.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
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

    public void setDelegate(tz7 tz7Var) {
        this.h = tz7Var;
    }

    public void setOutlineType(int i) {
        e(i, false);
    }

    public void setTypeface(String str) {
        this.w = str;
        uz7 uz7Var = this.f;
        if (uz7Var != null) {
            for (e08 e08Var : e08.a()) {
                if (e08Var.a.equals(str)) {
                    uz7Var.setTypeface(e08Var.b());
                    String str2 = e08Var.c;
                    if (str2 == null) {
                        str2 = ue6.N0(e08Var.b);
                    }
                    uz7Var.setText(str2);
                    return;
                }
            }
        }
    }

    public void setTypefaceListView(g08 g08Var) {
    }
}
