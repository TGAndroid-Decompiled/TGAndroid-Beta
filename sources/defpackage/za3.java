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
public final class za3 extends na {
    public final byte d;
    public final Object e;

    public za3(Object obj, byte b) {
        this.d = b;
        this.e = obj;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        switch (this.d) {
            case 0:
                wa3 wa3Var = (wa3) ((bb3) this.e).l3.get(ef9Var.b());
                int i = wa3Var.a;
                if (i == 5) {
                    return true;
                }
                if (i == 2 && wa3Var.h != -1) {
                    return true;
                }
                return false;
            case 1:
                int i2 = ef9Var.f;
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
                return ((bb3) obj).l3.size();
            case 1:
                return ((ed6) obj).s.size();
            default:
                return ((ib9) obj).d.size();
        }
    }

    @Override
    public final int d(int i) {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((wa3) ((bb3) obj).l3.get(i)).a;
            case 1:
                ArrayList arrayList = ((ed6) obj).s;
                if (i >= 0 && i < arrayList.size()) {
                    return ((yc6) arrayList.get(i)).a;
                }
                return 2;
            default:
                return ((za9) ((ib9) obj).d.get(i)).a;
        }
    }

    @Override
    public final void t(ef9 ef9Var, int i) {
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
                bb3 bb3Var = (bb3) obj;
                ArrayList arrayList = bb3Var.l3;
                int b2 = ef9Var.b();
                View view = ef9Var.a;
                wa3 wa3Var = (wa3) arrayList.get(b2);
                int i3 = ef9Var.f;
                if (i3 == 0) {
                    d71 d71Var = (d71) view;
                    if (bb3Var.p3 != null) {
                        d71Var.e(bb3Var.s3, bb3Var.g3, bb3Var.q3);
                    }
                    bb3Var.g3 = false;
                    return;
                } else if (i3 == 1) {
                    ((db3) view).a.setText(wa3Var.f);
                    return;
                } else if (i3 == 2) {
                    ua3 ua3Var = (ua3) view;
                    int i4 = wa3Var.d;
                    int i5 = wa3Var.e;
                    int i6 = wa3Var.c;
                    CharSequence charSequence = wa3Var.f;
                    String str = wa3Var.g;
                    int i7 = i + 1;
                    if (i7 < b() && ((wa3) arrayList.get(i7)).a == i3) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ImageView imageView = ua3Var.a;
                    if (i6 == 0) {
                        imageView.setVisibility(8);
                    } else {
                        imageView.setVisibility(0);
                        boolean o = svb.I.o();
                        ha7 ha7Var = new ha7((byte) 1);
                        ha7Var.b(i4, i5);
                        ha7Var.b = o;
                        imageView.setBackground(ha7Var);
                        imageView.setImageResource(i6);
                    }
                    ua3Var.b.setText(charSequence);
                    ua3Var.d.setText(str);
                    ua3Var.e = z;
                    ua3Var.setWillNotDraw(!z);
                    int i8 = wa3Var.h;
                    if (i8 >= 0) {
                        ab3[] ab3VarArr = bb3Var.p3;
                        if (i8 >= ab3VarArr.length || ab3VarArr[i8].c > 0) {
                            bool = Boolean.valueOf(bb3Var.r3[i8]);
                        }
                    }
                    ImageView imageView2 = ua3Var.c;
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
                    animate.rotation(f).setDuration(360L).setInterpolator(n63.h).start();
                    return;
                } else if (i3 == 3) {
                    ((atb) view).setText(wa3Var.f);
                    return;
                } else if (i3 == 4) {
                    ((vj5) view).setText(wa3Var.f);
                    return;
                } else if (i3 == 5) {
                    ((ksb) view).k(wa3Var.f.toString(), false);
                    return;
                } else if (i3 == 6) {
                    ((cb3) view).setTop(true);
                    return;
                } else {
                    return;
                }
            case 1:
                ArrayList arrayList2 = ((ed6) obj).s;
                if (i >= 0 && i < arrayList2.size()) {
                    yc6 yc6Var = (yc6) arrayList2.get(i);
                    int i9 = ef9Var.f;
                    View view2 = ef9Var.a;
                    if (i9 == 0) {
                        ((vj5) view2).setText(yc6Var.c);
                        return;
                    } else if (i9 == 1) {
                        ((cd6) view2).a();
                        return;
                    } else if (i9 == 2) {
                        atb atbVar = (atb) view2;
                        String str2 = yc6Var.c;
                        if (TextUtils.isEmpty(str2)) {
                            atbVar.setFixedSize(12);
                        } else {
                            atbVar.setFixedSize(0);
                        }
                        atbVar.setText(str2);
                        atbVar.setContentDescription(str2);
                        atbVar.setBackground(null);
                        return;
                    } else if (i9 != 3 && i9 != 4) {
                        if (i9 == 5) {
                            ksb ksbVar = (ksb) view2;
                            if (yc6Var.f) {
                                ksbVar.l(yc6Var.c, qh7.e1().getBoolean("view_animations", true), false);
                                return;
                            }
                            return;
                        }
                        return;
                    } else {
                        int i10 = i + 1;
                        if (i10 < arrayList2.size() && ((yc6) arrayList2.get(i10)).a != 2) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        dd6 dd6Var = (dd6) view2;
                        Switch r2 = dd6Var.f;
                        ImageView imageView3 = dd6Var.e;
                        ao aoVar = dd6Var.d;
                        ImageView imageView4 = dd6Var.a;
                        zb zbVar = dd6Var.c;
                        int i11 = yc6Var.a;
                        String str3 = yc6Var.c;
                        int i12 = yc6Var.e;
                        ii2 ii2Var = dd6Var.h;
                        if (i11 == 3) {
                            ii2Var.setVisibility(8);
                            imageView4.setVisibility(0);
                            imageView4.setImageResource(yc6Var.d);
                            zbVar.setText(str3);
                            if (Integer.bitCount(i12) > 1) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            dd6Var.w = z3;
                            if (z3) {
                                dd6Var.c(yc6Var, false);
                                aoVar.setVisibility(0);
                                imageView3.setVisibility(0);
                            } else {
                                aoVar.setVisibility(8);
                                imageView3.setVisibility(8);
                            }
                            zbVar.setTranslationX(0.0f);
                            r2.setVisibility(0);
                            r2.c(wc6.e(i12), false);
                            if (Integer.bitCount(i12) > 1) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            dd6Var.r = z4;
                        } else {
                            ii2Var.setVisibility(0);
                            ii2Var.a(wc6.e(i12), false);
                            imageView4.setVisibility(8);
                            r2.setVisibility(8);
                            aoVar.setVisibility(8);
                            imageView3.setVisibility(8);
                            zbVar.setText(str3);
                            float M = ul.M(41.0f);
                            if (fg6.a0) {
                                f2 = -2.2f;
                            } else {
                                f2 = 1.0f;
                            }
                            zbVar.setTranslationX(M * f2);
                            dd6Var.w = false;
                            dd6Var.r = false;
                        }
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) dd6Var.b.getLayoutParams();
                        if (yc6Var.a == 3) {
                            if (fg6.a0) {
                                i2 = 64;
                            } else {
                                i2 = 75;
                            }
                            f3 = i2 + 4;
                        } else {
                            f3 = 8.0f;
                        }
                        marginLayoutParams.rightMargin = ul.M(f3);
                        dd6Var.n = z2;
                        if (z2 || dd6Var.r) {
                            z5 = false;
                        }
                        dd6Var.setWillNotDraw(z5);
                        dd6Var.b(wc6.f(), false);
                        return;
                    }
                }
                return;
            default:
                int i13 = ef9Var.f;
                if (i13 == 0 || i13 == 3) {
                    gb9 gb9Var = (gb9) ef9Var.a;
                    gb9Var.setScaleX(1.0f);
                    gb9Var.setScaleY(1.0f);
                    gb9Var.d(i, ((za9) ((ib9) obj).d.get(i)).c);
                    return;
                }
                return;
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        ksb ksbVar;
        View view;
        byte b = this.d;
        Object obj = this.e;
        View view2 = null;
        switch (b) {
            case 0:
                bb3 bb3Var = (bb3) obj;
                nvb nvbVar = bb3Var.o2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    if (i != 6) {
                                        if (i != 7) {
                                            ksbVar = new ua3(bb3Var.x3, bb3Var.getContext());
                                        } else {
                                            View m82Var = new m82(bb3Var.getContext(), (byte) 6);
                                            int i2 = svb.d6;
                                            int i3 = bb3.y3;
                                            qwb.h(i2, bb3Var.o2, m82Var);
                                            ksbVar = m82Var;
                                        }
                                    } else {
                                        ?? view3 = new View(bb3Var.getContext());
                                        view3.a = new Path();
                                        Paint paint = new Paint(1);
                                        view3.b = paint;
                                        view3.c = true;
                                        paint.setShadowLayer(ul.M(1.0f), 0.0f, ul.M(-0.66f), 251658240);
                                        paint.setColor(svb.x0(null, svb.d6, false));
                                        ksbVar = view3;
                                    }
                                } else {
                                    ksb ksbVar2 = new ksb(bb3Var.getContext());
                                    qwb.W(ksbVar2.getTextView(), svb.p7, nvbVar);
                                    qwb.h(svb.d6, nvbVar, ksbVar2);
                                    ksbVar = ksbVar2;
                                }
                            } else {
                                View vj5Var = new vj5(bb3Var.getContext());
                                qwb.h(svb.d6, nvbVar, vj5Var);
                                ksbVar = vj5Var;
                            }
                        } else {
                            ksbVar = new atb(bb3Var.getContext());
                        }
                    } else {
                        Context context = bb3Var.getContext();
                        ?? frameLayout = new FrameLayout(context);
                        TextView textView = new TextView(context);
                        frameLayout.a = textView;
                        textView.setGravity(17);
                        textView.setTextSize(1, 13.0f);
                        qwb.X(textView, svb.y6, null);
                        frameLayout.addView(textView, n0f.d(-1, -2.0f, 119, 24.0f, 0.0f, 24.0f, 14.0f));
                        frameLayout.setTag(-33024);
                        ksbVar = frameLayout;
                    }
                } else {
                    Context context2 = bb3Var.getContext();
                    int[] iArr = eb3.s;
                    ya3 ya3Var = new ya3(this, context2, iArr.length, iArr, eb3.w);
                    bb3Var.w3 = ya3Var;
                    ya3Var.setInterceptTouch(false);
                    View view4 = bb3Var.w3;
                    view4.setTag(-33024);
                    ksbVar = view4;
                }
                return new ef9(ksbVar);
            case 1:
                ed6 ed6Var = (ed6) obj;
                Context context3 = viewGroup.getContext();
                if (i == 0) {
                    view2 = new vj5(context3);
                } else if (i == 1) {
                    view2 = new cd6(ed6Var, context3);
                } else if (i == 2) {
                    view2 = new atb(context3);
                } else if (i != 3 && i != 4) {
                    if (i == 5) {
                        view2 = new ksb(23, null, context3, false, true);
                    }
                } else {
                    view2 = new dd6(ed6Var, context3);
                }
                return new ef9(view2);
            default:
                ib9 ib9Var = (ib9) obj;
                if (i != 1) {
                    if (i != 2) {
                        view = new gb9(ib9Var, ib9Var.getContext());
                    } else {
                        ib9Var.T = new ku(ib9Var, ib9Var.getContext());
                        l73 l73Var = new l73(ib9Var, ib9Var.getContext());
                        ib9Var.w0 = l73Var;
                        l73Var.setImageResource(2131232333);
                        ib9Var.w0.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                        byte b2 = ib9Var.N0;
                        if (b2 != 1 && b2 != 2 && b2 != 4) {
                            qwb.s(ib9Var.w0, svb.h5, null, PorterDuff.Mode.MULTIPLY);
                        } else {
                            ib9Var.w0.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
                        }
                        l73 l73Var2 = ib9Var.w0;
                        int M = ul.M(28.0f);
                        int i4 = svb.i6;
                        qwb.R(l73Var2, svb.h0(M, 0, qo2.o(svb.x0(null, i4, false), 40)), null, qwb.g(i4, 40), null);
                        ib9Var.w0.setPadding(ul.M(2.0f), ul.M(2.0f), ul.M(2.0f), ul.M(2.0f));
                        ib9Var.w0.setContentDescription(fg6.M0(2131754879, null));
                        ib9Var.T.addView(ib9Var.w0, n0f.e(30, 30, 17));
                        ib9Var.w0.setOnClickListener(new View.OnClickListener(this) {
                            public final za3 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view5) {
                                byte b3 = r2;
                                za3 za3Var = this.b;
                                switch (b3) {
                                    case 0:
                                        view5.getLocationOnScreen(new int[2]);
                                        view5.getMeasuredWidth();
                                        view5.getMeasuredHeight();
                                        new tr8(((ib9) za3Var.e).u0, 4, true).show();
                                        return;
                                    default:
                                        ((ib9) za3Var.e).o();
                                        return;
                                }
                            }
                        });
                        view = ib9Var.T;
                    }
                } else {
                    ib9Var.S = new FrameLayout(ib9Var.getContext());
                    yr8 yr8Var = new yr8(0, null, ib9Var.getContext());
                    ib9Var.v0 = yr8Var;
                    int x0 = svb.x0(null, svb.F8, false);
                    int i5 = svb.h5;
                    yr8Var.setColor(qo2.f(0.7f, x0, svb.x0(null, i5, false)));
                    qwb.s(ib9Var.v0, i5, null, PorterDuff.Mode.MULTIPLY);
                    ib9Var.v0.setScaleX(0.0f);
                    ib9Var.v0.setScaleY(0.0f);
                    ib9Var.v0.setPadding(ul.M(1.0f), ul.M(1.0f), ul.M(1.0f), ul.M(1.0f));
                    ib9Var.S.addView(ib9Var.v0, n0f.e(26, 26, 17));
                    ib9Var.v0.setOnClickListener(new View.OnClickListener(this) {
                        public final za3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view5) {
                            byte b3 = r2;
                            za3 za3Var = this.b;
                            switch (b3) {
                                case 0:
                                    view5.getLocationOnScreen(new int[2]);
                                    view5.getMeasuredWidth();
                                    view5.getMeasuredHeight();
                                    new tr8(((ib9) za3Var.e).u0, 4, true).show();
                                    return;
                                default:
                                    ((ib9) za3Var.e).o();
                                    return;
                            }
                        }
                    });
                    view = ib9Var.S;
                }
                int topOffset = ((ib9Var.getLayoutParams().height - ((int) ib9Var.getTopOffset())) - ib9Var.getPaddingTop()) - ib9Var.getPaddingBottom();
                view.setLayoutParams(new qe9(topOffset - ul.M(12.0f), topOffset));
                return new ef9(view);
        }
    }

    @Override
    public final void y(ef9 ef9Var) {
        int b;
        switch (this.d) {
            case 2:
                ArrayList arrayList = ((ib9) this.e).d;
                int i = ef9Var.f;
                if ((i == 0 || i == 3) && (b = ef9Var.b()) >= 0 && b < arrayList.size()) {
                    ((gb9) ef9Var.a).f(((za9) arrayList.get(b)).c, false);
                    return;
                }
                return;
            default:
                return;
        }
    }
}
