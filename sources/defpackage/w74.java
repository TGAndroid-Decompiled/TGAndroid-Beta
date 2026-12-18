package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
public abstract class w74 extends FrameLayout implements c6c, df4 {
    public ValueAnimator H;
    public b24 I;
    public boolean J;
    public final i84 K;
    public final fo0 a;
    public final byte b;
    public final uca c;
    public final u74 d;
    public final View e;
    public final View f;
    public final ImageView h;
    public final FrameLayout n;
    public final v74 r;
    public final gfa s;
    public final View w;
    public float x;
    public boolean y;

    public w74(i84 i84Var, Context context, int i) {
        super(context);
        int x;
        int x2;
        int x3;
        int x4;
        u74 u74Var;
        ImageView.ScaleType scaleType;
        int i2;
        float f;
        int i3;
        this.K = i84Var;
        this.a = new fo0(0, this, i83.g, 200L, false);
        this.y = false;
        l7c l7cVar = m7c.a;
        this.b = i;
        View view = new View(context);
        this.e = view;
        view.setVisibility(4);
        int i4 = j6c.wf;
        f6c f6cVar = i84Var.d2;
        boolean z = i84Var.l2;
        m7c.h(i4, f6cVar, view);
        addView(view, new FrameLayout.LayoutParams(-1, cm.h1(), 83));
        View view2 = new View(context);
        this.f = view2;
        if (i84Var.y0) {
            m7c.h(j6c.tf, f6cVar, view2);
        }
        addView(view2, new FrameLayout.LayoutParams(-1, i84Var.f1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n = frameLayout;
        int M = cm.M(18.0f);
        if (z) {
            x = i84Var.t(0.06f);
        } else {
            x = i84Var.x(j6c.uf);
        }
        frameLayout.setBackground(j6c.Y(M, x));
        frameLayout.setClipToOutline(true);
        tj tjVar = t2d.a;
        frameLayout.setOutlineProvider(new r2d(0, cm.M(18.0f)));
        if (i == 2) {
            addView(frameLayout, zdf.d(-1, 36.0f, 119, 10.0f, 8.0f, 10.0f, 8.0f));
        } else {
            addView(frameLayout, zdf.d(-1, 36.0f, 119, 10.0f, 6.0f, 10.0f, 8.0f));
        }
        gfa gfaVar = new gfa((byte) 14, context, this);
        this.s = gfaVar;
        frameLayout.addView(gfaVar, zdf.d(-1, 40.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        uca ucaVar = new uca();
        this.c = ucaVar;
        ucaVar.c(0, false, false);
        if (z) {
            x2 = i84Var.t(0.4f);
        } else {
            x2 = i84Var.x(j6c.vf);
        }
        ucaVar.a(x2);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType2);
        imageView.setImageDrawable(ucaVar);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final w74 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                w74 w74Var = this.b;
                switch (b) {
                    case 0:
                        v74 v74Var = w74Var.r;
                        u74 u74Var2 = w74Var.d;
                        if (w74Var.c.k == 1) {
                            u74Var2.setText("");
                            w74Var.b(null, false);
                            if (v74Var != null) {
                                v74Var.N1();
                                v74Var.P1(null);
                                v74Var.Q1(true, true);
                            }
                            w74Var.f(false);
                            u74Var2.clearAnimation();
                            u74Var2.animate().translationX(0.0f).setInterpolator(i83.h).start();
                            w74Var.c(false);
                            return;
                        }
                        return;
                    default:
                        u74 u74Var3 = w74Var.d;
                        u74Var3.setText("");
                        w74Var.b(null, false);
                        v74 v74Var2 = w74Var.r;
                        if (v74Var2 != null) {
                            v74Var2.N1();
                            v74Var2.P1(null);
                            v74Var2.Q1(true, true);
                        }
                        w74Var.f(false);
                        u74Var3.clearAnimation();
                        u74Var3.animate().translationX(0.0f).setInterpolator(i83.h).start();
                        w74Var.c(false);
                        return;
                }
            }
        });
        frameLayout.addView(imageView, zdf.e(36, 36, 51));
        u74 u74Var2 = new u74(this, context, i);
        this.d = u74Var2;
        u74Var2.setTextSize(1, 16.0f);
        if (z) {
            x3 = i84Var.t(0.45f);
        } else {
            x3 = i84Var.x(j6c.vf);
        }
        u74Var2.setHintTextColor(x3);
        if (z) {
            x4 = i84Var.t(0.8f);
        } else {
            x4 = i84Var.x(j6c.A6);
        }
        u74Var2.setTextColor(x4);
        u74Var2.setBackgroundDrawable(null);
        u74Var2.setPadding(0, 0, 0, 0);
        u74Var2.setMaxLines(1);
        u74Var2.setLines(1);
        u74Var2.setSingleLine(true);
        u74Var2.setImeOptions(268435459);
        u74Var2.setHint(on6.M0(2131745440, null));
        m7c.l(u74Var2, 30, j6c.vi, f6cVar);
        u74Var2.setCursorSize(cm.M(20.0f));
        u74Var2.setCursorWidth(1.5f);
        u74Var2.setTranslationY(cm.M(-2.0f));
        gfaVar.addView(u74Var2, zdf.d(-1, 40.0f, 51, 0.0f, 0.0f, 28.0f, 0.0f));
        u74Var2.addTextChangedListener(new d7(this, (byte) 20));
        if (i84Var.y0) {
            View view3 = new View(context);
            this.w = view3;
            Drawable e = y40.e(context, 2131231235);
            i7c p = m7c.p(j6c.tf, j6c.uf);
            u74Var = u74Var2;
            scaleType = scaleType2;
            i2 = 3;
            f = 16.0f;
            m7c.k(this, e, p.a, p.b, 4, 0.0f, f6cVar, PorterDuff.Mode.MULTIPLY);
            view3.setBackground(e);
            view3.setAlpha(0.0f);
            gfaVar.addView(view3, zdf.e(18, -1, 3));
        } else {
            u74Var = u74Var2;
            scaleType = scaleType2;
            i2 = 3;
            f = 16.0f;
        }
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new f7(this));
        int i5 = j6c.c6;
        w2a c0 = j6c.c0(j6c.u0(i5, f6cVar), 1, cm.M(15.0f));
        i7c M2 = m7c.M(i5);
        imageView2.setBackground(c0);
        m7c.j(imageView2, c0, null, M2, f6cVar);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final w74 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view32) {
                byte b = r2;
                w74 w74Var = this.b;
                switch (b) {
                    case 0:
                        v74 v74Var = w74Var.r;
                        u74 u74Var22 = w74Var.d;
                        if (w74Var.c.k == 1) {
                            u74Var22.setText("");
                            w74Var.b(null, false);
                            if (v74Var != null) {
                                v74Var.N1();
                                v74Var.P1(null);
                                v74Var.Q1(true, true);
                            }
                            w74Var.f(false);
                            u74Var22.clearAnimation();
                            u74Var22.animate().translationX(0.0f).setInterpolator(i83.h).start();
                            w74Var.c(false);
                            return;
                        }
                        return;
                    default:
                        u74 u74Var3 = w74Var.d;
                        u74Var3.setText("");
                        w74Var.b(null, false);
                        v74 v74Var2 = w74Var.r;
                        if (v74Var2 != null) {
                            v74Var2.N1();
                            v74Var2.P1(null);
                            v74Var2.Q1(true, true);
                        }
                        w74Var.f(false);
                        u74Var3.clearAnimation();
                        u74Var3.animate().translationX(0.0f).setInterpolator(i83.h).start();
                        w74Var.c(false);
                        return;
                }
            }
        });
        frameLayout.addView(imageView2, zdf.e(36, 36, 53));
        if (i == 1 && (!i84Var.g2 || !ztc.h(ztc.w0).p())) {
            return;
        }
        if (i == 0) {
            i3 = i2;
        } else {
            i3 = 0;
        }
        v74 v74Var = new v74(this, context, i3, i84Var.d2, i);
        this.r = v74Var;
        v74Var.I3 = z;
        TextPaint paint = u74Var.getPaint();
        v74Var.setDontOccupyWidth(cm.M(f) + ((int) paint.measureText(((Object) u74Var.getHint()) + "")));
        if (i84Var.y0) {
            m7c.i(v74Var, m7c.p(j6c.tf, j6c.uf), f6cVar);
        }
        v74Var.setOnScrollIntoOccupiedWidth(new yvc(this) {
            public final w74 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                boolean z2;
                byte b = r2;
                w74 w74Var = this.b;
                switch (b) {
                    case 0:
                        Integer num = (Integer) obj;
                        w74Var.d.setTranslationX(-Math.max(0, num.intValue()));
                        if (num.intValue() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        w74Var.c(z2);
                        w74Var.g(false);
                        return;
                    default:
                        ikb ikbVar = (ikb) obj;
                        i84 i84Var2 = w74Var.K;
                        v74 v74Var2 = w74Var.r;
                        if (ikbVar == null) {
                            w74Var.c(false);
                            v74Var2.P1(null);
                            i84Var2.s0.d.setText("");
                            i84Var2.m0.g1(0, 0);
                            return;
                        } else if (v74Var2.getSelectedCategory() == ikbVar) {
                            w74Var.b(null, false);
                            v74Var2.P1(null);
                            return;
                        } else {
                            w74Var.b(ikbVar.a, false);
                            v74Var2.P1(ikbVar);
                            return;
                        }
                }
            }
        });
        v74Var.setOnTouchListener(new e74(this, (byte) 1));
        v74Var.setOnCategoryClick(new yvc(this) {
            public final w74 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                boolean z2;
                byte b = r2;
                w74 w74Var = this.b;
                switch (b) {
                    case 0:
                        Integer num = (Integer) obj;
                        w74Var.d.setTranslationX(-Math.max(0, num.intValue()));
                        if (num.intValue() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        w74Var.c(z2);
                        w74Var.g(false);
                        return;
                    default:
                        ikb ikbVar = (ikb) obj;
                        i84 i84Var2 = w74Var.K;
                        v74 v74Var2 = w74Var.r;
                        if (ikbVar == null) {
                            w74Var.c(false);
                            v74Var2.P1(null);
                            i84Var2.s0.d.setText("");
                            i84Var2.m0.g1(0, 0);
                            return;
                        } else if (v74Var2.getSelectedCategory() == ikbVar) {
                            w74Var.b(null, false);
                            v74Var2.P1(null);
                            return;
                        } else {
                            w74Var.b(ikbVar.a, false);
                            v74Var2.P1(ikbVar);
                            return;
                        }
                }
            }
        });
        frameLayout.addView(v74Var, zdf.d(-1, 36.0f, 51, 36.0f, 0.0f, 0.0f, 0.0f));
    }

    @Override
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        int i2;
        if (i == 0) {
            View view = this.e;
            view.setAlpha(f);
            if (f > 0.0f) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            view.setVisibility(i2);
        }
    }

    public final void a() {
        cm.w1(this.d);
    }

    public final void b(String str, boolean z) {
        i84 i84Var = this.K;
        byte b = this.b;
        if (b == 0) {
            d84 d84Var = i84Var.D0;
            c84 c84Var = d84Var.S;
            i84 i84Var2 = d84Var.U;
            v54 v54Var = i84Var2.K0;
            s54 s54Var = i84Var2.H0;
            if (d84Var.P != 0) {
                ConnectionsManager.getInstance(i84Var2.g1).cancelRequest(d84Var.P, true);
                d84Var.P = 0;
            }
            if (TextUtils.isEmpty(str)) {
                d84Var.R = null;
                d84Var.I.clear();
                d84Var.L.clear();
                d84Var.O = new ArrayList();
                gn9 adapter = s54Var.getAdapter();
                a84 a84Var = i84Var2.C0;
                if (adapter != a84Var) {
                    s54Var.setAdapter(a84Var);
                }
                d84Var.d = 0L;
                i84Var2.a.a(false, true);
                d84Var.f();
                v54Var.d(false);
            } else {
                d84Var.R = str.toLowerCase();
                v54Var.d(true);
            }
            cm.r(c84Var);
            cm.g3(c84Var, 300L);
        } else if (b == 1) {
            i84Var.W.E(str, z);
        } else if (b == 2) {
            i84Var.n0.G(str, z);
        }
    }

    public final void c(boolean z) {
        float f;
        if (z == this.y) {
            return;
        }
        this.y = z;
        ValueAnimator valueAnimator = this.H;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f2 = this.x;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.H = ofFloat;
        ofFloat.addUpdateListener(new h12(this, (byte) 28));
        this.H.setDuration(120L);
        this.H.setInterpolator(i83.h);
        this.H.start();
    }

    public final void d(boolean z) {
        this.J = z;
        if (z) {
            this.c.b(2);
        } else {
            g(true);
        }
    }

    public final void e(boolean z, boolean z2) {
        this.a.a(z, z2);
    }

    public final void f(boolean z) {
        b24 b24Var = this.I;
        if (z) {
            if (b24Var == null) {
                b24 b24Var2 = new b24(this, (byte) 8);
                this.I = b24Var2;
                cm.g3(b24Var2, 340L);
                return;
            }
            return;
        }
        if (b24Var != null) {
            cm.r(b24Var);
            this.I = null;
        }
        cm.S3(this.h, false, true);
    }

    public final void g(boolean z) {
        int i;
        boolean z2 = this.J;
        u74 u74Var = this.d;
        v74 v74Var = this.r;
        if (z2 && ((u74Var.length() != 0 || (v74Var != null && v74Var.getSelectedCategory() != null)) && !z)) {
            return;
        }
        if (u74Var.length() <= 0 && (v74Var == null || v74Var.A3 <= 0.5f || (!v74Var.v3 && v74Var.getSelectedCategory() == null))) {
            i = 0;
        } else {
            i = 1;
        }
        this.c.b(i);
        this.J = false;
    }

    @Override
    public final void updateColors() {
        try {
            this.d.setCursorColor(this.K.x(j6c.vi));
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void z0(float f, int i) {
    }
}
