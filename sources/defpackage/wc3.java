package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.Components.Switch;
public final class wc3 extends oa {
    public final byte d;
    public final Object e;

    public wc3(Object obj, byte b) {
        this.d = b;
        this.e = obj;
    }

    @Override
    public final boolean D(co9 co9Var) {
        switch (this.d) {
            case 0:
                tc3 tc3Var = (tc3) ((yc3) this.e).o3.get(co9Var.b());
                int i = tc3Var.a;
                if (i == 5) {
                    return true;
                }
                if (i == 2 && tc3Var.h != -1) {
                    return true;
                }
                return false;
            case 1:
                int i2 = co9Var.f;
                if (i2 == 4 || i2 == 3 || i2 == 5) {
                    return true;
                }
                return false;
            default:
                return false;
        }
    }

    @Override
    public final int b() {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((yc3) obj).o3.size();
            case 1:
                return ((nk6) obj).s.size();
            default:
                return ((hk9) obj).d.size();
        }
    }

    @Override
    public final int d(int i) {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((tc3) ((yc3) obj).o3.get(i)).a;
            case 1:
                ArrayList arrayList = ((nk6) obj).s;
                if (i >= 0 && i < arrayList.size()) {
                    return ((hk6) arrayList.get(i)).a;
                }
                return 2;
            default:
                return ((yj9) ((hk9) obj).d.get(i)).a;
        }
    }

    @Override
    public final void t(co9 co9Var, int i) {
        boolean z;
        float f;
        boolean z2;
        float f2;
        float f3;
        int i2;
        boolean z3;
        boolean z4;
        byte b = this.d;
        Boolean bool = null;
        boolean z5 = true;
        Object obj = this.e;
        switch (b) {
            case 0:
                yc3 yc3Var = (yc3) obj;
                ArrayList arrayList = yc3Var.o3;
                int b2 = co9Var.b();
                View view = co9Var.a;
                tc3 tc3Var = (tc3) arrayList.get(b2);
                int i3 = co9Var.f;
                if (i3 == 0) {
                    c81 c81Var = (c81) view;
                    if (yc3Var.s3 != null) {
                        c81Var.e(yc3Var.v3, yc3Var.j3, yc3Var.t3);
                    }
                    yc3Var.j3 = false;
                    return;
                } else if (i3 == 1) {
                    ((ad3) view).a.setText(tc3Var.f);
                    return;
                } else if (i3 == 2) {
                    rc3 rc3Var = (rc3) view;
                    int i4 = tc3Var.d;
                    int i5 = tc3Var.e;
                    int i6 = tc3Var.c;
                    CharSequence charSequence = tc3Var.f;
                    String str = tc3Var.g;
                    int i7 = i + 1;
                    if (i7 < b() && ((tc3) arrayList.get(i7)).a == i3) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ImageView imageView = rc3Var.a;
                    if (i6 == 0) {
                        imageView.setVisibility(8);
                    } else {
                        imageView.setVisibility(0);
                        boolean o = j6c.I.o();
                        qh7 qh7Var = new qh7((byte) 1);
                        qh7Var.b(i4, i5);
                        qh7Var.b = o;
                        imageView.setBackground(qh7Var);
                        imageView.setImageResource(i6);
                    }
                    rc3Var.b.setText(charSequence);
                    rc3Var.d.setText(str);
                    rc3Var.e = z;
                    rc3Var.setWillNotDraw(!z);
                    int i8 = tc3Var.h;
                    if (i8 >= 0) {
                        xc3[] xc3VarArr = yc3Var.s3;
                        if (i8 >= xc3VarArr.length || xc3VarArr[i8].c > 0) {
                            bool = Boolean.valueOf(yc3Var.u3[i8]);
                        }
                    }
                    ImageView imageView2 = rc3Var.c;
                    if (bool == null) {
                        imageView2.setVisibility(8);
                        return;
                    }
                    imageView2.setVisibility(0);
                    ViewPropertyAnimator animate = imageView2.animate();
                    if (bool.booleanValue()) {
                        f = 0.0f;
                    } else {
                        f = 180.0f;
                    }
                    animate.rotation(f).setDuration(360L).setInterpolator(i83.h).start();
                    return;
                } else if (i3 == 3) {
                    ((r3c) view).setText(tc3Var.f);
                    return;
                } else if (i3 == 4) {
                    ((qq5) view).setText(tc3Var.f);
                    return;
                } else if (i3 == 5) {
                    ((b3c) view).k(tc3Var.f.toString(), false);
                    return;
                } else if (i3 == 6) {
                    ((zc3) view).setTop(true);
                    return;
                } else {
                    return;
                }
            case 1:
                ArrayList arrayList2 = ((nk6) obj).s;
                if (i >= 0 && i < arrayList2.size()) {
                    hk6 hk6Var = (hk6) arrayList2.get(i);
                    int i9 = co9Var.f;
                    View view2 = co9Var.a;
                    if (i9 == 0) {
                        ((qq5) view2).setText(hk6Var.c);
                        return;
                    } else if (i9 == 1) {
                        ((lk6) view2).a();
                        return;
                    } else if (i9 == 2) {
                        r3c r3cVar = (r3c) view2;
                        String str2 = hk6Var.c;
                        if (TextUtils.isEmpty(str2)) {
                            r3cVar.setFixedSize(12);
                        } else {
                            r3cVar.setFixedSize(0);
                        }
                        r3cVar.setText(str2);
                        r3cVar.setContentDescription(str2);
                        r3cVar.setBackground(null);
                        return;
                    } else if (i9 != 3 && i9 != 4) {
                        if (i9 == 5) {
                            b3c b3cVar = (b3c) view2;
                            if (hk6Var.f) {
                                b3cVar.l(hk6Var.c, ep7.e1().getBoolean("view_animations", true), false);
                                return;
                            }
                            return;
                        }
                        return;
                    } else {
                        int i10 = i + 1;
                        if (i10 < arrayList2.size() && ((hk6) arrayList2.get(i10)).a != 2) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        mk6 mk6Var = (mk6) view2;
                        Switch r2 = mk6Var.f;
                        ImageView imageView3 = mk6Var.e;
                        ko koVar = mk6Var.d;
                        ImageView imageView4 = mk6Var.a;
                        ac acVar = mk6Var.c;
                        int i11 = hk6Var.a;
                        String str3 = hk6Var.c;
                        int i12 = hk6Var.e;
                        ck2 ck2Var = mk6Var.h;
                        if (i11 == 3) {
                            ck2Var.setVisibility(8);
                            imageView4.setVisibility(0);
                            imageView4.setImageResource(hk6Var.d);
                            acVar.setText(str3);
                            if (Integer.bitCount(i12) > 1) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            mk6Var.w = z3;
                            if (z3) {
                                mk6Var.c(hk6Var, false);
                                koVar.setVisibility(0);
                                imageView3.setVisibility(0);
                            } else {
                                koVar.setVisibility(8);
                                imageView3.setVisibility(8);
                            }
                            acVar.setTranslationX(0.0f);
                            r2.setVisibility(0);
                            r2.c(fk6.e(i12), false);
                            if (Integer.bitCount(i12) > 1) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            mk6Var.r = z4;
                        } else {
                            ck2Var.setVisibility(0);
                            ck2Var.a(fk6.e(i12), false);
                            imageView4.setVisibility(8);
                            r2.setVisibility(8);
                            koVar.setVisibility(8);
                            imageView3.setVisibility(8);
                            acVar.setText(str3);
                            float M = cm.M(41.0f);
                            if (on6.a0) {
                                f2 = -2.2f;
                            } else {
                                f2 = 1.0f;
                            }
                            acVar.setTranslationX(M * f2);
                            mk6Var.w = false;
                            mk6Var.r = false;
                        }
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) mk6Var.b.getLayoutParams();
                        if (hk6Var.a == 3) {
                            if (on6.a0) {
                                i2 = 64;
                            } else {
                                i2 = 75;
                            }
                            f3 = i2 + 4;
                        } else {
                            f3 = 8.0f;
                        }
                        marginLayoutParams.rightMargin = cm.M(f3);
                        mk6Var.n = z2;
                        if (z2 || mk6Var.r) {
                            z5 = false;
                        }
                        mk6Var.setWillNotDraw(z5);
                        mk6Var.b(fk6.f(), false);
                        return;
                    }
                }
                return;
            default:
                int i13 = co9Var.f;
                if (i13 == 0 || i13 == 3) {
                    fk9 fk9Var = (fk9) co9Var.a;
                    fk9Var.setScaleX(1.0f);
                    fk9Var.setScaleY(1.0f);
                    fk9Var.d(i, ((yj9) ((hk9) obj).d.get(i)).c);
                    return;
                }
                return;
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        b3c b3cVar;
        View view;
        byte b = this.d;
        Object obj = this.e;
        View view2 = null;
        switch (b) {
            case 0:
                yc3 yc3Var = (yc3) obj;
                f6c f6cVar = yc3Var.r2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    if (i != 6) {
                                        if (i != 7) {
                                            b3cVar = new rc3(yc3Var.A3, yc3Var.getContext());
                                        } else {
                                            View q92Var = new q92(yc3Var.getContext(), (byte) 6);
                                            int i2 = j6c.X5;
                                            int i3 = yc3.B3;
                                            m7c.h(i2, yc3Var.r2, q92Var);
                                            b3cVar = q92Var;
                                        }
                                    } else {
                                        ?? view3 = new View(yc3Var.getContext());
                                        view3.a = new Path();
                                        Paint paint = new Paint(1);
                                        view3.b = paint;
                                        view3.c = true;
                                        paint.setShadowLayer(cm.M(1.0f), 0.0f, cm.M(-0.66f), 251658240);
                                        paint.setColor(j6c.v0(null, j6c.X5, false));
                                        b3cVar = view3;
                                    }
                                } else {
                                    b3c b3cVar2 = new b3c(yc3Var.getContext());
                                    m7c.W(b3cVar2.getTextView(), j6c.j7, f6cVar);
                                    m7c.h(j6c.X5, f6cVar, b3cVar2);
                                    b3cVar = b3cVar2;
                                }
                            } else {
                                View qq5Var = new qq5(yc3Var.getContext());
                                m7c.h(j6c.X5, f6cVar, qq5Var);
                                b3cVar = qq5Var;
                            }
                        } else {
                            b3cVar = new r3c(yc3Var.getContext());
                        }
                    } else {
                        Context context = yc3Var.getContext();
                        ?? frameLayout = new FrameLayout(context);
                        TextView textView = new TextView(context);
                        frameLayout.a = textView;
                        textView.setGravity(17);
                        textView.setTextSize(1, 13.0f);
                        m7c.X(textView, j6c.s6, null);
                        frameLayout.addView(textView, zdf.d(-1, -2.0f, 119, 24.0f, 0.0f, 24.0f, 14.0f));
                        frameLayout.setTag(-33024);
                        b3cVar = frameLayout;
                    }
                } else {
                    Context context2 = yc3Var.getContext();
                    int[] iArr = bd3.s;
                    vc3 vc3Var = new vc3(this, context2, iArr.length, iArr, bd3.w);
                    yc3Var.z3 = vc3Var;
                    vc3Var.setInterceptTouch(false);
                    View view4 = yc3Var.z3;
                    view4.setTag(-33024);
                    b3cVar = view4;
                }
                return new co9(b3cVar);
            case 1:
                nk6 nk6Var = (nk6) obj;
                Context context3 = viewGroup.getContext();
                if (i == 0) {
                    view2 = new qq5(context3);
                } else if (i == 1) {
                    view2 = new lk6(nk6Var, context3);
                } else if (i == 2) {
                    view2 = new r3c(context3);
                } else if (i != 3 && i != 4) {
                    if (i == 5) {
                        view2 = new b3c(23, null, context3, false, true);
                    }
                } else {
                    view2 = new mk6(nk6Var, context3);
                }
                return new co9(view2);
            default:
                hk9 hk9Var = (hk9) obj;
                if (i != 1) {
                    if (i != 2) {
                        view = new fk9(hk9Var, hk9Var.getContext());
                    } else {
                        hk9Var.W = new gfa(hk9Var, hk9Var.getContext());
                        g93 g93Var = new g93(hk9Var, hk9Var.getContext());
                        hk9Var.z0 = g93Var;
                        g93Var.setImageResource(2131232339);
                        hk9Var.z0.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                        byte b2 = hk9Var.Q0;
                        if (b2 != 1 && b2 != 2 && b2 != 4) {
                            m7c.s(hk9Var.z0, j6c.b5, null, PorterDuff.Mode.MULTIPLY);
                        } else {
                            hk9Var.z0.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
                        }
                        g93 g93Var2 = hk9Var.z0;
                        int M = cm.M(28.0f);
                        int i4 = j6c.c6;
                        m7c.R(g93Var2, j6c.f0(M, 0, lq2.o(j6c.v0(null, i4, false), 40)), null, m7c.g(i4, 40), null);
                        hk9Var.z0.setPadding(cm.M(2.0f), cm.M(2.0f), cm.M(2.0f), cm.M(2.0f));
                        hk9Var.z0.setContentDescription(on6.M0(2131754879, null));
                        hk9Var.W.addView(hk9Var.z0, zdf.e(30, 30, 17));
                        hk9Var.z0.setOnClickListener(new View.OnClickListener(this) {
                            public final wc3 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view5) {
                                byte b3 = r2;
                                wc3 wc3Var = this.b;
                                switch (b3) {
                                    case 0:
                                        view5.getLocationOnScreen(new int[2]);
                                        view5.getMeasuredWidth();
                                        view5.getMeasuredHeight();
                                        new m09(((hk9) wc3Var.e).x0, 4, true).show();
                                        return;
                                    default:
                                        ((hk9) wc3Var.e).o();
                                        return;
                                }
                            }
                        });
                        view = hk9Var.W;
                    }
                } else {
                    hk9Var.V = new FrameLayout(hk9Var.getContext());
                    r09 r09Var = new r09(0, null, hk9Var.getContext());
                    hk9Var.y0 = r09Var;
                    int v0 = j6c.v0(null, j6c.z8, false);
                    int i5 = j6c.b5;
                    r09Var.setColor(lq2.f(0.7f, v0, j6c.v0(null, i5, false)));
                    m7c.s(hk9Var.y0, i5, null, PorterDuff.Mode.MULTIPLY);
                    hk9Var.y0.setScaleX(0.0f);
                    hk9Var.y0.setScaleY(0.0f);
                    hk9Var.y0.setPadding(cm.M(1.0f), cm.M(1.0f), cm.M(1.0f), cm.M(1.0f));
                    hk9Var.V.addView(hk9Var.y0, zdf.e(26, 26, 17));
                    hk9Var.y0.setOnClickListener(new View.OnClickListener(this) {
                        public final wc3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view5) {
                            byte b3 = r2;
                            wc3 wc3Var = this.b;
                            switch (b3) {
                                case 0:
                                    view5.getLocationOnScreen(new int[2]);
                                    view5.getMeasuredWidth();
                                    view5.getMeasuredHeight();
                                    new m09(((hk9) wc3Var.e).x0, 4, true).show();
                                    return;
                                default:
                                    ((hk9) wc3Var.e).o();
                                    return;
                            }
                        }
                    });
                    view = hk9Var.V;
                }
                int topOffset = ((hk9Var.getLayoutParams().height - ((int) hk9Var.getTopOffset())) - hk9Var.getPaddingTop()) - hk9Var.getPaddingBottom();
                view.setLayoutParams(new on9(topOffset - cm.M(12.0f), topOffset));
                return new co9(view);
        }
    }

    @Override
    public final void y(co9 co9Var) {
        int b;
        switch (this.d) {
            case 2:
                ArrayList arrayList = ((hk9) this.e).d;
                int i = co9Var.f;
                if ((i == 0 || i == 3) && (b = co9Var.b()) >= 0 && b < arrayList.size()) {
                    ((fk9) co9Var.a).f(((yj9) arrayList.get(b)).c, false);
                    return;
                }
                return;
            default:
                return;
        }
    }
}
