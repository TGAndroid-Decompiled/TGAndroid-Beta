package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
public final class yx3 extends FrameLayout implements tqb {
    public final wqb a;
    public final FrameLayout b;
    public final ImageView c;
    public final vy9 d;
    public final l7 e;
    public final int f;
    public xx3 h;
    public boolean n;
    public final ImageView r;
    public boolean s;
    public boolean w;
    public kfc x;

    public yx3(Context context, wqb wqbVar) {
        super(context);
        this.f = -1;
        this.a = wqbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        int L = hm.L(18.0f);
        int i = brb.Af;
        Drawable b0 = brb.b0(L, brb.v0(i, wqbVar));
        wrb M = asb.M(i);
        frameLayout.setBackground(b0);
        asb.j(frameLayout, b0, M, null, wqbVar);
        frameLayout.setClipToOutline(true);
        frameLayout.setOutlineProvider(new yj((byte) 3));
        addView(frameLayout, dve.d(-1, 36.0f, 119, 10.0f, 6.0f, 10.0f, 8.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout.addView(frameLayout2, dve.d(-1, 40.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        vy9 vy9Var = new vy9();
        this.d = vy9Var;
        vy9Var.c(0, false, false);
        int i2 = brb.Bf;
        vy9Var.a(brb.v0(i2, wqbVar));
        imageView.setImageDrawable(vy9Var);
        frameLayout.addView(imageView, dve.e(36, 36, 51));
        l7 l7Var = new l7((byte) 2, context, this);
        this.e = l7Var;
        l7Var.setTextSize(1, 16.0f);
        asb.D(l7Var, i2, wqbVar);
        asb.X(l7Var, brb.G6, wqbVar);
        l7Var.setBackgroundDrawable(null);
        l7Var.setPadding(0, 0, 0, 0);
        l7Var.setMaxLines(1);
        l7Var.setLines(1);
        l7Var.setSingleLine(true);
        l7Var.setImeOptions(268435459);
        l7Var.setHint(nd6.M0(2131745532, null));
        int i3 = brb.Di;
        asb.l(l7Var, 30, i3, wqbVar);
        asb.l(l7Var, 36, i3, wqbVar);
        l7Var.setCursorSize(hm.L(20.0f));
        l7Var.setCursorWidth(1.5f);
        l7Var.setTranslationY(hm.L(-2.0f));
        frameLayout2.addView(l7Var, dve.d(-1, 40.0f, 51, 0.0f, 0.0f, 28.0f, 0.0f));
        l7Var.addTextChangedListener(new b7(this, (byte) 21));
        ImageView imageView2 = new ImageView(context);
        this.r = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new d7(wqbVar));
        int i4 = brb.i6;
        hg0 f0 = brb.f0(brb.v0(i4, wqbVar), 1, hm.L(15.0f));
        wrb M2 = asb.M(i4);
        imageView2.setBackground(f0);
        asb.j(imageView2, f0, null, M2, wqbVar);
        imageView2.setAlpha(0.0f);
        imageView2.setScaleX(0.7f);
        imageView2.setScaleY(0.7f);
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final yx3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                yx3 yx3Var = this.b;
                switch (b) {
                    case 0:
                        yx3Var.b();
                        return;
                    default:
                        byte b2 = yx3Var.d.k;
                        if (b2 == 1) {
                            yx3Var.b();
                            xx3 xx3Var = yx3Var.h;
                            if (xx3Var != null) {
                                xx3Var.I1();
                                return;
                            }
                            return;
                        } else if (b2 == 0) {
                            yx3Var.e.requestFocus();
                            return;
                        } else {
                            return;
                        }
                }
            }
        });
        frameLayout.addView(imageView2, dve.e(36, 36, 53));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final yx3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                yx3 yx3Var = this.b;
                switch (b) {
                    case 0:
                        yx3Var.b();
                        return;
                    default:
                        byte b2 = yx3Var.d.k;
                        if (b2 == 1) {
                            yx3Var.b();
                            xx3 xx3Var = yx3Var.h;
                            if (xx3Var != null) {
                                xx3Var.I1();
                                return;
                            }
                            return;
                        } else if (b2 == 0) {
                            yx3Var.e.requestFocus();
                            return;
                        } else {
                            return;
                        }
                }
            }
        });
    }

    public final void a(int i, boolean z) {
        int i2;
        l7 l7Var;
        if (this.f == i && this.h != null) {
            return;
        }
        xx3 xx3Var = this.h;
        FrameLayout frameLayout = this.b;
        if (xx3Var != null) {
            frameLayout.removeView(xx3Var);
        }
        Context context = getContext();
        if (i == 1) {
            i2 = 3;
        } else {
            i2 = 0;
        }
        xx3 xx3Var2 = new xx3(this, context, i2, this.a, z);
        this.h = xx3Var2;
        xx3Var2.setDontOccupyWidth(hm.L(16.0f) + ((int) this.e.getPaint().measureText(((Object) l7Var.getHint()) + "")));
        this.h.setOnScrollIntoOccupiedWidth(new rfc(this) {
            public final yx3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r2;
                yx3 yx3Var = this.b;
                switch (b) {
                    case 0:
                        l7 l7Var2 = yx3Var.e;
                        l7Var2.animate().cancel();
                        l7Var2.setTranslationX(-Math.max(0, ((Integer) obj).intValue()));
                        yx3Var.d(false);
                        return;
                    default:
                        m5b m5bVar = (m5b) obj;
                        xx3 xx3Var3 = yx3Var.h;
                        if (xx3Var3 != null) {
                            m5b selectedCategory = xx3Var3.getSelectedCategory();
                            xx3 xx3Var4 = yx3Var.h;
                            if (selectedCategory == m5bVar) {
                                xx3Var4.K1(null);
                                kfc kfcVar = yx3Var.x;
                                if (kfcVar != null) {
                                    kfcVar.a(null, -1);
                                    return;
                                }
                                return;
                            }
                            xx3Var4.K1(m5bVar);
                            String str = m5bVar.a;
                            int categoryIndex = yx3Var.h.getCategoryIndex();
                            kfc kfcVar2 = yx3Var.x;
                            if (kfcVar2 != null) {
                                kfcVar2.a(str, Integer.valueOf(categoryIndex));
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        this.h.setOnCategoryClick(new rfc(this) {
            public final yx3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r2;
                yx3 yx3Var = this.b;
                switch (b) {
                    case 0:
                        l7 l7Var2 = yx3Var.e;
                        l7Var2.animate().cancel();
                        l7Var2.setTranslationX(-Math.max(0, ((Integer) obj).intValue()));
                        yx3Var.d(false);
                        return;
                    default:
                        m5b m5bVar = (m5b) obj;
                        xx3 xx3Var3 = yx3Var.h;
                        if (xx3Var3 != null) {
                            m5b selectedCategory = xx3Var3.getSelectedCategory();
                            xx3 xx3Var4 = yx3Var.h;
                            if (selectedCategory == m5bVar) {
                                xx3Var4.K1(null);
                                kfc kfcVar = yx3Var.x;
                                if (kfcVar != null) {
                                    kfcVar.a(null, -1);
                                    return;
                                }
                                return;
                            }
                            xx3Var4.K1(m5bVar);
                            String str = m5bVar.a;
                            int categoryIndex = yx3Var.h.getCategoryIndex();
                            kfc kfcVar2 = yx3Var.x;
                            if (kfcVar2 != null) {
                                kfcVar2.a(str, Integer.valueOf(categoryIndex));
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        frameLayout.addView(this.h, Math.max(0, frameLayout.getChildCount() - 1), dve.d(-1, 36.0f, 51, 36.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void b() {
        this.e.setText("");
        kfc kfcVar = this.x;
        if (kfcVar != null) {
            kfcVar.a(null, -1);
        }
        xx3 xx3Var = this.h;
        if (xx3Var != null) {
            xx3Var.K1(null);
        }
    }

    public final void c(boolean z) {
        this.w = z;
        if (z) {
            this.d.b(2);
        } else {
            d(true);
        }
    }

    public final void d(boolean z) {
        int i;
        xx3 xx3Var;
        xx3 xx3Var2;
        boolean z2 = this.w;
        l7 l7Var = this.e;
        if (z2 && ((l7Var.length() != 0 || ((xx3Var2 = this.h) != null && xx3Var2.getSelectedCategory() != null)) && !z)) {
            return;
        }
        if (l7Var.length() <= 0 && ((xx3Var = this.h) == null || xx3Var.w3 <= 0.5f || ((xx3Var == null || !xx3Var.r3) && xx3Var.getSelectedCategory() == null))) {
            i = 0;
        } else {
            i = 1;
        }
        this.d.b(i);
        this.w = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(50.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            vy9 vy9Var = this.d;
            wqb wqbVar = this.a;
            if (vy9Var != null) {
                vy9Var.a(brb.v0(brb.Bf, wqbVar));
            }
            ImageView imageView = this.c;
            if (imageView != null) {
                imageView.invalidate();
            }
            l7 l7Var = this.e;
            if (l7Var != null) {
                int i = brb.Di;
                l7Var.setCursorColor(brb.v0(i, wqbVar));
                l7Var.setHandlesColor(brb.v0(i, wqbVar));
            }
            ImageView imageView2 = this.r;
            if (imageView2 != null) {
                imageView2.invalidate();
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
