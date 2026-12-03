package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
public final class vy3 extends FrameLayout implements otb {
    public final rtb a;
    public final FrameLayout b;
    public final ImageView c;
    public final n1a d;
    public final l7 e;
    public final int f;
    public uy3 h;
    public boolean n;
    public final ImageView r;
    public boolean s;
    public boolean w;
    public iic x;

    public vy3(Context context, rtb rtbVar) {
        super(context);
        this.f = -1;
        this.a = rtbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        int M = ol.M(18.0f);
        int i = wtb.Af;
        Drawable b0 = wtb.b0(M, wtb.v0(i, rtbVar));
        qub M2 = uub.M(i);
        frameLayout.setBackground(b0);
        uub.j(frameLayout, b0, M2, null, rtbVar);
        frameLayout.setClipToOutline(true);
        frameLayout.setOutlineProvider(new fj((byte) 3));
        addView(frameLayout, sye.d(-1, 36.0f, 119, 10.0f, 6.0f, 10.0f, 8.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout.addView(frameLayout2, sye.d(-1, 40.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        n1a n1aVar = new n1a();
        this.d = n1aVar;
        n1aVar.c(0, false, false);
        int i2 = wtb.Bf;
        n1aVar.a(wtb.v0(i2, rtbVar));
        imageView.setImageDrawable(n1aVar);
        frameLayout.addView(imageView, sye.e(36, 36, 51));
        l7 l7Var = new l7((byte) 2, context, this);
        this.e = l7Var;
        l7Var.setTextSize(1, 16.0f);
        uub.D(l7Var, i2, rtbVar);
        uub.X(l7Var, wtb.G6, rtbVar);
        l7Var.setBackgroundDrawable(null);
        l7Var.setPadding(0, 0, 0, 0);
        l7Var.setMaxLines(1);
        l7Var.setLines(1);
        l7Var.setSingleLine(true);
        l7Var.setImeOptions(268435459);
        l7Var.setHint(of6.M0(2131745551, null));
        int i3 = wtb.Di;
        uub.l(l7Var, 30, i3, rtbVar);
        uub.l(l7Var, 36, i3, rtbVar);
        l7Var.setCursorSize(ol.M(20.0f));
        l7Var.setCursorWidth(1.5f);
        l7Var.setTranslationY(ol.M(-2.0f));
        frameLayout2.addView(l7Var, sye.d(-1, 40.0f, 51, 0.0f, 0.0f, 28.0f, 0.0f));
        l7Var.addTextChangedListener(new b7(this, (byte) 20));
        ImageView imageView2 = new ImageView(context);
        this.r = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new d7(rtbVar));
        int i4 = wtb.i6;
        eg0 f0 = wtb.f0(wtb.v0(i4, rtbVar), 1, ol.M(15.0f));
        qub M3 = uub.M(i4);
        imageView2.setBackground(f0);
        uub.j(imageView2, f0, null, M3, rtbVar);
        imageView2.setAlpha(0.0f);
        imageView2.setScaleX(0.7f);
        imageView2.setScaleY(0.7f);
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final vy3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                vy3 vy3Var = this.b;
                switch (b) {
                    case 0:
                        vy3Var.b();
                        return;
                    default:
                        byte b2 = vy3Var.d.k;
                        if (b2 == 1) {
                            vy3Var.b();
                            uy3 uy3Var = vy3Var.h;
                            if (uy3Var != null) {
                                uy3Var.N1();
                                return;
                            }
                            return;
                        } else if (b2 == 0) {
                            vy3Var.e.requestFocus();
                            return;
                        } else {
                            return;
                        }
                }
            }
        });
        frameLayout.addView(imageView2, sye.e(36, 36, 53));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final vy3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                vy3 vy3Var = this.b;
                switch (b) {
                    case 0:
                        vy3Var.b();
                        return;
                    default:
                        byte b2 = vy3Var.d.k;
                        if (b2 == 1) {
                            vy3Var.b();
                            uy3 uy3Var = vy3Var.h;
                            if (uy3Var != null) {
                                uy3Var.N1();
                                return;
                            }
                            return;
                        } else if (b2 == 0) {
                            vy3Var.e.requestFocus();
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
        uy3 uy3Var = this.h;
        FrameLayout frameLayout = this.b;
        if (uy3Var != null) {
            frameLayout.removeView(uy3Var);
        }
        Context context = getContext();
        if (i == 1) {
            i2 = 3;
        } else {
            i2 = 0;
        }
        uy3 uy3Var2 = new uy3(this, context, i2, this.a, z);
        this.h = uy3Var2;
        uy3Var2.setDontOccupyWidth(ol.M(16.0f) + ((int) this.e.getPaint().measureText(((Object) l7Var.getHint()) + "")));
        this.h.setOnScrollIntoOccupiedWidth(new pic(this) {
            public final vy3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r2;
                vy3 vy3Var = this.b;
                switch (b) {
                    case 0:
                        l7 l7Var2 = vy3Var.e;
                        l7Var2.animate().cancel();
                        l7Var2.setTranslationX(-Math.max(0, ((Integer) obj).intValue()));
                        vy3Var.d(false);
                        return;
                    default:
                        j8b j8bVar = (j8b) obj;
                        uy3 uy3Var3 = vy3Var.h;
                        if (uy3Var3 != null) {
                            j8b selectedCategory = uy3Var3.getSelectedCategory();
                            uy3 uy3Var4 = vy3Var.h;
                            if (selectedCategory == j8bVar) {
                                uy3Var4.P1(null);
                                iic iicVar = vy3Var.x;
                                if (iicVar != null) {
                                    iicVar.a(null, -1);
                                    return;
                                }
                                return;
                            }
                            uy3Var4.P1(j8bVar);
                            String str = j8bVar.a;
                            int categoryIndex = vy3Var.h.getCategoryIndex();
                            iic iicVar2 = vy3Var.x;
                            if (iicVar2 != null) {
                                iicVar2.a(str, Integer.valueOf(categoryIndex));
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        this.h.setOnCategoryClick(new pic(this) {
            public final vy3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r2;
                vy3 vy3Var = this.b;
                switch (b) {
                    case 0:
                        l7 l7Var2 = vy3Var.e;
                        l7Var2.animate().cancel();
                        l7Var2.setTranslationX(-Math.max(0, ((Integer) obj).intValue()));
                        vy3Var.d(false);
                        return;
                    default:
                        j8b j8bVar = (j8b) obj;
                        uy3 uy3Var3 = vy3Var.h;
                        if (uy3Var3 != null) {
                            j8b selectedCategory = uy3Var3.getSelectedCategory();
                            uy3 uy3Var4 = vy3Var.h;
                            if (selectedCategory == j8bVar) {
                                uy3Var4.P1(null);
                                iic iicVar = vy3Var.x;
                                if (iicVar != null) {
                                    iicVar.a(null, -1);
                                    return;
                                }
                                return;
                            }
                            uy3Var4.P1(j8bVar);
                            String str = j8bVar.a;
                            int categoryIndex = vy3Var.h.getCategoryIndex();
                            iic iicVar2 = vy3Var.x;
                            if (iicVar2 != null) {
                                iicVar2.a(str, Integer.valueOf(categoryIndex));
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
        iic iicVar = this.x;
        if (iicVar != null) {
            iicVar.a(null, -1);
        }
        uy3 uy3Var = this.h;
        if (uy3Var != null) {
            uy3Var.P1(null);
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
        uy3 uy3Var;
        uy3 uy3Var2;
        boolean z2 = this.w;
        l7 l7Var = this.e;
        if (z2 && ((l7Var.length() != 0 || ((uy3Var2 = this.h) != null && uy3Var2.getSelectedCategory() != null)) && !z)) {
            return;
        }
        if (l7Var.length() <= 0 && ((uy3Var = this.h) == null || uy3Var.w3 <= 0.5f || ((uy3Var == null || !uy3Var.r3) && uy3Var.getSelectedCategory() == null))) {
            i = 0;
        } else {
            i = 1;
        }
        this.d.b(i);
        this.w = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(50.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            n1a n1aVar = this.d;
            rtb rtbVar = this.a;
            if (n1aVar != null) {
                n1aVar.a(wtb.v0(wtb.Bf, rtbVar));
            }
            ImageView imageView = this.c;
            if (imageView != null) {
                imageView.invalidate();
            }
            l7 l7Var = this.e;
            if (l7Var != null) {
                int i = wtb.Di;
                l7Var.setCursorColor(wtb.v0(i, rtbVar));
                l7Var.setHandlesColor(wtb.v0(i, rtbVar));
            }
            ImageView imageView2 = this.r;
            if (imageView2 != null) {
                imageView2.invalidate();
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
