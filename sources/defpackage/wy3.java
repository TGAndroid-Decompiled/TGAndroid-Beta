package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
public final class wy3 extends FrameLayout implements ptb {
    public final stb a;
    public final FrameLayout b;
    public final ImageView c;
    public final o1a d;
    public final l7 e;
    public final int f;
    public vy3 h;
    public boolean n;
    public final ImageView r;
    public boolean s;
    public boolean w;
    public jic x;

    public wy3(Context context, stb stbVar) {
        super(context);
        this.f = -1;
        this.a = stbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        int M = pl.M(18.0f);
        int i = wtb.Af;
        Drawable b0 = wtb.b0(M, wtb.v0(i, stbVar));
        qub M2 = uub.M(i);
        frameLayout.setBackground(b0);
        uub.j(frameLayout, b0, M2, null, stbVar);
        frameLayout.setClipToOutline(true);
        frameLayout.setOutlineProvider(new gj((byte) 3));
        addView(frameLayout, sye.d(-1, 36.0f, 119, 10.0f, 6.0f, 10.0f, 8.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout.addView(frameLayout2, sye.d(-1, 40.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        o1a o1aVar = new o1a();
        this.d = o1aVar;
        o1aVar.c(0, false, false);
        int i2 = wtb.Bf;
        o1aVar.a(wtb.v0(i2, stbVar));
        imageView.setImageDrawable(o1aVar);
        frameLayout.addView(imageView, sye.e(36, 36, 51));
        l7 l7Var = new l7((byte) 2, context, this);
        this.e = l7Var;
        l7Var.setTextSize(1, 16.0f);
        uub.D(l7Var, i2, stbVar);
        uub.X(l7Var, wtb.G6, stbVar);
        l7Var.setBackgroundDrawable(null);
        l7Var.setPadding(0, 0, 0, 0);
        l7Var.setMaxLines(1);
        l7Var.setLines(1);
        l7Var.setSingleLine(true);
        l7Var.setImeOptions(268435459);
        l7Var.setHint(qf6.M0(2131745549, null));
        int i3 = wtb.Di;
        uub.l(l7Var, 30, i3, stbVar);
        uub.l(l7Var, 36, i3, stbVar);
        l7Var.setCursorSize(pl.M(20.0f));
        l7Var.setCursorWidth(1.5f);
        l7Var.setTranslationY(pl.M(-2.0f));
        frameLayout2.addView(l7Var, sye.d(-1, 40.0f, 51, 0.0f, 0.0f, 28.0f, 0.0f));
        l7Var.addTextChangedListener(new b7(this, (byte) 20));
        ImageView imageView2 = new ImageView(context);
        this.r = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new d7(stbVar));
        int i4 = wtb.i6;
        fg0 f0 = wtb.f0(wtb.v0(i4, stbVar), 1, pl.M(15.0f));
        qub M3 = uub.M(i4);
        imageView2.setBackground(f0);
        uub.j(imageView2, f0, null, M3, stbVar);
        imageView2.setAlpha(0.0f);
        imageView2.setScaleX(0.7f);
        imageView2.setScaleY(0.7f);
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final wy3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                wy3 wy3Var = this.b;
                switch (b) {
                    case 0:
                        wy3Var.b();
                        return;
                    default:
                        byte b2 = wy3Var.d.k;
                        if (b2 == 1) {
                            wy3Var.b();
                            vy3 vy3Var = wy3Var.h;
                            if (vy3Var != null) {
                                vy3Var.N1();
                                return;
                            }
                            return;
                        } else if (b2 == 0) {
                            wy3Var.e.requestFocus();
                            return;
                        } else {
                            return;
                        }
                }
            }
        });
        frameLayout.addView(imageView2, sye.e(36, 36, 53));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final wy3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                wy3 wy3Var = this.b;
                switch (b) {
                    case 0:
                        wy3Var.b();
                        return;
                    default:
                        byte b2 = wy3Var.d.k;
                        if (b2 == 1) {
                            wy3Var.b();
                            vy3 vy3Var = wy3Var.h;
                            if (vy3Var != null) {
                                vy3Var.N1();
                                return;
                            }
                            return;
                        } else if (b2 == 0) {
                            wy3Var.e.requestFocus();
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
        vy3 vy3Var = this.h;
        FrameLayout frameLayout = this.b;
        if (vy3Var != null) {
            frameLayout.removeView(vy3Var);
        }
        Context context = getContext();
        if (i == 1) {
            i2 = 3;
        } else {
            i2 = 0;
        }
        vy3 vy3Var2 = new vy3(this, context, i2, this.a, z);
        this.h = vy3Var2;
        vy3Var2.setDontOccupyWidth(pl.M(16.0f) + ((int) this.e.getPaint().measureText(((Object) l7Var.getHint()) + "")));
        this.h.setOnScrollIntoOccupiedWidth(new qic(this) {
            public final wy3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r2;
                wy3 wy3Var = this.b;
                switch (b) {
                    case 0:
                        l7 l7Var2 = wy3Var.e;
                        l7Var2.animate().cancel();
                        l7Var2.setTranslationX(-Math.max(0, ((Integer) obj).intValue()));
                        wy3Var.d(false);
                        return;
                    default:
                        k8b k8bVar = (k8b) obj;
                        vy3 vy3Var3 = wy3Var.h;
                        if (vy3Var3 != null) {
                            k8b selectedCategory = vy3Var3.getSelectedCategory();
                            vy3 vy3Var4 = wy3Var.h;
                            if (selectedCategory == k8bVar) {
                                vy3Var4.P1(null);
                                jic jicVar = wy3Var.x;
                                if (jicVar != null) {
                                    jicVar.a(null, -1);
                                    return;
                                }
                                return;
                            }
                            vy3Var4.P1(k8bVar);
                            String str = k8bVar.a;
                            int categoryIndex = wy3Var.h.getCategoryIndex();
                            jic jicVar2 = wy3Var.x;
                            if (jicVar2 != null) {
                                jicVar2.a(str, Integer.valueOf(categoryIndex));
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        this.h.setOnCategoryClick(new qic(this) {
            public final wy3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r2;
                wy3 wy3Var = this.b;
                switch (b) {
                    case 0:
                        l7 l7Var2 = wy3Var.e;
                        l7Var2.animate().cancel();
                        l7Var2.setTranslationX(-Math.max(0, ((Integer) obj).intValue()));
                        wy3Var.d(false);
                        return;
                    default:
                        k8b k8bVar = (k8b) obj;
                        vy3 vy3Var3 = wy3Var.h;
                        if (vy3Var3 != null) {
                            k8b selectedCategory = vy3Var3.getSelectedCategory();
                            vy3 vy3Var4 = wy3Var.h;
                            if (selectedCategory == k8bVar) {
                                vy3Var4.P1(null);
                                jic jicVar = wy3Var.x;
                                if (jicVar != null) {
                                    jicVar.a(null, -1);
                                    return;
                                }
                                return;
                            }
                            vy3Var4.P1(k8bVar);
                            String str = k8bVar.a;
                            int categoryIndex = wy3Var.h.getCategoryIndex();
                            jic jicVar2 = wy3Var.x;
                            if (jicVar2 != null) {
                                jicVar2.a(str, Integer.valueOf(categoryIndex));
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        frameLayout.addView(this.h, Math.max(0, frameLayout.getChildCount() - 1), sye.d(-1, 36.0f, 51, 36.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void b() {
        this.e.setText("");
        jic jicVar = this.x;
        if (jicVar != null) {
            jicVar.a(null, -1);
        }
        vy3 vy3Var = this.h;
        if (vy3Var != null) {
            vy3Var.P1(null);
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
        vy3 vy3Var;
        vy3 vy3Var2;
        boolean z2 = this.w;
        l7 l7Var = this.e;
        if (z2 && ((l7Var.length() != 0 || ((vy3Var2 = this.h) != null && vy3Var2.getSelectedCategory() != null)) && !z)) {
            return;
        }
        if (l7Var.length() <= 0 && ((vy3Var = this.h) == null || vy3Var.w3 <= 0.5f || ((vy3Var == null || !vy3Var.r3) && vy3Var.getSelectedCategory() == null))) {
            i = 0;
        } else {
            i = 1;
        }
        this.d.b(i);
        this.w = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(50.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            o1a o1aVar = this.d;
            stb stbVar = this.a;
            if (o1aVar != null) {
                o1aVar.a(wtb.v0(wtb.Bf, stbVar));
            }
            ImageView imageView = this.c;
            if (imageView != null) {
                imageView.invalidate();
            }
            l7 l7Var = this.e;
            if (l7Var != null) {
                int i = wtb.Di;
                l7Var.setCursorColor(wtb.v0(i, stbVar));
                l7Var.setHandlesColor(wtb.v0(i, stbVar));
            }
            ImageView imageView2 = this.r;
            if (imageView2 != null) {
                imageView2.invalidate();
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
