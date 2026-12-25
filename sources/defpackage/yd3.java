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
public final class yd3 extends oa {
    public final byte d;
    public final Object e;

    public yd3(Object obj, byte b) {
        this.d = b;
        this.e = obj;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        switch (this.d) {
            case 0:
                vd3 vd3Var = (vd3) ((ae3) this.e).n3.get(vo9Var.b());
                int i = vd3Var.a;
                if (i == 5) {
                    return true;
                }
                if (i == 2 && vd3Var.h != -1) {
                    return true;
                }
                return false;
            case 1:
                int i2 = vo9Var.f;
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
                return ((ae3) obj).n3.size();
            case 1:
                return ((ul6) obj).s.size();
            default:
                return ((bl9) obj).d.size();
        }
    }

    @Override
    public final int d(int i) {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((vd3) ((ae3) obj).n3.get(i)).a;
            case 1:
                ArrayList arrayList = ((ul6) obj).s;
                if (i >= 0 && i < arrayList.size()) {
                    return ((ol6) arrayList.get(i)).a;
                }
                return 2;
            default:
                return ((sk9) ((bl9) obj).d.get(i)).a;
        }
    }

    @Override
    public final void t(vo9 vo9Var, int i) {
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
                ae3 ae3Var = (ae3) obj;
                ArrayList arrayList = ae3Var.n3;
                int b2 = vo9Var.b();
                View view = vo9Var.a;
                vd3 vd3Var = (vd3) arrayList.get(b2);
                int i3 = vo9Var.f;
                if (i3 == 0) {
                    a91 a91Var = (a91) view;
                    if (ae3Var.r3 != null) {
                        a91Var.e(ae3Var.u3, ae3Var.i3, ae3Var.s3);
                    }
                    ae3Var.i3 = false;
                    return;
                } else if (i3 == 1) {
                    ((ce3) view).a.setText(vd3Var.f);
                    return;
                } else if (i3 == 2) {
                    td3 td3Var = (td3) view;
                    int i4 = vd3Var.d;
                    int i5 = vd3Var.e;
                    int i6 = vd3Var.c;
                    CharSequence charSequence = vd3Var.f;
                    String str = vd3Var.g;
                    int i7 = i + 1;
                    if (i7 < b() && ((vd3) arrayList.get(i7)).a == i3) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ImageView imageView = td3Var.a;
                    if (i6 == 0) {
                        imageView.setVisibility(8);
                    } else {
                        imageView.setVisibility(0);
                        boolean o = d7c.I.o();
                        ni7 ni7Var = new ni7((byte) 1);
                        ni7Var.b(i4, i5);
                        ni7Var.b = o;
                        imageView.setBackground(ni7Var);
                        imageView.setImageResource(i6);
                    }
                    td3Var.b.setText(charSequence);
                    td3Var.d.setText(str);
                    td3Var.e = z;
                    td3Var.setWillNotDraw(!z);
                    int i8 = vd3Var.h;
                    if (i8 >= 0) {
                        zd3[] zd3VarArr = ae3Var.r3;
                        if (i8 >= zd3VarArr.length || zd3VarArr[i8].c > 0) {
                            bool = Boolean.valueOf(ae3Var.t3[i8]);
                        }
                    }
                    ImageView imageView2 = td3Var.c;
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
                    animate.rotation(f).setDuration(360L).setInterpolator(k93.h).start();
                    return;
                } else if (i3 == 3) {
                    ((m4c) view).setText(vd3Var.f);
                    return;
                } else if (i3 == 4) {
                    ((tr5) view).setText(vd3Var.f);
                    return;
                } else if (i3 == 5) {
                    ((w3c) view).k(vd3Var.f.toString(), false);
                    return;
                } else if (i3 == 6) {
                    ((be3) view).setTop(true);
                    return;
                } else {
                    return;
                }
            case 1:
                ArrayList arrayList2 = ((ul6) obj).s;
                if (i >= 0 && i < arrayList2.size()) {
                    ol6 ol6Var = (ol6) arrayList2.get(i);
                    int i9 = vo9Var.f;
                    View view2 = vo9Var.a;
                    if (i9 == 0) {
                        ((tr5) view2).setText(ol6Var.c);
                        return;
                    } else if (i9 == 1) {
                        ((sl6) view2).a();
                        return;
                    } else if (i9 == 2) {
                        m4c m4cVar = (m4c) view2;
                        String str2 = ol6Var.c;
                        if (TextUtils.isEmpty(str2)) {
                            m4cVar.setFixedSize(12);
                        } else {
                            m4cVar.setFixedSize(0);
                        }
                        m4cVar.setText(str2);
                        m4cVar.setContentDescription(str2);
                        m4cVar.setBackground(null);
                        return;
                    } else if (i9 != 3 && i9 != 4) {
                        if (i9 == 5) {
                            w3c w3cVar = (w3c) view2;
                            if (ol6Var.f) {
                                w3cVar.l(ol6Var.c, cq7.g1().getBoolean("view_animations", true), false);
                                return;
                            }
                            return;
                        }
                        return;
                    } else {
                        int i10 = i + 1;
                        if (i10 < arrayList2.size() && ((ol6) arrayList2.get(i10)).a != 2) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        tl6 tl6Var = (tl6) view2;
                        Switch r2 = tl6Var.f;
                        ImageView imageView3 = tl6Var.e;
                        kp kpVar = tl6Var.d;
                        ImageView imageView4 = tl6Var.a;
                        ac acVar = tl6Var.c;
                        int i11 = ol6Var.a;
                        String str3 = ol6Var.c;
                        int i12 = ol6Var.e;
                        dl2 dl2Var = tl6Var.h;
                        if (i11 == 3) {
                            dl2Var.setVisibility(8);
                            imageView4.setVisibility(0);
                            imageView4.setImageResource(ol6Var.d);
                            acVar.setText(str3);
                            if (Integer.bitCount(i12) > 1) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            tl6Var.w = z3;
                            if (z3) {
                                tl6Var.c(ol6Var, false);
                                kpVar.setVisibility(0);
                                imageView3.setVisibility(0);
                            } else {
                                kpVar.setVisibility(8);
                                imageView3.setVisibility(8);
                            }
                            acVar.setTranslationX(0.0f);
                            r2.setVisibility(0);
                            r2.c(ml6.e(i12), false);
                            if (Integer.bitCount(i12) > 1) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            tl6Var.r = z4;
                        } else {
                            dl2Var.setVisibility(0);
                            dl2Var.a(ml6.e(i12), false);
                            imageView4.setVisibility(8);
                            r2.setVisibility(8);
                            kpVar.setVisibility(8);
                            imageView3.setVisibility(8);
                            acVar.setText(str3);
                            float M = cn.M(41.0f);
                            if (uo6.a0) {
                                f2 = -2.2f;
                            } else {
                                f2 = 1.0f;
                            }
                            acVar.setTranslationX(M * f2);
                            tl6Var.w = false;
                            tl6Var.r = false;
                        }
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) tl6Var.b.getLayoutParams();
                        if (ol6Var.a == 3) {
                            if (uo6.a0) {
                                i2 = 64;
                            } else {
                                i2 = 75;
                            }
                            f3 = i2 + 4;
                        } else {
                            f3 = 8.0f;
                        }
                        marginLayoutParams.rightMargin = cn.M(f3);
                        tl6Var.n = z2;
                        if (z2 || tl6Var.r) {
                            z5 = false;
                        }
                        tl6Var.setWillNotDraw(z5);
                        tl6Var.b(ml6.f(), false);
                        return;
                    }
                }
                return;
            default:
                int i13 = vo9Var.f;
                if (i13 == 0 || i13 == 3) {
                    zk9 zk9Var = (zk9) vo9Var.a;
                    zk9Var.setScaleX(1.0f);
                    zk9Var.setScaleY(1.0f);
                    zk9Var.d(i, ((sk9) ((bl9) obj).d.get(i)).c);
                    return;
                }
                return;
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        w3c w3cVar;
        View view;
        byte b = this.d;
        Object obj = this.e;
        View view2 = null;
        switch (b) {
            case 0:
                ae3 ae3Var = (ae3) obj;
                z6c z6cVar = ae3Var.r2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    if (i != 6) {
                                        if (i != 7) {
                                            w3cVar = new td3(ae3Var.z3, ae3Var.getContext());
                                        } else {
                                            View la2Var = new la2(ae3Var.getContext(), (byte) 6);
                                            int i2 = d7c.X5;
                                            int i3 = ae3.A3;
                                            f8c.h(i2, ae3Var.r2, la2Var);
                                            w3cVar = la2Var;
                                        }
                                    } else {
                                        ?? view3 = new View(ae3Var.getContext());
                                        view3.a = new Path();
                                        Paint paint = new Paint(1);
                                        view3.b = paint;
                                        view3.c = true;
                                        paint.setShadowLayer(cn.M(1.0f), 0.0f, cn.M(-0.66f), 251658240);
                                        paint.setColor(d7c.v0(null, d7c.X5, false));
                                        w3cVar = view3;
                                    }
                                } else {
                                    w3c w3cVar2 = new w3c(ae3Var.getContext());
                                    f8c.W(w3cVar2.getTextView(), d7c.j7, z6cVar);
                                    f8c.h(d7c.X5, z6cVar, w3cVar2);
                                    w3cVar = w3cVar2;
                                }
                            } else {
                                View tr5Var = new tr5(ae3Var.getContext());
                                f8c.h(d7c.X5, z6cVar, tr5Var);
                                w3cVar = tr5Var;
                            }
                        } else {
                            w3cVar = new m4c(ae3Var.getContext());
                        }
                    } else {
                        Context context = ae3Var.getContext();
                        ?? frameLayout = new FrameLayout(context);
                        TextView textView = new TextView(context);
                        frameLayout.a = textView;
                        textView.setGravity(17);
                        textView.setTextSize(1, 13.0f);
                        f8c.X(textView, d7c.s6, null);
                        frameLayout.addView(textView, eff.d(-1, -2.0f, 119, 24.0f, 0.0f, 24.0f, 14.0f));
                        frameLayout.setTag(-33024);
                        w3cVar = frameLayout;
                    }
                } else {
                    Context context2 = ae3Var.getContext();
                    int[] iArr = de3.s;
                    xd3 xd3Var = new xd3(this, context2, iArr.length, iArr, de3.w);
                    ae3Var.y3 = xd3Var;
                    xd3Var.setInterceptTouch(false);
                    View view4 = ae3Var.y3;
                    view4.setTag(-33024);
                    w3cVar = view4;
                }
                return new vo9(w3cVar);
            case 1:
                ul6 ul6Var = (ul6) obj;
                Context context3 = viewGroup.getContext();
                if (i == 0) {
                    view2 = new tr5(context3);
                } else if (i == 1) {
                    view2 = new sl6(ul6Var, context3);
                } else if (i == 2) {
                    view2 = new m4c(context3);
                } else if (i != 3 && i != 4) {
                    if (i == 5) {
                        view2 = new w3c(23, null, context3, false, true);
                    }
                } else {
                    view2 = new tl6(ul6Var, context3);
                }
                return new vo9(view2);
            default:
                bl9 bl9Var = (bl9) obj;
                if (i != 1) {
                    if (i != 2) {
                        view = new zk9(bl9Var, bl9Var.getContext());
                    } else {
                        bl9Var.W = new xfa(bl9Var, bl9Var.getContext());
                        ia3 ia3Var = new ia3(bl9Var, bl9Var.getContext());
                        bl9Var.z0 = ia3Var;
                        ia3Var.setImageResource(2131232340);
                        bl9Var.z0.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                        byte b2 = bl9Var.Q0;
                        if (b2 != 1 && b2 != 2 && b2 != 4) {
                            f8c.s(bl9Var.z0, d7c.b5, null, PorterDuff.Mode.MULTIPLY);
                        } else {
                            bl9Var.z0.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
                        }
                        ia3 ia3Var2 = bl9Var.z0;
                        int M = cn.M(28.0f);
                        int i4 = d7c.c6;
                        f8c.R(ia3Var2, d7c.g0(M, 0, mr2.p(d7c.v0(null, i4, false), 40)), null, f8c.g(i4, 40), null);
                        bl9Var.z0.setPadding(cn.M(2.0f), cn.M(2.0f), cn.M(2.0f), cn.M(2.0f));
                        bl9Var.z0.setContentDescription(uo6.M0(2131754879, null));
                        bl9Var.W.addView(bl9Var.z0, eff.e(30, 30, 17));
                        bl9Var.z0.setOnClickListener(new View.OnClickListener(this) {
                            public final yd3 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view5) {
                                byte b3 = r2;
                                yd3 yd3Var = this.b;
                                switch (b3) {
                                    case 0:
                                        view5.getLocationOnScreen(new int[2]);
                                        view5.getMeasuredWidth();
                                        view5.getMeasuredHeight();
                                        new a19(((bl9) yd3Var.e).x0, 4, true).show();
                                        return;
                                    default:
                                        ((bl9) yd3Var.e).o();
                                        return;
                                }
                            }
                        });
                        view = bl9Var.W;
                    }
                } else {
                    bl9Var.V = new FrameLayout(bl9Var.getContext());
                    f19 f19Var = new f19(0, null, bl9Var.getContext());
                    bl9Var.y0 = f19Var;
                    int v0 = d7c.v0(null, d7c.z8, false);
                    int i5 = d7c.b5;
                    f19Var.setColor(mr2.f(0.7f, v0, d7c.v0(null, i5, false)));
                    f8c.s(bl9Var.y0, i5, null, PorterDuff.Mode.MULTIPLY);
                    bl9Var.y0.setScaleX(0.0f);
                    bl9Var.y0.setScaleY(0.0f);
                    bl9Var.y0.setPadding(cn.M(1.0f), cn.M(1.0f), cn.M(1.0f), cn.M(1.0f));
                    bl9Var.V.addView(bl9Var.y0, eff.e(26, 26, 17));
                    bl9Var.y0.setOnClickListener(new View.OnClickListener(this) {
                        public final yd3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view5) {
                            byte b3 = r2;
                            yd3 yd3Var = this.b;
                            switch (b3) {
                                case 0:
                                    view5.getLocationOnScreen(new int[2]);
                                    view5.getMeasuredWidth();
                                    view5.getMeasuredHeight();
                                    new a19(((bl9) yd3Var.e).x0, 4, true).show();
                                    return;
                                default:
                                    ((bl9) yd3Var.e).o();
                                    return;
                            }
                        }
                    });
                    view = bl9Var.V;
                }
                int topOffset = ((bl9Var.getLayoutParams().height - ((int) bl9Var.getTopOffset())) - bl9Var.getPaddingTop()) - bl9Var.getPaddingBottom();
                view.setLayoutParams(new ho9(topOffset - cn.M(12.0f), topOffset));
                return new vo9(view);
        }
    }

    @Override
    public final void y(vo9 vo9Var) {
        int b;
        switch (this.d) {
            case 2:
                ArrayList arrayList = ((bl9) this.e).d;
                int i = vo9Var.f;
                if ((i == 0 || i == 3) && (b = vo9Var.b()) >= 0 && b < arrayList.size()) {
                    ((zk9) vo9Var.a).f(((sk9) arrayList.get(b)).c, false);
                    return;
                }
                return;
            default:
                return;
        }
    }
}
